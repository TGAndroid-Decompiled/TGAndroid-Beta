package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class th5 {
    public final z4b a;
    public final kp9 b;
    public final ua3 c;
    public final op5 d;
    public final op5 e;
    public final op5 f;
    public final op5 g;
    public final HashSet h;
    public final HashSet i;
    public final njb j;
    public boolean k;
    public String l;
    public op5 m;

    public th5(wbd wbdVar, vb3 vb3Var, kp9 kp9Var, ua3 ua3Var) {
        this.a = new z4b(new b15(wbdVar, (byte) 11));
        this.b = kp9Var;
        this.c = ua3Var;
        op5 c = vb3Var.c(0);
        c.getClass();
        this.d = c;
        op5 c2 = vb3Var.c(1);
        c2.getClass();
        this.e = c2;
        op5 c3 = vb3Var.c(2);
        c3.getClass();
        this.f = c3;
        op5 c4 = vb3Var.c(3);
        c4.getClass();
        this.g = c4;
        yye.p(!c.isEmpty());
        pi5 pi5Var = (pi5) c.get(0);
        pi5Var.getClass();
        this.h = new HashSet(pi5Var.a());
        this.i = new HashSet();
        this.j = new njb(new Handler(xec.z(), null));
        this.l = ((pi5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, w4b w4bVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = w4bVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(w4bVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(v4b v4bVar, List list, lp5 lp5Var, lp5 lp5Var2) {
        Uri build;
        w4b w4bVar = v4bVar.c;
        sp5 sp5Var = w4bVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pi5 pi5Var = (pi5) it.next();
            Uri uri = (Uri) pi5Var.b.get(v4bVar.a);
            String str = pi5Var.a.b;
            uri.getClass();
            if (sp5Var.containsKey(str)) {
                build = (Uri) sp5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, w4bVar).build();
            }
            if (build != null) {
                lp5Var.c(build);
                lp5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new sh5(this, str, (byte) 0), j);
                return true;
            }
        }
        return false;
    }

    public final void c(long j) {
        boolean z;
        Uri uri;
        String str = this.l;
        vb3 vb3Var = (vb3) this.b.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && vb3Var.J == null) {
            z = true;
        } else {
            z = false;
        }
        for (ub3 ub3Var : vb3Var.d.values()) {
            if (i != 0) {
                uri = ub3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                ub3Var.f(str, z);
            } else {
                ub3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        mp5 listIterator = this.m.listIterator(0);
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
        z4b z4bVar = this.a;
        vy6 vy6Var = z4bVar.i;
        if (vy6Var != null) {
            vy6Var.g0(null);
            z4bVar.i = null;
        }
        njb njbVar = z4bVar.h;
        if (njbVar != null) {
            njbVar.f();
            z4bVar.h = null;
        }
        z4bVar.e = null;
        z4bVar.g = null;
        z4bVar.f = null;
        z4bVar.j = false;
        this.j.f();
        this.k = false;
    }
}
