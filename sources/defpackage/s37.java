package defpackage;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
public final class s37 {
    public final r37 a;
    public final String b;
    public final String c;
    public String d;
    public String e;
    public Uri f;
    public boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public Bundle s;
    public IntentSender t;
    public o27 u;
    public pt w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public s37(r37 r37Var, String str, String str2, boolean z) {
        this.a = r37Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static j37 a() {
        u37.b();
        k37 k37Var = u37.c().e;
        if (k37Var instanceof j37) {
            return (j37) k37Var;
        }
        return null;
    }

    public final en4 b(s37 s37Var) {
        if (s37Var != null) {
            String str = s37Var.c;
            pt ptVar = this.w;
            if (ptVar == null || !ptVar.containsKey(str)) {
                return null;
            }
            return new en4((i37) this.w.get(str), (byte) 15);
        }
        hed.f("route must not be null");
        return null;
    }

    public final l37 c() {
        u37.b();
        return this.a.a;
    }

    public final boolean d() {
        u37.b();
        s37 s37Var = u37.c().v;
        if (s37Var != null) {
            if (s37Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((gm3) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        cub.b("There is no default route.  The media router has not yet been fully initialized.");
        return false;
    }

    public final boolean e() {
        if (DesugarCollections.unmodifiableList(this.v).size() >= 1) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (this.u != null && this.g) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        u37.b();
        if (u37.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(m37 m37Var) {
        if (m37Var != null) {
            u37.b();
            m37Var.a();
            if (!m37Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : m37Var.b) {
                            if (intentFilter.hasCategory(str)) {
                                return true;
                            }
                        }
                        continue;
                    }
                }
            }
            return false;
        }
        vi6.i("selector must not be null");
        return false;
    }

    public final int i(defpackage.o27 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s37.i(o27):int");
    }

    public final void j(int i) {
        k37 k37Var;
        k37 k37Var2;
        u37.b();
        h65 c = u37.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (k37Var2 = c.e) != null) {
            k37Var2.f(min);
        } else if (!hashMap.isEmpty() && (k37Var = (k37) hashMap.get(this.c)) != null) {
            k37Var.f(min);
        }
    }

    public final void k(int i) {
        k37 k37Var;
        k37 k37Var2;
        u37.b();
        if (i != 0) {
            h65 c = u37.c();
            HashMap hashMap = c.b;
            if (this == c.d && (k37Var2 = c.e) != null) {
                k37Var2.i(i);
            } else if (!hashMap.isEmpty() && (k37Var = (k37) hashMap.get(this.c)) != null) {
                k37Var.i(i);
            }
        }
    }

    public final void l() {
        u37.b();
        u37.c().i(this, 3);
    }

    public final boolean m(String str) {
        u37.b();
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((IntentFilter) obj).hasCategory(str)) {
                return true;
            }
        }
        return false;
    }

    public final void n(ArrayList arrayList) {
        this.v.clear();
        pt ptVar = this.w;
        int i = 0;
        pt ptVar2 = ptVar;
        if (ptVar == null) {
            ?? nxaVar = new nxa(0);
            this.w = nxaVar;
            ptVar2 = nxaVar;
        }
        ptVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i37 i37Var = (i37) obj;
            s37 a = this.a.a(i37Var.a.d());
            if (a != null) {
                this.w.put(a.c, i37Var);
                int i2 = i37Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        u37.c().a.b(259, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaRouter.RouteInfo{ uniqueId=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(this.d);
        sb.append(", description=");
        sb.append(this.e);
        sb.append(", iconUri=");
        sb.append(this.f);
        sb.append(", enabled=");
        sb.append(this.g);
        sb.append(", isSystemRoute=");
        sb.append(this.h);
        sb.append(", connectionState=");
        sb.append(this.i);
        sb.append(", canDisconnect=");
        sb.append(this.j);
        sb.append(", playbackType=");
        sb.append(this.l);
        sb.append(", playbackStream=");
        sb.append(this.m);
        sb.append(", deviceType=");
        sb.append(this.n);
        sb.append(", volumeHandling=");
        sb.append(this.o);
        sb.append(", volume=");
        sb.append(this.p);
        sb.append(", volumeMax=");
        sb.append(this.q);
        sb.append(", presentationDisplayId=");
        sb.append(this.r);
        sb.append(", extras=");
        sb.append(this.s);
        sb.append(", settingsIntent=");
        sb.append(this.t);
        sb.append(", providerPackageName=");
        sb.append(((ComponentName) this.a.d.b).getPackageName());
        if (e()) {
            sb.append(", members=[");
            int size = this.v.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                if (this.v.get(i) != this) {
                    sb.append(((s37) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
