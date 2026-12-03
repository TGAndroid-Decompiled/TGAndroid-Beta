package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class d8b {
    public final n35 a;
    public final u59 b = new u59(this, (byte) 13);
    public final smb c = new smb(new Handler(gic.z(), null));
    public Uri d;
    public nz3 e;
    public wp f;
    public b8b g;
    public smb h;
    public n17 i;
    public boolean j;

    public d8b(n35 n35Var) {
        this.a = n35Var;
    }

    public static ie6 a(h38 h38Var, long j, long j2) {
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        return new ie6(he6Var);
    }

    public final void b() {
        v2f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        nz3 nz3Var = this.e;
        nz3Var.getClass();
        ok5 ok5Var = (ok5) nz3Var.b;
        v2f.p(ok5Var.k);
        String str = ok5Var.l;
        String valueOf = String.valueOf(ok5Var.c.b());
        e3e.a("_HLS_pathway", str);
        e3e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(xe9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        h38 h38Var = new h38(this.a.createDataSource(), new m93(build, 1, null, map, 0L, -1L, null, 0), 8, new qdf((byte) 26));
        n17 n17Var = this.i;
        n17Var.getClass();
        n17Var.y0(h38Var, this.b, 0);
    }
}
