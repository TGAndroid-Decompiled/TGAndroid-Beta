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
public final class s89 implements m89, tpc, bk, yt5, a69, dqc, z59, pra, jm0, eh6, o2c, s7a, h55, h9, jf8, si9, OnSuccessListener, u9 {
    public final byte a;
    public Object b;

    public s89(vbe vbeVar) {
        this.a = (byte) 29;
        Charset charset = aje.a;
        this.b = vbeVar;
        vbeVar.a = this;
    }

    @Override
    public final int A0() {
        int i;
        lva lvaVar = (lva) this.b;
        jm0 a = a();
        if (a != null && lvaVar.d.g()) {
            i = a.A0();
        } else {
            i = 0;
        }
        jm0 d = d();
        if (d != null) {
            return hp2.f(lvaVar.a, d.A0(), i);
        }
        return i;
    }

    @Override
    public final void B(boolean z, float f) {
        ((g9b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final c8 B0(String str) {
        jva jvaVar = ((rsa) this.b).J;
        return jvaVar.d(0, 0, null, str, true, true, jvaVar.n0);
    }

    public final void C(int i, Object obj, tqe tqeVar) {
        vbe vbeVar = (vbe) this.b;
        vbeVar.m(i, 3);
        tqeVar.f((l7e) obj, vbeVar.a);
        vbeVar.m(i, 4);
    }

    public final void D(int i, Object obj, tqe tqeVar) {
        l7e l7eVar = (l7e) obj;
        vbe vbeVar = (vbe) this.b;
        vbeVar.o((i << 3) | 2);
        vbeVar.o(l7eVar.b(tqeVar));
        tqeVar.f(l7eVar, vbeVar.a);
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        ((up9) this.b).x0(i, i2, z);
    }

    @Override
    public final float J0() {
        float f;
        float f2;
        lva lvaVar = (lva) this.b;
        jm0 a = a();
        jm0 d = d();
        if (a != null) {
            f = a.J0();
        } else {
            f = -1.0f;
        }
        if (d != null) {
            f2 = d.J0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return bm.U1(f2, f, lvaVar.a);
        }
        if (lvaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final float K0() {
        float f;
        float f2;
        lva lvaVar = (lva) this.b;
        jm0 a = a();
        jm0 d = d();
        if (a != null) {
            f = a.K0();
        } else {
            f = -1.0f;
        }
        if (d != null) {
            f2 = d.K0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return bm.U1(f2, f, lvaVar.a);
        }
        if (lvaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final int K1() {
        int i;
        u87 u87Var;
        lva lvaVar = (lva) this.b;
        jm0 a = a();
        if (a != null) {
            i = a.K1();
        } else {
            i = 0;
        }
        if (lvaVar.a < 1.0f && (u87Var = lvaVar.d) != null) {
            return hp2.f(lvaVar.a, u87Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final int M() {
        int i;
        lva lvaVar = (lva) this.b;
        jm0 a = a();
        if (a != null && lvaVar.d.g()) {
            i = a.M();
        } else {
            i = 0;
        }
        jm0 d = d();
        if (d != null) {
            return hp2.f(lvaVar.a, d.M(), i);
        }
        return i;
    }

    public final jm0 a() {
        u87 u87Var = ((lva) this.b).d;
        if (u87Var != null) {
            return u87Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ijd ijdVar = new ijd((TaskCompletionSource) obj2);
        fkd fkdVar = (fkd) ((ljd) obj).k();
        Parcel e = fkdVar.e();
        int i = qjd.a;
        e.writeStrongBinder(ijdVar);
        qjd.c(e, (ri0) this.b);
        fkdVar.f(e, 1);
    }

    @Override
    public final void b(String str) {
        w89 w89Var = (w89) this.b;
        if (w89Var.getParentActivity() != null) {
            v11.u(w89Var.getParentActivity(), str);
        }
    }

    @Override
    public final float c1() {
        float f;
        jm0 a = a();
        jm0 d = d();
        if (a != null) {
            f = a.c1();
        } else {
            f = 0.0f;
        }
        if (d != null) {
            return bm.U1(d.c1(), f, ((lva) this.b).a);
        }
        return f;
    }

    public final jm0 d() {
        u87 u87Var;
        lva lvaVar = (lva) this.b;
        if (lvaVar.a < 1.0f && (u87Var = lvaVar.d) != null) {
            return u87Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final long e() {
        return ((yn7) this.b).i0;
    }

    @Override
    public final c8 e2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        rsa rsaVar = (rsa) this.b;
        c8 e = rsaVar.J.e(0, i, str);
        if (z) {
            int i2 = eyb.j7;
            e.d(rsaVar.e0(i2), rsaVar.e0(i2));
        }
        e.setOnClickListener(new yy2(this, z2, runnable));
        return e;
    }

    @Override
    public final void f(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        sk8 sk8Var = secretMediaViewer.E;
        if (sk8Var != null) {
            long U = sk8Var.U();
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
        int i = qwd.e("ProxyBillingActivityV2", intent).a;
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
            qwd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final int g1() {
        int i;
        jm0 a = a();
        jm0 d = d();
        if (a != null) {
            i = a.g1();
        } else {
            i = 0;
        }
        if (d != null) {
            return hp2.f(((lva) this.b).a, d.g1(), i);
        }
        return i;
    }

    @Override
    public final Object mo22get() {
        switch (this.a) {
            case 7:
                return new f3a(f3a.d, (Context) ((pd3) this.b).b, "com.google.android.datatransport.events");
            default:
                return new gka((jta) ((z59) this.b).mo22get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        pyb pybVar = (pyb) this.b;
        return String.valueOf(Math.round((pybVar.a.getProgress() * pybVar.b) + 0.0f));
    }

    @Override
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        sk8 sk8Var = secretMediaViewer.E;
        if (sk8Var != null) {
            sk8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
        }
    }

    @Override
    public final int h1() {
        int i;
        jm0 a = a();
        jm0 d = d();
        if (a != null) {
            i = a.h1();
        } else {
            i = 0;
        }
        if (d != null) {
            return hp2.f(((lva) this.b).a, d.h1(), i);
        }
        return i;
    }

    @Override
    public final void i(hh6 hh6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 12:
                return;
            default:
                y68 y68Var = (y68) hh6Var;
                hcb hcbVar = (hcb) this.b;
                if (hcbVar.j) {
                    ch6 a = hcb.a(y68Var, j, j2);
                    kq kqVar = hcbVar.f;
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
        jm0 a = a();
        jm0 d = d();
        if (a != null) {
            i = a.j0();
        } else {
            i = 0;
        }
        if (d != null) {
            return hp2.f(((lva) this.b).a, d.j0(), i);
        }
        return i;
    }

    @Override
    public final void k(boolean z, float f) {
        pyb pybVar = (pyb) this.b;
        pybVar.e.E0(Math.round((pybVar.b * f) + 0.0f), false);
    }

    @Override
    public final void l(hh6 hh6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 12:
                a93 a93Var = (a93) this.b;
                synchronized (zsd.b) {
                    z = zsd.c;
                }
                if (!z) {
                    a93Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                a93Var.a();
                return;
            default:
                y68 y68Var = (y68) hh6Var;
                if (((hcb) this.b).j) {
                    fcb fcbVar = (fcb) y68Var.f;
                    fcbVar.getClass();
                    hcb hcbVar = (hcb) this.b;
                    hcbVar.g = fcbVar;
                    hcbVar.c.e(new bra(this, fcbVar, (byte) 26));
                    hcb hcbVar2 = (hcb) this.b;
                    Uri uri = hcbVar2.d;
                    uri.getClass();
                    Uri uri2 = fcbVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && qdf.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = qdf.d(uri.toString(), uri2.toString());
                        }
                    }
                    hcbVar2.d = uri;
                    long j3 = fcbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    crb crbVar = ((hcb) this.b).h;
                    crbVar.getClass();
                    crbVar.a.postDelayed(new gcb((hcb) this.b, (byte) 0), j3);
                    ch6 a = hcb.a(y68Var, j, j2);
                    kq kqVar = ((hcb) this.b).f;
                    kqVar.getClass();
                    kqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        ((yn7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final void o(n89 n89Var) {
        w89 w89Var = (w89) this.b;
        FrameLayout frameLayout = w89Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(n89Var);
        }
        if (w89Var.G == n89Var) {
            w89Var.G = null;
        }
        k99 k99Var = w89Var.d;
        if (k99Var != null) {
            k99Var.setScanHidden(false);
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        ye9 ye9Var = (ye9) this.b;
        if (z && ye9Var.n.S() >= 0) {
            ye9Var.x = true;
        }
        ho8 ho8Var = ye9Var.f;
        j49 j49Var = ye9Var.y;
        ho8Var.a(z, true);
        bm.r(j49Var);
        if (z) {
            bm.g3(j49Var, 16L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        std stdVar = (std) this.b;
        stdVar.h = (oja) obj;
        hb1 hb1Var = stdVar.g;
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
        return ((pyb) this.b).b;
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        ((lt9) this.b).u0(true);
    }

    @Override
    public final void r(hh6 hh6Var, long j, long j2, int i) {
        switch (this.a) {
            case 12:
                return;
            default:
                y68 y68Var = (y68) hh6Var;
                hcb hcbVar = (hcb) this.b;
                if (hcbVar.j) {
                    ch6 a = hcb.a(y68Var, j, j2);
                    kq kqVar = hcbVar.f;
                    kqVar.getClass();
                    kqVar.u(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    public final void s(cn9 cn9Var) {
        z7c z7cVar = (z7c) this.b;
        z7cVar.b = cn9Var;
        Iterator it = ((LinkedList) z7cVar.c).iterator();
        while (it.hasNext()) {
            ((vhd) it.next()).b();
        }
        ((LinkedList) z7cVar.c).clear();
    }

    @Override
    public final Object w(en9 en9Var) {
        r1a r1aVar = (r1a) this.b;
        r1aVar.a = en9Var;
        return r1aVar;
    }

    @Override
    public final void w0() {
        ((rsa) this.b).J.a(-1);
    }

    @Override
    public final fh6 z(hh6 hh6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 12:
                ((a93) this.b).a.y(iOException);
                return w37.y;
            default:
                y68 y68Var = (y68) hh6Var;
                fh6 fh6Var = w37.y;
                hcb hcbVar = (hcb) this.b;
                if (hcbVar.j) {
                    if (iOException instanceof xo5) {
                        i2 = ((xo5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        w37 w37Var = hcbVar.i;
                        w37Var.getClass();
                        w37Var.d0(null);
                        crb crbVar = hcbVar.h;
                        crbVar.getClass();
                        crbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) y68Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    lqd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            fcb fcbVar = hcbVar.g;
                            if (fcbVar != null) {
                                long j4 = fcbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        crb crbVar2 = hcbVar.h;
                        crbVar2.getClass();
                        crbVar2.a.postDelayed(new gcb(hcbVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    hcbVar.c.e(new ic8(this, iOException, z));
                    ch6 a = hcb.a(y68Var, j, j2);
                    kq kqVar = hcbVar.f;
                    kqVar.getClass();
                    kqVar.s(a, 8, iOException, z);
                }
                return fh6Var;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    public s89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public s89(kjd kjdVar, ri0 ri0Var) {
        this.a = (byte) 25;
        this.b = ri0Var;
    }

    public s89() {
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
    public final void onError(vpc vpcVar, Exception exc) {
    }

    @Override
    public final void p(long j, boolean z) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }

    private final void u(hh6 hh6Var, long j, long j2, boolean z) {
    }

    private final void v(hh6 hh6Var, long j, long j2, int i) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
