package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
public final class bs4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public rt4 c;
    public final js4 d;

    public bs4(js4 js4Var) {
        this.d = js4Var;
    }

    public final void a() {
        boolean K = js4.K(3);
        js4 js4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + js4Var);
        }
        if (js4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + js4Var.h);
        }
        ud0 ud0Var = js4Var.h;
        if (ud0Var != null) {
            ud0Var.r = false;
            ud0Var.d();
            ud0 ud0Var2 = js4Var.h;
            ql4 ql4Var = new ql4(js4Var, (byte) 8);
            ArrayList arrayList = ud0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                ud0Var2.p = arrayList;
            }
            arrayList.add(ql4Var);
            js4Var.h.e(false, true);
            js4Var.i = true;
            js4Var.A(true);
            js4Var.E();
            js4Var.i = false;
            js4Var.h = null;
        }
    }
}
