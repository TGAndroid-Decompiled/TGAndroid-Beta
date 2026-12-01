package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class l7b {
    public final t25 a;
    public final ru8 b = new ru8(this, (byte) 16);
    public final amb c = new amb(new Handler(mhc.z(), null));
    public Uri d;
    public sq3 e;
    public jp f;
    public j7b g;
    public amb h;
    public u07 i;
    public boolean j;

    public l7b(t25 t25Var) {
        this.a = t25Var;
    }

    public static od6 a(s28 s28Var, long j, long j2) {
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        return new od6(nd6Var);
    }

    public final void b() {
        y1f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        sq3 sq3Var = this.e;
        sq3Var.getClass();
        uj5 uj5Var = (uj5) sq3Var.a;
        y1f.p(uj5Var.k);
        String str = uj5Var.l;
        String valueOf = String.valueOf(uj5Var.c.b());
        f2e.a("_HLS_pathway", str);
        f2e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(ie9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        s28 s28Var = new s28(this.a.createDataSource(), new t83(build, 1, null, map, 0L, -1L, null, 0), 8, new rcf((byte) 26));
        u07 u07Var = this.i;
        u07Var.getClass();
        u07Var.x0(s28Var, this.b, 0);
    }
}
