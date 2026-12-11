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
public final class i80 implements bu6, fw4, c27 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public i80(android.content.Context r23, defpackage.xq8 r24, final defpackage.h80 r25, boolean r26, int r27, defpackage.ewb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i80.<init>(android.content.Context, xq8, h80, boolean, int, ewb):void");
    }

    @Override
    public final void a(int i, zga zgaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = zgaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        w27 w27Var = ((w37) this.e).p;
        String str = zgaVar.b;
        w27Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((m27) w27Var.b).a.sendSessionEvent(str, bundle);
        } else {
            ih6.i("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, qn8 qn8Var) {
        byte b;
        w37 w37Var = (w37) this.e;
        e37 e37Var = w37Var.j;
        e37Var.t();
        fo8 fo8Var = e37Var.t;
        if (fo8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (w37Var.v != b) {
            w37Var.v = b;
            ((m27) w37Var.p.b).a.setFlags(b | 3);
        }
        w37Var.q0(fo8Var);
    }

    @Override
    public final void i(int i, vha vhaVar, boolean z, boolean z2, int i2) {
        w37 w37Var = (w37) this.e;
        e37 e37Var = w37Var.j;
        e37Var.t();
        w37Var.q0(e37Var.t);
    }

    public final boolean j() {
        return ((wmc) this.b).V;
    }

    @Override
    public final void k(Throwable th) {
        if (this != ((w37) ((i80) this.e).e).u) {
            return;
        }
        hod.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        wmc wmcVar = (wmc) this.b;
        if (!wmcVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!wmcVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            au6 au6Var = (au6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.J1;
            wmc wmcVar2 = au6Var.b;
            boolean z = wmcVar2.W;
            if (z) {
                wmcVar2.W = false;
            }
            am.f3(new bt6(mediaController, false, false, au6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((h80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        x00 x00Var;
        w37 w37Var = (w37) this.e;
        e37 e37Var = w37Var.j;
        e37Var.t();
        fo8 fo8Var = e37Var.t;
        fo8Var.H().getClass();
        w27 w27Var = w37Var.p;
        if (fo8Var.m0(21)) {
            x00Var = fo8Var.F();
        } else {
            x00Var = x00.i;
        }
        ((m27) w27Var.b).a.setPlaybackToLocal(x00Var.b());
    }

    public final void o(my6 my6Var) {
        v();
        w37 w37Var = (w37) this.e;
        w27 w27Var = w37Var.p;
        if (my6Var == null) {
            ((m27) w27Var.b).a.setRatingType(0);
        } else {
            ((m27) w27Var.b).a.setRatingType(e86.e(my6Var.d.i));
        }
        e37 e37Var = w37Var.j;
        e37Var.t();
        w37Var.q0(e37Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        w37 w37Var = (w37) ((i80) this.e).e;
        if (this != w37Var.u) {
            return;
        }
        w37Var.p.Q(e86.b((uy6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        e37 e37Var = w37Var.j;
        nkc.X(e37Var.o, new y27(e37Var, (byte) 0));
    }

    public final void p(int i, fo8 fo8Var) {
        uy6 uy6Var;
        byte b;
        w37 w37Var = (w37) this.e;
        t(fo8Var.T0());
        if (fo8Var.m0(18)) {
            uy6Var = fo8Var.g0();
        } else {
            uy6Var = uy6.M;
        }
        q(uy6Var);
        fo8Var.U0();
        v();
        s(fo8Var.F0());
        r(fo8Var.x0());
        fo8Var.H();
        n();
        if (fo8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (w37Var.v != b) {
            w37Var.v = b;
            ((m27) w37Var.p.b).a.setFlags(b | 3);
        }
        o(fo8Var.S0());
    }

    public final void q(uy6 uy6Var) {
        w37 w37Var = (w37) this.e;
        w27 w27Var = w37Var.p;
        CharSequence queueTitle = ((fu6) ((dd3) w27Var.c).b).a.getQueueTitle();
        CharSequence charSequence = uy6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!w37Var.l0()) {
                charSequence = null;
            }
            ((m27) w27Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        w27 w27Var = ((w37) this.e).p;
        int i2 = e86.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    hod.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        m27 m27Var = (m27) w27Var.b;
        if (m27Var.j != b) {
            m27Var.j = b;
            synchronized (m27Var.d) {
                int beginBroadcast = m27Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = m27Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((vp5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            hod.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        w27 w27Var = ((w37) this.e).p;
        int i = e86.a;
        m27 m27Var = (m27) w27Var.b;
        if (m27Var.k != z) {
            m27Var.k = z ? 1 : 0;
            synchronized (m27Var.d) {
                int beginBroadcast = m27Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = m27Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((vp5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            hod.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(j0c j0cVar) {
        w(j0cVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            am.f3(new ae(this, i, (byte) 8));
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
        uy6 uy6Var;
        Uri uri3;
        w37 w37Var = (w37) this.e;
        e37 e37Var = w37Var.j;
        e37Var.t();
        fo8 fo8Var = e37Var.t;
        my6 S0 = fo8Var.S0();
        uy6 U0 = fo8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!fo8Var.m0(16) || !fo8Var.P0()) && fo8Var.m0(16)) {
            j2 = fo8Var.getDuration();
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
        if (Objects.equals((uy6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        pd6 F = e37Var.m.F(U0);
        if (F != null) {
            w37Var.u = null;
            if (F.isDone()) {
                try {
                    bitmap = (Bitmap) jwe.a(F);
                } catch (CancellationException | ExecutionException e) {
                    hod.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                uy6Var = U0;
                i80 i80Var = new i80(this, uy6Var, str2, uri2, j);
                str2 = str2;
                w37Var.u = i80Var;
                Handler handler = e37Var.l;
                Objects.requireNonNull(handler);
                F.b(new gw4(F, i80Var, (byte) 0), new p50(handler, (byte) 1));
                w37Var.p.Q(e86.b(uy6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        uy6Var = U0;
        w37Var.p.Q(e86.b(uy6Var, str2, uri2, j, bitmap));
    }

    public final void w(j0c j0cVar) {
        w37 w37Var = (w37) this.e;
        e37 e37Var = w37Var.j;
        if (w37Var.l0() && !j0cVar.p()) {
            int i = e86.a;
            ArrayList arrayList = new ArrayList();
            i0c i0cVar = new i0c();
            for (int i2 = 0; i2 < j0cVar.o(); i2++) {
                arrayList.add(j0cVar.m(i2, i0cVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            u37 u37Var = new u37(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((my6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    u37Var.run();
                } else {
                    pd6 O = e37Var.m.O(bArr);
                    arrayList2.add(O);
                    Handler handler = e37Var.l;
                    Objects.requireNonNull(handler);
                    O.b(u37Var, new p50(handler, (byte) 1));
                }
            }
            return;
        }
        w37Var.p.U(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, l86 l86Var) {
    }

    @Override
    public final void g(int i, yha yhaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, bo8 bo8Var, qn8 qn8Var, boolean z, boolean z2) {
    }

    public i80(w37 w37Var) {
        this.e = w37Var;
        this.b = uy6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public i80(i80 i80Var, uy6 uy6Var, String str, Uri uri, long j) {
        this.e = i80Var;
        this.b = uy6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public i80(MediaController mediaController, wmc wmcVar, File file, au6 au6Var) {
        this.e = mediaController;
        this.b = wmcVar;
        this.c = file;
        this.d = au6Var;
        this.a = 0L;
    }
}
