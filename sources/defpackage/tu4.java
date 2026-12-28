package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class tu4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public uw4 c;
    public final bv4 d;

    public tu4(bv4 bv4Var) {
        this.d = bv4Var;
    }

    public final void a() {
        boolean K = bv4.K(3);
        bv4 bv4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + bv4Var);
        }
        if (bv4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + bv4Var.h);
        }
        jf0 jf0Var = bv4Var.h;
        if (jf0Var != null) {
            jf0Var.r = false;
            jf0Var.d();
            jf0 jf0Var2 = bv4Var.h;
            zk4 zk4Var = new zk4(bv4Var, (byte) 15);
            ArrayList arrayList = jf0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                jf0Var2.p = arrayList;
            }
            arrayList.add(zk4Var);
            bv4Var.h.e(false, true);
            bv4Var.i = true;
            bv4Var.A(true);
            bv4Var.E();
            bv4Var.i = false;
            bv4Var.h = null;
        }
    }
}
