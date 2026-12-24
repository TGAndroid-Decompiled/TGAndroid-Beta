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
public final class u90 implements g27, e25, ga7 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public u90(android.content.Context r23, defpackage.h09 r24, final defpackage.t90 r25, boolean r26, int r27, defpackage.h8c r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u90.<init>(android.content.Context, h09, t90, boolean, int, h8c):void");
    }

    @Override
    public final void a(int i, dsa dsaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = dsaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        ab7 ab7Var = ((ac7) this.e).p;
        String str = dsaVar.b;
        ab7Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((qa7) ab7Var.b).a.sendSessionEvent(str, bundle);
        } else {
            wo6.j("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, ax8 ax8Var) {
        byte b;
        ac7 ac7Var = (ac7) this.e;
        ib7 ib7Var = ac7Var.j;
        ib7Var.t();
        px8 px8Var = ib7Var.t;
        if (px8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (ac7Var.v != b) {
            ac7Var.v = b;
            ((qa7) ac7Var.p.b).a.setFlags(b | 3);
        }
        ac7Var.q0(px8Var);
    }

    @Override
    public final void g(Throwable th) {
        if (this != ((ac7) ((u90) this.e).e).u) {
            return;
        }
        j3e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override
    public final void j(int i, zsa zsaVar, boolean z, boolean z2, int i2) {
        ac7 ac7Var = (ac7) this.e;
        ib7 ib7Var = ac7Var.j;
        ib7Var.t();
        ac7Var.q0(ib7Var.t);
    }

    public final boolean k() {
        return ((n0d) this.b).W;
    }

    public final void l(long j, float f) {
        if (!((n0d) this.b).W) {
            if (j < 0) {
                j = ((File) this.c).length();
            }
            long j2 = j;
            if (!((n0d) this.b).Y && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            f27 f27Var = (f27) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            n0d n0dVar = f27Var.b;
            boolean z = n0dVar.X;
            if (z) {
                n0dVar.X = false;
            }
            cn.g3(new j17(mediaController, false, false, f27Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((t90) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        e20 e20Var;
        ac7 ac7Var = (ac7) this.e;
        ib7 ib7Var = ac7Var.j;
        ib7Var.t();
        px8 px8Var = ib7Var.t;
        px8Var.H().getClass();
        ab7 ab7Var = ac7Var.p;
        if (px8Var.m0(21)) {
            e20Var = px8Var.F();
        } else {
            e20Var = e20.i;
        }
        ((qa7) ab7Var.b).a.setPlaybackToLocal(e20Var.b());
    }

    public final void o(s67 s67Var) {
        v();
        ac7 ac7Var = (ac7) this.e;
        ab7 ab7Var = ac7Var.p;
        if (s67Var == null) {
            ((qa7) ab7Var.b).a.setRatingType(0);
        } else {
            ((qa7) ab7Var.b).a.setRatingType(sf6.e(s67Var.d.i));
        }
        ib7 ib7Var = ac7Var.j;
        ib7Var.t();
        ac7Var.q0(ib7Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ac7 ac7Var = (ac7) ((u90) this.e).e;
        if (this != ac7Var.u) {
            return;
        }
        ac7Var.p.O(sf6.b((a77) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        ib7 ib7Var = ac7Var.j;
        ayc.c0(ib7Var.o, new cb7(ib7Var, (byte) 0));
    }

    public final void p(int i, px8 px8Var) {
        a77 a77Var;
        byte b;
        ac7 ac7Var = (ac7) this.e;
        t(px8Var.T0());
        if (px8Var.m0(18)) {
            a77Var = px8Var.g0();
        } else {
            a77Var = a77.M;
        }
        q(a77Var);
        px8Var.U0();
        v();
        s(px8Var.F0());
        r(px8Var.x0());
        px8Var.H();
        n();
        if (px8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (ac7Var.v != b) {
            ac7Var.v = b;
            ((qa7) ac7Var.p.b).a.setFlags(b | 3);
        }
        o(px8Var.S0());
    }

    public final void q(a77 a77Var) {
        ac7 ac7Var = (ac7) this.e;
        ab7 ab7Var = ac7Var.p;
        CharSequence queueTitle = ((k27) ((up4) ab7Var.c).b).a.getQueueTitle();
        CharSequence charSequence = a77Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!ac7Var.l0()) {
                charSequence = null;
            }
            ((qa7) ab7Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        ab7 ab7Var = ((ac7) this.e).p;
        int i2 = sf6.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    j3e.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        qa7 qa7Var = (qa7) ab7Var.b;
        if (qa7Var.j != b) {
            qa7Var.j = b;
            synchronized (qa7Var.d) {
                int beginBroadcast = qa7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = qa7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((uw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            j3e.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        ab7 ab7Var = ((ac7) this.e).p;
        int i = sf6.a;
        qa7 qa7Var = (qa7) ab7Var.b;
        if (qa7Var.k != z) {
            qa7Var.k = z ? 1 : 0;
            synchronized (qa7Var.d) {
                int beginBroadcast = qa7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = qa7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((uw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            j3e.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(wcc wccVar) {
        w(wccVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            cn.g3(new cf(this, i, (byte) 8));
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
        a77 a77Var;
        Uri uri3;
        ac7 ac7Var = (ac7) this.e;
        ib7 ib7Var = ac7Var.j;
        ib7Var.t();
        px8 px8Var = ib7Var.t;
        s67 S0 = px8Var.S0();
        a77 U0 = px8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!px8Var.m0(16) || !px8Var.P0()) && px8Var.m0(16)) {
            j2 = px8Var.getDuration();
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
        if (Objects.equals((a77) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        dl6 J = ib7Var.m.J(U0);
        if (J != null) {
            ac7Var.u = null;
            if (J.isDone()) {
                try {
                    bitmap = (Bitmap) ybf.a(J);
                } catch (CancellationException | ExecutionException e) {
                    j3e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                a77Var = U0;
                u90 u90Var = new u90(this, a77Var, str2, uri2, j);
                str2 = str2;
                ac7Var.u = u90Var;
                Handler handler = ib7Var.l;
                Objects.requireNonNull(handler);
                J.b(new f25(J, u90Var, (byte) 0), new b70(handler, (byte) 1));
                ac7Var.p.O(sf6.b(a77Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        a77Var = U0;
        ac7Var.p.O(sf6.b(a77Var, str2, uri2, j, bitmap));
    }

    public final void w(wcc wccVar) {
        ac7 ac7Var = (ac7) this.e;
        ib7 ib7Var = ac7Var.j;
        if (ac7Var.l0() && !wccVar.p()) {
            int i = sf6.a;
            ArrayList arrayList = new ArrayList();
            vcc vccVar = new vcc();
            for (int i2 = 0; i2 < wccVar.o(); i2++) {
                arrayList.add(wccVar.m(i2, vccVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            yb7 yb7Var = new yb7(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((s67) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    yb7Var.run();
                } else {
                    dl6 Z = ib7Var.m.Z(bArr);
                    arrayList2.add(Z);
                    Handler handler = ib7Var.l;
                    Objects.requireNonNull(handler);
                    Z.b(yb7Var, new b70(handler, (byte) 1));
                }
            }
            return;
        }
        ac7Var.p.Q(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, zf6 zf6Var) {
    }

    @Override
    public final void h(int i, cta ctaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void i(int i, lx8 lx8Var, ax8 ax8Var, boolean z, boolean z2) {
    }

    public u90(ac7 ac7Var) {
        this.e = ac7Var;
        this.b = a77.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public u90(u90 u90Var, a77 a77Var, String str, Uri uri, long j) {
        this.e = u90Var;
        this.b = a77Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public u90(MediaController mediaController, n0d n0dVar, File file, f27 f27Var) {
        this.e = mediaController;
        this.b = n0dVar;
        this.c = file;
        this.d = f27Var;
        this.a = 0L;
    }
}
