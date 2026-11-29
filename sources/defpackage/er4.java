package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class er4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public us4 c;
    public final mr4 d;

    public er4(mr4 mr4Var) {
        this.d = mr4Var;
    }

    public final void a() {
        boolean K = mr4.K(3);
        mr4 mr4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + mr4Var);
        }
        if (mr4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + mr4Var.h);
        }
        ke0 ke0Var = mr4Var.h;
        if (ke0Var != null) {
            ke0Var.r = false;
            ke0Var.d();
            ke0 ke0Var2 = mr4Var.h;
            qi4 qi4Var = new qi4(mr4Var, (byte) 10);
            ArrayList arrayList = ke0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                ke0Var2.p = arrayList;
            }
            arrayList.add(qi4Var);
            mr4Var.h.e(false, true);
            mr4Var.i = true;
            mr4Var.A(true);
            mr4Var.E();
            mr4Var.i = false;
            mr4Var.h = null;
        }
    }
}
