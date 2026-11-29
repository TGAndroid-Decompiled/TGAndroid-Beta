package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class g5b {
    public final ux4 a;
    public final e29 b = new e29(this, (byte) 14);
    public final xjb c = new xjb(new Handler(ifc.z(), null));
    public Uri d;
    public ci4 e;
    public kq f;
    public d5b g;
    public xjb h;
    public oz6 i;
    public boolean j;

    public g5b(ux4 ux4Var) {
        this.a = ux4Var;
    }

    public static ic6 a(s08 s08Var, long j, long j2) {
        hc6 hc6Var = new hc6(s08Var.a, s08Var.b, j);
        v4b v4bVar = s08Var.d;
        hc6Var.d = v4bVar.c;
        hc6Var.e = v4bVar.d;
        hc6Var.f = j2;
        hc6Var.g = v4bVar.b;
        return new ic6(hc6Var);
    }

    public final void b() {
        kze.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        ci4 ci4Var = this.e;
        ci4Var.getClass();
        oi5 oi5Var = (oi5) ci4Var.b;
        kze.p(oi5Var.k);
        String str = oi5Var.l;
        String valueOf = String.valueOf(oi5Var.c.b());
        qzd.a("_HLS_pathway", str);
        qzd.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(gc9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        s08 s08Var = new s08(this.a.createDataSource(), new v83(build, 1, null, map, 0L, -1L, null, 0), 8, new iaf((byte) 26));
        oz6 oz6Var = this.i;
        oz6Var.getClass();
        oz6Var.t0(s08Var, this.b, 0);
    }
}
