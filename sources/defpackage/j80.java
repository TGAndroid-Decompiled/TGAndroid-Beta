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
public final class j80 implements wu6, sw4, w27 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public j80(android.content.Context r23, defpackage.xr8 r24, final defpackage.i80 r25, boolean r26, int r27, defpackage.rxb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j80.<init>(android.content.Context, xr8, i80, boolean, int, rxb):void");
    }

    @Override
    public final void a(int i, jia jiaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = jiaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        r37 r37Var = ((r47) this.e).p;
        String str = jiaVar.b;
        r37Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((h37) r37Var.b).a.sendSessionEvent(str, bundle);
        } else {
            ei6.j("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, qo8 qo8Var) {
        byte b;
        r47 r47Var = (r47) this.e;
        a47 a47Var = r47Var.j;
        a47Var.t();
        fp8 fp8Var = a47Var.t;
        if (fp8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (r47Var.v != b) {
            r47Var.v = b;
            ((h37) r47Var.p.b).a.setFlags(b | 3);
        }
        r47Var.q0(fp8Var);
    }

    @Override
    public final void i(int i, fja fjaVar, boolean z, boolean z2, int i2) {
        r47 r47Var = (r47) this.e;
        a47 a47Var = r47Var.j;
        a47Var.t();
        r47Var.q0(a47Var.t);
    }

    public final boolean j() {
        return ((qoc) this.b).V;
    }

    @Override
    public final void k(Throwable th) {
        if (this != ((r47) ((j80) this.e).e).u) {
            return;
        }
        zpd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        qoc qocVar = (qoc) this.b;
        if (!qocVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!qocVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            vu6 vu6Var = (vu6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.J1;
            qoc qocVar2 = vu6Var.b;
            boolean z = qocVar2.W;
            if (z) {
                qocVar2.W = false;
            }
            bm.f3(new wt6(mediaController, false, false, vu6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((i80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        y00 y00Var;
        r47 r47Var = (r47) this.e;
        a47 a47Var = r47Var.j;
        a47Var.t();
        fp8 fp8Var = a47Var.t;
        fp8Var.H().getClass();
        r37 r37Var = r47Var.p;
        if (fp8Var.m0(21)) {
            y00Var = fp8Var.F();
        } else {
            y00Var = y00.i;
        }
        ((h37) r37Var.b).a.setPlaybackToLocal(y00Var.b());
    }

    public final void o(hz6 hz6Var) {
        v();
        r47 r47Var = (r47) this.e;
        r37 r37Var = r47Var.p;
        if (hz6Var == null) {
            ((h37) r37Var.b).a.setRatingType(0);
        } else {
            ((h37) r37Var.b).a.setRatingType(a96.e(hz6Var.d.i));
        }
        a47 a47Var = r47Var.j;
        a47Var.t();
        r47Var.q0(a47Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        r47 r47Var = (r47) ((j80) this.e).e;
        if (this != r47Var.u) {
            return;
        }
        r47Var.p.R(a96.b((pz6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        a47 a47Var = r47Var.j;
        gmc.X(a47Var.o, new t37(a47Var, (byte) 0));
    }

    public final void p(int i, fp8 fp8Var) {
        pz6 pz6Var;
        byte b;
        r47 r47Var = (r47) this.e;
        t(fp8Var.T0());
        if (fp8Var.m0(18)) {
            pz6Var = fp8Var.g0();
        } else {
            pz6Var = pz6.M;
        }
        q(pz6Var);
        fp8Var.U0();
        v();
        s(fp8Var.F0());
        r(fp8Var.x0());
        fp8Var.H();
        n();
        if (fp8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (r47Var.v != b) {
            r47Var.v = b;
            ((h37) r47Var.p.b).a.setFlags(b | 3);
        }
        o(fp8Var.S0());
    }

    public final void q(pz6 pz6Var) {
        r47 r47Var = (r47) this.e;
        r37 r37Var = r47Var.p;
        CharSequence queueTitle = ((av6) ((ul4) r37Var.c).b).a.getQueueTitle();
        CharSequence charSequence = pz6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!r47Var.l0()) {
                charSequence = null;
            }
            ((h37) r37Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        r37 r37Var = ((r47) this.e).p;
        int i2 = a96.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    zpd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        h37 h37Var = (h37) r37Var.b;
        if (h37Var.j != b) {
            h37Var.j = b;
            synchronized (h37Var.d) {
                int beginBroadcast = h37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = h37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((qq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            zpd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        r37 r37Var = ((r47) this.e).p;
        int i = a96.a;
        h37 h37Var = (h37) r37Var.b;
        if (h37Var.k != z) {
            h37Var.k = z ? 1 : 0;
            synchronized (h37Var.d) {
                int beginBroadcast = h37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = h37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((qq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            zpd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(a2c a2cVar) {
        w(a2cVar);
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
        pz6 pz6Var;
        Uri uri3;
        r47 r47Var = (r47) this.e;
        a47 a47Var = r47Var.j;
        a47Var.t();
        fp8 fp8Var = a47Var.t;
        hz6 S0 = fp8Var.S0();
        pz6 U0 = fp8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!fp8Var.m0(16) || !fp8Var.P0()) && fp8Var.m0(16)) {
            j2 = fp8Var.getDuration();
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
        if (Objects.equals((pz6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        le6 H = a47Var.m.H(U0);
        if (H != null) {
            r47Var.u = null;
            if (H.isDone()) {
                try {
                    bitmap = (Bitmap) dye.a(H);
                } catch (CancellationException | ExecutionException e) {
                    zpd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                pz6Var = U0;
                j80 j80Var = new j80(this, pz6Var, str2, uri2, j);
                str2 = str2;
                r47Var.u = j80Var;
                Handler handler = a47Var.l;
                Objects.requireNonNull(handler);
                H.b(new tw4(H, j80Var, (byte) 0), new q50(handler, (byte) 1));
                r47Var.p.R(a96.b(pz6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        pz6Var = U0;
        r47Var.p.R(a96.b(pz6Var, str2, uri2, j, bitmap));
    }

    public final void w(a2c a2cVar) {
        r47 r47Var = (r47) this.e;
        a47 a47Var = r47Var.j;
        if (r47Var.l0() && !a2cVar.p()) {
            int i = a96.a;
            ArrayList arrayList = new ArrayList();
            z1c z1cVar = new z1c();
            for (int i2 = 0; i2 < a2cVar.o(); i2++) {
                arrayList.add(a2cVar.m(i2, z1cVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            u37 u37Var = new u37(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((hz6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    u37Var.run();
                } else {
                    le6 N = a47Var.m.N(bArr);
                    arrayList2.add(N);
                    Handler handler = a47Var.l;
                    Objects.requireNonNull(handler);
                    N.b(u37Var, new q50(handler, (byte) 1));
                }
            }
            return;
        }
        r47Var.p.U(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, h96 h96Var) {
    }

    @Override
    public final void g(int i, jja jjaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, bp8 bp8Var, qo8 qo8Var, boolean z, boolean z2) {
    }

    public j80(r47 r47Var) {
        this.e = r47Var;
        this.b = pz6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public j80(j80 j80Var, pz6 pz6Var, String str, Uri uri, long j) {
        this.e = j80Var;
        this.b = pz6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public j80(MediaController mediaController, qoc qocVar, File file, vu6 vu6Var) {
        this.e = mediaController;
        this.b = qocVar;
        this.c = file;
        this.d = vu6Var;
        this.a = 0L;
    }
}
