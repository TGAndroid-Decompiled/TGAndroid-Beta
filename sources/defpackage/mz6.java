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
public final class mz6 {
    public final lz6 a;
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
    public hy6 u;
    public os w;
    public final ArrayList k = new ArrayList();
    public int r = -1;
    public ArrayList v = new ArrayList();

    public mz6(lz6 lz6Var, String str, String str2, boolean z) {
        this.a = lz6Var;
        this.b = str;
        this.c = str2;
        this.h = z;
    }

    public static cz6 a() {
        oz6.b();
        dz6 dz6Var = oz6.c().e;
        if (dz6Var instanceof cz6) {
            return (cz6) dz6Var;
        }
        return null;
    }

    public final sq3 b(mz6 mz6Var) {
        if (mz6Var != null) {
            String str = mz6Var.c;
            os osVar = this.w;
            if (osVar == null || !osVar.containsKey(str)) {
                return null;
            }
            return new sq3((bz6) this.w.get(str));
        }
        p5d.j("route must not be null");
        return null;
    }

    public final ez6 c() {
        oz6.b();
        return this.a.a;
    }

    public final boolean d() {
        oz6.b();
        mz6 mz6Var = oz6.c().v;
        if (mz6Var != null) {
            if (mz6Var != this && this.n != 3) {
                if (!TextUtils.equals(((ComponentName) ((li4) c().d).b).getPackageName(), "android") || !m("android.media.intent.category.LIVE_AUDIO") || m("android.media.intent.category.LIVE_VIDEO")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        nmb.g("There is no default route.  The media router has not yet been fully initialized.");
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
        oz6.b();
        if (oz6.c().e() == this) {
            return true;
        }
        return false;
    }

    public final boolean h(gz6 gz6Var) {
        if (gz6Var != null) {
            oz6.b();
            gz6Var.a();
            if (!gz6Var.b.isEmpty()) {
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        for (String str : gz6Var.b) {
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
        te6.j("selector must not be null");
        return false;
    }

    public final int i(defpackage.hy6 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz6.i(hy6):int");
    }

    public final void j(int i) {
        dz6 dz6Var;
        dz6 dz6Var2;
        oz6.b();
        p25 c = oz6.c();
        int min = Math.min(this.q, Math.max(0, i));
        HashMap hashMap = c.b;
        if (this == c.d && (dz6Var2 = c.e) != null) {
            dz6Var2.f(min);
        } else if (!hashMap.isEmpty() && (dz6Var = (dz6) hashMap.get(this.c)) != null) {
            dz6Var.f(min);
        }
    }

    public final void k(int i) {
        dz6 dz6Var;
        dz6 dz6Var2;
        oz6.b();
        if (i != 0) {
            p25 c = oz6.c();
            HashMap hashMap = c.b;
            if (this == c.d && (dz6Var2 = c.e) != null) {
                dz6Var2.i(i);
            } else if (!hashMap.isEmpty() && (dz6Var = (dz6) hashMap.get(this.c)) != null) {
                dz6Var.i(i);
            }
        }
    }

    public final void l() {
        oz6.b();
        oz6.c().i(this, 3);
    }

    public final boolean m(String str) {
        oz6.b();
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
            ?? rqaVar = new rqa(0);
            this.w = rqaVar;
            osVar2 = rqaVar;
        }
        osVar2.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bz6 bz6Var = (bz6) obj;
            mz6 a = this.a.a(bz6Var.a.d());
            if (a != null) {
                this.w.put(a.c, bz6Var);
                int i2 = bz6Var.b;
                if (i2 == 2 || i2 == 3) {
                    this.v.add(a);
                }
            }
        }
        oz6.c().a.b(259, this);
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
                    sb.append(((mz6) this.v.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
