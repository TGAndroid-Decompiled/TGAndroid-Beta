package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
public final class j80 implements cv6, xw4, c37 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public j80(android.content.Context r23, defpackage.ds8 r24, final defpackage.i80 r25, boolean r26, int r27, defpackage.cyb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j80.<init>(android.content.Context, ds8, i80, boolean, int, cyb):void");
    }

    @Override
    public final void a(int i, pia piaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = piaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        x37 x37Var = ((x47) this.e).p;
        String str = piaVar.b;
        x37Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((n37) x37Var.b).a.sendSessionEvent(str, bundle);
        } else {
            ji6.j("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, wo8 wo8Var) {
        byte b;
        x47 x47Var = (x47) this.e;
        g47 g47Var = x47Var.j;
        g47Var.t();
        lp8 lp8Var = g47Var.t;
        if (lp8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (x47Var.v != b) {
            x47Var.v = b;
            ((n37) x47Var.p.b).a.setFlags(b | 3);
        }
        x47Var.q0(lp8Var);
    }

    @Override
    public final void i(int i, lja ljaVar, boolean z, boolean z2, int i2) {
        x47 x47Var = (x47) this.e;
        g47 g47Var = x47Var.j;
        g47Var.t();
        x47Var.q0(g47Var.t);
    }

    public final boolean j() {
        return ((bpc) this.b).V;
    }

    public final void k(long j, float f) {
        long j2;
        File file = (File) this.c;
        bpc bpcVar = (bpc) this.b;
        if (!bpcVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!bpcVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            bv6 bv6Var = (bv6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.K1;
            bpc bpcVar2 = bv6Var.b;
            boolean z = bpcVar2.W;
            if (z) {
                bpcVar2.W = false;
            }
            bm.f3(new du6(mediaController, false, false, bv6Var, file, f, 0L, z, j2));
        }
    }

    @Override
    public final void l(Throwable th) {
        if (this != ((x47) ((j80) this.e).e).u) {
            return;
        }
        nqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void m() {
        ((i80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        y00 y00Var;
        x47 x47Var = (x47) this.e;
        g47 g47Var = x47Var.j;
        g47Var.t();
        lp8 lp8Var = g47Var.t;
        lp8Var.H().getClass();
        x37 x37Var = x47Var.p;
        if (lp8Var.m0(21)) {
            y00Var = lp8Var.F();
        } else {
            y00Var = y00.i;
        }
        ((n37) x37Var.b).a.setPlaybackToLocal(y00Var.b());
    }

    public final void o(nz6 nz6Var) {
        v();
        x47 x47Var = (x47) this.e;
        x37 x37Var = x47Var.p;
        if (nz6Var == null) {
            ((n37) x37Var.b).a.setRatingType(0);
        } else {
            ((n37) x37Var.b).a.setRatingType(f96.e(nz6Var.d.i));
        }
        g47 g47Var = x47Var.j;
        g47Var.t();
        x47Var.q0(g47Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        x47 x47Var = (x47) ((j80) this.e).e;
        if (this != x47Var.u) {
            return;
        }
        x47Var.p.R(f96.b((vz6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        g47 g47Var = x47Var.j;
        smc.X(g47Var.o, new z37(g47Var, (byte) 0));
    }

    public final void p(int i, lp8 lp8Var) {
        vz6 vz6Var;
        byte b;
        x47 x47Var = (x47) this.e;
        t(lp8Var.T0());
        if (lp8Var.m0(18)) {
            vz6Var = lp8Var.g0();
        } else {
            vz6Var = vz6.M;
        }
        q(vz6Var);
        lp8Var.U0();
        v();
        s(lp8Var.F0());
        r(lp8Var.x0());
        lp8Var.H();
        n();
        if (lp8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (x47Var.v != b) {
            x47Var.v = b;
            ((n37) x47Var.p.b).a.setFlags(b | 3);
        }
        o(lp8Var.S0());
    }

    public final void q(vz6 vz6Var) {
        x47 x47Var = (x47) this.e;
        x37 x37Var = x47Var.p;
        CharSequence queueTitle = ((gv6) ((xl4) x37Var.c).b).a.getQueueTitle();
        CharSequence charSequence = vz6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!x47Var.l0()) {
                charSequence = null;
            }
            ((n37) x37Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        x37 x37Var = ((x47) this.e).p;
        int i2 = f96.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    nqd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        n37 n37Var = (n37) x37Var.b;
        if (n37Var.j != b) {
            n37Var.j = b;
            synchronized (n37Var.d) {
                int beginBroadcast = n37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = n37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((vq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            nqd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void s(boolean z) {
        x37 x37Var = ((x47) this.e).p;
        int i = f96.a;
        n37 n37Var = (n37) x37Var.b;
        if (n37Var.k != z) {
            n37Var.k = z ? 1 : 0;
            synchronized (n37Var.d) {
                int beginBroadcast = n37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = n37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((vq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            nqd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(l2c l2cVar) {
        w(l2cVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            bm.f3(new be(this, i, (byte) 8));
            return;
        }
        c8 c8Var = (c8) this.c;
        if (i == 0) {
            c8Var.setVisibility(8);
        } else {
            c8Var.setVisibility(0);
        }
    }

    public final void v() {
        String str;
        Uri uri;
        long j;
        Uri uri2;
        vz6 vz6Var;
        Uri uri3;
        x47 x47Var = (x47) this.e;
        g47 g47Var = x47Var.j;
        g47Var.t();
        lp8 lp8Var = g47Var.t;
        nz6 S0 = lp8Var.S0();
        vz6 U0 = lp8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!lp8Var.m0(16) || !lp8Var.P0()) && lp8Var.m0(16)) {
            j2 = lp8Var.getDuration();
        }
        if (S0 != null) {
            str = S0.a;
        } else {
            str = "";
        }
        String str2 = str;
        Bitmap bitmap = null;
        if (S0 != null && (uri3 = S0.f.a) != null) {
            uri = uri3;
        } else {
            uri = null;
        }
        if (Objects.equals((vz6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        qe6 H = g47Var.m.H(U0);
        if (H != null) {
            x47Var.u = null;
            if (H.isDone()) {
                try {
                    bitmap = (Bitmap) rye.a(H);
                } catch (CancellationException | ExecutionException e) {
                    nqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                vz6Var = U0;
                j80 j80Var = new j80(this, vz6Var, str2, uri2, j);
                str2 = str2;
                x47Var.u = j80Var;
                Handler handler = g47Var.l;
                Objects.requireNonNull(handler);
                H.b(new yw4(H, j80Var, (byte) 0), new q50(handler, (byte) 1));
                x47Var.p.R(f96.b(vz6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        vz6Var = U0;
        x47Var.p.R(f96.b(vz6Var, str2, uri2, j, bitmap));
    }

    public final void w(l2c l2cVar) {
        x47 x47Var = (x47) this.e;
        g47 g47Var = x47Var.j;
        if (x47Var.l0() && !l2cVar.p()) {
            int i = f96.a;
            ArrayList arrayList = new ArrayList();
            k2c k2cVar = new k2c();
            for (int i2 = 0; i2 < l2cVar.o(); i2++) {
                arrayList.add(l2cVar.m(i2, k2cVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            a47 a47Var = new a47(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((nz6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    a47Var.run();
                } else {
                    qe6 N = g47Var.m.N(bArr);
                    arrayList2.add(N);
                    Handler handler = g47Var.l;
                    Objects.requireNonNull(handler);
                    N.b(a47Var, new q50(handler, (byte) 1));
                }
            }
            return;
        }
        x47Var.p.U(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, m96 m96Var) {
    }

    @Override
    public final void g(int i, pja pjaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, hp8 hp8Var, wo8 wo8Var, boolean z, boolean z2) {
    }

    public j80(x47 x47Var) {
        this.e = x47Var;
        this.b = vz6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public j80(j80 j80Var, vz6 vz6Var, String str, Uri uri, long j) {
        this.e = j80Var;
        this.b = vz6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public j80(MediaController mediaController, bpc bpcVar, File file, bv6 bv6Var) {
        this.e = mediaController;
        this.b = bpcVar;
        this.c = file;
        this.d = bv6Var;
        this.a = 0L;
    }
}
