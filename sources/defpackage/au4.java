package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class au4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public tv4 c;
    public final iu4 d;

    public au4(iu4 iu4Var) {
        this.d = iu4Var;
    }

    public final void a() {
        boolean K = iu4.K(3);
        iu4 iu4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + iu4Var);
        }
        if (iu4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + iu4Var.h);
        }
        te0 te0Var = iu4Var.h;
        if (te0Var != null) {
            te0Var.r = false;
            te0Var.d();
            te0 te0Var2 = iu4Var.h;
            ll4 ll4Var = new ll4(iu4Var, (byte) 10);
            ArrayList arrayList = te0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                te0Var2.p = arrayList;
            }
            arrayList.add(ll4Var);
            iu4Var.h.e(false, true);
            iu4Var.i = true;
            iu4Var.A(true);
            iu4Var.E();
            iu4Var.i = false;
            iu4Var.h = null;
        }
    }
}
