package defpackage;

import android.app.Activity;
import android.content.Context;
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
public class us8 implements cg8, sw8, p19, zhc, gj, no5, az8, iic, zy8, rka, bl0, nga, cz7, qn6, e1a, vz9, t98, ac9, m9d {
    public final byte a;
    public final Object b;

    public us8(byte b) {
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
    public final void A(q19 q19Var) {
        z19 z19Var = (z19) this.b;
        FrameLayout frameLayout = z19Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(q19Var);
        }
        if (z19Var.G == q19Var) {
            z19Var.G = null;
        }
        n29 n29Var = z19Var.d;
        if (n29Var != null) {
            n29Var.setScanHidden(false);
        }
    }

    @Override
    public final void B(xf3 xf3Var) {
        k2c k2cVar = ((f2c) this.b).w0;
        HashSet hashSet = k2c.s1;
        k2cVar.P0(xf3Var);
    }

    @Override
    public final float B0() {
        float f;
        float f2;
        foa foaVar = (foa) this.b;
        bl0 e = e();
        bl0 i = i();
        if (e != null) {
            f = e.B0();
        } else {
            f = -1.0f;
        }
        if (i != null) {
            f2 = i.B0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return gl.S1(f2, f, foaVar.a);
        }
        if (foaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final TextureView D() {
        return null;
    }

    @Override
    public final float D0() {
        float f;
        float f2;
        foa foaVar = (foa) this.b;
        bl0 e = e();
        bl0 i = i();
        if (e != null) {
            f = e.D0();
        } else {
            f = -1.0f;
        }
        if (i != null) {
            f2 = i.D0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return gl.S1(f2, f, foaVar.a);
        }
        if (foaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final boolean E() {
        w21 k = ((kxa) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override
    public final void G(float f) {
        ((a6b) this.b).setOutlineWidth(f);
    }

    @Override
    public final void H() {
        ((sla) this.b).J.a(-1);
    }

    @Override
    public final void I() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final void J(y57 y57Var) {
        cv8 cv8Var = ((ProfileActivity) this.b).n0;
        if (cv8Var != null && cv8Var.a) {
            cv8Var.L.e(true, 0.0f);
            cv8Var.invalidate();
        }
    }

    @Override
    public final a8 K(String str) {
        doa doaVar = ((sla) this.b).J;
        return doaVar.d(0, 0, null, str, true, true, doaVar.n0);
    }

    @Override
    public final int Q1() {
        int i;
        s37 s37Var;
        foa foaVar = (foa) this.b;
        bl0 e = e();
        if (e != null) {
            i = e.Q1();
        } else {
            i = 0;
        }
        if (foaVar.a < 1.0f && (s37Var = foaVar.d) != null) {
            return en2.f(foaVar.a, s37Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final int X() {
        int i;
        foa foaVar = (foa) this.b;
        bl0 e = e();
        if (e != null && foaVar.d.f()) {
            i = e.X();
        } else {
            i = 0;
        }
        bl0 i2 = i();
        if (i2 != null) {
            return en2.f(foaVar.a, i2.X(), i);
        }
        return i;
    }

    @Override
    public final a8 Z(int i, Runnable runnable, String str, boolean z, boolean z2) {
        sla slaVar = (sla) this.b;
        a8 e = slaVar.J.e(0, i, str);
        if (z) {
            int i2 = pqb.p7;
            e.d(slaVar.c0(i2), slaVar.c0(i2));
        }
        e.setOnClickListener(new qw2(this, z2, runnable));
        return e;
    }

    @Override
    public final void a(int i, p43 p43Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, p43Var.i, j, i2);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        mad madVar = (mad) ((c9d) obj).k();
        Parcel c = madVar.c();
        s9d.b(c, (b9d) this.b);
        try {
            madVar.b.transact(1, c, null, 1);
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
    public final void d(String str) {
        z19 z19Var = (z19) this.b;
        if (z19Var.getParentActivity() != null) {
            n01.u(z19Var.getParentActivity(), str);
        }
    }

    public final bl0 e() {
        s37 s37Var = ((foa) this.b).d;
        if (s37Var != null) {
            return s37Var.getMenuGlassColorProvider();
        }
        return null;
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
            ((f2c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ae8 ae8Var = secretMediaViewer.E;
        if (ae8Var != null) {
            long U = ae8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override
    public final void g1(Bundle bundle) {
        yad yadVar = (yad) this.b;
        ReentrantLock reentrantLock = yadVar.o;
        reentrantLock.lock();
        try {
            yadVar.m = ft2.f;
            yadVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final Object mo24get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                return new qw9(qw9.d, (Context) ((or5) obj).a, "com.google.android.datatransport.events");
            default:
                return new mda((kma) ((zy8) obj).mo24get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        grb grbVar = (grb) this.b;
        byte b = grbVar.d;
        return String.valueOf(Math.round((grbVar.b.getProgress() * (grbVar.e - b)) + b));
    }

    @Override
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ae8 ae8Var = secretMediaViewer.E;
        if (ae8Var != null) {
            ae8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
        }
    }

    public final bl0 i() {
        s37 s37Var;
        foa foaVar = (foa) this.b;
        if (foaVar.a < 1.0f && (s37Var = foaVar.d) != null) {
            return s37Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final int i0() {
        grb grbVar = (grb) this.b;
        return grbVar.e - grbVar.d;
    }

    public final void j(StringBuilder sb) {
        String str;
        if (((Boolean) me4.l(1, (ArrayList) this.b)).booleanValue()) {
            str = "</ol>";
        } else {
            str = "</ul>";
        }
        sb.append(str);
    }

    @Override
    public final void k(y57 y57Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.L0(true);
        mt8 mt8Var = profileActivity.O;
        if (mt8Var != null && mt8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().L0(true);
        }
        profileActivity.d1.setBackgroundColor(en2.f(0.1f, profileActivity.X1(profileActivity.Z4.f), pqb.v0(pqb.a7, profileActivity.A0)));
    }

    public final void l(StringBuilder sb) {
        while (!((ArrayList) this.b).isEmpty()) {
            j(sb);
        }
    }

    @Override
    public final void m(ArrayList arrayList) {
        jm2 jm2Var = (jm2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                daa daaVar = (daa) arrayList.get(0);
                if (daaVar.c != null) {
                    File A = tc4.A(4);
                    jm2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point c1 = gl.c1();
                    Bitmap G = ho5.G(daaVar.c, null, (float) c1.x, (float) c1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) jm2Var.f));
                    ((lyc) jm2Var.e).b((File) jm2Var.f, G, true);
                }
            }
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override
    public final int m0() {
        int i;
        bl0 e = e();
        bl0 i2 = i();
        if (e != null) {
            i = e.m0();
        } else {
            i = 0;
        }
        if (i2 != null) {
            return en2.f(((foa) this.b).a, i2.m0(), i);
        }
        return i;
    }

    @Override
    public final float m1() {
        float f;
        bl0 e = e();
        bl0 i = i();
        if (e != null) {
            f = e.m1();
        } else {
            f = 0.0f;
        }
        if (i != null) {
            return gl.S1(i.m1(), f, ((foa) this.b).a);
        }
        return f;
    }

    public final ekc n(Class cls) {
        String str;
        String a;
        si2 a2 = ab9.a(cls);
        uq9 uq9Var = (uq9) this.b;
        Map map = si2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = qyd.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = qyd.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return uq9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        kr5.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final void o(boolean z, float f) {
        grb grbVar = (grb) this.b;
        ThemeActivity themeActivity = grbVar.r;
        byte b = grbVar.d;
        themeActivity.C0(Math.round(((grbVar.e - b) * f) + b));
    }

    @Override
    public final int o1() {
        int i;
        bl0 e = e();
        bl0 i2 = i();
        if (e != null) {
            i = e.o1();
        } else {
            i = 0;
        }
        if (i2 != null) {
            return en2.f(((foa) this.b).a, i2.o1(), i);
        }
        return i;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        f89 f89Var = (f89) this.b;
        if (z && f89Var.n.S() >= 0) {
            f89Var.x = true;
        }
        oh8 oh8Var = f89Var.f;
        d89 d89Var = f89Var.y;
        oh8Var.a(z, true);
        gl.r(d89Var);
        if (z) {
            gl.e3(d89Var, 16L);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void p(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            ((f2c) this.b).w0.movePreviewFragment(f);
        }
    }

    public void q() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        ((xm9) this.b).s0(true);
    }

    public final boolean s() {
        n9d n9dVar = ((a9d) this.b).d;
        if (n9dVar != null && n9dVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    public void t() {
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
    public final void w(ft2 ft2Var) {
        yad yadVar = (yad) this.b;
        ReentrantLock reentrantLock = yadVar.o;
        reentrantLock.lock();
        try {
            yadVar.m = ft2Var;
            yadVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final int x0() {
        int i;
        foa foaVar = (foa) this.b;
        bl0 e = e();
        if (e != null && foaVar.d.f()) {
            i = e.x0();
        } else {
            i = 0;
        }
        bl0 i2 = i();
        if (i2 != null) {
            return en2.f(foaVar.a, i2.x0(), i);
        }
        return i;
    }

    @Override
    public final int x1() {
        int i;
        bl0 e = e();
        bl0 i2 = i();
        if (e != null) {
            i = e.x1();
        } else {
            i = 0;
        }
        if (i2 != null) {
            return en2.f(((foa) this.b).a, i2.x1(), i);
        }
        return i;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((gj9) this.b).u0(i, i2, z);
    }

    @Override
    public final void y0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((jm2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void z0(int i) {
        yad yadVar = (yad) this.b;
        ReentrantLock reentrantLock = yadVar.o;
        reentrantLock.lock();
        try {
            if (yadVar.n) {
                yadVar.n = false;
                yadVar.b.z0(i);
                yadVar.m = null;
                yadVar.l = null;
            } else {
                yadVar.n = true;
                yadVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void c() {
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
    public final void u() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override
    public final void onSeekFinished(tj tjVar) {
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public us8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public us8(ikc ikcVar, hkc hkcVar) {
        this(ikcVar, hkcVar, l23.b);
        this.a = (byte) 24;
        ikcVar.getClass();
    }

    public us8(ikc ikcVar, hkc hkcVar, n23 n23Var) {
        this.a = (byte) 24;
        ikcVar.getClass();
        hkcVar.getClass();
        n23Var.getClass();
        this.b = new uq9(ikcVar, hkcVar, n23Var);
    }

    public us8(hq4 hq4Var) {
        this(hq4Var.f(), hq4Var.c(), hq4Var.d());
        this.a = (byte) 24;
        hq4Var.getClass();
    }

    @Override
    public final float get() {
        return ((a6b) this.b).G;
    }

    @Override
    public final void onError(bic bicVar, Exception exc) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
