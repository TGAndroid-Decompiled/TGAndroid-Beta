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
public final class sd3 implements mu3 {
    public final Set E;
    public int F;
    public z84 G;
    public od3 H;
    public od3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public zo8 M;
    public volatile d1 N;
    public final UUID a;
    public final im4 b;
    public final tl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final vj2 n;
    public final ohf r;
    public final pv2 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public sd3(UUID uuid, tl4 tl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, ohf ohfVar) {
        uuid.getClass();
        a7f.e("Use C.CLEARKEY_UUID instead", !a71.c.equals(uuid));
        this.a = uuid;
        this.b = mv4.d;
        this.c = tl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = ohfVar;
        this.n = new vj2((byte) 20);
        this.s = new pv2(this);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(od3 od3Var) {
        od3Var.p();
        if (od3Var.p == 1) {
            fu3 g = od3Var.g();
            g.getClass();
            Throwable cause = g.getCause();
            if ((cause instanceof ResourceBusyException) || kue.c(cause)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ArrayList h(eu3 eu3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(eu3Var.d);
        for (int i = 0; i < eu3Var.d; i++) {
            du3 du3Var = eu3Var.a[i];
            if ((du3Var.a(uuid) || (a71.d.equals(uuid) && du3Var.a(a71.c))) && (du3Var.e != null || z)) {
                arrayList.add(du3Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void a() {
        z84 iufVar;
        j(true);
        int i = this.F;
        this.F = i + 1;
        if (i == 0) {
            int i2 = 0;
            if (this.G == null) {
                UUID uuid = this.a;
                this.b.getClass();
                try {
                    try {
                        try {
                            iufVar = new mv4(uuid);
                        } catch (Exception e) {
                            throw new Exception(e);
                        }
                    } catch (UnsupportedSchemeException e2) {
                        throw new Exception(e2);
                    }
                } catch (fkc unused) {
                    zpd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    iufVar = new iuf((byte) 18);
                }
                this.G = iufVar;
                iufVar.k(new pd3(this, (byte) 0));
            } else if (this.w == -9223372036854775807L) {
            } else {
                while (true) {
                    ArrayList arrayList = this.x;
                    if (i2 < arrayList.size()) {
                        ((od3) arrayList.get(i2)).d(null);
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final defpackage.gu3 b(android.os.Looper r7, defpackage.ju3 r8, defpackage.fs4 r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd3.b(android.os.Looper, ju3, fs4, boolean):gu3");
    }

    @Override
    public final gu3 c(ju3 ju3Var, fs4 fs4Var) {
        boolean z = false;
        j(false);
        if (this.F > 0) {
            z = true;
        }
        a7f.p(z);
        this.J.getClass();
        return b(this.J, ju3Var, fs4Var, true);
    }

    @Override
    public final lu3 e(ju3 ju3Var, fs4 fs4Var) {
        boolean z;
        if (this.F > 0) {
            z = true;
        } else {
            z = false;
        }
        a7f.p(z);
        this.J.getClass();
        rd3 rd3Var = new rd3(this, ju3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new ty2(rd3Var, fs4Var, (byte) 24));
        return rd3Var;
    }

    public final od3 f(List list, boolean z, ju3 ju3Var) {
        this.G.getClass();
        z84 z84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        zo8 zo8Var = this.M;
        zo8Var.getClass();
        od3 od3Var = new od3(this.a, z84Var, this.n, this.s, list, this.h | z, z, bArr, this.d, this.c, looper, this.r, zo8Var);
        od3Var.d(ju3Var);
        if (this.w != -9223372036854775807L) {
            od3Var.d(null);
        }
        return od3Var;
    }

    public final od3 g(List list, boolean z, ju3 ju3Var, boolean z2) {
        od3 f = f(list, z, ju3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            ujc n = iv5.q(set).n();
            while (n.hasNext()) {
                ((gu3) n.next()).c(null);
            }
            f.c(ju3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, ju3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                ujc n2 = iv5.q(set2).n();
                while (n2.hasNext()) {
                    ((rd3) n2.next()).release();
                }
                if (!set.isEmpty()) {
                    ujc n3 = iv5.q(set).n();
                    while (n3.hasNext()) {
                        ((gu3) n3.next()).c(null);
                    }
                }
                f.c(ju3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, ju3Var);
            }
        }
        return f;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            z84 z84Var = this.G;
            z84Var.getClass();
            z84Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            zpd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            zpd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override
    public final void n(Looper looper, zo8 zo8Var) {
        boolean z;
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                if (looper2 == looper) {
                    z = true;
                } else {
                    z = false;
                }
                a7f.p(z);
                this.K.getClass();
            }
        }
        this.M = zo8Var;
    }

    @Override
    public final int o(fs4 fs4Var) {
        j(false);
        z84 z84Var = this.G;
        z84Var.getClass();
        int v = z84Var.v();
        eu3 eu3Var = fs4Var.x;
        if (eu3Var == null) {
            int h = qm7.h(fs4Var.t);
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
        } else if (this.L == null) {
            UUID uuid = this.a;
            if (h(eu3Var, uuid, true).isEmpty()) {
                if (eu3Var.d == 1 && eu3Var.a[0].a(a71.c)) {
                    zpd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = eu3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return v;
    }

    @Override
    public final void release() {
        j(true);
        int i = this.F - 1;
        this.F = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((od3) arrayList.get(i2)).c(null);
            }
        }
        ujc n = iv5.q(this.y).n();
        while (n.hasNext()) {
            ((rd3) n.next()).release();
        }
        i();
    }
}
