package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class f6b {
    public final n25 a;
    public final d39 b = new d39(this, (byte) 14);
    public final ukb c = new ukb(new Handler(egc.z(), null));
    public Uri d;
    public zh4 e;
    public kp f;
    public d6b g;
    public ukb h;
    public wz6 i;
    public boolean j;

    public f6b(n25 n25Var) {
        this.a = n25Var;
    }

    public static rc6 a(n18 n18Var, long j, long j2) {
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        return new rc6(qc6Var);
    }

    public final void b() {
        u0f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        zh4 zh4Var = this.e;
        zh4Var.getClass();
        xi5 xi5Var = (xi5) zh4Var.b;
        u0f.p(xi5Var.k);
        String str = xi5Var.l;
        String valueOf = String.valueOf(xi5Var.c.b());
        x0e.a("_HLS_pathway", str);
        x0e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(dd9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        n18 n18Var = new n18(this.a.createDataSource(), new z73(build, 1, null, map, 0L, -1L, null, 0), 8, new obf((byte) 26));
        wz6 wz6Var = this.i;
        wz6Var.getClass();
        wz6Var.t0(n18Var, this.b, 0);
    }
}
