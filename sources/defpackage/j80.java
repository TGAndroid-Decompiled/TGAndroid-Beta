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
public final class j80 implements av6, vw4, a37 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public j80(android.content.Context r23, defpackage.bs8 r24, final defpackage.i80 r25, boolean r26, int r27, defpackage.ayb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j80.<init>(android.content.Context, bs8, i80, boolean, int, ayb):void");
    }

    @Override
    public final void a(int i, nia niaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = niaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        v37 v37Var = ((v47) this.e).p;
        String str = niaVar.b;
        v37Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((l37) v37Var.b).a.sendSessionEvent(str, bundle);
        } else {
            hi6.j("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, uo8 uo8Var) {
        byte b;
        v47 v47Var = (v47) this.e;
        e47 e47Var = v47Var.j;
        e47Var.t();
        jp8 jp8Var = e47Var.t;
        if (jp8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (v47Var.v != b) {
            v47Var.v = b;
            ((l37) v47Var.p.b).a.setFlags(b | 3);
        }
        v47Var.q0(jp8Var);
    }

    @Override
    public final void i(int i, jja jjaVar, boolean z, boolean z2, int i2) {
        v47 v47Var = (v47) this.e;
        e47 e47Var = v47Var.j;
        e47Var.t();
        v47Var.q0(e47Var.t);
    }

    public final boolean j() {
        return ((zoc) this.b).V;
    }

    public final void k(long j, float f) {
        long j2;
        File file = (File) this.c;
        zoc zocVar = (zoc) this.b;
        if (!zocVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!zocVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            zu6 zu6Var = (zu6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.K1;
            zoc zocVar2 = zu6Var.b;
            boolean z = zocVar2.W;
            if (z) {
                zocVar2.W = false;
            }
            bm.f3(new bu6(mediaController, false, false, zu6Var, file, f, 0L, z, j2));
        }
    }

    @Override
    public final void l(Throwable th) {
        if (this != ((v47) ((j80) this.e).e).u) {
            return;
        }
        lqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void m() {
        ((i80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        y00 y00Var;
        v47 v47Var = (v47) this.e;
        e47 e47Var = v47Var.j;
        e47Var.t();
        jp8 jp8Var = e47Var.t;
        jp8Var.H().getClass();
        v37 v37Var = v47Var.p;
        if (jp8Var.m0(21)) {
            y00Var = jp8Var.F();
        } else {
            y00Var = y00.i;
        }
        ((l37) v37Var.b).a.setPlaybackToLocal(y00Var.b());
    }

    public final void o(lz6 lz6Var) {
        v();
        v47 v47Var = (v47) this.e;
        v37 v37Var = v47Var.p;
        if (lz6Var == null) {
            ((l37) v37Var.b).a.setRatingType(0);
        } else {
            ((l37) v37Var.b).a.setRatingType(d96.e(lz6Var.d.i));
        }
        e47 e47Var = v47Var.j;
        e47Var.t();
        v47Var.q0(e47Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        v47 v47Var = (v47) ((j80) this.e).e;
        if (this != v47Var.u) {
            return;
        }
        v47Var.p.R(d96.b((tz6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        e47 e47Var = v47Var.j;
        pmc.X(e47Var.o, new x37(e47Var, (byte) 0));
    }

    public final void p(int i, jp8 jp8Var) {
        tz6 tz6Var;
        byte b;
        v47 v47Var = (v47) this.e;
        t(jp8Var.T0());
        if (jp8Var.m0(18)) {
            tz6Var = jp8Var.g0();
        } else {
            tz6Var = tz6.M;
        }
        q(tz6Var);
        jp8Var.U0();
        v();
        s(jp8Var.F0());
        r(jp8Var.x0());
        jp8Var.H();
        n();
        if (jp8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (v47Var.v != b) {
            v47Var.v = b;
            ((l37) v47Var.p.b).a.setFlags(b | 3);
        }
        o(jp8Var.S0());
    }

    public final void q(tz6 tz6Var) {
        v47 v47Var = (v47) this.e;
        v37 v37Var = v47Var.p;
        CharSequence queueTitle = ((ev6) ((xl4) v37Var.c).b).a.getQueueTitle();
        CharSequence charSequence = tz6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!v47Var.l0()) {
                charSequence = null;
            }
            ((l37) v37Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        v37 v37Var = ((v47) this.e).p;
        int i2 = d96.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    lqd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        l37 l37Var = (l37) v37Var.b;
        if (l37Var.j != b) {
            l37Var.j = b;
            synchronized (l37Var.d) {
                int beginBroadcast = l37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = l37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((tq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            lqd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        v37 v37Var = ((v47) this.e).p;
        int i = d96.a;
        l37 l37Var = (l37) v37Var.b;
        if (l37Var.k != z) {
            l37Var.k = z ? 1 : 0;
            synchronized (l37Var.d) {
                int beginBroadcast = l37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = l37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((tq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            lqd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(j2c j2cVar) {
        w(j2cVar);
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
        tz6 tz6Var;
        Uri uri3;
        v47 v47Var = (v47) this.e;
        e47 e47Var = v47Var.j;
        e47Var.t();
        jp8 jp8Var = e47Var.t;
        lz6 S0 = jp8Var.S0();
        tz6 U0 = jp8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!jp8Var.m0(16) || !jp8Var.P0()) && jp8Var.m0(16)) {
            j2 = jp8Var.getDuration();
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
        if (Objects.equals((tz6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        oe6 H = e47Var.m.H(U0);
        if (H != null) {
            v47Var.u = null;
            if (H.isDone()) {
                try {
                    bitmap = (Bitmap) pye.a(H);
                } catch (CancellationException | ExecutionException e) {
                    lqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                tz6Var = U0;
                j80 j80Var = new j80(this, tz6Var, str2, uri2, j);
                str2 = str2;
                v47Var.u = j80Var;
                Handler handler = e47Var.l;
                Objects.requireNonNull(handler);
                H.b(new ww4(H, j80Var, (byte) 0), new q50(handler, (byte) 1));
                v47Var.p.R(d96.b(tz6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        tz6Var = U0;
        v47Var.p.R(d96.b(tz6Var, str2, uri2, j, bitmap));
    }

    public final void w(j2c j2cVar) {
        v47 v47Var = (v47) this.e;
        e47 e47Var = v47Var.j;
        if (v47Var.l0() && !j2cVar.p()) {
            int i = d96.a;
            ArrayList arrayList = new ArrayList();
            i2c i2cVar = new i2c();
            for (int i2 = 0; i2 < j2cVar.o(); i2++) {
                arrayList.add(j2cVar.m(i2, i2cVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            y37 y37Var = new y37(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((lz6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    y37Var.run();
                } else {
                    oe6 N = e47Var.m.N(bArr);
                    arrayList2.add(N);
                    Handler handler = e47Var.l;
                    Objects.requireNonNull(handler);
                    N.b(y37Var, new q50(handler, (byte) 1));
                }
            }
            return;
        }
        v47Var.p.U(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, k96 k96Var) {
    }

    @Override
    public final void g(int i, nja njaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, fp8 fp8Var, uo8 uo8Var, boolean z, boolean z2) {
    }

    public j80(v47 v47Var) {
        this.e = v47Var;
        this.b = tz6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public j80(j80 j80Var, tz6 tz6Var, String str, Uri uri, long j) {
        this.e = j80Var;
        this.b = tz6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public j80(MediaController mediaController, zoc zocVar, File file, zu6 zu6Var) {
        this.e = mediaController;
        this.b = zocVar;
        this.c = file;
        this.d = zu6Var;
        this.a = 0L;
    }
}
