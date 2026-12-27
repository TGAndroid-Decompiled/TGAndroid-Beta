package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
public final class qs8 implements y2f, wn0, xb9, yg9, ple, bl, tz5, ie9, r0b, mn6, hwd, uga, za5, pf2, mo8, cr9, ydf {
    public final byte a;
    public final Object b;

    public qs8(coe coeVar, aoe aoeVar, x63 x63Var) {
        this.a = (byte) 24;
        coeVar.getClass();
        aoeVar.getClass();
        x63Var.getClass();
        this.b = new sh8(coeVar, aoeVar, x63Var);
    }

    @Override
    public final void A0() {
        ((s1b) this.b).h.a(-1);
    }

    @Override
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        ((ey9) this.b).E0(i, i2, z);
    }

    @Override
    public final c8 E0(String str) {
        u4b u4bVar = ((s1b) this.b).h;
        return u4bVar.d(0, 0, null, str, true, true, u4bVar.q0);
    }

    @Override
    public final int E1() {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                jo0 jo0Var = profileActivity.X5;
                return ord.q1(profileActivity.t2(), jo0Var.a(jo0Var.b));
            default:
                wn0 f = f();
                wn0 k = k();
                if (f != null) {
                    i = f.E1();
                } else {
                    i = 0;
                }
                if (k != null) {
                    return gr2.f(((w4b) obj).a, k.E1(), i);
                }
                return i;
        }
    }

    @Override
    public final void F0(zg9 zg9Var) {
        hh9 hh9Var = (hh9) this.b;
        FrameLayout frameLayout = hh9Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(zg9Var);
        }
        if (hh9Var.J == zg9Var) {
            hh9Var.J = null;
        }
        vh9 vh9Var = hh9Var.d;
        if (vh9Var != null) {
            vh9Var.setScanHidden(false);
        }
    }

    @Override
    public final void G(pn6 pn6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 16:
                cb3 cb3Var = (cb3) this.b;
                synchronized (jpf.b) {
                    z = jpf.c;
                }
                if (!z) {
                    cb3Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                cb3Var.a();
                return;
            default:
                ye8 ye8Var = (ye8) pn6Var;
                if (((s26) this.b).a) {
                    rlb rlbVar = (rlb) ye8Var.f;
                    rlbVar.getClass();
                    s26 s26Var = (s26) this.b;
                    s26Var.h = rlbVar;
                    ((a1c) s26Var.d).f(new jbb(this, rlbVar, (byte) 18));
                    s26 s26Var2 = (s26) this.b;
                    Uri uri = (Uri) s26Var2.e;
                    uri.getClass();
                    Uri uri2 = rlbVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && oah.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = oah.d(uri.toString(), uri2.toString());
                        }
                    }
                    s26Var2.e = uri;
                    long j3 = rlbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    a1c a1cVar = (a1c) ((s26) this.b).i;
                    a1cVar.getClass();
                    a1cVar.g(new slb((s26) this.b, (byte) 0), j3);
                    kn6 a = s26.a(ye8Var, j, j2);
                    jr jrVar = (jr) ((s26) this.b).g;
                    jrVar.getClass();
                    jrVar.q(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final int G0() {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                jo0 jo0Var = profileActivity.X5;
                return gr2.f(profileActivity.t2(), 352321535, jo0Var.a(jo0Var.d));
            default:
                w4b w4bVar = (w4b) obj;
                wn0 f = f();
                if (f != null && w4bVar.d.h()) {
                    i = f.G0();
                } else {
                    i = 0;
                }
                wn0 k = k();
                if (k != null) {
                    return gr2.f(w4bVar.a, k.G0(), i);
                }
                return i;
        }
    }

    @Override
    public final void I(int i, int i2, float f, float f2, Matrix matrix) {
        ((zu7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final float J0() {
        float f;
        float f2 = -1.0f;
        switch (this.a) {
            case 3:
                return -1.0f;
            default:
                w4b w4bVar = (w4b) this.b;
                wn0 f3 = f();
                wn0 k = k();
                if (f3 != null) {
                    f2 = f3.J0();
                }
                if (k != null) {
                    f = k.J0();
                } else {
                    f = f2;
                }
                if (f >= 0.0f && f2 >= 0.0f) {
                    return an.V1(f, f2, w4bVar.a);
                }
                if (w4bVar.a < 0.5f) {
                    return f;
                }
                return f2;
        }
    }

    @Override
    public final float K0() {
        float f;
        float f2 = -1.0f;
        switch (this.a) {
            case 3:
                return -1.0f;
            default:
                w4b w4bVar = (w4b) this.b;
                wn0 f3 = f();
                wn0 k = k();
                if (f3 != null) {
                    f2 = f3.K0();
                }
                if (k != null) {
                    f = k.K0();
                } else {
                    f = f2;
                }
                if (f >= 0.0f && f2 >= 0.0f) {
                    return an.V1(f, f2, w4bVar.a);
                }
                if (w4bVar.a < 0.5f) {
                    return f;
                }
                return f2;
        }
    }

    @Override
    public final yu8 K1() {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final void M(Bundle bundle) {
        mff mffVar = (mff) this.b;
        ReentrantLock reentrantLock = mffVar.o;
        reentrantLock.lock();
        try {
            mffVar.m = nx2.f;
            mffVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final nn6 N0(pn6 pn6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                ((cb3) obj).a.y(iOException);
                return ta7.y;
            default:
                ye8 ye8Var = (ye8) pn6Var;
                nn6 nn6Var = ta7.y;
                s26 s26Var = (s26) obj;
                if (s26Var.a) {
                    if (iOException instanceof pu5) {
                        i2 = ((pu5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        ta7 ta7Var = (ta7) s26Var.j;
                        ta7Var.getClass();
                        ta7Var.i0(null);
                        a1c a1cVar = (a1c) s26Var.i;
                        a1cVar.getClass();
                        a1cVar.h();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) ye8Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    rmf.g("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            rlb rlbVar = (rlb) s26Var.h;
                            if (rlbVar != null) {
                                long j4 = rlbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        a1c a1cVar2 = (a1c) s26Var.i;
                        a1cVar2.getClass();
                        a1cVar2.g(new slb(s26Var, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    ((a1c) s26Var.d).f(new vc8(this, iOException, z));
                    kn6 a = s26.a(ye8Var, j, j2);
                    jr jrVar = (jr) s26Var.g;
                    jrVar.getClass();
                    jrVar.t(a, 8, iOException, z);
                }
                return nn6Var;
        }
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override
    public final by1 T() {
        return null;
    }

    public final xne V0(Class cls) {
        String str;
        String a;
        sm2 a2 = cq9.a(cls);
        sh8 sh8Var = (sh8) this.b;
        Map map = sm2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = e4g.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = e4g.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return sh8Var.P(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        po6.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final void Y(boolean z, float f) {
        ((sib) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    public final boolean Y0() {
        zdf zdfVar = ((mdf) this.b).d;
        if (zdfVar != null && zdfVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override
    public final void a(int i, Serializable serializable) {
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
    public final boolean a0() {
        return false;
    }

    public final void a1(te4 te4Var, qe4 qe4Var) {
        int b;
        c7e c7eVar = (c7e) this.b;
        c7eVar.c();
        el6 el6Var = c7eVar.f;
        m6a m6aVar = new m6a(this, te4Var, qe4Var);
        int i = -1;
        el6Var.e(-1, m6aVar);
        if (c7eVar.a()) {
            ?? obj = new Object();
            if (Looper.myLooper() == c7eVar.k) {
                og3 og3Var = c7eVar.o;
                if (og3Var == 0) {
                    b = 0;
                } else {
                    b = og3Var.b(obj);
                }
                if (b == 2) {
                    i = obj.a;
                }
                if (c7eVar.s == null) {
                    c7eVar.d();
                }
                p14 p14Var = c7eVar.s;
                p14Var.getClass();
                p14Var.f(i, qe4Var, te4Var);
            } else {
                dld.b("Transformer is accessed on the wrong thread.");
                return;
            }
        }
        c7eVar.o = null;
    }

    @Override
    public final c8 a2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        s1b s1bVar = (s1b) this.b;
        c8 e = s1bVar.h.e(0, i, str);
        if (z) {
            int i2 = ord.j7;
            e.d(s1bVar.d0(i2), s1bVar.d0(i2));
        }
        e.setOnClickListener(new x03(this, z2, runnable));
        return e;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        yef yefVar = (yef) ((odf) obj).k();
        Parcel c = yefVar.c();
        eef.b(c, (ndf) this.b);
        try {
            yefVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final void c(String str) {
        hh9 hh9Var = (hh9) this.b;
        if (hh9Var.getParentActivity() != null) {
            g31.u(hh9Var.getParentActivity(), str);
        }
    }

    @Override
    public final void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final void e(nx2 nx2Var) {
        mff mffVar = (mff) this.b;
        ReentrantLock reentrantLock = mffVar.o;
        reentrantLock.lock();
        try {
            mffVar.m = nx2Var;
            mffVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final wn0 f() {
        qf7 qf7Var = ((w4b) this.b).d;
        if (qf7Var != null) {
            return qf7Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final long g() {
        return ((zu7) this.b).i0;
    }

    @Override
    public final Object mo11get() {
        return new pta((k2b) ((ie9) this.b).mo11get());
    }

    @Override
    public final CharSequence getContentDescription() {
        zrd zrdVar = (zrd) this.b;
        return String.valueOf(Math.round((zrdVar.a.getProgress() * zrdVar.b) + 0.0f));
    }

    @Override
    public final void h(ArrayList arrayList) {
        jq2 jq2Var = (jq2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                vpa vpaVar = (vpa) arrayList.get(0);
                if (vpaVar.c != null) {
                    File B = hk4.B(4);
                    jq2Var.f = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = an.f1();
                    Bitmap H = nz5.H(vpaVar.c, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) jq2Var.f));
                    ((z2f) jq2Var.e).b((File) jq2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override
    public final int h0() {
        return ((zrd) this.b).b;
    }

    @Override
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        nxd nxdVar = (nxd) this.b;
        if (nxdVar.O.getDelegate() != null) {
            return nxdVar.O.getDelegate().h1(nxdVar.O, q9cVar, z);
        }
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final void j0(Canvas canvas, m2f m2fVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(m2fVar.j);
        paint.setAlpha(m2fVar.a);
        canvas.drawRect(m2fVar.b, paint);
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    public final wn0 k() {
        qf7 qf7Var;
        w4b w4bVar = (w4b) this.b;
        if (w4bVar.a < 1.0f && (qf7Var = w4bVar.d) != null) {
            return qf7Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        return false;
    }

    @Override
    public final int l() {
        int i;
        qf7 qf7Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                jo0 jo0Var = profileActivity.X5;
                return ord.q1(profileActivity.t2(), jo0Var.a(jo0Var.e));
            default:
                w4b w4bVar = (w4b) obj;
                wn0 f = f();
                if (f != null) {
                    i = f.l();
                } else {
                    i = 0;
                }
                if (w4bVar.a < 1.0f && (qf7Var = w4bVar.d) != null) {
                    return gr2.f(w4bVar.a, qf7Var.getButtonsGlassBackgroundColor(), i);
                }
                return i;
        }
    }

    @Override
    public final rpd l2() {
        return null;
    }

    @Override
    public final int m0() {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                jo0 jo0Var = profileActivity.X5;
                return gr2.f(profileActivity.t2(), 553648127, jo0Var.a(jo0Var.c));
            default:
                w4b w4bVar = (w4b) obj;
                wn0 f = f();
                if (f != null && w4bVar.d.h()) {
                    i = f.m0();
                } else {
                    i = 0;
                }
                wn0 k = k();
                if (k != null) {
                    return gr2.f(w4bVar.a, k.m0(), i);
                }
                return i;
        }
    }

    public final void n1(float f) {
        ht8 ht8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (photoViewer.J2 != null || ((ht8Var = photoViewer.j0) != null && ht8Var.y)) {
                    if (!photoViewer.L8 && photoViewer.b8.getVisibility() == 0) {
                        f = ((photoViewer.c8.getRightProgress() - photoViewer.c8.getLeftProgress()) * f) + photoViewer.c8.getLeftProgress();
                    }
                    long A0 = photoViewer.A0();
                    if (A0 == -9223372036854775807L) {
                        photoViewer.d3 = f;
                    } else {
                        photoViewer.D1((int) (f * ((float) A0)));
                    }
                    photoViewer.m2(false);
                    photoViewer.x3 = false;
                    return;
                }
                return;
            default:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                us8 us8Var = secretMediaViewer.H;
                if (us8Var != null) {
                    long U = us8Var.U();
                    if (U != -9223372036854775807L) {
                        secretMediaViewer.H.p0(f * ((float) U), false);
                    }
                    secretMediaViewer.H.g0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(boolean z, float f) {
        zrd zrdVar = (zrd) this.b;
        zrdVar.e.L0(Math.round((zrdVar.b * f) + 0.0f), false);
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final float o1() {
        float f = 0.0f;
        switch (this.a) {
            case 3:
                return 0.0f;
            default:
                wn0 f2 = f();
                wn0 k = k();
                if (f2 != null) {
                    f = f2.o1();
                }
                if (k != null) {
                    return an.V1(k.o1(), f, ((w4b) this.b).a);
                }
                return f;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        jn9 jn9Var = (jn9) this.b;
        if (z && jn9Var.n.S() >= 0) {
            jn9Var.x = true;
        }
        hw8 hw8Var = jn9Var.f;
        d99 d99Var = jn9Var.y;
        hw8Var.a(z, true);
        an.r(d99Var);
        if (z) {
            an.i3(d99Var, 16L);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void p(pn6 pn6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 16:
                return;
            default:
                ye8 ye8Var = (ye8) pn6Var;
                s26 s26Var = (s26) this.b;
                if (s26Var.a) {
                    kn6 a = s26.a(ye8Var, j, j2);
                    jr jrVar = (jr) s26Var.g;
                    jrVar.getClass();
                    jrVar.p(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final int p1() {
        int i = 0;
        switch (this.a) {
            case 3:
                return 0;
            default:
                wn0 f = f();
                wn0 k = k();
                if (f != null) {
                    i = f.p1();
                }
                if (k != null) {
                    return gr2.f(((w4b) this.b).a, k.p1(), i);
                }
                return i;
        }
    }

    @Override
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void s(int i) {
        mff mffVar = (mff) this.b;
        ReentrantLock reentrantLock = mffVar.o;
        reentrantLock.lock();
        try {
            if (mffVar.n) {
                mffVar.n = false;
                mffVar.b.s(i);
                mffVar.m = null;
                mffVar.l = null;
            } else {
                mffVar.n = true;
                mffVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
        ((u1a) this.b).u0(true);
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override
    public final void w0(pn6 pn6Var, long j, long j2, int i) {
        switch (this.a) {
            case 16:
                return;
            default:
                ye8 ye8Var = (ye8) pn6Var;
                s26 s26Var = (s26) this.b;
                if (s26Var.a) {
                    kn6 a = s26.a(ye8Var, j, j2);
                    jr jrVar = (jr) s26Var.g;
                    jrVar.getClass();
                    jrVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final void x0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((jq2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final int z0() {
        int i = 0;
        switch (this.a) {
            case 3:
                return 0;
            default:
                wn0 f = f();
                wn0 k = k();
                if (f != null) {
                    i = f.z0();
                }
                if (k != null) {
                    return gr2.f(((w4b) this.b).a, k.z0(), i);
                }
                return i;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void T1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void x() {
    }

    public qs8() {
        this.a = (byte) 1;
        this.b = new Paint();
    }

    public qs8(coe coeVar, aoe aoeVar) {
        this(coeVar, aoeVar, v63.b);
        this.a = (byte) 24;
        coeVar.getClass();
    }

    @Override
    public final void B(wf2 wf2Var) {
    }

    @Override
    public final void D0(wf2 wf2Var) {
    }

    @Override
    public final void D1(float f) {
    }

    @Override
    public final void F(wf2 wf2Var) {
    }

    @Override
    public final void H0(float f) {
    }

    @Override
    public final void H1(wf2 wf2Var) {
    }

    @Override
    public final void J1(wf2 wf2Var) {
    }

    @Override
    public final void L0(wf2 wf2Var) {
    }

    @Override
    public final void P(wf2 wf2Var) {
    }

    @Override
    public final void P1(wf2 wf2Var) {
    }

    @Override
    public final void Q0(wf2 wf2Var) {
    }

    @Override
    public final void R(wf2 wf2Var) {
    }

    @Override
    public final void R1(float f) {
    }

    @Override
    public final void T0(wf2 wf2Var) {
    }

    @Override
    public final void U(vh7 vh7Var) {
    }

    @Override
    public final void W0(wf2 wf2Var) {
    }

    @Override
    public final void X0(long j) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void Z0(wf2 wf2Var) {
    }

    @Override
    public final void Z1(float f) {
    }

    @Override
    public final void c0(float f) {
    }

    @Override
    public final void e0(vh7 vh7Var) {
    }

    @Override
    public final void e1(boolean z) {
    }

    @Override
    public final void e2(wf2 wf2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g1(wf2 wf2Var) {
    }

    @Override
    public final void g2(long j) {
    }

    @Override
    public final void i0(wf2 wf2Var) {
    }

    @Override
    public final void m(int i) {
    }

    @Override
    public final void m1(sh7 sh7Var) {
    }

    @Override
    public final void m2(wf2 wf2Var) {
    }

    @Override
    public final void n(wf2 wf2Var) {
    }

    @Override
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override
    public final void onSeekFinished(nl nlVar) {
    }

    @Override
    public final void onSeekStarted(nl nlVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void s0(boolean z) {
    }

    @Override
    public final void t(float f) {
    }

    @Override
    public final void t1(float f) {
    }

    @Override
    public final void w1(wf2 wf2Var) {
    }

    @Override
    public final void z(float f) {
    }

    public qs8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public qs8(by4 by4Var) {
        this(by4Var.f(), by4Var.c(), by4Var.d());
        this.a = (byte) 24;
        by4Var.getClass();
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void C(long j, boolean z) {
    }

    @Override
    public final void C0(float f, int i) {
    }

    @Override
    public final void G1(float f, int i) {
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override
    public final void b2(int i, long j) {
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void onError(rle rleVar, Exception exc) {
    }

    @Override
    public final void q1(float f, int i) {
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void c2(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void f1(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(wf2 wf2Var, float f, float f2) {
    }

    private final void c1(pn6 pn6Var, long j, long j2, boolean z) {
    }

    private final void d1(pn6 pn6Var, long j, long j2, int i) {
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void p0(wf2 wf2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override
    public final void H(wf2 wf2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
