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
public final class k70 implements yr6, vu4, a07 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public k70(android.content.Context r23, defpackage.wn8 r24, final defpackage.j70 r25, boolean r26, int r27, defpackage.ysb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k70.<init>(android.content.Context, wn8, j70, boolean, int, ysb):void");
    }

    @Override
    public final void a(int i, eea eeaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = eeaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        u07 u07Var = ((u17) this.e).p;
        String str = eeaVar.b;
        u07Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((k07) u07Var.b).a.sendSessionEvent(str, bundle);
        } else {
            ue6.j("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, nk8 nk8Var) {
        byte b;
        u17 u17Var = (u17) this.e;
        c17 c17Var = u17Var.j;
        c17Var.t();
        cl8 cl8Var = c17Var.t;
        if (cl8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (u17Var.v != b) {
            u17Var.v = b;
            ((k07) u17Var.p.b).a.setFlags(b | 3);
        }
        u17Var.q0(cl8Var);
    }

    @Override
    public final void i(int i, afa afaVar, boolean z, boolean z2, int i2) {
        u17 u17Var = (u17) this.e;
        c17 c17Var = u17Var.j;
        c17Var.t();
        u17Var.q0(c17Var.t);
    }

    public final boolean j() {
        return ((sjc) this.b).V;
    }

    @Override
    public final void k(Throwable th) {
        if (this != ((u17) ((k70) this.e).e).u) {
            return;
        }
        ald.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        sjc sjcVar = (sjc) this.b;
        if (!sjcVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!sjcVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            xr6 xr6Var = (xr6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            sjc sjcVar2 = xr6Var.b;
            boolean z = sjcVar2.W;
            if (z) {
                sjcVar2.W = false;
            }
            gl.d3(new uq6(mediaController, false, false, xr6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((j70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        a00 a00Var;
        u17 u17Var = (u17) this.e;
        c17 c17Var = u17Var.j;
        c17Var.t();
        cl8 cl8Var = c17Var.t;
        cl8Var.H().getClass();
        u07 u07Var = u17Var.p;
        if (cl8Var.m0(21)) {
            a00Var = cl8Var.F();
        } else {
            a00Var = a00.i;
        }
        ((k07) u07Var.b).a.setPlaybackToLocal(a00Var.b());
    }

    public final void o(jw6 jw6Var) {
        v();
        u17 u17Var = (u17) this.e;
        u07 u07Var = u17Var.p;
        if (jw6Var == null) {
            ((k07) u07Var.b).a.setRatingType(0);
        } else {
            ((k07) u07Var.b).a.setRatingType(q56.e(jw6Var.d.i));
        }
        c17 c17Var = u17Var.j;
        c17Var.t();
        u17Var.q0(c17Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        u17 u17Var = (u17) ((k70) this.e).e;
        if (this != u17Var.u) {
            return;
        }
        u17Var.p.T(q56.b((rw6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        c17 c17Var = u17Var.j;
        jhc.X(c17Var.o, new w07(c17Var, (byte) 0));
    }

    public final void p(int i, cl8 cl8Var) {
        rw6 rw6Var;
        byte b;
        u17 u17Var = (u17) this.e;
        t(cl8Var.T0());
        if (cl8Var.m0(18)) {
            rw6Var = cl8Var.g0();
        } else {
            rw6Var = rw6.M;
        }
        q(rw6Var);
        cl8Var.U0();
        v();
        s(cl8Var.F0());
        r(cl8Var.x0());
        cl8Var.H();
        n();
        if (cl8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (u17Var.v != b) {
            u17Var.v = b;
            ((k07) u17Var.p.b).a.setFlags(b | 3);
        }
        o(cl8Var.S0());
    }

    public final void q(rw6 rw6Var) {
        u17 u17Var = (u17) this.e;
        u07 u07Var = u17Var.p;
        CharSequence queueTitle = ((cs6) ((uh4) u07Var.c).b).a.getQueueTitle();
        CharSequence charSequence = rw6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!u17Var.l0()) {
                charSequence = null;
            }
            ((k07) u07Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        u07 u07Var = ((u17) this.e).p;
        int i2 = q56.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ald.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        k07 k07Var = (k07) u07Var.b;
        if (k07Var.j != b) {
            k07Var.j = b;
            synchronized (k07Var.d) {
                int beginBroadcast = k07Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = k07Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((kn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            ald.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        u07 u07Var = ((u17) this.e).p;
        int i = q56.a;
        k07 k07Var = (k07) u07Var.b;
        if (k07Var.k != z) {
            k07Var.k = z ? 1 : 0;
            synchronized (k07Var.d) {
                int beginBroadcast = k07Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = k07Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((kn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            ald.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(cxb cxbVar) {
        w(cxbVar);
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
        rw6 rw6Var;
        Uri uri3;
        u17 u17Var = (u17) this.e;
        c17 c17Var = u17Var.j;
        c17Var.t();
        cl8 cl8Var = c17Var.t;
        jw6 S0 = cl8Var.S0();
        rw6 U0 = cl8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!cl8Var.m0(16) || !cl8Var.P0()) && cl8Var.m0(16)) {
            j2 = cl8Var.getDuration();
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
        if (Objects.equals((rw6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        bb6 G = c17Var.m.G(U0);
        if (G != null) {
            u17Var.u = null;
            if (G.isDone()) {
                try {
                    bitmap = (Bitmap) ete.a(G);
                } catch (CancellationException | ExecutionException e) {
                    ald.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                rw6Var = U0;
                k70 k70Var = new k70(this, rw6Var, str2, uri2, j);
                str2 = str2;
                u17Var.u = k70Var;
                Handler handler = c17Var.l;
                Objects.requireNonNull(handler);
                G.b(new wu4(G, k70Var, (byte) 0), new r40(handler, (byte) 1));
                u17Var.p.T(q56.b(rw6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        rw6Var = U0;
        u17Var.p.T(q56.b(rw6Var, str2, uri2, j, bitmap));
    }

    public final void w(cxb cxbVar) {
        u17 u17Var = (u17) this.e;
        c17 c17Var = u17Var.j;
        if (u17Var.l0() && !cxbVar.p()) {
            int i = q56.a;
            ArrayList arrayList = new ArrayList();
            bxb bxbVar = new bxb();
            for (int i2 = 0; i2 < cxbVar.o(); i2++) {
                arrayList.add(cxbVar.m(i2, bxbVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            s17 s17Var = new s17(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((jw6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    s17Var.run();
                } else {
                    bb6 O = c17Var.m.O(bArr);
                    arrayList2.add(O);
                    Handler handler = c17Var.l;
                    Objects.requireNonNull(handler);
                    O.b(s17Var, new r40(handler, (byte) 1));
                }
            }
            return;
        }
        u17Var.p.W(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, x56 x56Var) {
    }

    @Override
    public final void g(int i, dfa dfaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, yk8 yk8Var, nk8 nk8Var, boolean z, boolean z2) {
    }

    public k70(u17 u17Var) {
        this.e = u17Var;
        this.b = rw6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public k70(k70 k70Var, rw6 rw6Var, String str, Uri uri, long j) {
        this.e = k70Var;
        this.b = rw6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public k70(MediaController mediaController, sjc sjcVar, File file, xr6 xr6Var) {
        this.e = mediaController;
        this.b = sjcVar;
        this.c = file;
        this.d = xr6Var;
        this.a = 0L;
    }
}
