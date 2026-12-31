package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class gs4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public fu4 c;
    public final os4 d;

    public gs4(os4 os4Var) {
        this.d = os4Var;
    }

    public final void a() {
        boolean K = os4.K(3);
        os4 os4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + os4Var);
        }
        if (os4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + os4Var.h);
        }
        df0 df0Var = os4Var.h;
        if (df0Var != null) {
            df0Var.r = false;
            df0Var.d();
            df0 df0Var2 = os4Var.h;
            lj4 lj4Var = new lj4(os4Var, (byte) 12);
            ArrayList arrayList = df0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                df0Var2.p = arrayList;
            }
            arrayList.add(lj4Var);
            os4Var.h.e(false, true);
            os4Var.i = true;
            os4Var.A(true);
            os4Var.E();
            os4Var.i = false;
            os4Var.h = null;
        }
    }
}
