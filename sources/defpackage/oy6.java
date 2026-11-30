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
public final class oy6 {
    public final ny6 a;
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
    public kx6 u;
    public ps w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public oy6(ny6 ny6Var, String str, String str2, boolean z) {
        this.a = ny6Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static fy6 a() {
        qy6.b();
        gy6 gy6Var = qy6.c().e;
        if (gy6Var instanceof fy6) {
            return (fy6) gy6Var;
        }
        return null;
    }

    public final zh4 b(oy6 oy6Var) {
        if (oy6Var != null) {
            String str = oy6Var.c;
            ps psVar = this.w;
            if (psVar == null || !psVar.containsKey(str)) {
                return null;
            }
            return new zh4((ey6) this.w.get(str), (byte) 17);
        }
        p4d.j("route must not be null");
        return null;
    }

    public final hy6 c() {
        qy6.b();
        return this.a.a;
    }

    public final boolean d() {
        qy6.b();
        oy6 oy6Var = qy6.c().v;
        if (oy6Var != null) {
            if (oy6Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((yj3) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        llb.g("There is no default route.  The media router has not yet been fully initialized.");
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
        qy6.b();
        if (qy6.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(iy6 iy6Var) {
        if (iy6Var != null) {
            qy6.b();
            iy6Var.a();
            if (!iy6Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : iy6Var.b) {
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
        wd6.i("selector must not be null");
        return false;
    }

    public final int i(defpackage.kx6 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy6.i(kx6):int");
    }

    public final void j(int i) {
        gy6 gy6Var;
        gy6 gy6Var2;
        qy6.b();
        s15 c = qy6.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (gy6Var2 = c.e) != null) {
            gy6Var2.f(min);
        } else if (!hashMap.isEmpty() && (gy6Var = (gy6) hashMap.get(this.c)) != null) {
            gy6Var.f(min);
        }
    }

    public final void k(int i) {
        gy6 gy6Var;
        gy6 gy6Var2;
        qy6.b();
        if (i != 0) {
            s15 c = qy6.c();
            HashMap hashMap = c.b;
            if (this == c.d && (gy6Var2 = c.e) != null) {
                gy6Var2.i(i);
            } else if (!hashMap.isEmpty() && (gy6Var = (gy6) hashMap.get(this.c)) != null) {
                gy6Var.i(i);
            }
        }
    }

    public final void l() {
        qy6.b();
        qy6.c().i(this, 3);
    }

    public final boolean m(String str) {
        qy6.b();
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
        ps psVar = this.w;
        int i = 0;
        ps psVar2 = psVar;
        if (psVar == null) {
            ?? npaVar = new npa(0);
            this.w = npaVar;
            psVar2 = npaVar;
        }
        psVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ey6 ey6Var = (ey6) obj;
            oy6 a = this.a.a(ey6Var.a.d());
            if (a != null) {
                this.w.put(a.c, ey6Var);
                int i2 = ey6Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        qy6.c().a.b(259, this);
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
                    sb.append(((oy6) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
