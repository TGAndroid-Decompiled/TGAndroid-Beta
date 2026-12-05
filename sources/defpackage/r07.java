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
public final class r07 {
    public final q07 a;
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
    public mz6 u;
    public ct w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public r07(q07 q07Var, String str, String str2, boolean z) {
        this.a = q07Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static h07 a() {
        t07.b();
        i07 i07Var = t07.c().e;
        if (i07Var instanceof h07) {
            return (h07) i07Var;
        }
        return null;
    }

    public final or3 b(r07 r07Var) {
        if (r07Var != null) {
            String str = r07Var.c;
            ct ctVar = this.w;
            if (ctVar == null || !ctVar.containsKey(str)) {
                return null;
            }
            return new or3((g07) this.w.get(str));
        }
        b8d.i("route must not be null");
        return null;
    }

    public final j07 c() {
        t07.b();
        return this.a.a;
    }

    public final boolean d() {
        t07.b();
        r07 r07Var = t07.c().v;
        if (r07Var != null) {
            if (r07Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((qj4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        xob.c("There is no default route.  The media router has not yet been fully initialized.");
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
        t07.b();
        if (t07.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(l07 l07Var) {
        if (l07Var != null) {
            t07.b();
            l07Var.a();
            if (!l07Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : l07Var.b) {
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
        zf6.i("selector must not be null");
        return false;
    }

    public final int i(defpackage.mz6 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r07.i(mz6):int");
    }

    public final void j(int i) {
        i07 i07Var;
        i07 i07Var2;
        t07.b();
        t35 c = t07.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (i07Var2 = c.e) != null) {
            i07Var2.f(min);
        } else if (!hashMap.isEmpty() && (i07Var = (i07) hashMap.get(this.c)) != null) {
            i07Var.f(min);
        }
    }

    public final void k(int i) {
        i07 i07Var;
        i07 i07Var2;
        t07.b();
        if (i != 0) {
            t35 c = t07.c();
            HashMap hashMap = c.b;
            if (this == c.d && (i07Var2 = c.e) != null) {
                i07Var2.i(i);
            } else if (!hashMap.isEmpty() && (i07Var = (i07) hashMap.get(this.c)) != null) {
                i07Var.i(i);
            }
        }
    }

    public final void l() {
        t07.b();
        t07.c().i(this, 3);
    }

    public final boolean m(String str) {
        t07.b();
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
        ct ctVar = this.w;
        int i = 0;
        ct ctVar2 = ctVar;
        if (ctVar == null) {
            ?? xsaVar = new xsa(0);
            this.w = xsaVar;
            ctVar2 = xsaVar;
        }
        ctVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g07 g07Var = (g07) obj;
            r07 a = this.a.a(g07Var.a.d());
            if (a != null) {
                this.w.put(a.c, g07Var);
                int i2 = g07Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        t07.c().a.b(259, this);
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
                    sb.append(((r07) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
