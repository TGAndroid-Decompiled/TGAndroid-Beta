package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.s;
public final class k9b extends y08 {
    public final Context c;
    public final efb d;
    public final j63 e;
    public final veb f;

    public k9b(veb vebVar, Context context, efb efbVar, j63 j63Var) {
        this.f = vebVar;
        this.c = context;
        this.d = efbVar;
        this.e = j63Var;
    }

    @Override
    public final void a(erf erfVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        erfVar.removeView(frameLayout);
        xb8 xb8Var = (xb8) frameLayout.getChildAt(0);
        pm.F2(xb8Var);
        this.f.T0.add(xb8Var);
    }

    @Override
    public final int b() {
        veb vebVar = this.f;
        ArrayList arrayList = vebVar.B0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return vebVar.E0.size();
    }

    @Override
    public final Object e(erf erfVar, int i) {
        xb8 j9bVar;
        long E0;
        Context context = this.c;
        veb vebVar = this.f;
        l9b l9bVar = new l9b(vebVar, context);
        ArrayList arrayList = vebVar.T0;
        boolean isEmpty = arrayList.isEmpty();
        efb efbVar = this.d;
        if (!isEmpty) {
            j9bVar = (xb8) arrayList.remove(0);
            j9bVar.S0.a.getImageReceiver().t0(true, true);
            if (j9bVar.I1 != null) {
                j9bVar.F1.G1();
                j9bVar.F1.setAlpha(1.0f - j9bVar.H3);
            }
            c99 c99Var = j9bVar.J1;
            if (c99Var != null) {
                c99Var.k();
            }
            c99 c99Var2 = j9bVar.V2;
            if (c99Var2 != null) {
                c99Var2.k();
            }
            s sVar = j9bVar.n2;
            if (sVar != null) {
                pm.F2(sVar);
                j9bVar.n2.v();
                j9bVar.n2 = null;
            }
            j9bVar.setActive(false);
            j9bVar.setIsVisible(false);
            j9bVar.p2 = false;
            j9bVar.s2.f(false, 0.0f);
            j9bVar.P0 = null;
            j9bVar.M2 = false;
            j9bVar.Z();
        } else {
            j9bVar = new j9b(this, this.c, efbVar, vebVar.L0, this.e);
        }
        l9bVar.a = j9bVar;
        j9bVar.setAccount(vebVar.C0);
        j9bVar.setDelegate(vebVar.F0);
        j9bVar.setLongpressed(efbVar.d1);
        l9bVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = vebVar.B0;
        if (arrayList2 != null) {
            if (efbVar.U0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            l9bVar.c = arrayList3;
            l8b l8bVar = efbVar.R0;
            if (!(l8bVar instanceof g8b) && !(l8bVar instanceof n8b)) {
                l9bVar.b = vebVar.A0;
            } else {
                z77 f = l8bVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    E0 = vebVar.A0;
                } else {
                    E0 = z77.E0(f.k);
                }
                l9bVar.b = E0;
            }
        } else {
            l9bVar.c = null;
            l9bVar.b = ((Long) vebVar.E0.get(i)).longValue();
        }
        l9bVar.addView(j9bVar);
        j9bVar.requestLayout();
        erfVar.addView(l9bVar);
        return l9bVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
