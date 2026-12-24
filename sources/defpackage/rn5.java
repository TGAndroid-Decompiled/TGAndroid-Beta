package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class rn5 {
    public final deb a;
    public final zd3 b;
    public final bd3 c;
    public final lv5 d;
    public final lv5 e;
    public final lv5 f;
    public final lv5 g;
    public final HashSet h;
    public final HashSet i;
    public final ktb j;
    public boolean k;
    public String l;
    public lv5 m;

    public rn5(mnd mndVar, de3 de3Var, zd3 zd3Var, bd3 bd3Var) {
        this.a = new deb(new c45(mndVar, (byte) 12));
        this.b = zd3Var;
        this.c = bd3Var;
        lv5 c = de3Var.c(0);
        c.getClass();
        this.d = c;
        lv5 c2 = de3Var.c(1);
        c2.getClass();
        this.e = c2;
        lv5 c3 = de3Var.c(2);
        c3.getClass();
        this.f = c3;
        lv5 c4 = de3Var.c(3);
        c4.getClass();
        this.g = c4;
        vaf.p(!c.isEmpty());
        no5 no5Var = (no5) c.get(0);
        no5Var.getClass();
        this.h = new HashSet(no5Var.a());
        this.i = new HashSet();
        this.j = new ktb(new Handler(spc.z(), null));
        this.l = ((no5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, aeb aebVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = aebVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(aebVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(zdb zdbVar, List list, iv5 iv5Var, iv5 iv5Var2) {
        Uri build;
        aeb aebVar = zdbVar.c;
        pv5 pv5Var = aebVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            no5 no5Var = (no5) it.next();
            Uri uri = (Uri) no5Var.b.get(zdbVar.a);
            String str = no5Var.a.b;
            uri.getClass();
            if (pv5Var.containsKey(str)) {
                build = (Uri) pv5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, aebVar).build();
            }
            if (build != null) {
                iv5Var.c(build);
                iv5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new ek5(this, str, (byte) 5), j);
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
        de3 de3Var = (de3) this.b.a;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && de3Var.J == null) {
            z = true;
        } else {
            z = false;
        }
        for (ce3 ce3Var : de3Var.d.values()) {
            if (i != 0) {
                uri = ce3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                ce3Var.f(str, z);
            } else {
                ce3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        jv5 listIterator = this.m.listIterator(0);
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
        deb debVar = this.a;
        b57 b57Var = debVar.i;
        if (b57Var != null) {
            b57Var.g0(null);
            debVar.i = null;
        }
        ktb ktbVar = debVar.h;
        if (ktbVar != null) {
            ktbVar.f();
            debVar.h = null;
        }
        debVar.e = null;
        debVar.g = null;
        debVar.f = null;
        debVar.j = false;
        this.j.f();
        this.k = false;
    }
}
