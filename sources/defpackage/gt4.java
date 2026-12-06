package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class gt4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public yu4 c;
    public final pt4 d;

    public gt4(pt4 pt4Var) {
        this.d = pt4Var;
    }

    public final void a() {
        boolean K = pt4.K(3);
        pt4 pt4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + pt4Var);
        }
        if (pt4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + pt4Var.h);
        }
        ne0 ne0Var = pt4Var.h;
        if (ne0Var != null) {
            ne0Var.r = false;
            ne0Var.d();
            ne0 ne0Var2 = pt4Var.h;
            sk4 sk4Var = new sk4(pt4Var, (byte) 10);
            ArrayList arrayList = ne0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                ne0Var2.p = arrayList;
            }
            arrayList.add(sk4Var);
            pt4Var.h.e(false, true);
            pt4Var.i = true;
            pt4Var.A(true);
            pt4Var.E();
            pt4Var.i = false;
            pt4Var.h = null;
        }
    }
}
