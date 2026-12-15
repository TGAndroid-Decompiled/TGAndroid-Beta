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
public final class n27 {
    public final m27 a;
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
    public j17 u;
    public pt w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public n27(m27 m27Var, String str, String str2, boolean z) {
        this.a = m27Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static e27 a() {
        p27.b();
        f27 f27Var = p27.c().e;
        if (f27Var instanceof e27) {
            return (e27) f27Var;
        }
        return null;
    }

    public final pd3 b(n27 n27Var) {
        if (n27Var != null) {
            String str = n27Var.c;
            pt ptVar = this.w;
            if (ptVar == null || !ptVar.containsKey(str)) {
                return null;
            }
            return new pd3((d27) this.w.get(str), (byte) 23);
        }
        zad.f("route must not be null");
        return null;
    }

    public final g27 c() {
        p27.b();
        return this.a.a;
    }

    public final boolean d() {
        p27.b();
        n27 n27Var = p27.c().v;
        if (n27Var != null) {
            if (n27Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((yl4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        trb.b("There is no default route.  The media router has not yet been fully initialized.");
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
        p27.b();
        if (p27.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(h27 h27Var) {
        if (h27Var != null) {
            p27.b();
            h27Var.a();
            if (!h27Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : h27Var.b) {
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
        hi6.j("selector must not be null");
        return false;
    }

    public final int i(defpackage.j17 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n27.i(j17):int");
    }

    public final void j(int i) {
        f27 f27Var;
        f27 f27Var2;
        p27.b();
        w55 c = p27.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (f27Var2 = c.e) != null) {
            f27Var2.f(min);
        } else if (!hashMap.isEmpty() && (f27Var = (f27) hashMap.get(this.c)) != null) {
            f27Var.f(min);
        }
    }

    public final void k(int i) {
        f27 f27Var;
        f27 f27Var2;
        p27.b();
        if (i != 0) {
            w55 c = p27.c();
            HashMap hashMap = c.b;
            if (this == c.d && (f27Var2 = c.e) != null) {
                f27Var2.i(i);
            } else if (!hashMap.isEmpty() && (f27Var = (f27) hashMap.get(this.c)) != null) {
                f27Var.i(i);
            }
        }
    }

    public final void l() {
        p27.b();
        p27.c().i(this, 3);
    }

    public final boolean m(String str) {
        p27.b();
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
            ?? mvaVar = new mva(0);
            this.w = mvaVar;
            ptVar2 = mvaVar;
        }
        ptVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d27 d27Var = (d27) obj;
            n27 a = this.a.a(d27Var.a.d());
            if (a != null) {
                this.w.put(a.c, d27Var);
                int i2 = d27Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        p27.c().a.b(259, this);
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
                    sb.append(((n27) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
