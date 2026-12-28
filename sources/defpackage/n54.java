package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class n54 implements Runnable {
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
    public final o54 x;

    public n54(o54 o54Var) {
        this.x = o54Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] H0 = nm.H0();
        if (H0.length == 0) {
            str = "";
        } else {
            str = H0[0];
        }
        sy6.e0(this.x.U.g1).d2(false, str, this.a, new m62(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        o54 o54Var = this.x;
        t54 t54Var = o54Var.U;
        if (TextUtils.isEmpty(o54Var.R)) {
            of9 adapter = t54Var.H0.getAdapter();
            l54 l54Var = t54Var.C0;
            if (adapter != l54Var) {
                t54Var.H0.setAdapter(l54Var);
            }
            o54Var.f();
            return;
        }
        int i = o54Var.Q + 1;
        o54Var.Q = i;
        this.b = i;
        this.a = o54Var.R;
        o54Var.H = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        t54Var.K0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.C(new l34(this, (byte) 1), new m54(this, (byte) 1));
        } else {
            Utilities.C(new l34(this, (byte) 1), new m54(this, (byte) 2), new m54(this, (byte) 3), new m54(this, (byte) 4), new m54(this, (byte) 5), new m54(this, (byte) 6), new m54(this, (byte) 7));
        }
    }
}
