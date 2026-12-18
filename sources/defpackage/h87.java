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
public final class h87 {
    public final g87 a;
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
    public d77 u;
    public rt w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public h87(g87 g87Var, String str, String str2, boolean z) {
        this.a = g87Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static y77 a() {
        j87.b();
        z77 z77Var = j87.c().e;
        if (z77Var instanceof y77) {
            return (y77) z77Var;
        }
        return null;
    }

    public final ah3 b(h87 h87Var) {
        if (h87Var != null) {
            String str = h87Var.c;
            rt rtVar = this.w;
            if (rtVar == null || !rtVar.containsKey(str)) {
                return null;
            }
            return new ah3((x77) this.w.get(str));
        }
        ild.c("route must not be null");
        return null;
    }

    public final a87 c() {
        j87.b();
        return this.a.a;
    }

    public final boolean d() {
        j87.b();
        h87 h87Var = j87.c().v;
        if (h87Var != null) {
            if (h87Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((hn4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        wzb.b("There is no default route.  The media router has not yet been fully initialized.");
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
        j87.b();
        if (j87.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(b87 b87Var) {
        if (b87Var != null) {
            j87.b();
            b87Var.a();
            if (!b87Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : b87Var.b) {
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
        nn6.k("selector must not be null");
        return false;
    }

    public final int i(defpackage.d77 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h87.i(d77):int");
    }

    public final void j(int i) {
        z77 z77Var;
        z77 z77Var2;
        j87.b();
        la5 c = j87.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (z77Var2 = c.e) != null) {
            z77Var2.f(min);
        } else if (!hashMap.isEmpty() && (z77Var = (z77) hashMap.get(this.c)) != null) {
            z77Var.f(min);
        }
    }

    public final void k(int i) {
        z77 z77Var;
        z77 z77Var2;
        j87.b();
        if (i != 0) {
            la5 c = j87.c();
            HashMap hashMap = c.b;
            if (this == c.d && (z77Var2 = c.e) != null) {
                z77Var2.i(i);
            } else if (!hashMap.isEmpty() && (z77Var = (z77) hashMap.get(this.c)) != null) {
                z77Var.i(i);
            }
        }
    }

    public final void l() {
        j87.b();
        j87.c().i(this, 3);
    }

    public final boolean m(String str) {
        j87.b();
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
        rt rtVar = this.w;
        int i = 0;
        rt rtVar2 = rtVar;
        if (rtVar == null) {
            ?? j3bVar = new j3b(0);
            this.w = j3bVar;
            rtVar2 = j3bVar;
        }
        rtVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x77 x77Var = (x77) obj;
            h87 a = this.a.a(x77Var.a.d());
            if (a != null) {
                this.w.put(a.c, x77Var);
                int i2 = x77Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        j87.c().a.b(259, this);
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
                    sb.append(((h87) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
