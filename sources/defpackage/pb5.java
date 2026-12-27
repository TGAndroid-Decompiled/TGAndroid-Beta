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
public final class pb5 {
    public static final int F = 0;
    public j87 A;
    public int B;
    public t63 C;
    public ta7 D;
    public final bl3 E;
    public final fl3 c;
    public l97 d;
    public d97 e;
    public vnf f;
    public j97 g;
    public final Context h;
    public final m25 n;
    public final fqh o;
    public final boolean p;
    public final boolean q;
    public o77 r;
    public final fw8 s;
    public final ej2 t;
    public p97 u;
    public l97 v;
    public l97 w;
    public l97 x;
    public c97 y;
    public j87 z;
    public final mb5 a = new mb5(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public pb5(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb5.<init>(android.content.Context):void");
    }

    public final void a(e97 e97Var, boolean z) {
        if (d(e97Var) == null) {
            k97 k97Var = new k97(e97Var, z);
            this.l.add(k97Var);
            this.a.b(513, k97Var);
            m(k97Var, (xw4) e97Var.n);
            n97.b();
            e97Var.f = this.o;
            e97Var.h(this.z);
        }
    }

    public final String b(k97 k97Var, String str) {
        String r;
        String flattenToShortString = ((ComponentName) k97Var.d.b).flattenToShortString();
        boolean z = k97Var.c;
        if (z) {
            r = str;
        } else {
            r = kl4.r(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((l97) arrayList.get(i)).c.equals(r)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", w50.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = r + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((l97) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new he8(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new he8(flattenToShortString, str), r);
        return r;
    }

    public final l97 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l97 l97Var = (l97) obj;
            if (l97Var != this.v && l97Var.c() == this.s && l97Var.m("android.media.intent.category.LIVE_AUDIO") && !l97Var.m("android.media.intent.category.LIVE_VIDEO") && l97Var.f()) {
                return l97Var;
            }
        }
        return this.v;
    }

    public final k97 d(e97 e97Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k97 k97Var = (k97) obj;
            if (k97Var.a == e97Var) {
                return k97Var;
            }
        }
        return null;
    }

    public final l97 e() {
        l97 l97Var = this.d;
        if (l97Var != null) {
            return l97Var;
        }
        dld.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            p97 p97Var = this.u;
            if (p97Var == null || p97Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<l97> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (l97 l97Var : unmodifiableList) {
                hashSet.add(l97Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    d97 d97Var = (d97) entry.getValue();
                    d97Var.h(0);
                    d97Var.d();
                    it.remove();
                }
            }
            for (l97 l97Var2 : unmodifiableList) {
                if (!hashMap.containsKey(l97Var2.c)) {
                    d97 e = l97Var2.c().e(l97Var2.b, this.d.b);
                    e.e();
                    hashMap.put(l97Var2.c, e);
                }
            }
        }
    }

    public final void h(pb5 pb5Var, l97 l97Var, d97 d97Var, int i, l97 l97Var2, ArrayList arrayList) {
        vnf vnfVar;
        j97 j97Var = this.g;
        if (j97Var != null) {
            j97Var.a();
            this.g = null;
        }
        j97 j97Var2 = new j97(pb5Var, l97Var, d97Var, i, l97Var2, arrayList);
        this.g = j97Var2;
        if (j97Var2.b == 3 && (vnfVar = this.f) != null) {
            l97 l97Var3 = this.d;
            l97 l97Var4 = (l97) j97Var2.g;
            vnf.c.b("Prepare transfer from Route(%s) to Route(%s)", l97Var3, l97Var4);
            ?? obj = new Object();
            obj.c = new Object();
            tc1 tc1Var = new tc1(obj);
            sc1 sc1Var = tc1Var.b;
            obj.b = tc1Var;
            obj.a = xmf.class;
            try {
                obj.a = Boolean.valueOf(vnfVar.b.post(new cg1(vnfVar, l97Var3, l97Var4, obj, (byte) 2)));
            } catch (Exception e) {
                sc1Var.l(e);
            }
            j97 j97Var3 = this.g;
            pb5 pb5Var2 = (pb5) ((WeakReference) j97Var3.j).get();
            if (pb5Var2 != null && pb5Var2.g == j97Var3) {
                if (((tc1) j97Var3.k) == null) {
                    j97Var3.k = tc1Var;
                    i97 i97Var = new i97(j97Var3, (byte) 0);
                    mb5 mb5Var = pb5Var2.a;
                    Objects.requireNonNull(mb5Var);
                    sc1Var.b(i97Var, new ui2(mb5Var, (byte) 1));
                    return;
                }
                dld.b("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            j97Var3.a();
            return;
        }
        j97Var2.b();
    }

    public final void i(l97 l97Var, int i) {
        if (!this.j.contains(l97Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + l97Var);
        } else if (!l97Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + l97Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                e97 c = l97Var.c();
                o77 o77Var = this.r;
                if (c == o77Var && this.d != l97Var) {
                    o77Var.s(l97Var.b);
                    return;
                }
            }
            j(l97Var, i);
        }
    }

    public final void j(l97 l97Var, int i) {
        xw4 xw4Var;
        if (this.d == l97Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            c97 c97Var = this.y;
            if (c97Var != null) {
                c97Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (xw4Var = l97Var.a.e) != null && xw4Var.c) {
            c97 c = l97Var.c().c(l97Var.b);
            if (c != null) {
                Executor k = te.k(this.h);
                bl3 bl3Var = this.E;
                synchronized (c.a) {
                    if (k != null) {
                        if (bl3Var != null) {
                            c.b = k;
                            c.c = bl3Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                h87 h87Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new a97(c, bl3Var, h87Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = l97Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + l97Var);
        }
        d97 d = l97Var.c().d(l97Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = l97Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new he8(null, l97Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, l97Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb5.k():void");
    }

    public final void l() {
        int i;
        l97 l97Var = this.d;
        if (l97Var != null) {
            int i2 = l97Var.p;
            m25 m25Var = this.n;
            m25Var.a = i2;
            m25Var.b = l97Var.q;
            int i3 = 0;
            if (l97Var.e() && !n97.g()) {
                i = 0;
            } else {
                i = l97Var.o;
            }
            m25Var.c = i;
            m25Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                m25Var.e = o77.p(this.e);
            } else {
                m25Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                t63 t63Var = this.C;
                if (t63Var != null) {
                    l97 l97Var2 = this.d;
                    l97 l97Var3 = this.v;
                    if (l97Var3 != null) {
                        if (l97Var2 != l97Var3 && l97Var2 != this.w) {
                            if (m25Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = m25Var.b;
                            int i6 = m25Var.a;
                            String str = (String) m25Var.e;
                            ta7 ta7Var = (ta7) t63Var.b;
                            if (ta7Var != null) {
                                l54 l54Var = (l54) t63Var.c;
                                if (l54Var != null && i4 == 0 && i5 == 0) {
                                    l54Var.c = i6;
                                    bve.a(l54Var.b(), i6);
                                    return;
                                }
                                l54 l54Var2 = new l54(t63Var, i4, i5, i6, str);
                                t63Var.c = l54Var2;
                                ((ga7) ta7Var.b).a.setPlaybackToRemote(l54Var2.b());
                                return;
                            }
                            return;
                        }
                        t63Var.i();
                        return;
                    }
                    dld.b("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((ob5) arrayList.get(0)).getClass();
            throw null;
        }
        t63 t63Var2 = this.C;
        if (t63Var2 != null) {
            t63Var2.i();
        }
    }

    public final void m(defpackage.k97 r20, defpackage.xw4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb5.m(k97, xw4):void");
    }

    public final int n(l97 l97Var, h87 h87Var) {
        int i = l97Var.i(h87Var);
        if (i != 0) {
            int i2 = i & 1;
            mb5 mb5Var = this.a;
            if (i2 != 0) {
                mb5Var.b(259, l97Var);
            }
            if ((i & 2) != 0) {
                mb5Var.b(260, l97Var);
            }
            if ((i & 4) != 0) {
                mb5Var.b(261, l97Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        l97 l97Var = this.v;
        if (l97Var != null && !l97Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        l97 l97Var2 = this.v;
        fw8 fw8Var = this.s;
        ArrayList arrayList = this.j;
        if (l97Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                l97 l97Var3 = (l97) obj;
                if (l97Var3.c() == fw8Var && l97Var3.b.equals("DEFAULT_ROUTE") && l97Var3.f()) {
                    this.v = l97Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        l97 l97Var4 = this.w;
        if (l97Var4 != null && !l97Var4.f()) {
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
                l97 l97Var5 = (l97) obj2;
                if (l97Var5.c() == fw8Var && l97Var5.m("android.media.intent.category.LIVE_AUDIO") && !l97Var5.m("android.media.intent.category.LIVE_VIDEO") && l97Var5.f()) {
                    this.w = l97Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        l97 l97Var6 = this.d;
        if (l97Var6 != null && l97Var6.g) {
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
