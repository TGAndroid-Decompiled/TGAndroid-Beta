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
public final class t55 {
    public static final int F = 0;
    public h17 A;
    public int B;
    public jp3 C;
    public s37 D;
    public final t64 E;
    public final sh3 c;
    public j27 d;
    public b27 e;
    public frd f;
    public h27 g;
    public final Context h;
    public final gx4 n;
    public final ul4 o;
    public final boolean p;
    public final boolean q;
    public m07 r;
    public final bo8 s;
    public final gh2 t;
    public n27 u;
    public j27 v;
    public j27 w;
    public j27 x;
    public a27 y;
    public h17 z;
    public final q55 a = new q55(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public t55(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t55.<init>(android.content.Context):void");
    }

    public final void a(c27 c27Var, boolean z) {
        if (d(c27Var) == null) {
            i27 i27Var = new i27(c27Var, z);
            this.l.add(i27Var);
            this.a.b(513, i27Var);
            m(i27Var, (as4) c27Var.n);
            l27.b();
            c27Var.f = this.o;
            c27Var.h(this.z);
        }
    }

    public final String b(i27 i27Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) i27Var.d.b).flattenToShortString();
        boolean z = i27Var.c;
        if (z) {
            p = str;
        } else {
            p = go4.p(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((j27) arrayList.get(i)).c.equals(p)) {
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
                            if (((j27) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new d68(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new d68(flattenToShortString, str), p);
        return p;
    }

    public final j27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j27 j27Var = (j27) obj;
            if (j27Var != this.v && j27Var.c() == this.s && j27Var.m("android.media.intent.category.LIVE_AUDIO") && !j27Var.m("android.media.intent.category.LIVE_VIDEO") && j27Var.f()) {
                return j27Var;
            }
        }
        return this.v;
    }

    public final i27 d(c27 c27Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            i27 i27Var = (i27) obj;
            if (i27Var.a == c27Var) {
                return i27Var;
            }
        }
        return null;
    }

    public final j27 e() {
        j27 j27Var = this.d;
        if (j27Var != null) {
            return j27Var;
        }
        irb.b("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            n27 n27Var = this.u;
            if (n27Var == null || n27Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<j27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (j27 j27Var : unmodifiableList) {
                hashSet.add(j27Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    b27 b27Var = (b27) entry.getValue();
                    b27Var.h(0);
                    b27Var.d();
                    it.remove();
                }
            }
            for (j27 j27Var2 : unmodifiableList) {
                if (!hashMap.containsKey(j27Var2.c)) {
                    b27 e = j27Var2.c().e(j27Var2.b, this.d.b);
                    e.e();
                    hashMap.put(j27Var2.c, e);
                }
            }
        }
    }

    public final void h(t55 t55Var, j27 j27Var, b27 b27Var, int i, j27 j27Var2, ArrayList arrayList) {
        frd frdVar;
        h27 h27Var = this.g;
        if (h27Var != null) {
            h27Var.a();
            this.g = null;
        }
        h27 h27Var2 = new h27(t55Var, j27Var, b27Var, i, j27Var2, arrayList);
        this.g = h27Var2;
        if (h27Var2.b == 3 && (frdVar = this.f) != null) {
            j27 j27Var3 = this.d;
            j27 j27Var4 = (j27) h27Var2.g;
            frd.c.b("Prepare transfer from Route(%s) to Route(%s)", j27Var3, j27Var4);
            ?? obj = new Object();
            obj.c = new Object();
            jb1 jb1Var = new jb1(obj);
            ib1 ib1Var = jb1Var.b;
            obj.b = jb1Var;
            obj.a = gqd.class;
            try {
                obj.a = Boolean.valueOf(frdVar.b.post(new re1(frdVar, j27Var3, j27Var4, obj, (byte) 2)));
            } catch (Exception e) {
                ib1Var.l(e);
            }
            h27 h27Var3 = this.g;
            t55 t55Var2 = (t55) ((WeakReference) h27Var3.j).get();
            if (t55Var2 != null && t55Var2.g == h27Var3) {
                if (((jb1) h27Var3.k) == null) {
                    h27Var3.k = jb1Var;
                    g27 g27Var = new g27(h27Var3, (byte) 0);
                    q55 q55Var = t55Var2.a;
                    Objects.requireNonNull(q55Var);
                    ib1Var.b(g27Var, new wg2(q55Var, (byte) 2));
                    return;
                }
                irb.b("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            h27Var3.a();
            return;
        }
        h27Var2.b();
    }

    public final void i(j27 j27Var, int i) {
        if (!this.j.contains(j27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + j27Var);
        } else if (!j27Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + j27Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                c27 c = j27Var.c();
                m07 m07Var = this.r;
                if (c == m07Var && this.d != j27Var) {
                    m07Var.s(j27Var.b);
                    return;
                }
            }
            j(j27Var, i);
        }
    }

    public final void j(j27 j27Var, int i) {
        as4 as4Var;
        if (this.d == j27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            a27 a27Var = this.y;
            if (a27Var != null) {
                a27Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (as4Var = j27Var.a.e) != null && as4Var.c) {
            a27 c = j27Var.c().c(j27Var.b);
            if (c != null) {
                Executor g = td.g(this.h);
                t64 t64Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (t64Var != null) {
                            c.b = g;
                            c.c = t64Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                f17 f17Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new y17(c, t64Var, f17Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = j27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + j27Var);
        }
        b27 d = j27Var.c().d(j27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = j27Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new d68(null, j27Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, j27Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t55.k():void");
    }

    public final void l() {
        int i;
        j27 j27Var = this.d;
        if (j27Var != null) {
            int i2 = j27Var.p;
            gx4 gx4Var = this.n;
            gx4Var.a = i2;
            gx4Var.b = j27Var.q;
            int i3 = 0;
            if (j27Var.e() && !l27.g()) {
                i = 0;
            } else {
                i = j27Var.o;
            }
            gx4Var.c = i;
            gx4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                gx4Var.e = m07.p(this.e);
            } else {
                gx4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                jp3 jp3Var = this.C;
                if (jp3Var != null) {
                    j27 j27Var2 = this.d;
                    j27 j27Var3 = this.v;
                    if (j27Var3 != null) {
                        if (j27Var2 != j27Var3 && j27Var2 != this.w) {
                            if (gx4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = gx4Var.b;
                            int i6 = gx4Var.a;
                            String str = (String) gx4Var.e;
                            s37 s37Var = (s37) jp3Var.b;
                            if (s37Var != null) {
                                m14 m14Var = (m14) jp3Var.c;
                                if (m14Var != null && i4 == 0 && i5 == 0) {
                                    m14Var.c = i6;
                                    myc.a(m14Var.b(), i6);
                                    return;
                                }
                                m14 m14Var2 = new m14(jp3Var, i4, i5, i6, str);
                                jp3Var.c = m14Var2;
                                ((f37) s37Var.b).a.setPlaybackToRemote(m14Var2.b());
                                return;
                            }
                            return;
                        }
                        jp3Var.o();
                        return;
                    }
                    irb.b("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((s55) arrayList.get(0)).getClass();
            throw null;
        }
        jp3 jp3Var2 = this.C;
        if (jp3Var2 != null) {
            jp3Var2.o();
        }
    }

    public final void m(defpackage.i27 r20, defpackage.as4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t55.m(i27, as4):void");
    }

    public final int n(j27 j27Var, f17 f17Var) {
        int i = j27Var.i(f17Var);
        if (i != 0) {
            int i2 = i & 1;
            q55 q55Var = this.a;
            if (i2 != 0) {
                q55Var.b(259, j27Var);
            }
            if ((i & 2) != 0) {
                q55Var.b(260, j27Var);
            }
            if ((i & 4) != 0) {
                q55Var.b(261, j27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        j27 j27Var = this.v;
        if (j27Var != null && !j27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        j27 j27Var2 = this.v;
        bo8 bo8Var = this.s;
        ArrayList arrayList = this.j;
        if (j27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                j27 j27Var3 = (j27) obj;
                if (j27Var3.c() == bo8Var && j27Var3.b.equals("DEFAULT_ROUTE") && j27Var3.f()) {
                    this.v = j27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        j27 j27Var4 = this.w;
        if (j27Var4 != null && !j27Var4.f()) {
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
                j27 j27Var5 = (j27) obj2;
                if (j27Var5.c() == bo8Var && j27Var5.m("android.media.intent.category.LIVE_AUDIO") && !j27Var5.m("android.media.intent.category.LIVE_VIDEO") && j27Var5.f()) {
                    this.w = j27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        j27 j27Var6 = this.d;
        if (j27Var6 != null && j27Var6.g) {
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
