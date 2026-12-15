package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.widget.FrameLayout;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.SecretMediaViewer;
public final class r89 implements l89, rpc, bk, xt5, z59, bqc, y59, ora, jm0, dh6, m2c, r7a, g55, h9, if8, ri9, OnSuccessListener, u9 {
    public final byte a;
    public Object b;

    public r89(tbe tbeVar) {
        this.a = (byte) 29;
        Charset charset = yie.a;
        this.b = tbeVar;
        tbeVar.a = this;
    }

    @Override
    public final int A0() {
        int i;
        kva kvaVar = (kva) this.b;
        jm0 d = d();
        if (d != null && kvaVar.d.g()) {
            i = d.A0();
        } else {
            i = 0;
        }
        jm0 o = o();
        if (o != null) {
            return hp2.f(kvaVar.a, o.A0(), i);
        }
        return i;
    }

    @Override
    public final void B(boolean z, float f) {
        ((f9b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final c8 B0(String str) {
        iva ivaVar = ((qsa) this.b).J;
        return ivaVar.d(0, 0, null, str, true, true, ivaVar.n0);
    }

    public final void C(int i, Object obj, rqe rqeVar) {
        tbe tbeVar = (tbe) this.b;
        tbeVar.m(i, 3);
        rqeVar.f((j7e) obj, tbeVar.a);
        tbeVar.m(i, 4);
    }

    public final void D(int i, Object obj, rqe rqeVar) {
        j7e j7eVar = (j7e) obj;
        tbe tbeVar = (tbe) this.b;
        tbeVar.o((i << 3) | 2);
        tbeVar.o(j7eVar.b(rqeVar));
        rqeVar.f(j7eVar, tbeVar.a);
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        ((tp9) this.b).x0(i, i2, z);
    }

    @Override
    public final float J0() {
        float f;
        float f2;
        kva kvaVar = (kva) this.b;
        jm0 d = d();
        jm0 o = o();
        if (d != null) {
            f = d.J0();
        } else {
            f = -1.0f;
        }
        if (o != null) {
            f2 = o.J0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return bm.U1(f2, f, kvaVar.a);
        }
        if (kvaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final float K0() {
        float f;
        float f2;
        kva kvaVar = (kva) this.b;
        jm0 d = d();
        jm0 o = o();
        if (d != null) {
            f = d.K0();
        } else {
            f = -1.0f;
        }
        if (o != null) {
            f2 = o.K0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return bm.U1(f2, f, kvaVar.a);
        }
        if (kvaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final int K1() {
        int i;
        t87 t87Var;
        kva kvaVar = (kva) this.b;
        jm0 d = d();
        if (d != null) {
            i = d.K1();
        } else {
            i = 0;
        }
        if (kvaVar.a < 1.0f && (t87Var = kvaVar.d) != null) {
            return hp2.f(kvaVar.a, t87Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final int M() {
        int i;
        kva kvaVar = (kva) this.b;
        jm0 d = d();
        if (d != null && kvaVar.d.g()) {
            i = d.M();
        } else {
            i = 0;
        }
        jm0 o = o();
        if (o != null) {
            return hp2.f(kvaVar.a, o.M(), i);
        }
        return i;
    }

    @Override
    public final void a(String str) {
        v89 v89Var = (v89) this.b;
        if (v89Var.getParentActivity() != null) {
            v11.u(v89Var.getParentActivity(), str);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        gjd gjdVar = new gjd((TaskCompletionSource) obj2);
        dkd dkdVar = (dkd) ((jjd) obj).k();
        Parcel e = dkdVar.e();
        int i = ojd.a;
        e.writeStrongBinder(gjdVar);
        ojd.c(e, (ri0) this.b);
        dkdVar.f(e, 1);
    }

    @Override
    public final void b(m89 m89Var) {
        v89 v89Var = (v89) this.b;
        FrameLayout frameLayout = v89Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(m89Var);
        }
        if (v89Var.G == m89Var) {
            v89Var.G = null;
        }
        j99 j99Var = v89Var.d;
        if (j99Var != null) {
            j99Var.setScanHidden(false);
        }
    }

    @Override
    public final float c1() {
        float f;
        jm0 d = d();
        jm0 o = o();
        if (d != null) {
            f = d.c1();
        } else {
            f = 0.0f;
        }
        if (o != null) {
            return bm.U1(o.c1(), f, ((kva) this.b).a);
        }
        return f;
    }

    public final jm0 d() {
        t87 t87Var = ((kva) this.b).d;
        if (t87Var != null) {
            return t87Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final long e() {
        return ((xn7) this.b).i0;
    }

    @Override
    public final c8 e2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        qsa qsaVar = (qsa) this.b;
        c8 e = qsaVar.J.e(0, i, str);
        if (z) {
            int i2 = cyb.j7;
            e.d(qsaVar.e0(i2), qsaVar.e0(i2));
        }
        e.setOnClickListener(new yy2(this, z2, runnable));
        return e;
    }

    @Override
    public final void f(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        rk8 rk8Var = secretMediaViewer.E;
        if (rk8Var != null) {
            long U = rk8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override
    public final void g(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = owd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            owd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final int g1() {
        int i;
        jm0 d = d();
        jm0 o = o();
        if (d != null) {
            i = d.g1();
        } else {
            i = 0;
        }
        if (o != null) {
            return hp2.f(((kva) this.b).a, o.g1(), i);
        }
        return i;
    }

    @Override
    public final Object mo22get() {
        switch (this.a) {
            case 7:
                return new e3a(e3a.d, (Context) ((pd3) this.b).b, "com.google.android.datatransport.events");
            default:
                return new fka((ita) ((y59) this.b).mo22get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        nyb nybVar = (nyb) this.b;
        return String.valueOf(Math.round((nybVar.a.getProgress() * nybVar.b) + 0.0f));
    }

    @Override
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        rk8 rk8Var = secretMediaViewer.E;
        if (rk8Var != null) {
            rk8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
        }
    }

    @Override
    public final int h1() {
        int i;
        jm0 d = d();
        jm0 o = o();
        if (d != null) {
            i = d.h1();
        } else {
            i = 0;
        }
        if (o != null) {
            return hp2.f(((kva) this.b).a, o.h1(), i);
        }
        return i;
    }

    @Override
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 12:
                return;
            default:
                x68 x68Var = (x68) gh6Var;
                gcb gcbVar = (gcb) this.b;
                if (gcbVar.j) {
                    bh6 a = gcb.a(x68Var, j, j2);
                    kq kqVar = gcbVar.f;
                    kqVar.getClass();
                    kqVar.o(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final int j0() {
        int i;
        jm0 d = d();
        jm0 o = o();
        if (d != null) {
            i = d.j0();
        } else {
            i = 0;
        }
        if (o != null) {
            return hp2.f(((kva) this.b).a, o.j0(), i);
        }
        return i;
    }

    @Override
    public final void k(boolean z, float f) {
        nyb nybVar = (nyb) this.b;
        nybVar.e.E0(Math.round((nybVar.b * f) + 0.0f), false);
    }

    @Override
    public final void l(gh6 gh6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 12:
                a93 a93Var = (a93) this.b;
                synchronized (xsd.b) {
                    z = xsd.c;
                }
                if (!z) {
                    a93Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                a93Var.a();
                return;
            default:
                x68 x68Var = (x68) gh6Var;
                if (((gcb) this.b).j) {
                    ecb ecbVar = (ecb) x68Var.f;
                    ecbVar.getClass();
                    gcb gcbVar = (gcb) this.b;
                    gcbVar.g = ecbVar;
                    gcbVar.c.e(new ara(this, ecbVar, (byte) 26));
                    gcb gcbVar2 = (gcb) this.b;
                    Uri uri = gcbVar2.d;
                    uri.getClass();
                    Uri uri2 = ecbVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && odf.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = odf.d(uri.toString(), uri2.toString());
                        }
                    }
                    gcbVar2.d = uri;
                    long j3 = ecbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    yqb yqbVar = ((gcb) this.b).h;
                    yqbVar.getClass();
                    yqbVar.a.postDelayed(new fcb((gcb) this.b, (byte) 0), j3);
                    bh6 a = gcb.a(x68Var, j, j2);
                    kq kqVar = ((gcb) this.b).f;
                    kqVar.getClass();
                    kqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        ((xn7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    public final jm0 o() {
        t87 t87Var;
        kva kvaVar = (kva) this.b;
        if (kvaVar.a < 1.0f && (t87Var = kvaVar.d) != null) {
            return t87Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        xe9 xe9Var = (xe9) this.b;
        if (z && xe9Var.n.S() >= 0) {
            xe9Var.x = true;
        }
        go8 go8Var = xe9Var.f;
        i49 i49Var = xe9Var.y;
        go8Var.a(z, true);
        bm.r(i49Var);
        if (z) {
            bm.g3(i49Var, 16L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        qtd qtdVar = (qtd) this.b;
        qtdVar.h = (nja) obj;
        hb1 hb1Var = qtdVar.g;
        if (hb1Var != null) {
            hb1Var.a();
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final int p0() {
        return ((nyb) this.b).b;
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        ((kt9) this.b).u0(true);
    }

    @Override
    public final void r(gh6 gh6Var, long j, long j2, int i) {
        switch (this.a) {
            case 12:
                return;
            default:
                x68 x68Var = (x68) gh6Var;
                gcb gcbVar = (gcb) this.b;
                if (gcbVar.j) {
                    bh6 a = gcb.a(x68Var, j, j2);
                    kq kqVar = gcbVar.f;
                    kqVar.getClass();
                    kqVar.u(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    public final void s(bn9 bn9Var) {
        x7c x7cVar = (x7c) this.b;
        x7cVar.b = bn9Var;
        Iterator it = ((LinkedList) x7cVar.c).iterator();
        while (it.hasNext()) {
            ((thd) it.next()).b();
        }
        ((LinkedList) x7cVar.c).clear();
    }

    @Override
    public final Object w(dn9 dn9Var) {
        q1a q1aVar = (q1a) this.b;
        q1aVar.a = dn9Var;
        return q1aVar;
    }

    @Override
    public final void w0() {
        ((qsa) this.b).J.a(-1);
    }

    @Override
    public final eh6 z(gh6 gh6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 12:
                ((a93) this.b).a.y(iOException);
                return v37.y;
            default:
                x68 x68Var = (x68) gh6Var;
                eh6 eh6Var = v37.y;
                gcb gcbVar = (gcb) this.b;
                if (gcbVar.j) {
                    if (iOException instanceof wo5) {
                        i2 = ((wo5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        v37 v37Var = gcbVar.i;
                        v37Var.getClass();
                        v37Var.d0(null);
                        yqb yqbVar = gcbVar.h;
                        yqbVar.getClass();
                        yqbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) x68Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    jqd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            ecb ecbVar = gcbVar.g;
                            if (ecbVar != null) {
                                long j4 = ecbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        yqb yqbVar2 = gcbVar.h;
                        yqbVar2.getClass();
                        yqbVar2.a.postDelayed(new fcb(gcbVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    gcbVar.c.e(new hc8(this, iOException, z));
                    bh6 a = gcb.a(x68Var, j, j2);
                    kq kqVar = gcbVar.f;
                    kqVar.getClass();
                    kqVar.s(a, 8, iOException, z);
                }
                return eh6Var;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    public r89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public r89(ijd ijdVar, ri0 ri0Var) {
        this.a = (byte) 25;
        this.b = ri0Var;
    }

    public r89() {
        this.a = (byte) 21;
    }

    @Override
    public final void A() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void F(float f) {
    }

    @Override
    public final void G(boolean z) {
    }

    @Override
    public final void L(float f) {
    }

    @Override
    public final void P(long j) {
    }

    @Override
    public final void Q(boolean z) {
    }

    @Override
    public final void U(float f) {
    }

    @Override
    public final void X(float f) {
    }

    @Override
    public final void a0(float f) {
    }

    @Override
    public final void c(int i) {
    }

    @Override
    public final void e0(float f) {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void k0(long j) {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override
    public final void onSeekFinished(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void I(float f, int i) {
    }

    @Override
    public final void R(float f, int i) {
    }

    @Override
    public final void Z(float f, int i) {
    }

    @Override
    public final void f0(int i, long j) {
    }

    @Override
    public final void onError(tpc tpcVar, Exception exc) {
    }

    @Override
    public final void p(long j, boolean z) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }

    private final void u(gh6 gh6Var, long j, long j2, boolean z) {
    }

    private final void v(gh6 gh6Var, long j, long j2, int i) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
