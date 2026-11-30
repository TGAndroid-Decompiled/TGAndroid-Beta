package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
public final class a70 implements xp6, tt4, ay6 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public a70(android.content.Context r23, defpackage.hl8 r24, final defpackage.z60 r25, boolean r26, int r27, defpackage.kqb r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a70.<init>(android.content.Context, hl8, z60, boolean, int, kqb):void");
    }

    @Override
    public final void a(int i, uba ubaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = ubaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        uy6 uy6Var = ((uz6) this.e).p;
        String str = ubaVar.b;
        uy6Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((ky6) uy6Var.b).a.sendSessionEvent(str, bundle);
        } else {
            kr5.i("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, bi8 bi8Var) {
        byte b;
        uz6 uz6Var = (uz6) this.e;
        cz6 cz6Var = uz6Var.j;
        cz6Var.t();
        qi8 qi8Var = cz6Var.t;
        if (qi8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (uz6Var.v != b) {
            uz6Var.v = b;
            ((ky6) uz6Var.p.b).a.setFlags(b | 3);
        }
        uz6Var.q0(qi8Var);
    }

    @Override
    public final void i(int i, qca qcaVar, boolean z, boolean z2, int i2) {
        uz6 uz6Var = (uz6) this.e;
        cz6 cz6Var = uz6Var.j;
        cz6Var.t();
        uz6Var.q0(cz6Var.t);
    }

    public final boolean j() {
        return ((fhc) this.b).V;
    }

    @Override
    public final void k(Throwable th) {
        if (this != ((uz6) ((a70) this.e).e).u) {
            return;
        }
        bid.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        long j2;
        File file = (File) this.c;
        fhc fhcVar = (fhc) this.b;
        if (!fhcVar.V) {
            if (j < 0) {
                j2 = file.length();
            } else {
                j2 = j;
            }
            if (!fhcVar.X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            wp6 wp6Var = (wp6) this.d;
            String[] strArr = MediaController.W1;
            fhc fhcVar2 = wp6Var.b;
            boolean z = fhcVar2.W;
            if (z) {
                fhcVar2.W = false;
            }
            gl.d3(new so6(mediaController, false, false, wp6Var, file, f, 0L, z, j2));
        }
    }

    public final void m() {
        ((z60) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        nz nzVar;
        uz6 uz6Var = (uz6) this.e;
        cz6 cz6Var = uz6Var.j;
        cz6Var.t();
        qi8 qi8Var = cz6Var.t;
        qi8Var.H().getClass();
        uy6 uy6Var = uz6Var.p;
        if (qi8Var.m0(21)) {
            nzVar = qi8Var.F();
        } else {
            nzVar = nz.i;
        }
        ((ky6) uy6Var.b).a.setPlaybackToLocal(nzVar.b());
    }

    public final void o(ju6 ju6Var) {
        v();
        uz6 uz6Var = (uz6) this.e;
        uy6 uy6Var = uz6Var.p;
        if (ju6Var == null) {
            ((ky6) uy6Var.b).a.setRatingType(0);
        } else {
            ((ky6) uy6Var.b).a.setRatingType(p36.e(ju6Var.d.i));
        }
        cz6 cz6Var = uz6Var.j;
        cz6Var.t();
        uz6Var.q0(cz6Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        uz6 uz6Var = (uz6) ((a70) this.e).e;
        if (this != uz6Var.u) {
            return;
        }
        uz6Var.p.M(p36.b((ru6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        cz6 cz6Var = uz6Var.j;
        xec.X(cz6Var.o, new wy6(cz6Var, (byte) 0));
    }

    public final void p(int i, qi8 qi8Var) {
        ru6 ru6Var;
        byte b;
        uz6 uz6Var = (uz6) this.e;
        t(qi8Var.T0());
        if (qi8Var.m0(18)) {
            ru6Var = qi8Var.g0();
        } else {
            ru6Var = ru6.M;
        }
        q(ru6Var);
        qi8Var.U0();
        v();
        s(qi8Var.F0());
        r(qi8Var.x0());
        qi8Var.H();
        n();
        if (qi8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (uz6Var.v != b) {
            uz6Var.v = b;
            ((ky6) uz6Var.p.b).a.setFlags(b | 3);
        }
        o(qi8Var.S0());
    }

    public final void q(ru6 ru6Var) {
        uz6 uz6Var = (uz6) this.e;
        uy6 uy6Var = uz6Var.p;
        CharSequence queueTitle = ((bq6) ((hk4) uy6Var.c).b).a.getQueueTitle();
        CharSequence charSequence = ru6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!uz6Var.l0()) {
                charSequence = null;
            }
            ((ky6) uy6Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        uy6 uy6Var = ((uz6) this.e).p;
        int i2 = p36.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    bid.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        ky6 ky6Var = (ky6) uy6Var.b;
        if (ky6Var.j != b) {
            ky6Var.j = b;
            synchronized (ky6Var.d) {
                int beginBroadcast = ky6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ky6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((il5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            bid.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        uy6 uy6Var = ((uz6) this.e).p;
        int i = p36.a;
        ky6 ky6Var = (ky6) uy6Var.b;
        if (ky6Var.k != z) {
            ky6Var.k = z ? 1 : 0;
            synchronized (ky6Var.d) {
                int beginBroadcast = ky6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ky6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((il5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            bid.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(qub qubVar) {
        w(qubVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            gl.d3(new yd(this, i, (byte) 7));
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
        ru6 ru6Var;
        Uri uri3;
        uz6 uz6Var = (uz6) this.e;
        cz6 cz6Var = uz6Var.j;
        cz6Var.t();
        qi8 qi8Var = cz6Var.t;
        ju6 S0 = qi8Var.S0();
        ru6 U0 = qi8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!qi8Var.m0(16) || !qi8Var.P0()) && qi8Var.m0(16)) {
            j2 = qi8Var.getDuration();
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
        if (Objects.equals((ru6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        a96 X = cz6Var.m.X(U0);
        if (X != null) {
            uz6Var.u = null;
            if (X.isDone()) {
                try {
                    bitmap = (Bitmap) cqe.a(X);
                } catch (CancellationException | ExecutionException e) {
                    bid.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                ru6Var = U0;
                a70 a70Var = new a70(this, ru6Var, str2, uri2, j);
                str2 = str2;
                uz6Var.u = a70Var;
                Handler handler = cz6Var.l;
                Objects.requireNonNull(handler);
                X.b(new ut4(X, a70Var, (byte) 0), new h40(handler, (byte) 1));
                uz6Var.p.M(p36.b(ru6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        ru6Var = U0;
        uz6Var.p.M(p36.b(ru6Var, str2, uri2, j, bitmap));
    }

    public final void w(qub qubVar) {
        uz6 uz6Var = (uz6) this.e;
        cz6 cz6Var = uz6Var.j;
        if (uz6Var.l0() && !qubVar.p()) {
            int i = p36.a;
            ArrayList arrayList = new ArrayList();
            pub pubVar = new pub();
            for (int i2 = 0; i2 < qubVar.o(); i2++) {
                arrayList.add(qubVar.m(i2, pubVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            sz6 sz6Var = new sz6(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((ju6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    sz6Var.run();
                } else {
                    a96 b0 = cz6Var.m.b0(bArr);
                    arrayList2.add(b0);
                    Handler handler = cz6Var.l;
                    Objects.requireNonNull(handler);
                    b0.b(sz6Var, new h40(handler, (byte) 1));
                }
            }
            return;
        }
        uz6Var.p.P(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, w36 w36Var) {
    }

    @Override
    public final void g(int i, tca tcaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, mi8 mi8Var, bi8 bi8Var, boolean z, boolean z2) {
    }

    public a70(uz6 uz6Var) {
        this.e = uz6Var;
        this.b = ru6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public a70(a70 a70Var, ru6 ru6Var, String str, Uri uri, long j) {
        this.e = a70Var;
        this.b = ru6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public a70(MediaController mediaController, fhc fhcVar, File file, wp6 wp6Var) {
        this.e = mediaController;
        this.b = fhcVar;
        this.c = file;
        this.d = wp6Var;
        this.a = 0L;
    }
}
