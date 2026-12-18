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
public final class la5 {
    public static final int F = 0;
    public f77 A;
    public int B;
    public re3 C;
    public p97 D;
    public final ah3 E;
    public final hk3 c;
    public h87 d;
    public z77 e;
    public a2e f;
    public f87 g;
    public final Context h;
    public final o15 n;
    public final hn4 o;
    public final boolean p;
    public final boolean q;
    public j67 r;
    public final xu8 s;
    public final ji2 t;
    public l87 u;
    public h87 v;
    public h87 w;
    public h87 x;
    public y77 y;
    public f77 z;
    public final ia5 a = new ia5(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public la5(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la5.<init>(android.content.Context):void");
    }

    public final void a(a87 a87Var, boolean z) {
        if (d(a87Var) == null) {
            g87 g87Var = new g87(a87Var, z);
            this.l.add(g87Var);
            this.a.b(513, g87Var);
            m(g87Var, (zv4) a87Var.n);
            j87.b();
            a87Var.f = this.o;
            a87Var.h(this.z);
        }
    }

    public final String b(g87 g87Var, String str) {
        String r;
        String flattenToShortString = ((ComponentName) g87Var.d.b).flattenToShortString();
        boolean z = g87Var.c;
        if (z) {
            r = str;
        } else {
            r = nk4.r(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((h87) arrayList.get(i)).c.equals(r)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", y40.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = r + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((h87) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new xc8(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new xc8(flattenToShortString, str), r);
        return r;
    }

    public final h87 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h87 h87Var = (h87) obj;
            if (h87Var != this.v && h87Var.c() == this.s && h87Var.m("android.media.intent.category.LIVE_AUDIO") && !h87Var.m("android.media.intent.category.LIVE_VIDEO") && h87Var.f()) {
                return h87Var;
            }
        }
        return this.v;
    }

    public final g87 d(a87 a87Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g87 g87Var = (g87) obj;
            if (g87Var.a == a87Var) {
                return g87Var;
            }
        }
        return null;
    }

    public final h87 e() {
        h87 h87Var = this.d;
        if (h87Var != null) {
            return h87Var;
        }
        wzb.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            l87 l87Var = this.u;
            if (l87Var == null || l87Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<h87> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (h87 h87Var : unmodifiableList) {
                hashSet.add(h87Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    z77 z77Var = (z77) entry.getValue();
                    z77Var.h(0);
                    z77Var.d();
                    it.remove();
                }
            }
            for (h87 h87Var2 : unmodifiableList) {
                if (!hashMap.containsKey(h87Var2.c)) {
                    z77 e = h87Var2.c().e(h87Var2.b, this.d.b);
                    e.e();
                    hashMap.put(h87Var2.c, e);
                }
            }
        }
    }

    public final void h(la5 la5Var, h87 h87Var, z77 z77Var, int i, h87 h87Var2, ArrayList arrayList) {
        a2e a2eVar;
        f87 f87Var = this.g;
        if (f87Var != null) {
            f87Var.a();
            this.g = null;
        }
        f87 f87Var2 = new f87(la5Var, h87Var, z77Var, i, h87Var2, arrayList);
        this.g = f87Var2;
        if (f87Var2.b == 3 && (a2eVar = this.f) != null) {
            h87 h87Var3 = this.d;
            h87 h87Var4 = (h87) f87Var2.g;
            a2e.c.b("Prepare transfer from Route(%s) to Route(%s)", h87Var3, h87Var4);
            ?? obj = new Object();
            obj.c = new Object();
            ac1 ac1Var = new ac1(obj);
            zb1 zb1Var = ac1Var.b;
            obj.b = ac1Var;
            obj.a = c1e.class;
            try {
                obj.a = Boolean.valueOf(a2eVar.b.post(new if1(a2eVar, h87Var3, h87Var4, obj, (byte) 2)));
            } catch (Exception e) {
                zb1Var.l(e);
            }
            f87 f87Var3 = this.g;
            la5 la5Var2 = (la5) ((WeakReference) f87Var3.j).get();
            if (la5Var2 != null && la5Var2.g == f87Var3) {
                if (((ac1) f87Var3.k) == null) {
                    f87Var3.k = ac1Var;
                    e87 e87Var = new e87(f87Var3, (byte) 0);
                    ia5 ia5Var = la5Var2.a;
                    Objects.requireNonNull(ia5Var);
                    zb1Var.b(e87Var, new zh2(ia5Var, (byte) 1));
                    return;
                }
                wzb.b("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            f87Var3.a();
            return;
        }
        f87Var2.b();
    }

    public final void i(h87 h87Var, int i) {
        if (!this.j.contains(h87Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + h87Var);
        } else if (!h87Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + h87Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                a87 c = h87Var.c();
                j67 j67Var = this.r;
                if (c == j67Var && this.d != h87Var) {
                    j67Var.s(h87Var.b);
                    return;
                }
            }
            j(h87Var, i);
        }
    }

    public final void j(h87 h87Var, int i) {
        zv4 zv4Var;
        if (this.d == h87Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            y77 y77Var = this.y;
            if (y77Var != null) {
                y77Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (zv4Var = h87Var.a.e) != null && zv4Var.c) {
            y77 c = h87Var.c().c(h87Var.b);
            if (c != null) {
                Executor k = ud.k(this.h);
                ah3 ah3Var = this.E;
                synchronized (c.a) {
                    if (k != null) {
                        if (ah3Var != null) {
                            c.b = k;
                            c.c = ah3Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                d77 d77Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new w77(c, ah3Var, d77Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = h87Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + h87Var);
        }
        z77 d = h87Var.c().d(h87Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = h87Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new xc8(null, h87Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, h87Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la5.k():void");
    }

    public final void l() {
        int i;
        h87 h87Var = this.d;
        if (h87Var != null) {
            int i2 = h87Var.p;
            o15 o15Var = this.n;
            o15Var.a = i2;
            o15Var.b = h87Var.q;
            int i3 = 0;
            if (h87Var.e() && !j87.g()) {
                i = 0;
            } else {
                i = h87Var.o;
            }
            o15Var.c = i;
            o15Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                o15Var.e = j67.p(this.e);
            } else {
                o15Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                re3 re3Var = this.C;
                if (re3Var != null) {
                    h87 h87Var2 = this.d;
                    h87 h87Var3 = this.v;
                    if (h87Var3 != null) {
                        if (h87Var2 != h87Var3 && h87Var2 != this.w) {
                            if (o15Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = o15Var.b;
                            int i6 = o15Var.a;
                            String str = (String) o15Var.e;
                            p97 p97Var = (p97) re3Var.b;
                            if (p97Var != null) {
                                k44 k44Var = (k44) re3Var.c;
                                if (k44Var != null && i4 == 0 && i5 == 0) {
                                    k44Var.c = i6;
                                    i9d.a(k44Var.b(), i6);
                                    return;
                                }
                                k44 k44Var2 = new k44(re3Var, i4, i5, i6, str);
                                re3Var.c = k44Var2;
                                ((c97) p97Var.b).a.setPlaybackToRemote(k44Var2.b());
                                return;
                            }
                            return;
                        }
                        re3Var.k();
                        return;
                    }
                    wzb.b("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((ka5) arrayList.get(0)).getClass();
            throw null;
        }
        re3 re3Var2 = this.C;
        if (re3Var2 != null) {
            re3Var2.k();
        }
    }

    public final void m(defpackage.g87 r20, defpackage.zv4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la5.m(g87, zv4):void");
    }

    public final int n(h87 h87Var, d77 d77Var) {
        int i = h87Var.i(d77Var);
        if (i != 0) {
            int i2 = i & 1;
            ia5 ia5Var = this.a;
            if (i2 != 0) {
                ia5Var.b(259, h87Var);
            }
            if ((i & 2) != 0) {
                ia5Var.b(260, h87Var);
            }
            if ((i & 4) != 0) {
                ia5Var.b(261, h87Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        h87 h87Var = this.v;
        if (h87Var != null && !h87Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        h87 h87Var2 = this.v;
        xu8 xu8Var = this.s;
        ArrayList arrayList = this.j;
        if (h87Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                h87 h87Var3 = (h87) obj;
                if (h87Var3.c() == xu8Var && h87Var3.b.equals("DEFAULT_ROUTE") && h87Var3.f()) {
                    this.v = h87Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        h87 h87Var4 = this.w;
        if (h87Var4 != null && !h87Var4.f()) {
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
                h87 h87Var5 = (h87) obj2;
                if (h87Var5.c() == xu8Var && h87Var5.m("android.media.intent.category.LIVE_AUDIO") && !h87Var5.m("android.media.intent.category.LIVE_VIDEO") && h87Var5.f()) {
                    this.w = h87Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        h87 h87Var6 = this.d;
        if (h87Var6 != null && h87Var6.g) {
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
