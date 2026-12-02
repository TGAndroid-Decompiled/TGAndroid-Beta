package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class l44 implements Runnable {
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
    public final m44 x;

    public l44(m44 m44Var) {
        this.x = m44Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] G0 = ol.G0();
        if (G0.length == 0) {
            str = "";
        } else {
            str = G0[0];
        }
        hw6.d0(this.x.R.d1).c2(false, str, this.a, new o62(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        m44 m44Var = this.x;
        r44 r44Var = m44Var.R;
        if (TextUtils.isEmpty(m44Var.O)) {
            sc9 adapter = r44Var.E0.getAdapter();
            j44 j44Var = r44Var.z0;
            if (adapter != j44Var) {
                r44Var.E0.setAdapter(j44Var);
            }
            m44Var.f();
            return;
        }
        int i = m44Var.N + 1;
        m44Var.N = i;
        this.b = i;
        this.a = m44Var.O;
        m44Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        r44Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new y14(this, (byte) 1), new k44(this, (byte) 1));
        } else {
            Utilities.B(new y14(this, (byte) 1), new k44(this, (byte) 2), new k44(this, (byte) 3), new k44(this, (byte) 4), new k44(this, (byte) 5), new k44(this, (byte) 6), new k44(this, (byte) 7));
        }
    }
}
