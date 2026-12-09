package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class vab {
    public final c35 a;
    public final n19 b = new n19(this, (byte) 16);
    public final kpb c = new kpb(new Handler(wkc.z(), null));
    public Uri d;
    public tm4 e;
    public jq f;
    public tab g;
    public kpb h;
    public j37 i;
    public boolean j;

    public vab(c35 c35Var) {
        this.a = c35Var;
    }

    public static eg6 a(e68 e68Var, long j, long j2) {
        dg6 dg6Var = new dg6(e68Var.a, e68Var.b, j);
        mab mabVar = e68Var.d;
        dg6Var.d = mabVar.c;
        dg6Var.e = mabVar.d;
        dg6Var.f = j2;
        dg6Var.g = mabVar.b;
        return new eg6(dg6Var);
    }

    public final void b() {
        p5f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        tm4 tm4Var = this.e;
        tm4Var.getClass();
        hm5 hm5Var = (hm5) tm4Var.b;
        p5f.p(hm5Var.k);
        String str = hm5Var.l;
        String valueOf = String.valueOf(hm5Var.c.b());
        s5e.a("_HLS_pathway", str);
        s5e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(rh9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        e68 e68Var = new e68(this.a.createDataSource(), new w93(build, 1, null, map, 0L, -1L, null, 0), 8, new egf((byte) 26));
        j37 j37Var = this.i;
        j37Var.getClass();
        j37Var.y0(e68Var, this.b, 0);
    }
}
