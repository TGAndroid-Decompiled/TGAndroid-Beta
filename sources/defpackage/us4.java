package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class us4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public ku4 c;
    public final ct4 d;

    public us4(ct4 ct4Var) {
        this.d = ct4Var;
    }

    public final void a() {
        boolean K = ct4.K(3);
        ct4 ct4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + ct4Var);
        }
        if (ct4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + ct4Var.h);
        }
        he0 he0Var = ct4Var.h;
        if (he0Var != null) {
            he0Var.r = false;
            he0Var.d();
            he0 he0Var2 = ct4Var.h;
            vl4 vl4Var = new vl4(ct4Var, (byte) 9);
            ArrayList arrayList = he0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                he0Var2.p = arrayList;
            }
            arrayList.add(vl4Var);
            ct4Var.h.e(false, true);
            ct4Var.i = true;
            ct4Var.A(true);
            ct4Var.E();
            ct4Var.i = false;
            ct4Var.h = null;
        }
    }
}
