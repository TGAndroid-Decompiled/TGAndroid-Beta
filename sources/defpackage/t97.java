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
public final class t97 {
    public final s97 a;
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
    public o87 u;
    public ru w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public t97(s97 s97Var, String str, String str2, boolean z) {
        this.a = s97Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static j97 a() {
        v97.b();
        k97 k97Var = v97.c().e;
        if (k97Var instanceof j97) {
            return (j97) k97Var;
        }
        return null;
    }

    public final ei3 b(t97 t97Var) {
        if (t97Var != null) {
            String str = t97Var.c;
            ru ruVar = this.w;
            if (ruVar == null || !ruVar.containsKey(str)) {
                return null;
            }
            return new ei3((i97) this.w.get(str));
        }
        uod.j("route must not be null");
        return null;
    }

    public final l97 c() {
        v97.b();
        return this.a.a;
    }

    public final boolean d() {
        v97.b();
        t97 t97Var = v97.c().v;
        if (t97Var != null) {
            if (t97Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((lo4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        w5c.h("There is no default route.  The media router has not yet been fully initialized.");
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
        v97.b();
        if (v97.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(n97 n97Var) {
        if (n97Var != null) {
            v97.b();
            n97Var.a();
            if (!n97Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : n97Var.b) {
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
        wo6.j("selector must not be null");
        return false;
    }

    public final int i(defpackage.o87 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t97.i(o87):int");
    }

    public final void j(int i) {
        k97 k97Var;
        k97 k97Var2;
        v97.b();
        vb5 c = v97.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (k97Var2 = c.e) != null) {
            k97Var2.f(min);
        } else if (!hashMap.isEmpty() && (k97Var = (k97) hashMap.get(this.c)) != null) {
            k97Var.f(min);
        }
    }

    public final void k(int i) {
        k97 k97Var;
        k97 k97Var2;
        v97.b();
        if (i != 0) {
            vb5 c = v97.c();
            HashMap hashMap = c.b;
            if (this == c.d && (k97Var2 = c.e) != null) {
                k97Var2.i(i);
            } else if (!hashMap.isEmpty() && (k97Var = (k97) hashMap.get(this.c)) != null) {
                k97Var.i(i);
            }
        }
    }

    public final void l() {
        v97.b();
        v97.c().i(this, 3);
    }

    public final boolean m(String str) {
        v97.b();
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
            ?? f5bVar = new f5b(0);
            this.w = f5bVar;
            ruVar2 = f5bVar;
        }
        ruVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i97 i97Var = (i97) obj;
            t97 a = this.a.a(i97Var.a.d());
            if (a != null) {
                this.w.put(a.c, i97Var);
                int i2 = i97Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        v97.c().a.b(259, this);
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
                    sb.append(((t97) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
