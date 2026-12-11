package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class kt4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public bv4 c;
    public final st4 d;

    public kt4(st4 st4Var) {
        this.d = st4Var;
    }

    public final void a() {
        boolean K = st4.K(3);
        st4 st4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + st4Var);
        }
        if (st4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + st4Var.h);
        }
        se0 se0Var = st4Var.h;
        if (se0Var != null) {
            se0Var.r = false;
            se0Var.d();
            se0 se0Var2 = st4Var.h;
            wk4 wk4Var = new wk4(st4Var, (byte) 10);
            ArrayList arrayList = se0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                se0Var2.p = arrayList;
            }
            arrayList.add(wk4Var);
            st4Var.h.e(false, true);
            st4Var.i = true;
            st4Var.A(true);
            st4Var.E();
            st4Var.i = false;
            st4Var.h = null;
        }
    }
}
