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
public final class u90 implements s17, c25, r97 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public u90(android.content.Context r23, defpackage.iz8 r24, final defpackage.t90 r25, boolean r26, int r27, defpackage.z6c r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u90.<init>(android.content.Context, iz8, t90, boolean, int, z6c):void");
    }

    @Override
    public final void a(int i, dra draVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = draVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        la7 la7Var = ((lb7) this.e).p;
        String str = draVar.b;
        la7Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((ba7) la7Var.b).a.sendSessionEvent(str, bundle);
        } else {
            to6.k("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, aw8 aw8Var) {
        byte b;
        lb7 lb7Var = (lb7) this.e;
        ta7 ta7Var = lb7Var.j;
        ta7Var.t();
        pw8 pw8Var = ta7Var.t;
        if (pw8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (lb7Var.v != b) {
            lb7Var.v = b;
            ((ba7) lb7Var.p.b).a.setFlags(b | 3);
        }
        lb7Var.q0(pw8Var);
    }

    @Override
    public final void g(Throwable th) {
        if (this != ((lb7) ((u90) this.e).e).u) {
            return;
        }
        b2e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override
    public final void j(int i, zra zraVar, boolean z, boolean z2, int i2) {
        lb7 lb7Var = (lb7) this.e;
        ta7 ta7Var = lb7Var.j;
        ta7Var.t();
        lb7Var.q0(ta7Var.t);
    }

    public final boolean k() {
        return ((bzc) this.b).W;
    }

    public final void l(long j, float f) {
        if (!((bzc) this.b).W) {
            if (j < 0) {
                j = ((File) this.c).length();
            }
            long j2 = j;
            if (!((bzc) this.b).Y && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            q17 q17Var = (q17) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            bzc bzcVar = q17Var.b;
            boolean z = bzcVar.X;
            if (z) {
                bzcVar.X = false;
            }
            cn.g3(new u07(mediaController, false, false, q17Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((t90) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        e20 e20Var;
        lb7 lb7Var = (lb7) this.e;
        ta7 ta7Var = lb7Var.j;
        ta7Var.t();
        pw8 pw8Var = ta7Var.t;
        pw8Var.H().getClass();
        la7 la7Var = lb7Var.p;
        if (pw8Var.m0(21)) {
            e20Var = pw8Var.F();
        } else {
            e20Var = e20.i;
        }
        ((ba7) la7Var.b).a.setPlaybackToLocal(e20Var.b());
    }

    public final void o(d67 d67Var) {
        v();
        lb7 lb7Var = (lb7) this.e;
        la7 la7Var = lb7Var.p;
        if (d67Var == null) {
            ((ba7) la7Var.b).a.setRatingType(0);
        } else {
            ((ba7) la7Var.b).a.setRatingType(pf6.e(d67Var.d.i));
        }
        ta7 ta7Var = lb7Var.j;
        ta7Var.t();
        lb7Var.q0(ta7Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        lb7 lb7Var = (lb7) ((u90) this.e).e;
        if (this != lb7Var.u) {
            return;
        }
        lb7Var.p.O(pf6.b((l67) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        ta7 ta7Var = lb7Var.j;
        swc.c0(ta7Var.o, new na7(ta7Var, (byte) 0));
    }

    public final void p(int i, pw8 pw8Var) {
        l67 l67Var;
        byte b;
        lb7 lb7Var = (lb7) this.e;
        t(pw8Var.T0());
        if (pw8Var.m0(18)) {
            l67Var = pw8Var.g0();
        } else {
            l67Var = l67.M;
        }
        q(l67Var);
        pw8Var.U0();
        v();
        s(pw8Var.F0());
        r(pw8Var.x0());
        pw8Var.H();
        n();
        if (pw8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (lb7Var.v != b) {
            lb7Var.v = b;
            ((ba7) lb7Var.p.b).a.setFlags(b | 3);
        }
        o(pw8Var.S0());
    }

    public final void q(l67 l67Var) {
        lb7 lb7Var = (lb7) this.e;
        la7 la7Var = lb7Var.p;
        CharSequence queueTitle = ((w17) ((sp4) la7Var.c).b).a.getQueueTitle();
        CharSequence charSequence = l67Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!lb7Var.l0()) {
                charSequence = null;
            }
            ((ba7) la7Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        la7 la7Var = ((lb7) this.e).p;
        int i2 = pf6.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    b2e.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        ba7 ba7Var = (ba7) la7Var.b;
        if (ba7Var.j != b) {
            ba7Var.j = b;
            synchronized (ba7Var.d) {
                int beginBroadcast = ba7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ba7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((qw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            b2e.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        la7 la7Var = ((lb7) this.e).p;
        int i = pf6.a;
        ba7 ba7Var = (ba7) la7Var.b;
        if (ba7Var.k != z) {
            ba7Var.k = z ? 1 : 0;
            synchronized (ba7Var.d) {
                int beginBroadcast = ba7Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ba7Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((qw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            b2e.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(lbc lbcVar) {
        w(lbcVar);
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
        l67 l67Var;
        Uri uri3;
        lb7 lb7Var = (lb7) this.e;
        ta7 ta7Var = lb7Var.j;
        ta7Var.t();
        pw8 pw8Var = ta7Var.t;
        d67 S0 = pw8Var.S0();
        l67 U0 = pw8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!pw8Var.m0(16) || !pw8Var.P0()) && pw8Var.m0(16)) {
            j2 = pw8Var.getDuration();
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
        if (Objects.equals((l67) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        bl6 J = ta7Var.m.J(U0);
        if (J != null) {
            lb7Var.u = null;
            if (J.isDone()) {
                try {
                    bitmap = (Bitmap) vaf.a(J);
                } catch (CancellationException | ExecutionException e) {
                    b2e.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                l67Var = U0;
                u90 u90Var = new u90(this, l67Var, str2, uri2, j);
                str2 = str2;
                lb7Var.u = u90Var;
                Handler handler = ta7Var.l;
                Objects.requireNonNull(handler);
                J.b(new d25(J, u90Var, (byte) 0), new b70(handler, (byte) 1));
                lb7Var.p.O(pf6.b(l67Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        l67Var = U0;
        lb7Var.p.O(pf6.b(l67Var, str2, uri2, j, bitmap));
    }

    public final void w(lbc lbcVar) {
        lb7 lb7Var = (lb7) this.e;
        ta7 ta7Var = lb7Var.j;
        if (lb7Var.l0() && !lbcVar.p()) {
            int i = pf6.a;
            ArrayList arrayList = new ArrayList();
            kbc kbcVar = new kbc();
            for (int i2 = 0; i2 < lbcVar.o(); i2++) {
                arrayList.add(lbcVar.m(i2, kbcVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            jb7 jb7Var = new jb7(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((d67) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    jb7Var.run();
                } else {
                    bl6 Y = ta7Var.m.Y(bArr);
                    arrayList2.add(Y);
                    Handler handler = ta7Var.l;
                    Objects.requireNonNull(handler);
                    Y.b(jb7Var, new b70(handler, (byte) 1));
                }
            }
            return;
        }
        lb7Var.p.Q(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, wf6 wf6Var) {
    }

    @Override
    public final void h(int i, csa csaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void i(int i, lw8 lw8Var, aw8 aw8Var, boolean z, boolean z2) {
    }

    public u90(lb7 lb7Var) {
        this.e = lb7Var;
        this.b = l67.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public u90(u90 u90Var, l67 l67Var, String str, Uri uri, long j) {
        this.e = u90Var;
        this.b = l67Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public u90(MediaController mediaController, bzc bzcVar, File file, q17 q17Var) {
        this.e = mediaController;
        this.b = bzcVar;
        this.c = file;
        this.d = q17Var;
        this.a = 0L;
    }
}
