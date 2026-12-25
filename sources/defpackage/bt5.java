package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class bt5 {
    public final w26 a;
    public final bw6 b;
    public final wf3 c;
    public final x06 d;
    public final x06 e;
    public final x06 f;
    public final x06 g;
    public final HashSet h;
    public final HashSet i;
    public final a0c j;
    public boolean k;
    public String l;
    public x06 m;

    public bt5(ob5 ob5Var, fh3 fh3Var, bw6 bw6Var, wf3 wf3Var) {
        this.a = new w26(new w55(ob5Var, (byte) 15));
        this.b = bw6Var;
        this.c = wf3Var;
        x06 c = fh3Var.c(0);
        c.getClass();
        this.d = c;
        x06 c2 = fh3Var.c(1);
        c2.getClass();
        this.e = c2;
        x06 c3 = fh3Var.c(2);
        c3.getClass();
        this.f = c3;
        x06 c4 = fh3Var.c(3);
        c4.getClass();
        this.g = c4;
        tjf.q(!c.isEmpty());
        xt5 xt5Var = (xt5) c.get(0);
        xt5Var.getClass();
        this.h = new HashSet(xt5Var.a());
        this.i = new HashSet();
        this.j = new a0c(new Handler(swc.B(), null));
        this.l = ((xt5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, ykb ykbVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = ykbVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(ykbVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(xkb xkbVar, List list, v06 v06Var, v06 v06Var2) {
        Uri build;
        ykb ykbVar = xkbVar.c;
        b16 b16Var = ykbVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xt5 xt5Var = (xt5) it.next();
            Uri uri = (Uri) xt5Var.b.get(xkbVar.a);
            String str = xt5Var.a.b;
            uri.getClass();
            if (b16Var.containsKey(str)) {
                build = (Uri) b16Var.get(str);
                build.getClass();
            } else {
                build = b(uri, ykbVar).build();
            }
            if (build != null) {
                v06Var.c(build);
                v06Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.g(new af5(this, str, (byte) 13), j);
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
        fh3 fh3Var = (fh3) this.b.a;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && fh3Var.M == null) {
            z = true;
        } else {
            z = false;
        }
        for (eh3 eh3Var : fh3Var.d.values()) {
            if (i != 0) {
                uri = eh3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                eh3Var.f(str, z);
            } else {
                eh3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        zv4 listIterator = this.m.listIterator(0);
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
        w26 w26Var = this.a;
        ma7 ma7Var = (ma7) w26Var.j;
        if (ma7Var != null) {
            ma7Var.l0(null);
            w26Var.j = null;
        }
        a0c a0cVar = (a0c) w26Var.i;
        if (a0cVar != null) {
            a0cVar.h();
            w26Var.i = null;
        }
        w26Var.f = null;
        w26Var.h = null;
        w26Var.g = null;
        w26Var.a = false;
        this.j.h();
        this.k = false;
    }
}
