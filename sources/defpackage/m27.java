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
public final class m27 {
    public final l27 a;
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
    public i17 u;
    public pt w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public m27(l27 l27Var, String str, String str2, boolean z) {
        this.a = l27Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static d27 a() {
        o27.b();
        e27 e27Var = o27.c().e;
        if (e27Var instanceof d27) {
            return (d27) e27Var;
        }
        return null;
    }

    public final pd3 b(m27 m27Var) {
        if (m27Var != null) {
            String str = m27Var.c;
            pt ptVar = this.w;
            if (ptVar == null || !ptVar.containsKey(str)) {
                return null;
            }
            return new pd3((c27) this.w.get(str), (byte) 23);
        }
        xad.f("route must not be null");
        return null;
    }

    public final f27 c() {
        o27.b();
        return this.a.a;
    }

    public final boolean d() {
        o27.b();
        m27 m27Var = o27.c().v;
        if (m27Var != null) {
            if (m27Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((xl4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        prb.b("There is no default route.  The media router has not yet been fully initialized.");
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
        o27.b();
        if (o27.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(g27 g27Var) {
        if (g27Var != null) {
            o27.b();
            g27Var.a();
            if (!g27Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : g27Var.b) {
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
        gi6.j("selector must not be null");
        return false;
    }

    public final int i(defpackage.i17 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m27.i(i17):int");
    }

    public final void j(int i) {
        e27 e27Var;
        e27 e27Var2;
        o27.b();
        v55 c = o27.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (e27Var2 = c.e) != null) {
            e27Var2.f(min);
        } else if (!hashMap.isEmpty() && (e27Var = (e27) hashMap.get(this.c)) != null) {
            e27Var.f(min);
        }
    }

    public final void k(int i) {
        e27 e27Var;
        e27 e27Var2;
        o27.b();
        if (i != 0) {
            v55 c = o27.c();
            HashMap hashMap = c.b;
            if (this == c.d && (e27Var2 = c.e) != null) {
                e27Var2.i(i);
            } else if (!hashMap.isEmpty() && (e27Var = (e27) hashMap.get(this.c)) != null) {
                e27Var.i(i);
            }
        }
    }

    public final void l() {
        o27.b();
        o27.c().i(this, 3);
    }

    public final boolean m(String str) {
        o27.b();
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
            ?? lvaVar = new lva(0);
            this.w = lvaVar;
            ptVar2 = lvaVar;
        }
        ptVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c27 c27Var = (c27) obj;
            m27 a = this.a.a(c27Var.a.d());
            if (a != null) {
                this.w.put(a.c, c27Var);
                int i2 = c27Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        o27.c().a.b(259, this);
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
                    sb.append(((m27) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
