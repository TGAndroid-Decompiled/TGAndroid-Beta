package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
public final class jfb extends m28 {
    public final Context c;
    public final zkb d;
    public final g83 e;
    public final pkb f;

    public jfb(pkb pkbVar, Context context, zkb zkbVar, g83 g83Var) {
        this.f = pkbVar;
        this.c = context;
        this.d = zkbVar;
        this.e = g83Var;
    }

    @Override
    public final void a(wqc wqcVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        wqcVar.removeView(frameLayout);
        ie8 ie8Var = (ie8) frameLayout.getChildAt(0);
        bm.E2(ie8Var);
        this.f.Q0.add(ie8Var);
    }

    @Override
    public final int b() {
        pkb pkbVar = this.f;
        ArrayList arrayList = pkbVar.y0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return pkbVar.B0.size();
    }

    @Override
    public final Object e(wqc wqcVar, int i) {
        ie8 ifbVar;
        long B0;
        Context context = this.c;
        pkb pkbVar = this.f;
        kfb kfbVar = new kfb(pkbVar, context);
        ArrayList arrayList = pkbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        zkb zkbVar = this.d;
        if (!isEmpty) {
            ifbVar = (ie8) arrayList.remove(0);
            ifbVar.O0.a.getImageReceiver().v0(true, true);
            if (ifbVar.E1 != null) {
                ifbVar.B1.y1();
                ifbVar.B1.setAlpha(1.0f - ifbVar.D3);
            }
            nc9 nc9Var = ifbVar.F1;
            if (nc9Var != null) {
                nc9Var.k();
            }
            nc9 nc9Var2 = ifbVar.R2;
            if (nc9Var2 != null) {
                nc9Var2.k();
            }
            r rVar = ifbVar.j2;
            if (rVar != null) {
                bm.E2(rVar);
                ifbVar.j2.m();
                ifbVar.j2 = null;
            }
            ifbVar.setActive(false);
            ifbVar.setIsVisible(false);
            ifbVar.l2 = false;
            ifbVar.o2.e(false, 0.0f);
            ifbVar.L0 = null;
            ifbVar.I2 = false;
            ifbVar.Z();
        } else {
            ifbVar = new ifb(this, this.c, zkbVar, pkbVar.I0, this.e);
        }
        kfbVar.a = ifbVar;
        ifbVar.setAccount(pkbVar.z0);
        ifbVar.setDelegate(pkbVar.C0);
        ifbVar.setLongpressed(zkbVar.a1);
        kfbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = pkbVar.y0;
        if (arrayList2 != null) {
            if (zkbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            kfbVar.c = arrayList3;
            keb kebVar = zkbVar.O0;
            if (!(kebVar instanceof feb) && !(kebVar instanceof meb)) {
                kfbVar.b = pkbVar.x0;
            } else {
                pa7 f = kebVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    B0 = pkbVar.x0;
                } else {
                    B0 = pa7.B0(f.k);
                }
                kfbVar.b = B0;
            }
        } else {
            kfbVar.c = null;
            kfbVar.b = ((Long) pkbVar.B0.get(i)).longValue();
        }
        kfbVar.addView(ifbVar);
        ifbVar.requestLayout();
        wqcVar.addView(kfbVar);
        return kfbVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
