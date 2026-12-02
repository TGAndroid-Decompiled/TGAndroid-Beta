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
public final class k35 {
    public static final int F = 0;
    public dz6 A;
    public int B;
    public no3 C;
    public o17 D;
    public final zo3 E;
    public final wg3 c;
    public g07 d;
    public xz6 e;
    public hnd f;
    public e07 g;
    public final Context h;
    public final cw4 n;
    public final co4 o;
    public final boolean p;
    public final boolean q;
    public hy6 r;
    public final qk8 s;
    public final pg2 t;
    public k07 u;
    public g07 v;
    public g07 w;
    public g07 x;
    public wz6 y;
    public dz6 z;
    public final h35 a = new h35(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public k35(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k35.<init>(android.content.Context):void");
    }

    public final void a(yz6 yz6Var, boolean z) {
        if (d(yz6Var) == null) {
            f07 f07Var = new f07(yz6Var, z);
            this.l.add(f07Var);
            this.a.b(513, f07Var);
            m(f07Var, (yq4) yz6Var.n);
            i07.b();
            yz6Var.f = this.o;
            yz6Var.h(this.z);
        }
    }

    public final String b(f07 f07Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) f07Var.d.b).flattenToShortString();
        boolean z = f07Var.c;
        if (z) {
            p = str;
        } else {
            p = jg4.p(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((g07) arrayList.get(i)).c.equals(p)) {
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
                            if (((g07) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new r28(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new r28(flattenToShortString, str), p);
        return p;
    }

    public final g07 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g07 g07Var = (g07) obj;
            if (g07Var != this.v && g07Var.c() == this.s && g07Var.m("android.media.intent.category.LIVE_AUDIO") && !g07Var.m("android.media.intent.category.LIVE_VIDEO") && g07Var.f()) {
                return g07Var;
            }
        }
        return this.v;
    }

    public final f07 d(yz6 yz6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f07 f07Var = (f07) obj;
            if (f07Var.a == yz6Var) {
                return f07Var;
            }
        }
        return null;
    }

    public final g07 e() {
        g07 g07Var = this.d;
        if (g07Var != null) {
            return g07Var;
        }
        knb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            k07 k07Var = this.u;
            if (k07Var == null || k07Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<g07> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (g07 g07Var : unmodifiableList) {
                hashSet.add(g07Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    xz6 xz6Var = (xz6) entry.getValue();
                    xz6Var.h(0);
                    xz6Var.d();
                    it.remove();
                }
            }
            for (g07 g07Var2 : unmodifiableList) {
                if (!hashMap.containsKey(g07Var2.c)) {
                    xz6 e = g07Var2.c().e(g07Var2.b, this.d.b);
                    e.e();
                    hashMap.put(g07Var2.c, e);
                }
            }
        }
    }

    public final void h(k35 k35Var, g07 g07Var, xz6 xz6Var, int i, g07 g07Var2, ArrayList arrayList) {
        hnd hndVar;
        e07 e07Var = this.g;
        if (e07Var != null) {
            e07Var.f();
            this.g = null;
        }
        e07 e07Var2 = new e07(k35Var, g07Var, xz6Var, i, g07Var2, arrayList);
        this.g = e07Var2;
        if (e07Var2.b == 3 && (hndVar = this.f) != null) {
            g07 g07Var3 = this.d;
            g07 g07Var4 = (g07) e07Var2.h;
            hnd.c.b("Prepare transfer from Route(%s) to Route(%s)", g07Var3, g07Var4);
            ?? obj = new Object();
            obj.c = new Object();
            va1 va1Var = new va1(obj);
            ua1 ua1Var = va1Var.b;
            obj.b = va1Var;
            obj.a = imd.class;
            try {
                obj.a = Boolean.valueOf(hndVar.b.post(new de1(hndVar, g07Var3, g07Var4, obj, (byte) 2)));
            } catch (Exception e) {
                ua1Var.l(e);
            }
            e07 e07Var3 = this.g;
            k35 k35Var2 = (k35) ((WeakReference) e07Var3.s).get();
            if (k35Var2 != null && k35Var2.g == e07Var3) {
                if (((va1) e07Var3.w) == null) {
                    e07Var3.w = va1Var;
                    d07 d07Var = new d07(e07Var3, (byte) 0);
                    h35 h35Var = k35Var2.a;
                    Objects.requireNonNull(h35Var);
                    ua1Var.b(d07Var, new fg2(h35Var, (byte) 2));
                    return;
                }
                knb.g("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            e07Var3.f();
            return;
        }
        e07Var2.m();
    }

    public final void i(g07 g07Var, int i) {
        if (!this.j.contains(g07Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + g07Var);
        } else if (!g07Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + g07Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                yz6 c = g07Var.c();
                hy6 hy6Var = this.r;
                if (c == hy6Var && this.d != g07Var) {
                    hy6Var.s(g07Var.b);
                    return;
                }
            }
            j(g07Var, i);
        }
    }

    public final void j(g07 g07Var, int i) {
        yq4 yq4Var;
        if (this.d == g07Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            wz6 wz6Var = this.y;
            if (wz6Var != null) {
                wz6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (yq4Var = g07Var.a.e) != null && yq4Var.c) {
            wz6 c = g07Var.c().c(g07Var.b);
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
                                bz6 bz6Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new uz6(c, zo3Var, bz6Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = g07Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + g07Var);
        }
        xz6 d = g07Var.c().d(g07Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = g07Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new r28(null, g07Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, g07Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k35.k():void");
    }

    public final void l() {
        int i;
        g07 g07Var = this.d;
        if (g07Var != null) {
            int i2 = g07Var.p;
            cw4 cw4Var = this.n;
            cw4Var.a = i2;
            cw4Var.b = g07Var.q;
            int i3 = 0;
            if (g07Var.e() && !i07.g()) {
                i = 0;
            } else {
                i = g07Var.o;
            }
            cw4Var.c = i;
            cw4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                cw4Var.e = hy6.p(this.e);
            } else {
                cw4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                no3 no3Var = this.C;
                if (no3Var != null) {
                    g07 g07Var2 = this.d;
                    g07 g07Var3 = this.v;
                    if (g07Var3 != null) {
                        if (g07Var2 != g07Var3 && g07Var2 != this.w) {
                            if (cw4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = cw4Var.b;
                            int i6 = cw4Var.a;
                            String str = (String) cw4Var.e;
                            o17 o17Var = (o17) no3Var.b;
                            if (o17Var != null) {
                                r04 r04Var = (r04) no3Var.c;
                                if (r04Var != null && i4 == 0 && i5 == 0) {
                                    r04Var.c = i6;
                                    muc.a(r04Var.b(), i6);
                                    return;
                                }
                                r04 r04Var2 = new r04(no3Var, i4, i5, i6, str);
                                no3Var.c = r04Var2;
                                ((b17) o17Var.b).a.setPlaybackToRemote(r04Var2.b());
                                return;
                            }
                            return;
                        }
                        no3Var.o();
                        return;
                    }
                    knb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((j35) arrayList.get(0)).getClass();
            throw null;
        }
        no3 no3Var2 = this.C;
        if (no3Var2 != null) {
            no3Var2.o();
        }
    }

    public final void m(defpackage.f07 r20, defpackage.yq4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k35.m(f07, yq4):void");
    }

    public final int n(g07 g07Var, bz6 bz6Var) {
        int i = g07Var.i(bz6Var);
        if (i != 0) {
            int i2 = i & 1;
            h35 h35Var = this.a;
            if (i2 != 0) {
                h35Var.b(259, g07Var);
            }
            if ((i & 2) != 0) {
                h35Var.b(260, g07Var);
            }
            if ((i & 4) != 0) {
                h35Var.b(261, g07Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        g07 g07Var = this.v;
        if (g07Var != null && !g07Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        g07 g07Var2 = this.v;
        qk8 qk8Var = this.s;
        ArrayList arrayList = this.j;
        if (g07Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                g07 g07Var3 = (g07) obj;
                if (g07Var3.c() == qk8Var && g07Var3.b.equals("DEFAULT_ROUTE") && g07Var3.f()) {
                    this.v = g07Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        g07 g07Var4 = this.w;
        if (g07Var4 != null && !g07Var4.f()) {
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
                g07 g07Var5 = (g07) obj2;
                if (g07Var5.c() == qk8Var && g07Var5.m("android.media.intent.category.LIVE_AUDIO") && !g07Var5.m("android.media.intent.category.LIVE_VIDEO") && g07Var5.f()) {
                    this.w = g07Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        g07 g07Var6 = this.d;
        if (g07Var6 != null && g07Var6.g) {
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
