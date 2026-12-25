package defpackage;

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
public final class jg3 implements jy3 {
    public final Set H;
    public int I;
    public gd4 J;
    public fg3 K;
    public fg3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public jw8 P;
    public volatile c1 Q;
    public final UUID a;
    public final hr4 b;
    public final tq4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final la7 n;
    public final jxe r;
    public final wvd s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public jg3(UUID uuid, tq4 tq4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, jxe jxeVar) {
        uuid.getClass();
        tjf.e("Use C.CLEARKEY_UUID instead", !p81.c.equals(uuid));
        this.a = uuid;
        this.b = v05.d;
        this.c = tq4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = jxeVar;
        this.n = new la7((byte) 21);
        this.s = new wvd(this, (byte) 26);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean b(fg3 fg3Var) {
        fg3Var.p();
        if (fg3Var.p == 1) {
            cy3 g = fg3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || z6f.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList f(by3 by3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(by3Var.d);
        for (int i = 0; i < by3Var.d; i++) {
            ay3 ay3Var = by3Var.a[i];
            if ((ay3Var.a(uuid) || (p81.d.equals(uuid) && ay3Var.a(p81.c))) && (ay3Var.e != null || z)) {
                arrayList.add(ay3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final int D0(gx4 gx4Var) {
        j(false);
        gd4 gd4Var = this.J;
        gd4Var.getClass();
        int B = gd4Var.B();
        by3 by3Var = gx4Var.x;
        if (by3Var == null) {
            int h = lt7.h(gx4Var.t);
            int i = 0;
            while (true) {
                int[] iArr = this.f;
                if (i < iArr.length) {
                    if (iArr[i] == h) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                return 0;
            }
        } else if (this.O == null) {
            UUID uuid = this.a;
            if (f(by3Var, uuid, true).isEmpty()) {
                if (by3Var.d == 1 && by3Var.a[0].a(p81.c)) {
                    b2e.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = by3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return B;
    }

    public final defpackage.dy3 a(android.os.Looper r7, defpackage.gy3 r8, defpackage.gx4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg3.a(android.os.Looper, gy3, gx4, boolean):dy3");
    }

    public final fg3 c(List list, boolean z, gy3 gy3Var) {
        this.J.getClass();
        gd4 gd4Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        jw8 jw8Var = this.P;
        jw8Var.getClass();
        fg3 fg3Var = new fg3(this.a, gd4Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, jw8Var);
        fg3Var.d(gy3Var);
        if (this.w != -9223372036854775807L) {
            fg3Var.d(null);
        }
        return fg3Var;
    }

    @Override
    public final void d() {
        gd4 twfVar;
        j(true);
        int i = this.I;
        this.I = i + 1;
        if (i == 0) {
            if (this.J == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        twfVar = new v05(uuid);
                    } catch (huc unused) {
                        b2e.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                        twfVar = new twf((byte) 19);
                    }
                    this.J = twfVar;
                    twfVar.e(new bw6(this));
                } catch (UnsupportedSchemeException e) {
                    throw new Exception(e);
                } catch (Exception e2) {
                    throw new Exception(e2);
                }
            } else if (this.w != -9223372036854775807L) {
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.x;
                    if (i2 < arrayList.size()) {
                        ((fg3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final fg3 e(List list, boolean z, gy3 gy3Var, boolean z2) {
        fg3 c = c(list, z, gy3Var);
        boolean b = b(c);
        int i = this.w;
        Set set = this.H;
        if (b && !set.isEmpty()) {
            wtc n = j16.q(set).n();
            while (n.hasNext()) {
                ((dy3) n.next()).c(null);
            }
            c.c(gy3Var);
            if (i != -9223372036854775807L) {
                c.c(null);
            }
            c = c(list, z, gy3Var);
        }
        if (b(c) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                wtc n2 = j16.q(set2).n();
                while (n2.hasNext()) {
                    ((ig3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    wtc n3 = j16.q(set).n();
                    while (n3.hasNext()) {
                        ((dy3) n3.next()).c(null);
                    }
                }
                c.c(gy3Var);
                if (i != -9223372036854775807L) {
                    c.c(null);
                }
                return c(list, z, gy3Var);
            }
        }
        return c;
    }

    @Override
    public final dy3 g(gy3 gy3Var, gx4 gx4Var) {
        boolean z = false;
        j(false);
        if (this.I > 0) {
            z = true;
        }
        tjf.q(z);
        this.M.getClass();
        return a(this.M, gy3Var, gx4Var, true);
    }

    @Override
    public final void g0(Looper looper, jw8 jw8Var) {
        boolean z;
        synchronized (this) {
            Looper looper2 = this.M;
            if (looper2 == null) {
                this.M = looper;
                this.N = new Handler(looper);
            } else {
                if (looper2 == looper) {
                    z = true;
                } else {
                    z = false;
                }
                tjf.q(z);
                this.N.getClass();
            }
        }
        this.P = jw8Var;
    }

    @Override
    public final iy3 h(gy3 gy3Var, gx4 gx4Var) {
        boolean z;
        if (this.I > 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        this.M.getClass();
        ig3 ig3Var = new ig3(this, gy3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new yz2(ig3Var, gx4Var, (byte) 26));
        return ig3Var;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            gd4 gd4Var = this.J;
            gd4Var.getClass();
            gd4Var.release();
            this.J = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            b2e.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            b2e.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
        }
    }

    @Override
    public final void release() {
        j(true);
        int i = this.I - 1;
        this.I = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((fg3) arrayList.get(i2)).c(null);
            }
        }
        wtc n = j16.q(this.y).n();
        while (n.hasNext()) {
            ((ig3) n.next()).release();
        }
        i();
    }
}
