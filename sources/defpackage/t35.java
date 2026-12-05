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
public final class t35 {
    public static final int F = 0;
    public oz6 A;
    public int B;
    public oo3 C;
    public z17 D;
    public final ap3 E;
    public final wg3 c;
    public r07 d;
    public i07 e;
    public wod f;
    public p07 g;
    public final Context h;
    public final lw4 n;
    public final yi4 o;
    public final boolean p;
    public final boolean q;
    public ty6 r;
    public final xl8 s;
    public final pg2 t;
    public v07 u;
    public r07 v;
    public r07 w;
    public r07 x;
    public h07 y;
    public oz6 z;
    public final q35 a = new q35(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public t35(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t35.<init>(android.content.Context):void");
    }

    public final void a(j07 j07Var, boolean z) {
        if (d(j07Var) == null) {
            q07 q07Var = new q07(j07Var, z);
            this.l.add(q07Var);
            this.a.b(513, q07Var);
            m(q07Var, (hr4) j07Var.n);
            t07.b();
            j07Var.f = this.o;
            j07Var.h(this.z);
        }
    }

    public final String b(q07 q07Var, String str) {
        String q;
        String flattenToShortString = ((ComponentName) q07Var.d.b).flattenToShortString();
        boolean z = q07Var.c;
        if (z) {
            q = str;
        } else {
            q = tg4.q(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((r07) arrayList.get(i)).c.equals(q)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", a10.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = q + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((r07) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new z38(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new z38(flattenToShortString, str), q);
        return q;
    }

    public final r07 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r07 r07Var = (r07) obj;
            if (r07Var != this.v && r07Var.c() == this.s && r07Var.m("android.media.intent.category.LIVE_AUDIO") && !r07Var.m("android.media.intent.category.LIVE_VIDEO") && r07Var.f()) {
                return r07Var;
            }
        }
        return this.v;
    }

    public final q07 d(j07 j07Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            q07 q07Var = (q07) obj;
            if (q07Var.a == j07Var) {
                return q07Var;
            }
        }
        return null;
    }

    public final r07 e() {
        r07 r07Var = this.d;
        if (r07Var != null) {
            return r07Var;
        }
        xob.c("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            v07 v07Var = this.u;
            if (v07Var == null || v07Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<r07> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (r07 r07Var : unmodifiableList) {
                hashSet.add(r07Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    i07 i07Var = (i07) entry.getValue();
                    i07Var.h(0);
                    i07Var.d();
                    it.remove();
                }
            }
            for (r07 r07Var2 : unmodifiableList) {
                if (!hashMap.containsKey(r07Var2.c)) {
                    i07 e = r07Var2.c().e(r07Var2.b, this.d.b);
                    e.e();
                    hashMap.put(r07Var2.c, e);
                }
            }
        }
    }

    public final void h(t35 t35Var, r07 r07Var, i07 i07Var, int i, r07 r07Var2, ArrayList arrayList) {
        wod wodVar;
        p07 p07Var = this.g;
        if (p07Var != null) {
            p07Var.f();
            this.g = null;
        }
        p07 p07Var2 = new p07(t35Var, r07Var, i07Var, i, r07Var2, arrayList);
        this.g = p07Var2;
        if (p07Var2.b == 3 && (wodVar = this.f) != null) {
            r07 r07Var3 = this.d;
            r07 r07Var4 = (r07) p07Var2.h;
            wod.c.b("Prepare transfer from Route(%s) to Route(%s)", r07Var3, r07Var4);
            ?? obj = new Object();
            obj.c = new Object();
            wa1 wa1Var = new wa1(obj);
            va1 va1Var = wa1Var.b;
            obj.b = wa1Var;
            obj.a = xnd.class;
            try {
                obj.a = Boolean.valueOf(wodVar.b.post(new ee1(wodVar, r07Var3, r07Var4, obj, (byte) 2)));
            } catch (Exception e) {
                va1Var.l(e);
            }
            p07 p07Var3 = this.g;
            t35 t35Var2 = (t35) ((WeakReference) p07Var3.s).get();
            if (t35Var2 != null && t35Var2.g == p07Var3) {
                if (((wa1) p07Var3.w) == null) {
                    p07Var3.w = wa1Var;
                    o07 o07Var = new o07(p07Var3, (byte) 0);
                    q35 q35Var = t35Var2.a;
                    Objects.requireNonNull(q35Var);
                    va1Var.b(o07Var, new fg2(q35Var, (byte) 2));
                    return;
                }
                xob.c("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            p07Var3.f();
            return;
        }
        p07Var2.m();
    }

    public final void i(r07 r07Var, int i) {
        if (!this.j.contains(r07Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + r07Var);
        } else if (!r07Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + r07Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                j07 c = r07Var.c();
                ty6 ty6Var = this.r;
                if (c == ty6Var && this.d != r07Var) {
                    ty6Var.s(r07Var.b);
                    return;
                }
            }
            j(r07Var, i);
        }
    }

    public final void j(r07 r07Var, int i) {
        hr4 hr4Var;
        if (this.d == r07Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            h07 h07Var = this.y;
            if (h07Var != null) {
                h07Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (hr4Var = r07Var.a.e) != null && hr4Var.c) {
            h07 c = r07Var.c().c(r07Var.b);
            if (c != null) {
                Executor g = es.g(this.h);
                ap3 ap3Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (ap3Var != null) {
                            c.b = g;
                            c.c = ap3Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                mz6 mz6Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new f07(c, ap3Var, mz6Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = r07Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + r07Var);
        }
        i07 d = r07Var.c().d(r07Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = r07Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new z38(null, r07Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, r07Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t35.k():void");
    }

    public final void l() {
        int i;
        r07 r07Var = this.d;
        if (r07Var != null) {
            int i2 = r07Var.p;
            lw4 lw4Var = this.n;
            lw4Var.a = i2;
            lw4Var.b = r07Var.q;
            int i3 = 0;
            if (r07Var.e() && !t07.g()) {
                i = 0;
            } else {
                i = r07Var.o;
            }
            lw4Var.c = i;
            lw4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                lw4Var.e = ty6.p(this.e);
            } else {
                lw4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                oo3 oo3Var = this.C;
                if (oo3Var != null) {
                    r07 r07Var2 = this.d;
                    r07 r07Var3 = this.v;
                    if (r07Var3 != null) {
                        if (r07Var2 != r07Var3 && r07Var2 != this.w) {
                            if (lw4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = lw4Var.b;
                            int i6 = lw4Var.a;
                            String str = (String) lw4Var.e;
                            z17 z17Var = (z17) oo3Var.b;
                            if (z17Var != null) {
                                s04 s04Var = (s04) oo3Var.c;
                                if (s04Var != null && i4 == 0 && i5 == 0) {
                                    s04Var.c = i6;
                                    bwc.a(s04Var.b(), i6);
                                    return;
                                }
                                s04 s04Var2 = new s04(oo3Var, i4, i5, i6, str);
                                oo3Var.c = s04Var2;
                                ((m17) z17Var.b).a.setPlaybackToRemote(s04Var2.b());
                                return;
                            }
                            return;
                        }
                        oo3Var.o();
                        return;
                    }
                    xob.c("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((s35) arrayList.get(0)).getClass();
            throw null;
        }
        oo3 oo3Var2 = this.C;
        if (oo3Var2 != null) {
            oo3Var2.o();
        }
    }

    public final void m(defpackage.q07 r20, defpackage.hr4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t35.m(q07, hr4):void");
    }

    public final int n(r07 r07Var, mz6 mz6Var) {
        int i = r07Var.i(mz6Var);
        if (i != 0) {
            int i2 = i & 1;
            q35 q35Var = this.a;
            if (i2 != 0) {
                q35Var.b(259, r07Var);
            }
            if ((i & 2) != 0) {
                q35Var.b(260, r07Var);
            }
            if ((i & 4) != 0) {
                q35Var.b(261, r07Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        r07 r07Var = this.v;
        if (r07Var != null && !r07Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        r07 r07Var2 = this.v;
        xl8 xl8Var = this.s;
        ArrayList arrayList = this.j;
        if (r07Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                r07 r07Var3 = (r07) obj;
                if (r07Var3.c() == xl8Var && r07Var3.b.equals("DEFAULT_ROUTE") && r07Var3.f()) {
                    this.v = r07Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        r07 r07Var4 = this.w;
        if (r07Var4 != null && !r07Var4.f()) {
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
                r07 r07Var5 = (r07) obj2;
                if (r07Var5.c() == xl8Var && r07Var5.m("android.media.intent.category.LIVE_AUDIO") && !r07Var5.m("android.media.intent.category.LIVE_VIDEO") && r07Var5.f()) {
                    this.w = r07Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        r07 r07Var6 = this.d;
        if (r07Var6 != null && r07Var6.g) {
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
