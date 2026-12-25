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
public final class e97 {
    public final d97 a;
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
    public z77 u;
    public ru w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public e97(d97 d97Var, String str, String str2, boolean z) {
        this.a = d97Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static u87 a() {
        g97.b();
        v87 v87Var = g97.c().e;
        if (v87Var instanceof u87) {
            return (u87) v87Var;
        }
        return null;
    }

    public final ci3 b(e97 e97Var) {
        if (e97Var != null) {
            String str = e97Var.c;
            ru ruVar = this.w;
            if (ruVar == null || !ruVar.containsKey(str)) {
                return null;
            }
            return new ci3((t87) this.w.get(str));
        }
        pod.j("route must not be null");
        return null;
    }

    public final w87 c() {
        g97.b();
        return this.a.a;
    }

    public final boolean d() {
        g97.b();
        e97 e97Var = g97.c().v;
        if (e97Var != null) {
            if (e97Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((jo4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        qac.g("There is no default route.  The media router has not yet been fully initialized.");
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
        g97.b();
        if (g97.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(y87 y87Var) {
        if (y87Var != null) {
            g97.b();
            y87Var.a();
            if (!y87Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : y87Var.b) {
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
        to6.k("selector must not be null");
        return false;
    }

    public final int i(defpackage.z77 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e97.i(z77):int");
    }

    public final void j(int i) {
        v87 v87Var;
        v87 v87Var2;
        g97.b();
        sb5 c = g97.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (v87Var2 = c.e) != null) {
            v87Var2.f(min);
        } else if (!hashMap.isEmpty() && (v87Var = (v87) hashMap.get(this.c)) != null) {
            v87Var.f(min);
        }
    }

    public final void k(int i) {
        v87 v87Var;
        v87 v87Var2;
        g97.b();
        if (i != 0) {
            sb5 c = g97.c();
            HashMap hashMap = c.b;
            if (this == c.d && (v87Var2 = c.e) != null) {
                v87Var2.i(i);
            } else if (!hashMap.isEmpty() && (v87Var = (v87) hashMap.get(this.c)) != null) {
                v87Var.i(i);
            }
        }
    }

    public final void l() {
        g97.b();
        g97.c().i(this, 3);
    }

    public final boolean m(String str) {
        g97.b();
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
        ru ruVar = this.w;
        int i = 0;
        ru ruVar2 = ruVar;
        if (ruVar == null) {
            ?? f4bVar = new f4b(0);
            this.w = f4bVar;
            ruVar2 = f4bVar;
        }
        ruVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t87 t87Var = (t87) obj;
            e97 a = this.a.a(t87Var.a.d());
            if (a != null) {
                this.w.put(a.c, t87Var);
                int i2 = t87Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        g97.c().a.b(259, this);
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
                    sb.append(((e97) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
