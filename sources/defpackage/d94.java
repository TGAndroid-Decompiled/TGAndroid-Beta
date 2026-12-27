package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class d94 implements Runnable {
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
    public final e94 x;

    public d94(e94 e94Var) {
        this.x = e94Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] H0 = an.H0();
        if (H0.length == 0) {
            str = "";
        } else {
            str = H0[0];
        }
        q57.e0(this.x.U.g1).d2(false, str, this.a, new m82(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        e94 e94Var = this.x;
        j94 j94Var = e94Var.U;
        if (TextUtils.isEmpty(e94Var.R)) {
            to9 adapter = j94Var.H0.getAdapter();
            b94 b94Var = j94Var.C0;
            if (adapter != b94Var) {
                j94Var.H0.setAdapter(b94Var);
            }
            e94Var.f();
            return;
        }
        int i = e94Var.Q + 1;
        e94Var.Q = i;
        this.b = i;
        this.a = e94Var.R;
        e94Var.H = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        j94Var.K0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new s64(this, (byte) 1), new c94(this, (byte) 1));
        } else {
            Utilities.B(new s64(this, (byte) 1), new c94(this, (byte) 2), new c94(this, (byte) 3), new c94(this, (byte) 4), new c94(this, (byte) 5), new c94(this, (byte) 6), new c94(this, (byte) 7));
        }
    }
}
