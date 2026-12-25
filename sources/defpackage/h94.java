package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class h94 implements Runnable {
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
    public final i94 x;

    public h94(i94 i94Var) {
        this.x = i94Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] H0 = cn.H0();
        if (H0.length == 0) {
            str = "";
        } else {
            str = H0[0];
        }
        i57.e0(this.x.U.g1).d2(false, str, this.a, new r82(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        i94 i94Var = this.x;
        n94 n94Var = i94Var.U;
        if (TextUtils.isEmpty(i94Var.R)) {
            zn9 adapter = n94Var.H0.getAdapter();
            f94 f94Var = n94Var.C0;
            if (adapter != f94Var) {
                n94Var.H0.setAdapter(f94Var);
            }
            i94Var.f();
            return;
        }
        int i = i94Var.Q + 1;
        i94Var.Q = i;
        this.b = i;
        this.a = i94Var.R;
        i94Var.H = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        n94Var.K0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new w64(this, (byte) 1), new g94(this, (byte) 1));
        } else {
            Utilities.B(new w64(this, (byte) 1), new g94(this, (byte) 2), new g94(this, (byte) 3), new g94(this, (byte) 4), new g94(this, (byte) 5), new g94(this, (byte) 6), new g94(this, (byte) 7));
        }
    }
}
