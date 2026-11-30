package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hr1 extends h47 {
    public boolean W;
    public final cv1 a0;

    public hr1(cv1 cv1Var, Context context, long j, long j2, cv1 cv1Var2, trb trbVar) {
        super(context, j, j2, cv1Var2, trbVar);
        this.a0 = cv1Var;
        this.W = true;
    }

    @Override
    public final boolean a() {
        cv1 cv1Var = this.a0;
        if (cv1Var.T.getVisibility() == 0 && !cv1Var.C3) {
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
        this.a0.Zc();
    }

    @Override
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        cv1 cv1Var = this.a0;
        if (cv1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                cv1Var.Na(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] g1 = a77.g1(botInlineResult);
            np1 np1Var = cv1Var.ib;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            uv3.J0(cv1Var, null, np1Var, str2, str3, str4, str4, g1[0], g1[1], -1, cv1Var.W7());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        cv1 cv1Var = this.a0;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            x37 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.r0;
                if (str2 != null && str2.equals("gif")) {
                    str = xd6.M0(2131745484, null);
                } else {
                    str = null;
                }
            }
            pr1Var.setCaption(str);
            dx1 dx1Var = cv1Var.a0.E2;
            if (dx1Var != null) {
                if (z) {
                    dx1Var.e = true;
                    dx1Var.b = System.currentTimeMillis();
                    dx1Var.invalidateSelf();
                    return;
                }
                dx1Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        cv1 cv1Var = this.a0;
        if (cv1Var.r5 && ((getAdapter().S == null || cv1Var.s5 || cv1Var.t5) && cv1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = ef7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.Da, cv1Var.getParentActivity());
                String M0 = xd6.M0(2131689472, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131745414, null);
                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                cv1Var.showDialog(idVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        cv1Var.Zc();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.W != z) {
            cv1 cv1Var = this.a0;
            xib xibVar = cv1Var.s1;
            if (!cv1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            hl.Q3(xibVar, z2, false);
            this.W = z;
        }
    }
}
