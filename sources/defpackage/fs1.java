package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fs1 extends k67 {
    public boolean W;
    public final bw1 a0;

    public fs1(bw1 bw1Var, Context context, long j, long j2, bw1 bw1Var2, hvb hvbVar) {
        super(context, j, j2, bw1Var2, hvbVar);
        this.a0 = bw1Var;
        this.W = true;
    }

    @Override
    public final boolean a() {
        bw1 bw1Var = this.a0;
        if (bw1Var.T.getVisibility() == 0 && !bw1Var.C3) {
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
        bw1 bw1Var = this.a0;
        if (bw1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                bw1Var.Oa(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] h1 = e97.h1(botInlineResult);
            mq1 mq1Var = bw1Var.ib;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            nx3.D0(bw1Var, null, mq1Var, str2, str3, str4, str4, h1[0], h1[1], -1, bw1Var.X7());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        bw1 bw1Var = this.a0;
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null) {
            a67 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.r0;
                if (str2 != null && str2.equals("gif")) {
                    str = ag6.M0(2131745436, null);
                } else {
                    str = null;
                }
            }
            ns1Var.setCaption(str);
            cy1 cy1Var = bw1Var.a0.E2;
            if (cy1Var != null) {
                if (z) {
                    cy1Var.e = true;
                    cy1Var.b = System.currentTimeMillis();
                    cy1Var.invalidateSelf();
                    return;
                }
                cy1Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        bw1 bw1Var = this.a0;
        if (bw1Var.r5 && ((getAdapter().S == null || bw1Var.s5 || bw1Var.t5) && bw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = kh7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.Da, bw1Var.getParentActivity());
                String M0 = ag6.M0(2131689472, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131745366, null);
                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                bw1Var.showDialog(qdVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        bw1Var.bd();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.W != z) {
            bw1 bw1Var = this.a0;
            jmb jmbVar = bw1Var.s1;
            if (!bw1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            pl.R3(jmbVar, z2, false);
            this.W = z;
        }
    }
}
