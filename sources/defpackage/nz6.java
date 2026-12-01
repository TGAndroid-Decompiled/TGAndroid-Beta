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
public final class nz6 {
    public final mz6 a;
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
    public iy6 u;
    public os w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public nz6(mz6 mz6Var, String str, String str2, boolean z) {
        this.a = mz6Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static dz6 a() {
        pz6.b();
        ez6 ez6Var = pz6.c().e;
        if (ez6Var instanceof dz6) {
            return (dz6) ez6Var;
        }
        return null;
    }

    public final tq3 b(nz6 nz6Var) {
        if (nz6Var != null) {
            String str = nz6Var.c;
            os osVar = this.w;
            if (osVar == null || !osVar.containsKey(str)) {
                return null;
            }
            return new tq3((cz6) this.w.get(str));
        }
        s5d.j("route must not be null");
        return null;
    }

    public final fz6 c() {
        pz6.b();
        return this.a.a;
    }

    public final boolean d() {
        pz6.b();
        nz6 nz6Var = pz6.c().v;
        if (nz6Var != null) {
            if (nz6Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((mi4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        qmb.g("There is no default route.  The media router has not yet been fully initialized.");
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
        pz6.b();
        if (pz6.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(hz6 hz6Var) {
        if (hz6Var != null) {
            pz6.b();
            hz6Var.a();
            if (!hz6Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : hz6Var.b) {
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
        ue6.j("selector must not be null");
        return false;
    }

    public final int i(defpackage.iy6 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz6.i(iy6):int");
    }

    public final void j(int i) {
        ez6 ez6Var;
        ez6 ez6Var2;
        pz6.b();
        q25 c = pz6.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (ez6Var2 = c.e) != null) {
            ez6Var2.f(min);
        } else if (!hashMap.isEmpty() && (ez6Var = (ez6) hashMap.get(this.c)) != null) {
            ez6Var.f(min);
        }
    }

    public final void k(int i) {
        ez6 ez6Var;
        ez6 ez6Var2;
        pz6.b();
        if (i != 0) {
            q25 c = pz6.c();
            HashMap hashMap = c.b;
            if (this == c.d && (ez6Var2 = c.e) != null) {
                ez6Var2.i(i);
            } else if (!hashMap.isEmpty() && (ez6Var = (ez6) hashMap.get(this.c)) != null) {
                ez6Var.i(i);
            }
        }
    }

    public final void l() {
        pz6.b();
        pz6.c().i(this, 3);
    }

    public final boolean m(String str) {
        pz6.b();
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
        os osVar = this.w;
        int i = 0;
        os osVar2 = osVar;
        if (osVar == null) {
            ?? uqaVar = new uqa(0);
            this.w = uqaVar;
            osVar2 = uqaVar;
        }
        osVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cz6 cz6Var = (cz6) obj;
            nz6 a = this.a.a(cz6Var.a.d());
            if (a != null) {
                this.w.put(a.c, cz6Var);
                int i2 = cz6Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        pz6.c().a.b(259, this);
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
                    sb.append(((nz6) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
