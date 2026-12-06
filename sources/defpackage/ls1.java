package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ls1 extends q67 {
    public boolean W;
    public final gw1 a0;

    public ls1(gw1 gw1Var, Context context, long j, long j2, gw1 gw1Var2, nvb nvbVar) {
        super(context, j, j2, gw1Var2, nvbVar);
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
        this.a0.cd();
    }

    @Override
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        gw1 gw1Var = this.a0;
        if (gw1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                gw1Var.Oa(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] h1 = k97.h1(botInlineResult);
            sq1 sq1Var = gw1Var.ib;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            rx3.D0(gw1Var, null, sq1Var, str2, str3, str4, str4, h1[0], h1[1], -1, gw1Var.X7());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        gw1 gw1Var = this.a0;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null) {
            g67 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.r0;
                if (str2 != null && str2.equals("gif")) {
                    str = fg6.M0(2131745437, null);
                } else {
                    str = null;
                }
            }
            ts1Var.setCaption(str);
            hy1 hy1Var = gw1Var.a0.E2;
            if (hy1Var != null) {
                if (z) {
                    hy1Var.e = true;
                    hy1Var.b = System.currentTimeMillis();
                    hy1Var.invalidateSelf();
                    return;
                }
                hy1Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        gw1 gw1Var = this.a0;
        if (gw1Var.r5 && ((getAdapter().S == null || gw1Var.s5 || gw1Var.t5) && gw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = qh7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Da, gw1Var.getParentActivity());
                String M0 = fg6.M0(2131689472, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131745367, null);
                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                gw1Var.showDialog(wdVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        gw1Var.cd();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.W != z) {
            gw1 gw1Var = this.a0;
            rmb rmbVar = gw1Var.s1;
            if (!gw1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            ul.R3(rmbVar, z2, false);
            this.W = z;
        }
    }
}
