package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.s;
public final class fqb extends ib8 {
    public final Context c;
    public final ewb d;
    public final ua3 e;
    public final uvb f;

    public fqb(uvb uvbVar, Context context, ewb ewbVar, ua3 ua3Var) {
        this.f = uvbVar;
        this.c = context;
        this.d = ewbVar;
        this.e = ua3Var;
    }

    @Override
    public final void a(poe poeVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        poeVar.removeView(frameLayout);
        fn8 fn8Var = (fn8) frameLayout.getChildAt(0);
        an.F2(fn8Var);
        this.f.T0.add(fn8Var);
    }

    @Override
    public final int b() {
        uvb uvbVar = this.f;
        ArrayList arrayList = uvbVar.B0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return uvbVar.E0.size();
    }

    @Override
    public final Object e(poe poeVar, int i) {
        fn8 eqbVar;
        long E0;
        Context context = this.c;
        uvb uvbVar = this.f;
        gqb gqbVar = new gqb(uvbVar, context);
        ArrayList arrayList = uvbVar.T0;
        boolean isEmpty = arrayList.isEmpty();
        ewb ewbVar = this.d;
        if (!isEmpty) {
            eqbVar = (fn8) arrayList.remove(0);
            eqbVar.S0.a.getImageReceiver().u0(true, true);
            if (eqbVar.I1 != null) {
                eqbVar.F1.F1();
                eqbVar.F1.setAlpha(1.0f - eqbVar.H3);
            }
            vl9 vl9Var = eqbVar.J1;
            if (vl9Var != null) {
                vl9Var.k();
            }
            vl9 vl9Var2 = eqbVar.V2;
            if (vl9Var2 != null) {
                vl9Var2.k();
            }
            s sVar = eqbVar.n2;
            if (sVar != null) {
                an.F2(sVar);
                eqbVar.n2.v();
                eqbVar.n2 = null;
            }
            eqbVar.setActive(false);
            eqbVar.setIsVisible(false);
            eqbVar.p2 = false;
            eqbVar.s2.f(false, 0.0f);
            eqbVar.P0 = null;
            eqbVar.M2 = false;
            eqbVar.Z();
        } else {
            eqbVar = new eqb(this, this.c, ewbVar, uvbVar.L0, this.e);
        }
        gqbVar.a = eqbVar;
        eqbVar.setAccount(uvbVar.C0);
        eqbVar.setDelegate(uvbVar.F0);
        eqbVar.setLongpressed(ewbVar.d1);
        gqbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = uvbVar.B0;
        if (arrayList2 != null) {
            if (ewbVar.U0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            gqbVar.c = arrayList3;
            fpb fpbVar = ewbVar.R0;
            if (!(fpbVar instanceof apb) && !(fpbVar instanceof hpb)) {
                gqbVar.b = uvbVar.A0;
            } else {
                vh7 f = fpbVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    E0 = uvbVar.A0;
                } else {
                    E0 = vh7.E0(f.k);
                }
                gqbVar.b = E0;
            }
        } else {
            gqbVar.c = null;
            gqbVar.b = ((Long) uvbVar.E0.get(i)).longValue();
        }
        gqbVar.addView(eqbVar);
        eqbVar.requestLayout();
        poeVar.addView(gqbVar);
        return gqbVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
