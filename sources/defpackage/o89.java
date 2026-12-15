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
public final class o89 implements i89, kpc, bk, vt5, w59, tpc, v59, lra, jm0, bh6, e2c, o7a, e55, h9, ff8, oi9, OnSuccessListener, u9 {
    public final byte a;
    public Object b;

    public o89(jbe jbeVar) {
        this.a = (byte) 29;
        Charset charset = oie.a;
        this.b = jbeVar;
        jbeVar.a = this;
    }

    @Override
    public final int A0() {
        int i;
        hva hvaVar = (hva) this.b;
        jm0 d = d();
        if (d != null && hvaVar.d.g()) {
            i = d.A0();
        } else {
            i = 0;
        }
        jm0 o = o();
        if (o != null) {
            return hp2.f(hvaVar.a, o.A0(), i);
        }
        return i;
    }

    @Override
    public final void B(boolean z, float f) {
        ((c9b) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final c8 B0(String str) {
        fva fvaVar = ((nsa) this.b).J;
        return fvaVar.d(0, 0, null, str, true, true, fvaVar.n0);
    }

    public final void C(int i, Object obj, hqe hqeVar) {
        jbe jbeVar = (jbe) this.b;
        jbeVar.m(i, 3);
        hqeVar.f((z6e) obj, jbeVar.a);
        jbeVar.m(i, 4);
    }

    public final void D(int i, Object obj, hqe hqeVar) {
        z6e z6eVar = (z6e) obj;
        jbe jbeVar = (jbe) this.b;
        jbeVar.o((i << 3) | 2);
        jbeVar.o(z6eVar.b(hqeVar));
        hqeVar.f(z6eVar, jbeVar.a);
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        ((pp9) this.b).x0(i, i2, z);
    }

    @Override
    public final float J0() {
        float f;
        float f2;
        hva hvaVar = (hva) this.b;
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
            return bm.U1(f2, f, hvaVar.a);
        }
        if (hvaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final float K0() {
        float f;
        float f2;
        hva hvaVar = (hva) this.b;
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
            return bm.U1(f2, f, hvaVar.a);
        }
        if (hvaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final int K1() {
        int i;
        q87 q87Var;
        hva hvaVar = (hva) this.b;
        jm0 d = d();
        if (d != null) {
            i = d.K1();
        } else {
            i = 0;
        }
        if (hvaVar.a < 1.0f && (q87Var = hvaVar.d) != null) {
            return hp2.f(hvaVar.a, q87Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final int M() {
        int i;
        hva hvaVar = (hva) this.b;
        jm0 d = d();
        if (d != null && hvaVar.d.g()) {
            i = d.M();
        } else {
            i = 0;
        }
        jm0 o = o();
        if (o != null) {
            return hp2.f(hvaVar.a, o.M(), i);
        }
        return i;
    }

    @Override
    public final void a(String str) {
        s89 s89Var = (s89) this.b;
        if (s89Var.getParentActivity() != null) {
            v11.u(s89Var.getParentActivity(), str);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        xid xidVar = new xid((TaskCompletionSource) obj2);
        ujd ujdVar = (ujd) ((ajd) obj).k();
        Parcel e = ujdVar.e();
        int i = fjd.a;
        e.writeStrongBinder(xidVar);
        fjd.c(e, (ri0) this.b);
        ujdVar.f(e, 1);
    }

    @Override
    public final void b(j89 j89Var) {
        s89 s89Var = (s89) this.b;
        FrameLayout frameLayout = s89Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(j89Var);
        }
        if (s89Var.G == j89Var) {
            s89Var.G = null;
        }
        g99 g99Var = s89Var.d;
        if (g99Var != null) {
            g99Var.setScanHidden(false);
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
            return bm.U1(o.c1(), f, ((hva) this.b).a);
        }
        return f;
    }

    public final jm0 d() {
        q87 q87Var = ((hva) this.b).d;
        if (q87Var != null) {
            return q87Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final long e() {
        return ((un7) this.b).i0;
    }

    @Override
    public final c8 e2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        nsa nsaVar = (nsa) this.b;
        c8 e = nsaVar.J.e(0, i, str);
        if (z) {
            int i2 = vxb.j7;
            e.d(nsaVar.e0(i2), nsaVar.e0(i2));
        }
        e.setOnClickListener(new yy2(this, z2, runnable));
        return e;
    }

    @Override
    public final void f(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ok8 ok8Var = secretMediaViewer.E;
        if (ok8Var != null) {
            long U = ok8Var.U();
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
        int i = ewd.e("ProxyBillingActivityV2", intent).a;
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
            ewd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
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
            return hp2.f(((hva) this.b).a, o.g1(), i);
        }
        return i;
    }

    @Override
    public final Object mo21get() {
        switch (this.a) {
            case 7:
                return new b3a(b3a.d, (Context) ((pd3) this.b).b, "com.google.android.datatransport.events");
            default:
                return new cka((fta) ((v59) this.b).mo21get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        gyb gybVar = (gyb) this.b;
        return String.valueOf(Math.round((gybVar.a.getProgress() * gybVar.b) + 0.0f));
    }

    @Override
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ok8 ok8Var = secretMediaViewer.E;
        if (ok8Var != null) {
            ok8Var.f0();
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
            return hp2.f(((hva) this.b).a, o.h1(), i);
        }
        return i;
    }

    @Override
    public final void i(eh6 eh6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 12:
                return;
            default:
                u68 u68Var = (u68) eh6Var;
                dcb dcbVar = (dcb) this.b;
                if (dcbVar.j) {
                    zg6 a = dcb.a(u68Var, j, j2);
                    kq kqVar = dcbVar.f;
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
            return hp2.f(((hva) this.b).a, o.j0(), i);
        }
        return i;
    }

    @Override
    public final void k(boolean z, float f) {
        gyb gybVar = (gyb) this.b;
        gybVar.e.E0(Math.round((gybVar.b * f) + 0.0f), false);
    }

    @Override
    public final void l(eh6 eh6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 12:
                a93 a93Var = (a93) this.b;
                synchronized (nsd.b) {
                    z = nsd.c;
                }
                if (!z) {
                    a93Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                a93Var.a();
                return;
            default:
                u68 u68Var = (u68) eh6Var;
                if (((dcb) this.b).j) {
                    bcb bcbVar = (bcb) u68Var.f;
                    bcbVar.getClass();
                    dcb dcbVar = (dcb) this.b;
                    dcbVar.g = bcbVar;
                    dcbVar.c.e(new hra(this, bcbVar, (byte) 25));
                    dcb dcbVar2 = (dcb) this.b;
                    Uri uri = dcbVar2.d;
                    uri.getClass();
                    Uri uri2 = bcbVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && edf.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = edf.d(uri.toString(), uri2.toString());
                        }
                    }
                    dcbVar2.d = uri;
                    long j3 = bcbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    rqb rqbVar = ((dcb) this.b).h;
                    rqbVar.getClass();
                    rqbVar.a.postDelayed(new ccb((dcb) this.b, (byte) 0), j3);
                    zg6 a = dcb.a(u68Var, j, j2);
                    kq kqVar = ((dcb) this.b).f;
                    kqVar.getClass();
                    kqVar.p(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        ((un7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    public final jm0 o() {
        q87 q87Var;
        hva hvaVar = (hva) this.b;
        if (hvaVar.a < 1.0f && (q87Var = hvaVar.d) != null) {
            return q87Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        ue9 ue9Var = (ue9) this.b;
        if (z && ue9Var.n.S() >= 0) {
            ue9Var.x = true;
        }
        do8 do8Var = ue9Var.f;
        f49 f49Var = ue9Var.y;
        do8Var.a(z, true);
        bm.r(f49Var);
        if (z) {
            bm.g3(f49Var, 16L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        gtd gtdVar = (gtd) this.b;
        gtdVar.h = (kja) obj;
        hb1 hb1Var = gtdVar.g;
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
        return ((gyb) this.b).b;
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        ((ht9) this.b).u0(true);
    }

    @Override
    public final void r(eh6 eh6Var, long j, long j2, int i) {
        switch (this.a) {
            case 12:
                return;
            default:
                u68 u68Var = (u68) eh6Var;
                dcb dcbVar = (dcb) this.b;
                if (dcbVar.j) {
                    zg6 a = dcb.a(u68Var, j, j2);
                    kq kqVar = dcbVar.f;
                    kqVar.getClass();
                    kqVar.u(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    public final void s(ym9 ym9Var) {
        q7c q7cVar = (q7c) this.b;
        q7cVar.b = ym9Var;
        Iterator it = ((LinkedList) q7cVar.c).iterator();
        while (it.hasNext()) {
            ((khd) it.next()).b();
        }
        ((LinkedList) q7cVar.c).clear();
    }

    @Override
    public final Object w(an9 an9Var) {
        n1a n1aVar = (n1a) this.b;
        n1aVar.a = an9Var;
        return n1aVar;
    }

    @Override
    public final void w0() {
        ((nsa) this.b).J.a(-1);
    }

    @Override
    public final ch6 z(eh6 eh6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 12:
                ((a93) this.b).a.y(iOException);
                return s37.y;
            default:
                u68 u68Var = (u68) eh6Var;
                ch6 ch6Var = s37.y;
                dcb dcbVar = (dcb) this.b;
                if (dcbVar.j) {
                    if (iOException instanceof uo5) {
                        i2 = ((uo5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        s37 s37Var = dcbVar.i;
                        s37Var.getClass();
                        s37Var.d0(null);
                        rqb rqbVar = dcbVar.h;
                        rqbVar.getClass();
                        rqbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) u68Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    zpd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            bcb bcbVar = dcbVar.g;
                            if (bcbVar != null) {
                                long j4 = bcbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        rqb rqbVar2 = dcbVar.h;
                        rqbVar2.getClass();
                        rqbVar2.a.postDelayed(new ccb(dcbVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    dcbVar.c.e(new ec8(this, iOException, z));
                    zg6 a = dcb.a(u68Var, j, j2);
                    kq kqVar = dcbVar.f;
                    kqVar.getClass();
                    kqVar.s(a, 8, iOException, z);
                }
                return ch6Var;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    public o89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public o89(zid zidVar, ri0 ri0Var) {
        this.a = (byte) 25;
        this.b = ri0Var;
    }

    public o89() {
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
    public final void onError(mpc mpcVar, Exception exc) {
    }

    @Override
    public final void p(long j, boolean z) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }

    private final void u(eh6 eh6Var, long j, long j2, boolean z) {
    }

    private final void v(eh6 eh6Var, long j, long j2, int i) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
