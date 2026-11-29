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
import com.google.android.gms.tasks.OnFailureListener;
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
public class et8 implements lg8, cx8, x19, kic, hk, jp5, jz8, tic, iz8, yka, bm0, tga, oz7, jo6, m1a, d0a, ea8, kc9, y9d, OnFailureListener {
    public final byte a;
    public final Object b;

    public et8(ukc ukcVar, tkc tkcVar, k33 k33Var) {
        this.a = (byte) 22;
        ukcVar.getClass();
        tkcVar.getClass();
        k33Var.getClass();
        this.b = new gq9(ukcVar, tkcVar, k33Var);
    }

    @Override
    public final void A(float f) {
        ((h6b) this.b).setOutlineWidth(f);
    }

    @Override
    public final boolean B() {
        v31 k = ((sxa) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override
    public final float B0() {
        float f;
        float f2;
        ooa ooaVar = (ooa) this.b;
        bm0 e = e();
        bm0 h = h();
        if (e != null) {
            f = e.B0();
        } else {
            f = -1.0f;
        }
        if (h != null) {
            f2 = h.B0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return hm.R1(f2, f, ooaVar.a);
        }
        if (ooaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final void C() {
        ((zla) this.b).J.a(-1);
    }

    @Override
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final float D0() {
        float f;
        float f2;
        ooa ooaVar = (ooa) this.b;
        bm0 e = e();
        bm0 h = h();
        if (e != null) {
            f = e.D0();
        } else {
            f = -1.0f;
        }
        if (h != null) {
            f2 = h.D0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return hm.R1(f2, f, ooaVar.a);
        }
        if (ooaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final a8 H(String str) {
        moa moaVar = ((zla) this.b).J;
        return moaVar.d(0, 0, null, str, true, true, moaVar.n0);
    }

    @Override
    public final int Q1() {
        int i;
        m47 m47Var;
        ooa ooaVar = (ooa) this.b;
        bm0 e = e();
        if (e != null) {
            i = e.Q1();
        } else {
            i = 0;
        }
        if (ooaVar.a < 1.0f && (m47Var = ooaVar.d) != null) {
            return co2.f(ooaVar.a, m47Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final TextureView R() {
        return null;
    }

    @Override
    public final void V(xg3 xg3Var) {
        u2c u2cVar = ((q2c) this.b).w0;
        HashSet hashSet = u2c.s1;
        u2cVar.Q0(xg3Var);
    }

    @Override
    public final int X() {
        int i;
        ooa ooaVar = (ooa) this.b;
        bm0 e = e();
        if (e != null && ooaVar.d.g()) {
            i = e.X();
        } else {
            i = 0;
        }
        bm0 h = h();
        if (h != null) {
            return co2.f(ooaVar.a, h.X(), i);
        }
        return i;
    }

    @Override
    public final a8 Y(int i, Runnable runnable, String str, boolean z, boolean z2) {
        zla zlaVar = (zla) this.b;
        a8 e = zlaVar.J.e(0, i, str);
        if (z) {
            int i2 = brb.p7;
            e.d(zlaVar.c0(i2), zlaVar.c0(i2));
        }
        e.setOnClickListener(new nx2(this, z2, runnable));
        return e;
    }

    @Override
    public final void a(int i, n53 n53Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, n53Var.i, j, i2);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 26:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                yad yadVar = (yad) ((o9d) obj).k();
                Parcel c = yadVar.c();
                ead.b(c, (n9d) obj3);
                try {
                    yadVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            default:
                w6e w6eVar = new w6e((TaskCompletionSource) obj2, (byte) 0);
                pkf pkfVar = (pkf) ((pff) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(pkfVar.b);
                int i = nod.a;
                obtain.writeStrongBinder(w6eVar);
                obtain.writeInt(1);
                ((k09) obj3).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    pkfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void b0(s67 s67Var) {
        lv8 lv8Var = ((ProfileActivity) this.b).n0;
        if (lv8Var != null && lv8Var.a) {
            lv8Var.L.e(true, 0.0f);
            lv8Var.invalidate();
        }
    }

    @Override
    public final void d(String str) {
        i29 i29Var = (i29) this.b;
        if (i29Var.getParentActivity() != null) {
            m11.u(i29Var.getParentActivity(), str);
        }
    }

    public final bm0 e() {
        m47 m47Var = ((ooa) this.b).d;
        if (m47Var != null) {
            return m47Var.getMenuGlassColorProvider();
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
        Point point = hm.q;
        if (point.x > point.y) {
            ((q2c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ke8 ke8Var = secretMediaViewer.E;
        if (ke8Var != null) {
            long U = ke8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override
    public final void g1(Bundle bundle) {
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            kbdVar.m = cu2.f;
            kbdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                return new ax9(ax9.d, (Context) ((js5) obj).a, "com.google.android.datatransport.events");
            default:
                return new sda((tma) ((iz8) obj).mo4get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        trb trbVar = (trb) this.b;
        byte b = trbVar.d;
        return String.valueOf(Math.round((trbVar.b.getProgress() * (trbVar.e - b)) + b));
    }

    public final bm0 h() {
        m47 m47Var;
        ooa ooaVar = (ooa) this.b;
        if (ooaVar.a < 1.0f && (m47Var = ooaVar.d) != null) {
            return m47Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void i(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ke8 ke8Var = secretMediaViewer.E;
        if (ke8Var != null) {
            ke8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
        }
    }

    @Override
    public final int i0() {
        trb trbVar = (trb) this.b;
        return trbVar.e - trbVar.d;
    }

    public final qkc j(Class cls) {
        String str;
        String a;
        rj2 a2 = kb9.a(cls);
        gq9 gq9Var = (gq9) this.b;
        Map map = rj2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = ezd.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = ezd.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return gq9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        no5.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public void k() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public final boolean l() {
        z9d z9dVar = ((m9d) this.b).d;
        if (z9dVar != null && z9dVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void m(ArrayList arrayList) {
        hn2 hn2Var = (hn2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                iaa iaaVar = (iaa) arrayList.get(0);
                if (iaaVar.c != null) {
                    File z = ad4.z(4);
                    hn2Var.f = new File(z, Utilities.b.nextInt() + ".jpg");
                    Point b1 = hm.b1();
                    Bitmap G = dp5.G(iaaVar.c, null, (float) b1.x, (float) b1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) hn2Var.f));
                    ((vyc) hn2Var.e).b((File) hn2Var.f, G, true);
                }
            }
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    @Override
    public final float m1() {
        float f;
        bm0 e = e();
        bm0 h = h();
        if (e != null) {
            f = e.m1();
        } else {
            f = 0.0f;
        }
        if (h != null) {
            return hm.R1(h.m1(), f, ((ooa) this.b).a);
        }
        return f;
    }

    @Override
    public final void n(s67 s67Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.K0(true);
        vt8 vt8Var = profileActivity.O;
        if (vt8Var != null && vt8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().K0(true);
        }
        profileActivity.d1.setBackgroundColor(co2.f(0.1f, profileActivity.Z1(profileActivity.e5.f), brb.v0(brb.a7, profileActivity.A0)));
    }

    @Override
    public final void o(boolean z, float f) {
        trb trbVar = (trb) this.b;
        ThemeActivity themeActivity = trbVar.r;
        byte b = trbVar.d;
        themeActivity.D0(Math.round(((trbVar.e - b) * f) + b));
    }

    @Override
    public final void onFailure(Exception exc) {
        yld yldVar = (yld) this.b;
        yldVar.getClass();
        hg6 hg6Var = yld.i;
        Log.w(hg6Var.a, hg6Var.d("Fail to store SessionState", new Object[0]), exc);
        yldVar.b(100);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        m89 m89Var = (m89) this.b;
        if (z && m89Var.n.S() >= 0) {
            m89Var.x = true;
        }
        xh8 xh8Var = m89Var.f;
        j89 j89Var = m89Var.y;
        xh8Var.a(z, true);
        hm.r(j89Var);
        if (z) {
            hm.d3(j89Var, 16L);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    public void p() {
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
                view.post(new vd(view, (byte) 7));
            }
        }
    }

    @Override
    public final int p0() {
        int i;
        bm0 e = e();
        bm0 h = h();
        if (e != null) {
            i = e.p0();
        } else {
            i = 0;
        }
        if (h != null) {
            return co2.f(((ooa) this.b).a, h.p0(), i);
        }
        return i;
    }

    @Override
    public final int p1() {
        int i;
        bm0 e = e();
        bm0 h = h();
        if (e != null) {
            i = e.p1();
        } else {
            i = 0;
        }
        if (h != null) {
            return co2.f(((ooa) this.b).a, h.p1(), i);
        }
        return i;
    }

    @Override
    public final void r(float f) {
        Point point = hm.q;
        if (point.x > point.y) {
            ((q2c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        ((hn9) this.b).s0(true);
    }

    @Override
    public final void u0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((hn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void v(cu2 cu2Var) {
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            kbdVar.m = cu2Var;
            kbdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final int x0() {
        int i;
        ooa ooaVar = (ooa) this.b;
        bm0 e = e();
        if (e != null && ooaVar.d.g()) {
            i = e.x0();
        } else {
            i = 0;
        }
        bm0 h = h();
        if (h != null) {
            return co2.f(ooaVar.a, h.x0(), i);
        }
        return i;
    }

    @Override
    public final int x1() {
        int i;
        bm0 e = e();
        bm0 h = h();
        if (e != null) {
            i = e.x1();
        } else {
            i = 0;
        }
        if (h != null) {
            return co2.f(((ooa) this.b).a, h.x1(), i);
        }
        return i;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((qj9) this.b).w0(i, i2, z);
    }

    @Override
    public final void z(y19 y19Var) {
        i29 i29Var = (i29) this.b;
        FrameLayout frameLayout = i29Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(y19Var);
        }
        if (i29Var.G == y19Var) {
            i29Var.G = null;
        }
        w29 w29Var = i29Var.d;
        if (w29Var != null) {
            w29Var.setScanHidden(false);
        }
    }

    @Override
    public final void z0(int i) {
        kbd kbdVar = (kbd) this.b;
        ReentrantLock reentrantLock = kbdVar.o;
        reentrantLock.lock();
        try {
            if (kbdVar.n) {
                kbdVar.n = false;
                kbdVar.b.z0(i);
                kbdVar.m = null;
                kbdVar.l = null;
            } else {
                kbdVar.n = true;
                kbdVar.d.onConnectionSuspended(i);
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

    public et8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public et8() {
        this.a = (byte) 20;
        this.b = new SparseArray();
    }

    public et8(ukc ukcVar, tkc tkcVar) {
        this(ukcVar, tkcVar, i33.b);
        this.a = (byte) 22;
        ukcVar.getClass();
    }

    @Override
    public final void onRenderedFirstFrame(uk ukVar) {
    }

    @Override
    public final void onSeekFinished(uk ukVar) {
    }

    @Override
    public final void onSeekStarted(uk ukVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public et8(tb4 tb4Var, k09 k09Var) {
        this.a = (byte) 28;
        this.b = k09Var;
    }

    public et8(mq4 mq4Var) {
        this(mq4Var.f(), mq4Var.c(), mq4Var.d());
        this.a = (byte) 22;
        mq4Var.getClass();
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final float get() {
        return ((h6b) this.b).G;
    }

    @Override
    public final void onError(mic micVar, Exception exc) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
