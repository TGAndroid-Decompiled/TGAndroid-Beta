package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class en5 {
    public final hcb a;
    public final ckd b;
    public final gd3 c;
    public final zu5 d;
    public final zu5 e;
    public final zu5 f;
    public final zu5 g;
    public final HashSet h;
    public final HashSet i;
    public final crb j;
    public boolean k;
    public String l;
    public zu5 m;

    public en5(yi9 yi9Var, ie3 ie3Var, ckd ckdVar, gd3 gd3Var) {
        this.a = new hcb(new a65(yi9Var, (byte) 11));
        this.b = ckdVar;
        this.c = gd3Var;
        zu5 c = ie3Var.c(0);
        c.getClass();
        this.d = c;
        zu5 c2 = ie3Var.c(1);
        c2.getClass();
        this.e = c2;
        zu5 c3 = ie3Var.c(2);
        c3.getClass();
        this.f = c3;
        zu5 c4 = ie3Var.c(3);
        c4.getClass();
        this.g = c4;
        m7f.p(!c.isEmpty());
        ao5 ao5Var = (ao5) c.get(0);
        ao5Var.getClass();
        this.h = new HashSet(ao5Var.a());
        this.i = new HashSet();
        this.j = new crb(new Handler(pmc.z(), null));
        this.l = ((ao5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, ecb ecbVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = ecbVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(ecbVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(dcb dcbVar, List list, wu5 wu5Var, wu5 wu5Var2) {
        Uri build;
        ecb ecbVar = dcbVar.c;
        dv5 dv5Var = ecbVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ao5 ao5Var = (ao5) it.next();
            Uri uri = (Uri) ao5Var.b.get(dcbVar.a);
            String str = ao5Var.a.b;
            uri.getClass();
            if (dv5Var.containsKey(str)) {
                build = (Uri) dv5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, ecbVar).build();
            }
            if (build != null) {
                wu5Var.c(build);
                wu5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new sj5(this, str, (byte) 4), j);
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
        xu5 listIterator = this.m.listIterator(0);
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
        hcb hcbVar = this.a;
        w37 w37Var = hcbVar.i;
        if (w37Var != null) {
            w37Var.d0(null);
            hcbVar.i = null;
        }
        crb crbVar = hcbVar.h;
        if (crbVar != null) {
            crbVar.f();
            hcbVar.h = null;
        }
        hcbVar.e = null;
        hcbVar.g = null;
        hcbVar.f = null;
        hcbVar.j = false;
        this.j.f();
        this.k = false;
    }
}
