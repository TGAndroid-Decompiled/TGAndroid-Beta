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
public final class l97 {
    public final k97 a;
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
    public h87 u;
    public pu w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public l97(k97 k97Var, String str, String str2, boolean z) {
        this.a = k97Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static c97 a() {
        n97.b();
        d97 d97Var = n97.c().e;
        if (d97Var instanceof c97) {
            return (c97) d97Var;
        }
        return null;
    }

    public final bl3 b(l97 l97Var) {
        if (l97Var != null) {
            String str = l97Var.c;
            pu puVar = this.w;
            if (puVar == null || !puVar.containsKey(str)) {
                return null;
            }
            return new bl3((b97) this.w.get(str), (byte) 22);
        }
        yaf.i("route must not be null");
        return null;
    }

    public final e97 c() {
        n97.b();
        return this.a.a;
    }

    public final boolean d() {
        n97.b();
        l97 l97Var = n97.c().v;
        if (l97Var != null) {
            if (l97Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((kc5) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        dld.b("There is no default route.  The media router has not yet been fully initialized.");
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
        n97.b();
        if (n97.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(f97 f97Var) {
        if (f97Var != null) {
            n97.b();
            f97Var.a();
            if (!f97Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : f97Var.b) {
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
        po6.j("selector must not be null");
        return false;
    }

    public final int i(defpackage.h87 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l97.i(h87):int");
    }

    public final void j(int i) {
        d97 d97Var;
        d97 d97Var2;
        n97.b();
        pb5 c = n97.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (d97Var2 = c.e) != null) {
            d97Var2.f(min);
        } else if (!hashMap.isEmpty() && (d97Var = (d97) hashMap.get(this.c)) != null) {
            d97Var.f(min);
        }
    }

    public final void k(int i) {
        d97 d97Var;
        d97 d97Var2;
        n97.b();
        if (i != 0) {
            pb5 c = n97.c();
            HashMap hashMap = c.b;
            if (this == c.d && (d97Var2 = c.e) != null) {
                d97Var2.i(i);
            } else if (!hashMap.isEmpty() && (d97Var = (d97) hashMap.get(this.c)) != null) {
                d97Var.i(i);
            }
        }
    }

    public final void l() {
        n97.b();
        n97.c().i(this, 3);
    }

    public final boolean m(String str) {
        n97.b();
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
        pu puVar = this.w;
        int i = 0;
        pu puVar2 = puVar;
        if (puVar == null) {
            ?? x4bVar = new x4b(0);
            this.w = x4bVar;
            puVar2 = x4bVar;
        }
        puVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b97 b97Var = (b97) obj;
            l97 a = this.a.a(b97Var.a.d());
            if (a != null) {
                this.w.put(a.c, b97Var);
                int i2 = b97Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        n97.c().a.b(259, this);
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
                    sb.append(((l97) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
