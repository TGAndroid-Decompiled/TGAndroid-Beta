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
public final class n75 {
    public static final int F = 0;
    public s27 A;
    public int B;
    public cl2 C;
    public d57 D;
    public final zd3 E;
    public final ji3 c;
    public v37 d;
    public m37 e;
    public xhg f;
    public t37 g;
    public final Context h;
    public final ny4 n;
    public final nk4 o;
    public final boolean p;
    public final boolean q;
    public y17 r;
    public final np8 s;
    public final sg2 t;
    public z37 u;
    public v37 v;
    public v37 w;
    public v37 x;
    public l37 y;
    public s27 z;
    public final k75 a = new k75(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public n75(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n75.<init>(android.content.Context):void");
    }

    public final void a(n37 n37Var, boolean z) {
        if (d(n37Var) == null) {
            u37 u37Var = new u37(n37Var, z);
            this.l.add(u37Var);
            this.a.b(513, u37Var);
            m(u37Var, (zs4) n37Var.n);
            x37.b();
            n37Var.f = this.o;
            n37Var.h(this.z);
        }
    }

    public final String b(u37 u37Var, String str) {
        String r;
        String flattenToShortString = ((ComponentName) u37Var.d.b).flattenToShortString();
        boolean z = u37Var.c;
        if (z) {
            r = str;
        } else {
            r = sh4.r(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((v37) arrayList.get(i)).c.equals(r)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", h50.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = r + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((v37) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new f88(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new f88(flattenToShortString, str), r);
        return r;
    }

    public final v37 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v37 v37Var = (v37) obj;
            if (v37Var != this.v && v37Var.c() == this.s && v37Var.m("android.media.intent.category.LIVE_AUDIO") && !v37Var.m("android.media.intent.category.LIVE_VIDEO") && v37Var.f()) {
                return v37Var;
            }
        }
        return this.v;
    }

    public final u37 d(n37 n37Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u37 u37Var = (u37) obj;
            if (u37Var.a == n37Var) {
                return u37Var;
            }
        }
        return null;
    }

    public final v37 e() {
        v37 v37Var = this.d;
        if (v37Var != null) {
            return v37Var;
        }
        rfe.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            z37 z37Var = this.u;
            if (z37Var == null || z37Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<v37> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (v37 v37Var : unmodifiableList) {
                hashSet.add(v37Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    m37 m37Var = (m37) entry.getValue();
                    m37Var.h(0);
                    m37Var.d();
                    it.remove();
                }
            }
            for (v37 v37Var2 : unmodifiableList) {
                if (!hashMap.containsKey(v37Var2.c)) {
                    m37 e = v37Var2.c().e(v37Var2.b, this.d.b);
                    e.e();
                    hashMap.put(v37Var2.c, e);
                }
            }
        }
    }

    public final void h(n75 n75Var, v37 v37Var, m37 m37Var, int i, v37 v37Var2, ArrayList arrayList) {
        xhg xhgVar;
        t37 t37Var = this.g;
        if (t37Var != null) {
            t37Var.a();
            this.g = null;
        }
        t37 t37Var2 = new t37(n75Var, v37Var, m37Var, i, v37Var2, arrayList);
        this.g = t37Var2;
        if (t37Var2.b == 3 && (xhgVar = this.f) != null) {
            v37 v37Var3 = this.d;
            v37 v37Var4 = (v37) t37Var2.g;
            xhg.c.b("Prepare transfer from Route(%s) to Route(%s)", v37Var3, v37Var4);
            ?? obj = new Object();
            obj.c = new Object();
            mb1 mb1Var = new mb1(obj);
            lb1 lb1Var = mb1Var.b;
            obj.b = mb1Var;
            obj.a = zgg.class;
            try {
                obj.a = Boolean.valueOf(xhgVar.b.post(new ue1(xhgVar, v37Var3, v37Var4, obj, (byte) 2)));
            } catch (Exception e) {
                lb1Var.l(e);
            }
            t37 t37Var3 = this.g;
            n75 n75Var2 = (n75) ((WeakReference) t37Var3.j).get();
            if (n75Var2 != null && n75Var2.g == t37Var3) {
                if (((mb1) t37Var3.k) == null) {
                    t37Var3.k = mb1Var;
                    s37 s37Var = new s37(t37Var3, (byte) 0);
                    k75 k75Var = n75Var2.a;
                    Objects.requireNonNull(k75Var);
                    lb1Var.b(s37Var, new jg2(k75Var, (byte) 1));
                    return;
                }
                rfe.b("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            t37Var3.a();
            return;
        }
        t37Var2.b();
    }

    public final void i(v37 v37Var, int i) {
        if (!this.j.contains(v37Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + v37Var);
        } else if (!v37Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + v37Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                n37 c = v37Var.c();
                y17 y17Var = this.r;
                if (c == y17Var && this.d != v37Var) {
                    y17Var.s(v37Var.b);
                    return;
                }
            }
            j(v37Var, i);
        }
    }

    public final void j(v37 v37Var, int i) {
        zs4 zs4Var;
        if (this.d == v37Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            l37 l37Var = this.y;
            if (l37Var != null) {
                l37Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (zs4Var = v37Var.a.e) != null && zs4Var.c) {
            l37 c = v37Var.c().c(v37Var.b);
            if (c != null) {
                Executor k = pe.k(this.h);
                zd3 zd3Var = this.E;
                synchronized (c.a) {
                    if (k != null) {
                        if (zd3Var != null) {
                            c.b = k;
                            c.c = zd3Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                q27 q27Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new j37(c, zd3Var, q27Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = v37Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + v37Var);
        }
        m37 d = v37Var.c().d(v37Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = v37Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new f88(null, v37Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, v37Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n75.k():void");
    }

    public final void l() {
        int i;
        v37 v37Var = this.d;
        if (v37Var != null) {
            int i2 = v37Var.p;
            ny4 ny4Var = this.n;
            ny4Var.a = i2;
            ny4Var.b = v37Var.q;
            int i3 = 0;
            if (v37Var.e() && !x37.g()) {
                i = 0;
            } else {
                i = v37Var.o;
            }
            ny4Var.c = i;
            ny4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                ny4Var.e = y17.p(this.e);
            } else {
                ny4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                cl2 cl2Var = this.C;
                if (cl2Var != null) {
                    v37 v37Var2 = this.d;
                    v37 v37Var3 = this.v;
                    if (v37Var3 != null) {
                        if (v37Var2 != v37Var3 && v37Var2 != this.w) {
                            if (ny4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = ny4Var.b;
                            int i6 = ny4Var.a;
                            String str = (String) ny4Var.e;
                            d57 d57Var = (d57) cl2Var.b;
                            if (d57Var != null) {
                                i24 i24Var = (i24) cl2Var.c;
                                if (i24Var != null && i4 == 0 && i5 == 0) {
                                    i24Var.c = i6;
                                    hpf.a(i24Var.b(), i6);
                                    return;
                                }
                                i24 i24Var2 = new i24(i4, i5, i6, cl2Var, str);
                                cl2Var.c = i24Var2;
                                ((q47) d57Var.b).a.setPlaybackToRemote(i24Var2.b());
                                return;
                            }
                            return;
                        }
                        cl2Var.i();
                        return;
                    }
                    rfe.b("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((m75) arrayList.get(0)).getClass();
            throw null;
        }
        cl2 cl2Var2 = this.C;
        if (cl2Var2 != null) {
            cl2Var2.i();
        }
    }

    public final void m(defpackage.u37 r20, defpackage.zs4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n75.m(u37, zs4):void");
    }

    public final int n(v37 v37Var, q27 q27Var) {
        int i = v37Var.i(q27Var);
        if (i != 0) {
            int i2 = i & 1;
            k75 k75Var = this.a;
            if (i2 != 0) {
                k75Var.b(259, v37Var);
            }
            if ((i & 2) != 0) {
                k75Var.b(260, v37Var);
            }
            if ((i & 4) != 0) {
                k75Var.b(261, v37Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        v37 v37Var = this.v;
        if (v37Var != null && !v37Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        v37 v37Var2 = this.v;
        np8 np8Var = this.s;
        ArrayList arrayList = this.j;
        if (v37Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                v37 v37Var3 = (v37) obj;
                if (v37Var3.c() == np8Var && v37Var3.b.equals("DEFAULT_ROUTE") && v37Var3.f()) {
                    this.v = v37Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        v37 v37Var4 = this.w;
        if (v37Var4 != null && !v37Var4.f()) {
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
                v37 v37Var5 = (v37) obj2;
                if (v37Var5.c() == np8Var && v37Var5.m("android.media.intent.category.LIVE_AUDIO") && !v37Var5.m("android.media.intent.category.LIVE_VIDEO") && v37Var5.f()) {
                    this.w = v37Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        v37 v37Var6 = this.d;
        if (v37Var6 != null && v37Var6.g) {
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
