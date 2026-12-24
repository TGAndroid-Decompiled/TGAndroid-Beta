package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
public final class de3 implements sh6 {
    public static final tc3 N = new tc3((byte) 14);
    public lv5 E;
    public lv5 F;
    public lv5 G;
    public lv5 H;
    public Uri I;
    public co5 J;
    public Uri K;
    public boolean L;
    public final mnd a;
    public final ko5 b;
    public final klf c;
    public kq f;
    public b57 h;
    public Handler n;
    public do5 r;
    public bd3 s;
    public go5 w;
    public p88 x;
    public rn5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public de3(mnd mndVar, klf klfVar, ko5 ko5Var) {
        this.a = mndVar;
        this.b = ko5Var;
        this.c = klfVar;
    }

    @Override
    public final th6 K(vh6 vh6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        r88 r88Var = (r88) vh6Var;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        byte b = r88Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof p88) || (th instanceof FileNotFoundException) || (th instanceof hp5) || (th instanceof xh6) || ((th instanceof aa3) && ((aa3) th).a == 2008)) {
                    break;
                }
                th = th.getCause();
            } else {
                min = Math.min((i - 1) * 1000, 5000);
                break;
            }
        }
        min = -9223372036854775807L;
        if (min != -9223372036854775807L) {
            z = false;
        }
        this.f.t(qh6Var, b, iOException, z);
        if (z) {
            return b57.E;
        }
        return new th6(0, min);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            no5 no5Var = (no5) list.get(i);
            ce3 ce3Var = new ce3(this, no5Var, z);
            xmc n = xv5.q(no5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), ce3Var);
            }
        }
    }

    public final co5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        ce3 ce3Var = (ce3) hashMap.get(uri);
        if (ce3Var == null) {
            return null;
        }
        co5 b = ce3Var.b(uri);
        if (b != null && z) {
            i(uri, false);
            ce3 ce3Var2 = (ce3) hashMap.get(uri);
            ce3Var2.getClass();
            HashMap hashMap2 = ce3Var2.b;
            uaf.p(hashMap2.containsKey(uri));
            be3 be3Var = (be3) hashMap2.get(uri);
            be3Var.getClass();
            if (!be3Var.x) {
                uaf.p(hashMap2.containsKey(uri));
                be3 be3Var2 = (be3) hashMap2.get(uri);
                be3Var2.getClass();
                be3Var2.x = true;
                co5 b2 = ce3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    ce3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final lv5 c(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return this.H;
                }
                return this.G;
            }
            return this.F;
        }
        return this.E;
    }

    @Override
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        r88 r88Var = (r88) vh6Var;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        udb udbVar = r88Var.d;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.c.getClass();
        this.f.p(qh6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final Uri e(Uri uri) {
        yn5 yn5Var;
        co5 co5Var = this.J;
        if (co5Var != null && co5Var.v.e && (yn5Var = (yn5) co5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(yn5Var.b));
            int i = yn5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean f(long j, Uri uri) {
        ce3 ce3Var = (ce3) this.d.get(uri);
        if (ce3Var != null) {
            return ce3Var.c(j, uri);
        }
        return false;
    }

    public final boolean g(no5 no5Var, long j) {
        boolean z;
        ce3 ce3Var = (ce3) this.d.get(no5Var.b());
        if (ce3Var == null) {
            return false;
        }
        Iterator it = ce3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((be3) it.next()).r) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    public final boolean h(Uri uri) {
        byte b;
        ce3 ce3Var = (ce3) this.d.get(uri);
        if (ce3Var != null) {
            HashMap hashMap = ce3Var.b;
            uaf.p(hashMap.containsKey(uri));
            be3 be3Var = (be3) hashMap.get(uri);
            be3Var.getClass();
            if (be3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, spc.i0(be3Var.e.u));
                co5 co5Var = be3Var.e;
                if (co5Var.o || (b = co5Var.d) == 2 || b == 1 || be3Var.f + max > elapsedRealtime) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void i(Uri uri, boolean z) {
        boolean z2;
        if (!uri.equals(this.I)) {
            HashMap hashMap = this.d;
            ce3 ce3Var = (ce3) hashMap.get(uri);
            boolean z3 = false;
            if (ce3Var != null) {
                z2 = ce3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                co5 co5Var = this.J;
                if (co5Var == null || !co5Var.o) {
                    ce3 ce3Var2 = (ce3) hashMap.get(uri);
                    ce3Var2.getClass();
                    co5 b = ce3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        ce3Var2.d(uri, e(uri));
                        this.K = uri;
                        return;
                    }
                    this.I = uri;
                    if (z3) {
                        this.J = b;
                        this.r.v(b);
                        return;
                    }
                    ce3Var2.d(uri, e(uri));
                }
            }
        }
    }

    public final void j(Uri uri) {
        ce3 ce3Var = (ce3) this.d.get(uri);
        if (ce3Var != null) {
            HashMap hashMap = ce3Var.b;
            uaf.p(hashMap.containsKey(uri));
            be3 be3Var = (be3) hashMap.get(uri);
            be3Var.getClass();
            be3Var.c.f();
            IOException iOException = be3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void m(vh6 vh6Var, long j, long j2) {
        go5 go5Var;
        r88 r88Var = (r88) vh6Var;
        ho5 ho5Var = (ho5) r88Var.f;
        boolean z = ho5Var instanceof co5;
        if (z) {
            String str = ho5Var.a;
            go5 go5Var2 = go5.o;
            Uri parse = Uri.parse(str);
            hs4 hs4Var = new hs4();
            hs4Var.a = "0";
            hs4Var.r = yn7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new fo5(parse, new is4(hs4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            go5Var = new go5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            go5Var = (go5) ho5Var;
        }
        this.w = go5Var;
        mh8 mh8Var = new mh8(go5Var);
        try {
            mh8Var.d();
            this.E = (lv5) mh8Var.f;
            this.F = mh8Var.c(1);
            this.G = mh8Var.c(2);
            this.H = mh8Var.c(3);
            fn4 fn4Var = this.w.n;
            if (fn4Var != null) {
                mnd mndVar = this.a;
                zd3 zd3Var = new zd3(this);
                bd3 bd3Var = this.s;
                bd3Var.getClass();
                rn5 rn5Var = new rn5(mndVar, this, zd3Var, bd3Var);
                this.y = rn5Var;
                Uri uri = (Uri) fn4Var.b;
                String str2 = (String) fn4Var.c;
                kq kqVar = this.f;
                if (str2 != null) {
                    uaf.p(rn5Var.h.contains(str2));
                    rn5Var.l = str2;
                }
                rn5Var.k = true;
                rn5Var.c(-9223372036854775807L);
                deb debVar = rn5Var.a;
                en4 en4Var = new en4(rn5Var, (byte) 7);
                debVar.d = uri;
                debVar.e = en4Var;
                debVar.f = kqVar;
                debVar.h = new ktb(new Handler(spc.z(), null));
                debVar.i = new b57("SteeringManifestTracker");
                debVar.j = true;
                debVar.b();
            }
            this.I = ((no5) this.E.get(0)).b();
            this.e.add(new ae3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
            udb udbVar = r88Var.d;
            ph6Var.d = udbVar.c;
            ph6Var.e = udbVar.d;
            ph6Var.f = j2;
            ph6Var.g = udbVar.b;
            qh6 qh6Var = new qh6(ph6Var);
            ce3 ce3Var = (ce3) this.d.get(this.I);
            ce3Var.getClass();
            if (z) {
                Uri uri2 = r88Var.d.c;
                HashMap hashMap = ce3Var.b;
                uaf.p(hashMap.containsKey(uri2));
                be3 be3Var = (be3) hashMap.get(uri2);
                be3Var.getClass();
                be3Var.e((co5) ho5Var, qh6Var);
            } else {
                ce3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.q(qh6Var, 4);
        } catch (p88 e) {
            this.x = e;
        }
    }

    @Override
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        r88 r88Var = (r88) vh6Var;
        ph6 ph6Var = new ph6(r88Var.a, r88Var.b, j);
        if (i != 0) {
            udb udbVar = r88Var.d;
            ph6Var.d = udbVar.c;
            ph6Var.e = udbVar.d;
            ph6Var.f = j2;
            ph6Var.g = udbVar.b;
        }
        this.f.v(new qh6(ph6Var), r88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }
}
