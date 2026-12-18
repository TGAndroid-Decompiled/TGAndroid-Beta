package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
public final class t16 {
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

    public t16(Context context, rp2 rp2Var, e85 e85Var, pyc pycVar, Executor executor, ni3 ni3Var, boolean z, boolean z2, boolean z3) {
        this.b = context;
        this.c = rp2Var;
        this.d = e85Var;
        this.e = pycVar;
        this.g = executor;
        this.f = ni3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.a = z2;
        s16 s16Var = new s16(new oe4(e85Var, pycVar, z, z2));
        sparseArray.put(1, s16Var);
        sparseArray.put(4, s16Var);
        sparseArray.put(2, new s16(new yl0(e85Var, pycVar, z3)));
        sparseArray.put(3, new s16(new x2c(e85Var, pycVar)));
    }

    public static im6 a(od8 od8Var, long j, long j2) {
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        return new im6(hm6Var);
    }

    public final void b() {
        nif.q(this.a);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        br4 br4Var = (br4) this.f;
        br4Var.getClass();
        yr5 yr5Var = (yr5) br4Var.b;
        nif.q(yr5Var.k);
        String str = yr5Var.l;
        String valueOf = String.valueOf(yr5Var.c.b());
        sje.a("_HLS_pathway", str);
        sje.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(mp9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        od8 od8Var = new od8(((qa5) this.b).createDataSource(), new ob3(build, 1, null, map, 0L, -1L, null, 0), 8, new ipf((byte) 27));
        p97 p97Var = (p97) this.j;
        p97Var.getClass();
        p97Var.A0(od8Var, (pf9) this.c, 0);
    }

    public final void c() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            s16 s16Var = (s16) sparseArray.get(sparseArray.keyAt(i));
            if (!s16Var.d) {
                s16Var.d = true;
                s16Var.a.l();
                lh3 lh3Var = s16Var.b;
                if (lh3Var != null) {
                    lh3Var.release();
                }
            }
        }
    }

    public final void d(int r19, defpackage.kz4 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t16.d(int, kz4):void");
    }

    public t16(qa5 qa5Var) {
        this.b = qa5Var;
        this.c = new pf9(this, (byte) 14);
        this.d = new fzb(new Handler(ovc.B(), null));
    }
}
