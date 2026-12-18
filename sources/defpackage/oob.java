package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.s;
public final class oob extends x98 {
    public final Context c;
    public final kub d;
    public final y93 e;
    public final aub f;

    public oob(aub aubVar, Context context, kub kubVar, y93 y93Var) {
        this.f = aubVar;
        this.c = context;
        this.d = kubVar;
        this.e = y93Var;
    }

    @Override
    public final void a(z2d z2dVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        z2dVar.removeView(frameLayout);
        xl8 xl8Var = (xl8) frameLayout.getChildAt(0);
        cm.E2(xl8Var);
        this.f.T0.add(xl8Var);
    }

    @Override
    public final int b() {
        aub aubVar = this.f;
        ArrayList arrayList = aubVar.B0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return aubVar.E0.size();
    }

    @Override
    public final Object e(z2d z2dVar, int i) {
        xl8 nobVar;
        long B0;
        Context context = this.c;
        aub aubVar = this.f;
        pob pobVar = new pob(aubVar, context);
        ArrayList arrayList = aubVar.T0;
        boolean isEmpty = arrayList.isEmpty();
        kub kubVar = this.d;
        if (!isEmpty) {
            nobVar = (xl8) arrayList.remove(0);
            nobVar.S0.a.getImageReceiver().u0(true, true);
            if (nobVar.I1 != null) {
                nobVar.F1.B1();
                nobVar.F1.setAlpha(1.0f - nobVar.H3);
            }
            hk9 hk9Var = nobVar.J1;
            if (hk9Var != null) {
                hk9Var.k();
            }
            hk9 hk9Var2 = nobVar.V2;
            if (hk9Var2 != null) {
                hk9Var2.k();
            }
            s sVar = nobVar.n2;
            if (sVar != null) {
                cm.E2(sVar);
                nobVar.n2.v();
                nobVar.n2 = null;
            }
            nobVar.setActive(false);
            nobVar.setIsVisible(false);
            nobVar.p2 = false;
            nobVar.s2.e(false, 0.0f);
            nobVar.P0 = null;
            nobVar.M2 = false;
            nobVar.Z();
        } else {
            nobVar = new nob(this, this.c, kubVar, aubVar.L0, this.e);
        }
        pobVar.a = nobVar;
        nobVar.setAccount(aubVar.C0);
        nobVar.setDelegate(aubVar.F0);
        nobVar.setLongpressed(kubVar.d1);
        pobVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = aubVar.B0;
        if (arrayList2 != null) {
            if (kubVar.U0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            pobVar.c = arrayList3;
            onb onbVar = kubVar.R0;
            if (!(onbVar instanceof jnb) && !(onbVar instanceof qnb)) {
                pobVar.b = aubVar.A0;
            } else {
                ug7 f = onbVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    B0 = aubVar.A0;
                } else {
                    B0 = ug7.B0(f.k);
                }
                pobVar.b = B0;
            }
        } else {
            pobVar.c = null;
            pobVar.b = ((Long) aubVar.E0.get(i)).longValue();
        }
        pobVar.addView(nobVar);
        nobVar.requestLayout();
        z2dVar.addView(pobVar);
        return pobVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
