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
public final class f07 {
    public final e07 a;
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
    public az6 u;
    public bt w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public f07(e07 e07Var, String str, String str2, boolean z) {
        this.a = e07Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static vz6 a() {
        h07.b();
        wz6 wz6Var = h07.c().e;
        if (wz6Var instanceof vz6) {
            return (vz6) wz6Var;
        }
        return null;
    }

    public final nz3 b(f07 f07Var) {
        if (f07Var != null) {
            String str = f07Var.c;
            bt btVar = this.w;
            if (btVar == null || !btVar.containsKey(str)) {
                return null;
            }
            return new nz3((uz6) this.w.get(str), (byte) 21);
        }
        g7d.j("route must not be null");
        return null;
    }

    public final xz6 c() {
        h07.b();
        return this.a.a;
    }

    public final boolean d() {
        h07.b();
        f07 f07Var = h07.c().v;
        if (f07Var != null) {
            if (f07Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((fj4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        jnb.g("There is no default route.  The media router has not yet been fully initialized.");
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
        h07.b();
        if (h07.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(zz6 zz6Var) {
        if (zz6Var != null) {
            h07.b();
            zz6Var.a();
            if (!zz6Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : zz6Var.b) {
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
        nf6.i("selector must not be null");
        return false;
    }

    public final int i(defpackage.az6 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f07.i(az6):int");
    }

    public final void j(int i) {
        wz6 wz6Var;
        wz6 wz6Var2;
        h07.b();
        j35 c = h07.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (wz6Var2 = c.e) != null) {
            wz6Var2.f(min);
        } else if (!hashMap.isEmpty() && (wz6Var = (wz6) hashMap.get(this.c)) != null) {
            wz6Var.f(min);
        }
    }

    public final void k(int i) {
        wz6 wz6Var;
        wz6 wz6Var2;
        h07.b();
        if (i != 0) {
            j35 c = h07.c();
            HashMap hashMap = c.b;
            if (this == c.d && (wz6Var2 = c.e) != null) {
                wz6Var2.i(i);
            } else if (!hashMap.isEmpty() && (wz6Var = (wz6) hashMap.get(this.c)) != null) {
                wz6Var.i(i);
            }
        }
    }

    public final void l() {
        h07.b();
        h07.c().i(this, 3);
    }

    public final boolean m(String str) {
        h07.b();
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
        bt btVar = this.w;
        int i = 0;
        bt btVar2 = btVar;
        if (btVar == null) {
            ?? kraVar = new kra(0);
            this.w = kraVar;
            btVar2 = kraVar;
        }
        btVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uz6 uz6Var = (uz6) obj;
            f07 a = this.a.a(uz6Var.a.d());
            if (a != null) {
                this.w.put(a.c, uz6Var);
                int i2 = uz6Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        h07.c().a.b(259, this);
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
                    sb.append(((f07) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
