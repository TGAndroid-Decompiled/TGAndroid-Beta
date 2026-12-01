package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
public final class tbb extends zy7 {
    public final Context c;
    public final khb d;
    public final d73 e;
    public final ahb f;

    public tbb(ahb ahbVar, Context context, khb khbVar, d73 d73Var) {
        this.f = ahbVar;
        this.c = context;
        this.d = khbVar;
        this.e = d73Var;
    }

    @Override
    public final void a(enc encVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        encVar.removeView(frameLayout);
        ua8 ua8Var = (ua8) frameLayout.getChildAt(0);
        gl.C2(ua8Var);
        this.f.Q0.add(ua8Var);
    }

    @Override
    public final int b() {
        ahb ahbVar = this.f;
        ArrayList arrayList = ahbVar.y0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return ahbVar.B0.size();
    }

    @Override
    public final Object e(enc encVar, int i) {
        ua8 sbbVar;
        long B0;
        Context context = this.c;
        ahb ahbVar = this.f;
        ubb ubbVar = new ubb(ahbVar, context);
        ArrayList arrayList = ahbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        khb khbVar = this.d;
        if (!isEmpty) {
            sbbVar = (ua8) arrayList.remove(0);
            sbbVar.e1.a.getImageReceiver().v0(true, true);
            if (sbbVar.U1 != null) {
                sbbVar.R1.z1();
                sbbVar.R1.setAlpha(1.0f - sbbVar.T3);
            }
            w89 w89Var = sbbVar.V1;
            if (w89Var != null) {
                w89Var.k();
            }
            w89 w89Var2 = sbbVar.h3;
            if (w89Var2 != null) {
                w89Var2.k();
            }
            r rVar = sbbVar.z2;
            if (rVar != null) {
                gl.C2(rVar);
                sbbVar.z2.m();
                sbbVar.z2 = null;
            }
            sbbVar.setActive(false);
            sbbVar.setIsVisible(false);
            sbbVar.B2 = false;
            sbbVar.E2.e(false, 0.0f);
            sbbVar.b1 = null;
            sbbVar.Y2 = false;
            sbbVar.f0();
        } else {
            sbbVar = new sbb(this, this.c, khbVar, ahbVar.I0, this.e);
        }
        ubbVar.a = sbbVar;
        sbbVar.setAccount(ahbVar.z0);
        sbbVar.setDelegate(ahbVar.C0);
        sbbVar.setLongpressed(khbVar.a1);
        ubbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = ahbVar.y0;
        if (arrayList2 != null) {
            if (khbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            ubbVar.c = arrayList3;
            tab tabVar = khbVar.O0;
            if (!(tabVar instanceof oab) && !(tabVar instanceof vab)) {
                ubbVar.b = ahbVar.x0;
            } else {
                z77 f = tabVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    B0 = ahbVar.x0;
                } else {
                    B0 = z77.B0(f.k);
                }
                ubbVar.b = B0;
            }
        } else {
            ubbVar.c = null;
            ubbVar.b = ((Long) ahbVar.B0.get(i)).longValue();
        }
        ubbVar.addView(sbbVar);
        sbbVar.requestLayout();
        encVar.addView(ubbVar);
        return ubbVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
