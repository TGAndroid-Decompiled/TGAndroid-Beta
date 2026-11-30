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
public final class a70 implements ar6, yt4, bz6 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public a70(android.content.Context r23, defpackage.rm8 r24, final defpackage.z60 r25, boolean r26, int r27, defpackage.trb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a70.<init>(android.content.Context, rm8, z60, boolean, int, trb):void");
    }

    @Override
    public final void a(int i, ada adaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = adaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        vz6 vz6Var = ((v07) this.e).p;
        String str = adaVar.b;
        vz6Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((lz6) vz6Var.b).a.sendSessionEvent(str, bundle);
        } else {
            wd6.i("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, jj8 jj8Var) {
        byte b;
        v07 v07Var = (v07) this.e;
        d07 d07Var = v07Var.j;
        d07Var.t();
        yj8 yj8Var = d07Var.t;
        if (yj8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (v07Var.v != b) {
            v07Var.v = b;
            ((lz6) v07Var.p.b).a.setFlags(b | 3);
        }
        v07Var.q0(yj8Var);
    }

    @Override
    public final void i(int i, wda wdaVar, boolean z, boolean z2, int i2) {
        v07 v07Var = (v07) this.e;
        d07 d07Var = v07Var.j;
        d07Var.t();
        v07Var.q0(d07Var.t);
    }

    @Override
    public final void j(Throwable th) {
        if (this != ((v07) ((a70) this.e).e).u) {
            return;
        }
        xjd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final boolean k() {
        return ((nic) this.b).V;
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        nic nicVar = (nic) this.b;
        if (!nicVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!nicVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            zq6 zq6Var = (zq6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            nic nicVar2 = zq6Var.b;
            boolean z = nicVar2.W;
            if (z) {
                nicVar2.W = false;
            }
            hl.d3(new wp6(mediaController, false, false, zq6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((z60) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        nz nzVar;
        v07 v07Var = (v07) this.e;
        d07 d07Var = v07Var.j;
        d07Var.t();
        yj8 yj8Var = d07Var.t;
        yj8Var.H().getClass();
        vz6 vz6Var = v07Var.p;
        if (yj8Var.m0(21)) {
            nzVar = yj8Var.F();
        } else {
            nzVar = nz.i;
        }
        ((lz6) vz6Var.b).a.setPlaybackToLocal(nzVar.b());
    }

    public final void o(lv6 lv6Var) {
        v();
        v07 v07Var = (v07) this.e;
        vz6 vz6Var = v07Var.p;
        if (lv6Var == null) {
            ((lz6) vz6Var.b).a.setRatingType(0);
        } else {
            ((lz6) vz6Var.b).a.setRatingType(s46.e(lv6Var.d.i));
        }
        d07 d07Var = v07Var.j;
        d07Var.t();
        v07Var.q0(d07Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        v07 v07Var = (v07) ((a70) this.e).e;
        if (this != v07Var.u) {
            return;
        }
        v07Var.p.M(s46.b((tv6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        d07 d07Var = v07Var.j;
        egc.X(d07Var.o, new xz6(d07Var, (byte) 0));
    }

    public final void p(int i, yj8 yj8Var) {
        tv6 tv6Var;
        byte b;
        v07 v07Var = (v07) this.e;
        t(yj8Var.T0());
        if (yj8Var.m0(18)) {
            tv6Var = yj8Var.g0();
        } else {
            tv6Var = tv6.M;
        }
        q(tv6Var);
        yj8Var.U0();
        v();
        s(yj8Var.F0());
        r(yj8Var.x0());
        yj8Var.H();
        n();
        if (yj8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (v07Var.v != b) {
            v07Var.v = b;
            ((lz6) v07Var.p.b).a.setFlags(b | 3);
        }
        o(yj8Var.S0());
    }

    public final void q(tv6 tv6Var) {
        v07 v07Var = (v07) this.e;
        vz6 vz6Var = v07Var.p;
        CharSequence queueTitle = ((er6) ((bj4) vz6Var.c).b).a.getQueueTitle();
        CharSequence charSequence = tv6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!v07Var.l0()) {
                charSequence = null;
            }
            ((lz6) vz6Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        vz6 vz6Var = ((v07) this.e).p;
        int i2 = s46.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    xjd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        lz6 lz6Var = (lz6) vz6Var.b;
        if (lz6Var.j != b) {
            lz6Var.j = b;
            synchronized (lz6Var.d) {
                int beginBroadcast = lz6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = lz6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((mm5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            xjd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        vz6 vz6Var = ((v07) this.e).p;
        int i = s46.a;
        lz6 lz6Var = (lz6) vz6Var.b;
        if (lz6Var.k != z) {
            lz6Var.k = z ? 1 : 0;
            synchronized (lz6Var.d) {
                int beginBroadcast = lz6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = lz6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((mm5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            xjd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(xvb xvbVar) {
        w(xvbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            hl.d3(new zd(this, i, (byte) 7));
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
        tv6 tv6Var;
        Uri uri3;
        v07 v07Var = (v07) this.e;
        d07 d07Var = v07Var.j;
        d07Var.t();
        yj8 yj8Var = d07Var.t;
        lv6 S0 = yj8Var.S0();
        tv6 U0 = yj8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!yj8Var.m0(16) || !yj8Var.P0()) && yj8Var.m0(16)) {
            j2 = yj8Var.getDuration();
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
        if (Objects.equals((tv6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        da6 I = d07Var.m.I(U0);
        if (I != null) {
            v07Var.u = null;
            if (I.isDone()) {
                try {
                    bitmap = (Bitmap) zre.a(I);
                } catch (CancellationException | ExecutionException e) {
                    xjd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                tv6Var = U0;
                a70 a70Var = new a70(this, tv6Var, str2, uri2, j);
                str2 = str2;
                v07Var.u = a70Var;
                Handler handler = d07Var.l;
                Objects.requireNonNull(handler);
                I.b(new zt4(I, a70Var, (byte) 0), new h40(handler, (byte) 1));
                v07Var.p.M(s46.b(tv6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        tv6Var = U0;
        v07Var.p.M(s46.b(tv6Var, str2, uri2, j, bitmap));
    }

    public final void w(xvb xvbVar) {
        v07 v07Var = (v07) this.e;
        d07 d07Var = v07Var.j;
        if (v07Var.l0() && !xvbVar.p()) {
            int i = s46.a;
            ArrayList arrayList = new ArrayList();
            wvb wvbVar = new wvb();
            for (int i2 = 0; i2 < xvbVar.o(); i2++) {
                arrayList.add(xvbVar.m(i2, wvbVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            t07 t07Var = new t07(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((lv6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    t07Var.run();
                } else {
                    da6 R = d07Var.m.R(bArr);
                    arrayList2.add(R);
                    Handler handler = d07Var.l;
                    Objects.requireNonNull(handler);
                    R.b(t07Var, new h40(handler, (byte) 1));
                }
            }
            return;
        }
        v07Var.p.P(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, z46 z46Var) {
    }

    @Override
    public final void g(int i, zda zdaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, uj8 uj8Var, jj8 jj8Var, boolean z, boolean z2) {
    }

    public a70(v07 v07Var) {
        this.e = v07Var;
        this.b = tv6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public a70(a70 a70Var, tv6 tv6Var, String str, Uri uri, long j) {
        this.e = a70Var;
        this.b = tv6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public a70(MediaController mediaController, nic nicVar, File file, zq6 zq6Var) {
        this.e = mediaController;
        this.b = nicVar;
        this.c = file;
        this.d = zq6Var;
        this.a = 0L;
    }
}
