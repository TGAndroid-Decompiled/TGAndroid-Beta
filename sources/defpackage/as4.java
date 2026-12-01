package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class as4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public qt4 c;
    public final is4 d;

    public as4(is4 is4Var) {
        this.d = is4Var;
    }

    public final void a() {
        boolean K = is4.K(3);
        is4 is4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + is4Var);
        }
        if (is4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + is4Var.h);
        }
        ud0 ud0Var = is4Var.h;
        if (ud0Var != null) {
            ud0Var.r = false;
            ud0Var.d();
            ud0 ud0Var2 = is4Var.h;
            lj4 lj4Var = new lj4(is4Var, (byte) 10);
            ArrayList arrayList = ud0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                ud0Var2.p = arrayList;
            }
            arrayList.add(lj4Var);
            is4Var.h.e(false, true);
            is4Var.i = true;
            is4Var.A(true);
            is4Var.E();
            is4Var.i = false;
            is4Var.h = null;
        }
    }
}
