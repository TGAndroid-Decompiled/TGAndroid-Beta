package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class j54 implements Runnable {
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
    public final k54 x;

    public j54(k54 k54Var) {
        this.x = k54Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String str;
        String[] G0 = bm.G0();
        if (G0.length == 0) {
            str = "";
        } else {
            str = G0[0];
        }
        sy6.d0(this.x.R.d1).c2(false, str, this.a, new u62(this, z, runnable, (byte) 1), z);
    }

    @Override
    public final void run() {
        k54 k54Var = this.x;
        p54 p54Var = k54Var.R;
        if (TextUtils.isEmpty(k54Var.O)) {
            lg9 adapter = p54Var.E0.getAdapter();
            h54 h54Var = p54Var.z0;
            if (adapter != h54Var) {
                p54Var.E0.setAdapter(h54Var);
            }
            k54Var.f();
            return;
        }
        int i = k54Var.N + 1;
        k54Var.N = i;
        this.b = i;
        this.a = k54Var.O;
        k54Var.E = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        p54Var.H0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.B(new w24(this, (byte) 1), new i54(this, (byte) 1));
        } else {
            Utilities.B(new w24(this, (byte) 1), new i54(this, (byte) 2), new i54(this, (byte) 3), new i54(this, (byte) 4), new i54(this, (byte) 5), new i54(this, (byte) 6), new i54(this, (byte) 7));
        }
    }
}
