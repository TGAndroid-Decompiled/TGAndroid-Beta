package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sr1 extends f57 {
    public boolean W;
    public final ov1 a0;

    public sr1(ov1 ov1Var, Context context, long j, long j2, ov1 ov1Var2, vsb vsbVar) {
        super(context, j, j2, ov1Var2, vsbVar);
        this.a0 = ov1Var;
        this.W = true;
    }

    @Override
    public final boolean a() {
        ov1 ov1Var = this.a0;
        if (ov1Var.T.getVisibility() == 0 && !ov1Var.C3) {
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
        this.a0.Yc();
    }

    @Override
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        ov1 ov1Var = this.a0;
        if (ov1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                ov1Var.Na(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] g1 = z77.g1(botInlineResult);
            zp1 zp1Var = ov1Var.ib;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            rw3.D0(ov1Var, null, zp1Var, str2, str3, str4, str4, g1[0], g1[1], -1, ov1Var.W7());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        ov1 ov1Var = this.a0;
        as1 as1Var = ov1Var.a0;
        if (as1Var != null) {
            v47 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.r0;
                if (str2 != null && str2.equals("gif")) {
                    str = ue6.M0(2131745484, null);
                } else {
                    str = null;
                }
            }
            as1Var.setCaption(str);
            px1 px1Var = ov1Var.a0.E2;
            if (px1Var != null) {
                if (z) {
                    px1Var.e = true;
                    px1Var.b = System.currentTimeMillis();
                    px1Var.invalidateSelf();
                    return;
                }
                px1Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        ov1 ov1Var = this.a0;
        if (ov1Var.r5 && ((getAdapter().S == null || ov1Var.s5 || ov1Var.t5) && ov1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = fg7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var.Da, ov1Var.getParentActivity());
                String M0 = ue6.M0(2131689472, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131745414, null);
                alertDialog$Builder.j(ue6.M0(2131747550, null), null);
                ov1Var.showDialog(hdVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        ov1Var.Yc();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.W != z) {
            ov1 ov1Var = this.a0;
            zjb zjbVar = ov1Var.s1;
            if (!ov1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            gl.Q3(zjbVar, z2, false);
            this.W = z;
        }
    }
}
