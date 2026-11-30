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
public final class nx6 {
    public final mx6 a;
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
    public iw6 u;
    public ps w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public nx6(mx6 mx6Var, String str, String str2, boolean z) {
        this.a = mx6Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static dx6 a() {
        px6.b();
        ex6 ex6Var = px6.c().e;
        if (ex6Var instanceof dx6) {
            return (dx6) ex6Var;
        }
        return null;
    }

    public final e44 b(nx6 nx6Var) {
        if (nx6Var != null) {
            String str = nx6Var.c;
            ps psVar = this.w;
            if (psVar == null || !psVar.containsKey(str)) {
                return null;
            }
            return new e44((cx6) this.w.get(str), (byte) 17);
        }
        m6d.h("route must not be null");
        return null;
    }

    public final fx6 c() {
        px6.b();
        return this.a.a;
    }

    public final boolean d() {
        px6.b();
        nx6 nx6Var = px6.c().v;
        if (nx6Var != null) {
            if (nx6Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((ui4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        wtb.i("There is no default route.  The media router has not yet been fully initialized.");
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
        px6.b();
        if (px6.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(hx6 hx6Var) {
        if (hx6Var != null) {
            px6.b();
            hx6Var.a();
            if (!hx6Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : hx6Var.b) {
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
        kr5.i("selector must not be null");
        return false;
    }

    public final int i(defpackage.iw6 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx6.i(iw6):int");
    }

    public final void j(int i) {
        ex6 ex6Var;
        ex6 ex6Var2;
        px6.b();
        x05 c = px6.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (ex6Var2 = c.e) != null) {
            ex6Var2.f(min);
        } else if (!hashMap.isEmpty() && (ex6Var = (ex6) hashMap.get(this.c)) != null) {
            ex6Var.f(min);
        }
    }

    public final void k(int i) {
        ex6 ex6Var;
        ex6 ex6Var2;
        px6.b();
        if (i != 0) {
            x05 c = px6.c();
            HashMap hashMap = c.b;
            if (this == c.d && (ex6Var2 = c.e) != null) {
                ex6Var2.i(i);
            } else if (!hashMap.isEmpty() && (ex6Var = (ex6) hashMap.get(this.c)) != null) {
                ex6Var.i(i);
            }
        }
    }

    public final void l() {
        px6.b();
        px6.c().i(this, 3);
    }

    public final boolean m(String str) {
        px6.b();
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
            ?? goaVar = new goa(0);
            this.w = goaVar;
            psVar2 = goaVar;
        }
        psVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cx6 cx6Var = (cx6) obj;
            nx6 a = this.a.a(cx6Var.a.d());
            if (a != null) {
                this.w.put(a.c, cx6Var);
                int i2 = cx6Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        px6.c().a.b(259, this);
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
                    sb.append(((nx6) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
