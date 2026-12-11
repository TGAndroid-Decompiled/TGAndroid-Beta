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
    public n07 A;
    public int B;
    public wo3 C;
    public x27 D;
    public final av4 E;
    public final gh3 c;
    public p17 d;
    public h17 e;
    public npd f;
    public n17 g;
    public final Context h;
    public final tw4 n;
    public final dd3 o;
    public final boolean p;
    public final boolean q;
    public rz6 r;
    public final bn8 s;
    public final xg2 t;
    public t17 u;
    public p17 v;
    public p17 w;
    public p17 x;
    public g17 y;
    public n07 z;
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

    public final void a(i17 i17Var, boolean z) {
        if (d(i17Var) == null) {
            o17 o17Var = new o17(i17Var, z);
            this.l.add(o17Var);
            this.a.b(513, o17Var);
            m(o17Var, (nr4) i17Var.n);
            r17.b();
            i17Var.f = this.o;
            i17Var.h(this.z);
        }
    }

    public final String b(o17 o17Var, String str) {
        String p;
        String flattenToShortString = ((ComponentName) o17Var.d.b).flattenToShortString();
        boolean z = o17Var.c;
        if (z) {
            p = str;
        } else {
            p = ah4.p(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((p17) arrayList.get(i)).c.equals(p)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", j10.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = p + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((p17) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new c58(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new c58(flattenToShortString, str), p);
        return p;
    }

    public final p17 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p17 p17Var = (p17) obj;
            if (p17Var != this.v && p17Var.c() == this.s && p17Var.m("android.media.intent.category.LIVE_AUDIO") && !p17Var.m("android.media.intent.category.LIVE_VIDEO") && p17Var.f()) {
                return p17Var;
            }
        }
        return this.v;
    }

    public final o17 d(i17 i17Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o17 o17Var = (o17) obj;
            if (o17Var.a == i17Var) {
                return o17Var;
            }
        }
        return null;
    }

    public final p17 e() {
        p17 p17Var = this.d;
        if (p17Var != null) {
            return p17Var;
        }
        xpb.d("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            t17 t17Var = this.u;
            if (t17Var == null || t17Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<p17> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (p17 p17Var : unmodifiableList) {
                hashSet.add(p17Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    h17 h17Var = (h17) entry.getValue();
                    h17Var.h(0);
                    h17Var.d();
                    it.remove();
                }
            }
            for (p17 p17Var2 : unmodifiableList) {
                if (!hashMap.containsKey(p17Var2.c)) {
                    h17 e = p17Var2.c().e(p17Var2.b, this.d.b);
                    e.e();
                    hashMap.put(p17Var2.c, e);
                }
            }
        }
    }

    public final void h(e55 e55Var, p17 p17Var, h17 h17Var, int i, p17 p17Var2, ArrayList arrayList) {
        npd npdVar;
        n17 n17Var = this.g;
        if (n17Var != null) {
            n17Var.a();
            this.g = null;
        }
        n17 n17Var2 = new n17(e55Var, p17Var, h17Var, i, p17Var2, arrayList);
        this.g = n17Var2;
        if (n17Var2.b == 3 && (npdVar = this.f) != null) {
            p17 p17Var3 = this.d;
            p17 p17Var4 = (p17) n17Var2.g;
            npd.c.b("Prepare transfer from Route(%s) to Route(%s)", p17Var3, p17Var4);
            ?? obj = new Object();
            obj.c = new Object();
            gb1 gb1Var = new gb1(obj);
            fb1 fb1Var = gb1Var.b;
            obj.b = gb1Var;
            obj.a = ood.class;
            try {
                obj.a = Boolean.valueOf(npdVar.b.post(new ne1(npdVar, p17Var3, p17Var4, obj, (byte) 2)));
            } catch (Exception e) {
                fb1Var.l(e);
            }
            n17 n17Var3 = this.g;
            e55 e55Var2 = (e55) ((WeakReference) n17Var3.j).get();
            if (e55Var2 != null && e55Var2.g == n17Var3) {
                if (((gb1) n17Var3.k) == null) {
                    n17Var3.k = gb1Var;
                    m17 m17Var = new m17(n17Var3, (byte) 0);
                    b55 b55Var = e55Var2.a;
                    Objects.requireNonNull(b55Var);
                    fb1Var.b(m17Var, new ng2(b55Var, (byte) 2));
                    return;
                }
                xpb.d("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            n17Var3.a();
            return;
        }
        n17Var2.b();
    }

    public final void i(p17 p17Var, int i) {
        if (!this.j.contains(p17Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + p17Var);
        } else if (!p17Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + p17Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                i17 c = p17Var.c();
                rz6 rz6Var = this.r;
                if (c == rz6Var && this.d != p17Var) {
                    rz6Var.s(p17Var.b);
                    return;
                }
            }
            j(p17Var, i);
        }
    }

    public final void j(p17 p17Var, int i) {
        nr4 nr4Var;
        if (this.d == p17Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            g17 g17Var = this.y;
            if (g17Var != null) {
                g17Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (nr4Var = p17Var.a.e) != null && nr4Var.c) {
            g17 c = p17Var.c().c(p17Var.b);
            if (c != null) {
                Executor g = sd.g(this.h);
                av4 av4Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (av4Var != null) {
                            c.b = g;
                            c.c = av4Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                l07 l07Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new e17(c, av4Var, l07Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = p17Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + p17Var);
        }
        h17 d = p17Var.c().d(p17Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = p17Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new c58(null, p17Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, p17Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e55.k():void");
    }

    public final void l() {
        int i;
        p17 p17Var = this.d;
        if (p17Var != null) {
            int i2 = p17Var.p;
            tw4 tw4Var = this.n;
            tw4Var.a = i2;
            tw4Var.b = p17Var.q;
            int i3 = 0;
            if (p17Var.e() && !r17.g()) {
                i = 0;
            } else {
                i = p17Var.o;
            }
            tw4Var.c = i;
            tw4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                tw4Var.e = rz6.p(this.e);
            } else {
                tw4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                wo3 wo3Var = this.C;
                if (wo3Var != null) {
                    p17 p17Var2 = this.d;
                    p17 p17Var3 = this.v;
                    if (p17Var3 != null) {
                        if (p17Var2 != p17Var3 && p17Var2 != this.w) {
                            if (tw4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = tw4Var.b;
                            int i6 = tw4Var.a;
                            String str = (String) tw4Var.e;
                            x27 x27Var = (x27) wo3Var.b;
                            if (x27Var != null) {
                                z04 z04Var = (z04) wo3Var.c;
                                if (z04Var != null && i4 == 0 && i5 == 0) {
                                    z04Var.c = i6;
                                    twc.a(z04Var.b(), i6);
                                    return;
                                }
                                z04 z04Var2 = new z04(wo3Var, i4, i5, i6, str);
                                wo3Var.c = z04Var2;
                                ((k27) x27Var.b).a.setPlaybackToRemote(z04Var2.b());
                                return;
                            }
                            return;
                        }
                        wo3Var.o();
                        return;
                    }
                    xpb.d("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((d55) arrayList.get(0)).getClass();
            throw null;
        }
        wo3 wo3Var2 = this.C;
        if (wo3Var2 != null) {
            wo3Var2.o();
        }
    }

    public final void m(defpackage.o17 r20, defpackage.nr4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e55.m(o17, nr4):void");
    }

    public final int n(p17 p17Var, l07 l07Var) {
        int i = p17Var.i(l07Var);
        if (i != 0) {
            int i2 = i & 1;
            b55 b55Var = this.a;
            if (i2 != 0) {
                b55Var.b(259, p17Var);
            }
            if ((i & 2) != 0) {
                b55Var.b(260, p17Var);
            }
            if ((i & 4) != 0) {
                b55Var.b(261, p17Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        p17 p17Var = this.v;
        if (p17Var != null && !p17Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        p17 p17Var2 = this.v;
        bn8 bn8Var = this.s;
        ArrayList arrayList = this.j;
        if (p17Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                p17 p17Var3 = (p17) obj;
                if (p17Var3.c() == bn8Var && p17Var3.b.equals("DEFAULT_ROUTE") && p17Var3.f()) {
                    this.v = p17Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        p17 p17Var4 = this.w;
        if (p17Var4 != null && !p17Var4.f()) {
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
                p17 p17Var5 = (p17) obj2;
                if (p17Var5.c() == bn8Var && p17Var5.m("android.media.intent.category.LIVE_AUDIO") && !p17Var5.m("android.media.intent.category.LIVE_VIDEO") && p17Var5.f()) {
                    this.w = p17Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        p17 p17Var6 = this.d;
        if (p17Var6 != null && p17Var6.g) {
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
