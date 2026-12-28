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
public final class m75 {
    public static final int F = 0;
    public l17 A;
    public int B;
    public bl2 C;
    public w37 D;
    public final yd3 E;
    public final ii3 c;
    public o27 d;
    public f27 e;
    public deg f;
    public m27 g;
    public final Context h;
    public final my4 n;
    public final mk4 o;
    public final boolean p;
    public final boolean q;
    public r07 r;
    public final vn8 s;
    public final rg2 t;
    public s27 u;
    public o27 v;
    public o27 w;
    public o27 x;
    public e27 y;
    public l17 z;
    public final j75 a = new j75(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public m75(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m75.<init>(android.content.Context):void");
    }

    public final void a(g27 g27Var, boolean z) {
        if (d(g27Var) == null) {
            n27 n27Var = new n27(g27Var, z);
            this.l.add(n27Var);
            this.a.b(513, n27Var);
            m(n27Var, (ys4) g27Var.n);
            q27.b();
            g27Var.f = this.o;
            g27Var.h(this.z);
        }
    }

    public final String b(n27 n27Var, String str) {
        String r;
        String flattenToShortString = ((ComponentName) n27Var.d.b).flattenToShortString();
        boolean z = n27Var.c;
        if (z) {
            r = str;
        } else {
            r = rh4.r(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((o27) arrayList.get(i)).c.equals(r)) {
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
                            if (((o27) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new n68(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new n68(flattenToShortString, str), r);
        return r;
    }

    public final o27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o27 o27Var = (o27) obj;
            if (o27Var != this.v && o27Var.c() == this.s && o27Var.m("android.media.intent.category.LIVE_AUDIO") && !o27Var.m("android.media.intent.category.LIVE_VIDEO") && o27Var.f()) {
                return o27Var;
            }
        }
        return this.v;
    }

    public final n27 d(g27 g27Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            n27 n27Var = (n27) obj;
            if (n27Var.a == g27Var) {
                return n27Var;
            }
        }
        return null;
    }

    public final o27 e() {
        o27 o27Var = this.d;
        if (o27Var != null) {
            return o27Var;
        }
        vce.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            s27 s27Var = this.u;
            if (s27Var == null || s27Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<o27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (o27 o27Var : unmodifiableList) {
                hashSet.add(o27Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    f27 f27Var = (f27) entry.getValue();
                    f27Var.h(0);
                    f27Var.d();
                    it.remove();
                }
            }
            for (o27 o27Var2 : unmodifiableList) {
                if (!hashMap.containsKey(o27Var2.c)) {
                    f27 e = o27Var2.c().e(o27Var2.b, this.d.b);
                    e.e();
                    hashMap.put(o27Var2.c, e);
                }
            }
        }
    }

    public final void h(m75 m75Var, o27 o27Var, f27 f27Var, int i, o27 o27Var2, ArrayList arrayList) {
        deg degVar;
        m27 m27Var = this.g;
        if (m27Var != null) {
            m27Var.a();
            this.g = null;
        }
        m27 m27Var2 = new m27(m75Var, o27Var, f27Var, i, o27Var2, arrayList);
        this.g = m27Var2;
        if (m27Var2.b == 3 && (degVar = this.f) != null) {
            o27 o27Var3 = this.d;
            o27 o27Var4 = (o27) m27Var2.g;
            deg.c.b("Prepare transfer from Route(%s) to Route(%s)", o27Var3, o27Var4);
            ?? obj = new Object();
            obj.c = new Object();
            lb1 lb1Var = new lb1(obj);
            kb1 kb1Var = lb1Var.b;
            obj.b = lb1Var;
            obj.a = fdg.class;
            try {
                obj.a = Boolean.valueOf(degVar.b.post(new te1(degVar, o27Var3, o27Var4, obj, (byte) 2)));
            } catch (Exception e) {
                kb1Var.l(e);
            }
            m27 m27Var3 = this.g;
            m75 m75Var2 = (m75) ((WeakReference) m27Var3.j).get();
            if (m75Var2 != null && m75Var2.g == m27Var3) {
                if (((lb1) m27Var3.k) == null) {
                    m27Var3.k = lb1Var;
                    l27 l27Var = new l27(m27Var3, (byte) 0);
                    j75 j75Var = m75Var2.a;
                    Objects.requireNonNull(j75Var);
                    kb1Var.b(l27Var, new ig2(j75Var, (byte) 1));
                    return;
                }
                vce.b("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            m27Var3.a();
            return;
        }
        m27Var2.b();
    }

    public final void i(o27 o27Var, int i) {
        if (!this.j.contains(o27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + o27Var);
        } else if (!o27Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + o27Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                g27 c = o27Var.c();
                r07 r07Var = this.r;
                if (c == r07Var && this.d != o27Var) {
                    r07Var.s(o27Var.b);
                    return;
                }
            }
            j(o27Var, i);
        }
    }

    public final void j(o27 o27Var, int i) {
        ys4 ys4Var;
        if (this.d == o27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            e27 e27Var = this.y;
            if (e27Var != null) {
                e27Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ys4Var = o27Var.a.e) != null && ys4Var.c) {
            e27 c = o27Var.c().c(o27Var.b);
            if (c != null) {
                Executor k = pe.k(this.h);
                yd3 yd3Var = this.E;
                synchronized (c.a) {
                    if (k != null) {
                        if (yd3Var != null) {
                            c.b = k;
                            c.c = yd3Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                j17 j17Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new c27(c, yd3Var, j17Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = o27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + o27Var);
        }
        f27 d = o27Var.c().d(o27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = o27Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new n68(null, o27Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, o27Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m75.k():void");
    }

    public final void l() {
        int i;
        o27 o27Var = this.d;
        if (o27Var != null) {
            int i2 = o27Var.p;
            my4 my4Var = this.n;
            my4Var.a = i2;
            my4Var.b = o27Var.q;
            int i3 = 0;
            if (o27Var.e() && !q27.g()) {
                i = 0;
            } else {
                i = o27Var.o;
            }
            my4Var.c = i;
            my4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                my4Var.e = r07.p(this.e);
            } else {
                my4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                bl2 bl2Var = this.C;
                if (bl2Var != null) {
                    o27 o27Var2 = this.d;
                    o27 o27Var3 = this.v;
                    if (o27Var3 != null) {
                        if (o27Var2 != o27Var3 && o27Var2 != this.w) {
                            if (my4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = my4Var.b;
                            int i6 = my4Var.a;
                            String str = (String) my4Var.e;
                            w37 w37Var = (w37) bl2Var.b;
                            if (w37Var != null) {
                                h24 h24Var = (h24) bl2Var.c;
                                if (h24Var != null && i4 == 0 && i5 == 0) {
                                    h24Var.c = i6;
                                    nlf.a(h24Var.b(), i6);
                                    return;
                                }
                                h24 h24Var2 = new h24(i4, i5, i6, bl2Var, str);
                                bl2Var.c = h24Var2;
                                ((j37) w37Var.b).a.setPlaybackToRemote(h24Var2.b());
                                return;
                            }
                            return;
                        }
                        bl2Var.i();
                        return;
                    }
                    vce.b("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((l75) arrayList.get(0)).getClass();
            throw null;
        }
        bl2 bl2Var2 = this.C;
        if (bl2Var2 != null) {
            bl2Var2.i();
        }
    }

    public final void m(defpackage.n27 r20, defpackage.ys4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m75.m(n27, ys4):void");
    }

    public final int n(o27 o27Var, j17 j17Var) {
        int i = o27Var.i(j17Var);
        if (i != 0) {
            int i2 = i & 1;
            j75 j75Var = this.a;
            if (i2 != 0) {
                j75Var.b(259, o27Var);
            }
            if ((i & 2) != 0) {
                j75Var.b(260, o27Var);
            }
            if ((i & 4) != 0) {
                j75Var.b(261, o27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        o27 o27Var = this.v;
        if (o27Var != null && !o27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        o27 o27Var2 = this.v;
        vn8 vn8Var = this.s;
        ArrayList arrayList = this.j;
        if (o27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                o27 o27Var3 = (o27) obj;
                if (o27Var3.c() == vn8Var && o27Var3.b.equals("DEFAULT_ROUTE") && o27Var3.f()) {
                    this.v = o27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        o27 o27Var4 = this.w;
        if (o27Var4 != null && !o27Var4.f()) {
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
                o27 o27Var5 = (o27) obj2;
                if (o27Var5.c() == vn8Var && o27Var5.m("android.media.intent.category.LIVE_AUDIO") && !o27Var5.m("android.media.intent.category.LIVE_VIDEO") && o27Var5.f()) {
                    this.w = o27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        o27 o27Var6 = this.d;
        if (o27Var6 != null && o27Var6.g) {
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
