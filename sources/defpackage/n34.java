package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class n34 implements Runnable {
    public String a;
    public int b;
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList(0);
    public final ArrayList s = new ArrayList(0);
    public final LongSparseArray w = new LongSparseArray(0);
    public final o34 x;

    public n34(o34 o34Var) {
        this.x = o34Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] F0 = hm.F0();
        if (F0.length == 0) {
            str = "";
        } else {
            str = F0[0];
        }
        iu6.d0(this.x.R.d1).c2(false, str, this.a, new f62(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        o34 o34Var = this.x;
        t34 t34Var = o34Var.R;
        if (TextUtils.isEmpty(o34Var.O)) {
            aa9 adapter = t34Var.E0.getAdapter();
            l34 l34Var = t34Var.z0;
            if (adapter != l34Var) {
                t34Var.E0.setAdapter(l34Var);
            }
            o34Var.f();
            return;
        }
        int i = o34Var.N + 1;
        o34Var.N = i;
        this.b = i;
        this.a = o34Var.O;
        o34Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        t34Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new a14(this, (byte) 1), new m34(this, (byte) 1));
        } else {
            Utilities.B(new a14(this, (byte) 1), new m34(this, (byte) 2), new m34(this, (byte) 3), new m34(this, (byte) 4), new m34(this, (byte) 5), new m34(this, (byte) 6), new m34(this, (byte) 7));
        }
    }
}
