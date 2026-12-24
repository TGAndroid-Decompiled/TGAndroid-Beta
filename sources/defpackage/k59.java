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
import android.util.Log;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.SecretMediaViewer;
public final class k59 implements l59, ja9, atc, bk, ku5, w79, ltc, v79, jta, im0, sh6, f5c, p9a, s55, h9, zg8, pk9, OnSuccessListener, u9 {
    public final byte a;
    public Object b;

    public k59(umd umdVar, ri0 ri0Var) {
        this.a = (byte) 26;
        this.b = ri0Var;
    }

    @Override
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        ((sr9) this.b).x0(i, i2, z);
    }

    @Override
    public final int H0() {
        int i;
        im0 a = a();
        im0 n = n();
        if (a != null) {
            i = a.H0();
        } else {
            i = 0;
        }
        if (n != null) {
            return fp2.f(((mxa) this.b).a, n.H0(), i);
        }
        return i;
    }

    @Override
    public final void I0() {
        ((kua) this.b).h.a(-1);
    }

    @Override
    public final th6 K(vh6 vh6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 13:
                ((v83) this.b).a.y(iOException);
                return b57.y;
            default:
                r88 r88Var = (r88) vh6Var;
                th6 th6Var = b57.y;
                deb debVar = (deb) this.b;
                if (debVar.j) {
                    if (iOException instanceof kp5) {
                        i2 = ((kp5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        b57 b57Var = debVar.i;
                        b57Var.getClass();
                        b57Var.g0(null);
                        ktb ktbVar = debVar.h;
                        ktbVar.getClass();
                        ktbVar.f();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) r88Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    rtd.f("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            beb bebVar = debVar.g;
                            if (bebVar != null) {
                                long j4 = bebVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        ktb ktbVar2 = debVar.h;
                        ktbVar2.getClass();
                        ktbVar2.a.postDelayed(new ceb(debVar, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    debVar.c.e(new n68(this, iOException, z));
                    qh6 a = deb.a(r88Var, j, j2);
                    kq kqVar = debVar.f;
                    kqVar.getClass();
                    kqVar.t(a, 8, iOException, z);
                }
                return th6Var;
        }
    }

    @Override
    public final c8 M0(String str) {
        kxa kxaVar = ((kua) this.b).h;
        return kxaVar.d(0, 0, null, str, true, true, kxaVar.n0);
    }

    @Override
    public final int P0() {
        int i;
        mxa mxaVar = (mxa) this.b;
        im0 a = a();
        if (a != null && mxaVar.d.g()) {
            i = a.P0();
        } else {
            i = 0;
        }
        im0 n = n();
        if (n != null) {
            return fp2.f(mxaVar.a, n.P0(), i);
        }
        return i;
    }

    @Override
    public final int P1() {
        int i;
        im0 a = a();
        im0 n = n();
        if (a != null) {
            i = a.P1();
        } else {
            i = 0;
        }
        if (n != null) {
            return fp2.f(((mxa) this.b).a, n.P1(), i);
        }
        return i;
    }

    @Override
    public final float S0() {
        float f;
        float f2;
        mxa mxaVar = (mxa) this.b;
        im0 a = a();
        im0 n = n();
        if (a != null) {
            f = a.S0();
        } else {
            f = -1.0f;
        }
        if (n != null) {
            f2 = n.S0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return bm.V1(f2, f, mxaVar.a);
        }
        if (mxaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final float T0() {
        float f;
        float f2;
        mxa mxaVar = (mxa) this.b;
        im0 a = a();
        im0 n = n();
        if (a != null) {
            f = a.T0();
        } else {
            f = -1.0f;
        }
        if (n != null) {
            f2 = n.T0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return bm.V1(f2, f, mxaVar.a);
        }
        if (mxaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    public final im0 a() {
        y97 y97Var = ((mxa) this.b).d;
        if (y97Var != null) {
            return y97Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        smd smdVar = new smd((TaskCompletionSource) obj2);
        pnd pndVar = (pnd) ((vmd) obj).k();
        Parcel e = pndVar.e();
        int i = and.a;
        e.writeStrongBinder(smdVar);
        and.c(e, (ri0) this.b);
        pndVar.f(e, 1);
    }

    @Override
    public final void c(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        lm8 lm8Var = secretMediaViewer.E;
        if (lm8Var != null) {
            long U = lm8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 13:
                return;
            default:
                r88 r88Var = (r88) vh6Var;
                deb debVar = (deb) this.b;
                if (debVar.j) {
                    qh6 a = deb.a(r88Var, j, j2);
                    kq kqVar = debVar.f;
                    kqVar.getClass();
                    kqVar.p(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i != 6 && i != 7 && i != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        lm8 lm8Var = secretMediaViewer.E;
        if (lm8Var != null) {
            lm8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
        }
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 8:
                return new b5a(b5a.d, (Context) ((lx5) this.b).a, "com.google.android.datatransport.events");
            default:
                return new fma((cva) ((v79) this.b).mo8get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        a1c a1cVar = (a1c) this.b;
        return String.valueOf(Math.round((a1cVar.a.getProgress() * a1cVar.b) + 0.0f));
    }

    @Override
    public final long h() {
        return ((cp7) this.b).i0;
    }

    @Override
    public final void i(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = d0e.e("ProxyBillingActivityV2", intent).a;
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
            d0e.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final int j() {
        int i;
        y97 y97Var;
        mxa mxaVar = (mxa) this.b;
        im0 a = a();
        if (a != null) {
            i = a.j();
        } else {
            i = 0;
        }
        if (mxaVar.a < 1.0f && (y97Var = mxaVar.d) != null) {
            return fp2.f(mxaVar.a, y97Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final void l(boolean z, float f) {
        a1c a1cVar = (a1c) this.b;
        a1cVar.e.E0(Math.round((a1cVar.b * f) + 0.0f), false);
    }

    @Override
    public final void m(vh6 vh6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 13:
                v83 v83Var = (v83) this.b;
                synchronized (gwd.b) {
                    z = gwd.c;
                }
                if (!z) {
                    v83Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                v83Var.a();
                return;
            default:
                r88 r88Var = (r88) vh6Var;
                if (((deb) this.b).j) {
                    beb bebVar = (beb) r88Var.f;
                    bebVar.getClass();
                    deb debVar = (deb) this.b;
                    debVar.g = bebVar;
                    debVar.c.e(new c7b(this, bebVar, (byte) 6));
                    deb debVar2 = (deb) this.b;
                    Uri uri = debVar2.d;
                    uri.getClass();
                    Uri uri2 = bebVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && ygf.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = ygf.d(uri.toString(), uri2.toString());
                        }
                    }
                    debVar2.d = uri;
                    long j3 = bebVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    ktb ktbVar = ((deb) this.b).h;
                    ktbVar.getClass();
                    ktbVar.a.postDelayed(new ceb((deb) this.b, (byte) 0), j3);
                    qh6 a = deb.a(r88Var, j, j2);
                    kq kqVar = ((deb) this.b).f;
                    kqVar.getClass();
                    kqVar.q(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final int m0() {
        return ((a1c) this.b).b;
    }

    @Override
    public final c8 m2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        kua kuaVar = (kua) this.b;
        c8 e = kuaVar.h.e(0, i, str);
        if (z) {
            int i2 = p0c.j7;
            e.d(kuaVar.d0(i2), kuaVar.d0(i2));
        }
        e.setOnClickListener(new vy2(this, z2, runnable));
        return e;
    }

    public final im0 n() {
        y97 y97Var;
        mxa mxaVar = (mxa) this.b;
        if (mxaVar.a < 1.0f && (y97Var = mxaVar.d) != null) {
            return y97Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
        ((iv9) this.b).u0(true);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        vg9 vg9Var = (vg9) this.b;
        if (z && vg9Var.n.S() >= 0) {
            vg9Var.x = true;
        }
        zp8 zp8Var = vg9Var.f;
        j69 j69Var = vg9Var.y;
        zp8Var.a(z, true);
        bm.r(j69Var);
        if (z) {
            bm.h3(j69Var, 16L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        dxd dxdVar = (dxd) this.b;
        dxdVar.h = (nla) obj;
        eb1 eb1Var = dxdVar.g;
        if (eb1Var != null) {
            eb1Var.a();
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public final void q(on9 on9Var) {
        gt2 gt2Var = (gt2) this.b;
        gt2Var.a = on9Var;
        Iterator it = ((LinkedList) gt2Var.b).iterator();
        while (it.hasNext()) {
            ((hld) it.next()).b();
        }
        ((LinkedList) gt2Var.b).clear();
    }

    @Override
    public final void r(String str) {
        sa9 sa9Var = (sa9) this.b;
        if (sa9Var.getParentActivity() != null) {
            s11.u(sa9Var.getParentActivity(), str);
        }
    }

    @Override
    public final int r0() {
        int i;
        mxa mxaVar = (mxa) this.b;
        im0 a = a();
        if (a != null && mxaVar.d.g()) {
            i = a.r0();
        } else {
            i = 0;
        }
        im0 n = n();
        if (n != null) {
            return fp2.f(mxaVar.a, n.r0(), i);
        }
        return i;
    }

    @Override
    public final void s(ka9 ka9Var) {
        sa9 sa9Var = (sa9) this.b;
        FrameLayout frameLayout = sa9Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(ka9Var);
        }
        if (sa9Var.G == ka9Var) {
            sa9Var.G = null;
        }
        hb9 hb9Var = sa9Var.d;
        if (hb9Var != null) {
            hb9Var.setScanHidden(false);
        }
    }

    @Override
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        switch (this.a) {
            case 13:
                return;
            default:
                r88 r88Var = (r88) vh6Var;
                deb debVar = (deb) this.b;
                if (debVar.j) {
                    qh6 a = deb.a(r88Var, j, j2);
                    kq kqVar = debVar.f;
                    kqVar.getClass();
                    kqVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final void v(boolean z, float f) {
        ((bbb) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final Object x(cp9 cp9Var) {
        m3a m3aVar = (m3a) this.b;
        m3aVar.a = cp9Var;
        return m3aVar;
    }

    @Override
    public final float x1() {
        float f;
        im0 a = a();
        im0 n = n();
        if (a != null) {
            f = a.x1();
        } else {
            f = 0.0f;
        }
        if (n != null) {
            return bm.V1(n.x1(), f, ((mxa) this.b).a);
        }
        return f;
    }

    @Override
    public final int y1() {
        int i;
        im0 a = a();
        im0 n = n();
        if (a != null) {
            i = a.y1();
        } else {
            i = 0;
        }
        if (n != null) {
            return fp2.f(((mxa) this.b).a, n.y1(), i);
        }
        return i;
    }

    @Override
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        ((cp7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    public k59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public k59() {
        this.a = (byte) 22;
    }

    @Override
    public final void A() {
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void C(float f) {
    }

    @Override
    public final void E(boolean z) {
    }

    @Override
    public final void I(float f) {
    }

    @Override
    public final void O(long j) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void V(float f) {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void b0(float f) {
    }

    @Override
    public final void f(float f) {
    }

    @Override
    public final void g0(float f) {
    }

    @Override
    public final void i0(long j) {
    }

    @Override
    public final void k(float f) {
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
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void H(float f, int i) {
    }

    @Override
    public final void T(float f, int i) {
    }

    @Override
    public final void a0(float f, int i) {
    }

    @Override
    public final void h0(int i, long j) {
    }

    @Override
    public final void onError(ctc ctcVar, Exception exc) {
    }

    @Override
    public final void p(long j, boolean z) {
    }

    private final void B(vh6 vh6Var, long j, long j2, int i) {
    }

    private final void y(vh6 vh6Var, long j, long j2, boolean z) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
