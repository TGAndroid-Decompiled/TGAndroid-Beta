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
public final class e55 {
    public static final int F = 0;
    public z07 A;
    public int B;
    public xo3 C;
    public j37 D;
    public final cv4 E;
    public final hh3 c;
    public b27 d;
    public t17 e;
    public upd f;
    public z17 g;
    public final Context h;
    public final vw4 n;
    public final wr3 o;
    public final boolean p;
    public final boolean q;
    public d07 r;
    public final ln8 s;
    public final yg2 t;
    public f27 u;
    public b27 v;
    public b27 w;
    public b27 x;
    public s17 y;
    public z07 z;
    public final b55 a = new b55(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public e55(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e55.<init>(android.content.Context):void");
    }

    public final void a(u17 u17Var, boolean z) {
        if (d(u17Var) == null) {
            a27 a27Var = new a27(u17Var, z);
            this.l.add(a27Var);
            this.a.b(513, a27Var);
            m(a27Var, (pr4) u17Var.n);
            d27.b();
            u17Var.f = this.o;
            u17Var.h(this.z);
        }
    }

    public final String b(a27 a27Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) a27Var.d.b).flattenToShortString();
        boolean z = a27Var.c;
        if (z) {
            p = str;
        } else {
            p = bh4.p(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((b27) arrayList.get(i)).c.equals(p)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", k10.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = p + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((b27) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new n58(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new n58(flattenToShortString, str), p);
        return p;
    }

    public final b27 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b27 b27Var = (b27) obj;
            if (b27Var != this.v && b27Var.c() == this.s && b27Var.m("android.media.intent.category.LIVE_AUDIO") && !b27Var.m("android.media.intent.category.LIVE_VIDEO") && b27Var.f()) {
                return b27Var;
            }
        }
        return this.v;
    }

    public final a27 d(u17 u17Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a27 a27Var = (a27) obj;
            if (a27Var.a == u17Var) {
                return a27Var;
            }
        }
        return null;
    }

    public final b27 e() {
        b27 b27Var = this.d;
        if (b27Var != null) {
            return b27Var;
        }
        bqb.d("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            f27 f27Var = this.u;
            if (f27Var == null || f27Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<b27> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (b27 b27Var : unmodifiableList) {
                hashSet.add(b27Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    t17 t17Var = (t17) entry.getValue();
                    t17Var.h(0);
                    t17Var.d();
                    it.remove();
                }
            }
            for (b27 b27Var2 : unmodifiableList) {
                if (!hashMap.containsKey(b27Var2.c)) {
                    t17 e = b27Var2.c().e(b27Var2.b, this.d.b);
                    e.e();
                    hashMap.put(b27Var2.c, e);
                }
            }
        }
    }

    public final void h(e55 e55Var, b27 b27Var, t17 t17Var, int i, b27 b27Var2, ArrayList arrayList) {
        upd updVar;
        z17 z17Var = this.g;
        if (z17Var != null) {
            z17Var.d();
            this.g = null;
        }
        z17 z17Var2 = new z17(e55Var, b27Var, t17Var, i, b27Var2, arrayList);
        this.g = z17Var2;
        if (z17Var2.b == 3 && (updVar = this.f) != null) {
            b27 b27Var3 = this.d;
            b27 b27Var4 = (b27) z17Var2.h;
            upd.c.b("Prepare transfer from Route(%s) to Route(%s)", b27Var3, b27Var4);
            ?? obj = new Object();
            obj.c = new Object();
            gb1 gb1Var = new gb1(obj);
            fb1 fb1Var = gb1Var.b;
            obj.b = gb1Var;
            obj.a = vod.class;
            try {
                obj.a = Boolean.valueOf(updVar.b.post(new oe1(updVar, b27Var3, b27Var4, obj, (byte) 2)));
            } catch (Exception e) {
                fb1Var.l(e);
            }
            z17 z17Var3 = this.g;
            e55 e55Var2 = (e55) ((WeakReference) z17Var3.s).get();
            if (e55Var2 != null && e55Var2.g == z17Var3) {
                if (((gb1) z17Var3.w) == null) {
                    z17Var3.w = gb1Var;
                    y17 y17Var = new y17(z17Var3, (byte) 0);
                    b55 b55Var = e55Var2.a;
                    Objects.requireNonNull(b55Var);
                    fb1Var.b(y17Var, new og2(b55Var, (byte) 2));
                    return;
                }
                bqb.d("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            z17Var3.d();
            return;
        }
        z17Var2.m();
    }

    public final void i(b27 b27Var, int i) {
        if (!this.j.contains(b27Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + b27Var);
        } else if (!b27Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + b27Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                u17 c = b27Var.c();
                d07 d07Var = this.r;
                if (c == d07Var && this.d != b27Var) {
                    d07Var.s(b27Var.b);
                    return;
                }
            }
            j(b27Var, i);
        }
    }

    public final void j(b27 b27Var, int i) {
        pr4 pr4Var;
        if (this.d == b27Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            s17 s17Var = this.y;
            if (s17Var != null) {
                s17Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (pr4Var = b27Var.a.e) != null && pr4Var.c) {
            s17 c = b27Var.c().c(b27Var.b);
            if (c != null) {
                Executor g = td.g(this.h);
                cv4 cv4Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (cv4Var != null) {
                            c.b = g;
                            c.c = cv4Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                x07 x07Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new q17(c, cv4Var, x07Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = b27Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + b27Var);
        }
        t17 d = b27Var.c().d(b27Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = b27Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new n58(null, b27Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, b27Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e55.k():void");
    }

    public final void l() {
        int i;
        b27 b27Var = this.d;
        if (b27Var != null) {
            int i2 = b27Var.p;
            vw4 vw4Var = this.n;
            vw4Var.a = i2;
            vw4Var.b = b27Var.q;
            int i3 = 0;
            if (b27Var.e() && !d27.g()) {
                i = 0;
            } else {
                i = b27Var.o;
            }
            vw4Var.c = i;
            vw4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                vw4Var.e = d07.p(this.e);
            } else {
                vw4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                xo3 xo3Var = this.C;
                if (xo3Var != null) {
                    b27 b27Var2 = this.d;
                    b27 b27Var3 = this.v;
                    if (b27Var3 != null) {
                        if (b27Var2 != b27Var3 && b27Var2 != this.w) {
                            if (vw4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = vw4Var.b;
                            int i6 = vw4Var.a;
                            String str = (String) vw4Var.e;
                            j37 j37Var = (j37) xo3Var.b;
                            if (j37Var != null) {
                                b14 b14Var = (b14) xo3Var.c;
                                if (b14Var != null && i4 == 0 && i5 == 0) {
                                    b14Var.c = i6;
                                    cxc.a(b14Var.b(), i6);
                                    return;
                                }
                                b14 b14Var2 = new b14(xo3Var, i4, i5, i6, str);
                                xo3Var.c = b14Var2;
                                ((w27) j37Var.b).a.setPlaybackToRemote(b14Var2.b());
                                return;
                            }
                            return;
                        }
                        xo3Var.o();
                        return;
                    }
                    bqb.d("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((d55) arrayList.get(0)).getClass();
            throw null;
        }
        xo3 xo3Var2 = this.C;
        if (xo3Var2 != null) {
            xo3Var2.o();
        }
    }

    public final void m(defpackage.a27 r20, defpackage.pr4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e55.m(a27, pr4):void");
    }

    public final int n(b27 b27Var, x07 x07Var) {
        int i = b27Var.i(x07Var);
        if (i != 0) {
            int i2 = i & 1;
            b55 b55Var = this.a;
            if (i2 != 0) {
                b55Var.b(259, b27Var);
            }
            if ((i & 2) != 0) {
                b55Var.b(260, b27Var);
            }
            if ((i & 4) != 0) {
                b55Var.b(261, b27Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        b27 b27Var = this.v;
        if (b27Var != null && !b27Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        b27 b27Var2 = this.v;
        ln8 ln8Var = this.s;
        ArrayList arrayList = this.j;
        if (b27Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                b27 b27Var3 = (b27) obj;
                if (b27Var3.c() == ln8Var && b27Var3.b.equals("DEFAULT_ROUTE") && b27Var3.f()) {
                    this.v = b27Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        b27 b27Var4 = this.w;
        if (b27Var4 != null && !b27Var4.f()) {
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
                b27 b27Var5 = (b27) obj2;
                if (b27Var5.c() == ln8Var && b27Var5.m("android.media.intent.category.LIVE_AUDIO") && !b27Var5.m("android.media.intent.category.LIVE_VIDEO") && b27Var5.f()) {
                    this.w = b27Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        b27 b27Var6 = this.d;
        if (b27Var6 != null && b27Var6.g) {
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
