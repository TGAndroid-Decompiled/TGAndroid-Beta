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
public final class i80 implements nu6, hw4, o27 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public i80(android.content.Context r23, defpackage.hr8 r24, final defpackage.h80 r25, boolean r26, int r27, defpackage.iwb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i80.<init>(android.content.Context, hr8, h80, boolean, int, iwb):void");
    }

    @Override
    public final void a(int i, hha hhaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = hhaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        i37 i37Var = ((i47) this.e).p;
        String str = hhaVar.b;
        i37Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((y27) i37Var.b).a.sendSessionEvent(str, bundle);
        } else {
            jh6.j("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, ao8 ao8Var) {
        byte b;
        i47 i47Var = (i47) this.e;
        q37 q37Var = i47Var.j;
        q37Var.t();
        po8 po8Var = q37Var.t;
        if (po8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (i47Var.v != b) {
            i47Var.v = b;
            ((y27) i47Var.p.b).a.setFlags(b | 3);
        }
        i47Var.q0(po8Var);
    }

    @Override
    public final void i(int i, dia diaVar, boolean z, boolean z2, int i2) {
        i47 i47Var = (i47) this.e;
        q37 q37Var = i47Var.j;
        q37Var.t();
        i47Var.q0(q37Var.t);
    }

    public final boolean j() {
        return ((gnc) this.b).V;
    }

    @Override
    public final void k(Throwable th) {
        if (this != ((i47) ((i80) this.e).e).u) {
            return;
        }
        ood.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        gnc gncVar = (gnc) this.b;
        if (!gncVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!gncVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            mu6 mu6Var = (mu6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            gnc gncVar2 = mu6Var.b;
            boolean z = gncVar2.W;
            if (z) {
                gncVar2.W = false;
            }
            bm.f3(new jt6(mediaController, false, false, mu6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((h80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        y00 y00Var;
        i47 i47Var = (i47) this.e;
        q37 q37Var = i47Var.j;
        q37Var.t();
        po8 po8Var = q37Var.t;
        po8Var.H().getClass();
        i37 i37Var = i47Var.p;
        if (po8Var.m0(21)) {
            y00Var = po8Var.F();
        } else {
            y00Var = y00.i;
        }
        ((y27) i37Var.b).a.setPlaybackToLocal(y00Var.b());
    }

    public final void o(yy6 yy6Var) {
        v();
        i47 i47Var = (i47) this.e;
        i37 i37Var = i47Var.p;
        if (yy6Var == null) {
            ((y27) i37Var.b).a.setRatingType(0);
        } else {
            ((y27) i37Var.b).a.setRatingType(g86.e(yy6Var.d.i));
        }
        q37 q37Var = i47Var.j;
        q37Var.t();
        i47Var.q0(q37Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        i47 i47Var = (i47) ((i80) this.e).e;
        if (this != i47Var.u) {
            return;
        }
        i47Var.p.R(g86.b((gz6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        q37 q37Var = i47Var.j;
        wkc.X(q37Var.o, new k37(q37Var, (byte) 0));
    }

    public final void p(int i, po8 po8Var) {
        gz6 gz6Var;
        byte b;
        i47 i47Var = (i47) this.e;
        t(po8Var.T0());
        if (po8Var.m0(18)) {
            gz6Var = po8Var.g0();
        } else {
            gz6Var = gz6.M;
        }
        q(gz6Var);
        po8Var.U0();
        v();
        s(po8Var.F0());
        r(po8Var.x0());
        po8Var.H();
        n();
        if (po8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (i47Var.v != b) {
            i47Var.v = b;
            ((y27) i47Var.p.b).a.setFlags(b | 3);
        }
        o(po8Var.S0());
    }

    public final void q(gz6 gz6Var) {
        i47 i47Var = (i47) this.e;
        i37 i37Var = i47Var.p;
        CharSequence queueTitle = ((ru6) ((wr3) i37Var.c).b).a.getQueueTitle();
        CharSequence charSequence = gz6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!i47Var.l0()) {
                charSequence = null;
            }
            ((y27) i37Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        i37 i37Var = ((i47) this.e).p;
        int i2 = g86.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ood.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        y27 y27Var = (y27) i37Var.b;
        if (y27Var.j != b) {
            y27Var.j = b;
            synchronized (y27Var.d) {
                int beginBroadcast = y27Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = y27Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((wp5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            ood.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        i37 i37Var = ((i47) this.e).p;
        int i = g86.a;
        y27 y27Var = (y27) i37Var.b;
        if (y27Var.k != z) {
            y27Var.k = z ? 1 : 0;
            synchronized (y27Var.d) {
                int beginBroadcast = y27Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = y27Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((wp5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            ood.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(o0c o0cVar) {
        w(o0cVar);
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
        gz6 gz6Var;
        Uri uri3;
        i47 i47Var = (i47) this.e;
        q37 q37Var = i47Var.j;
        q37Var.t();
        po8 po8Var = q37Var.t;
        yy6 S0 = po8Var.S0();
        gz6 U0 = po8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!po8Var.m0(16) || !po8Var.P0()) && po8Var.m0(16)) {
            j2 = po8Var.getDuration();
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
        if (Objects.equals((gz6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        qd6 F = q37Var.m.F(U0);
        if (F != null) {
            i47Var.u = null;
            if (F.isDone()) {
                try {
                    bitmap = (Bitmap) rwe.a(F);
                } catch (CancellationException | ExecutionException e) {
                    ood.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                gz6Var = U0;
                i80 i80Var = new i80(this, gz6Var, str2, uri2, j);
                str2 = str2;
                i47Var.u = i80Var;
                Handler handler = q37Var.l;
                Objects.requireNonNull(handler);
                F.b(new iw4(F, i80Var, (byte) 0), new p50(handler, (byte) 1));
                i47Var.p.R(g86.b(gz6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        gz6Var = U0;
        i47Var.p.R(g86.b(gz6Var, str2, uri2, j, bitmap));
    }

    public final void w(o0c o0cVar) {
        i47 i47Var = (i47) this.e;
        q37 q37Var = i47Var.j;
        if (i47Var.l0() && !o0cVar.p()) {
            int i = g86.a;
            ArrayList arrayList = new ArrayList();
            n0c n0cVar = new n0c();
            for (int i2 = 0; i2 < o0cVar.o(); i2++) {
                arrayList.add(o0cVar.m(i2, n0cVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            g47 g47Var = new g47(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((yy6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    g47Var.run();
                } else {
                    qd6 Q = q37Var.m.Q(bArr);
                    arrayList2.add(Q);
                    Handler handler = q37Var.l;
                    Objects.requireNonNull(handler);
                    Q.b(g47Var, new p50(handler, (byte) 1));
                }
            }
            return;
        }
        i47Var.p.U(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, n86 n86Var) {
    }

    @Override
    public final void g(int i, gia giaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, lo8 lo8Var, ao8 ao8Var, boolean z, boolean z2) {
    }

    public i80(i47 i47Var) {
        this.e = i47Var;
        this.b = gz6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public i80(i80 i80Var, gz6 gz6Var, String str, Uri uri, long j) {
        this.e = i80Var;
        this.b = gz6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public i80(MediaController mediaController, gnc gncVar, File file, mu6 mu6Var) {
        this.e = mediaController;
        this.b = gncVar;
        this.c = file;
        this.d = mu6Var;
        this.a = 0L;
    }
}
