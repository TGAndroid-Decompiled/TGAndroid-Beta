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
public final class v55 {
    public static final int F = 0;
    public k17 A;
    public int B;
    public lp3 C;
    public v37 D;
    public final v64 E;
    public final sh3 c;
    public m27 d;
    public e27 e;
    public prd f;
    public k27 g;
    public final Context h;
    public final ix4 n;
    public final wl4 o;
    public final boolean p;
    public final boolean q;
    public p07 r;
    public final eo8 s;
    public final gh2 t;
    public q27 u;
    public m27 v;
    public m27 w;
    public m27 x;
    public d27 y;
    public k17 z;
    public final s55 a = new s55(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public v55(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v55.<init>(android.content.Context):void");
    }

    public final void a(f27 f27Var, boolean z) {
        if (d(f27Var) == null) {
            l27 l27Var = new l27(f27Var, z);
            this.l.add(l27Var);
            this.a.b(513, l27Var);
            m(l27Var, (cs4) f27Var.n);
            o27.b();
            f27Var.f = this.o;
            f27Var.h(this.z);
        }
    }

    public final String b(l27 l27Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) l27Var.d.b).flattenToShortString();
        boolean z = l27Var.c;
        if (z) {
            p = str;
        } else {
            p = io4.p(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((m27) arrayList.get(i)).c.equals(p)) {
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
                            if (((m27) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new g68(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new g68(flattenToShortString, str), p);
        return p;
    }

    public final m27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m27 m27Var = (m27) obj;
            if (m27Var != this.v && m27Var.c() == this.s && m27Var.m("android.media.intent.category.LIVE_AUDIO") && !m27Var.m("android.media.intent.category.LIVE_VIDEO") && m27Var.f()) {
                return m27Var;
            }
        }
        return this.v;
    }

    public final l27 d(f27 f27Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l27 l27Var = (l27) obj;
            if (l27Var.a == f27Var) {
                return l27Var;
            }
        }
        return null;
    }

    public final m27 e() {
        m27 m27Var = this.d;
        if (m27Var != null) {
            return m27Var;
        }
        prb.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            q27 q27Var = this.u;
            if (q27Var == null || q27Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<m27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (m27 m27Var : unmodifiableList) {
                hashSet.add(m27Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    e27 e27Var = (e27) entry.getValue();
                    e27Var.h(0);
                    e27Var.d();
                    it.remove();
                }
            }
            for (m27 m27Var2 : unmodifiableList) {
                if (!hashMap.containsKey(m27Var2.c)) {
                    e27 e = m27Var2.c().e(m27Var2.b, this.d.b);
                    e.e();
                    hashMap.put(m27Var2.c, e);
                }
            }
        }
    }

    public final void h(v55 v55Var, m27 m27Var, e27 e27Var, int i, m27 m27Var2, ArrayList arrayList) {
        prd prdVar;
        k27 k27Var = this.g;
        if (k27Var != null) {
            k27Var.a();
            this.g = null;
        }
        k27 k27Var2 = new k27(v55Var, m27Var, e27Var, i, m27Var2, arrayList);
        this.g = k27Var2;
        if (k27Var2.b == 3 && (prdVar = this.f) != null) {
            m27 m27Var3 = this.d;
            m27 m27Var4 = (m27) k27Var2.g;
            prd.c.b("Prepare transfer from Route(%s) to Route(%s)", m27Var3, m27Var4);
            ?? obj = new Object();
            obj.c = new Object();
            jb1 jb1Var = new jb1(obj);
            ib1 ib1Var = jb1Var.b;
            obj.b = jb1Var;
            obj.a = qqd.class;
            try {
                obj.a = Boolean.valueOf(prdVar.b.post(new re1(prdVar, m27Var3, m27Var4, obj, (byte) 2)));
            } catch (Exception e) {
                ib1Var.l(e);
            }
            k27 k27Var3 = this.g;
            v55 v55Var2 = (v55) ((WeakReference) k27Var3.j).get();
            if (v55Var2 != null && v55Var2.g == k27Var3) {
                if (((jb1) k27Var3.k) == null) {
                    k27Var3.k = jb1Var;
                    j27 j27Var = new j27(k27Var3, (byte) 0);
                    s55 s55Var = v55Var2.a;
                    Objects.requireNonNull(s55Var);
                    ib1Var.b(j27Var, new wg2(s55Var, (byte) 2));
                    return;
                }
                prb.b("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            k27Var3.a();
            return;
        }
        k27Var2.b();
    }

    public final void i(m27 m27Var, int i) {
        if (!this.j.contains(m27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + m27Var);
        } else if (!m27Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + m27Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                f27 c = m27Var.c();
                p07 p07Var = this.r;
                if (c == p07Var && this.d != m27Var) {
                    p07Var.s(m27Var.b);
                    return;
                }
            }
            j(m27Var, i);
        }
    }

    public final void j(m27 m27Var, int i) {
        cs4 cs4Var;
        if (this.d == m27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            d27 d27Var = this.y;
            if (d27Var != null) {
                d27Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (cs4Var = m27Var.a.e) != null && cs4Var.c) {
            d27 c = m27Var.c().c(m27Var.b);
            if (c != null) {
                Executor g = td.g(this.h);
                v64 v64Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (v64Var != null) {
                            c.b = g;
                            c.c = v64Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                i17 i17Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new b27(c, v64Var, i17Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = m27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + m27Var);
        }
        e27 d = m27Var.c().d(m27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = m27Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new g68(null, m27Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, m27Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v55.k():void");
    }

    public final void l() {
        int i;
        m27 m27Var = this.d;
        if (m27Var != null) {
            int i2 = m27Var.p;
            ix4 ix4Var = this.n;
            ix4Var.a = i2;
            ix4Var.b = m27Var.q;
            int i3 = 0;
            if (m27Var.e() && !o27.g()) {
                i = 0;
            } else {
                i = m27Var.o;
            }
            ix4Var.c = i;
            ix4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                ix4Var.e = p07.p(this.e);
            } else {
                ix4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                lp3 lp3Var = this.C;
                if (lp3Var != null) {
                    m27 m27Var2 = this.d;
                    m27 m27Var3 = this.v;
                    if (m27Var3 != null) {
                        if (m27Var2 != m27Var3 && m27Var2 != this.w) {
                            if (ix4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = ix4Var.b;
                            int i6 = ix4Var.a;
                            String str = (String) ix4Var.e;
                            v37 v37Var = (v37) lp3Var.b;
                            if (v37Var != null) {
                                o14 o14Var = (o14) lp3Var.c;
                                if (o14Var != null && i4 == 0 && i5 == 0) {
                                    o14Var.c = i6;
                                    vyc.a(o14Var.b(), i6);
                                    return;
                                }
                                o14 o14Var2 = new o14(lp3Var, i4, i5, i6, str);
                                lp3Var.c = o14Var2;
                                ((i37) v37Var.b).a.setPlaybackToRemote(o14Var2.b());
                                return;
                            }
                            return;
                        }
                        lp3Var.o();
                        return;
                    }
                    prb.b("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((u55) arrayList.get(0)).getClass();
            throw null;
        }
        lp3 lp3Var2 = this.C;
        if (lp3Var2 != null) {
            lp3Var2.o();
        }
    }

    public final void m(defpackage.l27 r20, defpackage.cs4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v55.m(l27, cs4):void");
    }

    public final int n(m27 m27Var, i17 i17Var) {
        int i = m27Var.i(i17Var);
        if (i != 0) {
            int i2 = i & 1;
            s55 s55Var = this.a;
            if (i2 != 0) {
                s55Var.b(259, m27Var);
            }
            if ((i & 2) != 0) {
                s55Var.b(260, m27Var);
            }
            if ((i & 4) != 0) {
                s55Var.b(261, m27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        m27 m27Var = this.v;
        if (m27Var != null && !m27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        m27 m27Var2 = this.v;
        eo8 eo8Var = this.s;
        ArrayList arrayList = this.j;
        if (m27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                m27 m27Var3 = (m27) obj;
                if (m27Var3.c() == eo8Var && m27Var3.b.equals("DEFAULT_ROUTE") && m27Var3.f()) {
                    this.v = m27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        m27 m27Var4 = this.w;
        if (m27Var4 != null && !m27Var4.f()) {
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
                m27 m27Var5 = (m27) obj2;
                if (m27Var5.c() == eo8Var && m27Var5.m("android.media.intent.category.LIVE_AUDIO") && !m27Var5.m("android.media.intent.category.LIVE_VIDEO") && m27Var5.f()) {
                    this.w = m27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        m27 m27Var6 = this.d;
        if (m27Var6 != null && m27Var6.g) {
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
