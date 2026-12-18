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
public final class u80 implements v07, z05, u87 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public u80(android.content.Context r23, defpackage.uy8 r24, final defpackage.t80 r25, boolean r26, int r27, defpackage.f6c r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u80.<init>(android.content.Context, uy8, t80, boolean, int, f6c):void");
    }

    @Override
    public final void a(int i, mqa mqaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = mqaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        o97 o97Var = ((na7) this.e).p;
        String str = mqaVar.b;
        o97Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((e97) o97Var.a).a.sendSessionEvent(str, bundle);
        } else {
            nn6.k("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, nv8 nv8Var) {
        byte b;
        na7 na7Var = (na7) this.e;
        w97 w97Var = na7Var.j;
        w97Var.t();
        cw8 cw8Var = w97Var.t;
        if (cw8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (na7Var.v != b) {
            na7Var.v = b;
            ((e97) na7Var.p.a).a.setFlags(b | 3);
        }
        na7Var.q0(cw8Var);
    }

    @Override
    public final void g(Throwable th) {
        if (this != ((na7) ((u80) this.e).e).u) {
            return;
        }
        v0e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override
    public final void j(int i, ira iraVar, boolean z, boolean z2, int i2) {
        na7 na7Var = (na7) this.e;
        w97 w97Var = na7Var.j;
        w97Var.t();
        na7Var.q0(w97Var.t);
    }

    public final boolean k() {
        return ((byc) this.b).W;
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        byc bycVar = (byc) this.b;
        if (!bycVar.W) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!bycVar.Y && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            u07 u07Var = (u07) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            byc bycVar2 = u07Var.b;
            boolean z = bycVar2.X;
            if (z) {
                bycVar2.X = false;
            }
            cm.f3(new yz6(mediaController, false, false, u07Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((t80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        e10 e10Var;
        na7 na7Var = (na7) this.e;
        w97 w97Var = na7Var.j;
        w97Var.t();
        cw8 cw8Var = w97Var.t;
        cw8Var.H().getClass();
        o97 o97Var = na7Var.p;
        if (cw8Var.m0(21)) {
            e10Var = cw8Var.F();
        } else {
            e10Var = e10.i;
        }
        ((e97) o97Var.a).a.setPlaybackToLocal(e10Var.b());
    }

    public final void o(g57 g57Var) {
        v();
        na7 na7Var = (na7) this.e;
        o97 o97Var = na7Var.p;
        if (g57Var == null) {
            ((e97) o97Var.a).a.setRatingType(0);
        } else {
            ((e97) o97Var.a).a.setRatingType(je6.e(g57Var.d.i));
        }
        w97 w97Var = na7Var.j;
        w97Var.t();
        na7Var.q0(w97Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        na7 na7Var = (na7) ((u80) this.e).e;
        if (this != na7Var.u) {
            return;
        }
        na7Var.p.U(je6.b((o57) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        w97 w97Var = na7Var.j;
        ovc.c0(w97Var.o, new q97(w97Var, (byte) 0));
    }

    public final void p(int i, cw8 cw8Var) {
        o57 o57Var;
        byte b;
        na7 na7Var = (na7) this.e;
        t(cw8Var.T0());
        if (cw8Var.m0(18)) {
            o57Var = cw8Var.g0();
        } else {
            o57Var = o57.M;
        }
        q(o57Var);
        cw8Var.U0();
        v();
        s(cw8Var.F0());
        r(cw8Var.x0());
        cw8Var.H();
        n();
        if (cw8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (na7Var.v != b) {
            na7Var.v = b;
            ((e97) na7Var.p.a).a.setFlags(b | 3);
        }
        o(cw8Var.S0());
    }

    public final void q(o57 o57Var) {
        na7 na7Var = (na7) this.e;
        o97 o97Var = na7Var.p;
        CharSequence queueTitle = ((z07) ((br4) o97Var.b).b).a.getQueueTitle();
        CharSequence charSequence = o57Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!na7Var.l0()) {
                charSequence = null;
            }
            ((e97) o97Var.a).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        o97 o97Var = ((na7) this.e).p;
        int i2 = je6.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    v0e.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        e97 e97Var = (e97) o97Var.a;
        if (e97Var.j != b) {
            e97Var.j = b;
            synchronized (e97Var.d) {
                int beginBroadcast = e97Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = e97Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((nv5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            v0e.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        o97 o97Var = ((na7) this.e).p;
        int i = je6.a;
        e97 e97Var = (e97) o97Var.a;
        if (e97Var.k != z) {
            e97Var.k = z ? 1 : 0;
            synchronized (e97Var.d) {
                int beginBroadcast = e97Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = e97Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((nv5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            v0e.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(uac uacVar) {
        w(uacVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            cm.f3(new ce(this, i, (byte) 8));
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
        o57 o57Var;
        Uri uri3;
        na7 na7Var = (na7) this.e;
        w97 w97Var = na7Var.j;
        w97Var.t();
        cw8 cw8Var = w97Var.t;
        g57 S0 = cw8Var.S0();
        o57 U0 = cw8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!cw8Var.m0(16) || !cw8Var.P0()) && cw8Var.m0(16)) {
            j2 = cw8Var.getDuration();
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
        if (Objects.equals((o57) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        uj6 L = w97Var.m.L(U0);
        if (L != null) {
            na7Var.u = null;
            if (L.isDone()) {
                try {
                    bitmap = (Bitmap) l9f.a(L);
                } catch (CancellationException | ExecutionException e) {
                    v0e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                o57Var = U0;
                u80 u80Var = new u80(this, o57Var, str2, uri2, j);
                str2 = str2;
                na7Var.u = u80Var;
                Handler handler = w97Var.l;
                Objects.requireNonNull(handler);
                L.b(new a15(L, u80Var, (byte) 0), new b60(handler, (byte) 1));
                na7Var.p.U(je6.b(o57Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        o57Var = U0;
        na7Var.p.U(je6.b(o57Var, str2, uri2, j, bitmap));
    }

    public final void w(uac uacVar) {
        na7 na7Var = (na7) this.e;
        w97 w97Var = na7Var.j;
        if (na7Var.l0() && !uacVar.p()) {
            int i = je6.a;
            ArrayList arrayList = new ArrayList();
            tac tacVar = new tac();
            for (int i2 = 0; i2 < uacVar.o(); i2++) {
                arrayList.add(uacVar.m(i2, tacVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            j37 j37Var = new j37(this, new AtomicInteger(0), arrayList, arrayList2);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((g57) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    j37Var.run();
                } else {
                    uj6 b0 = w97Var.m.b0(bArr);
                    arrayList2.add(b0);
                    Handler handler = w97Var.l;
                    Objects.requireNonNull(handler);
                    b0.b(j37Var, new b60(handler, (byte) 1));
                }
            }
            return;
        }
        na7Var.p.X(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, qe6 qe6Var) {
    }

    @Override
    public final void h(int i, lra lraVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void i(int i, yv8 yv8Var, nv8 nv8Var, boolean z, boolean z2) {
    }

    public u80(na7 na7Var) {
        this.e = na7Var;
        this.b = o57.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public u80(u80 u80Var, o57 o57Var, String str, Uri uri, long j) {
        this.e = u80Var;
        this.b = o57Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public u80(MediaController mediaController, byc bycVar, File file, u07 u07Var) {
        this.e = mediaController;
        this.b = bycVar;
        this.c = file;
        this.d = u07Var;
        this.a = 0L;
    }
}
