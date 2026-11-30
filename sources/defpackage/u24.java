package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class u24 implements Runnable {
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
    public final v24 x;

    public u24(v24 v24Var) {
        this.x = v24Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] G0 = hl.G0();
        if (G0.length == 0) {
            str = "";
        } else {
            str = G0[0];
        }
        qu6.d0(this.x.R.d1).c2(false, str, this.a, new j52(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        v24 v24Var = this.x;
        a34 a34Var = v24Var.R;
        if (TextUtils.isEmpty(v24Var.O)) {
            xa9 adapter = a34Var.E0.getAdapter();
            s24 s24Var = a34Var.z0;
            if (adapter != s24Var) {
                a34Var.E0.setAdapter(s24Var);
            }
            v24Var.f();
            return;
        }
        int i = v24Var.N + 1;
        v24Var.N = i;
        this.b = i;
        this.a = v24Var.O;
        v24Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        a34Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new h04(this, (byte) 1), new t24(this, (byte) 1));
        } else {
            Utilities.B(new h04(this, (byte) 1), new t24(this, (byte) 2), new t24(this, (byte) 3), new t24(this, (byte) 4), new t24(this, (byte) 5), new t24(this, (byte) 6), new t24(this, (byte) 7));
        }
    }
}
