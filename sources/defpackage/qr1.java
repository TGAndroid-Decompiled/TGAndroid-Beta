package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qr1 extends l57 {
    public boolean c0;
    public final wu1 d0;

    public qr1(wu1 wu1Var, Context context, long j, long j2, wu1 wu1Var2, wue wueVar) {
        super(context, j, j2, wu1Var2, wueVar);
        this.d0 = wu1Var;
        this.c0 = true;
    }

    @Override
    public final boolean a() {
        wu1 wu1Var = this.d0;
        if (wu1Var.X.getVisibility() == 0 && !wu1Var.G3) {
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
    public final void k(pmb pmbVar) {
        wu1 wu1Var = this.d0;
        if (wu1Var.getParentActivity() != null && pmbVar.content != null) {
            if (!pmbVar.type.equals("video") && !pmbVar.type.equals("web_player_video")) {
                wu1Var.Za(0, pmbVar.content.url, null, null, false);
                return;
            }
            int[] l1 = z77.l1(pmbVar);
            eq1 eq1Var = wu1Var.sb;
            String str = pmbVar.title;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = pmbVar.description;
            String str4 = pmbVar.content.url;
            px3.D0(wu1Var, null, eq1Var, str2, str3, str4, str4, l1[0], l1[1], -1, wu1Var.g8());
        }
    }

    @Override
    public final void l(boolean z) {
        String str;
        wu1 wu1Var = this.d0;
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null) {
            d57 adapter = getAdapter();
            s8d s8dVar = adapter.A0;
            if (s8dVar != null) {
                str = s8dVar.bot_inline_placeholder;
            } else {
                String str2 = adapter.u0;
                if (str2 != null && str2.equals("gif")) {
                    str = rf6.M0(2131745293, null);
                } else {
                    str = null;
                }
            }
            xr1Var.setCaption(str);
            bx1 bx1Var = wu1Var.e0.H2;
            if (bx1Var != null) {
                if (z) {
                    bx1Var.e = true;
                    bx1Var.b = System.currentTimeMillis();
                    bx1Var.invalidateSelf();
                    return;
                }
                bx1Var.e = false;
            }
        }
    }

    @Override
    public final void m() {
        wu1 wu1Var = this.d0;
        if (wu1Var.w5 && ((getAdapter().V == null || wu1Var.x5 || wu1Var.y5) && wu1Var.h != null && getAdapter().V != null)) {
            SharedPreferences g1 = gg7.g1();
            if (!g1.getBoolean("secretbot", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var.Na, wu1Var.getParentActivity());
                String M0 = rf6.M0(2131689472, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131745223, null);
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                wu1Var.showDialog(bfVar);
                g1.edit().putBoolean("secretbot", true).commit();
            }
        }
        wu1Var.vd();
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        if (this.c0 != z) {
            wu1 wu1Var = this.d0;
            bib bibVar = wu1Var.w1;
            if (!wu1Var.isInPreviewMode() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            pm.U3(bibVar, z2, false);
            this.c0 = z;
        }
    }
}
