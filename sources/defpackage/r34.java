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
        String[] G0 = gl.G0();
        if (G0.length == 0) {
            str = "";
        } else {
            str = G0[0];
        }
        ov6.d0(this.x.R.d1).c2(false, str, this.a, new b62(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        s34 s34Var = this.x;
        x34 x34Var = s34Var.R;
        if (TextUtils.isEmpty(s34Var.O)) {
            bc9 adapter = x34Var.E0.getAdapter();
            p34 p34Var = x34Var.z0;
            if (adapter != p34Var) {
                x34Var.E0.setAdapter(p34Var);
            }
            s34Var.f();
            return;
        }
        int i = s34Var.N + 1;
        s34Var.N = i;
        this.b = i;
        this.a = s34Var.O;
        s34Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        x34Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new e14(this, (byte) 1), new q34(this, (byte) 1));
        } else {
            Utilities.B(new e14(this, (byte) 1), new q34(this, (byte) 2), new q34(this, (byte) 3), new q34(this, (byte) 4), new q34(this, (byte) 5), new q34(this, (byte) 6), new q34(this, (byte) 7));
        }
    }
}
