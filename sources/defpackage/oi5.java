package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class oi5 {
    public final g5b a;
    public final tp9 b;
    public final tb3 c;
    public final kq5 d;
    public final kq5 e;
    public final kq5 f;
    public final kq5 g;
    public final HashSet h;
    public final HashSet i;
    public final xjb j;
    public boolean k;
    public String l;
    public kq5 m;

    public oi5(jcd jcdVar, uc3 uc3Var, tp9 tp9Var, tb3 tb3Var) {
        this.a = new g5b(new ux4(jcdVar, (byte) 14));
        this.b = tp9Var;
        this.c = tb3Var;
        kq5 c = uc3Var.c(0);
        c.getClass();
        this.d = c;
        kq5 c2 = uc3Var.c(1);
        c2.getClass();
        this.e = c2;
        kq5 c3 = uc3Var.c(2);
        c3.getClass();
        this.f = c3;
        kq5 c4 = uc3Var.c(3);
        c4.getClass();
        this.g = c4;
        kze.p(!c.isEmpty());
        kj5 kj5Var = (kj5) c.get(0);
        kj5Var.getClass();
        this.h = new HashSet(kj5Var.a());
        this.i = new HashSet();
        this.j = new xjb(new Handler(ifc.z(), null));
        this.l = ((kj5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, c5b c5bVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = c5bVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(c5bVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(b5b b5bVar, List list, hq5 hq5Var, hq5 hq5Var2) {
        Uri build;
        c5b c5bVar = b5bVar.c;
        oq5 oq5Var = c5bVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kj5 kj5Var = (kj5) it.next();
            Uri uri = (Uri) kj5Var.b.get(b5bVar.a);
            String str = kj5Var.a.b;
            uri.getClass();
            if (oq5Var.containsKey(str)) {
                build = (Uri) oq5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, c5bVar).build();
            }
            if (build != null) {
                hq5Var.c(build);
                hq5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new hi5(this, str, (byte) 1), j);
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
        uc3 uc3Var = (uc3) this.b.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && uc3Var.J == null) {
            z = true;
        } else {
            z = false;
        }
        for (tc3 tc3Var : uc3Var.d.values()) {
            if (i != 0) {
                uri = tc3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                tc3Var.f(str, z);
            } else {
                tc3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        iq5 listIterator = this.m.listIterator(0);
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
        g5b g5bVar = this.a;
        oz6 oz6Var = g5bVar.i;
        if (oz6Var != null) {
            oz6Var.c0(null);
            g5bVar.i = null;
        }
        xjb xjbVar = g5bVar.h;
        if (xjbVar != null) {
            xjbVar.f();
            g5bVar.h = null;
        }
        g5bVar.e = null;
        g5bVar.g = null;
        g5bVar.f = null;
        g5bVar.j = false;
        this.j.f();
        this.k = false;
    }
}
