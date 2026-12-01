package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class k7b {
    public final u25 a;
    public final qu8 b = new qu8(this, (byte) 16);
    public final zlb c = new zlb(new Handler(jhc.z(), null));
    public Uri d;
    public tq3 e;
    public jp f;
    public i7b g;
    public zlb h;
    public v07 i;
    public boolean j;

    public k7b(u25 u25Var) {
        this.a = u25Var;
    }

    public static pd6 a(r28 r28Var, long j, long j2) {
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        return new pd6(od6Var);
    }

    public final void b() {
        x1f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        tq3 tq3Var = this.e;
        tq3Var.getClass();
        vj5 vj5Var = (vj5) tq3Var.a;
        x1f.p(vj5Var.k);
        String str = vj5Var.l;
        String valueOf = String.valueOf(vj5Var.c.b());
        e2e.a("_HLS_pathway", str);
        e2e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(he9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        r28 r28Var = new r28(this.a.createDataSource(), new t83(build, 1, null, map, 0L, -1L, null, 0), 8, new qcf((byte) 26));
        v07 v07Var = this.i;
        v07Var.getClass();
        v07Var.x0(r28Var, this.b, 0);
    }
}
