package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
public final class q25 {
    public static final int F = 0;
    public ky6 A;
    public int B;
    public vn3 C;
    public v07 D;
    public final fo3 E;
    public final dg3 c;
    public nz6 d;
    public ez6 e;
    public gmd f;
    public lz6 g;
    public final Context h;
    public final jv4 n;
    public final uh4 o;
    public final boolean p;
    public final boolean q;
    public px6 r;
    public final yj8 s;
    public final cg2 t;
    public rz6 u;
    public nz6 v;
    public nz6 w;
    public nz6 x;
    public dz6 y;
    public ky6 z;
    public final n25 a = new n25(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public q25(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q25.<init>(android.content.Context):void");
    }

    public final void a(fz6 fz6Var, boolean z) {
        if (d(fz6Var) == null) {
            mz6 mz6Var = new mz6(fz6Var, z);
            this.l.add(mz6Var);
            this.a.b(513, mz6Var);
            m(mz6Var, (fq4) fz6Var.n);
            pz6.b();
            fz6Var.f = this.o;
            fz6Var.h(this.z);
        }
    }

    public final String b(mz6 mz6Var, String str) {
        String q;
        String flattenToShortString = ((ComponentName) mz6Var.d.b).flattenToShortString();
        boolean z = mz6Var.c;
        if (z) {
            q = str;
        } else {
            q = of4.q(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((nz6) arrayList.get(i)).c.equals(q)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", m00.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = q + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((nz6) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new a28(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new a28(flattenToShortString, str), q);
        return q;
    }

    public final nz6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nz6 nz6Var = (nz6) obj;
            if (nz6Var != this.v && nz6Var.c() == this.s && nz6Var.m("android.media.intent.category.LIVE_AUDIO") && !nz6Var.m("android.media.intent.category.LIVE_VIDEO") && nz6Var.f()) {
                return nz6Var;
            }
        }
        return this.v;
    }

    public final mz6 d(fz6 fz6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mz6 mz6Var = (mz6) obj;
            if (mz6Var.a == fz6Var) {
                return mz6Var;
            }
        }
        return null;
    }

    public final nz6 e() {
        nz6 nz6Var = this.d;
        if (nz6Var != null) {
            return nz6Var;
        }
        qmb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            rz6 rz6Var = this.u;
            if (rz6Var == null || rz6Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<nz6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (nz6 nz6Var : unmodifiableList) {
                hashSet.add(nz6Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    ez6 ez6Var = (ez6) entry.getValue();
                    ez6Var.h(0);
                    ez6Var.d();
                    it.remove();
                }
            }
            for (nz6 nz6Var2 : unmodifiableList) {
                if (!hashMap.containsKey(nz6Var2.c)) {
                    ez6 e = nz6Var2.c().e(nz6Var2.b, this.d.b);
                    e.e();
                    hashMap.put(nz6Var2.c, e);
                }
            }
        }
    }

    public final void h(q25 q25Var, nz6 nz6Var, ez6 ez6Var, int i, nz6 nz6Var2, ArrayList arrayList) {
        gmd gmdVar;
        lz6 lz6Var = this.g;
        if (lz6Var != null) {
            lz6Var.f();
            this.g = null;
        }
        lz6 lz6Var2 = new lz6(q25Var, nz6Var, ez6Var, i, nz6Var2, arrayList);
        this.g = lz6Var2;
        if (lz6Var2.b == 3 && (gmdVar = this.f) != null) {
            nz6 nz6Var3 = this.d;
            nz6 nz6Var4 = (nz6) lz6Var2.h;
            gmd.c.b("Prepare transfer from Route(%s) to Route(%s)", nz6Var3, nz6Var4);
            ?? obj = new Object();
            obj.c = new Object();
            ja1 ja1Var = new ja1(obj);
            ia1 ia1Var = ja1Var.b;
            obj.b = ja1Var;
            obj.a = hld.class;
            try {
                obj.a = Boolean.valueOf(gmdVar.b.post(new rd1(gmdVar, nz6Var3, nz6Var4, obj, (byte) 2)));
            } catch (Exception e) {
                ia1Var.l(e);
            }
            lz6 lz6Var3 = this.g;
            q25 q25Var2 = (q25) ((WeakReference) lz6Var3.s).get();
            if (q25Var2 != null && q25Var2.g == lz6Var3) {
                if (((ja1) lz6Var3.w) == null) {
                    lz6Var3.w = ja1Var;
                    kz6 kz6Var = new kz6(lz6Var3, (byte) 0);
                    n25 n25Var = q25Var2.a;
                    Objects.requireNonNull(n25Var);
                    ia1Var.b(kz6Var, new sf2(n25Var, (byte) 2));
                    return;
                }
                qmb.g("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            lz6Var3.f();
            return;
        }
        lz6Var2.m();
    }

    public final void i(nz6 nz6Var, int i) {
        if (!this.j.contains(nz6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + nz6Var);
        } else if (!nz6Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + nz6Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                fz6 c = nz6Var.c();
                px6 px6Var = this.r;
                if (c == px6Var && this.d != nz6Var) {
                    px6Var.s(nz6Var.b);
                    return;
                }
            }
            j(nz6Var, i);
        }
    }

    public final void j(nz6 nz6Var, int i) {
        fq4 fq4Var;
        if (this.d == nz6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            dz6 dz6Var = this.y;
            if (dz6Var != null) {
                dz6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (fq4Var = nz6Var.a.e) != null && fq4Var.c) {
            dz6 c = nz6Var.c().c(nz6Var.b);
            if (c != null) {
                Executor g = qr.g(this.h);
                fo3 fo3Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (fo3Var != null) {
                            c.b = g;
                            c.c = fo3Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                iy6 iy6Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new bz6(c, fo3Var, iy6Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = nz6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + nz6Var);
        }
        ez6 d = nz6Var.c().d(nz6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = nz6Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new a28(null, nz6Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, nz6Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q25.k():void");
    }

    public final void l() {
        int i;
        nz6 nz6Var = this.d;
        if (nz6Var != null) {
            int i2 = nz6Var.p;
            jv4 jv4Var = this.n;
            jv4Var.a = i2;
            jv4Var.b = nz6Var.q;
            int i3 = 0;
            if (nz6Var.e() && !pz6.g()) {
                i = 0;
            } else {
                i = nz6Var.o;
            }
            jv4Var.c = i;
            jv4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                jv4Var.e = px6.p(this.e);
            } else {
                jv4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                vn3 vn3Var = this.C;
                if (vn3Var != null) {
                    nz6 nz6Var2 = this.d;
                    nz6 nz6Var3 = this.v;
                    if (nz6Var3 != null) {
                        if (nz6Var2 != nz6Var3 && nz6Var2 != this.w) {
                            if (jv4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = jv4Var.b;
                            int i6 = jv4Var.a;
                            String str = (String) jv4Var.e;
                            v07 v07Var = (v07) vn3Var.b;
                            if (v07Var != null) {
                                xz3 xz3Var = (xz3) vn3Var.c;
                                if (xz3Var != null && i4 == 0 && i5 == 0) {
                                    xz3Var.c = i6;
                                    ptc.a(xz3Var.b(), i6);
                                    return;
                                }
                                xz3 xz3Var2 = new xz3(vn3Var, i4, i5, i6, str);
                                vn3Var.c = xz3Var2;
                                ((i07) v07Var.b).a.setPlaybackToRemote(xz3Var2.b());
                                return;
                            }
                            return;
                        }
                        vn3Var.o();
                        return;
                    }
                    qmb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((p25) arrayList.get(0)).getClass();
            throw null;
        }
        vn3 vn3Var2 = this.C;
        if (vn3Var2 != null) {
            vn3Var2.o();
        }
    }

    public final void m(defpackage.mz6 r20, defpackage.fq4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q25.m(mz6, fq4):void");
    }

    public final int n(nz6 nz6Var, iy6 iy6Var) {
        int i = nz6Var.i(iy6Var);
        if (i != 0) {
            int i2 = i & 1;
            n25 n25Var = this.a;
            if (i2 != 0) {
                n25Var.b(259, nz6Var);
            }
            if ((i & 2) != 0) {
                n25Var.b(260, nz6Var);
            }
            if ((i & 4) != 0) {
                n25Var.b(261, nz6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        nz6 nz6Var = this.v;
        if (nz6Var != null && !nz6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        nz6 nz6Var2 = this.v;
        yj8 yj8Var = this.s;
        ArrayList arrayList = this.j;
        if (nz6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                nz6 nz6Var3 = (nz6) obj;
                if (nz6Var3.c() == yj8Var && nz6Var3.b.equals("DEFAULT_ROUTE") && nz6Var3.f()) {
                    this.v = nz6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        nz6 nz6Var4 = this.w;
        if (nz6Var4 != null && !nz6Var4.f()) {
            Log.i("GlobalMediaRouter", "Clearing the bluetooth route because it is no longer selectable: " + this.w);
            this.w = null;
        }
        if (this.w == null) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                Object obj2 = arrayList.get(i2);
                i2++;
                nz6 nz6Var5 = (nz6) obj2;
                if (nz6Var5.c() == yj8Var && nz6Var5.m("android.media.intent.category.LIVE_AUDIO") && !nz6Var5.m("android.media.intent.category.LIVE_VIDEO") && nz6Var5.f()) {
                    this.w = nz6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        nz6 nz6Var6 = this.d;
        if (nz6Var6 != null && nz6Var6.g) {
            if (z) {
                g();
                l();
                return;
            }
            return;
        }
        Log.i("GlobalMediaRouter", "Unselecting the current route because it is no longer selectable: " + this.d);
        j(c(), 0);
    }
}
