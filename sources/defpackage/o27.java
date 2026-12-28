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
public final class o27 {
    public final n27 a;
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
    public bu w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public o27(n27 n27Var, String str, String str2, boolean z) {
        this.a = n27Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static e27 a() {
        q27.b();
        f27 f27Var = q27.c().e;
        if (f27Var instanceof e27) {
            return (e27) f27Var;
        }
        return null;
    }

    public final mk4 b(o27 o27Var) {
        if (o27Var != null) {
            String str = o27Var.c;
            bu buVar = this.w;
            if (buVar == null || !buVar.containsKey(str)) {
                return null;
            }
            return new mk4((d27) this.w.get(str));
        }
        i1g.h("route must not be null");
        return null;
    }

    public final g27 c() {
        q27.b();
        return this.a.a;
    }

    public final boolean d() {
        q27.b();
        o27 o27Var = q27.c().v;
        if (o27Var != null) {
            if (o27Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((yd3) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        vce.b("There is no default route.  The media router has not yet been fully initialized.");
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
        q27.b();
        if (q27.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(i27 i27Var) {
        if (i27Var != null) {
            q27.b();
            i27Var.a();
            if (!i27Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : i27Var.b) {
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
        ji6.l("selector must not be null");
        return false;
    }

    public final int i(defpackage.j17 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o27.i(j17):int");
    }

    public final void j(int i) {
        f27 f27Var;
        f27 f27Var2;
        q27.b();
        m75 c = q27.c();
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
        q27.b();
        if (i != 0) {
            m75 c = q27.c();
            HashMap hashMap = c.b;
            if (this == c.d && (f27Var2 = c.e) != null) {
                f27Var2.i(i);
            } else if (!hashMap.isEmpty() && (f27Var = (f27) hashMap.get(this.c)) != null) {
                f27Var.i(i);
            }
        }
    }

    public final void l() {
        q27.b();
        q27.c().i(this, 3);
    }

    public final boolean m(String str) {
        q27.b();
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
            ?? wtaVar = new wta(0);
            this.w = wtaVar;
            buVar2 = wtaVar;
        }
        buVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d27 d27Var = (d27) obj;
            o27 a = this.a.a(d27Var.a.d());
            if (a != null) {
                this.w.put(a.c, d27Var);
                int i2 = d27Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        q27.c().a.b(259, this);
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
                    sb.append(((o27) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
