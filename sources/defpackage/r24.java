package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class r24 implements Runnable {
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
    public final s24 x;

    public r24(s24 s24Var) {
        this.x = s24Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] G0 = gl.G0();
        if (G0.length == 0) {
            str = "";
        } else {
            str = G0[0];
        }
        ot6.d0(this.x.R.d1).c2(false, str, this.a, new k52(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        s24 s24Var = this.x;
        x24 x24Var = s24Var.R;
        if (TextUtils.isEmpty(s24Var.O)) {
            r99 adapter = x24Var.E0.getAdapter();
            p24 p24Var = x24Var.z0;
            if (adapter != p24Var) {
                x24Var.E0.setAdapter(p24Var);
            }
            s24Var.f();
            return;
        }
        int i = s24Var.N + 1;
        s24Var.N = i;
        this.b = i;
        this.a = s24Var.O;
        s24Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        x24Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new e04(this, (byte) 1), new q24(this, (byte) 1));
        } else {
            Utilities.B(new e04(this, (byte) 1), new q24(this, (byte) 2), new q24(this, (byte) 3), new q24(this, (byte) 4), new q24(this, (byte) 5), new q24(this, (byte) 6), new q24(this, (byte) 7));
        }
    }
}
