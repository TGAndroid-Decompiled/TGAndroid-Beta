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
public final class p17 {
    public final o17 a;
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
    public l07 u;
    public ot w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public p17(o17 o17Var, String str, String str2, boolean z) {
        this.a = o17Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static g17 a() {
        r17.b();
        h17 h17Var = r17.c().e;
        if (h17Var instanceof g17) {
            return (g17) h17Var;
        }
        return null;
    }

    public final w64 b(p17 p17Var) {
        if (p17Var != null) {
            String str = p17Var.c;
            ot otVar = this.w;
            if (otVar == null || !otVar.containsKey(str)) {
                return null;
            }
            return new w64((f17) this.w.get(str), (byte) 20);
        }
        t8d.i("route must not be null");
        return null;
    }

    public final i17 c() {
        r17.b();
        return this.a.a;
    }

    public final boolean d() {
        r17.b();
        p17 p17Var = r17.c().v;
        if (p17Var != null) {
            if (p17Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((fj4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        xpb.d("There is no default route.  The media router has not yet been fully initialized.");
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
        r17.b();
        if (r17.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(j17 j17Var) {
        if (j17Var != null) {
            r17.b();
            j17Var.a();
            if (!j17Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : j17Var.b) {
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
        ih6.i("selector must not be null");
        return false;
    }

    public final int i(defpackage.l07 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p17.i(l07):int");
    }

    public final void j(int i) {
        h17 h17Var;
        h17 h17Var2;
        r17.b();
        e55 c = r17.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (h17Var2 = c.e) != null) {
            h17Var2.f(min);
        } else if (!hashMap.isEmpty() && (h17Var = (h17) hashMap.get(this.c)) != null) {
            h17Var.f(min);
        }
    }

    public final void k(int i) {
        h17 h17Var;
        h17 h17Var2;
        r17.b();
        if (i != 0) {
            e55 c = r17.c();
            HashMap hashMap = c.b;
            if (this == c.d && (h17Var2 = c.e) != null) {
                h17Var2.i(i);
            } else if (!hashMap.isEmpty() && (h17Var = (h17) hashMap.get(this.c)) != null) {
                h17Var.i(i);
            }
        }
    }

    public final void l() {
        r17.b();
        r17.c().i(this, 3);
    }

    public final boolean m(String str) {
        r17.b();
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
            ?? auaVar = new aua(0);
            this.w = auaVar;
            otVar2 = auaVar;
        }
        otVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f17 f17Var = (f17) obj;
            p17 a = this.a.a(f17Var.a.d());
            if (a != null) {
                this.w.put(a.c, f17Var);
                int i2 = f17Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        r17.c().a.b(259, this);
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
                    sb.append(((p17) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
