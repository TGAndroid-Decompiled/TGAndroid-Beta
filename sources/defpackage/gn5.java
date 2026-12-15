package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class gn5 {
    public final jcb a;
    public final ekd b;
    public final gd3 c;
    public final bv5 d;
    public final bv5 e;
    public final bv5 f;
    public final bv5 g;
    public final HashSet h;
    public final HashSet i;
    public final erb j;
    public boolean k;
    public String l;
    public bv5 m;

    public gn5(aj9 aj9Var, ie3 ie3Var, ekd ekdVar, gd3 gd3Var) {
        this.a = new jcb(new c65(aj9Var, (byte) 11));
        this.b = ekdVar;
        this.c = gd3Var;
        bv5 c = ie3Var.c(0);
        c.getClass();
        this.d = c;
        bv5 c2 = ie3Var.c(1);
        c2.getClass();
        this.e = c2;
        bv5 c3 = ie3Var.c(2);
        c3.getClass();
        this.f = c3;
        bv5 c4 = ie3Var.c(3);
        c4.getClass();
        this.g = c4;
        o7f.p(!c.isEmpty());
        co5 co5Var = (co5) c.get(0);
        co5Var.getClass();
        this.h = new HashSet(co5Var.a());
        this.i = new HashSet();
        this.j = new erb(new Handler(smc.z(), null));
        this.l = ((co5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, gcb gcbVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = gcbVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(gcbVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(fcb fcbVar, List list, yu5 yu5Var, yu5 yu5Var2) {
        Uri build;
        gcb gcbVar = fcbVar.c;
        fv5 fv5Var = gcbVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            co5 co5Var = (co5) it.next();
            Uri uri = (Uri) co5Var.b.get(fcbVar.a);
            String str = co5Var.a.b;
            uri.getClass();
            if (fv5Var.containsKey(str)) {
                build = (Uri) fv5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, gcbVar).build();
            }
            if (build != null) {
                yu5Var.c(build);
                yu5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new uj5(this, str, (byte) 4), j);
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
        zu5 listIterator = this.m.listIterator(0);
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
        jcb jcbVar = this.a;
        y37 y37Var = jcbVar.i;
        if (y37Var != null) {
            y37Var.d0(null);
            jcbVar.i = null;
        }
        erb erbVar = jcbVar.h;
        if (erbVar != null) {
            erbVar.f();
            jcbVar.h = null;
        }
        jcbVar.e = null;
        jcbVar.g = null;
        jcbVar.f = null;
        jcbVar.j = false;
        this.j.f();
        this.k = false;
    }
}
