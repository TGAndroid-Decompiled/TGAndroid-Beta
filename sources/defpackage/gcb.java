package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class gcb {
    public final z55 a;
    public final r89 b = new r89(this, (byte) 14);
    public final yqb c = new yqb(new Handler(nmc.z(), null));
    public Uri d;
    public pd3 e;
    public kq f;
    public ecb g;
    public yqb h;
    public v37 i;
    public boolean j;

    public gcb(z55 z55Var) {
        this.a = z55Var;
    }

    public static bh6 a(x68 x68Var, long j, long j2) {
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        return new bh6(ah6Var);
    }

    public final void b() {
        k7f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        pd3 pd3Var = this.e;
        pd3Var.getClass();
        dn5 dn5Var = (dn5) pd3Var.b;
        k7f.p(dn5Var.k);
        String str = dn5Var.l;
        String valueOf = String.valueOf(dn5Var.c.b());
        s7e.a("_HLS_pathway", str);
        s7e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(ni9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        x68 x68Var = new x68(this.a.createDataSource(), new ia3(build, 1, null, map, 0L, -1L, null, 0), 8, new yhf((byte) 26));
        v37 v37Var = this.i;
        v37Var.getClass();
        v37Var.s0(x68Var, this.b, 0);
    }
}
