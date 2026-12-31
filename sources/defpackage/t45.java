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
public final class t45 {
    public static final int F = 0;
    public vy6 A;
    public int B;
    public oh2 C;
    public f17 D;
    public final b93 E;
    public final rg3 c;
    public xz6 d;
    public pz6 e;
    public mpg f;
    public vz6 g;
    public final Context h;
    public final xv4 n;
    public final bn3 o;
    public final boolean p;
    public final boolean q;
    public by6 r;
    public final tk8 s;
    public final ff2 t;
    public b07 u;
    public xz6 v;
    public xz6 w;
    public xz6 x;
    public oz6 y;
    public vy6 z;
    public final q45 a = new q45(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public t45(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t45.<init>(android.content.Context):void");
    }

    public final void a(qz6 qz6Var, boolean z) {
        if (d(qz6Var) == null) {
            wz6 wz6Var = new wz6(qz6Var, z);
            this.l.add(wz6Var);
            this.a.b(513, wz6Var);
            m(wz6Var, (lq4) qz6Var.n);
            zz6.b();
            qz6Var.f = this.o;
            qz6Var.h(this.z);
        }
    }

    public final String b(wz6 wz6Var, String str) {
        String s;
        String flattenToShortString = ((ComponentName) wz6Var.d.b).flattenToShortString();
        boolean z = wz6Var.c;
        if (z) {
            s = str;
        } else {
            s = of4.s(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((xz6) arrayList.get(i)).c.equals(s)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", c50.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = s + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((xz6) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new v38(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new v38(flattenToShortString, str), s);
        return s;
    }

    public final xz6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xz6 xz6Var = (xz6) obj;
            if (xz6Var != this.v && xz6Var.c() == this.s && xz6Var.m("android.media.intent.category.LIVE_AUDIO") && !xz6Var.m("android.media.intent.category.LIVE_VIDEO") && xz6Var.f()) {
                return xz6Var;
            }
        }
        return this.v;
    }

    public final wz6 d(qz6 qz6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wz6 wz6Var = (wz6) obj;
            if (wz6Var.a == qz6Var) {
                return wz6Var;
            }
        }
        return null;
    }

    public final xz6 e() {
        xz6 xz6Var = this.d;
        if (xz6Var != null) {
            return xz6Var;
        }
        une.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            b07 b07Var = this.u;
            if (b07Var == null || b07Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<xz6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (xz6 xz6Var : unmodifiableList) {
                hashSet.add(xz6Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    pz6 pz6Var = (pz6) entry.getValue();
                    pz6Var.h(0);
                    pz6Var.d();
                    it.remove();
                }
            }
            for (xz6 xz6Var2 : unmodifiableList) {
                if (!hashMap.containsKey(xz6Var2.c)) {
                    pz6 e = xz6Var2.c().e(xz6Var2.b, this.d.b);
                    e.e();
                    hashMap.put(xz6Var2.c, e);
                }
            }
        }
    }

    public final void h(t45 t45Var, xz6 xz6Var, pz6 pz6Var, int i, xz6 xz6Var2, ArrayList arrayList) {
        mpg mpgVar;
        vz6 vz6Var = this.g;
        if (vz6Var != null) {
            vz6Var.a();
            this.g = null;
        }
        vz6 vz6Var2 = new vz6(t45Var, xz6Var, pz6Var, i, xz6Var2, arrayList);
        this.g = vz6Var2;
        if (vz6Var2.b == 3 && (mpgVar = this.f) != null) {
            xz6 xz6Var3 = this.d;
            xz6 xz6Var4 = (xz6) vz6Var2.g;
            mpg.c.b("Prepare transfer from Route(%s) to Route(%s)", xz6Var3, xz6Var4);
            ?? obj = new Object();
            obj.c = new Object();
            xa1 xa1Var = new xa1(obj);
            wa1 wa1Var = xa1Var.b;
            obj.b = xa1Var;
            obj.a = oog.class;
            try {
                obj.a = Boolean.valueOf(mpgVar.b.post(new fe1(mpgVar, xz6Var3, xz6Var4, obj, (byte) 2)));
            } catch (Exception e) {
                wa1Var.l(e);
            }
            vz6 vz6Var3 = this.g;
            t45 t45Var2 = (t45) ((WeakReference) vz6Var3.j).get();
            if (t45Var2 != null && t45Var2.g == vz6Var3) {
                if (((xa1) vz6Var3.k) == null) {
                    vz6Var3.k = xa1Var;
                    uz6 uz6Var = new uz6(vz6Var3, (byte) 0);
                    q45 q45Var = t45Var2.a;
                    Objects.requireNonNull(q45Var);
                    wa1Var.b(uz6Var, new xe2(q45Var, (byte) 1));
                    return;
                }
                une.b("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            vz6Var3.a();
            return;
        }
        vz6Var2.b();
    }

    public final void i(xz6 xz6Var, int i) {
        if (!this.j.contains(xz6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + xz6Var);
        } else if (!xz6Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + xz6Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                qz6 c = xz6Var.c();
                by6 by6Var = this.r;
                if (c == by6Var && this.d != xz6Var) {
                    by6Var.s(xz6Var.b);
                    return;
                }
            }
            j(xz6Var, i);
        }
    }

    public final void j(xz6 xz6Var, int i) {
        lq4 lq4Var;
        if (this.d == xz6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            oz6 oz6Var = this.y;
            if (oz6Var != null) {
                oz6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (lq4Var = xz6Var.a.e) != null && lq4Var.c) {
            oz6 c = xz6Var.c().c(xz6Var.b);
            if (c != null) {
                Executor k = re.k(this.h);
                b93 b93Var = this.E;
                synchronized (c.a) {
                    if (k != null) {
                        if (b93Var != null) {
                            c.b = k;
                            c.c = b93Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                ty6 ty6Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new mz6(c, b93Var, ty6Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = xz6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + xz6Var);
        }
        pz6 d = xz6Var.c().d(xz6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = xz6Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new v38(null, xz6Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, xz6Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t45.k():void");
    }

    public final void l() {
        int i;
        xz6 xz6Var = this.d;
        if (xz6Var != null) {
            int i2 = xz6Var.p;
            xv4 xv4Var = this.n;
            xv4Var.a = i2;
            xv4Var.b = xz6Var.q;
            int i3 = 0;
            if (xz6Var.e() && !zz6.g()) {
                i = 0;
            } else {
                i = xz6Var.o;
            }
            xv4Var.c = i;
            xv4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                xv4Var.e = by6.p(this.e);
            } else {
                xv4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                oh2 oh2Var = this.C;
                if (oh2Var != null) {
                    xz6 xz6Var2 = this.d;
                    xz6 xz6Var3 = this.v;
                    if (xz6Var3 != null) {
                        if (xz6Var2 != xz6Var3 && xz6Var2 != this.w) {
                            if (xv4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = xv4Var.b;
                            int i6 = xv4Var.a;
                            String str = (String) xv4Var.e;
                            f17 f17Var = (f17) oh2Var.b;
                            if (f17Var != null) {
                                o04 o04Var = (o04) oh2Var.c;
                                if (o04Var != null && i4 == 0 && i5 == 0) {
                                    o04Var.c = i6;
                                    kxf.a(o04Var.b(), i6);
                                    return;
                                }
                                o04 o04Var2 = new o04(i4, i5, i6, oh2Var, str);
                                oh2Var.c = o04Var2;
                                ((s07) f17Var.b).a.setPlaybackToRemote(o04Var2.b());
                                return;
                            }
                            return;
                        }
                        oh2Var.i();
                        return;
                    }
                    une.b("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((s45) arrayList.get(0)).getClass();
            throw null;
        }
        oh2 oh2Var2 = this.C;
        if (oh2Var2 != null) {
            oh2Var2.i();
        }
    }

    public final void m(defpackage.wz6 r20, defpackage.lq4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t45.m(wz6, lq4):void");
    }

    public final int n(xz6 xz6Var, ty6 ty6Var) {
        int i = xz6Var.i(ty6Var);
        if (i != 0) {
            int i2 = i & 1;
            q45 q45Var = this.a;
            if (i2 != 0) {
                q45Var.b(259, xz6Var);
            }
            if ((i & 2) != 0) {
                q45Var.b(260, xz6Var);
            }
            if ((i & 4) != 0) {
                q45Var.b(261, xz6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        xz6 xz6Var = this.v;
        if (xz6Var != null && !xz6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        xz6 xz6Var2 = this.v;
        tk8 tk8Var = this.s;
        ArrayList arrayList = this.j;
        if (xz6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                xz6 xz6Var3 = (xz6) obj;
                if (xz6Var3.c() == tk8Var && xz6Var3.b.equals("DEFAULT_ROUTE") && xz6Var3.f()) {
                    this.v = xz6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        xz6 xz6Var4 = this.w;
        if (xz6Var4 != null && !xz6Var4.f()) {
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
                xz6 xz6Var5 = (xz6) obj2;
                if (xz6Var5.c() == tk8Var && xz6Var5.m("android.media.intent.category.LIVE_AUDIO") && !xz6Var5.m("android.media.intent.category.LIVE_VIDEO") && xz6Var5.f()) {
                    this.w = xz6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        xz6 xz6Var6 = this.d;
        if (xz6Var6 != null && xz6Var6.g) {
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
