package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class dl5 {
    public final aab a;
    public final v35 b;
    public final pc3 c;
    public final ys5 d;
    public final ys5 e;
    public final ys5 f;
    public final ys5 g;
    public final HashSet h;
    public final HashSet i;
    public final oob j;
    public boolean k;
    public String l;
    public ys5 m;

    public dl5(bu9 bu9Var, rd3 rd3Var, v35 v35Var, pc3 pc3Var) {
        this.a = new aab(new d45(bu9Var, (byte) 11));
        this.b = v35Var;
        this.c = pc3Var;
        ys5 c = rd3Var.c(0);
        c.getClass();
        this.d = c;
        ys5 c2 = rd3Var.c(1);
        c2.getClass();
        this.e = c2;
        ys5 c3 = rd3Var.c(2);
        c3.getClass();
        this.f = c3;
        ys5 c4 = rd3Var.c(3);
        c4.getClass();
        this.g = c4;
        u4f.p(!c.isEmpty());
        zl5 zl5Var = (zl5) c.get(0);
        zl5Var.getClass();
        this.h = new HashSet(zl5Var.a());
        this.i = new HashSet();
        this.j = new oob(new Handler(dkc.z(), null));
        this.l = ((zl5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, x9b x9bVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = x9bVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(x9bVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(w9b w9bVar, List list, vs5 vs5Var, vs5 vs5Var2) {
        Uri build;
        x9b x9bVar = w9bVar.c;
        ct5 ct5Var = x9bVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zl5 zl5Var = (zl5) it.next();
            Uri uri = (Uri) zl5Var.b.get(w9bVar.a);
            String str = zl5Var.a.b;
            uri.getClass();
            if (ct5Var.containsKey(str)) {
                build = (Uri) ct5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, x9bVar).build();
            }
            if (build != null) {
                vs5Var.c(build);
                vs5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new uh5(this, str, (byte) 2), j);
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
        rd3 rd3Var = (rd3) this.b.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && rd3Var.J == null) {
            z = true;
        } else {
            z = false;
        }
        for (qd3 qd3Var : rd3Var.d.values()) {
            if (i != 0) {
                uri = qd3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                qd3Var.f(str, z);
            } else {
                qd3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        ws5 listIterator = this.m.listIterator(0);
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
        aab aabVar = this.a;
        f27 f27Var = aabVar.i;
        if (f27Var != null) {
            f27Var.f0(null);
            aabVar.i = null;
        }
        oob oobVar = aabVar.h;
        if (oobVar != null) {
            oobVar.f();
            aabVar.h = null;
        }
        aabVar.e = null;
        aabVar.g = null;
        aabVar.f = null;
        aabVar.j = false;
        this.j.f();
        this.k = false;
    }
}
