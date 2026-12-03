package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class ts4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public ju4 c;
    public final bt4 d;

    public ts4(bt4 bt4Var) {
        this.d = bt4Var;
    }

    public final void a() {
        boolean K = bt4.K(3);
        bt4 bt4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + bt4Var);
        }
        if (bt4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + bt4Var.h);
        }
        he0 he0Var = bt4Var.h;
        if (he0Var != null) {
            he0Var.r = false;
            he0Var.d();
            he0 he0Var2 = bt4Var.h;
            ul4 ul4Var = new ul4(bt4Var, (byte) 9);
            ArrayList arrayList = he0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                he0Var2.p = arrayList;
            }
            arrayList.add(ul4Var);
            bt4Var.h.e(false, true);
            bt4Var.i = true;
            bt4Var.A(true);
            bt4Var.E();
            bt4Var.i = false;
            bt4Var.h = null;
        }
    }
}
