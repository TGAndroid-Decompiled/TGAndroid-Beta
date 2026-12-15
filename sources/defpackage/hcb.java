package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class hcb {
    public final a65 a;
    public final s89 b = new s89(this, (byte) 14);
    public final crb c = new crb(new Handler(pmc.z(), null));
    public Uri d;
    public pd3 e;
    public kq f;
    public fcb g;
    public crb h;
    public w37 i;
    public boolean j;

    public hcb(a65 a65Var) {
        this.a = a65Var;
    }

    public static ch6 a(y68 y68Var, long j, long j2) {
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        return new ch6(bh6Var);
    }

    public final void b() {
        m7f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        pd3 pd3Var = this.e;
        pd3Var.getClass();
        en5 en5Var = (en5) pd3Var.b;
        m7f.p(en5Var.k);
        String str = en5Var.l;
        String valueOf = String.valueOf(en5Var.c.b());
        u7e.a("_HLS_pathway", str);
        u7e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(oi9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        y68 y68Var = new y68(this.a.createDataSource(), new ia3(build, 1, null, map, 0L, -1L, null, 0), 8, new aif((byte) 26));
        w37 w37Var = this.i;
        w37Var.getClass();
        w37Var.s0(y68Var, this.b, 0);
    }
}
