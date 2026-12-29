package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class uu4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public vw4 c;
    public final cv4 d;

    public uu4(cv4 cv4Var) {
        this.d = cv4Var;
    }

    public final void a() {
        boolean K = cv4.K(3);
        cv4 cv4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + cv4Var);
        }
        if (cv4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + cv4Var.h);
        }
        jf0 jf0Var = cv4Var.h;
        if (jf0Var != null) {
            jf0Var.r = false;
            jf0Var.d();
            jf0 jf0Var2 = cv4Var.h;
            al4 al4Var = new al4(cv4Var, (byte) 15);
            ArrayList arrayList = jf0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                jf0Var2.p = arrayList;
            }
            arrayList.add(al4Var);
            cv4Var.h.e(false, true);
            cv4Var.i = true;
            cv4Var.A(true);
            cv4Var.E();
            cv4Var.i = false;
            cv4Var.h = null;
        }
    }
}
