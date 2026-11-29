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
public final class gy6 {
    public final fy6 a;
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
    public cx6 u;
    public qt w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public gy6(fy6 fy6Var, String str, String str2, boolean z) {
        this.a = fy6Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static xx6 a() {
        iy6.b();
        yx6 yx6Var = iy6.c().e;
        if (yx6Var instanceof xx6) {
            return (xx6) yx6Var;
        }
        return null;
    }

    public final ci4 b(gy6 gy6Var) {
        if (gy6Var != null) {
            String str = gy6Var.c;
            qt qtVar = this.w;
            if (qtVar == null || !qtVar.containsKey(str)) {
                return null;
            }
            return new ci4((wx6) this.w.get(str), (byte) 17);
        }
        w3d.j("route must not be null");
        return null;
    }

    public final zx6 c() {
        iy6.b();
        return this.a.a;
    }

    public final boolean d() {
        iy6.b();
        gy6 gy6Var = iy6.c().v;
        if (gy6Var != null) {
            if (gy6Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((tk3) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        okb.g("There is no default route.  The media router has not yet been fully initialized.");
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
        iy6.b();
        if (iy6.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(ay6 ay6Var) {
        if (ay6Var != null) {
            iy6.b();
            ay6Var.a();
            if (!ay6Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : ay6Var.b) {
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
        no5.i("selector must not be null");
        return false;
    }

    public final int i(defpackage.cx6 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gy6.i(cx6):int");
    }

    public final void j(int i) {
        yx6 yx6Var;
        yx6 yx6Var2;
        iy6.b();
        t15 c = iy6.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (yx6Var2 = c.e) != null) {
            yx6Var2.f(min);
        } else if (!hashMap.isEmpty() && (yx6Var = (yx6) hashMap.get(this.c)) != null) {
            yx6Var.f(min);
        }
    }

    public final void k(int i) {
        yx6 yx6Var;
        yx6 yx6Var2;
        iy6.b();
        if (i != 0) {
            t15 c = iy6.c();
            HashMap hashMap = c.b;
            if (this == c.d && (yx6Var2 = c.e) != null) {
                yx6Var2.i(i);
            } else if (!hashMap.isEmpty() && (yx6Var = (yx6) hashMap.get(this.c)) != null) {
                yx6Var.i(i);
            }
        }
    }

    public final void l() {
        iy6.b();
        iy6.c().i(this, 3);
    }

    public final boolean m(String str) {
        iy6.b();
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
        qt qtVar = this.w;
        int i = 0;
        qt qtVar2 = qtVar;
        if (qtVar == null) {
            ?? poaVar = new poa(0);
            this.w = poaVar;
            qtVar2 = poaVar;
        }
        qtVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wx6 wx6Var = (wx6) obj;
            gy6 a = this.a.a(wx6Var.a.d());
            if (a != null) {
                this.w.put(a.c, wx6Var);
                int i2 = wx6Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        iy6.c().a.b(259, this);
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
                    sb.append(((gy6) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
