package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class m44 implements Runnable {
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
    public final n44 x;

    public m44(n44 n44Var) {
        this.x = n44Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] G0 = pl.G0();
        if (G0.length == 0) {
            str = "";
        } else {
            str = G0[0];
        }
        sw6.d0(this.x.R.d1).c2(false, str, this.a, new o62(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        n44 n44Var = this.x;
        s44 s44Var = n44Var.R;
        if (TextUtils.isEmpty(n44Var.O)) {
            yd9 adapter = s44Var.E0.getAdapter();
            k44 k44Var = s44Var.z0;
            if (adapter != k44Var) {
                s44Var.E0.setAdapter(k44Var);
            }
            n44Var.f();
            return;
        }
        int i = n44Var.N + 1;
        n44Var.N = i;
        this.b = i;
        this.a = n44Var.O;
        n44Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        s44Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new z14(this, (byte) 1), new l44(this, (byte) 1));
        } else {
            Utilities.B(new z14(this, (byte) 1), new l44(this, (byte) 2), new l44(this, (byte) 3), new l44(this, (byte) 4), new l44(this, (byte) 5), new l44(this, (byte) 6), new l44(this, (byte) 7));
        }
    }
}
