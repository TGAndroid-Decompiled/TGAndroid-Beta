package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class deb {
    public final c45 a;
    public final k59 b = new k59(this, (byte) 15);
    public final ktb c = new ktb(new Handler(spc.z(), null));
    public Uri d;
    public en4 e;
    public kq f;
    public beb g;
    public ktb h;
    public b57 i;
    public boolean j;

    public deb(c45 c45Var) {
        this.a = c45Var;
    }

    public static qh6 a(r88 r88Var, long j, long j2) {
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        return new qh6(ph6Var);
    }

    public final void b() {
        uaf.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        en4 en4Var = this.e;
        en4Var.getClass();
        rn5 rn5Var = (rn5) en4Var.b;
        uaf.p(rn5Var.k);
        String str = rn5Var.l;
        String valueOf = String.valueOf(rn5Var.c.b());
        uae.a("_HLS_pathway", str);
        uae.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(lk9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        r88 r88Var = new r88(this.a.createDataSource(), new da3(build, 1, null, map, 0L, -1L, null, 0), 8, new klf((byte) 26));
        b57 b57Var = this.i;
        b57Var.getClass();
        b57Var.x0(r88Var, this.b, 0);
    }
}
