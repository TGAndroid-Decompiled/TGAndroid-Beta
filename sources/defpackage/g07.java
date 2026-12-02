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
public final class g07 {
    public final f07 a;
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
    public bz6 u;
    public bt w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public g07(f07 f07Var, String str, String str2, boolean z) {
        this.a = f07Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static wz6 a() {
        i07.b();
        xz6 xz6Var = i07.c().e;
        if (xz6Var instanceof wz6) {
            return (wz6) xz6Var;
        }
        return null;
    }

    public final nz3 b(g07 g07Var) {
        if (g07Var != null) {
            String str = g07Var.c;
            bt btVar = this.w;
            if (btVar == null || !btVar.containsKey(str)) {
                return null;
            }
            return new nz3((vz6) this.w.get(str), (byte) 21);
        }
        h7d.j("route must not be null");
        return null;
    }

    public final yz6 c() {
        i07.b();
        return this.a.a;
    }

    public final boolean d() {
        i07.b();
        g07 g07Var = i07.c().v;
        if (g07Var != null) {
            if (g07Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((gj4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        knb.g("There is no default route.  The media router has not yet been fully initialized.");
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
        i07.b();
        if (i07.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(a07 a07Var) {
        if (a07Var != null) {
            i07.b();
            a07Var.a();
            if (!a07Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : a07Var.b) {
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
        of6.i("selector must not be null");
        return false;
    }

    public final int i(defpackage.bz6 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g07.i(bz6):int");
    }

    public final void j(int i) {
        xz6 xz6Var;
        xz6 xz6Var2;
        i07.b();
        k35 c = i07.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (xz6Var2 = c.e) != null) {
            xz6Var2.f(min);
        } else if (!hashMap.isEmpty() && (xz6Var = (xz6) hashMap.get(this.c)) != null) {
            xz6Var.f(min);
        }
    }

    public final void k(int i) {
        xz6 xz6Var;
        xz6 xz6Var2;
        i07.b();
        if (i != 0) {
            k35 c = i07.c();
            HashMap hashMap = c.b;
            if (this == c.d && (xz6Var2 = c.e) != null) {
                xz6Var2.i(i);
            } else if (!hashMap.isEmpty() && (xz6Var = (xz6) hashMap.get(this.c)) != null) {
                xz6Var.i(i);
            }
        }
    }

    public final void l() {
        i07.b();
        i07.c().i(this, 3);
    }

    public final boolean m(String str) {
        i07.b();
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
            ?? lraVar = new lra(0);
            this.w = lraVar;
            btVar2 = lraVar;
        }
        btVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vz6 vz6Var = (vz6) obj;
            g07 a = this.a.a(vz6Var.a.d());
            if (a != null) {
                this.w.put(a.c, vz6Var);
                int i2 = vz6Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        i07.c().a.b(259, this);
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
                    sb.append(((g07) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
