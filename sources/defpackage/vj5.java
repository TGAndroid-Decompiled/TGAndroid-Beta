package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class vj5 {
    public final k7b a;
    public final yl6 b;
    public final rb3 c;
    public final pr5 d;
    public final pr5 e;
    public final pr5 f;
    public final pr5 g;
    public final HashSet h;
    public final HashSet i;
    public final zlb j;
    public boolean k;
    public String l;
    public pr5 m;

    public vj5(m25 m25Var, sc3 sc3Var, yl6 yl6Var, rb3 rb3Var) {
        this.a = new k7b(new u25(m25Var, (byte) 11));
        this.b = yl6Var;
        this.c = rb3Var;
        pr5 c = sc3Var.c(0);
        c.getClass();
        this.d = c;
        pr5 c2 = sc3Var.c(1);
        c2.getClass();
        this.e = c2;
        pr5 c3 = sc3Var.c(2);
        c3.getClass();
        this.f = c3;
        pr5 c4 = sc3Var.c(3);
        c4.getClass();
        this.g = c4;
        x1f.p(!c.isEmpty());
        rk5 rk5Var = (rk5) c.get(0);
        rk5Var.getClass();
        this.h = new HashSet(rk5Var.a());
        this.i = new HashSet();
        this.j = new zlb(new Handler(jhc.z(), null));
        this.l = ((rk5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, h7b h7bVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = h7bVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(h7bVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(g7b g7bVar, List list, mr5 mr5Var, mr5 mr5Var2) {
        Uri build;
        h7b h7bVar = g7bVar.c;
        tr5 tr5Var = h7bVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rk5 rk5Var = (rk5) it.next();
            Uri uri = (Uri) rk5Var.b.get(g7bVar.a);
            String str = rk5Var.a.b;
            uri.getClass();
            if (tr5Var.containsKey(str)) {
                build = (Uri) tr5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, h7bVar).build();
            }
            if (build != null) {
                mr5Var.c(build);
                mr5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new uj5(this, str, (byte) 0), j);
                return true;
            }
        }
        return false;
    }

    public final void c(long j) {
        boolean z;
        Uri uri;
        String str = this.l;
        sc3 sc3Var = (sc3) this.b.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && sc3Var.J == null) {
            z = true;
        } else {
            z = false;
        }
        for (rc3 rc3Var : sc3Var.d.values()) {
            if (i != 0) {
                uri = rc3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                rc3Var.f(str, z);
            } else {
                rc3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        nr5 listIterator = this.m.listIterator(0);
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
        k7b k7bVar = this.a;
        v07 v07Var = k7bVar.i;
        if (v07Var != null) {
            v07Var.g0(null);
            k7bVar.i = null;
        }
        zlb zlbVar = k7bVar.h;
        if (zlbVar != null) {
            zlbVar.f();
            k7bVar.h = null;
        }
        k7bVar.e = null;
        k7bVar.g = null;
        k7bVar.f = null;
        k7bVar.j = false;
        this.j.f();
        this.k = false;
    }
}
