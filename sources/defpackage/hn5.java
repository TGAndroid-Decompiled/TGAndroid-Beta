package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class hn5 {
    public final cx5 a;
    public final ae3 b;
    public final tc3 c;
    public final dv5 d;
    public final dv5 e;
    public final dv5 f;
    public final dv5 g;
    public final HashSet h;
    public final HashSet i;
    public final cpb j;
    public boolean k;
    public String l;
    public dv5 m;

    public hn5(yd3 yd3Var, ee3 ee3Var, ae3 ae3Var, tc3 tc3Var) {
        this.a = new cx5(new s15(yd3Var, (byte) 15));
        this.b = ae3Var;
        this.c = tc3Var;
        dv5 c = ee3Var.c(0);
        c.getClass();
        this.d = c;
        dv5 c2 = ee3Var.c(1);
        c2.getClass();
        this.e = c2;
        dv5 c3 = ee3Var.c(2);
        c3.getClass();
        this.f = c3;
        dv5 c4 = ee3Var.c(3);
        c4.getClass();
        this.g = c4;
        evh.q(!c.isEmpty());
        do5 do5Var = (do5) c.get(0);
        do5Var.getClass();
        this.h = new HashSet(do5Var.a());
        this.i = new HashSet();
        this.j = new cpb(new Handler(t7f.B(), null));
        this.l = ((do5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, iab iabVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = iabVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(iabVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(hab habVar, List list, bv5 bv5Var, bv5 bv5Var2) {
        Uri build;
        iab iabVar = habVar.c;
        hv5 hv5Var = iabVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            do5 do5Var = (do5) it.next();
            Uri uri = (Uri) do5Var.b.get(habVar.a);
            String str = do5Var.a.b;
            uri.getClass();
            if (hv5Var.containsKey(str)) {
                build = (Uri) hv5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, iabVar).build();
            }
            if (build != null) {
                bv5Var.c(build);
                bv5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.g(new va5(this, str, (byte) 13), j);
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
        ee3 ee3Var = (ee3) this.b.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && ee3Var.M == null) {
            z = true;
        } else {
            z = false;
        }
        for (de3 de3Var : ee3Var.d.values()) {
            if (i != 0) {
                uri = de3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                de3Var.f(str, z);
            } else {
                de3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        xr4 listIterator = this.m.listIterator(0);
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
        cx5 cx5Var = this.a;
        w37 w37Var = (w37) cx5Var.j;
        if (w37Var != null) {
            w37Var.Y(null);
            cx5Var.j = null;
        }
        cpb cpbVar = (cpb) cx5Var.i;
        if (cpbVar != null) {
            cpbVar.h();
            cx5Var.i = null;
        }
        cx5Var.f = null;
        cx5Var.h = null;
        cx5Var.g = null;
        cx5Var.a = false;
        this.j.h();
        this.k = false;
    }
}
