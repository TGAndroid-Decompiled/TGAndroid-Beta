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
public final class b27 {
    public final a27 a;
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
    public x07 u;
    public ot w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public b27(a27 a27Var, String str, String str2, boolean z) {
        this.a = a27Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static s17 a() {
        d27.b();
        t17 t17Var = d27.c().e;
        if (t17Var instanceof s17) {
            return (s17) t17Var;
        }
        return null;
    }

    public final tm4 b(b27 b27Var) {
        if (b27Var != null) {
            String str = b27Var.c;
            ot otVar = this.w;
            if (otVar == null || !otVar.containsKey(str)) {
                return null;
            }
            return new tm4((r17) this.w.get(str), (byte) 16);
        }
        c9d.i("route must not be null");
        return null;
    }

    public final u17 c() {
        d27.b();
        return this.a.a;
    }

    public final boolean d() {
        d27.b();
        b27 b27Var = d27.c().v;
        if (b27Var != null) {
            if (b27Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((so4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        bqb.d("There is no default route.  The media router has not yet been fully initialized.");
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
        d27.b();
        if (d27.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(v17 v17Var) {
        if (v17Var != null) {
            d27.b();
            v17Var.a();
            if (!v17Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : v17Var.b) {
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
        jh6.j("selector must not be null");
        return false;
    }

    public final int i(defpackage.x07 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b27.i(x07):int");
    }

    public final void j(int i) {
        t17 t17Var;
        t17 t17Var2;
        d27.b();
        e55 c = d27.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (t17Var2 = c.e) != null) {
            t17Var2.f(min);
        } else if (!hashMap.isEmpty() && (t17Var = (t17) hashMap.get(this.c)) != null) {
            t17Var.f(min);
        }
    }

    public final void k(int i) {
        t17 t17Var;
        t17 t17Var2;
        d27.b();
        if (i != 0) {
            e55 c = d27.c();
            HashMap hashMap = c.b;
            if (this == c.d && (t17Var2 = c.e) != null) {
                t17Var2.i(i);
            } else if (!hashMap.isEmpty() && (t17Var = (t17) hashMap.get(this.c)) != null) {
                t17Var.i(i);
            }
        }
    }

    public final void l() {
        d27.b();
        d27.c().i(this, 3);
    }

    public final boolean m(String str) {
        d27.b();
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
        ot otVar = this.w;
        int i = 0;
        ot otVar2 = otVar;
        if (otVar == null) {
            ?? huaVar = new hua(0);
            this.w = huaVar;
            otVar2 = huaVar;
        }
        otVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r17 r17Var = (r17) obj;
            b27 a = this.a.a(r17Var.a.d());
            if (a != null) {
                this.w.put(a.c, r17Var);
                int i2 = r17Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        d27.c().a.b(259, this);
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
                    sb.append(((b27) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
