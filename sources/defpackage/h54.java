package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class h54 implements Runnable {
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
    public final i54 x;

    public h54(i54 i54Var) {
        this.x = i54Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] H0 = bm.H0();
        if (H0.length == 0) {
            str = "";
        } else {
            str = H0[0];
        }
        uz6.e0(this.x.R.d1).d2(false, str, this.a, new o62(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        i54 i54Var = this.x;
        n54 n54Var = i54Var.R;
        if (TextUtils.isEmpty(i54Var.O)) {
            gi9 adapter = n54Var.E0.getAdapter();
            f54 f54Var = n54Var.z0;
            if (adapter != f54Var) {
                n54Var.E0.setAdapter(f54Var);
            }
            i54Var.f();
            return;
        }
        int i = i54Var.N + 1;
        i54Var.N = i;
        this.b = i;
        this.a = i54Var.O;
        i54Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        n54Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new v24(this, (byte) 1), new g54(this, (byte) 1));
        } else {
            Utilities.B(new v24(this, (byte) 1), new g54(this, (byte) 2), new g54(this, (byte) 3), new g54(this, (byte) 4), new g54(this, (byte) 5), new g54(this, (byte) 6), new g54(this, (byte) 7));
        }
    }
}
