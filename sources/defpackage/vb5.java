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
public final class vb5 {
    public static final int F = 0;
    public q87 A;
    public int B;
    public b73 C;
    public bb7 D;
    public final ei3 E;
    public final ml3 c;
    public t97 d;
    public k97 e;
    public o4e f;
    public r97 g;
    public final Context h;
    public final s25 n;
    public final lo4 o;
    public final boolean p;
    public final boolean q;
    public v77 r;
    public final kw8 s;
    public final nj2 t;
    public x97 u;
    public t97 v;
    public t97 w;
    public t97 x;
    public j97 y;
    public q87 z;
    public final sb5 a = new sb5(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public vb5(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb5.<init>(android.content.Context):void");
    }

    public final void a(l97 l97Var, boolean z) {
        if (d(l97Var) == null) {
            s97 s97Var = new s97(l97Var, z);
            this.l.add(s97Var);
            this.a.b(513, s97Var);
            m(s97Var, (dx4) l97Var.n);
            v97.b();
            l97Var.f = this.o;
            l97Var.h(this.z);
        }
    }

    public final String b(s97 s97Var, String str) {
        String r;
        String flattenToShortString = ((ComponentName) s97Var.d.b).flattenToShortString();
        boolean z = s97Var.c;
        if (z) {
            r = str;
        } else {
            r = rl4.r(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((t97) arrayList.get(i)).c.equals(r)) {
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
                            if (((t97) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new me8(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new me8(flattenToShortString, str), r);
        return r;
    }

    public final t97 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t97 t97Var = (t97) obj;
            if (t97Var != this.v && t97Var.c() == this.s && t97Var.m("android.media.intent.category.LIVE_AUDIO") && !t97Var.m("android.media.intent.category.LIVE_VIDEO") && t97Var.f()) {
                return t97Var;
            }
        }
        return this.v;
    }

    public final s97 d(l97 l97Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s97 s97Var = (s97) obj;
            if (s97Var.a == l97Var) {
                return s97Var;
            }
        }
        return null;
    }

    public final t97 e() {
        t97 t97Var = this.d;
        if (t97Var != null) {
            return t97Var;
        }
        w5c.h("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            x97 x97Var = this.u;
            if (x97Var == null || x97Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<t97> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (t97 t97Var : unmodifiableList) {
                hashSet.add(t97Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    k97 k97Var = (k97) entry.getValue();
                    k97Var.h(0);
                    k97Var.d();
                    it.remove();
                }
            }
            for (t97 t97Var2 : unmodifiableList) {
                if (!hashMap.containsKey(t97Var2.c)) {
                    k97 e = t97Var2.c().e(t97Var2.b, this.d.b);
                    e.e();
                    hashMap.put(t97Var2.c, e);
                }
            }
        }
    }

    public final void h(vb5 vb5Var, t97 t97Var, k97 k97Var, int i, t97 t97Var2, ArrayList arrayList) {
        o4e o4eVar;
        r97 r97Var = this.g;
        if (r97Var != null) {
            r97Var.a();
            this.g = null;
        }
        r97 r97Var2 = new r97(vb5Var, t97Var, k97Var, i, t97Var2, arrayList);
        this.g = r97Var2;
        if (r97Var2.b == 3 && (o4eVar = this.f) != null) {
            t97 t97Var3 = this.d;
            t97 t97Var4 = (t97) r97Var2.g;
            o4e.c.b("Prepare transfer from Route(%s) to Route(%s)", t97Var3, t97Var4);
            ?? obj = new Object();
            obj.c = new Object();
            zc1 zc1Var = new zc1(obj);
            yc1 yc1Var = zc1Var.b;
            obj.b = zc1Var;
            obj.a = q3e.class;
            try {
                obj.a = Boolean.valueOf(o4eVar.b.post(new ig1(o4eVar, t97Var3, t97Var4, obj, (byte) 2)));
            } catch (Exception e) {
                yc1Var.l(e);
            }
            r97 r97Var3 = this.g;
            vb5 vb5Var2 = (vb5) ((WeakReference) r97Var3.j).get();
            if (vb5Var2 != null && vb5Var2.g == r97Var3) {
                if (((zc1) r97Var3.k) == null) {
                    r97Var3.k = zc1Var;
                    q97 q97Var = new q97(r97Var3, (byte) 0);
                    sb5 sb5Var = vb5Var2.a;
                    Objects.requireNonNull(sb5Var);
                    yc1Var.b(q97Var, new dj2(sb5Var, (byte) 1));
                    return;
                }
                w5c.h("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            r97Var3.a();
            return;
        }
        r97Var2.b();
    }

    public final void i(t97 t97Var, int i) {
        if (!this.j.contains(t97Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + t97Var);
        } else if (!t97Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + t97Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                l97 c = t97Var.c();
                v77 v77Var = this.r;
                if (c == v77Var && this.d != t97Var) {
                    v77Var.s(t97Var.b);
                    return;
                }
            }
            j(t97Var, i);
        }
    }

    public final void j(t97 t97Var, int i) {
        dx4 dx4Var;
        if (this.d == t97Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            j97 j97Var = this.y;
            if (j97Var != null) {
                j97Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (dx4Var = t97Var.a.e) != null && dx4Var.c) {
            j97 c = t97Var.c().c(t97Var.b);
            if (c != null) {
                Executor k = ue.k(this.h);
                ei3 ei3Var = this.E;
                synchronized (c.a) {
                    if (k != null) {
                        if (ei3Var != null) {
                            c.b = k;
                            c.c = ei3Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                o87 o87Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new h97(c, ei3Var, o87Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = t97Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + t97Var);
        }
        k97 d = t97Var.c().d(t97Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = t97Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new me8(null, t97Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, t97Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb5.k():void");
    }

    public final void l() {
        int i;
        t97 t97Var = this.d;
        if (t97Var != null) {
            int i2 = t97Var.p;
            s25 s25Var = this.n;
            s25Var.a = i2;
            s25Var.b = t97Var.q;
            int i3 = 0;
            if (t97Var.e() && !v97.g()) {
                i = 0;
            } else {
                i = t97Var.o;
            }
            s25Var.c = i;
            s25Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                s25Var.e = v77.p(this.e);
            } else {
                s25Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                b73 b73Var = this.C;
                if (b73Var != null) {
                    t97 t97Var2 = this.d;
                    t97 t97Var3 = this.v;
                    if (t97Var3 != null) {
                        if (t97Var2 != t97Var3 && t97Var2 != this.w) {
                            if (s25Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = s25Var.b;
                            int i6 = s25Var.a;
                            String str = (String) s25Var.e;
                            bb7 bb7Var = (bb7) b73Var.b;
                            if (bb7Var != null) {
                                r54 r54Var = (r54) b73Var.c;
                                if (r54Var != null && i4 == 0 && i5 == 0) {
                                    r54Var.c = i6;
                                    ubd.a(r54Var.b(), i6);
                                    return;
                                }
                                r54 r54Var2 = new r54(b73Var, i4, i5, i6, str);
                                b73Var.c = r54Var2;
                                ((oa7) bb7Var.b).a.setPlaybackToRemote(r54Var2.b());
                                return;
                            }
                            return;
                        }
                        b73Var.i();
                        return;
                    }
                    w5c.h("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((ub5) arrayList.get(0)).getClass();
            throw null;
        }
        b73 b73Var2 = this.C;
        if (b73Var2 != null) {
            b73Var2.i();
        }
    }

    public final void m(defpackage.s97 r20, defpackage.dx4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb5.m(s97, dx4):void");
    }

    public final int n(t97 t97Var, o87 o87Var) {
        int i = t97Var.i(o87Var);
        if (i != 0) {
            int i2 = i & 1;
            sb5 sb5Var = this.a;
            if (i2 != 0) {
                sb5Var.b(259, t97Var);
            }
            if ((i & 2) != 0) {
                sb5Var.b(260, t97Var);
            }
            if ((i & 4) != 0) {
                sb5Var.b(261, t97Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        t97 t97Var = this.v;
        if (t97Var != null && !t97Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        t97 t97Var2 = this.v;
        kw8 kw8Var = this.s;
        ArrayList arrayList = this.j;
        if (t97Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                t97 t97Var3 = (t97) obj;
                if (t97Var3.c() == kw8Var && t97Var3.b.equals("DEFAULT_ROUTE") && t97Var3.f()) {
                    this.v = t97Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        t97 t97Var4 = this.w;
        if (t97Var4 != null && !t97Var4.f()) {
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
                t97 t97Var5 = (t97) obj2;
                if (t97Var5.c() == kw8Var && t97Var5.m("android.media.intent.category.LIVE_AUDIO") && !t97Var5.m("android.media.intent.category.LIVE_VIDEO") && t97Var5.f()) {
                    this.w = t97Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        t97 t97Var6 = this.d;
        if (t97Var6 != null && t97Var6.g) {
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
