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
public final class sb5 {
    public static final int F = 0;
    public b87 A;
    public int B;
    public z63 C;
    public ma7 D;
    public final ci3 E;
    public final kl3 c;
    public e97 d;
    public v87 e;
    public f3e f;
    public c97 g;
    public final Context h;
    public final q25 n;
    public final jo4 o;
    public final boolean p;
    public final boolean q;
    public g77 r;
    public final kv8 s;
    public final lj2 t;
    public i97 u;
    public e97 v;
    public e97 w;
    public e97 x;
    public u87 y;
    public b87 z;
    public final pb5 a = new pb5(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public sb5(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb5.<init>(android.content.Context):void");
    }

    public final void a(w87 w87Var, boolean z) {
        if (d(w87Var) == null) {
            d97 d97Var = new d97(w87Var, z);
            this.l.add(d97Var);
            this.a.b(513, d97Var);
            m(d97Var, (bx4) w87Var.n);
            g97.b();
            w87Var.f = this.o;
            w87Var.h(this.z);
        }
    }

    public final String b(d97 d97Var, String str) {
        String r;
        String flattenToShortString = ((ComponentName) d97Var.d.b).flattenToShortString();
        boolean z = d97Var.c;
        if (z) {
            r = str;
        } else {
            r = pl4.r(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((e97) arrayList.get(i)).c.equals(r)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", y50.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = r + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((e97) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new md8(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new md8(flattenToShortString, str), r);
        return r;
    }

    public final e97 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e97 e97Var = (e97) obj;
            if (e97Var != this.v && e97Var.c() == this.s && e97Var.m("android.media.intent.category.LIVE_AUDIO") && !e97Var.m("android.media.intent.category.LIVE_VIDEO") && e97Var.f()) {
                return e97Var;
            }
        }
        return this.v;
    }

    public final d97 d(w87 w87Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d97 d97Var = (d97) obj;
            if (d97Var.a == w87Var) {
                return d97Var;
            }
        }
        return null;
    }

    public final e97 e() {
        e97 e97Var = this.d;
        if (e97Var != null) {
            return e97Var;
        }
        qac.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            i97 i97Var = this.u;
            if (i97Var == null || i97Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<e97> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (e97 e97Var : unmodifiableList) {
                hashSet.add(e97Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    v87 v87Var = (v87) entry.getValue();
                    v87Var.h(0);
                    v87Var.d();
                    it.remove();
                }
            }
            for (e97 e97Var2 : unmodifiableList) {
                if (!hashMap.containsKey(e97Var2.c)) {
                    v87 e = e97Var2.c().e(e97Var2.b, this.d.b);
                    e.e();
                    hashMap.put(e97Var2.c, e);
                }
            }
        }
    }

    public final void h(sb5 sb5Var, e97 e97Var, v87 v87Var, int i, e97 e97Var2, ArrayList arrayList) {
        f3e f3eVar;
        c97 c97Var = this.g;
        if (c97Var != null) {
            c97Var.a();
            this.g = null;
        }
        c97 c97Var2 = new c97(sb5Var, e97Var, v87Var, i, e97Var2, arrayList);
        this.g = c97Var2;
        if (c97Var2.b == 3 && (f3eVar = this.f) != null) {
            e97 e97Var3 = this.d;
            e97 e97Var4 = (e97) c97Var2.g;
            f3e.c.b("Prepare transfer from Route(%s) to Route(%s)", e97Var3, e97Var4);
            ?? obj = new Object();
            obj.c = new Object();
            xc1 xc1Var = new xc1(obj);
            wc1 wc1Var = xc1Var.b;
            obj.b = xc1Var;
            obj.a = h2e.class;
            try {
                obj.a = Boolean.valueOf(f3eVar.b.post(new gg1(f3eVar, e97Var3, e97Var4, obj, (byte) 2)));
            } catch (Exception e) {
                wc1Var.l(e);
            }
            c97 c97Var3 = this.g;
            sb5 sb5Var2 = (sb5) ((WeakReference) c97Var3.j).get();
            if (sb5Var2 != null && sb5Var2.g == c97Var3) {
                if (((xc1) c97Var3.k) == null) {
                    c97Var3.k = xc1Var;
                    b97 b97Var = new b97(c97Var3, (byte) 0);
                    pb5 pb5Var = sb5Var2.a;
                    Objects.requireNonNull(pb5Var);
                    wc1Var.b(b97Var, new bj2(pb5Var, (byte) 1));
                    return;
                }
                qac.g("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            c97Var3.a();
            return;
        }
        c97Var2.b();
    }

    public final void i(e97 e97Var, int i) {
        if (!this.j.contains(e97Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + e97Var);
        } else if (!e97Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + e97Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                w87 c = e97Var.c();
                g77 g77Var = this.r;
                if (c == g77Var && this.d != e97Var) {
                    g77Var.s(e97Var.b);
                    return;
                }
            }
            j(e97Var, i);
        }
    }

    public final void j(e97 e97Var, int i) {
        bx4 bx4Var;
        if (this.d == e97Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            u87 u87Var = this.y;
            if (u87Var != null) {
                u87Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (bx4Var = e97Var.a.e) != null && bx4Var.c) {
            u87 c = e97Var.c().c(e97Var.b);
            if (c != null) {
                Executor k = ue.k(this.h);
                ci3 ci3Var = this.E;
                synchronized (c.a) {
                    if (k != null) {
                        if (ci3Var != null) {
                            c.b = k;
                            c.c = ci3Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                z77 z77Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new s87(c, ci3Var, z77Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = e97Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + e97Var);
        }
        v87 d = e97Var.c().d(e97Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = e97Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new md8(null, e97Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, e97Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb5.k():void");
    }

    public final void l() {
        int i;
        e97 e97Var = this.d;
        if (e97Var != null) {
            int i2 = e97Var.p;
            q25 q25Var = this.n;
            q25Var.a = i2;
            q25Var.b = e97Var.q;
            int i3 = 0;
            if (e97Var.e() && !g97.g()) {
                i = 0;
            } else {
                i = e97Var.o;
            }
            q25Var.c = i;
            q25Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                q25Var.e = g77.p(this.e);
            } else {
                q25Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                z63 z63Var = this.C;
                if (z63Var != null) {
                    e97 e97Var2 = this.d;
                    e97 e97Var3 = this.v;
                    if (e97Var3 != null) {
                        if (e97Var2 != e97Var3 && e97Var2 != this.w) {
                            if (q25Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = q25Var.b;
                            int i6 = q25Var.a;
                            String str = (String) q25Var.e;
                            ma7 ma7Var = (ma7) z63Var.b;
                            if (ma7Var != null) {
                                p54 p54Var = (p54) z63Var.c;
                                if (p54Var != null && i4 == 0 && i5 == 0) {
                                    p54Var.c = i6;
                                    kad.a(p54Var.b(), i6);
                                    return;
                                }
                                p54 p54Var2 = new p54(z63Var, i4, i5, i6, str);
                                z63Var.c = p54Var2;
                                ((z97) ma7Var.b).a.setPlaybackToRemote(p54Var2.b());
                                return;
                            }
                            return;
                        }
                        z63Var.i();
                        return;
                    }
                    qac.g("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((rb5) arrayList.get(0)).getClass();
            throw null;
        }
        z63 z63Var2 = this.C;
        if (z63Var2 != null) {
            z63Var2.i();
        }
    }

    public final void m(defpackage.d97 r20, defpackage.bx4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb5.m(d97, bx4):void");
    }

    public final int n(e97 e97Var, z77 z77Var) {
        int i = e97Var.i(z77Var);
        if (i != 0) {
            int i2 = i & 1;
            pb5 pb5Var = this.a;
            if (i2 != 0) {
                pb5Var.b(259, e97Var);
            }
            if ((i & 2) != 0) {
                pb5Var.b(260, e97Var);
            }
            if ((i & 4) != 0) {
                pb5Var.b(261, e97Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        e97 e97Var = this.v;
        if (e97Var != null && !e97Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        e97 e97Var2 = this.v;
        kv8 kv8Var = this.s;
        ArrayList arrayList = this.j;
        if (e97Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                e97 e97Var3 = (e97) obj;
                if (e97Var3.c() == kv8Var && e97Var3.b.equals("DEFAULT_ROUTE") && e97Var3.f()) {
                    this.v = e97Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        e97 e97Var4 = this.w;
        if (e97Var4 != null && !e97Var4.f()) {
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
                e97 e97Var5 = (e97) obj2;
                if (e97Var5.c() == kv8Var && e97Var5.m("android.media.intent.category.LIVE_AUDIO") && !e97Var5.m("android.media.intent.category.LIVE_VIDEO") && e97Var5.f()) {
                    this.w = e97Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        e97 e97Var6 = this.d;
        if (e97Var6 != null && e97Var6.g) {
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
