package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class rab {
    public final c35 a;
    public final fu8 b = new fu8(this, (byte) 18);
    public final gpb c = new gpb(new Handler(nkc.z(), null));
    public Uri d;
    public w64 e;
    public jq f;
    public pab g;
    public gpb h;
    public x27 i;
    public boolean j;

    public rab(c35 c35Var) {
        this.a = c35Var;
    }

    public static dg6 a(t58 t58Var, long j, long j2) {
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        return new dg6(cg6Var);
    }

    public final void b() {
        g5f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        w64 w64Var = this.e;
        w64Var.getClass();
        gm5 gm5Var = (gm5) w64Var.b;
        g5f.p(gm5Var.k);
        String str = gm5Var.l;
        String valueOf = String.valueOf(gm5Var.c.b());
        l5e.a("_HLS_pathway", str);
        l5e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(ih9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        t58 t58Var = new t58(this.a.createDataSource(), new u93(build, 1, null, map, 0L, -1L, null, 0), 8, new wff((byte) 26));
        x27 x27Var = this.i;
        x27Var.getClass();
        x27Var.v0(t58Var, this.b, 0);
    }
}
