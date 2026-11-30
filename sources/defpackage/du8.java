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
public class du8 implements kh8, by8, w29, hjc, hj, rp5, j09, qjc, i09, xla, bl0, tha, j08, so6, l2a, c1a, ab8, hd9, ebd, OnFailureListener {
    public final byte a;
    public final Object b;

    public du8(qlc qlcVar, plc plcVar, o23 o23Var) {
        this.a = (byte) 22;
        qlcVar.getClass();
        plcVar.getClass();
        o23Var.getClass();
        this.b = new er9(qlcVar, plcVar, o23Var);
    }

    @Override
    public final boolean B() {
        w21 k = ((sya) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override
    public final float B0() {
        float f;
        float f2;
        mpa mpaVar = (mpa) this.b;
        bl0 e = e();
        bl0 h = h();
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
            return hl.S1(f2, f, mpaVar.a);
        }
        if (mpaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final void C() {
        ((yma) this.b).J.a(-1);
    }

    @Override
    public final float D0() {
        float f;
        float f2;
        mpa mpaVar = (mpa) this.b;
        bl0 e = e();
        bl0 h = h();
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
            return hl.S1(f2, f, mpaVar.a);
        }
        if (mpaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final void E(float f) {
        ((g7b) this.b).setOutlineWidth(f);
    }

    @Override
    public final a8 H(String str) {
        kpa kpaVar = ((yma) this.b).J;
        return kpaVar.d(0, 0, null, str, true, true, kpaVar.n0);
    }

    @Override
    public final void I() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final int Q1() {
        int i;
        u47 u47Var;
        mpa mpaVar = (mpa) this.b;
        bl0 e = e();
        if (e != null) {
            i = e.Q1();
        } else {
            i = 0;
        }
        if (mpaVar.a < 1.0f && (u47Var = mpaVar.d) != null) {
            return fn2.f(mpaVar.a, u47Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final TextureView R() {
        return null;
    }

    @Override
    public final void V(ag3 ag3Var) {
        r3c r3cVar = ((m3c) this.b).w0;
        HashSet hashSet = r3c.s1;
        r3cVar.P0(ag3Var);
    }

    @Override
    public final int X() {
        int i;
        mpa mpaVar = (mpa) this.b;
        bl0 e = e();
        if (e != null && mpaVar.d.f()) {
            i = e.X();
        } else {
            i = 0;
        }
        bl0 h = h();
        if (h != null) {
            return fn2.f(mpaVar.a, h.X(), i);
        }
        return i;
    }

    @Override
    public final a8 Y(int i, Runnable runnable, String str, boolean z, boolean z2) {
        yma ymaVar = (yma) this.b;
        a8 e = ymaVar.J.e(0, i, str);
        if (z) {
            int i2 = xrb.p7;
            e.d(ymaVar.c0(i2), ymaVar.c0(i2));
        }
        e.setOnClickListener(new sw2(this, z2, runnable));
        return e;
    }

    @Override
    public final void a(int i, r43 r43Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, r43Var.i, j, i2);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 26:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                ecd ecdVar = (ecd) ((uad) obj).k();
                Parcel c = ecdVar.c();
                kbd.b(c, (tad) obj3);
                try {
                    ecdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            default:
                c8e c8eVar = new c8e((TaskCompletionSource) obj2, (byte) 0);
                vlf vlfVar = (vlf) ((vgf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(vlfVar.b);
                int i = tpd.a;
                obtain.writeStrongBinder(c8eVar);
                obtain.writeInt(1);
                ((l19) obj3).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    vlfVar.a.transact(1, obtain, obtain2, 0);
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
    public final void b0(a77 a77Var) {
        lw8 lw8Var = ((ProfileActivity) this.b).n0;
        if (lw8Var != null && lw8Var.a) {
            lw8Var.L.e(true, 0.0f);
            lw8Var.invalidate();
        }
    }

    @Override
    public final void d(String str) {
        h39 h39Var = (h39) this.b;
        if (h39Var.getParentActivity() != null) {
            n01.u(h39Var.getParentActivity(), str);
        }
    }

    public final bl0 e() {
        u47 u47Var = ((mpa) this.b).d;
        if (u47Var != null) {
            return u47Var.getMenuGlassColorProvider();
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
        Point point = hl.q;
        if (point.x > point.y) {
            ((m3c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        if8 if8Var = secretMediaViewer.E;
        if (if8Var != null) {
            long U = if8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override
    public final void g1(Bundle bundle) {
        qcd qcdVar = (qcd) this.b;
        ReentrantLock reentrantLock = qcdVar.o;
        reentrantLock.lock();
        try {
            qcdVar.m = gt2.f;
            qcdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final Object mo8get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                return new yx9(yx9.d, (Context) ((rs5) obj).a, "com.google.android.datatransport.events");
            default:
                return new sea((rna) ((i09) obj).mo8get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        osb osbVar = (osb) this.b;
        byte b = osbVar.d;
        return String.valueOf(Math.round((osbVar.b.getProgress() * (osbVar.e - b)) + b));
    }

    public final bl0 h() {
        u47 u47Var;
        mpa mpaVar = (mpa) this.b;
        if (mpaVar.a < 1.0f && (u47Var = mpaVar.d) != null) {
            return u47Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void i(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        if8 if8Var = secretMediaViewer.E;
        if (if8Var != null) {
            if8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
        }
    }

    @Override
    public final int i0() {
        osb osbVar = (osb) this.b;
        return osbVar.e - osbVar.d;
    }

    public final mlc j(Class cls) {
        String str;
        String a;
        ti2 a2 = hc9.a(cls);
        er9 er9Var = (er9) this.b;
        Map map = ti2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = p0e.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = p0e.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return er9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        wd6.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public void k() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public final boolean l() {
        fbd fbdVar = ((sad) this.b).d;
        if (fbdVar != null && fbdVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void m(ArrayList arrayList) {
        km2 km2Var = (km2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                jba jbaVar = (jba) arrayList.get(0);
                if (jbaVar.c != null) {
                    File A = zc4.A(4);
                    km2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point c1 = hl.c1();
                    Bitmap G = lp5.G(jbaVar.c, null, (float) c1.x, (float) c1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) km2Var.f));
                    ((d0d) km2Var.e).b((File) km2Var.f, G, true);
                }
            }
        } catch (Throwable th) {
            ed4.g(th, true);
        }
    }

    @Override
    public final float m1() {
        float f;
        bl0 e = e();
        bl0 h = h();
        if (e != null) {
            f = e.m1();
        } else {
            f = 0.0f;
        }
        if (h != null) {
            return hl.S1(h.m1(), f, ((mpa) this.b).a);
        }
        return f;
    }

    @Override
    public final void n(a77 a77Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.L0(true);
        vu8 vu8Var = profileActivity.O;
        if (vu8Var != null && vu8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().L0(true);
        }
        profileActivity.d1.setBackgroundColor(fn2.f(0.1f, profileActivity.X1(profileActivity.Z4.f), xrb.v0(xrb.a7, profileActivity.A0)));
    }

    @Override
    public final void o(boolean z, float f) {
        osb osbVar = (osb) this.b;
        ThemeActivity themeActivity = osbVar.r;
        byte b = osbVar.d;
        themeActivity.C0(Math.round(((osbVar.e - b) * f) + b));
    }

    @Override
    public final void onFailure(Exception exc) {
        end endVar = (end) this.b;
        endVar.getClass();
        rg6 rg6Var = end.i;
        Log.w(rg6Var.a, rg6Var.d("Fail to store SessionState", new Object[0]), exc);
        endVar.b(100);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        l99 l99Var = (l99) this.b;
        if (z && l99Var.n.S() >= 0) {
            l99Var.x = true;
        }
        wi8 wi8Var = l99Var.f;
        j99 j99Var = l99Var.y;
        wi8Var.a(z, true);
        hl.r(j99Var);
        if (z) {
            hl.e3(j99Var, 16L);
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
                view.post(new vc(view, (byte) 7));
            }
        }
    }

    @Override
    public final int p0() {
        int i;
        bl0 e = e();
        bl0 h = h();
        if (e != null) {
            i = e.p0();
        } else {
            i = 0;
        }
        if (h != null) {
            return fn2.f(((mpa) this.b).a, h.p0(), i);
        }
        return i;
    }

    @Override
    public final int p1() {
        int i;
        bl0 e = e();
        bl0 h = h();
        if (e != null) {
            i = e.p1();
        } else {
            i = 0;
        }
        if (h != null) {
            return fn2.f(((mpa) this.b).a, h.p1(), i);
        }
        return i;
    }

    @Override
    public final void r(float f) {
        Point point = hl.q;
        if (point.x > point.y) {
            ((m3c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        ((eo9) this.b).u0(true);
    }

    @Override
    public final void u0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((km2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void v(gt2 gt2Var) {
        qcd qcdVar = (qcd) this.b;
        ReentrantLock reentrantLock = qcdVar.o;
        reentrantLock.lock();
        try {
            qcdVar.m = gt2Var;
            qcdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final int x0() {
        int i;
        mpa mpaVar = (mpa) this.b;
        bl0 e = e();
        if (e != null && mpaVar.d.f()) {
            i = e.x0();
        } else {
            i = 0;
        }
        bl0 h = h();
        if (h != null) {
            return fn2.f(mpaVar.a, h.x0(), i);
        }
        return i;
    }

    @Override
    public final int x1() {
        int i;
        bl0 e = e();
        bl0 h = h();
        if (e != null) {
            i = e.x1();
        } else {
            i = 0;
        }
        if (h != null) {
            return fn2.f(((mpa) this.b).a, h.x1(), i);
        }
        return i;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((nk9) this.b).v0(i, i2, z);
    }

    @Override
    public final void z(x29 x29Var) {
        h39 h39Var = (h39) this.b;
        FrameLayout frameLayout = h39Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(x29Var);
        }
        if (h39Var.G == x29Var) {
            h39Var.G = null;
        }
        v39 v39Var = h39Var.d;
        if (v39Var != null) {
            v39Var.setScanHidden(false);
        }
    }

    @Override
    public final void z0(int i) {
        qcd qcdVar = (qcd) this.b;
        ReentrantLock reentrantLock = qcdVar.o;
        reentrantLock.lock();
        try {
            if (qcdVar.n) {
                qcdVar.n = false;
                qcdVar.b.z0(i);
                qcdVar.m = null;
                qcdVar.l = null;
            } else {
                qcdVar.n = true;
                qcdVar.d.onConnectionSuspended(i);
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

    public du8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public du8() {
        this.a = (byte) 20;
        this.b = new SparseArray();
    }

    public du8(qlc qlcVar, plc plcVar) {
        this(qlcVar, plcVar, m23.b);
        this.a = (byte) 22;
        qlcVar.getClass();
    }

    @Override
    public final void onRenderedFirstFrame(uj ujVar) {
    }

    @Override
    public final void onSeekFinished(uj ujVar) {
    }

    @Override
    public final void onSeekStarted(uj ujVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public du8(sb4 sb4Var, l19 l19Var) {
        this.a = (byte) 28;
        this.b = l19Var;
    }

    public du8(mq4 mq4Var) {
        this(mq4Var.f(), mq4Var.c(), mq4Var.d());
        this.a = (byte) 22;
        mq4Var.getClass();
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final float get() {
        return ((g7b) this.b).G;
    }

    @Override
    public final void onError(jjc jjcVar, Exception exc) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
