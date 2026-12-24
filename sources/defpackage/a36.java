package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
public final class a36 {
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

    public a36(Context context, tq2 tq2Var, n95 n95Var, a1d a1dVar, Executor executor, sj3 sj3Var, boolean z, boolean z2, boolean z3) {
        this.b = context;
        this.c = tq2Var;
        this.d = n95Var;
        this.e = a1dVar;
        this.g = executor;
        this.f = sj3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.a = z2;
        z26 z26Var = new z26(new sf4(n95Var, a1dVar, z, z2));
        sparseArray.put(1, z26Var);
        sparseArray.put(4, z26Var);
        sparseArray.put(2, new z26(new zm0(n95Var, a1dVar, z3)));
        sparseArray.put(3, new z26(new y4c(n95Var, a1dVar)));
    }

    public static rn6 a(df8 df8Var, long j, long j2) {
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        return new rn6(qn6Var);
    }

    public final void b() {
        alf.q(this.a);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        up4 up4Var = (up4) this.f;
        up4Var.getClass();
        ft5 ft5Var = (ft5) up4Var.b;
        alf.q(ft5Var.k);
        String str = ft5Var.l;
        String valueOf = String.valueOf(ft5Var.c.b());
        ime.a("_HLS_pathway", str);
        ime.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(er9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        df8 df8Var = new df8(((g75) this.b).createDataSource(), new sc3(build, 1, null, map, 0L, -1L, null, 0), 8, new vrf((byte) 27));
        bb7 bb7Var = (bb7) this.j;
        bb7Var.getClass();
        bb7Var.C0(df8Var, (zp8) this.c, 0);
    }

    public final void c() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            z26 z26Var = (z26) sparseArray.get(sparseArray.keyAt(i));
            if (!z26Var.d) {
                z26Var.d = true;
                z26Var.a.l();
                qi3 qi3Var = z26Var.b;
                if (qi3Var != null) {
                    qi3Var.release();
                }
            }
        }
    }

    public final void d(int r19, defpackage.p05 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a36.d(int, p05):void");
    }

    public a36(g75 g75Var) {
        this.b = g75Var;
        this.c = new zp8(this, (byte) 23);
        this.d = new h1c(new Handler(ayc.B(), null));
    }
}
