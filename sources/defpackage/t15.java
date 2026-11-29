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
public final class t15 {
    public static final int F = 0;
    public ex6 A;
    public int B;
    public wn3 C;
    public oz6 D;
    public final ci4 E;
    public final gg3 c;
    public gy6 d;
    public yx6 e;
    public xjd f;
    public ey6 g;
    public final Context h;
    public final mu4 n;
    public final tk3 o;
    public final boolean p;
    public final boolean q;
    public iw6 r;
    public final vh8 s;
    public final fg2 t;
    public ky6 u;
    public gy6 v;
    public gy6 w;
    public gy6 x;
    public xx6 y;
    public ex6 z;
    public final q15 a = new q15(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public t15(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t15.<init>(android.content.Context):void");
    }

    public final void a(zx6 zx6Var, boolean z) {
        if (d(zx6Var) == null) {
            fy6 fy6Var = new fy6(zx6Var, z);
            this.l.add(fy6Var);
            this.a.b(513, fy6Var);
            m(fy6Var, (ip4) zx6Var.n);
            iy6.b();
            zx6Var.f = this.o;
            zx6Var.h(this.z);
        }
    }

    public final String b(fy6 fy6Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) fy6Var.d.b).flattenToShortString();
        boolean z = fy6Var.c;
        if (z) {
            p = str;
        } else {
            p = te4.p(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((gy6) arrayList.get(i)).c.equals(p)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", b10.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = p + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((gy6) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new b08(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new b08(flattenToShortString, str), p);
        return p;
    }

    public final gy6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gy6 gy6Var = (gy6) obj;
            if (gy6Var != this.v && gy6Var.c() == this.s && gy6Var.m("android.media.intent.category.LIVE_AUDIO") && !gy6Var.m("android.media.intent.category.LIVE_VIDEO") && gy6Var.f()) {
                return gy6Var;
            }
        }
        return this.v;
    }

    public final fy6 d(zx6 zx6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fy6 fy6Var = (fy6) obj;
            if (fy6Var.a == zx6Var) {
                return fy6Var;
            }
        }
        return null;
    }

    public final gy6 e() {
        gy6 gy6Var = this.d;
        if (gy6Var != null) {
            return gy6Var;
        }
        okb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            ky6 ky6Var = this.u;
            if (ky6Var == null || ky6Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<gy6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (gy6 gy6Var : unmodifiableList) {
                hashSet.add(gy6Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    yx6 yx6Var = (yx6) entry.getValue();
                    yx6Var.h(0);
                    yx6Var.d();
                    it.remove();
                }
            }
            for (gy6 gy6Var2 : unmodifiableList) {
                if (!hashMap.containsKey(gy6Var2.c)) {
                    yx6 e = gy6Var2.c().e(gy6Var2.b, this.d.b);
                    e.e();
                    hashMap.put(gy6Var2.c, e);
                }
            }
        }
    }

    public final void h(t15 t15Var, gy6 gy6Var, yx6 yx6Var, int i, gy6 gy6Var2, ArrayList arrayList) {
        xjd xjdVar;
        ey6 ey6Var = this.g;
        if (ey6Var != null) {
            ey6Var.f();
            this.g = null;
        }
        ey6 ey6Var2 = new ey6(t15Var, gy6Var, yx6Var, i, gy6Var2, arrayList);
        this.g = ey6Var2;
        if (ey6Var2.b == 3 && (xjdVar = this.f) != null) {
            gy6 gy6Var3 = this.d;
            gy6 gy6Var4 = (gy6) ey6Var2.h;
            xjd.c.b("Prepare transfer from Route(%s) to Route(%s)", gy6Var3, gy6Var4);
            ?? obj = new Object();
            obj.c = new Object();
            xa1 xa1Var = new xa1(obj);
            wa1 wa1Var = xa1Var.b;
            obj.b = xa1Var;
            obj.a = yid.class;
            try {
                obj.a = Boolean.valueOf(xjdVar.b.post(new ee1(xjdVar, gy6Var3, gy6Var4, obj, (byte) 1)));
            } catch (Exception e) {
                wa1Var.l(e);
            }
            ey6 ey6Var3 = this.g;
            t15 t15Var2 = (t15) ((WeakReference) ey6Var3.s).get();
            if (t15Var2 != null && t15Var2.g == ey6Var3) {
                if (((xa1) ey6Var3.w) == null) {
                    ey6Var3.w = xa1Var;
                    dy6 dy6Var = new dy6(ey6Var3, (byte) 0);
                    q15 q15Var = t15Var2.a;
                    Objects.requireNonNull(q15Var);
                    wa1Var.b(dy6Var, new vf2(q15Var, (byte) 2));
                    return;
                }
                okb.g("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            ey6Var3.f();
            return;
        }
        ey6Var2.k();
    }

    public final void i(gy6 gy6Var, int i) {
        if (!this.j.contains(gy6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + gy6Var);
        } else if (!gy6Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + gy6Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                zx6 c = gy6Var.c();
                iw6 iw6Var = this.r;
                if (c == iw6Var && this.d != gy6Var) {
                    iw6Var.s(gy6Var.b);
                    return;
                }
            }
            j(gy6Var, i);
        }
    }

    public final void j(gy6 gy6Var, int i) {
        ip4 ip4Var;
        if (this.d == gy6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            xx6 xx6Var = this.y;
            if (xx6Var != null) {
                xx6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ip4Var = gy6Var.a.e) != null && ip4Var.c) {
            xx6 c = gy6Var.c().c(gy6Var.b);
            if (c != null) {
                Executor g = rs.g(this.h);
                ci4 ci4Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (ci4Var != null) {
                            c.b = g;
                            c.c = ci4Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                cx6 cx6Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new vx6(c, ci4Var, cx6Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = gy6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + gy6Var);
        }
        yx6 d = gy6Var.c().d(gy6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = gy6Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new b08(null, gy6Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, gy6Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t15.k():void");
    }

    public final void l() {
        int i;
        gy6 gy6Var = this.d;
        if (gy6Var != null) {
            int i2 = gy6Var.p;
            mu4 mu4Var = this.n;
            mu4Var.a = i2;
            mu4Var.b = gy6Var.q;
            int i3 = 0;
            if (gy6Var.e() && !iy6.g()) {
                i = 0;
            } else {
                i = gy6Var.o;
            }
            mu4Var.c = i;
            mu4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                mu4Var.e = iw6.p(this.e);
            } else {
                mu4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                wn3 wn3Var = this.C;
                if (wn3Var != null) {
                    gy6 gy6Var2 = this.d;
                    gy6 gy6Var3 = this.v;
                    if (gy6Var3 != null) {
                        if (gy6Var2 != gy6Var3 && gy6Var2 != this.w) {
                            if (mu4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = mu4Var.b;
                            int i6 = mu4Var.a;
                            String str = (String) mu4Var.e;
                            oz6 oz6Var = (oz6) wn3Var.b;
                            if (oz6Var != null) {
                                tz3 tz3Var = (tz3) wn3Var.c;
                                if (tz3Var != null && i4 == 0 && i5 == 0) {
                                    tz3Var.c = i6;
                                    mrc.a(tz3Var.b(), i6);
                                    return;
                                }
                                tz3 tz3Var2 = new tz3(wn3Var, i4, i5, i6, str);
                                wn3Var.c = tz3Var2;
                                ((bz6) oz6Var.b).a.setPlaybackToRemote(tz3Var2.b());
                                return;
                            }
                            return;
                        }
                        wn3Var.o();
                        return;
                    }
                    okb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((s15) arrayList.get(0)).getClass();
            throw null;
        }
        wn3 wn3Var2 = this.C;
        if (wn3Var2 != null) {
            wn3Var2.o();
        }
    }

    public final void m(defpackage.fy6 r20, defpackage.ip4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t15.m(fy6, ip4):void");
    }

    public final int n(gy6 gy6Var, cx6 cx6Var) {
        int i = gy6Var.i(cx6Var);
        if (i != 0) {
            int i2 = i & 1;
            q15 q15Var = this.a;
            if (i2 != 0) {
                q15Var.b(259, gy6Var);
            }
            if ((i & 2) != 0) {
                q15Var.b(260, gy6Var);
            }
            if ((i & 4) != 0) {
                q15Var.b(261, gy6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        gy6 gy6Var = this.v;
        if (gy6Var != null && !gy6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        gy6 gy6Var2 = this.v;
        vh8 vh8Var = this.s;
        ArrayList arrayList = this.j;
        if (gy6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                gy6 gy6Var3 = (gy6) obj;
                if (gy6Var3.c() == vh8Var && gy6Var3.b.equals("DEFAULT_ROUTE") && gy6Var3.f()) {
                    this.v = gy6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        gy6 gy6Var4 = this.w;
        if (gy6Var4 != null && !gy6Var4.f()) {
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
                gy6 gy6Var5 = (gy6) obj2;
                if (gy6Var5.c() == vh8Var && gy6Var5.m("android.media.intent.category.LIVE_AUDIO") && !gy6Var5.m("android.media.intent.category.LIVE_VIDEO") && gy6Var5.f()) {
                    this.w = gy6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        gy6 gy6Var6 = this.d;
        if (gy6Var6 != null && gy6Var6.g) {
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
