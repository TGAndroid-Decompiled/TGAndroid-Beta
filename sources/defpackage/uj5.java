package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class uj5 {
    public final l7b a;
    public final xl6 b;
    public final rb3 c;
    public final or5 d;
    public final or5 e;
    public final or5 f;
    public final or5 g;
    public final HashSet h;
    public final HashSet i;
    public final amb j;
    public boolean k;
    public String l;
    public or5 m;

    public uj5(l25 l25Var, sc3 sc3Var, xl6 xl6Var, rb3 rb3Var) {
        this.a = new l7b(new t25(l25Var, (byte) 11));
        this.b = xl6Var;
        this.c = rb3Var;
        or5 c = sc3Var.c(0);
        c.getClass();
        this.d = c;
        or5 c2 = sc3Var.c(1);
        c2.getClass();
        this.e = c2;
        or5 c3 = sc3Var.c(2);
        c3.getClass();
        this.f = c3;
        or5 c4 = sc3Var.c(3);
        c4.getClass();
        this.g = c4;
        y1f.p(!c.isEmpty());
        qk5 qk5Var = (qk5) c.get(0);
        qk5Var.getClass();
        this.h = new HashSet(qk5Var.a());
        this.i = new HashSet();
        this.j = new amb(new Handler(mhc.z(), null));
        this.l = ((qk5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, i7b i7bVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = i7bVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(i7bVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(h7b h7bVar, List list, lr5 lr5Var, lr5 lr5Var2) {
        Uri build;
        i7b i7bVar = h7bVar.c;
        sr5 sr5Var = i7bVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qk5 qk5Var = (qk5) it.next();
            Uri uri = (Uri) qk5Var.b.get(h7bVar.a);
            String str = qk5Var.a.b;
            uri.getClass();
            if (sr5Var.containsKey(str)) {
                build = (Uri) sr5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, i7bVar).build();
            }
            if (build != null) {
                lr5Var.c(build);
                lr5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new tj5(this, str, (byte) 0), j);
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
        mr5 listIterator = this.m.listIterator(0);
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
        l7b l7bVar = this.a;
        u07 u07Var = l7bVar.i;
        if (u07Var != null) {
            u07Var.g0(null);
            l7bVar.i = null;
        }
        amb ambVar = l7bVar.h;
        if (ambVar != null) {
            ambVar.f();
            l7bVar.h = null;
        }
        l7bVar.e = null;
        l7bVar.g = null;
        l7bVar.f = null;
        l7bVar.j = false;
        this.j.f();
        this.k = false;
    }
}
