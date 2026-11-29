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
public final class a80 implements rq6, yt4, ty6 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public a80(android.content.Context r23, defpackage.rl8 r24, final defpackage.z70 r25, boolean r26, int r27, defpackage.wqb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a80.<init>(android.content.Context, rl8, z70, boolean, int, wqb):void");
    }

    @Override
    public final void a(int i, aca acaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = acaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        nz6 nz6Var = ((n07) this.e).p;
        String str = acaVar.b;
        nz6Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((dz6) nz6Var.b).a.sendSessionEvent(str, bundle);
        } else {
            no5.i("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, ki8 ki8Var) {
        byte b;
        n07 n07Var = (n07) this.e;
        vz6 vz6Var = n07Var.j;
        vz6Var.t();
        zi8 zi8Var = vz6Var.t;
        if (zi8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (n07Var.v != b) {
            n07Var.v = b;
            ((dz6) n07Var.p.b).a.setFlags(b | 3);
        }
        n07Var.q0(zi8Var);
    }

    @Override
    public final void i(int i, wca wcaVar, boolean z, boolean z2, int i2) {
        n07 n07Var = (n07) this.e;
        vz6 vz6Var = n07Var.j;
        vz6Var.t();
        n07Var.q0(vz6Var.t);
    }

    @Override
    public final void j(Throwable th) {
        if (this != ((n07) ((a80) this.e).e).u) {
            return;
        }
        rid.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final boolean k() {
        return ((qhc) this.b).V;
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        qhc qhcVar = (qhc) this.b;
        if (!qhcVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!qhcVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            qq6 qq6Var = (qq6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            qhc qhcVar2 = qq6Var.b;
            boolean z = qhcVar2.W;
            if (z) {
                qhcVar2.W = false;
            }
            hm.c3(new np6(mediaController, false, false, qq6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((z70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        o00 o00Var;
        n07 n07Var = (n07) this.e;
        vz6 vz6Var = n07Var.j;
        vz6Var.t();
        zi8 zi8Var = vz6Var.t;
        zi8Var.H().getClass();
        nz6 nz6Var = n07Var.p;
        if (zi8Var.m0(21)) {
            o00Var = zi8Var.F();
        } else {
            o00Var = o00.i;
        }
        ((dz6) nz6Var.b).a.setPlaybackToLocal(o00Var.b());
    }

    public final void o(dv6 dv6Var) {
        v();
        n07 n07Var = (n07) this.e;
        nz6 nz6Var = n07Var.p;
        if (dv6Var == null) {
            ((dz6) nz6Var.b).a.setRatingType(0);
        } else {
            ((dz6) nz6Var.b).a.setRatingType(k46.e(dv6Var.d.i));
        }
        vz6 vz6Var = n07Var.j;
        vz6Var.t();
        n07Var.q0(vz6Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        n07 n07Var = (n07) ((a80) this.e).e;
        if (this != n07Var.u) {
            return;
        }
        n07Var.p.K(k46.b((lv6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        vz6 vz6Var = n07Var.j;
        ifc.X(vz6Var.o, new pz6(vz6Var, (byte) 0));
    }

    public final void p(int i, zi8 zi8Var) {
        lv6 lv6Var;
        byte b;
        n07 n07Var = (n07) this.e;
        t(zi8Var.T0());
        if (zi8Var.m0(18)) {
            lv6Var = zi8Var.g0();
        } else {
            lv6Var = lv6.M;
        }
        q(lv6Var);
        zi8Var.U0();
        v();
        s(zi8Var.F0());
        r(zi8Var.x0());
        zi8Var.H();
        n();
        if (zi8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (n07Var.v != b) {
            n07Var.v = b;
            ((dz6) n07Var.p.b).a.setFlags(b | 3);
        }
        o(zi8Var.S0());
    }

    public final void q(lv6 lv6Var) {
        n07 n07Var = (n07) this.e;
        nz6 nz6Var = n07Var.p;
        CharSequence queueTitle = ((vq6) ((dj4) nz6Var.c).b).a.getQueueTitle();
        CharSequence charSequence = lv6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!n07Var.l0()) {
                charSequence = null;
            }
            ((dz6) nz6Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        nz6 nz6Var = ((n07) this.e).p;
        int i2 = k46.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    rid.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        dz6 dz6Var = (dz6) nz6Var.b;
        if (dz6Var.j != b) {
            dz6Var.j = b;
            synchronized (dz6Var.d) {
                int beginBroadcast = dz6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = dz6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((dm5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            rid.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        nz6 nz6Var = ((n07) this.e).p;
        int i = k46.a;
        dz6 dz6Var = (dz6) nz6Var.b;
        if (dz6Var.k != z) {
            dz6Var.k = z ? 1 : 0;
            synchronized (dz6Var.d) {
                int beginBroadcast = dz6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = dz6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((dm5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            rid.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(cvb cvbVar) {
        w(cvbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            hm.c3(new ze(this, i, (byte) 7));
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
        lv6 lv6Var;
        Uri uri3;
        n07 n07Var = (n07) this.e;
        vz6 vz6Var = n07Var.j;
        vz6Var.t();
        zi8 zi8Var = vz6Var.t;
        dv6 S0 = zi8Var.S0();
        lv6 U0 = zi8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!zi8Var.m0(16) || !zi8Var.P0()) && zi8Var.m0(16)) {
            j2 = zi8Var.getDuration();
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
        if (Objects.equals((lv6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        v96 G = vz6Var.m.G(U0);
        if (G != null) {
            n07Var.u = null;
            if (G.isDone()) {
                try {
                    bitmap = (Bitmap) pqe.a(G);
                } catch (CancellationException | ExecutionException e) {
                    rid.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                lv6Var = U0;
                a80 a80Var = new a80(this, lv6Var, str2, uri2, j);
                str2 = str2;
                n07Var.u = a80Var;
                Handler handler = vz6Var.l;
                Objects.requireNonNull(handler);
                G.b(new zt4(G, a80Var, (byte) 0), new h50(handler, (byte) 1));
                n07Var.p.K(k46.b(lv6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        lv6Var = U0;
        n07Var.p.K(k46.b(lv6Var, str2, uri2, j, bitmap));
    }

    public final void w(cvb cvbVar) {
        n07 n07Var = (n07) this.e;
        vz6 vz6Var = n07Var.j;
        if (n07Var.l0() && !cvbVar.p()) {
            int i = k46.a;
            ArrayList arrayList = new ArrayList();
            bvb bvbVar = new bvb();
            for (int i2 = 0; i2 < cvbVar.o(); i2++) {
                arrayList.add(cvbVar.m(i2, bvbVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            l07 l07Var = new l07(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((dv6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    l07Var.run();
                } else {
                    v96 O = vz6Var.m.O(bArr);
                    arrayList2.add(O);
                    Handler handler = vz6Var.l;
                    Objects.requireNonNull(handler);
                    O.b(l07Var, new h50(handler, (byte) 1));
                }
            }
            return;
        }
        n07Var.p.P(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, r46 r46Var) {
    }

    @Override
    public final void g(int i, zca zcaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, vi8 vi8Var, ki8 ki8Var, boolean z, boolean z2) {
    }

    public a80(n07 n07Var) {
        this.e = n07Var;
        this.b = lv6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public a80(a80 a80Var, lv6 lv6Var, String str, Uri uri, long j) {
        this.e = a80Var;
        this.b = lv6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public a80(MediaController mediaController, qhc qhcVar, File file, qq6 qq6Var) {
        this.e = mediaController;
        this.b = qhcVar;
        this.c = file;
        this.d = qq6Var;
        this.a = 0L;
    }
}
