package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class e8b {
    public final p35 a;
    public final v59 b = new v59(this, (byte) 13);
    public final tmb c = new tmb(new Handler(hic.z(), null));
    public Uri d;
    public oz3 e;
    public xp f;
    public c8b g;
    public tmb h;
    public p17 i;
    public boolean j;

    public e8b(p35 p35Var) {
        this.a = p35Var;
    }

    public static ke6 a(i38 i38Var, long j, long j2) {
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        return new ke6(je6Var);
    }

    public final void b() {
        v2f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        oz3 oz3Var = this.e;
        oz3Var.getClass();
        qk5 qk5Var = (qk5) oz3Var.b;
        v2f.p(qk5Var.k);
        String str = qk5Var.l;
        String valueOf = String.valueOf(qk5Var.c.b());
        e3e.a("_HLS_pathway", str);
        e3e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(ye9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        i38 i38Var = new i38(this.a.createDataSource(), new n93(build, 1, null, map, 0L, -1L, null, 0), 8, new qdf((byte) 26));
        p17 p17Var = this.i;
        p17Var.getClass();
        p17Var.y0(i38Var, this.b, 0);
    }
}
