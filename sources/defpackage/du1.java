package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class du1 extends mf7 {
    public boolean c0;
    public final yx1 d0;

    public du1(yx1 yx1Var, Context context, long j, long j2, yx1 yx1Var2, h8c h8cVar) {
        super(context, j, j2, yx1Var2, h8cVar);
        this.d0 = yx1Var;
        this.c0 = true;
    }

    @Override
    public final boolean a() {
        yx1 yx1Var = this.d0;
        if (yx1Var.X.getVisibility() == 0 && !yx1Var.G3) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() <= 0.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void j() {
        this.d0.od();
    }

    @Override
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        yx1 yx1Var = this.d0;
        if (yx1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                yx1Var.Va(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] k1 = fi7.k1(botInlineResult);
            ms1 ms1Var = yx1Var.rb;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            n24.E0(yx1Var, null, ms1Var, str2, str3, str4, str4, k1[0], k1[1], -1, yx1Var.c8());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        yx1 yx1Var = this.d0;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null) {
            cf7 adapter = getAdapter();
            TLRPC.User user = adapter.A0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.u0;
                if (str2 != null && str2.equals("gif")) {
                    str = xo6.M0(2131745323, null);
                } else {
                    str = null;
                }
            }
            lu1Var.setCaption(str);
            d02 d02Var = yx1Var.e0.H2;
            if (d02Var != null) {
                if (z) {
                    d02Var.e = true;
                    d02Var.b = System.currentTimeMillis();
                    d02Var.invalidateSelf();
                    return;
                }
                d02Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        yx1 yx1Var = this.d0;
        if (yx1Var.v5 && ((getAdapter().V == null || yx1Var.w5 || yx1Var.x5) && yx1Var.h != null && getAdapter().V != null)) {
            SharedPreferences f1 = pq7.f1();
            if (!f1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var.Ma, yx1Var.getParentActivity());
                String M0 = xo6.M0(2131689472, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131745253, null);
                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                yx1Var.showDialog(efVar);
                f1.edit().putBoolean("secretbot", true).commit();
            }
        }
        yx1Var.od();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.c0 != z) {
            yx1 yx1Var = this.d0;
            izb izbVar = yx1Var.w1;
            if (!yx1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            cn.T3(izbVar, z2, false);
            this.c0 = z;
        }
    }
}
