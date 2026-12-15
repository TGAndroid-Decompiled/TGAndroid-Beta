package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class dn5 {
    public final gcb a;
    public final akd b;
    public final gd3 c;
    public final yu5 d;
    public final yu5 e;
    public final yu5 f;
    public final yu5 g;
    public final HashSet h;
    public final HashSet i;
    public final yqb j;
    public boolean k;
    public String l;
    public yu5 m;

    public dn5(xi9 xi9Var, ie3 ie3Var, akd akdVar, gd3 gd3Var) {
        this.a = new gcb(new z55(xi9Var, (byte) 11));
        this.b = akdVar;
        this.c = gd3Var;
        yu5 c = ie3Var.c(0);
        c.getClass();
        this.d = c;
        yu5 c2 = ie3Var.c(1);
        c2.getClass();
        this.e = c2;
        yu5 c3 = ie3Var.c(2);
        c3.getClass();
        this.f = c3;
        yu5 c4 = ie3Var.c(3);
        c4.getClass();
        this.g = c4;
        k7f.p(!c.isEmpty());
        zn5 zn5Var = (zn5) c.get(0);
        zn5Var.getClass();
        this.h = new HashSet(zn5Var.a());
        this.i = new HashSet();
        this.j = new yqb(new Handler(nmc.z(), null));
        this.l = ((zn5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, dcb dcbVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = dcbVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(dcbVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(ccb ccbVar, List list, vu5 vu5Var, vu5 vu5Var2) {
        Uri build;
        dcb dcbVar = ccbVar.c;
        cv5 cv5Var = dcbVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zn5 zn5Var = (zn5) it.next();
            Uri uri = (Uri) zn5Var.b.get(ccbVar.a);
            String str = zn5Var.a.b;
            uri.getClass();
            if (cv5Var.containsKey(str)) {
                build = (Uri) cv5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, dcbVar).build();
            }
            if (build != null) {
                vu5Var.c(build);
                vu5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new rj5(this, str, (byte) 4), j);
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
        wu5 listIterator = this.m.listIterator(0);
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
        gcb gcbVar = this.a;
        v37 v37Var = gcbVar.i;
        if (v37Var != null) {
            v37Var.d0(null);
            gcbVar.i = null;
        }
        yqb yqbVar = gcbVar.h;
        if (yqbVar != null) {
            yqbVar.f();
            gcbVar.h = null;
        }
        gcbVar.e = null;
        gcbVar.g = null;
        gcbVar.f = null;
        gcbVar.j = false;
        this.j.f();
        this.k = false;
    }
}
