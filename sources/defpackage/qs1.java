package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qs1 extends u77 {
    public boolean W;
    public final kw1 a0;

    public qs1(kw1 kw1Var, Context context, long j, long j2, kw1 kw1Var2, iwb iwbVar) {
        super(context, j, j2, kw1Var2, iwbVar);
        this.a0 = kw1Var;
        this.W = true;
    }

    @Override
    public final boolean a() {
        kw1 kw1Var = this.a0;
        if (kw1Var.T.getVisibility() == 0 && !kw1Var.C3) {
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
        kw1 kw1Var = this.a0;
        if (kw1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                kw1Var.Oa(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] h1 = pa7.h1(botInlineResult);
            xq1 xq1Var = kw1Var.ib;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            wx3.D0(kw1Var, null, xq1Var, str2, str3, str4, str4, h1[0], h1[1], -1, kw1Var.X7());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        kw1 kw1Var = this.a0;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null) {
            k77 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.r0;
                if (str2 != null && str2.equals("gif")) {
                    str = kh6.M0(2131745428, null);
                } else {
                    str = null;
                }
            }
            ys1Var.setCaption(str);
            my1 my1Var = kw1Var.a0.E2;
            if (my1Var != null) {
                if (z) {
                    my1Var.e = true;
                    my1Var.b = System.currentTimeMillis();
                    my1Var.invalidateSelf();
                    return;
                }
                my1Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        kw1 kw1Var = this.a0;
        if (kw1Var.r5 && ((getAdapter().S == null || kw1Var.s5 || kw1Var.t5) && kw1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = xi7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var.Da, kw1Var.getParentActivity());
                String M0 = kh6.M0(2131689472, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131745358, null);
                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                kw1Var.showDialog(deVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        kw1Var.cd();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.W != z) {
            kw1 kw1Var = this.a0;
            nnb nnbVar = kw1Var.s1;
            if (!kw1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            bm.S3(nnbVar, z2, false);
            this.W = z;
        }
    }
}
