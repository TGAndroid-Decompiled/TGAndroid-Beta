package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
public final class s26 {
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

    public s26(Context context, lq2 lq2Var, h95 h95Var, fke fkeVar, Executor executor, jj3 jj3Var, boolean z, boolean z2, boolean z3) {
        this.b = context;
        this.c = lq2Var;
        this.d = h95Var;
        this.e = fkeVar;
        this.g = executor;
        this.f = jj3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.a = z2;
        r26 r26Var = new r26(new lf4(h95Var, fkeVar, z, z2));
        sparseArray.put(1, r26Var);
        sparseArray.put(4, r26Var);
        sparseArray.put(2, new r26(new vm0(h95Var, fkeVar, z3)));
        sparseArray.put(3, new r26(new dod(h95Var, fkeVar)));
    }

    public static kn6 a(ye8 ye8Var, long j, long j2) {
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        return new kn6(jn6Var);
    }

    public final void b() {
        i4h.q(this.a);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        zo4 zo4Var = (zo4) this.f;
        zo4Var.getClass();
        ws5 ws5Var = (ws5) zo4Var.b;
        i4h.q(ws5Var.k);
        String str = ws5Var.l;
        String valueOf = String.valueOf(ws5Var.c.b());
        u5g.a("_HLS_pathway", str);
        u5g.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(yq9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        ye8 ye8Var = new ye8(((t55) this.b).createDataSource(), new kc3(build, 1, null, map, 0L, -1L, null, 0), 8, new bbh((byte) 27));
        ta7 ta7Var = (ta7) this.j;
        ta7Var.getClass();
        ta7Var.B0(ye8Var, (qs8) this.c, 0);
    }

    public final void c() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            r26 r26Var = (r26) sparseArray.get(sparseArray.keyAt(i));
            if (!r26Var.d) {
                r26Var.d = true;
                r26Var.a.l();
                hi3 hi3Var = r26Var.b;
                if (hi3Var != null) {
                    hi3Var.release();
                }
            }
        }
    }

    public final void d(int r19, defpackage.j05 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s26.d(int, j05):void");
    }

    public s26(t55 t55Var) {
        this.b = t55Var;
        this.c = new qs8(this, (byte) 18);
        this.d = new a1c(new Handler(ghe.B(), null));
    }
}
