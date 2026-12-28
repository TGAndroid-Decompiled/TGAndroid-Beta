package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
public final class cx5 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public cx5(Context context, wn2 wn2Var, f55 f55Var, qaf qafVar, Executor executor, og3 og3Var, boolean z, boolean z2, boolean z3) {
        this.b = context;
        this.c = wn2Var;
        this.d = f55Var;
        this.e = qafVar;
        this.g = executor;
        this.f = og3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.a = z2;
        bx5 bx5Var = new bx5(new vb4(f55Var, qafVar, z, z2));
        sparseArray.put(1, bx5Var);
        sparseArray.put(4, bx5Var);
        sparseArray.put(2, new bx5(new zl0(f55Var, qafVar, z3)));
        sparseArray.put(3, new bx5(new pfe(f55Var, qafVar)));
    }

    public static eh6 a(e78 e78Var, long j, long j2) {
        dh6 dh6Var = new dh6(e78Var.a, e78Var.b, j);
        cab cabVar = e78Var.d;
        dh6Var.d = cabVar.c;
        dh6Var.e = cabVar.d;
        dh6Var.f = j2;
        dh6Var.g = cabVar.b;
        return new eh6(dh6Var);
    }

    public final void b() {
        evh.q(this.a);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        yd3 yd3Var = (yd3) this.f;
        yd3Var.getClass();
        hn5 hn5Var = (hn5) yd3Var.b;
        evh.q(hn5Var.k);
        String str = hn5Var.l;
        String valueOf = String.valueOf(hn5Var.c.b());
        ebh.a("_HLS_pathway", str);
        ebh.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(th9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        e78 e78Var = new e78(((s15) this.b).createDataSource(), new n93(build, 1, null, map, 0L, -1L, null, 0), 8, new egi((byte) 27));
        w37 w37Var = (w37) this.j;
        w37Var.getClass();
        w37Var.q0(e78Var, (q19) this.c, 0);
    }

    public final void c() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            bx5 bx5Var = (bx5) sparseArray.get(sparseArray.keyAt(i));
            if (!bx5Var.d) {
                bx5Var.d = true;
                bx5Var.a.l();
                mf3 mf3Var = bx5Var.b;
                if (mf3Var != null) {
                    mf3Var.release();
                }
            }
        }
    }

    public final void d(int r19, defpackage.jw4 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx5.d(int, jw4):void");
    }

    public cx5(s15 s15Var) {
        this.b = s15Var;
        this.c = new q19(this, (byte) 17);
        this.d = new cpb(new Handler(t7f.B(), null));
    }
}
