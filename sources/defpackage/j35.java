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
public final class j35 {
    public static final int F = 0;
    public cz6 A;
    public int B;
    public no3 C;
    public n17 D;
    public final zo3 E;
    public final wg3 c;
    public f07 d;
    public wz6 e;
    public gnd f;
    public d07 g;
    public final Context h;
    public final bw4 n;
    public final bo4 o;
    public final boolean p;
    public final boolean q;
    public gy6 r;
    public final pk8 s;
    public final pg2 t;
    public j07 u;
    public f07 v;
    public f07 w;
    public f07 x;
    public vz6 y;
    public cz6 z;
    public final g35 a = new g35(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public j35(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j35.<init>(android.content.Context):void");
    }

    public final void a(xz6 xz6Var, boolean z) {
        if (d(xz6Var) == null) {
            e07 e07Var = new e07(xz6Var, z);
            this.l.add(e07Var);
            this.a.b(513, e07Var);
            m(e07Var, (xq4) xz6Var.n);
            h07.b();
            xz6Var.f = this.o;
            xz6Var.h(this.z);
        }
    }

    public final String b(e07 e07Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) e07Var.d.b).flattenToShortString();
        boolean z = e07Var.c;
        if (z) {
            p = str;
        } else {
            p = ig4.p(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((f07) arrayList.get(i)).c.equals(p)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", z00.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = p + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((f07) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new q28(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new q28(flattenToShortString, str), p);
        return p;
    }

    public final f07 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f07 f07Var = (f07) obj;
            if (f07Var != this.v && f07Var.c() == this.s && f07Var.m("android.media.intent.category.LIVE_AUDIO") && !f07Var.m("android.media.intent.category.LIVE_VIDEO") && f07Var.f()) {
                return f07Var;
            }
        }
        return this.v;
    }

    public final e07 d(xz6 xz6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e07 e07Var = (e07) obj;
            if (e07Var.a == xz6Var) {
                return e07Var;
            }
        }
        return null;
    }

    public final f07 e() {
        f07 f07Var = this.d;
        if (f07Var != null) {
            return f07Var;
        }
        jnb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            j07 j07Var = this.u;
            if (j07Var == null || j07Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<f07> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (f07 f07Var : unmodifiableList) {
                hashSet.add(f07Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    wz6 wz6Var = (wz6) entry.getValue();
                    wz6Var.h(0);
                    wz6Var.d();
                    it.remove();
                }
            }
            for (f07 f07Var2 : unmodifiableList) {
                if (!hashMap.containsKey(f07Var2.c)) {
                    wz6 e = f07Var2.c().e(f07Var2.b, this.d.b);
                    e.e();
                    hashMap.put(f07Var2.c, e);
                }
            }
        }
    }

    public final void h(j35 j35Var, f07 f07Var, wz6 wz6Var, int i, f07 f07Var2, ArrayList arrayList) {
        gnd gndVar;
        d07 d07Var = this.g;
        if (d07Var != null) {
            d07Var.f();
            this.g = null;
        }
        d07 d07Var2 = new d07(j35Var, f07Var, wz6Var, i, f07Var2, arrayList);
        this.g = d07Var2;
        if (d07Var2.b == 3 && (gndVar = this.f) != null) {
            f07 f07Var3 = this.d;
            f07 f07Var4 = (f07) d07Var2.h;
            gnd.c.b("Prepare transfer from Route(%s) to Route(%s)", f07Var3, f07Var4);
            ?? obj = new Object();
            obj.c = new Object();
            va1 va1Var = new va1(obj);
            ua1 ua1Var = va1Var.b;
            obj.b = va1Var;
            obj.a = hmd.class;
            try {
                obj.a = Boolean.valueOf(gndVar.b.post(new de1(gndVar, f07Var3, f07Var4, obj, (byte) 2)));
            } catch (Exception e) {
                ua1Var.l(e);
            }
            d07 d07Var3 = this.g;
            j35 j35Var2 = (j35) ((WeakReference) d07Var3.s).get();
            if (j35Var2 != null && j35Var2.g == d07Var3) {
                if (((va1) d07Var3.w) == null) {
                    d07Var3.w = va1Var;
                    c07 c07Var = new c07(d07Var3, (byte) 0);
                    g35 g35Var = j35Var2.a;
                    Objects.requireNonNull(g35Var);
                    ua1Var.b(c07Var, new fg2(g35Var, (byte) 2));
                    return;
                }
                jnb.g("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            d07Var3.f();
            return;
        }
        d07Var2.m();
    }

    public final void i(f07 f07Var, int i) {
        if (!this.j.contains(f07Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + f07Var);
        } else if (!f07Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + f07Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                xz6 c = f07Var.c();
                gy6 gy6Var = this.r;
                if (c == gy6Var && this.d != f07Var) {
                    gy6Var.s(f07Var.b);
                    return;
                }
            }
            j(f07Var, i);
        }
    }

    public final void j(f07 f07Var, int i) {
        xq4 xq4Var;
        if (this.d == f07Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            vz6 vz6Var = this.y;
            if (vz6Var != null) {
                vz6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (xq4Var = f07Var.a.e) != null && xq4Var.c) {
            vz6 c = f07Var.c().c(f07Var.b);
            if (c != null) {
                Executor g = ds.g(this.h);
                zo3 zo3Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (zo3Var != null) {
                            c.b = g;
                            c.c = zo3Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                az6 az6Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new tz6(c, zo3Var, az6Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = f07Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + f07Var);
        }
        wz6 d = f07Var.c().d(f07Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = f07Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new q28(null, f07Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, f07Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j35.k():void");
    }

    public final void l() {
        int i;
        f07 f07Var = this.d;
        if (f07Var != null) {
            int i2 = f07Var.p;
            bw4 bw4Var = this.n;
            bw4Var.a = i2;
            bw4Var.b = f07Var.q;
            int i3 = 0;
            if (f07Var.e() && !h07.g()) {
                i = 0;
            } else {
                i = f07Var.o;
            }
            bw4Var.c = i;
            bw4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                bw4Var.e = gy6.p(this.e);
            } else {
                bw4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                no3 no3Var = this.C;
                if (no3Var != null) {
                    f07 f07Var2 = this.d;
                    f07 f07Var3 = this.v;
                    if (f07Var3 != null) {
                        if (f07Var2 != f07Var3 && f07Var2 != this.w) {
                            if (bw4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = bw4Var.b;
                            int i6 = bw4Var.a;
                            String str = (String) bw4Var.e;
                            n17 n17Var = (n17) no3Var.b;
                            if (n17Var != null) {
                                r04 r04Var = (r04) no3Var.c;
                                if (r04Var != null && i4 == 0 && i5 == 0) {
                                    r04Var.c = i6;
                                    luc.a(r04Var.b(), i6);
                                    return;
                                }
                                r04 r04Var2 = new r04(no3Var, i4, i5, i6, str);
                                no3Var.c = r04Var2;
                                ((a17) n17Var.b).a.setPlaybackToRemote(r04Var2.b());
                                return;
                            }
                            return;
                        }
                        no3Var.o();
                        return;
                    }
                    jnb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((i35) arrayList.get(0)).getClass();
            throw null;
        }
        no3 no3Var2 = this.C;
        if (no3Var2 != null) {
            no3Var2.o();
        }
    }

    public final void m(defpackage.e07 r20, defpackage.xq4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j35.m(e07, xq4):void");
    }

    public final int n(f07 f07Var, az6 az6Var) {
        int i = f07Var.i(az6Var);
        if (i != 0) {
            int i2 = i & 1;
            g35 g35Var = this.a;
            if (i2 != 0) {
                g35Var.b(259, f07Var);
            }
            if ((i & 2) != 0) {
                g35Var.b(260, f07Var);
            }
            if ((i & 4) != 0) {
                g35Var.b(261, f07Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        f07 f07Var = this.v;
        if (f07Var != null && !f07Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        f07 f07Var2 = this.v;
        pk8 pk8Var = this.s;
        ArrayList arrayList = this.j;
        if (f07Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                f07 f07Var3 = (f07) obj;
                if (f07Var3.c() == pk8Var && f07Var3.b.equals("DEFAULT_ROUTE") && f07Var3.f()) {
                    this.v = f07Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        f07 f07Var4 = this.w;
        if (f07Var4 != null && !f07Var4.f()) {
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
                f07 f07Var5 = (f07) obj2;
                if (f07Var5.c() == pk8Var && f07Var5.m("android.media.intent.category.LIVE_AUDIO") && !f07Var5.m("android.media.intent.category.LIVE_VIDEO") && f07Var5.f()) {
                    this.w = f07Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        f07 f07Var6 = this.d;
        if (f07Var6 != null && f07Var6.g) {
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
