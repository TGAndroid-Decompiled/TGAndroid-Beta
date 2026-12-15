package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class jcb {
    public final c65 a;
    public final u89 b = new u89(this, (byte) 14);
    public final erb c = new erb(new Handler(smc.z(), null));
    public Uri d;
    public pd3 e;
    public kq f;
    public hcb g;
    public erb h;
    public y37 i;
    public boolean j;

    public jcb(c65 c65Var) {
        this.a = c65Var;
    }

    public static eh6 a(a78 a78Var, long j, long j2) {
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        return new eh6(dh6Var);
    }

    public final void b() {
        o7f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        pd3 pd3Var = this.e;
        pd3Var.getClass();
        gn5 gn5Var = (gn5) pd3Var.b;
        o7f.p(gn5Var.k);
        String str = gn5Var.l;
        String valueOf = String.valueOf(gn5Var.c.b());
        w7e.a("_HLS_pathway", str);
        w7e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(qi9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        a78 a78Var = new a78(this.a.createDataSource(), new ia3(build, 1, null, map, 0L, -1L, null, 0), 8, new cif((byte) 26));
        y37 y37Var = this.i;
        y37Var.getClass();
        y37Var.s0(a78Var, this.b, 0);
    }
}
