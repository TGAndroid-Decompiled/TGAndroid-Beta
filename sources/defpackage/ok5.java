package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public final class ok5 {
    public final d8b a;
    public final hf9 b;
    public final kc3 c;
    public final is5 d;
    public final is5 e;
    public final is5 f;
    public final is5 g;
    public final HashSet h;
    public final HashSet i;
    public final smb j;
    public boolean k;
    public String l;
    public is5 m;

    public ok5(uu2 uu2Var, ld3 ld3Var, hf9 hf9Var, kc3 kc3Var) {
        this.a = new d8b(new n35(uu2Var, (byte) 11));
        this.b = hf9Var;
        this.c = kc3Var;
        is5 c = ld3Var.c(0);
        c.getClass();
        this.d = c;
        is5 c2 = ld3Var.c(1);
        c2.getClass();
        this.e = c2;
        is5 c3 = ld3Var.c(2);
        c3.getClass();
        this.f = c3;
        is5 c4 = ld3Var.c(3);
        c4.getClass();
        this.g = c4;
        v2f.p(!c.isEmpty());
        kl5 kl5Var = (kl5) c.get(0);
        kl5Var.getClass();
        this.h = new HashSet(kl5Var.a());
        this.i = new HashSet();
        this.j = new smb(new Handler(gic.z(), null));
        this.l = ((kl5) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, a8b a8bVar) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = a8bVar.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(a8bVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(z7b z7bVar, List list, fs5 fs5Var, fs5 fs5Var2) {
        Uri build;
        a8b a8bVar = z7bVar.c;
        ms5 ms5Var = a8bVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kl5 kl5Var = (kl5) it.next();
            Uri uri = (Uri) kl5Var.b.get(z7bVar.a);
            String str = kl5Var.a.b;
            uri.getClass();
            if (ms5Var.containsKey(str)) {
                build = (Uri) ms5Var.get(str);
                build.getClass();
            } else {
                build = b(uri, a8bVar).build();
            }
            if (build != null) {
                fs5Var.c(build);
                fs5Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (this.k && this.m != null) {
            String str = this.l;
            e(j);
            if (!this.l.equals(str)) {
                this.i.add(str);
                this.j.a.postDelayed(new nk5(this, str, (byte) 0), j);
                return true;
            }
        }
        return false;
    }

    public final void c(long j) {
        boolean z;
        Uri uri;
        String str = this.l;
        ld3 ld3Var = (ld3) this.b.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        if (i == 0 && ld3Var.J == null) {
            z = true;
        } else {
            z = false;
        }
        for (kd3 kd3Var : ld3Var.d.values()) {
            if (i != 0) {
                uri = kd3Var.a.b();
            } else {
                uri = null;
            }
            if (uri == null) {
                kd3Var.f(str, z);
            } else {
                kd3Var.a(j, uri, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        gs5 listIterator = this.m.listIterator(0);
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
        d8b d8bVar = this.a;
        n17 n17Var = d8bVar.i;
        if (n17Var != null) {
            n17Var.h0(null);
            d8bVar.i = null;
        }
        smb smbVar = d8bVar.h;
        if (smbVar != null) {
            smbVar.f();
            d8bVar.h = null;
        }
        d8bVar.e = null;
        d8bVar.g = null;
        d8bVar.f = null;
        d8bVar.j = false;
        this.j.f();
        this.k = false;
    }
}
