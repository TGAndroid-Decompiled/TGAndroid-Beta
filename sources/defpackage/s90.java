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
public final class s90 implements z17, y15, y97 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public s90(android.content.Context r23, defpackage.d09 r24, final defpackage.r90 r25, boolean r26, int r27, defpackage.krd r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s90.<init>(android.content.Context, d09, r90, boolean, int, krd):void");
    }

    @Override
    public final void a(int i, vra vraVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = vraVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        sa7 sa7Var = ((sb7) this.e).p;
        String str = vraVar.b;
        sa7Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((ia7) sa7Var.b).a.sendSessionEvent(str, bundle);
        } else {
            po6.j("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, vw8 vw8Var) {
        byte b;
        sb7 sb7Var = (sb7) this.e;
        ab7 ab7Var = sb7Var.j;
        ab7Var.t();
        kx8 kx8Var = ab7Var.t;
        if (kx8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (sb7Var.v != b) {
            sb7Var.v = b;
            ((ia7) sb7Var.p.b).a.setFlags(b | 3);
        }
        sb7Var.q0(kx8Var);
    }

    @Override
    public final void g(Throwable th) {
        if (this != ((sb7) ((s90) this.e).e).u) {
            return;
        }
        rmf.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override
    public final void j(int i, rsa rsaVar, boolean z, boolean z2, int i2) {
        sb7 sb7Var = (sb7) this.e;
        ab7 ab7Var = sb7Var.j;
        ab7Var.t();
        sb7Var.q0(ab7Var.t);
    }

    public final boolean k() {
        return ((sje) this.b).W;
    }

    public final void l(long j, float f) {
        if (!((sje) this.b).W) {
            if (j < 0) {
                j = ((File) this.c).length();
            }
            long j2 = j;
            if (!((sje) this.b).Y && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            y17 y17Var = (y17) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            sje sjeVar = y17Var.b;
            boolean z = sjeVar.X;
            if (z) {
                sjeVar.X = false;
            }
            an.h3(new c17(mediaController, false, false, y17Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((r90) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        c20 c20Var;
        sb7 sb7Var = (sb7) this.e;
        ab7 ab7Var = sb7Var.j;
        ab7Var.t();
        kx8 kx8Var = ab7Var.t;
        kx8Var.H().getClass();
        sa7 sa7Var = sb7Var.p;
        if (kx8Var.m0(21)) {
            c20Var = kx8Var.F();
        } else {
            c20Var = c20.i;
        }
        ((ia7) sa7Var.b).a.setPlaybackToLocal(c20Var.b());
    }

    public final void o(l67 l67Var) {
        v();
        sb7 sb7Var = (sb7) this.e;
        sa7 sa7Var = sb7Var.p;
        if (l67Var == null) {
            ((ia7) sa7Var.b).a.setRatingType(0);
        } else {
            ((ia7) sa7Var.b).a.setRatingType(kf6.e(l67Var.d.i));
        }
        ab7 ab7Var = sb7Var.j;
        ab7Var.t();
        sb7Var.q0(ab7Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        sb7 sb7Var = (sb7) ((s90) this.e).e;
        if (this != sb7Var.u) {
            return;
        }
        sb7Var.p.H(kf6.b((t67) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        ab7 ab7Var = sb7Var.j;
        ghe.c0(ab7Var.o, new ua7(ab7Var, (byte) 0));
    }

    public final void p(int i, kx8 kx8Var) {
        t67 t67Var;
        byte b;
        sb7 sb7Var = (sb7) this.e;
        t(kx8Var.T0());
        if (kx8Var.m0(18)) {
            t67Var = kx8Var.g0();
        } else {
            t67Var = t67.M;
        }
        q(t67Var);
        kx8Var.U0();
        v();
        s(kx8Var.F0());
        r(kx8Var.x0());
        kx8Var.H();
        n();
        if (kx8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (sb7Var.v != b) {
            sb7Var.v = b;
            ((ia7) sb7Var.p.b).a.setFlags(b | 3);
        }
        o(kx8Var.S0());
    }

    public final void q(t67 t67Var) {
        sb7 sb7Var = (sb7) this.e;
        sa7 sa7Var = sb7Var.p;
        CharSequence queueTitle = ((d27) ((zo4) sa7Var.c).b).a.getQueueTitle();
        CharSequence charSequence = t67Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!sb7Var.l0()) {
                charSequence = null;
            }
            ((ia7) sa7Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        sa7 sa7Var = ((sb7) this.e).p;
        int i2 = kf6.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    rmf.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        ia7 ia7Var = (ia7) sa7Var.b;
        if (ia7Var.j != b) {
            ia7Var.j = b;
            synchronized (ia7Var.d) {
                int beginBroadcast = ia7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ia7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((lw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            rmf.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        sa7 sa7Var = ((sb7) this.e).p;
        int i = kf6.a;
        ia7 ia7Var = (ia7) sa7Var.b;
        if (ia7Var.k != z) {
            ia7Var.k = z ? 1 : 0;
            synchronized (ia7Var.d) {
                int beginBroadcast = ia7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ia7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((lw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            rmf.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(awd awdVar) {
        w(awdVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            an.h3(new bf(this, i, (byte) 8));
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
        t67 t67Var;
        Uri uri3;
        sb7 sb7Var = (sb7) this.e;
        ab7 ab7Var = sb7Var.j;
        ab7Var.t();
        kx8 kx8Var = ab7Var.t;
        l67 S0 = kx8Var.S0();
        t67 U0 = kx8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!kx8Var.m0(16) || !kx8Var.P0()) && kx8Var.m0(16)) {
            j2 = kx8Var.getDuration();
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
        if (Objects.equals((t67) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        xk6 M = ab7Var.m.M(U0);
        if (M != null) {
            sb7Var.u = null;
            if (M.isDone()) {
                try {
                    bitmap = (Bitmap) kvg.a(M);
                } catch (CancellationException | ExecutionException e) {
                    rmf.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                t67Var = U0;
                s90 s90Var = new s90(this, t67Var, str2, uri2, j);
                str2 = str2;
                sb7Var.u = s90Var;
                Handler handler = ab7Var.l;
                Objects.requireNonNull(handler);
                M.b(new z15(M, s90Var, (byte) 0), new z60(handler, (byte) 1));
                sb7Var.p.H(kf6.b(t67Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        t67Var = U0;
        sb7Var.p.H(kf6.b(t67Var, str2, uri2, j, bitmap));
    }

    public final void w(awd awdVar) {
        sb7 sb7Var = (sb7) this.e;
        ab7 ab7Var = sb7Var.j;
        if (sb7Var.l0() && !awdVar.p()) {
            int i = kf6.a;
            ArrayList arrayList = new ArrayList();
            zvd zvdVar = new zvd();
            for (int i2 = 0; i2 < awdVar.o(); i2++) {
                arrayList.add(awdVar.m(i2, zvdVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            qb7 qb7Var = new qb7(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((l67) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    qb7Var.run();
                } else {
                    xk6 S = ab7Var.m.S(bArr);
                    arrayList2.add(S);
                    Handler handler = ab7Var.l;
                    Objects.requireNonNull(handler);
                    S.b(qb7Var, new z60(handler, (byte) 1));
                }
            }
            return;
        }
        sb7Var.p.J(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, rf6 rf6Var) {
    }

    @Override
    public final void h(int i, usa usaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void i(int i, gx8 gx8Var, vw8 vw8Var, boolean z, boolean z2) {
    }

    public s90(sb7 sb7Var) {
        this.e = sb7Var;
        this.b = t67.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public s90(s90 s90Var, t67 t67Var, String str, Uri uri, long j) {
        this.e = s90Var;
        this.b = t67Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public s90(MediaController mediaController, sje sjeVar, File file, y17 y17Var) {
        this.e = mediaController;
        this.b = sjeVar;
        this.c = file;
        this.d = y17Var;
        this.a = 0L;
    }
}
