package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class bn5 {
    public final dcb a;
    public final rjd b;
    public final gd3 c;
    public final wu5 d;
    public final wu5 e;
    public final wu5 f;
    public final wu5 g;
    public final HashSet h;
    public final HashSet i;
    public final rqb j;
    public boolean k;
    public String l;
    public wu5 m;

    public bn5(ui9 ui9Var, ie3 ie3Var, rjd rjdVar, gd3 gd3Var) {
        this.a = new dcb(new x55(ui9Var, (byte) 11));
        this.b = rjdVar;
        this.c = gd3Var;
        wu5 c = ie3Var.c(0);
        c.getClass();
        this.d = c;
        wu5 c2 = ie3Var.c(1);
        c2.getClass();
        this.e = c2;
        wu5 c3 = ie3Var.c(2);
        c3.getClass();
        this.f = c3;
        wu5 c4 = ie3Var.c(3);
        c4.getClass();
        this.g = c4;
        a7f.p(!c.isEmpty());
        xn5 xn5Var = (xn5) c.get(0);
        xn5Var.getClass();
        this.h = new HashSet(xn5Var.a());
        this.i = new HashSet();
        this.j = new rqb(new Handler(gmc.z(), null));
        this.l = ((xn5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, acb acbVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = acbVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(acbVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(zbb zbbVar, List list, tu5 tu5Var, tu5 tu5Var2) {
        Uri build;
        acb acbVar = zbbVar.c;
        av5 av5Var = acbVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xn5 xn5Var = (xn5) it.next();
            Uri uri = (Uri) xn5Var.b.get(zbbVar.a);
            String str = xn5Var.a.b;
            uri.getClass();
            if (av5Var.containsKey(str)) {
                build = (Uri) av5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, acbVar).build();
            }
            if (build != null) {
                tu5Var.c(build);
                tu5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new pj5(this, str, (byte) 4), j);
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
        ie3 ie3Var = (ie3) this.b.a;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && ie3Var.J == null) {
            z = true;
        } else {
            z = false;
        }
        for (he3 he3Var : ie3Var.d.values()) {
            if (i != 0) {
                uri = he3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                he3Var.f(str, z);
            } else {
                he3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        uu5 listIterator = this.m.listIterator(0);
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
        dcb dcbVar = this.a;
        s37 s37Var = dcbVar.i;
        if (s37Var != null) {
            s37Var.d0(null);
            dcbVar.i = null;
        }
        rqb rqbVar = dcbVar.h;
        if (rqbVar != null) {
            rqbVar.f();
            dcbVar.h = null;
        }
        dcbVar.e = null;
        dcbVar.g = null;
        dcbVar.f = null;
        dcbVar.j = false;
        this.j.f();
        this.k = false;
    }
}
