package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class e8b {
    public final o35 a;
    public final v59 b = new v59(this, (byte) 13);
    public final tmb c = new tmb(new Handler(hic.z(), null));
    public Uri d;
    public nz3 e;
    public wp f;
    public c8b g;
    public tmb h;
    public o17 i;
    public boolean j;

    public e8b(o35 o35Var) {
        this.a = o35Var;
    }

    public static je6 a(i38 i38Var, long j, long j2) {
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        return new je6(ie6Var);
    }

    public final void b() {
        w2f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        nz3 nz3Var = this.e;
        nz3Var.getClass();
        pk5 pk5Var = (pk5) nz3Var.b;
        w2f.p(pk5Var.k);
        String str = pk5Var.l;
        String valueOf = String.valueOf(pk5Var.c.b());
        f3e.a("_HLS_pathway", str);
        f3e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(ye9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        i38 i38Var = new i38(this.a.createDataSource(), new m93(build, 1, null, map, 0L, -1L, null, 0), 8, new rdf((byte) 26));
        o17 o17Var = this.i;
        o17Var.getClass();
        o17Var.y0(i38Var, this.b, 0);
    }
}
