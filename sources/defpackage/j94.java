package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class j94 implements Runnable {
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
    public final k94 x;

    public j94(k94 k94Var) {
        this.x = k94Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] H0 = cn.H0();
        if (H0.length == 0) {
            str = "";
        } else {
            str = H0[0];
        }
        x57.e0(this.x.U.g1).d2(false, str, this.a, new t82(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        k94 k94Var = this.x;
        p94 p94Var = k94Var.U;
        if (TextUtils.isEmpty(k94Var.R)) {
            zo9 adapter = p94Var.H0.getAdapter();
            h94 h94Var = p94Var.C0;
            if (adapter != h94Var) {
                p94Var.H0.setAdapter(h94Var);
            }
            k94Var.f();
            return;
        }
        int i = k94Var.Q + 1;
        k94Var.Q = i;
        this.b = i;
        this.a = k94Var.R;
        k94Var.H = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        p94Var.K0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new y64(this, (byte) 1), new i94(this, (byte) 1));
        } else {
            Utilities.B(new y64(this, (byte) 1), new i94(this, (byte) 2), new i94(this, (byte) 3), new i94(this, (byte) 4), new i94(this, (byte) 5), new i94(this, (byte) 6), new i94(this, (byte) 7));
        }
    }
}
