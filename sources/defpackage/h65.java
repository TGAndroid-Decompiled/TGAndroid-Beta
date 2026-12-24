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
public final class h65 {
    public static final int F = 0;
    public q27 A;
    public int B;
    public ue3 C;
    public b57 D;
    public final zd3 E;
    public final qh3 c;
    public s37 d;
    public k37 e;
    public bvd f;
    public q37 g;
    public final Context h;
    public final qx4 n;
    public final pr4 o;
    public final boolean p;
    public final boolean q;
    public u17 r;
    public final xp8 s;
    public final gh2 t;
    public w37 u;
    public s37 v;
    public s37 w;
    public s37 x;
    public j37 y;
    public q27 z;
    public final e65 a = new e65(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public h65(android.content.Context r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h65.<init>(android.content.Context):void");
    }

    public final void a(l37 l37Var, boolean z) {
        if (d(l37Var) == null) {
            r37 r37Var = new r37(l37Var, z);
            this.l.add(r37Var);
            this.a.b(513, r37Var);
            m(r37Var, (ds4) l37Var.n);
            u37.b();
            l37Var.f = this.o;
            l37Var.h(this.z);
        }
    }

    public final String b(r37 r37Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) r37Var.d.b).flattenToShortString();
        boolean z = r37Var.c;
        if (z) {
            p = str;
        } else {
            p = ho4.p(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((s37) arrayList.get(i)).c.equals(p)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", o40.k("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = p + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((s37) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new a88(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new a88(flattenToShortString, str), p);
        return p;
    }

    public final s37 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s37 s37Var = (s37) obj;
            if (s37Var != this.v && s37Var.c() == this.s && s37Var.m("android.media.intent.category.LIVE_AUDIO") && !s37Var.m("android.media.intent.category.LIVE_VIDEO") && s37Var.f()) {
                return s37Var;
            }
        }
        return this.v;
    }

    public final r37 d(l37 l37Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r37 r37Var = (r37) obj;
            if (r37Var.a == l37Var) {
                return r37Var;
            }
        }
        return null;
    }

    public final s37 e() {
        s37 s37Var = this.d;
        if (s37Var != null) {
            return s37Var;
        }
        cub.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            w37 w37Var = this.u;
            if (w37Var == null || w37Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<s37> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (s37 s37Var : unmodifiableList) {
                hashSet.add(s37Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    k37 k37Var = (k37) entry.getValue();
                    k37Var.h(0);
                    k37Var.d();
                    it.remove();
                }
            }
            for (s37 s37Var2 : unmodifiableList) {
                if (!hashMap.containsKey(s37Var2.c)) {
                    k37 e = s37Var2.c().e(s37Var2.b, this.d.b);
                    e.e();
                    hashMap.put(s37Var2.c, e);
                }
            }
        }
    }

    public final void h(h65 h65Var, s37 s37Var, k37 k37Var, int i, s37 s37Var2, ArrayList arrayList) {
        bvd bvdVar;
        q37 q37Var = this.g;
        if (q37Var != null) {
            q37Var.a();
            this.g = null;
        }
        q37 q37Var2 = new q37(h65Var, s37Var, k37Var, i, s37Var2, arrayList);
        this.g = q37Var2;
        if (q37Var2.b == 3 && (bvdVar = this.f) != null) {
            s37 s37Var3 = this.d;
            s37 s37Var4 = (s37) q37Var2.g;
            bvd.c.b("Prepare transfer from Route(%s) to Route(%s)", s37Var3, s37Var4);
            ?? obj = new Object();
            obj.c = new Object();
            gb1 gb1Var = new gb1(obj);
            fb1 fb1Var = gb1Var.b;
            obj.b = gb1Var;
            obj.a = cud.class;
            try {
                obj.a = Boolean.valueOf(bvdVar.b.post(new ne1(bvdVar, s37Var3, s37Var4, obj, (byte) 2)));
            } catch (Exception e) {
                fb1Var.l(e);
            }
            q37 q37Var3 = this.g;
            h65 h65Var2 = (h65) ((WeakReference) q37Var3.j).get();
            if (h65Var2 != null && h65Var2.g == q37Var3) {
                if (((gb1) q37Var3.k) == null) {
                    q37Var3.k = gb1Var;
                    p37 p37Var = new p37(q37Var3, (byte) 0);
                    e65 e65Var = h65Var2.a;
                    Objects.requireNonNull(e65Var);
                    fb1Var.b(p37Var, new wg2(e65Var, (byte) 2));
                    return;
                }
                cub.b("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            q37Var3.a();
            return;
        }
        q37Var2.b();
    }

    public final void i(s37 s37Var, int i) {
        if (!this.j.contains(s37Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + s37Var);
        } else if (!s37Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + s37Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                l37 c = s37Var.c();
                u17 u17Var = this.r;
                if (c == u17Var && this.d != s37Var) {
                    u17Var.s(s37Var.b);
                    return;
                }
            }
            j(s37Var, i);
        }
    }

    public final void j(s37 s37Var, int i) {
        ds4 ds4Var;
        if (this.d == s37Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            j37 j37Var = this.y;
            if (j37Var != null) {
                j37Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ds4Var = s37Var.a.e) != null && ds4Var.c) {
            j37 c = s37Var.c().c(s37Var.b);
            if (c != null) {
                Executor g = td.g(this.h);
                zd3 zd3Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (zd3Var != null) {
                            c.b = g;
                            c.c = zd3Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                o27 o27Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new h37(c, zd3Var, o27Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = s37Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + s37Var);
        }
        k37 d = s37Var.c().d(s37Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = s37Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new a88(null, s37Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, s37Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h65.k():void");
    }

    public final void l() {
        int i;
        s37 s37Var = this.d;
        if (s37Var != null) {
            int i2 = s37Var.p;
            qx4 qx4Var = this.n;
            qx4Var.a = i2;
            qx4Var.b = s37Var.q;
            int i3 = 0;
            if (s37Var.e() && !u37.g()) {
                i = 0;
            } else {
                i = s37Var.o;
            }
            qx4Var.c = i;
            qx4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                qx4Var.e = u17.p(this.e);
            } else {
                qx4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                ue3 ue3Var = this.C;
                if (ue3Var != null) {
                    s37 s37Var2 = this.d;
                    s37 s37Var3 = this.v;
                    if (s37Var3 != null) {
                        if (s37Var2 != s37Var3 && s37Var2 != this.w) {
                            if (qx4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = qx4Var.b;
                            int i6 = qx4Var.a;
                            String str = (String) qx4Var.e;
                            b57 b57Var = (b57) ue3Var.b;
                            if (b57Var != null) {
                                o14 o14Var = (o14) ue3Var.c;
                                if (o14Var != null && i4 == 0 && i5 == 0) {
                                    o14Var.c = i6;
                                    g2d.a(o14Var.b(), i6);
                                    return;
                                }
                                o14 o14Var2 = new o14(ue3Var, i4, i5, i6, str);
                                ue3Var.c = o14Var2;
                                ((o47) b57Var.b).a.setPlaybackToRemote(o14Var2.b());
                                return;
                            }
                            return;
                        }
                        ue3Var.o();
                        return;
                    }
                    cub.b("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((g65) arrayList.get(0)).getClass();
            throw null;
        }
        ue3 ue3Var2 = this.C;
        if (ue3Var2 != null) {
            ue3Var2.o();
        }
    }

    public final void m(defpackage.r37 r20, defpackage.ds4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h65.m(r37, ds4):void");
    }

    public final int n(s37 s37Var, o27 o27Var) {
        int i = s37Var.i(o27Var);
        if (i != 0) {
            int i2 = i & 1;
            e65 e65Var = this.a;
            if (i2 != 0) {
                e65Var.b(259, s37Var);
            }
            if ((i & 2) != 0) {
                e65Var.b(260, s37Var);
            }
            if ((i & 4) != 0) {
                e65Var.b(261, s37Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        s37 s37Var = this.v;
        if (s37Var != null && !s37Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        s37 s37Var2 = this.v;
        xp8 xp8Var = this.s;
        ArrayList arrayList = this.j;
        if (s37Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                s37 s37Var3 = (s37) obj;
                if (s37Var3.c() == xp8Var && s37Var3.b.equals("DEFAULT_ROUTE") && s37Var3.f()) {
                    this.v = s37Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        s37 s37Var4 = this.w;
        if (s37Var4 != null && !s37Var4.f()) {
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
                s37 s37Var5 = (s37) obj2;
                if (s37Var5.c() == xp8Var && s37Var5.m("android.media.intent.category.LIVE_AUDIO") && !s37Var5.m("android.media.intent.category.LIVE_VIDEO") && s37Var5.f()) {
                    this.w = s37Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        s37 s37Var6 = this.d;
        if (s37Var6 != null && s37Var6.g) {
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
