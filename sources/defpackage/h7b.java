package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class h7b {
    public final t25 a;
    public final nu8 b = new nu8(this, (byte) 16);
    public final wlb c = new wlb(new Handler(ghc.z(), null));
    public Uri d;
    public sq3 e;
    public jp f;
    public f7b g;
    public wlb h;
    public u07 i;
    public boolean j;

    public h7b(t25 t25Var) {
        this.a = t25Var;
    }

    public static od6 a(o28 o28Var, long j, long j2) {
        nd6 nd6Var = new nd6(o28Var.a, o28Var.b, j);
        x6b x6bVar = o28Var.d;
        nd6Var.d = x6bVar.c;
        nd6Var.e = x6bVar.d;
        nd6Var.f = j2;
        nd6Var.g = x6bVar.b;
        return new od6(nd6Var);
    }

    public final void b() {
        u1f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        sq3 sq3Var = this.e;
        sq3Var.getClass();
        uj5 uj5Var = (uj5) sq3Var.a;
        u1f.p(uj5Var.k);
        String str = uj5Var.l;
        String valueOf = String.valueOf(uj5Var.c.b());
        b2e.a("_HLS_pathway", str);
        b2e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(ee9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        o28 o28Var = new o28(this.a.createDataSource(), new t83(build, 1, null, map, 0L, -1L, null, 0), 8, new ncf((byte) 26));
        u07 u07Var = this.i;
        u07Var.getClass();
        u07Var.x0(o28Var, this.b, 0);
    }
}
