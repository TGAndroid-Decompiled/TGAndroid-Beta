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
public final class v37 {
    public final u37 a;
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
    public q27 u;
    public bu w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public v37(u37 u37Var, String str, String str2, boolean z) {
        this.a = u37Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static l37 a() {
        x37.b();
        m37 m37Var = x37.c().e;
        if (m37Var instanceof l37) {
            return (l37) m37Var;
        }
        return null;
    }

    public final nk4 b(v37 v37Var) {
        if (v37Var != null) {
            String str = v37Var.c;
            bu buVar = this.w;
            if (buVar == null || !buVar.containsKey(str)) {
                return null;
            }
            return new nk4((k37) this.w.get(str));
        }
        i3g.j("route must not be null");
        return null;
    }

    public final n37 c() {
        x37.b();
        return this.a.a;
    }

    public final boolean d() {
        x37.b();
        v37 v37Var = x37.c().v;
        if (v37Var != null) {
            if (v37Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((zd3) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        rfe.b("There is no default route.  The media router has not yet been fully initialized.");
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
        x37.b();
        if (x37.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(p37 p37Var) {
        if (p37Var != null) {
            x37.b();
            p37Var.a();
            if (!p37Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : p37Var.b) {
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
        ej6.j("selector must not be null");
        return false;
    }

    public final int i(defpackage.q27 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.i(q27):int");
    }

    public final void j(int i) {
        m37 m37Var;
        m37 m37Var2;
        x37.b();
        n75 c = x37.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (m37Var2 = c.e) != null) {
            m37Var2.f(min);
        } else if (!hashMap.isEmpty() && (m37Var = (m37) hashMap.get(this.c)) != null) {
            m37Var.f(min);
        }
    }

    public final void k(int i) {
        m37 m37Var;
        m37 m37Var2;
        x37.b();
        if (i != 0) {
            n75 c = x37.c();
            HashMap hashMap = c.b;
            if (this == c.d && (m37Var2 = c.e) != null) {
                m37Var2.i(i);
            } else if (!hashMap.isEmpty() && (m37Var = (m37) hashMap.get(this.c)) != null) {
                m37Var.i(i);
            }
        }
    }

    public final void l() {
        x37.b();
        x37.c().i(this, 3);
    }

    public final boolean m(String str) {
        x37.b();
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
        bu buVar = this.w;
        int i = 0;
        bu buVar2 = buVar;
        if (buVar == null) {
            ?? qvaVar = new qva(0);
            this.w = qvaVar;
            buVar2 = qvaVar;
        }
        buVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k37 k37Var = (k37) obj;
            v37 a = this.a.a(k37Var.a.d());
            if (a != null) {
                this.w.put(a.c, k37Var);
                int i2 = k37Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        x37.c().a.b(259, this);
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
                    sb.append(((v37) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
