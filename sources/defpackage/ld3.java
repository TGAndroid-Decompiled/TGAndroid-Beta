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
public final class ld3 implements ke6 {
    public static final cc3 N = new cc3((byte) 14);
    public is5 E;
    public is5 F;
    public is5 G;
    public is5 H;
    public Uri I;
    public zk5 J;
    public Uri K;
    public boolean L;
    public final uu2 a;
    public final hl5 b;
    public final qdf c;
    public wp f;
    public n17 h;
    public Handler n;
    public al5 r;
    public kc3 s;
    public dl5 w;
    public f38 x;
    public ok5 y;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long M = -9223372036854775807L;

    public ld3(uu2 uu2Var, qdf qdfVar, hl5 hl5Var) {
        this.a = uu2Var;
        this.b = hl5Var;
        this.c = qdfVar;
    }

    @Override
    public final void R0(ne6 ne6Var, long j, long j2, int i) {
        h38 h38Var = (h38) ne6Var;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        if (i != 0) {
            t7b t7bVar = h38Var.d;
            he6Var.d = t7bVar.c;
            he6Var.e = t7bVar.d;
            he6Var.f = j2;
            he6Var.g = t7bVar.b;
        }
        this.f.v(new ie6(he6Var), h38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            kl5 kl5Var = (kl5) list.get(i);
            kd3 kd3Var = new kd3(this, kl5Var, z);
            ufc n = us5.q(kl5Var.b.values()).n();
            while (n.hasNext()) {
                this.d.put((Uri) n.next(), kd3Var);
            }
        }
    }

    public final zk5 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        kd3 kd3Var = (kd3) hashMap.get(uri);
        if (kd3Var == null) {
            return null;
        }
        zk5 b = kd3Var.b(uri);
        if (b != null && z) {
            h(uri, false);
            kd3 kd3Var2 = (kd3) hashMap.get(uri);
            kd3Var2.getClass();
            HashMap hashMap2 = kd3Var2.b;
            v2f.p(hashMap2.containsKey(uri));
            jd3 jd3Var = (jd3) hashMap2.get(uri);
            jd3Var.getClass();
            if (!jd3Var.x) {
                v2f.p(hashMap2.containsKey(uri));
                jd3 jd3Var2 = (jd3) hashMap2.get(uri);
                jd3Var2.getClass();
                jd3Var2.x = true;
                zk5 b2 = kd3Var2.b(uri);
                if (b2 != null && !b2.o) {
                    kd3Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final is5 c(int i) {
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
    public final le6 c2(ne6 ne6Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        long min;
        h38 h38Var = (h38) ne6Var;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        byte b = h38Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            z = true;
            if (th != null) {
                if ((th instanceof f38) || (th instanceof FileNotFoundException) || (th instanceof em5) || (th instanceof pe6) || ((th instanceof j93) && ((j93) th).a == 2008)) {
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
        this.f.s(ie6Var, b, iOException, z);
        if (z) {
            return n17.E;
        }
        return new le6(0, min);
    }

    public final Uri d(Uri uri) {
        vk5 vk5Var;
        zk5 zk5Var = this.J;
        if (zk5Var != null && zk5Var.v.e && (vk5Var = (vk5) zk5Var.t.get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(vk5Var.b));
            int i = vk5Var.c;
            if (i != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
            }
            return buildUpon.build();
        }
        return uri;
    }

    public final boolean e(long j, Uri uri) {
        kd3 kd3Var = (kd3) this.d.get(uri);
        if (kd3Var != null) {
            return kd3Var.c(j, uri);
        }
        return false;
    }

    public final boolean f(kl5 kl5Var, long j) {
        boolean z;
        kd3 kd3Var = (kd3) this.d.get(kl5Var.b());
        if (kd3Var == null) {
            return false;
        }
        Iterator it = kd3Var.b.values().iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            if (j <= ((jd3) it.next()).r) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        return z2;
    }

    @Override
    public final void f0(ne6 ne6Var, long j, long j2) {
        dl5 dl5Var;
        h38 h38Var = (h38) ne6Var;
        el5 el5Var = (el5) h38Var.f;
        boolean z = el5Var instanceof zk5;
        if (z) {
            String str = el5Var.a;
            dl5 dl5Var2 = dl5.o;
            Uri parse = Uri.parse(str);
            br4 br4Var = new br4();
            br4Var.a = "0";
            br4Var.r = ik7.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new cl5(parse, new cr4(br4Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            dl5Var = new dl5("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            dl5Var = (dl5) el5Var;
        }
        this.w = dl5Var;
        ec8 ec8Var = new ec8(dl5Var);
        try {
            ec8Var.d();
            this.E = (is5) ec8Var.f;
            this.F = ec8Var.c(1);
            this.G = ec8Var.c(2);
            this.H = ec8Var.c(3);
            dm4 dm4Var = this.w.n;
            if (dm4Var != null) {
                uu2 uu2Var = this.a;
                hf9 hf9Var = new hf9(this, (byte) 25);
                kc3 kc3Var = this.s;
                kc3Var.getClass();
                ok5 ok5Var = new ok5(uu2Var, this, hf9Var, kc3Var);
                this.y = ok5Var;
                Uri uri = (Uri) dm4Var.b;
                String str2 = (String) dm4Var.c;
                wp wpVar = this.f;
                if (str2 != null) {
                    v2f.p(ok5Var.h.contains(str2));
                    ok5Var.l = str2;
                }
                ok5Var.k = true;
                ok5Var.c(-9223372036854775807L);
                d8b d8bVar = ok5Var.a;
                nz3 nz3Var = new nz3(ok5Var, (byte) 11);
                d8bVar.d = uri;
                d8bVar.e = nz3Var;
                d8bVar.f = wpVar;
                d8bVar.h = new smb(new Handler(gic.z(), null));
                d8bVar.i = new n17("SteeringManifestTracker");
                d8bVar.j = true;
                d8bVar.b();
            }
            this.I = ((kl5) this.E.get(0)).b();
            this.e.add(new id3(this));
            a(this.E, true);
            a(this.F, false);
            a(this.G, false);
            a(this.H, false);
            he6 he6Var = new he6(h38Var.a, h38Var.b, j);
            t7b t7bVar = h38Var.d;
            he6Var.d = t7bVar.c;
            he6Var.e = t7bVar.d;
            he6Var.f = j2;
            he6Var.g = t7bVar.b;
            ie6 ie6Var = new ie6(he6Var);
            kd3 kd3Var = (kd3) this.d.get(this.I);
            kd3Var.getClass();
            if (z) {
                Uri uri2 = h38Var.d.c;
                HashMap hashMap = kd3Var.b;
                v2f.p(hashMap.containsKey(uri2));
                jd3 jd3Var = (jd3) hashMap.get(uri2);
                jd3Var.getClass();
                jd3Var.d((zk5) el5Var, ie6Var);
            } else {
                kd3Var.e(this.I, false);
            }
            this.c.getClass();
            this.f.p(ie6Var, 4);
        } catch (f38 e) {
            this.x = e;
        }
    }

    public final boolean g(Uri uri) {
        byte b;
        kd3 kd3Var = (kd3) this.d.get(uri);
        if (kd3Var != null) {
            HashMap hashMap = kd3Var.b;
            v2f.p(hashMap.containsKey(uri));
            jd3 jd3Var = (jd3) hashMap.get(uri);
            jd3Var.getClass();
            if (jd3Var.e != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long max = Math.max(30000L, gic.i0(jd3Var.e.u));
                zk5 zk5Var = jd3Var.e;
                if (zk5Var.o || (b = zk5Var.d) == 2 || b == 1 || jd3Var.f + max > elapsedRealtime) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void h(Uri uri, boolean z) {
        boolean z2;
        if (!uri.equals(this.I)) {
            HashMap hashMap = this.d;
            kd3 kd3Var = (kd3) hashMap.get(uri);
            boolean z3 = false;
            if (kd3Var != null) {
                z2 = kd3Var.c;
            } else {
                z2 = false;
            }
            if (z2) {
                zk5 zk5Var = this.J;
                if (zk5Var == null || !zk5Var.o) {
                    kd3 kd3Var2 = (kd3) hashMap.get(uri);
                    kd3Var2.getClass();
                    zk5 b = kd3Var2.b(uri);
                    if (b != null && b.o) {
                        z3 = true;
                    }
                    if (!z3 && z) {
                        kd3Var2.d(uri, d(uri));
                        this.K = uri;
                        return;
                    }
                    this.I = uri;
                    if (z3) {
                        this.J = b;
                        this.r.v(b);
                        return;
                    }
                    kd3Var2.d(uri, d(uri));
                }
            }
        }
    }

    public final void i(Uri uri) {
        kd3 kd3Var = (kd3) this.d.get(uri);
        if (kd3Var != null) {
            HashMap hashMap = kd3Var.b;
            v2f.p(hashMap.containsKey(uri));
            jd3 jd3Var = (jd3) hashMap.get(uri);
            jd3Var.getClass();
            jd3Var.c.g();
            IOException iOException = jd3Var.w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override
    public final void w(ne6 ne6Var, long j, long j2, boolean z) {
        h38 h38Var = (h38) ne6Var;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        this.c.getClass();
        this.f.o(ie6Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
