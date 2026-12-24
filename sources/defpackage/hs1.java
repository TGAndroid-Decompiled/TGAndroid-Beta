package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hs1 extends l97 {
    public boolean W;
    public final zv1 a0;

    public hs1(zv1 zv1Var, Context context, long j, long j2, zv1 zv1Var2, k0c k0cVar) {
        super(context, j, j2, zv1Var2, k0cVar);
        this.a0 = zv1Var;
        this.W = true;
    }

    @Override
    public final boolean a() {
        zv1 zv1Var = this.a0;
        if (zv1Var.U.getVisibility() == 0 && !zv1Var.D3) {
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
        this.a0.fd();
    }

    @Override
    public final void k(TLRPC.BotInlineResult botInlineResult) {
        zv1 zv1Var = this.a0;
        if (zv1Var.getParentActivity() != null && botInlineResult.content != null) {
            if (!botInlineResult.type.equals("video") && !botInlineResult.type.equals("web_player_video")) {
                zv1Var.Na(0, botInlineResult.content.url, null, null, false);
                return;
            }
            int[] k1 = fc7.k1(botInlineResult);
            oq1 oq1Var = zv1Var.nb;
            String str = botInlineResult.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = botInlineResult.description;
            String str4 = botInlineResult.content.url;
            ly3.E0(zv1Var, null, oq1Var, str2, str3, str4, str4, k1[0], k1[1], -1, zv1Var.V7());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        zv1 zv1Var = this.a0;
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null) {
            b97 adapter = getAdapter();
            TLRPC.User user = adapter.x0;
            if (user != null) {
                str = user.bot_inline_placeholder;
            } else {
                String str2 = adapter.r0;
                if (str2 != null && str2.equals("gif")) {
                    str = wi6.M0(2131745354, null);
                } else {
                    str = null;
                }
            }
            ps1Var.setCaption(str);
            by1 by1Var = zv1Var.b0.E2;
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
        if (zv1Var.s5 && ((getAdapter().S == null || zv1Var.t5 || zv1Var.u5) && zv1Var.h != null && getAdapter().S != null)) {
            SharedPreferences e1 = pk7.e1();
            if (!e1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ia, zv1Var.getParentActivity());
                String M0 = wi6.M0(2131689472, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131745284, null);
                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                zv1Var.showDialog(deVar);
                e1.edit().putBoolean("secretbot", true).commit();
            }
        }
        zv1Var.fd();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.W != z) {
            zv1 zv1Var = this.a0;
            nrb nrbVar = zv1Var.t1;
            if (!zv1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            bm.T3(nrbVar, z2, false);
            this.W = z;
        }
    }
}
