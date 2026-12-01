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
public final class p25 {
    public static final int F = 0;
    public jy6 A;
    public int B;
    public un3 C;
    public u07 D;
    public final eo3 E;
    public final dg3 c;
    public mz6 d;
    public dz6 e;
    public hmd f;
    public kz6 g;
    public final Context h;
    public final iv4 n;
    public final th4 o;
    public final boolean p;
    public final boolean q;
    public ox6 r;
    public final ak8 s;
    public final cg2 t;
    public qz6 u;
    public mz6 v;
    public mz6 w;
    public mz6 x;
    public cz6 y;
    public jy6 z;
    public final m25 a = new m25(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public p25(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p25.<init>(android.content.Context):void");
    }

    public final void a(ez6 ez6Var, boolean z) {
        if (d(ez6Var) == null) {
            lz6 lz6Var = new lz6(ez6Var, z);
            this.l.add(lz6Var);
            this.a.b(513, lz6Var);
            m(lz6Var, (eq4) ez6Var.n);
            oz6.b();
            ez6Var.f = this.o;
            ez6Var.h(this.z);
        }
    }

    public final String b(lz6 lz6Var, String str) {
        String q;
        String flattenToShortString = ((ComponentName) lz6Var.d.b).flattenToShortString();
        boolean z = lz6Var.c;
        if (z) {
            q = str;
        } else {
            q = nf4.q(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((mz6) arrayList.get(i)).c.equals(q)) {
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
                            if (((mz6) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new b28(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new b28(flattenToShortString, str), q);
        return q;
    }

    public final mz6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mz6 mz6Var = (mz6) obj;
            if (mz6Var != this.v && mz6Var.c() == this.s && mz6Var.m("android.media.intent.category.LIVE_AUDIO") && !mz6Var.m("android.media.intent.category.LIVE_VIDEO") && mz6Var.f()) {
                return mz6Var;
            }
        }
        return this.v;
    }

    public final lz6 d(ez6 ez6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            lz6 lz6Var = (lz6) obj;
            if (lz6Var.a == ez6Var) {
                return lz6Var;
            }
        }
        return null;
    }

    public final mz6 e() {
        mz6 mz6Var = this.d;
        if (mz6Var != null) {
            return mz6Var;
        }
        rmb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            qz6 qz6Var = this.u;
            if (qz6Var == null || qz6Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<mz6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (mz6 mz6Var : unmodifiableList) {
                hashSet.add(mz6Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    dz6 dz6Var = (dz6) entry.getValue();
                    dz6Var.h(0);
                    dz6Var.d();
                    it.remove();
                }
            }
            for (mz6 mz6Var2 : unmodifiableList) {
                if (!hashMap.containsKey(mz6Var2.c)) {
                    dz6 e = mz6Var2.c().e(mz6Var2.b, this.d.b);
                    e.e();
                    hashMap.put(mz6Var2.c, e);
                }
            }
        }
    }

    public final void h(p25 p25Var, mz6 mz6Var, dz6 dz6Var, int i, mz6 mz6Var2, ArrayList arrayList) {
        hmd hmdVar;
        kz6 kz6Var = this.g;
        if (kz6Var != null) {
            kz6Var.f();
            this.g = null;
        }
        kz6 kz6Var2 = new kz6(p25Var, mz6Var, dz6Var, i, mz6Var2, arrayList);
        this.g = kz6Var2;
        if (kz6Var2.b == 3 && (hmdVar = this.f) != null) {
            mz6 mz6Var3 = this.d;
            mz6 mz6Var4 = (mz6) kz6Var2.h;
            hmd.c.b("Prepare transfer from Route(%s) to Route(%s)", mz6Var3, mz6Var4);
            ?? obj = new Object();
            obj.c = new Object();
            ja1 ja1Var = new ja1(obj);
            ia1 ia1Var = ja1Var.b;
            obj.b = ja1Var;
            obj.a = ild.class;
            try {
                obj.a = Boolean.valueOf(hmdVar.b.post(new rd1(hmdVar, mz6Var3, mz6Var4, obj, (byte) 2)));
            } catch (Exception e) {
                ia1Var.l(e);
            }
            kz6 kz6Var3 = this.g;
            p25 p25Var2 = (p25) ((WeakReference) kz6Var3.s).get();
            if (p25Var2 != null && p25Var2.g == kz6Var3) {
                if (((ja1) kz6Var3.w) == null) {
                    kz6Var3.w = ja1Var;
                    jz6 jz6Var = new jz6(kz6Var3, (byte) 0);
                    m25 m25Var = p25Var2.a;
                    Objects.requireNonNull(m25Var);
                    ia1Var.b(jz6Var, new sf2(m25Var, (byte) 2));
                    return;
                }
                rmb.g("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            kz6Var3.f();
            return;
        }
        kz6Var2.m();
    }

    public final void i(mz6 mz6Var, int i) {
        if (!this.j.contains(mz6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + mz6Var);
        } else if (!mz6Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + mz6Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                ez6 c = mz6Var.c();
                ox6 ox6Var = this.r;
                if (c == ox6Var && this.d != mz6Var) {
                    ox6Var.s(mz6Var.b);
                    return;
                }
            }
            j(mz6Var, i);
        }
    }

    public final void j(mz6 mz6Var, int i) {
        eq4 eq4Var;
        if (this.d == mz6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            cz6 cz6Var = this.y;
            if (cz6Var != null) {
                cz6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (eq4Var = mz6Var.a.e) != null && eq4Var.c) {
            cz6 c = mz6Var.c().c(mz6Var.b);
            if (c != null) {
                Executor g = qr.g(this.h);
                eo3 eo3Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (eo3Var != null) {
                            c.b = g;
                            c.c = eo3Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                hy6 hy6Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new az6(c, eo3Var, hy6Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = mz6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + mz6Var);
        }
        dz6 d = mz6Var.c().d(mz6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = mz6Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new b28(null, mz6Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, mz6Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p25.k():void");
    }

    public final void l() {
        int i;
        mz6 mz6Var = this.d;
        if (mz6Var != null) {
            int i2 = mz6Var.p;
            iv4 iv4Var = this.n;
            iv4Var.a = i2;
            iv4Var.b = mz6Var.q;
            int i3 = 0;
            if (mz6Var.e() && !oz6.g()) {
                i = 0;
            } else {
                i = mz6Var.o;
            }
            iv4Var.c = i;
            iv4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                iv4Var.e = ox6.p(this.e);
            } else {
                iv4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                un3 un3Var = this.C;
                if (un3Var != null) {
                    mz6 mz6Var2 = this.d;
                    mz6 mz6Var3 = this.v;
                    if (mz6Var3 != null) {
                        if (mz6Var2 != mz6Var3 && mz6Var2 != this.w) {
                            if (iv4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = iv4Var.b;
                            int i6 = iv4Var.a;
                            String str = (String) iv4Var.e;
                            u07 u07Var = (u07) un3Var.b;
                            if (u07Var != null) {
                                wz3 wz3Var = (wz3) un3Var.c;
                                if (wz3Var != null && i4 == 0 && i5 == 0) {
                                    wz3Var.c = i6;
                                    rtc.a(wz3Var.b(), i6);
                                    return;
                                }
                                wz3 wz3Var2 = new wz3(un3Var, i4, i5, i6, str);
                                un3Var.c = wz3Var2;
                                ((h07) u07Var.b).a.setPlaybackToRemote(wz3Var2.b());
                                return;
                            }
                            return;
                        }
                        un3Var.o();
                        return;
                    }
                    rmb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((o25) arrayList.get(0)).getClass();
            throw null;
        }
        un3 un3Var2 = this.C;
        if (un3Var2 != null) {
            un3Var2.o();
        }
    }

    public final void m(defpackage.lz6 r20, defpackage.eq4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p25.m(lz6, eq4):void");
    }

    public final int n(mz6 mz6Var, hy6 hy6Var) {
        int i = mz6Var.i(hy6Var);
        if (i != 0) {
            int i2 = i & 1;
            m25 m25Var = this.a;
            if (i2 != 0) {
                m25Var.b(259, mz6Var);
            }
            if ((i & 2) != 0) {
                m25Var.b(260, mz6Var);
            }
            if ((i & 4) != 0) {
                m25Var.b(261, mz6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        mz6 mz6Var = this.v;
        if (mz6Var != null && !mz6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        mz6 mz6Var2 = this.v;
        ak8 ak8Var = this.s;
        ArrayList arrayList = this.j;
        if (mz6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                mz6 mz6Var3 = (mz6) obj;
                if (mz6Var3.c() == ak8Var && mz6Var3.b.equals("DEFAULT_ROUTE") && mz6Var3.f()) {
                    this.v = mz6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        mz6 mz6Var4 = this.w;
        if (mz6Var4 != null && !mz6Var4.f()) {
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
                mz6 mz6Var5 = (mz6) obj2;
                if (mz6Var5.c() == ak8Var && mz6Var5.m("android.media.intent.category.LIVE_AUDIO") && !mz6Var5.m("android.media.intent.category.LIVE_VIDEO") && mz6Var5.f()) {
                    this.w = mz6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        mz6 mz6Var6 = this.d;
        if (mz6Var6 != null && mz6Var6.g) {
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
