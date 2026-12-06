package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class aab {
    public final d45 a;
    public final he9 b = new he9(this, (byte) 13);
    public final oob c = new oob(new Handler(dkc.z(), null));
    public Uri d;
    public ad3 e;
    public cq f;
    public y9b g;
    public oob h;
    public f27 i;
    public boolean j;

    public aab(d45 d45Var) {
        this.a = d45Var;
    }

    public static ze6 a(w48 w48Var, long j, long j2) {
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        return new ze6(ye6Var);
    }

    public final void b() {
        u4f.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        ad3 ad3Var = this.e;
        ad3Var.getClass();
        dl5 dl5Var = (dl5) ad3Var.b;
        u4f.p(dl5Var.k);
        String str = dl5Var.l;
        String valueOf = String.valueOf(dl5Var.c.b());
        z4e.a("_HLS_pathway", str);
        z4e.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(ng9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        w48 w48Var = new w48(this.a.createDataSource(), new r93(build, 1, null, map, 0L, -1L, null, 0), 8, new lff((byte) 26));
        f27 f27Var = this.i;
        f27Var.getClass();
        f27Var.w0(w48Var, this.b, 0);
    }
}
