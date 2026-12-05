package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.ThemeActivity;
public class mc9 implements zmc, pj, qr5, l39, inc, k39, apa, zl0, vka, l38, wq6, m5a, c4a, de8, hg9, ved, OnFailureListener, ic6, s9 {
    public final byte a;
    public final Object b;

    public mc9(ipc ipcVar, hpc hpcVar, b43 b43Var) {
        this.a = (byte) 19;
        ipcVar.getClass();
        hpcVar.getClass();
        b43Var.getClass();
        this.b = new du9(ipcVar, hpcVar, b43Var);
    }

    @Override
    public final void A0(int i) {
        igd igdVar = (igd) this.b;
        ReentrantLock reentrantLock = igdVar.o;
        reentrantLock.lock();
        try {
            if (igdVar.n) {
                igdVar.n = false;
                igdVar.b.A0(i);
                igdVar.m = null;
                igdVar.l = null;
            } else {
                igdVar.n = true;
                igdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void C(mh3 mh3Var) {
        f7c f7cVar = ((b7c) this.b).w0;
        HashSet hashSet = f7c.s1;
        f7cVar.Q0(mh3Var);
    }

    @Override
    public final float C0() {
        float f;
        float f2;
        wsa wsaVar = (wsa) this.b;
        zl0 e = e();
        zl0 f3 = f();
        if (e != null) {
            f = e.C0();
        } else {
            f = -1.0f;
        }
        if (f3 != null) {
            f2 = f3.C0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return pl.T1(f2, f, wsaVar.a);
        }
        if (wsaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final void D() {
        ((bqa) this.b).J.a(-1);
    }

    @Override
    public final boolean E() {
        u31 k = ((d2b) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override
    public final void G() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((rn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final b8 H(String str) {
        usa usaVar = ((bqa) this.b).J;
        return usaVar.d(0, 0, null, str, true, true, usaVar.n0);
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        ((dr9) this.b).u0(true);
    }

    @Override
    public final void N(float f) {
        ((sab) this.b).setOutlineWidth(f);
    }

    @Override
    public final int Q1() {
        int i;
        x67 x67Var;
        wsa wsaVar = (wsa) this.b;
        zl0 e = e();
        if (e != null) {
            i = e.Q1();
        } else {
            i = 0;
        }
        if (wsaVar.a < 1.0f && (x67Var = wsaVar.d) != null) {
            return mo2.f(wsaVar.a, x67Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final int V() {
        int i;
        wsa wsaVar = (wsa) this.b;
        zl0 e = e();
        if (e != null && wsaVar.d.g()) {
            i = e.V();
        } else {
            i = 0;
        }
        zl0 f = f();
        if (f != null) {
            return mo2.f(wsaVar.a, f.V(), i);
        }
        return i;
    }

    @Override
    public final b8 X(int i, Runnable runnable, String str, boolean z, boolean z2) {
        bqa bqaVar = (bqa) this.b;
        b8 e = bqaVar.J.e(0, i, str);
        if (z) {
            int i2 = lvb.p7;
            e.d(bqaVar.e0(i2), bqaVar.e0(i2));
        }
        e.setOnClickListener(new ey2(this, z2, runnable));
        return e;
    }

    @Override
    public final void a(int i, f63 f63Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, f63Var.i, j, i2);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 23:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                vfd vfdVar = (vfd) ((led) obj).k();
                Parcel c = vfdVar.c();
                bfd.b(c, (ked) obj3);
                try {
                    vfdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 24:
            default:
                wv5 wv5Var = new wv5((TaskCompletionSource) obj2, (byte) 0);
                vo voVar = new vo(new tr2(-1, -1, 0, true), false);
                voVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i = ptd.a;
                obtain.writeStrongBinder(wv5Var);
                ptd.b(obtain, (x23) obj3);
                ptd.b(obtain, voVar);
                ((nn5) ((pn5) ((eq5) obj).k())).a(obtain, 6);
                return;
            case 25:
                tbe tbeVar = new tbe((TaskCompletionSource) obj2, (byte) 0);
                mpf mpfVar = (mpf) ((mkf) obj).k();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(mpfVar.b);
                int i2 = mtd.a;
                obtain2.writeStrongBinder(tbeVar);
                obtain2.writeInt(1);
                ((o49) obj3).writeToParcel(obtain2, 0);
                Parcel obtain3 = Parcel.obtain();
                try {
                    mpfVar.a.transact(1, obtain2, obtain3, 0);
                    obtain3.readException();
                    return;
                } finally {
                    obtain2.recycle();
                    obtain3.recycle();
                }
        }
    }

    @Override
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void d(Object obj) {
        Location location;
        sn5 sn5Var = ((k45) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        sn5Var.onLocationChanged(location);
    }

    public final zl0 e() {
        x67 x67Var = ((wsa) this.b).d;
        if (x67Var != null) {
            return x67Var.getMenuGlassColorProvider();
        }
        return null;
    }

    public final zl0 f() {
        x67 x67Var;
        wsa wsaVar = (wsa) this.b;
        if (wsaVar.a < 1.0f && (x67Var = wsaVar.d) != null) {
            return x67Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void finish() {
        Point point = pl.q;
        if (point.x > point.y) {
            ((b7c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ki8 ki8Var = secretMediaViewer.E;
        if (ki8Var != null) {
            long U = ki8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                return new y0a(y0a.d, (Context) ((su5) obj).a, "com.google.android.datatransport.events");
            default:
                return new tha((uqa) ((k39) obj).mo4get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        cwb cwbVar = (cwb) this.b;
        byte b = cwbVar.d;
        return String.valueOf(Math.round((cwbVar.b.getProgress() * (cwbVar.e - b)) + b));
    }

    @Override
    public final void h(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ki8 ki8Var = secretMediaViewer.E;
        if (ki8Var != null) {
            ki8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
        }
    }

    @Override
    public final void h1(Bundle bundle) {
        igd igdVar = (igd) this.b;
        ReentrantLock reentrantLock = igdVar.o;
        reentrantLock.lock();
        try {
            igdVar.m = su2.f;
            igdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void i(ArrayList arrayList) {
        rn2 rn2Var = (rn2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                jea jeaVar = (jea) arrayList.get(0);
                if (jeaVar.c != null) {
                    File A = ze4.A(4);
                    rn2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point d1 = pl.d1();
                    Bitmap H = kr5.H(jeaVar.c, null, (float) d1.x, (float) d1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) rn2Var.f));
                    ((w3d) rn2Var.e).b((File) rn2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    @Override
    public final int i0() {
        cwb cwbVar = (cwb) this.b;
        return cwbVar.e - cwbVar.d;
    }

    public final epc j(Class cls) {
        String str;
        String a;
        zj2 a2 = hf9.a(cls);
        du9 du9Var = (du9) this.b;
        Map map = zj2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = i4e.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = i4e.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return du9Var.s(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        zf6.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final void k(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        r9 r9Var = (r9) obj;
        Intent intent = r9Var.b;
        int i = r9Var.a;
        if (intent == null) {
            extras = null;
        } else {
            extras = intent.getExtras();
        }
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            wtd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = wtd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            wtd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            wtd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public void l() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public final boolean m() {
        wed wedVar = ((jed) this.b).d;
        if (wedVar != null && wedVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final int m0() {
        int i;
        zl0 e = e();
        zl0 f = f();
        if (e != null) {
            i = e.m0();
        } else {
            i = 0;
        }
        if (f != null) {
            return mo2.f(((wsa) this.b).a, f.m0(), i);
        }
        return i;
    }

    @Override
    public final void n(boolean z, float f) {
        cwb cwbVar = (cwb) this.b;
        ThemeActivity themeActivity = cwbVar.r;
        byte b = cwbVar.d;
        themeActivity.D0(Math.round(((cwbVar.e - b) * f) + b));
    }

    @Override
    public final float n1() {
        float f;
        zl0 e = e();
        zl0 f2 = f();
        if (e != null) {
            f = e.n1();
        } else {
            f = 0.0f;
        }
        if (f2 != null) {
            return pl.T1(f2.n1(), f, ((wsa) this.b).a);
        }
        return f;
    }

    @Override
    public final void onFailure(Exception exc) {
        yqd yqdVar = (yqd) this.b;
        yqdVar.getClass();
        ui6 ui6Var = yqd.i;
        Log.w(ui6Var.a, ui6Var.d("Fail to store SessionState", new Object[0]), exc);
        yqdVar.b(100);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        oc9 oc9Var = (oc9) this.b;
        if (z && oc9Var.n.S() >= 0) {
            oc9Var.x = true;
        }
        zl8 zl8Var = oc9Var.f;
        l79 l79Var = oc9Var.y;
        zl8Var.a(z, true);
        pl.r(l79Var);
        if (z) {
            pl.f3(l79Var, 16L);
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
                view.post(new dd(view, (byte) 7));
            }
        }
    }

    @Override
    public final int q1() {
        int i;
        zl0 e = e();
        zl0 f = f();
        if (e != null) {
            i = e.q1();
        } else {
            i = 0;
        }
        if (f != null) {
            return mo2.f(((wsa) this.b).a, f.q1(), i);
        }
        return i;
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override
    public final int t1() {
        int i;
        zl0 e = e();
        zl0 f = f();
        if (e != null) {
            i = e.t1();
        } else {
            i = 0;
        }
        if (f != null) {
            return mo2.f(((wsa) this.b).a, f.t1(), i);
        }
        return i;
    }

    @Override
    public final void v(float f) {
        Point point = pl.q;
        if (point.x > point.y) {
            ((b7c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override
    public final void w(su2 su2Var) {
        igd igdVar = (igd) this.b;
        ReentrantLock reentrantLock = igdVar.o;
        reentrantLock.lock();
        try {
            igdVar.m = su2Var;
            igdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final int w0() {
        int i;
        wsa wsaVar = (wsa) this.b;
        zl0 e = e();
        if (e != null && wsaVar.d.g()) {
            i = e.w0();
        } else {
            i = 0;
        }
        zl0 f = f();
        if (f != null) {
            return mo2.f(wsaVar.a, f.w0(), i);
        }
        return i;
    }

    @Override
    public final float x0() {
        float f;
        float f2;
        wsa wsaVar = (wsa) this.b;
        zl0 e = e();
        zl0 f3 = f();
        if (e != null) {
            f = e.x0();
        } else {
            f = -1.0f;
        }
        if (f3 != null) {
            f2 = f3.x0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return pl.T1(f2, f, wsaVar.a);
        }
        if (wsaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((nn9) this.b).w0(i, i2, z);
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
    public final void o() {
    }

    @Override
    public final void shutdown() {
    }

    @Override
    public final void start() {
    }

    @Override
    public final void x() {
    }

    public mc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mc9() {
        this.a = (byte) 17;
        this.b = new SparseArray();
    }

    public mc9(ipc ipcVar, hpc hpcVar) {
        this(ipcVar, hpcVar, z33.b);
        this.a = (byte) 19;
        ipcVar.getClass();
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override
    public final void onSeekFinished(ck ckVar) {
    }

    @Override
    public final void onSeekStarted(ck ckVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public mc9(sd4 sd4Var, o49 o49Var) {
        this.a = (byte) 25;
        this.b = o49Var;
    }

    public mc9(ls4 ls4Var) {
        this(ls4Var.f(), ls4Var.c(), ls4Var.d());
        this.a = (byte) 19;
        ls4Var.getClass();
    }

    @Override
    public final float get() {
        return ((sab) this.b).G;
    }

    @Override
    public final void onError(bnc bncVar, Exception exc) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
