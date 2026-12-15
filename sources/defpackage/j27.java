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
public final class j27 {
    public final i27 a;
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
    public f17 u;
    public pt w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public j27(i27 i27Var, String str, String str2, boolean z) {
        this.a = i27Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static a27 a() {
        l27.b();
        b27 b27Var = l27.c().e;
        if (b27Var instanceof a27) {
            return (a27) b27Var;
        }
        return null;
    }

    public final pd3 b(j27 j27Var) {
        if (j27Var != null) {
            String str = j27Var.c;
            pt ptVar = this.w;
            if (ptVar == null || !ptVar.containsKey(str)) {
                return null;
            }
            return new pd3((z17) this.w.get(str), (byte) 23);
        }
        oad.f("route must not be null");
        return null;
    }

    public final c27 c() {
        l27.b();
        return this.a.a;
    }

    public final boolean d() {
        l27.b();
        j27 j27Var = l27.c().v;
        if (j27Var != null) {
            if (j27Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((vl4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        irb.b("There is no default route.  The media router has not yet been fully initialized.");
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
        l27.b();
        if (l27.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(d27 d27Var) {
        if (d27Var != null) {
            l27.b();
            d27Var.a();
            if (!d27Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : d27Var.b) {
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
        ei6.j("selector must not be null");
        return false;
    }

    public final int i(defpackage.f17 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j27.i(f17):int");
    }

    public final void j(int i) {
        b27 b27Var;
        b27 b27Var2;
        l27.b();
        t55 c = l27.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (b27Var2 = c.e) != null) {
            b27Var2.f(min);
        } else if (!hashMap.isEmpty() && (b27Var = (b27) hashMap.get(this.c)) != null) {
            b27Var.f(min);
        }
    }

    public final void k(int i) {
        b27 b27Var;
        b27 b27Var2;
        l27.b();
        if (i != 0) {
            t55 c = l27.c();
            HashMap hashMap = c.b;
            if (this == c.d && (b27Var2 = c.e) != null) {
                b27Var2.i(i);
            } else if (!hashMap.isEmpty() && (b27Var = (b27) hashMap.get(this.c)) != null) {
                b27Var.i(i);
            }
        }
    }

    public final void l() {
        l27.b();
        l27.c().i(this, 3);
    }

    public final boolean m(String str) {
        l27.b();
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
            ?? ivaVar = new iva(0);
            this.w = ivaVar;
            ptVar2 = ivaVar;
        }
        ptVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z17 z17Var = (z17) obj;
            j27 a = this.a.a(z17Var.a.d());
            if (a != null) {
                this.w.put(a.c, z17Var);
                int i2 = z17Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        l27.c().a.b(259, this);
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
                    sb.append(((j27) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
