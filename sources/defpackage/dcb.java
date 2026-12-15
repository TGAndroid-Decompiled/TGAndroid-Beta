package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class dcb {
    public final x55 a;
    public final o89 b = new o89(this, (byte) 14);
    public final rqb c = new rqb(new Handler(gmc.z(), null));
    public Uri d;
    public pd3 e;
    public kq f;
    public bcb g;
    public rqb h;
    public s37 i;
    public boolean j;

    public dcb(x55 x55Var) {
        this.a = x55Var;
    }

    public static zg6 a(u68 u68Var, long j, long j2) {
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        return new zg6(yg6Var);
    }

    public final void b() {
        a7f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        pd3 pd3Var = this.e;
        pd3Var.getClass();
        bn5 bn5Var = (bn5) pd3Var.b;
        a7f.p(bn5Var.k);
        String str = bn5Var.l;
        String valueOf = String.valueOf(bn5Var.c.b());
        i7e.a("_HLS_pathway", str);
        i7e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(ki9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        u68 u68Var = new u68(this.a.createDataSource(), new ia3(build, 1, null, map, 0L, -1L, null, 0), 8, new ohf((byte) 26));
        s37 s37Var = this.i;
        s37Var.getClass();
        s37Var.s0(u68Var, this.b, 0);
    }
}
