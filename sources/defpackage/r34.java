package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class r34 implements Runnable {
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
    public final s34 x;

    public r34(s34 s34Var) {
        this.x = s34Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] H0 = pm.H0();
        if (H0.length == 0) {
            str = "";
        } else {
            str = H0[0];
        }
        cw6.e0(this.x.U.g1).d2(false, str, this.a, new j52(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        s34 s34Var = this.x;
        w34 w34Var = s34Var.U;
        if (TextUtils.isEmpty(s34Var.R)) {
            vb9 adapter = w34Var.H0.getAdapter();
            p34 p34Var = w34Var.C0;
            if (adapter != p34Var) {
                w34Var.H0.setAdapter(p34Var);
            }
            s34Var.f();
            return;
        }
        int i = s34Var.Q + 1;
        s34Var.Q = i;
        this.b = i;
        this.a = s34Var.R;
        s34Var.H = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        w34Var.K0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.C(new s14(this, (byte) 1), new q34(this, (byte) 1));
        } else {
            Utilities.C(new s14(this, (byte) 1), new q34(this, (byte) 2), new q34(this, (byte) 3), new q34(this, (byte) 4), new q34(this, (byte) 5), new q34(this, (byte) 6), new q34(this, (byte) 7));
        }
    }
}
