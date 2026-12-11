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
public final class ud3 implements fg6 {
    public static final kc3 N = new kc3((byte) 14);
    public bu5 E;
    public bu5 F;
    public bu5 G;
    public bu5 H;
    public Uri I;
    public rm5 J;
    public Uri K;
    public boolean L;
    public final a55 a;
    public final zm5 b;
    public final wff c;
    public jq f;
    public x27 h;
    public Handler n;
    public sm5 r;
    public sc3 s;
    public vm5 w;
    public r58 x;
    public gm5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public ud3(a55 a55Var, wff wffVar, zm5 zm5Var) {
        this.a = a55Var;
        this.b = zm5Var;
        this.c = wffVar;
    }

    @Override
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
        t58 t58Var = (t58) ig6Var;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        if (i != 0) {
            hab habVar = t58Var.d;
            cg6Var.d = habVar.c;
            cg6Var.e = habVar.d;
            cg6Var.f = j2;
            cg6Var.g = habVar.b;
        }
        this.f.u(new dg6(cg6Var), t58Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            cn5 cn5Var = (cn5) list.get(i);
            td3 td3Var = new td3(this, cn5Var, z);
            bic n = nu5.q(cn5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), td3Var);
            }
        }
    }

    public final rm5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        td3 td3Var = (td3) hashMap.get(uri);
        if (td3Var == null) {
            return null;
        }
        rm5 b = td3Var.b(uri);
        if (b != null && z) {
            i(uri, false);
            td3 td3Var2 = (td3) hashMap.get(uri);
            td3Var2.getClass();
            HashMap hashMap2 = td3Var2.b;
            g5f.p(hashMap2.containsKey(uri));
            sd3 sd3Var = (sd3) hashMap2.get(uri);
            sd3Var.getClass();
            if (!sd3Var.x) {
                g5f.p(hashMap2.containsKey(uri));
                sd3 sd3Var2 = (sd3) hashMap2.get(uri);
                sd3Var2.getClass();
                sd3Var2.x = true;
                rm5 b2 = td3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    td3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final bu5 c(int i) {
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
    public final gg6 c2(ig6 ig6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        t58 t58Var = (t58) ig6Var;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        byte b = t58Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof r58) || (th instanceof FileNotFoundException) || (th instanceof wn5) || (th instanceof kg6) || ((th instanceof r93) && ((r93) th).a == 2008)) {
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
        this.f.s(dg6Var, b, iOException, z);
        if (z) {
            return x27.E;
        }
        return new gg6(0, min);
    }

    public final Uri d(Uri uri) {
        nm5 nm5Var;
        rm5 rm5Var = this.J;
        if (rm5Var != null && rm5Var.v.e && (nm5Var = (nm5) rm5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(nm5Var.b));
            int i = nm5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        td3 td3Var = (td3) this.d.get(uri);
        if (td3Var != null) {
            return td3Var.c(j, uri);
        }
        return false;
    }

    @Override
    public final void e0(ig6 ig6Var, long j, long j2) {
        vm5 vm5Var;
        t58 t58Var = (t58) ig6Var;
        wm5 wm5Var = (wm5) t58Var.f;
        boolean z = wm5Var instanceof rm5;
        if (z) {
            String str = wm5Var.a;
            vm5 vm5Var2 = vm5.o;
            Uri parse = Uri.parse(str);
            rr4 rr4Var = new rr4();
            rr4Var.a = "0";
            rr4Var.r = tl7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new um5(parse, new sr4(rr4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            vm5Var = new vm5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            vm5Var = (vm5) wm5Var;
        }
        this.w = vm5Var;
        qe8 qe8Var = new qe8(vm5Var);
        try {
            qe8Var.d();
            this.E = (bu5) qe8Var.f;
            this.F = qe8Var.c(1);
            this.G = qe8Var.c(2);
            this.H = qe8Var.c(3);
            bq4 bq4Var = this.w.n;
            if (bq4Var != null) {
                a55 a55Var = this.a;
                no6 no6Var = new no6(this);
                sc3 sc3Var = this.s;
                sc3Var.getClass();
                gm5 gm5Var = new gm5(a55Var, this, no6Var, sc3Var);
                this.y = gm5Var;
                Uri uri = (Uri) bq4Var.b;
                String str2 = (String) bq4Var.c;
                jq jqVar = this.f;
                if (str2 != null) {
                    g5f.p(gm5Var.h.contains(str2));
                    gm5Var.l = str2;
                }
                gm5Var.k = true;
                gm5Var.c(-9223372036854775807L);
                rab rabVar = gm5Var.a;
                w64 w64Var = new w64(gm5Var, (byte) 11);
                rabVar.d = uri;
                rabVar.e = w64Var;
                rabVar.f = jqVar;
                rabVar.h = new gpb(new Handler(nkc.z(), null));
                rabVar.i = new x27("SteeringManifestTracker");
                rabVar.j = true;
                rabVar.b();
            }
            this.I = ((cn5) this.E.get(0)).b();
            this.e.add(new rd3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
            hab habVar = t58Var.d;
            cg6Var.d = habVar.c;
            cg6Var.e = habVar.d;
            cg6Var.f = j2;
            cg6Var.g = habVar.b;
            dg6 dg6Var = new dg6(cg6Var);
            td3 td3Var = (td3) this.d.get(this.I);
            td3Var.getClass();
            if (z) {
                Uri uri2 = t58Var.d.c;
                HashMap hashMap = td3Var.b;
                g5f.p(hashMap.containsKey(uri2));
                sd3 sd3Var = (sd3) hashMap.get(uri2);
                sd3Var.getClass();
                sd3Var.d((rm5) wm5Var, dg6Var);
            } else {
                td3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(dg6Var, 4);
        } catch (r58 e) {
            this.x = e;
        }
    }

    public final boolean f(cn5 cn5Var, long j) {
        boolean z;
        td3 td3Var = (td3) this.d.get(cn5Var.b());
        if (td3Var == null) {
            return false;
        }
        Iterator it = td3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((sd3) it.next()).r) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    public final boolean g(Uri uri) {
        byte b;
        td3 td3Var = (td3) this.d.get(uri);
        if (td3Var != null) {
            HashMap hashMap = td3Var.b;
            g5f.p(hashMap.containsKey(uri));
            sd3 sd3Var = (sd3) hashMap.get(uri);
            sd3Var.getClass();
            if (sd3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, nkc.i0(sd3Var.e.u));
                rm5 rm5Var = sd3Var.e;
                if (rm5Var.o || (b = rm5Var.d) == 2 || b == 1 || sd3Var.f + max > elapsedRealtime) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        t58 t58Var = (t58) ig6Var;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        this.c.getClass();
        this.f.o(dg6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void i(Uri uri, boolean z) {
        boolean z2;
        if (!uri.equals(this.I)) {
            HashMap hashMap = this.d;
            td3 td3Var = (td3) hashMap.get(uri);
            boolean z3 = false;
            if (td3Var != null) {
                z2 = td3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                rm5 rm5Var = this.J;
                if (rm5Var == null || !rm5Var.o) {
                    td3 td3Var2 = (td3) hashMap.get(uri);
                    td3Var2.getClass();
                    rm5 b = td3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        td3Var2.d(uri, d(uri));
                        this.K = uri;
                        return;
                    }
                    this.I = uri;
                    if (z3) {
                        this.J = b;
                        this.r.v(b);
                        return;
                    }
                    td3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void j(Uri uri) {
        td3 td3Var = (td3) this.d.get(uri);
        if (td3Var != null) {
            HashMap hashMap = td3Var.b;
            g5f.p(hashMap.containsKey(uri));
            sd3 sd3Var = (sd3) hashMap.get(uri);
            sd3Var.getClass();
            sd3Var.c.f();
            IOException iOException = sd3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }
}
