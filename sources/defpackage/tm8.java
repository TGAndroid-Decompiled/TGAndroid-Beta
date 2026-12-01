package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.ThemeActivity;
public class tm8 implements rv7, jkc, li8, bz8, w39, gj, nq5, skc, i19, ana, ml0, via, k18, qp6, k3a, b2a, bc8, ie9, ecd {
    public final byte a;
    public final Object b;

    public tm8(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = new SparseArray();
                return;
            default:
                this.b = new ArrayList();
                return;
        }
    }

    @Override
    public final TextureView B() {
        return null;
    }

    @Override
    public final void C(tg3 tg3Var) {
        t4c t4cVar = ((p4c) this.b).w0;
        HashSet hashSet = t4c.s1;
        t4cVar.P0(tg3Var);
    }

    @Override
    public final void C0(int i) {
        qdd qddVar = (qdd) this.b;
        ReentrantLock reentrantLock = qddVar.o;
        reentrantLock.lock();
        try {
            if (qddVar.n) {
                qddVar.n = false;
                qddVar.b.C0(i);
                qddVar.m = null;
                qddVar.l = null;
            } else {
                qddVar.n = true;
                qddVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final void F(float f) {
        ((i8b) this.b).setOutlineWidth(f);
    }

    @Override
    public final boolean G() {
        h31 k = ((tza) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override
    public final void J() {
        ((coa) this.b).J.a(-1);
    }

    @Override
    public final int K1() {
        int i;
        s57 s57Var;
        qqa qqaVar = (qqa) this.b;
        ml0 h = h();
        if (h != null) {
            i = h.K1();
        } else {
            i = 0;
        }
        if (qqaVar.a < 1.0f && (s57Var = qqaVar.d) != null) {
            return yn2.f(qqaVar.a, s57Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        ((ep9) this.b).u0(true);
    }

    @Override
    public final a8 M(String str) {
        oqa oqaVar = ((coa) this.b).J;
        return oqaVar.d(0, 0, null, str, true, true, oqaVar.n0);
    }

    public void T() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (!view2.isInEditMode() && !view2.onCheckIsTextEditor()) {
                view = view2.getRootView().findFocus();
            } else {
                view2.requestFocus();
                view = view2;
            }
            if (view == null) {
                view = view2.getRootView().findViewById(16908290);
            }
            if (view != null && view.hasWindowFocus()) {
                view.post(new uc(view, (byte) 7));
            }
        }
    }

    @Override
    public final int V() {
        int i;
        qqa qqaVar = (qqa) this.b;
        ml0 h = h();
        if (h != null && qqaVar.d.g()) {
            i = h.V();
        } else {
            i = 0;
        }
        ml0 l = l();
        if (l != null) {
            return yn2.f(qqaVar.a, l.V(), i);
        }
        return i;
    }

    @Override
    public final void a(int i, m53 m53Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, m53Var.i, j, i2);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        edd eddVar = (edd) ((ubd) obj).k();
        Parcel c = eddVar.c();
        kcd.b(c, (tbd) this.b);
        try {
            eddVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void c(String str) {
        g49 g49Var = (g49) this.b;
        if (g49Var.getParentActivity() != null) {
            y01.u(g49Var.getParentActivity(), str);
        }
    }

    @Override
    public final void c0(z77 z77Var) {
        lx8 lx8Var = ((ProfileActivity) this.b).n0;
        if (lx8Var != null && lx8Var.a) {
            lx8Var.L.e(true, 0.0f);
            lx8Var.invalidate();
        }
    }

    @Override
    public final void d(ArrayList arrayList) {
        dn2 dn2Var = (dn2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                jca jcaVar = (jca) arrayList.get(0);
                if (jcaVar.c != null) {
                    File A = ud4.A(4);
                    dn2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point c1 = gl.c1();
                    Bitmap G = hq5.G(jcaVar.c, null, (float) c1.x, (float) c1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) dn2Var.f));
                    ((d1d) dn2Var.e).b((File) dn2Var.f, G, true);
                }
            }
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override
    public final a8 e0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        coa coaVar = (coa) this.b;
        a8 e = coaVar.J.e(0, i, str);
        if (z) {
            int i2 = zsb.p7;
            e.d(coaVar.c0(i2), coaVar.c0(i2));
        }
        e.setOnClickListener(new lx2(this, z2, runnable));
        return e;
    }

    @Override
    public final void f(int i, Serializable serializable) {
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
    public final void finish() {
        Point point = gl.q;
        if (point.x > point.y) {
            ((p4c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        jg8 jg8Var = secretMediaViewer.E;
        if (jg8Var != null) {
            long U = jg8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override
    public final int g0() {
        int i;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            i = h.g0();
        } else {
            i = 0;
        }
        if (l != null) {
            return yn2.f(((qqa) this.b).a, l.g0(), i);
        }
        return i;
    }

    @Override
    public final float g1() {
        float f;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            f = h.g1();
        } else {
            f = 0.0f;
        }
        if (l != null) {
            return gl.S1(l.g1(), f, ((qqa) this.b).a);
        }
        return f;
    }

    @Override
    public final Object mo14get() {
        return new tfa((uoa) ((i19) this.b).mo14get());
    }

    @Override
    public final CharSequence getContentDescription() {
        qtb qtbVar = (qtb) this.b;
        byte b = qtbVar.d;
        return String.valueOf(Math.round((qtbVar.b.getProgress() * (qtbVar.e - b)) + b));
    }

    public final ml0 h() {
        s57 s57Var = ((qqa) this.b).d;
        if (s57Var != null) {
            return s57Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final int h1() {
        int i;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            i = h.h1();
        } else {
            i = 0;
        }
        if (l != null) {
            return yn2.f(((qqa) this.b).a, l.h1(), i);
        }
        return i;
    }

    @Override
    public final void i(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        jg8 jg8Var = secretMediaViewer.E;
        if (jg8Var != null) {
            jg8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
        }
    }

    @Override
    public final void j(x39 x39Var) {
        g49 g49Var = (g49) this.b;
        FrameLayout frameLayout = g49Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(x39Var);
        }
        if (g49Var.G == x39Var) {
            g49Var.G = null;
        }
        u49 u49Var = g49Var.d;
        if (u49Var != null) {
            u49Var.setScanHidden(false);
        }
    }

    @Override
    public final int j0() {
        qtb qtbVar = (qtb) this.b;
        return qtbVar.e - qtbVar.d;
    }

    @Override
    public final void j1(Bundle bundle) {
        qdd qddVar = (qdd) this.b;
        ReentrantLock reentrantLock = qddVar.o;
        reentrantLock.lock();
        try {
            qddVar.m = zt2.f;
            qddVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void k(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            ((p4c) this.b).w0.movePreviewFragment(f);
        }
    }

    public final ml0 l() {
        s57 s57Var;
        qqa qqaVar = (qqa) this.b;
        if (qqaVar.a < 1.0f && (s57Var = qqaVar.d) != null) {
            return s57Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    public final void m(StringBuilder sb) {
        String str;
        if (((Boolean) nf4.m(1, (ArrayList) this.b)).booleanValue()) {
            str = "</ol>";
        } else {
            str = "</ul>";
        }
        sb.append(str);
    }

    @Override
    public final void n(boolean z, float f) {
        qtb qtbVar = (qtb) this.b;
        ThemeActivity themeActivity = qtbVar.r;
        byte b = qtbVar.d;
        themeActivity.C0(Math.round(((qtbVar.e - b) * f) + b));
    }

    @Override
    public final void o(z77 z77Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.M0(true);
        vv8 vv8Var = profileActivity.O;
        if (vv8Var != null && vv8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().M0(true);
        }
        profileActivity.d1.setBackgroundColor(yn2.f(0.1f, profileActivity.X1(profileActivity.Z4.f), zsb.v0(zsb.a7, profileActivity.A0)));
    }

    @Override
    public final void onError(lkc lkcVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        byte b = this.a;
    }

    @Override
    public final void onSeekFinished(tj tjVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ar8 ar8Var = (ar8) obj;
                lkc lkcVar = ar8Var.y;
                if (lkcVar != null) {
                    boolean c0 = lkcVar.c0();
                    zq8 zq8Var = ar8Var.N;
                    if (c0) {
                        gl.d3(zq8Var);
                        return;
                    } else {
                        gl.r(zq8Var);
                        return;
                    }
                }
                return;
            default:
                ka9 ka9Var = (ka9) obj;
                if (z && ka9Var.n.S() >= 0) {
                    ka9Var.x = true;
                }
                yj8 yj8Var = ka9Var.f;
                r89 r89Var = ka9Var.y;
                yj8Var.a(z, true);
                gl.r(r89Var);
                if (z) {
                    gl.e3(r89Var, 16L);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 1:
                fu9 fu9Var = ((ar8) this.b).x;
                if (fu9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(fu9Var.A0 - f2) >= 1.0E-4f) {
                        fu9Var.A0 = f2;
                        fu9Var.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void p() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((dn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void q(StringBuilder sb) {
        while (!((ArrayList) this.b).isEmpty()) {
            m(sb);
        }
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        wm8 wm8Var = (wm8) this.b;
        kt5 g = b8dVar.a.g(519);
        wm8Var.r = g;
        wm8Var.d.setPadding(g.a, g.b, g.c, g.d);
        wm8Var.c.requestLayout();
        return b8d.b;
    }

    public final nmc r(Class cls) {
        String str;
        String a;
        mj2 a2 = id9.a(cls);
        ds9 ds9Var = (ds9) this.b;
        Map map = mj2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = p1e.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = p1e.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return ds9Var.p(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        te6.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final int r1() {
        int i;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            i = h.r1();
        } else {
            i = 0;
        }
        if (l != null) {
            return yn2.f(((qqa) this.b).a, l.r1(), i);
        }
        return i;
    }

    public void s() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    public final boolean t() {
        fcd fcdVar = ((sbd) this.b).d;
        if (fcdVar != null && fcdVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final int u0() {
        int i;
        qqa qqaVar = (qqa) this.b;
        ml0 h = h();
        if (h != null && qqaVar.d.g()) {
            i = h.u0();
        } else {
            i = 0;
        }
        ml0 l = l();
        if (l != null) {
            return yn2.f(qqaVar.a, l.u0(), i);
        }
        return i;
    }

    @Override
    public final void v(zt2 zt2Var) {
        qdd qddVar = (qdd) this.b;
        ReentrantLock reentrantLock = qddVar.o;
        reentrantLock.lock();
        try {
            qddVar.m = zt2Var;
            qddVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final float w0() {
        float f;
        float f2;
        qqa qqaVar = (qqa) this.b;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            f = h.w0();
        } else {
            f = -1.0f;
        }
        if (l != null) {
            f2 = l.w0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return gl.S1(f2, f, qqaVar.a);
        }
        if (qqaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((nl9) this.b).v0(i, i2, z);
    }

    @Override
    public final float y0() {
        float f;
        float f2;
        qqa qqaVar = (qqa) this.b;
        ml0 h = h();
        ml0 l = l();
        if (h != null) {
            f = h.y0();
        } else {
            f = -1.0f;
        }
        if (l != null) {
            f2 = l.y0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return gl.S1(f2, f, qqaVar.a);
        }
        if (qqaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
        byte b = this.a;
    }

    @Override
    public final float get() {
        return ((i8b) this.b).G;
    }

    private final void A() {
    }

    private final void H() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void flush() {
    }

    @Override
    public final void shutdown() {
    }

    @Override
    public final void start() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x() {
    }

    private final void E(tj tjVar) {
    }

    private final void I(tj tjVar) {
    }

    private final void K(tj tjVar) {
    }

    private final void N(tj tjVar) {
    }

    private final void O(tj tjVar) {
    }

    private final void P(tj tjVar) {
    }

    private final void Q(SurfaceTexture surfaceTexture) {
    }

    private final void R(SurfaceTexture surfaceTexture) {
    }

    public tm8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tm8(rmc rmcVar, qmc qmcVar) {
        this(rmcVar, qmcVar, g33.b);
        this.a = (byte) 24;
        rmcVar.getClass();
    }

    public tm8(rmc rmcVar, qmc qmcVar, i33 i33Var) {
        this.a = (byte) 24;
        rmcVar.getClass();
        qmcVar.getClass();
        i33Var.getClass();
        this.b = new ds9(rmcVar, qmcVar, i33Var);
    }

    public tm8(ir4 ir4Var) {
        this(ir4Var.f(), ir4Var.c(), ir4Var.d());
        this.a = (byte) 24;
        ir4Var.getClass();
    }

    private final void u(lkc lkcVar, Exception exc) {
    }

    private final void z(lkc lkcVar, Exception exc) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    private final void S(int i, int i2, float f, int i3) {
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
