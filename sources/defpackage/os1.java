package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class os1 extends i77 {
    public boolean W;
    public final hw1 a0;

    public os1(hw1 hw1Var, Context context, long j, long j2, hw1 hw1Var2, ewb ewbVar) {
        super(context, j, j2, hw1Var2, ewbVar);
        this.a0 = hw1Var;
        this.W = true;
    }

    @Override
    public final boolean a() {
        hw1 hw1Var = this.a0;
        if (hw1Var.T.getVisibility() == 0 && !hw1Var.C3) {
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
        this.a0.dd();
    }

    @Override
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        hw1 hw1Var = this.a0;
        if (hw1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                hw1Var.Pa(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] h1 = ca7.h1(botInlineResult);
            uq1 uq1Var = hw1Var.mb;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            tx3.D0(hw1Var, null, uq1Var, str2, str3, str4, str4, h1[0], h1[1], -1, hw1Var.Y7());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        hw1 hw1Var = this.a0;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null) {
            y67 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.r0;
                if (str2 != null && str2.equals("gif")) {
                    str = jh6.M0(2131745420, null);
                } else {
                    str = null;
                }
            }
            ws1Var.setCaption(str);
            iy1 iy1Var = hw1Var.a0.E2;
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
        hw1 hw1Var = this.a0;
        if (hw1Var.r5 && ((getAdapter().S == null || hw1Var.s5 || hw1Var.t5) && hw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = li7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var.Ha, hw1Var.getParentActivity());
                String M0 = jh6.M0(2131689472, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131745350, null);
                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                hw1Var.showDialog(ceVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        hw1Var.dd();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.W != z) {
            hw1 hw1Var = this.a0;
            jnb jnbVar = hw1Var.s1;
            if (!hw1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            am.S3(jnbVar, z2, false);
            this.W = z;
        }
    }
}
