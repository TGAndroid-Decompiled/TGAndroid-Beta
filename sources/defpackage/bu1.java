package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bu1 extends xe7 {
    public boolean c0;
    public final wx1 d0;

    public bu1(wx1 wx1Var, Context context, long j, long j2, wx1 wx1Var2, z6c z6cVar) {
        super(context, j, j2, wx1Var2, z6cVar);
        this.d0 = wx1Var;
        this.c0 = true;
    }

    @Override
    public final boolean a() {
        wx1 wx1Var = this.d0;
        if (wx1Var.X.getVisibility() == 0 && !wx1Var.G3) {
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
        this.d0.pd();
    }

    @Override
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        wx1 wx1Var = this.d0;
        if (wx1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                wx1Var.Wa(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] k1 = qh7.k1(botInlineResult);
            ks1 ks1Var = wx1Var.rb;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            l24.E0(wx1Var, null, ks1Var, str2, str3, str4, str4, k1[0], k1[1], -1, wx1Var.d8());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        wx1 wx1Var = this.d0;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null) {
            ne7 adapter = getAdapter();
            TLRPC.User user = adapter.A0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.u0;
                if (str2 != null && str2.equals("gif")) {
                    str = uo6.M0(2131745326, null);
                } else {
                    str = null;
                }
            }
            ju1Var.setCaption(str);
            b02 b02Var = wx1Var.e0.H2;
            if (b02Var != null) {
                if (z) {
                    b02Var.e = true;
                    b02Var.b = System.currentTimeMillis();
                    b02Var.invalidateSelf();
                    return;
                }
                b02Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        wx1 wx1Var = this.d0;
        if (wx1Var.v5 && ((getAdapter().V == null || wx1Var.w5 || wx1Var.x5) && wx1Var.h != null && getAdapter().V != null)) {
            SharedPreferences g1 = cq7.g1();
            if (!g1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var.Ma, wx1Var.getParentActivity());
                String M0 = uo6.M0(2131689472, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131745256, null);
                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                wx1Var.showDialog(efVar);
                g1.edit().putBoolean("secretbot", true).commit();
            }
        }
        wx1Var.pd();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.c0 != z) {
            wx1 wx1Var = this.d0;
            cyb cybVar = wx1Var.w1;
            if (!wx1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            cn.T3(cybVar, z2, false);
            this.c0 = z;
        }
    }
}
