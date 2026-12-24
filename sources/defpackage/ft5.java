package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class ft5 {
    public final a36 a;
    public final ew6 b;
    public final yf3 c;
    public final b16 d;
    public final b16 e;
    public final b16 f;
    public final b16 g;
    public final HashSet h;
    public final HashSet i;
    public final h1c j;
    public boolean k;
    public String l;
    public b16 m;

    public ft5(qb5 qb5Var, hh3 hh3Var, ew6 ew6Var, yf3 yf3Var) {
        this.a = new a36(new g75(qb5Var, (byte) 14));
        this.b = ew6Var;
        this.c = yf3Var;
        b16 c = hh3Var.c(0);
        c.getClass();
        this.d = c;
        b16 c2 = hh3Var.c(1);
        c2.getClass();
        this.e = c2;
        b16 c3 = hh3Var.c(2);
        c3.getClass();
        this.f = c3;
        b16 c4 = hh3Var.c(3);
        c4.getClass();
        this.g = c4;
        alf.q(!c.isEmpty());
        bu5 bu5Var = (bu5) c.get(0);
        bu5Var.getClass();
        this.h = new HashSet(bu5Var.a());
        this.i = new HashSet();
        this.j = new h1c(new Handler(ayc.B(), null));
        this.l = ((bu5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, xlb xlbVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = xlbVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(xlbVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(wlb wlbVar, List list, z06 z06Var, z06 z06Var2) {
        Uri build;
        xlb xlbVar = wlbVar.c;
        f16 f16Var = xlbVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bu5 bu5Var = (bu5) it.next();
            Uri uri = (Uri) bu5Var.b.get(wlbVar.a);
            String str = bu5Var.a.b;
            uri.getClass();
            if (f16Var.containsKey(str)) {
                build = (Uri) f16Var.get(str);
                build.getClass();
            } else {
                build = b(uri, xlbVar).build();
            }
            if (build != null) {
                z06Var.c(build);
                z06Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.g(new ef5(this, str, (byte) 13), j);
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
        hh3 hh3Var = (hh3) this.b.a;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && hh3Var.M == null) {
            z = true;
        } else {
            z = false;
        }
        for (gh3 gh3Var : hh3Var.d.values()) {
            if (i != 0) {
                uri = gh3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                gh3Var.f(str, z);
            } else {
                gh3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        bw4 listIterator = this.m.listIterator(0);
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
        a36 a36Var = this.a;
        bb7 bb7Var = (bb7) a36Var.j;
        if (bb7Var != null) {
            bb7Var.l0(null);
            a36Var.j = null;
        }
        h1c h1cVar = (h1c) a36Var.i;
        if (h1cVar != null) {
            h1cVar.h();
            a36Var.i = null;
        }
        a36Var.f = null;
        a36Var.h = null;
        a36Var.g = null;
        a36Var.a = false;
        this.j.h();
        this.k = false;
    }
}
