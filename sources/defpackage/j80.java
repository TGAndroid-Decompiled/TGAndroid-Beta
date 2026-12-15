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
public final class j80 implements zu6, uw4, z27 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public j80(android.content.Context r23, defpackage.as8 r24, final defpackage.i80 r25, boolean r26, int r27, defpackage.yxb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j80.<init>(android.content.Context, as8, i80, boolean, int, yxb):void");
    }

    @Override
    public final void a(int i, mia miaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = miaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        u37 u37Var = ((u47) this.e).p;
        String str = miaVar.b;
        u37Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((k37) u37Var.b).a.sendSessionEvent(str, bundle);
        } else {
            gi6.j("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, to8 to8Var) {
        byte b;
        u47 u47Var = (u47) this.e;
        d47 d47Var = u47Var.j;
        d47Var.t();
        ip8 ip8Var = d47Var.t;
        if (ip8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (u47Var.v != b) {
            u47Var.v = b;
            ((k37) u47Var.p.b).a.setFlags(b | 3);
        }
        u47Var.q0(ip8Var);
    }

    @Override
    public final void i(int i, ija ijaVar, boolean z, boolean z2, int i2) {
        u47 u47Var = (u47) this.e;
        d47 d47Var = u47Var.j;
        d47Var.t();
        u47Var.q0(d47Var.t);
    }

    public final boolean j() {
        return ((xoc) this.b).V;
    }

    public final void k(long j, float f) {
        long j2;
        File file = (File) this.c;
        xoc xocVar = (xoc) this.b;
        if (!xocVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!xocVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            yu6 yu6Var = (yu6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.K1;
            xoc xocVar2 = yu6Var.b;
            boolean z = xocVar2.W;
            if (z) {
                xocVar2.W = false;
            }
            bm.f3(new au6(mediaController, false, false, yu6Var, file, f, 0L, z, j2));
        }
    }

    @Override
    public final void l(Throwable th) {
        if (this != ((u47) ((j80) this.e).e).u) {
            return;
        }
        jqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void m() {
        ((i80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        y00 y00Var;
        u47 u47Var = (u47) this.e;
        d47 d47Var = u47Var.j;
        d47Var.t();
        ip8 ip8Var = d47Var.t;
        ip8Var.H().getClass();
        u37 u37Var = u47Var.p;
        if (ip8Var.m0(21)) {
            y00Var = ip8Var.F();
        } else {
            y00Var = y00.i;
        }
        ((k37) u37Var.b).a.setPlaybackToLocal(y00Var.b());
    }

    public final void o(kz6 kz6Var) {
        v();
        u47 u47Var = (u47) this.e;
        u37 u37Var = u47Var.p;
        if (kz6Var == null) {
            ((k37) u37Var.b).a.setRatingType(0);
        } else {
            ((k37) u37Var.b).a.setRatingType(c96.e(kz6Var.d.i));
        }
        d47 d47Var = u47Var.j;
        d47Var.t();
        u47Var.q0(d47Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        u47 u47Var = (u47) ((j80) this.e).e;
        if (this != u47Var.u) {
            return;
        }
        u47Var.p.R(c96.b((sz6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        d47 d47Var = u47Var.j;
        nmc.X(d47Var.o, new w37(d47Var, (byte) 0));
    }

    public final void p(int i, ip8 ip8Var) {
        sz6 sz6Var;
        byte b;
        u47 u47Var = (u47) this.e;
        t(ip8Var.T0());
        if (ip8Var.m0(18)) {
            sz6Var = ip8Var.g0();
        } else {
            sz6Var = sz6.M;
        }
        q(sz6Var);
        ip8Var.U0();
        v();
        s(ip8Var.F0());
        r(ip8Var.x0());
        ip8Var.H();
        n();
        if (ip8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (u47Var.v != b) {
            u47Var.v = b;
            ((k37) u47Var.p.b).a.setFlags(b | 3);
        }
        o(ip8Var.S0());
    }

    public final void q(sz6 sz6Var) {
        u47 u47Var = (u47) this.e;
        u37 u37Var = u47Var.p;
        CharSequence queueTitle = ((dv6) ((wl4) u37Var.c).b).a.getQueueTitle();
        CharSequence charSequence = sz6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!u47Var.l0()) {
                charSequence = null;
            }
            ((k37) u37Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        u37 u37Var = ((u47) this.e).p;
        int i2 = c96.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    jqd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        k37 k37Var = (k37) u37Var.b;
        if (k37Var.j != b) {
            k37Var.j = b;
            synchronized (k37Var.d) {
                int beginBroadcast = k37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = k37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((sq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            jqd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        u37 u37Var = ((u47) this.e).p;
        int i = c96.a;
        k37 k37Var = (k37) u37Var.b;
        if (k37Var.k != z) {
            k37Var.k = z ? 1 : 0;
            synchronized (k37Var.d) {
                int beginBroadcast = k37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = k37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((sq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            jqd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(h2c h2cVar) {
        w(h2cVar);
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
        sz6 sz6Var;
        Uri uri3;
        u47 u47Var = (u47) this.e;
        d47 d47Var = u47Var.j;
        d47Var.t();
        ip8 ip8Var = d47Var.t;
        kz6 S0 = ip8Var.S0();
        sz6 U0 = ip8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!ip8Var.m0(16) || !ip8Var.P0()) && ip8Var.m0(16)) {
            j2 = ip8Var.getDuration();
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
        if (Objects.equals((sz6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        ne6 H = d47Var.m.H(U0);
        if (H != null) {
            u47Var.u = null;
            if (H.isDone()) {
                try {
                    bitmap = (Bitmap) nye.a(H);
                } catch (CancellationException | ExecutionException e) {
                    jqd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                sz6Var = U0;
                j80 j80Var = new j80(this, sz6Var, str2, uri2, j);
                str2 = str2;
                u47Var.u = j80Var;
                Handler handler = d47Var.l;
                Objects.requireNonNull(handler);
                H.b(new vw4(H, j80Var, (byte) 0), new q50(handler, (byte) 1));
                u47Var.p.R(c96.b(sz6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        sz6Var = U0;
        u47Var.p.R(c96.b(sz6Var, str2, uri2, j, bitmap));
    }

    public final void w(h2c h2cVar) {
        u47 u47Var = (u47) this.e;
        d47 d47Var = u47Var.j;
        if (u47Var.l0() && !h2cVar.p()) {
            int i = c96.a;
            ArrayList arrayList = new ArrayList();
            g2c g2cVar = new g2c();
            for (int i2 = 0; i2 < h2cVar.o(); i2++) {
                arrayList.add(h2cVar.m(i2, g2cVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            x37 x37Var = new x37(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((kz6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    x37Var.run();
                } else {
                    ne6 N = d47Var.m.N(bArr);
                    arrayList2.add(N);
                    Handler handler = d47Var.l;
                    Objects.requireNonNull(handler);
                    N.b(x37Var, new q50(handler, (byte) 1));
                }
            }
            return;
        }
        u47Var.p.U(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, j96 j96Var) {
    }

    @Override
    public final void g(int i, mja mjaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, ep8 ep8Var, to8 to8Var, boolean z, boolean z2) {
    }

    public j80(u47 u47Var) {
        this.e = u47Var;
        this.b = sz6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public j80(j80 j80Var, sz6 sz6Var, String str, Uri uri, long j) {
        this.e = j80Var;
        this.b = sz6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public j80(MediaController mediaController, xoc xocVar, File file, yu6 yu6Var) {
        this.e = mediaController;
        this.b = xocVar;
        this.c = file;
        this.d = yu6Var;
        this.a = 0L;
    }
}
