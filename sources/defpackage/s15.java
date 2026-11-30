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
public final class s15 {
    public static final int F = 0;
    public mx6 A;
    public int B;
    public cn3 C;
    public wz6 D;
    public final zh4 E;
    public final kf3 c;
    public oy6 d;
    public gy6 e;
    public dld f;
    public my6 g;
    public final Context h;
    public final mu4 n;
    public final yj3 o;
    public final boolean p;
    public final boolean q;
    public rw6 r;
    public final ui8 s;
    public final jf2 t;
    public sy6 u;
    public oy6 v;
    public oy6 w;
    public oy6 x;
    public fy6 y;
    public mx6 z;
    public final p15 a = new p15(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    public s15(android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s15.<init>(android.content.Context):void");
    }

    public final void a(hy6 hy6Var, boolean z) {
        if (d(hy6Var) == null) {
            ny6 ny6Var = new ny6(hy6Var, z);
            this.l.add(ny6Var);
            this.a.b(513, ny6Var);
            m(ny6Var, (ip4) hy6Var.n);
            qy6.b();
            hy6Var.f = this.o;
            hy6Var.h(this.z);
        }
    }

    public final String b(ny6 ny6Var, String str) {
        String q;
        String flattenToShortString = ((ComponentName) ny6Var.d.b).flattenToShortString();
        boolean z = ny6Var.c;
        if (z) {
            q = str;
        } else {
            q = se4.q(flattenToShortString, ":", str);
        }
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((oy6) arrayList.get(i)).c.equals(q)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", b00.j("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = q + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            if (((oy6) arrayList.get(i3)).c.equals(str2)) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 < 0) {
                        hashMap.put(new w08(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new w08(flattenToShortString, str), q);
        return q;
    }

    public final oy6 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oy6 oy6Var = (oy6) obj;
            if (oy6Var != this.v && oy6Var.c() == this.s && oy6Var.m("android.media.intent.category.LIVE_AUDIO") && !oy6Var.m("android.media.intent.category.LIVE_VIDEO") && oy6Var.f()) {
                return oy6Var;
            }
        }
        return this.v;
    }

    public final ny6 d(hy6 hy6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ny6 ny6Var = (ny6) obj;
            if (ny6Var.a == hy6Var) {
                return ny6Var;
            }
        }
        return null;
    }

    public final oy6 e() {
        oy6 oy6Var = this.d;
        if (oy6Var != null) {
            return oy6Var;
        }
        llb.g("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (this.q) {
            sy6 sy6Var = this.u;
            if (sy6Var == null || sy6Var.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        if (this.d.e()) {
            List<oy6> unmodifiableList = DesugarCollections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            for (oy6 oy6Var : unmodifiableList) {
                hashSet.add(oy6Var.c);
            }
            HashMap hashMap = this.b;
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    gy6 gy6Var = (gy6) entry.getValue();
                    gy6Var.h(0);
                    gy6Var.d();
                    it.remove();
                }
            }
            for (oy6 oy6Var2 : unmodifiableList) {
                if (!hashMap.containsKey(oy6Var2.c)) {
                    gy6 e = oy6Var2.c().e(oy6Var2.b, this.d.b);
                    e.e();
                    hashMap.put(oy6Var2.c, e);
                }
            }
        }
    }

    public final void h(s15 s15Var, oy6 oy6Var, gy6 gy6Var, int i, oy6 oy6Var2, ArrayList arrayList) {
        dld dldVar;
        my6 my6Var = this.g;
        if (my6Var != null) {
            my6Var.e();
            this.g = null;
        }
        my6 my6Var2 = new my6(s15Var, oy6Var, gy6Var, i, oy6Var2, arrayList);
        this.g = my6Var2;
        if (my6Var2.b == 3 && (dldVar = this.f) != null) {
            oy6 oy6Var3 = this.d;
            oy6 oy6Var4 = (oy6) my6Var2.h;
            dld.c.b("Prepare transfer from Route(%s) to Route(%s)", oy6Var3, oy6Var4);
            ?? obj = new Object();
            obj.c = new Object();
            x91 x91Var = new x91(obj);
            w91 w91Var = x91Var.b;
            obj.b = x91Var;
            obj.a = ekd.class;
            try {
                obj.a = Boolean.valueOf(dldVar.b.post(new fd1(dldVar, oy6Var3, oy6Var4, obj, (byte) 1)));
            } catch (Exception e) {
                w91Var.l(e);
            }
            my6 my6Var3 = this.g;
            s15 s15Var2 = (s15) ((WeakReference) my6Var3.s).get();
            if (s15Var2 != null && s15Var2.g == my6Var3) {
                if (((x91) my6Var3.w) == null) {
                    my6Var3.w = x91Var;
                    ly6 ly6Var = new ly6(my6Var3, (byte) 0);
                    p15 p15Var = s15Var2.a;
                    Objects.requireNonNull(p15Var);
                    w91Var.b(ly6Var, new ze2(p15Var, (byte) 2));
                    return;
                }
                llb.g("future is already set");
                return;
            }
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            my6Var3.e();
            return;
        }
        my6Var2.j();
    }

    public final void i(oy6 oy6Var, int i) {
        if (!this.j.contains(oy6Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + oy6Var);
        } else if (!oy6Var.g) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + oy6Var);
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                hy6 c = oy6Var.c();
                rw6 rw6Var = this.r;
                if (c == rw6Var && this.d != oy6Var) {
                    rw6Var.s(oy6Var.b);
                    return;
                }
            }
            j(oy6Var, i);
        }
    }

    public final void j(oy6 oy6Var, int i) {
        ip4 ip4Var;
        if (this.d == oy6Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            fy6 fy6Var = this.y;
            if (fy6Var != null) {
                fy6Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (ip4Var = oy6Var.a.e) != null && ip4Var.c) {
            fy6 c = oy6Var.c().c(oy6Var.b);
            if (c != null) {
                Executor g = rr.g(this.h);
                zh4 zh4Var = this.E;
                synchronized (c.a) {
                    if (g != null) {
                        if (zh4Var != null) {
                            c.b = g;
                            c.c = zh4Var;
                            ArrayList arrayList = c.e;
                            if (arrayList != null && !arrayList.isEmpty()) {
                                kx6 kx6Var = c.d;
                                ArrayList arrayList2 = c.e;
                                c.d = null;
                                c.e = null;
                                c.b.execute(new dy6(c, zh4Var, kx6Var, arrayList2, (byte) 0));
                            }
                        } else {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                    } else {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                }
                this.x = oy6Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + oy6Var);
        }
        gy6 d = oy6Var.c().d(oy6Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d == null) {
            this.d = oy6Var;
            this.e = d;
            Message obtainMessage = this.a.obtainMessage(262, new w08(null, oy6Var));
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
            return;
        }
        h(this, oy6Var, d, i, null, null);
    }

    public final void k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s15.k():void");
    }

    public final void l() {
        int i;
        oy6 oy6Var = this.d;
        if (oy6Var != null) {
            int i2 = oy6Var.p;
            mu4 mu4Var = this.n;
            mu4Var.a = i2;
            mu4Var.b = oy6Var.q;
            int i3 = 0;
            if (oy6Var.e() && !qy6.g()) {
                i = 0;
            } else {
                i = oy6Var.o;
            }
            mu4Var.c = i;
            mu4Var.d = this.d.m;
            if (f() && this.d.c() == this.r) {
                mu4Var.e = rw6.p(this.e);
            } else {
                mu4Var.e = null;
            }
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                cn3 cn3Var = this.C;
                if (cn3Var != null) {
                    oy6 oy6Var2 = this.d;
                    oy6 oy6Var3 = this.v;
                    if (oy6Var3 != null) {
                        if (oy6Var2 != oy6Var3 && oy6Var2 != this.w) {
                            if (mu4Var.c == 1) {
                                i3 = 2;
                            }
                            int i4 = i3;
                            int i5 = mu4Var.b;
                            int i6 = mu4Var.a;
                            String str = (String) mu4Var.e;
                            wz6 wz6Var = (wz6) cn3Var.b;
                            if (wz6Var != null) {
                                az3 az3Var = (az3) cn3Var.c;
                                if (az3Var != null && i4 == 0 && i5 == 0) {
                                    az3Var.c = i6;
                                    msc.a(az3Var.b(), i6);
                                    return;
                                }
                                az3 az3Var2 = new az3(cn3Var, i4, i5, i6, str);
                                cn3Var.c = az3Var2;
                                ((jz6) wz6Var.b).a.setPlaybackToRemote(az3Var2.b());
                                return;
                            }
                            return;
                        }
                        cn3Var.o();
                        return;
                    }
                    llb.g("There is no default route.  The media router has not yet been fully initialized.");
                    return;
                }
                return;
            }
            ((r15) arrayList.get(0)).getClass();
            throw null;
        }
        cn3 cn3Var2 = this.C;
        if (cn3Var2 != null) {
            cn3Var2.o();
        }
    }

    public final void m(defpackage.ny6 r20, defpackage.ip4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s15.m(ny6, ip4):void");
    }

    public final int n(oy6 oy6Var, kx6 kx6Var) {
        int i = oy6Var.i(kx6Var);
        if (i != 0) {
            int i2 = i & 1;
            p15 p15Var = this.a;
            if (i2 != 0) {
                p15Var.b(259, oy6Var);
            }
            if ((i & 2) != 0) {
                p15Var.b(260, oy6Var);
            }
            if ((i & 4) != 0) {
                p15Var.b(261, oy6Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        oy6 oy6Var = this.v;
        if (oy6Var != null && !oy6Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        oy6 oy6Var2 = this.v;
        ui8 ui8Var = this.s;
        ArrayList arrayList = this.j;
        if (oy6Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                oy6 oy6Var3 = (oy6) obj;
                if (oy6Var3.c() == ui8Var && oy6Var3.b.equals("DEFAULT_ROUTE") && oy6Var3.f()) {
                    this.v = oy6Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        oy6 oy6Var4 = this.w;
        if (oy6Var4 != null && !oy6Var4.f()) {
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
                oy6 oy6Var5 = (oy6) obj2;
                if (oy6Var5.c() == ui8Var && oy6Var5.m("android.media.intent.category.LIVE_AUDIO") && !oy6Var5.m("android.media.intent.category.LIVE_VIDEO") && oy6Var5.f()) {
                    this.w = oy6Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        oy6 oy6Var6 = this.d;
        if (oy6Var6 != null && oy6Var6.g) {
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
