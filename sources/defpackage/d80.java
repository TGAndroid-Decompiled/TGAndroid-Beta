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
public final class d80 implements it6, cw4, k17 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public d80(android.content.Context r23, defpackage.cq8 r24, final defpackage.c80 r25, boolean r26, int r27, defpackage.nvb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d80.<init>(android.content.Context, cq8, c80, boolean, int, nvb):void");
    }

    @Override
    public final void a(int i, mga mgaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = mgaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        e27 e27Var = ((e37) this.e).p;
        String str = mgaVar.b;
        e27Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((u17) e27Var.b).a.sendSessionEvent(str, bundle);
        } else {
            eg6.i("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, tm8 tm8Var) {
        byte b;
        e37 e37Var = (e37) this.e;
        m27 m27Var = e37Var.j;
        m27Var.t();
        in8 in8Var = m27Var.t;
        if (in8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (e37Var.v != b) {
            e37Var.v = b;
            ((u17) e37Var.p.b).a.setFlags(b | 3);
        }
        e37Var.q0(in8Var);
    }

    @Override
    public final void i(int i, iha ihaVar, boolean z, boolean z2, int i2) {
        e37 e37Var = (e37) this.e;
        m27 m27Var = e37Var.j;
        m27Var.t();
        e37Var.q0(m27Var.t);
    }

    public final boolean j() {
        return ((lmc) this.b).V;
    }

    @Override
    public final void k(Throwable th) {
        if (this != ((e37) ((d80) this.e).e).u) {
            return;
        }
        vnd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        lmc lmcVar = (lmc) this.b;
        if (!lmcVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!lmcVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            ht6 ht6Var = (ht6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            lmc lmcVar2 = ht6Var.b;
            boolean z = lmcVar2.W;
            if (z) {
                lmcVar2.W = false;
            }
            ul.e3(new es6(mediaController, false, false, ht6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((c80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        t00 t00Var;
        e37 e37Var = (e37) this.e;
        m27 m27Var = e37Var.j;
        m27Var.t();
        in8 in8Var = m27Var.t;
        in8Var.H().getClass();
        e27 e27Var = e37Var.p;
        if (in8Var.m0(21)) {
            t00Var = in8Var.F();
        } else {
            t00Var = t00.i;
        }
        ((u17) e27Var.b).a.setPlaybackToLocal(t00Var.b());
    }

    public final void o(tx6 tx6Var) {
        v();
        e37 e37Var = (e37) this.e;
        e27 e27Var = e37Var.p;
        if (tx6Var == null) {
            ((u17) e27Var.b).a.setRatingType(0);
        } else {
            ((u17) e27Var.b).a.setRatingType(z66.e(tx6Var.d.i));
        }
        m27 m27Var = e37Var.j;
        m27Var.t();
        e37Var.q0(m27Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        e37 e37Var = (e37) ((d80) this.e).e;
        if (this != e37Var.u) {
            return;
        }
        e37Var.p.R(z66.b((by6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        m27 m27Var = e37Var.j;
        dkc.X(m27Var.o, new g27(m27Var, (byte) 0));
    }

    public final void p(int i, in8 in8Var) {
        by6 by6Var;
        byte b;
        e37 e37Var = (e37) this.e;
        t(in8Var.T0());
        if (in8Var.m0(18)) {
            by6Var = in8Var.g0();
        } else {
            by6Var = by6.M;
        }
        q(by6Var);
        in8Var.U0();
        v();
        s(in8Var.F0());
        r(in8Var.x0());
        in8Var.H();
        n();
        if (in8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (e37Var.v != b) {
            e37Var.v = b;
            ((u17) e37Var.p.b).a.setFlags(b | 3);
        }
        o(in8Var.S0());
    }

    public final void q(by6 by6Var) {
        e37 e37Var = (e37) this.e;
        e27 e27Var = e37Var.p;
        CharSequence queueTitle = ((mt6) ((kt4) e27Var.c).b).a.getQueueTitle();
        CharSequence charSequence = by6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!e37Var.l0()) {
                charSequence = null;
            }
            ((u17) e27Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        e27 e27Var = ((e37) this.e).p;
        int i2 = z66.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    vnd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        u17 u17Var = (u17) e27Var.b;
        if (u17Var.j != b) {
            u17Var.j = b;
            synchronized (u17Var.d) {
                int beginBroadcast = u17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = u17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((so5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            vnd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        e27 e27Var = ((e37) this.e).p;
        int i = z66.a;
        u17 u17Var = (u17) e27Var.b;
        if (u17Var.k != z) {
            u17Var.k = z ? 1 : 0;
            synchronized (u17Var.d) {
                int beginBroadcast = u17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = u17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((so5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            vnd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(uzb uzbVar) {
        w(uzbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            ul.e3(new ne(this, i, (byte) 7));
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
        by6 by6Var;
        Uri uri3;
        e37 e37Var = (e37) this.e;
        m27 m27Var = e37Var.j;
        m27Var.t();
        in8 in8Var = m27Var.t;
        tx6 S0 = in8Var.S0();
        by6 U0 = in8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!in8Var.m0(16) || !in8Var.P0()) && in8Var.m0(16)) {
            j2 = in8Var.getDuration();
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
        if (Objects.equals((by6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        lc6 F = m27Var.m.F(U0);
        if (F != null) {
            e37Var.u = null;
            if (F.isDone()) {
                try {
                    bitmap = (Bitmap) yve.a(F);
                } catch (CancellationException | ExecutionException e) {
                    vnd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                by6Var = U0;
                d80 d80Var = new d80(this, by6Var, str2, uri2, j);
                str2 = str2;
                e37Var.u = d80Var;
                Handler handler = m27Var.l;
                Objects.requireNonNull(handler);
                F.b(new dw4(F, d80Var, (byte) 0), new k50(handler, (byte) 1));
                e37Var.p.R(z66.b(by6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        by6Var = U0;
        e37Var.p.R(z66.b(by6Var, str2, uri2, j, bitmap));
    }

    public final void w(uzb uzbVar) {
        e37 e37Var = (e37) this.e;
        m27 m27Var = e37Var.j;
        if (e37Var.l0() && !uzbVar.p()) {
            int i = z66.a;
            ArrayList arrayList = new ArrayList();
            tzb tzbVar = new tzb();
            for (int i2 = 0; i2 < uzbVar.o(); i2++) {
                arrayList.add(uzbVar.m(i2, tzbVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            c37 c37Var = new c37(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((tx6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    c37Var.run();
                } else {
                    lc6 O = m27Var.m.O(bArr);
                    arrayList2.add(O);
                    Handler handler = m27Var.l;
                    Objects.requireNonNull(handler);
                    O.b(c37Var, new k50(handler, (byte) 1));
                }
            }
            return;
        }
        e37Var.p.U(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, g76 g76Var) {
    }

    @Override
    public final void g(int i, lha lhaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, en8 en8Var, tm8 tm8Var, boolean z, boolean z2) {
    }

    public d80(e37 e37Var) {
        this.e = e37Var;
        this.b = by6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public d80(d80 d80Var, by6 by6Var, String str, Uri uri, long j) {
        this.e = d80Var;
        this.b = by6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public d80(MediaController mediaController, lmc lmcVar, File file, ht6 ht6Var) {
        this.e = mediaController;
        this.b = lmcVar;
        this.c = file;
        this.d = ht6Var;
        this.a = 0L;
    }
}
