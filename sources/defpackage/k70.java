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
public final class k70 implements xr6, uu4, zz6 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public k70(android.content.Context r23, defpackage.xn8 r24, final defpackage.j70 r25, boolean r26, int r27, defpackage.atb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k70.<init>(android.content.Context, xn8, j70, boolean, int, atb):void");
    }

    @Override
    public final void a(int i, fea feaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = feaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        t07 t07Var = ((t17) this.e).p;
        String str = feaVar.b;
        t07Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((j07) t07Var.b).a.sendSessionEvent(str, bundle);
        } else {
            te6.i("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, pk8 pk8Var) {
        byte b;
        t17 t17Var = (t17) this.e;
        b17 b17Var = t17Var.j;
        b17Var.t();
        el8 el8Var = b17Var.t;
        if (el8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (t17Var.v != b) {
            t17Var.v = b;
            ((j07) t17Var.p.b).a.setFlags(b | 3);
        }
        t17Var.q0(el8Var);
    }

    @Override
    public final void i(int i, bfa bfaVar, boolean z, boolean z2, int i2) {
        t17 t17Var = (t17) this.e;
        b17 b17Var = t17Var.j;
        b17Var.t();
        t17Var.q0(b17Var.t);
    }

    @Override
    public final void j(Throwable th) {
        if (this != ((t17) ((k70) this.e).e).u) {
            return;
        }
        bld.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final boolean k() {
        return ((vjc) this.b).V;
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        vjc vjcVar = (vjc) this.b;
        if (!vjcVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!vjcVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            wr6 wr6Var = (wr6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            vjc vjcVar2 = wr6Var.b;
            boolean z = vjcVar2.W;
            if (z) {
                vjcVar2.W = false;
            }
            gl.d3(new tq6(mediaController, false, false, wr6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((j70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        a00 a00Var;
        t17 t17Var = (t17) this.e;
        b17 b17Var = t17Var.j;
        b17Var.t();
        el8 el8Var = b17Var.t;
        el8Var.H().getClass();
        t07 t07Var = t17Var.p;
        if (el8Var.m0(21)) {
            a00Var = el8Var.F();
        } else {
            a00Var = a00.i;
        }
        ((j07) t07Var.b).a.setPlaybackToLocal(a00Var.b());
    }

    public final void o(iw6 iw6Var) {
        v();
        t17 t17Var = (t17) this.e;
        t07 t07Var = t17Var.p;
        if (iw6Var == null) {
            ((j07) t07Var.b).a.setRatingType(0);
        } else {
            ((j07) t07Var.b).a.setRatingType(p56.e(iw6Var.d.i));
        }
        b17 b17Var = t17Var.j;
        b17Var.t();
        t17Var.q0(b17Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        t17 t17Var = (t17) ((k70) this.e).e;
        if (this != t17Var.u) {
            return;
        }
        t17Var.p.T(p56.b((qw6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        b17 b17Var = t17Var.j;
        mhc.X(b17Var.o, new v07(b17Var, (byte) 0));
    }

    public final void p(int i, el8 el8Var) {
        qw6 qw6Var;
        byte b;
        t17 t17Var = (t17) this.e;
        t(el8Var.T0());
        if (el8Var.m0(18)) {
            qw6Var = el8Var.g0();
        } else {
            qw6Var = qw6.M;
        }
        q(qw6Var);
        el8Var.U0();
        v();
        s(el8Var.F0());
        r(el8Var.x0());
        el8Var.H();
        n();
        if (el8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (t17Var.v != b) {
            t17Var.v = b;
            ((j07) t17Var.p.b).a.setFlags(b | 3);
        }
        o(el8Var.S0());
    }

    public final void q(qw6 qw6Var) {
        t17 t17Var = (t17) this.e;
        t07 t07Var = t17Var.p;
        CharSequence queueTitle = ((bs6) ((th4) t07Var.c).b).a.getQueueTitle();
        CharSequence charSequence = qw6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!t17Var.l0()) {
                charSequence = null;
            }
            ((j07) t07Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        t07 t07Var = ((t17) this.e).p;
        int i2 = p56.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    bld.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        j07 j07Var = (j07) t07Var.b;
        if (j07Var.j != b) {
            j07Var.j = b;
            synchronized (j07Var.d) {
                int beginBroadcast = j07Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = j07Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((jn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            bld.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        t07 t07Var = ((t17) this.e).p;
        int i = p56.a;
        j07 j07Var = (j07) t07Var.b;
        if (j07Var.k != z) {
            j07Var.k = z ? 1 : 0;
            synchronized (j07Var.d) {
                int beginBroadcast = j07Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = j07Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((jn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            bld.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(exb exbVar) {
        w(exbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            gl.d3(new yd(this, i, (byte) 7));
            return;
        }
        a8 a8Var = (a8) this.c;
        if (i == 0) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
    }

    public final void v() {
        String str;
        Uri uri;
        long j;
        Uri uri2;
        qw6 qw6Var;
        Uri uri3;
        t17 t17Var = (t17) this.e;
        b17 b17Var = t17Var.j;
        b17Var.t();
        el8 el8Var = b17Var.t;
        iw6 S0 = el8Var.S0();
        qw6 U0 = el8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!el8Var.m0(16) || !el8Var.P0()) && el8Var.m0(16)) {
            j2 = el8Var.getDuration();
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
        if (Objects.equals((qw6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        bb6 G = b17Var.m.G(U0);
        if (G != null) {
            t17Var.u = null;
            if (G.isDone()) {
                try {
                    bitmap = (Bitmap) fte.a(G);
                } catch (CancellationException | ExecutionException e) {
                    bld.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                qw6Var = U0;
                k70 k70Var = new k70(this, qw6Var, str2, uri2, j);
                str2 = str2;
                t17Var.u = k70Var;
                Handler handler = b17Var.l;
                Objects.requireNonNull(handler);
                G.b(new vu4(G, k70Var, (byte) 0), new r40(handler, (byte) 1));
                t17Var.p.T(p56.b(qw6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        qw6Var = U0;
        t17Var.p.T(p56.b(qw6Var, str2, uri2, j, bitmap));
    }

    public final void w(exb exbVar) {
        t17 t17Var = (t17) this.e;
        b17 b17Var = t17Var.j;
        if (t17Var.l0() && !exbVar.p()) {
            int i = p56.a;
            ArrayList arrayList = new ArrayList();
            dxb dxbVar = new dxb();
            for (int i2 = 0; i2 < exbVar.o(); i2++) {
                arrayList.add(exbVar.m(i2, dxbVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            r17 r17Var = new r17(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((iw6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    r17Var.run();
                } else {
                    bb6 O = b17Var.m.O(bArr);
                    arrayList2.add(O);
                    Handler handler = b17Var.l;
                    Objects.requireNonNull(handler);
                    O.b(r17Var, new r40(handler, (byte) 1));
                }
            }
            return;
        }
        t17Var.p.W(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, w56 w56Var) {
    }

    @Override
    public final void g(int i, efa efaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, al8 al8Var, pk8 pk8Var, boolean z, boolean z2) {
    }

    public k70(t17 t17Var) {
        this.e = t17Var;
        this.b = qw6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public k70(k70 k70Var, qw6 qw6Var, String str, Uri uri, long j) {
        this.e = k70Var;
        this.b = qw6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public k70(MediaController mediaController, vjc vjcVar, File file, wr6 wr6Var) {
        this.e = mediaController;
        this.b = vjcVar;
        this.c = file;
        this.d = wr6Var;
        this.a = 0L;
    }
}
