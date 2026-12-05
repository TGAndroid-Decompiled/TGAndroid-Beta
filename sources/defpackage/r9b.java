package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class r9b {
    public final x35 a;
    public final ct8 b = new ct8(this, (byte) 17);
    public final gob c = new gob(new Handler(wjc.z(), null));
    public Uri d;
    public or3 e;
    public xp f;
    public p9b g;
    public gob h;
    public z17 i;
    public boolean j;

    public r9b(x35 x35Var) {
        this.a = x35Var;
    }

    public static ue6 a(q48 q48Var, long j, long j2) {
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        return new ue6(te6Var);
    }

    public final void b() {
        q4f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        or3 or3Var = this.e;
        or3Var.getClass();
        xk5 xk5Var = (xk5) or3Var.a;
        q4f.p(xk5Var.k);
        String str = xk5Var.l;
        String valueOf = String.valueOf(xk5Var.c.b());
        u4e.a("_HLS_pathway", str);
        u4e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(dg9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        q48 q48Var = new q48(this.a.createDataSource(), new m93(build, 1, null, map, 0L, -1L, null, 0), 8, new fff((byte) 26));
        z17 z17Var = this.i;
        z17Var.getClass();
        z17Var.y0(q48Var, this.b, 0);
    }
}
