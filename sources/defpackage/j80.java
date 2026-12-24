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
public final class j80 implements dw6, cx4, f47 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public j80(android.content.Context r23, defpackage.tt8 r24, final defpackage.i80 r25, boolean r26, int r27, defpackage.k0c r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j80.<init>(android.content.Context, tt8, i80, boolean, int, k0c):void");
    }

    @Override
    public final void a(int i, lka lkaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = lkaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        a57 a57Var = ((z57) this.e).p;
        String str = lkaVar.b;
        a57Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((q47) a57Var.b).a.sendSessionEvent(str, bundle);
        } else {
            vi6.i("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, mq8 mq8Var) {
        byte b;
        z57 z57Var = (z57) this.e;
        i57 i57Var = z57Var.j;
        i57Var.t();
        br8 br8Var = i57Var.t;
        if (br8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (z57Var.v != b) {
            z57Var.v = b;
            ((q47) z57Var.p.b).a.setFlags(b | 3);
        }
        z57Var.q0(br8Var);
    }

    @Override
    public final void i(int i, hla hlaVar, boolean z, boolean z2, int i2) {
        z57 z57Var = (z57) this.e;
        i57 i57Var = z57Var.j;
        i57Var.t();
        z57Var.q0(i57Var.t);
    }

    public final boolean j() {
        return ((fsc) this.b).V;
    }

    public final void k(long j, float f) {
        if (!((fsc) this.b).V) {
            if (j < 0) {
                j = ((File) this.c).length();
            }
            long j2 = j;
            if (!((fsc) this.b).X && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            cw6 cw6Var = (cw6) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.K1;
            fsc fscVar = cw6Var.b;
            boolean z = fscVar.W;
            if (z) {
                fscVar.W = false;
            }
            bm.g3(new ev6(mediaController, false, false, cw6Var, file, f, 0L, z, j2));
        }
    }

    public final void l() {
        ((i80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    @Override
    public final void m(Throwable th) {
        if (this != ((z57) ((j80) this.e).e).u) {
            return;
        }
        rtd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void n() {
        z00 z00Var;
        z57 z57Var = (z57) this.e;
        i57 i57Var = z57Var.j;
        i57Var.t();
        br8 br8Var = i57Var.t;
        br8Var.H().getClass();
        a57 a57Var = z57Var.p;
        if (br8Var.m0(21)) {
            z00Var = br8Var.F();
        } else {
            z00Var = z00.i;
        }
        ((q47) a57Var.b).a.setPlaybackToLocal(z00Var.b());
    }

    public final void o(p07 p07Var) {
        v();
        z57 z57Var = (z57) this.e;
        a57 a57Var = z57Var.p;
        if (p07Var == null) {
            ((q47) a57Var.b).a.setRatingType(0);
        } else {
            ((q47) a57Var.b).a.setRatingType(r96.e(p07Var.d.i));
        }
        i57 i57Var = z57Var.j;
        i57Var.t();
        z57Var.q0(i57Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        z57 z57Var = (z57) ((j80) this.e).e;
        if (this != z57Var.u) {
            return;
        }
        z57Var.p.U(r96.b((x07) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        i57 i57Var = z57Var.j;
        spc.X(i57Var.o, new c57(i57Var, (byte) 0));
    }

    public final void p(int i, br8 br8Var) {
        x07 x07Var;
        byte b;
        z57 z57Var = (z57) this.e;
        t(br8Var.T0());
        if (br8Var.m0(18)) {
            x07Var = br8Var.g0();
        } else {
            x07Var = x07.M;
        }
        q(x07Var);
        br8Var.U0();
        v();
        s(br8Var.F0());
        r(br8Var.x0());
        br8Var.H();
        n();
        if (br8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (z57Var.v != b) {
            z57Var.v = b;
            ((q47) z57Var.p.b).a.setFlags(b | 3);
        }
        o(br8Var.S0());
    }

    public final void q(x07 x07Var) {
        z57 z57Var = (z57) this.e;
        a57 a57Var = z57Var.p;
        CharSequence queueTitle = ((hw6) ((pr4) a57Var.c).b).a.getQueueTitle();
        CharSequence charSequence = x07Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!z57Var.l0()) {
                charSequence = null;
            }
            ((q47) a57Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void r(int i) {
        a57 a57Var = ((z57) this.e).p;
        int i2 = r96.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    rtd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        q47 q47Var = (q47) a57Var.b;
        if (q47Var.j != b) {
            q47Var.j = b;
            synchronized (q47Var.d) {
                int beginBroadcast = q47Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = q47Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((gr5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            rtd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        a57 a57Var = ((z57) this.e).p;
        int i = r96.a;
        q47 q47Var = (q47) a57Var.b;
        if (q47Var.k != z) {
            q47Var.k = z ? 1 : 0;
            synchronized (q47Var.d) {
                int beginBroadcast = q47Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = q47Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((gr5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            rtd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(y4c y4cVar) {
        w(y4cVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            bm.g3(new be(this, i, (byte) 8));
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
        x07 x07Var;
        Uri uri3;
        z57 z57Var = (z57) this.e;
        i57 i57Var = z57Var.j;
        i57Var.t();
        br8 br8Var = i57Var.t;
        p07 S0 = br8Var.S0();
        x07 U0 = br8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!br8Var.m0(16) || !br8Var.P0()) && br8Var.m0(16)) {
            j2 = br8Var.getDuration();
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
        if (Objects.equals((x07) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        cf6 F = i57Var.m.F(U0);
        if (F != null) {
            z57Var.u = null;
            if (F.isDone()) {
                try {
                    bitmap = (Bitmap) v1f.a(F);
                } catch (CancellationException | ExecutionException e) {
                    rtd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                x07Var = U0;
                j80 j80Var = new j80(this, x07Var, str2, uri2, j);
                str2 = str2;
                z57Var.u = j80Var;
                Handler handler = i57Var.l;
                Objects.requireNonNull(handler);
                F.b(new dx4(F, j80Var, (byte) 0), new q50(handler, (byte) 1));
                z57Var.p.U(r96.b(x07Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        x07Var = U0;
        z57Var.p.U(r96.b(x07Var, str2, uri2, j, bitmap));
    }

    public final void w(y4c y4cVar) {
        z57 z57Var = (z57) this.e;
        i57 i57Var = z57Var.j;
        if (z57Var.l0() && !y4cVar.p()) {
            int i = r96.a;
            ArrayList arrayList = new ArrayList();
            x4c x4cVar = new x4c();
            for (int i2 = 0; i2 < y4cVar.o(); i2++) {
                arrayList.add(y4cVar.m(i2, x4cVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            hd5 hd5Var = new hd5(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 29);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((p07) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    hd5Var.run();
                } else {
                    cf6 O = i57Var.m.O(bArr);
                    arrayList2.add(O);
                    Handler handler = i57Var.l;
                    Objects.requireNonNull(handler);
                    O.b(hd5Var, new q50(handler, (byte) 1));
                }
            }
            return;
        }
        z57Var.p.Z(null);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void d(int i, y96 y96Var) {
    }

    @Override
    public final void g(int i, mla mlaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void h(int i, xq8 xq8Var, mq8 mq8Var, boolean z, boolean z2) {
    }

    public j80(z57 z57Var) {
        this.e = z57Var;
        this.b = x07.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public j80(j80 j80Var, x07 x07Var, String str, Uri uri, long j) {
        this.e = j80Var;
        this.b = x07Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public j80(MediaController mediaController, fsc fscVar, File file, cw6 cw6Var) {
        this.e = mediaController;
        this.b = fscVar;
        this.c = file;
        this.d = cw6Var;
        this.a = 0L;
    }
}
