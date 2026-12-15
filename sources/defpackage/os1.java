package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class os1 extends d87 {
    public boolean W;
    public final gw1 a0;

    public os1(gw1 gw1Var, Context context, long j, long j2, gw1 gw1Var2, rxb rxbVar) {
        super(context, j, j2, gw1Var2, rxbVar);
        this.a0 = gw1Var;
        this.W = true;
    }

    @Override
    public final boolean a() {
        gw1 gw1Var = this.a0;
        if (gw1Var.T.getVisibility() == 0 && !gw1Var.C3) {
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
        gw1 gw1Var = this.a0;
        if (gw1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                gw1Var.La(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] h1 = xa7.h1(botInlineResult);
            sq1 sq1Var = gw1Var.lb;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            hy3.D0(gw1Var, null, sq1Var, str2, str3, str4, str4, h1[0], h1[1], -1, gw1Var.U7());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        gw1 gw1Var = this.a0;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            t77 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.r0;
                if (str2 != null && str2.equals("gif")) {
                    str = fi6.M0(2131745404, null);
                } else {
                    str = null;
                }
            }
            ws1Var.setCaption(str);
            iy1 iy1Var = gw1Var.a0.E2;
            if (iy1Var != null) {
                if (z) {
                    iy1Var.e = true;
                    iy1Var.b = System.currentTimeMillis();
                    iy1Var.invalidateSelf();
                    return;
                }
                iy1Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        gw1 gw1Var = this.a0;
        if (gw1Var.r5 && ((getAdapter().S == null || gw1Var.s5 || gw1Var.t5) && gw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = ij7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Ga, gw1Var.getParentActivity());
                String M0 = fi6.M0(2131689472, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131745334, null);
                alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                gw1Var.showDialog(deVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        gw1Var.bd();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.W != z) {
            gw1 gw1Var = this.a0;
            uob uobVar = gw1Var.s1;
            if (!gw1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            bm.S3(uobVar, z2, false);
            this.W = z;
        }
    }
}
