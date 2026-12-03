package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gs1 extends a67 {
    public boolean W;
    public final cw1 a0;

    public gs1(cw1 cw1Var, Context context, long j, long j2, cw1 cw1Var2, stb stbVar) {
        super(context, j, j2, cw1Var2, stbVar);
        this.a0 = cw1Var;
        this.W = true;
    }

    @Override
    public final boolean a() {
        cw1 cw1Var = this.a0;
        if (cw1Var.T.getVisibility() == 0 && !cw1Var.C3) {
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
        this.a0.ad();
    }

    @Override
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        cw1 cw1Var = this.a0;
        if (cw1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                cw1Var.Oa(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] h1 = u87.h1(botInlineResult);
            nq1 nq1Var = cw1Var.ib;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            mx3.D0(cw1Var, null, nq1Var, str2, str3, str4, str4, h1[0], h1[1], -1, cw1Var.X7());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        cw1 cw1Var = this.a0;
        os1 os1Var = cw1Var.a0;
        if (os1Var != null) {
            q57 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.r0;
                if (str2 != null && str2.equals("gif")) {
                    str = qf6.M0(2131745477, null);
                } else {
                    str = null;
                }
            }
            os1Var.setCaption(str);
            dy1 dy1Var = cw1Var.a0.E2;
            if (dy1Var != null) {
                if (z) {
                    dy1Var.e = true;
                    dy1Var.b = System.currentTimeMillis();
                    dy1Var.invalidateSelf();
                    return;
                }
                dy1Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        cw1 cw1Var = this.a0;
        if (cw1Var.r5 && ((getAdapter().S == null || cw1Var.s5 || cw1Var.t5) && cw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = ah7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var.Da, cw1Var.getParentActivity());
                String M0 = qf6.M0(2131689472, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131745407, null);
                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                cw1Var.showDialog(qdVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        cw1Var.ad();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.W != z) {
            cw1 cw1Var = this.a0;
            wkb wkbVar = cw1Var.s1;
            if (!cw1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            pl.R3(wkbVar, z2, false);
            this.W = z;
        }
    }
}
