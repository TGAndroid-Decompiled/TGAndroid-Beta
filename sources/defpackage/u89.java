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
public final class u89 implements o89, vpc, bk, au5, c69, fqc, b69, rra, jm0, gh6, q2c, u7a, j55, h9, lf8, ui9, OnSuccessListener, u9 {
    public final byte a;
    public Object b;

    public u89(xbe xbeVar) {
        this.a = (byte) 29;
        Charset charset = cje.a;
        this.b = xbeVar;
        xbeVar.a = this;
    }

    @Override
    public final int A0() {
        int i;
        nva nvaVar = (nva) this.b;
        jm0 a = a();
        if (a != null && nvaVar.d.g()) {
            i = a.A0();
        } else {
            i = 0;
        }
        jm0 d = d();
        if (d != null) {
            return hp2.f(nvaVar.a, d.A0(), i);
        }
        return i;
    }

    @Override
    public final void B(boolean z, float f) {
        ((i9b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final c8 B0(String str) {
        lva lvaVar = ((tsa) this.b).J;
        return lvaVar.d(0, 0, null, str, true, true, lvaVar.n0);
    }

    public final void C(int i, Object obj, vqe vqeVar) {
        xbe xbeVar = (xbe) this.b;
        xbeVar.m(i, 3);
        vqeVar.f((n7e) obj, xbeVar.a);
        xbeVar.m(i, 4);
    }

    public final void D(int i, Object obj, vqe vqeVar) {
        n7e n7eVar = (n7e) obj;
        xbe xbeVar = (xbe) this.b;
        xbeVar.o((i << 3) | 2);
        xbeVar.o(n7eVar.b(vqeVar));
        vqeVar.f(n7eVar, xbeVar.a);
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        ((wp9) this.b).x0(i, i2, z);
    }

    @Override
    public final float J0() {
        float f;
        float f2;
        nva nvaVar = (nva) this.b;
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
            return bm.U1(f2, f, nvaVar.a);
        }
        if (nvaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final float K0() {
        float f;
        float f2;
        nva nvaVar = (nva) this.b;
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
            return bm.U1(f2, f, nvaVar.a);
        }
        if (nvaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final int K1() {
        int i;
        w87 w87Var;
        nva nvaVar = (nva) this.b;
        jm0 a = a();
        if (a != null) {
            i = a.K1();
        } else {
            i = 0;
        }
        if (nvaVar.a < 1.0f && (w87Var = nvaVar.d) != null) {
            return hp2.f(nvaVar.a, w87Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final int M() {
        int i;
        nva nvaVar = (nva) this.b;
        jm0 a = a();
        if (a != null && nvaVar.d.g()) {
            i = a.M();
        } else {
            i = 0;
        }
        jm0 d = d();
        if (d != null) {
            return hp2.f(nvaVar.a, d.M(), i);
        }
        return i;
    }

    public final jm0 a() {
        w87 w87Var = ((nva) this.b).d;
        if (w87Var != null) {
            return w87Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        kjd kjdVar = new kjd((TaskCompletionSource) obj2);
        hkd hkdVar = (hkd) ((njd) obj).k();
        Parcel e = hkdVar.e();
        int i = sjd.a;
        e.writeStrongBinder(kjdVar);
        sjd.c(e, (ri0) this.b);
        hkdVar.f(e, 1);
    }

    @Override
    public final void b(String str) {
        y89 y89Var = (y89) this.b;
        if (y89Var.getParentActivity() != null) {
            v11.u(y89Var.getParentActivity(), str);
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
            return bm.U1(d.c1(), f, ((nva) this.b).a);
        }
        return f;
    }

    public final jm0 d() {
        w87 w87Var;
        nva nvaVar = (nva) this.b;
        if (nvaVar.a < 1.0f && (w87Var = nvaVar.d) != null) {
            return w87Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final long e() {
        return ((ao7) this.b).i0;
    }

    @Override
    public final c8 e2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        tsa tsaVar = (tsa) this.b;
        c8 e = tsaVar.J.e(0, i, str);
        if (z) {
            int i2 = gyb.j7;
            e.d(tsaVar.e0(i2), tsaVar.e0(i2));
        }
        e.setOnClickListener(new yy2(this, z2, runnable));
        return e;
    }

    @Override
    public final void f(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        uk8 uk8Var = secretMediaViewer.E;
        if (uk8Var != null) {
            long U = uk8Var.U();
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
        int i = swd.e("ProxyBillingActivityV2", intent).a;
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
            swd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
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
            return hp2.f(((nva) this.b).a, d.g1(), i);
        }
        return i;
    }

    @Override
    public final Object mo22get() {
        switch (this.a) {
            case 7:
                return new h3a(h3a.d, (Context) ((pd3) this.b).b, "com.google.android.datatransport.events");
            default:
                return new ika((lta) ((b69) this.b).mo22get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        ryb rybVar = (ryb) this.b;
        return String.valueOf(Math.round((rybVar.a.getProgress() * rybVar.b) + 0.0f));
    }

    @Override
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        uk8 uk8Var = secretMediaViewer.E;
        if (uk8Var != null) {
            uk8Var.f0();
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
            return hp2.f(((nva) this.b).a, d.h1(), i);
        }
        return i;
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 12:
                return;
            default:
                a78 a78Var = (a78) jh6Var;
                jcb jcbVar = (jcb) this.b;
                if (jcbVar.j) {
                    eh6 a = jcb.a(a78Var, j, j2);
                    kq kqVar = jcbVar.f;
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
            return hp2.f(((nva) this.b).a, d.j0(), i);
        }
        return i;
    }

    @Override
    public final void k(boolean z, float f) {
        ryb rybVar = (ryb) this.b;
        rybVar.e.E0(Math.round((rybVar.b * f) + 0.0f), false);
    }

    @Override
    public final void l(jh6 jh6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 12:
                a93 a93Var = (a93) this.b;
                synchronized (btd.b) {
                    z = btd.c;
                }
                if (!z) {
                    a93Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                a93Var.a();
                return;
            default:
                a78 a78Var = (a78) jh6Var;
                if (((jcb) this.b).j) {
                    hcb hcbVar = (hcb) a78Var.f;
                    hcbVar.getClass();
                    jcb jcbVar = (jcb) this.b;
                    jcbVar.g = hcbVar;
                    jcbVar.c.e(new dra(this, hcbVar, (byte) 26));
                    jcb jcbVar2 = (jcb) this.b;
                    Uri uri = jcbVar2.d;
                    uri.getClass();
                    Uri uri2 = hcbVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && sdf.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = sdf.d(uri.toString(), uri2.toString());
                        }
                    }
                    jcbVar2.d = uri;
                    long j3 = hcbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    erb erbVar = ((jcb) this.b).h;
                    erbVar.getClass();
                    erbVar.a.postDelayed(new icb((jcb) this.b, (byte) 0), j3);
                    eh6 a = jcb.a(a78Var, j, j2);
                    kq kqVar = ((jcb) this.b).f;
                    kqVar.getClass();
                    kqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        ((ao7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final void o(p89 p89Var) {
        y89 y89Var = (y89) this.b;
        FrameLayout frameLayout = y89Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(p89Var);
        }
        if (y89Var.G == p89Var) {
            y89Var.G = null;
        }
        m99 m99Var = y89Var.d;
        if (m99Var != null) {
            m99Var.setScanHidden(false);
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        af9 af9Var = (af9) this.b;
        if (z && af9Var.n.S() >= 0) {
            af9Var.x = true;
        }
        jo8 jo8Var = af9Var.f;
        j49 j49Var = af9Var.y;
        jo8Var.a(z, true);
        bm.r(j49Var);
        if (z) {
            bm.g3(j49Var, 16L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        utd utdVar = (utd) this.b;
        utdVar.h = (qja) obj;
        hb1 hb1Var = utdVar.g;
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
        return ((ryb) this.b).b;
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        ((nt9) this.b).u0(true);
    }

    @Override
    public final void r(jh6 jh6Var, long j, long j2, int i) {
        switch (this.a) {
            case 12:
                return;
            default:
                a78 a78Var = (a78) jh6Var;
                jcb jcbVar = (jcb) this.b;
                if (jcbVar.j) {
                    eh6 a = jcb.a(a78Var, j, j2);
                    kq kqVar = jcbVar.f;
                    kqVar.getClass();
                    kqVar.u(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    public final void s(en9 en9Var) {
        b8c b8cVar = (b8c) this.b;
        b8cVar.b = en9Var;
        Iterator it = ((LinkedList) b8cVar.c).iterator();
        while (it.hasNext()) {
            ((xhd) it.next()).b();
        }
        ((LinkedList) b8cVar.c).clear();
    }

    @Override
    public final Object w(gn9 gn9Var) {
        t1a t1aVar = (t1a) this.b;
        t1aVar.a = gn9Var;
        return t1aVar;
    }

    @Override
    public final void w0() {
        ((tsa) this.b).J.a(-1);
    }

    @Override
    public final hh6 z(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 12:
                ((a93) this.b).a.y(iOException);
                return y37.y;
            default:
                a78 a78Var = (a78) jh6Var;
                hh6 hh6Var = y37.y;
                jcb jcbVar = (jcb) this.b;
                if (jcbVar.j) {
                    if (iOException instanceof zo5) {
                        i2 = ((zo5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        y37 y37Var = jcbVar.i;
                        y37Var.getClass();
                        y37Var.d0(null);
                        erb erbVar = jcbVar.h;
                        erbVar.getClass();
                        erbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) a78Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    nqd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            hcb hcbVar = jcbVar.g;
                            if (hcbVar != null) {
                                long j4 = hcbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        erb erbVar2 = jcbVar.h;
                        erbVar2.getClass();
                        erbVar2.a.postDelayed(new icb(jcbVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    jcbVar.c.e(new kc8(this, iOException, z));
                    eh6 a = jcb.a(a78Var, j, j2);
                    kq kqVar = jcbVar.f;
                    kqVar.getClass();
                    kqVar.s(a, 8, iOException, z);
                }
                return hh6Var;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    public u89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public u89(mjd mjdVar, ri0 ri0Var) {
        this.a = (byte) 25;
        this.b = ri0Var;
    }

    public u89() {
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
    public final void onError(xpc xpcVar, Exception exc) {
    }

    @Override
    public final void p(long j, boolean z) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }

    private final void u(jh6 jh6Var, long j, long j2, boolean z) {
    }

    private final void v(jh6 jh6Var, long j, long j2, int i) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
