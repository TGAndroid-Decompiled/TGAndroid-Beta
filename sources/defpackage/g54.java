package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class g54 implements Runnable {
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
    public final h54 x;

    public g54(h54 h54Var) {
        this.x = h54Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] G0 = bm.G0();
        if (G0.length == 0) {
            str = "";
        } else {
            str = G0[0];
        }
        my6.d0(this.x.R.d1).c2(false, str, this.a, new u62(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        h54 h54Var = this.x;
        m54 m54Var = h54Var.R;
        if (TextUtils.isEmpty(h54Var.O)) {
            fg9 adapter = m54Var.E0.getAdapter();
            e54 e54Var = m54Var.z0;
            if (adapter != e54Var) {
                m54Var.E0.setAdapter(e54Var);
            }
            h54Var.f();
            return;
        }
        int i = h54Var.N + 1;
        h54Var.N = i;
        this.b = i;
        this.a = h54Var.O;
        h54Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        m54Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new t24(this, (byte) 1), new f54(this, (byte) 1));
        } else {
            Utilities.B(new t24(this, (byte) 1), new f54(this, (byte) 2), new f54(this, (byte) 3), new f54(this, (byte) 4), new f54(this, (byte) 5), new f54(this, (byte) 6), new f54(this, (byte) 7));
        }
    }
}
