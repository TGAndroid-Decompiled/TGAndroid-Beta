package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.s;
public final class mqb extends mb8 {
    public final Context c;
    public final lwb d;
    public final cb3 e;
    public final bwb f;

    public mqb(bwb bwbVar, Context context, lwb lwbVar, cb3 cb3Var) {
        this.f = bwbVar;
        this.c = context;
        this.d = lwbVar;
        this.e = cb3Var;
    }

    @Override
    public final void a(j5d j5dVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        j5dVar.removeView(frameLayout);
        jn8 jn8Var = (jn8) frameLayout.getChildAt(0);
        cn.F2(jn8Var);
        this.f.T0.add(jn8Var);
    }

    @Override
    public final int b() {
        bwb bwbVar = this.f;
        ArrayList arrayList = bwbVar.B0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return bwbVar.E0.size();
    }

    @Override
    public final Object e(j5d j5dVar, int i) {
        jn8 lqbVar;
        long E0;
        Context context = this.c;
        bwb bwbVar = this.f;
        nqb nqbVar = new nqb(bwbVar, context);
        ArrayList arrayList = bwbVar.T0;
        boolean isEmpty = arrayList.isEmpty();
        lwb lwbVar = this.d;
        if (!isEmpty) {
            lqbVar = (jn8) arrayList.remove(0);
            lqbVar.S0.a.getImageReceiver().u0(true, true);
            if (lqbVar.I1 != null) {
                lqbVar.F1.F1();
                lqbVar.F1.setAlpha(1.0f - lqbVar.H3);
            }
            bm9 bm9Var = lqbVar.J1;
            if (bm9Var != null) {
                bm9Var.k();
            }
            bm9 bm9Var2 = lqbVar.V2;
            if (bm9Var2 != null) {
                bm9Var2.k();
            }
            s sVar = lqbVar.n2;
            if (sVar != null) {
                cn.F2(sVar);
                lqbVar.n2.v();
                lqbVar.n2 = null;
            }
            lqbVar.setActive(false);
            lqbVar.setIsVisible(false);
            lqbVar.p2 = false;
            lqbVar.s2.f(false, 0.0f);
            lqbVar.P0 = null;
            lqbVar.M2 = false;
            lqbVar.Z();
        } else {
            lqbVar = new lqb(this, this.c, lwbVar, bwbVar.L0, this.e);
        }
        nqbVar.a = lqbVar;
        lqbVar.setAccount(bwbVar.C0);
        lqbVar.setDelegate(bwbVar.F0);
        lqbVar.setLongpressed(lwbVar.d1);
        nqbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = bwbVar.B0;
        if (arrayList2 != null) {
            if (lwbVar.U0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            nqbVar.c = arrayList3;
            mpb mpbVar = lwbVar.R0;
            if (!(mpbVar instanceof hpb) && !(mpbVar instanceof opb)) {
                nqbVar.b = bwbVar.A0;
            } else {
                fi7 f = mpbVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    E0 = bwbVar.A0;
                } else {
                    E0 = fi7.E0(f.k);
                }
                nqbVar.b = E0;
            }
        } else {
            nqbVar.c = null;
            nqbVar.b = ((Long) bwbVar.E0.get(i)).longValue();
        }
        nqbVar.addView(lqbVar);
        lqbVar.requestLayout();
        j5dVar.addView(nqbVar);
        return nqbVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
