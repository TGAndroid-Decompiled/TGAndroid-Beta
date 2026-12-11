package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class gm5 {
    public final rab a;
    public final no6 b;
    public final sc3 c;
    public final bu5 d;
    public final bu5 e;
    public final bu5 f;
    public final bu5 g;
    public final HashSet h;
    public final HashSet i;
    public final gpb j;
    public boolean k;
    public String l;
    public bu5 m;

    public gm5(a55 a55Var, ud3 ud3Var, no6 no6Var, sc3 sc3Var) {
        this.a = new rab(new c35(a55Var, (byte) 12));
        this.b = no6Var;
        this.c = sc3Var;
        bu5 c = ud3Var.c(0);
        c.getClass();
        this.d = c;
        bu5 c2 = ud3Var.c(1);
        c2.getClass();
        this.e = c2;
        bu5 c3 = ud3Var.c(2);
        c3.getClass();
        this.f = c3;
        bu5 c4 = ud3Var.c(3);
        c4.getClass();
        this.g = c4;
        g5f.p(!c.isEmpty());
        cn5 cn5Var = (cn5) c.get(0);
        cn5Var.getClass();
        this.h = new HashSet(cn5Var.a());
        this.i = new HashSet();
        this.j = new gpb(new Handler(nkc.z(), null));
        this.l = ((cn5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, oab oabVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = oabVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(oabVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(nab nabVar, List list, yt5 yt5Var, yt5 yt5Var2) {
        Uri build;
        oab oabVar = nabVar.c;
        fu5 fu5Var = oabVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cn5 cn5Var = (cn5) it.next();
            Uri uri = (Uri) cn5Var.b.get(nabVar.a);
            String str = cn5Var.a.b;
            uri.getClass();
            if (fu5Var.containsKey(str)) {
                build = (Uri) fu5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, oabVar).build();
            }
            if (build != null) {
                yt5Var.c(build);
                yt5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new ti5(this, str, (byte) 5), j);
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(long j) {
        boolean z;
        Uri uri;
        String str = this.l;
        ud3 ud3Var = (ud3) this.b.a;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && ud3Var.J == null) {
            z = true;
        } else {
            z = false;
        }
        for (td3 td3Var : ud3Var.d.values()) {
            if (i != 0) {
                uri = td3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                td3Var.f(str, z);
            } else {
                td3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        zt5 listIterator = this.m.listIterator(0);
        while (true) {
            if (!listIterator.hasNext()) {
                break;
            }
            String str2 = (String) listIterator.next();
            if (j == -9223372036854775807L || !str2.equals(str)) {
                if (this.h.contains(str2) && !this.i.contains(str2)) {
                    this.l = str2;
                    break;
                }
            }
        }
        if (!this.l.equals(str)) {
            c(j);
        }
    }

    public final void f() {
        rab rabVar = this.a;
        x27 x27Var = rabVar.i;
        if (x27Var != null) {
            x27Var.e0(null);
            rabVar.i = null;
        }
        gpb gpbVar = rabVar.h;
        if (gpbVar != null) {
            gpbVar.f();
            rabVar.h = null;
        }
        rabVar.e = null;
        rabVar.g = null;
        rabVar.f = null;
        rabVar.j = false;
        this.j.f();
        this.k = false;
    }
}
