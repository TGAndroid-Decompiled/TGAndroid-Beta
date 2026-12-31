package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class fk5 {
    public final id1 a;
    public final b93 b;
    public final fb3 c;
    public final vr5 d;
    public final vr5 e;
    public final vr5 f;
    public final vr5 g;
    public final HashSet h;
    public final HashSet i;
    public final zjb j;
    public boolean k;
    public String l;
    public vr5 m;

    public fk5(tq9 tq9Var, oc3 oc3Var, b93 b93Var, fb3 fb3Var) {
        this.a = new id1(new dz4(tq9Var, (byte) 15));
        this.b = b93Var;
        this.c = fb3Var;
        vr5 c = oc3Var.c(0);
        c.getClass();
        this.d = c;
        vr5 c2 = oc3Var.c(1);
        c2.getClass();
        this.e = c2;
        vr5 c3 = oc3Var.c(2);
        c3.getClass();
        this.f = c3;
        vr5 c4 = oc3Var.c(3);
        c4.getClass();
        this.g = c4;
        a7i.q(!c.isEmpty());
        bl5 bl5Var = (bl5) c.get(0);
        bl5Var.getClass();
        this.h = new HashSet(bl5Var.a());
        this.i = new HashSet();
        this.j = new zjb(new Handler(pjf.B(), null));
        this.l = ((bl5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, b5b b5bVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = b5bVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(b5bVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(a5b a5bVar, List list, tr5 tr5Var, tr5 tr5Var2) {
        Uri build;
        b5b b5bVar = a5bVar.c;
        zr5 zr5Var = b5bVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bl5 bl5Var = (bl5) it.next();
            Uri uri = (Uri) bl5Var.b.get(a5bVar.a);
            String str = bl5Var.a.b;
            uri.getClass();
            if (zr5Var.containsKey(str)) {
                build = (Uri) zr5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, b5bVar).build();
            }
            if (build != null) {
                tr5Var.c(build);
                tr5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.g(new b85(this, str, (byte) 13), j);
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
        oc3 oc3Var = (oc3) this.b.a;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && oc3Var.M == null) {
            z = true;
        } else {
            z = false;
        }
        for (nc3 nc3Var : oc3Var.d.values()) {
            if (i != 0) {
                uri = nc3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                nc3Var.f(str, z);
            } else {
                nc3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        mp4 listIterator = this.m.listIterator(0);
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
        id1 id1Var = this.a;
        f17 f17Var = (f17) id1Var.j;
        if (f17Var != null) {
            f17Var.f0(null);
            id1Var.j = null;
        }
        zjb zjbVar = (zjb) id1Var.i;
        if (zjbVar != null) {
            zjbVar.h();
            id1Var.i = null;
        }
        id1Var.f = null;
        id1Var.h = null;
        id1Var.g = null;
        id1Var.b = false;
        this.j.h();
        this.k = false;
    }
}
