package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ls1 extends l97 {
    public boolean c0;
    public final yv1 d0;

    public ls1(yv1 yv1Var, Context context, long j, long j2, yv1 yv1Var2, ule uleVar) {
        super(context, j, j2, yv1Var2, uleVar);
        this.d0 = yv1Var;
        this.c0 = true;
    }

    @Override
    public final boolean a() {
        yv1 yv1Var = this.d0;
        if (yv1Var.X.getVisibility() == 0 && !yv1Var.G3) {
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
        this.d0.vd();
    }

    @Override
    public final void k(ntb ntbVar) {
        yv1 yv1Var = this.d0;
        if (yv1Var.getParentActivity() != null && ntbVar.content != null) {
            if (!ntbVar.type.equals("video") && !ntbVar.type.equals("web_player_video")) {
                yv1Var.Za(0, ntbVar.content.url, null, null, false);
                return;
            }
            int[] l1 = dc7.l1(ntbVar);
            xq1 xq1Var = yv1Var.sb;
            String str = ntbVar.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = ntbVar.description;
            String str4 = ntbVar.content.url;
            hz3.E0(yv1Var, null, xq1Var, str2, str3, str4, str4, l1[0], l1[1], -1, yv1Var.g8());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        yv1 yv1Var = this.d0;
        ts1 ts1Var = yv1Var.e0;
        if (ts1Var != null) {
            d97 adapter = getAdapter();
            k2d k2dVar = adapter.A0;
            if (k2dVar != null) {
                str = k2dVar.bot_inline_placeholder;
            } else {
                String str2 = adapter.u0;
                if (str2 != null && str2.equals("gif")) {
                    str = fj6.M0(2131745293, null);
                } else {
                    str = null;
                }
            }
            ts1Var.setCaption(str);
            cy1 cy1Var = yv1Var.e0.H2;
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
        yv1 yv1Var = this.d0;
        if (yv1Var.w5 && ((getAdapter().V == null || yv1Var.x5 || yv1Var.y5) && yv1Var.h != null && getAdapter().V != null)) {
            SharedPreferences g1 = mk7.g1();
            if (!g1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.Na, yv1Var.getParentActivity());
                String M0 = fj6.M0(2131689472, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131745223, null);
                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                yv1Var.showDialog(zeVar);
                g1.edit().putBoolean("secretbot", true).commit();
            }
        }
        yv1Var.vd();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.c0 != z) {
            yv1 yv1Var = this.d0;
            mpb mpbVar = yv1Var.w1;
            if (!yv1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            nm.U3(mpbVar, z2, false);
            this.c0 = z;
        }
    }
}
