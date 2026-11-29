package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fs1 extends z37 {
    public boolean W;
    public final zv1 a0;

    public fs1(zv1 zv1Var, Context context, long j, long j2, zv1 zv1Var2, wqb wqbVar) {
        super(context, j, j2, zv1Var2, wqbVar);
        this.a0 = zv1Var;
        this.W = true;
    }

    @Override
    public final boolean a() {
        zv1 zv1Var = this.a0;
        if (zv1Var.T.getVisibility() == 0 && !zv1Var.C3) {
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
        this.a0.bd();
    }

    @Override
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        zv1 zv1Var = this.a0;
        if (zv1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                zv1Var.Pa(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] g1 = s67.g1(botInlineResult);
            lq1 lq1Var = zv1Var.hb;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            nw3.J0(zv1Var, null, lq1Var, str2, str3, str4, str4, g1[0], g1[1], -1, zv1Var.Y7());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        zv1 zv1Var = this.a0;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null) {
            p37 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.r0;
                if (str2 != null && str2.equals("gif")) {
                    str = nd6.M0(2131745460, null);
                } else {
                    str = null;
                }
            }
            ns1Var.setCaption(str);
            by1 by1Var = zv1Var.a0.E2;
            if (by1Var != null) {
                if (z) {
                    by1Var.e = true;
                    by1Var.b = System.currentTimeMillis();
                    by1Var.invalidateSelf();
                    return;
                }
                by1Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        zv1 zv1Var = this.a0;
        if (zv1Var.r5 && ((getAdapter().S == null || zv1Var.s5 || zv1Var.t5) && zv1Var.h != null && getAdapter().S != null)) {
            SharedPreferences f1 = ye7.f1();
            if (!f1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ca, zv1Var.getParentActivity());
                String M0 = nd6.M0(2131689472, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131745390, null);
                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                zv1Var.showDialog(ieVar);
                f1.edit().putBoolean("secretbot", true).commit();
            }
        }
        zv1Var.bd();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.W != z) {
            zv1 zv1Var = this.a0;
            aib aibVar = zv1Var.s1;
            if (!zv1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            hm.P3(aibVar, z2, false);
            this.W = z;
        }
    }
}
