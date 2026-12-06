package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.ThemeActivity;
public class sg9 implements vj, xr5, u39, pnc, t39, mpa, dm0, gla, s38, cr6, w5a, m4a, ke8, rg9, bfd, OnFailureListener, nc6, t9 {
    public final byte a;
    public final Object b;

    public sg9(ppc ppcVar, opc opcVar, g43 g43Var) {
        this.a = (byte) 17;
        ppcVar.getClass();
        opcVar.getClass();
        g43Var.getClass();
        this.b = new ou9(ppcVar, opcVar, g43Var);
    }

    @Override
    public final boolean A() {
        z31 k = ((m2b) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ((yn9) this.b).w0(i, i2, z);
    }

    @Override
    public final int D0() {
        int i;
        jta jtaVar = (jta) this.b;
        dm0 d = d();
        if (d != null && jtaVar.d.g()) {
            i = d.D0();
        } else {
            i = 0;
        }
        dm0 e = e();
        if (e != null) {
            return qo2.f(jtaVar.a, e.D0(), i);
        }
        return i;
    }

    @Override
    public final int D1() {
        int i;
        dm0 d = d();
        dm0 e = e();
        if (d != null) {
            i = d.D1();
        } else {
            i = 0;
        }
        if (e != null) {
            return qo2.f(((jta) this.b).a, e.D1(), i);
        }
        return i;
    }

    @Override
    public final float E0() {
        float f;
        float f2;
        jta jtaVar = (jta) this.b;
        dm0 d = d();
        dm0 e = e();
        if (d != null) {
            f = d.E0();
        } else {
            f = -1.0f;
        }
        if (e != null) {
            f2 = e.E0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return ul.T1(f2, f, jtaVar.a);
        }
        if (jtaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final void F() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((vn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void G() {
        ((oqa) this.b).J.a(-1);
    }

    @Override
    public final float G0() {
        float f;
        float f2;
        jta jtaVar = (jta) this.b;
        dm0 d = d();
        dm0 e = e();
        if (d != null) {
            f = d.G0();
        } else {
            f = -1.0f;
        }
        if (e != null) {
            f2 = e.G0();
        } else {
            f2 = f;
        }
        if (f2 >= 0.0f && f >= 0.0f) {
            return ul.T1(f2, f, jtaVar.a);
        }
        if (jtaVar.a < 0.5f) {
            return f2;
        }
        return f;
    }

    @Override
    public final c8 H(String str) {
        hta htaVar = ((oqa) this.b).J;
        return htaVar.d(0, 0, null, str, true, true, htaVar.n0);
    }

    @Override
    public final void O(float f) {
        ((bbb) this.b).setOutlineWidth(f);
    }

    @Override
    public final void Q(Object obj) {
        Location location;
        yn5 yn5Var = ((q45) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        yn5Var.onLocationChanged(location);
    }

    @Override
    public final int U() {
        int i;
        jta jtaVar = (jta) this.b;
        dm0 d = d();
        if (d != null && jtaVar.d.g()) {
            i = d.U();
        } else {
            i = 0;
        }
        dm0 e = e();
        if (e != null) {
            return qo2.f(jtaVar.a, e.U(), i);
        }
        return i;
    }

    @Override
    public final c8 X(int i, Runnable runnable, String str, boolean z, boolean z2) {
        oqa oqaVar = (oqa) this.b;
        c8 e = oqaVar.J.e(0, i, str);
        if (z) {
            int i2 = svb.p7;
            e.d(oqaVar.e0(i2), oqaVar.e0(i2));
        }
        e.setOnClickListener(new jy2(this, z2, runnable));
        return e;
    }

    @Override
    public final void a(int i, j63 j63Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, j63Var.i, j, i2);
    }

    @Override
    public final int a2() {
        int i;
        d77 d77Var;
        jta jtaVar = (jta) this.b;
        dm0 d = d();
        if (d != null) {
            i = d.a2();
        } else {
            i = 0;
        }
        if (jtaVar.a < 1.0f && (d77Var = jtaVar.d) != null) {
            return qo2.f(jtaVar.a, d77Var.getButtonsGlassBackgroundColor(), i);
        }
        return i;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 21:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                bgd bgdVar = (bgd) ((red) obj).k();
                Parcel c = bgdVar.c();
                hfd.b(c, (qed) obj3);
                try {
                    bgdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 23:
                ybe ybeVar = new ybe((TaskCompletionSource) obj2, (byte) 0);
                spf spfVar = (spf) ((skf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(spfVar.b);
                int i = rtd.a;
                obtain.writeStrongBinder(ybeVar);
                obtain.writeInt(1);
                ((x49) obj3).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    spfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 27:
                bw5 bw5Var = new bw5((TaskCompletionSource) obj2, (byte) 0);
                ap apVar = new ap(new xr2(-1, -1, 0, true), false);
                apVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = utd.a;
                obtain3.writeStrongBinder(bw5Var);
                utd.b(obtain3, (c33) obj3);
                utd.b(obtain3, apVar);
                ((tn5) ((vn5) ((lq5) obj).k())).a(obtain3, 6);
                return;
            default:
                e5f e5fVar = new e5f((TaskCompletionSource) obj2, (byte) 2);
                skd skdVar = (skd) ((hif) obj).k();
                Parcel R = skdVar.R();
                ntd.d(R, e5fVar);
                R.writeStringArray((String[]) obj3);
                skdVar.W(R, 7);
                return;
        }
    }

    @Override
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    public final dm0 d() {
        d77 d77Var = ((jta) this.b).d;
        if (d77Var != null) {
            return d77Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void d1(Bundle bundle) {
        ngd ngdVar = (ngd) this.b;
        ReentrantLock reentrantLock = ngdVar.o;
        reentrantLock.lock();
        try {
            ngdVar.m = wu2.f;
            ngdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final dm0 e() {
        d77 d77Var;
        jta jtaVar = (jta) this.b;
        if (jtaVar.a < 1.0f && (d77Var = jtaVar.d) != null) {
            return d77Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void f(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        si8 si8Var = secretMediaViewer.E;
        if (si8Var != null) {
            long U = si8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override
    public final void finish() {
        Point point = ul.q;
        if (point.x > point.y) {
            ((h7c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        si8 si8Var = secretMediaViewer.E;
        if (si8Var != null) {
            si8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0(f * ((float) U), false);
            }
        }
    }

    @Override
    public final Object mo0get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                return new j1a(j1a.d, (Context) ((ad3) obj).b, "com.google.android.datatransport.events");
            default:
                return new eia((hra) ((t39) obj).mo0get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        jwb jwbVar = (jwb) this.b;
        byte b = jwbVar.d;
        return String.valueOf(Math.round((jwbVar.b.getProgress() * (jwbVar.e - b)) + b));
    }

    @Override
    public final void h(ArrayList arrayList) {
        vn2 vn2Var = (vn2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                uea ueaVar = (uea) arrayList.get(0);
                if (ueaVar.c != null) {
                    File A = df4.A(4);
                    vn2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point d1 = ul.d1();
                    Bitmap H = rr5.H(ueaVar.c, null, (float) d1.x, (float) d1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) vn2Var.f));
                    ((d4d) vn2Var.e).b((File) vn2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    @Override
    public final int h0() {
        jwb jwbVar = (jwb) this.b;
        return jwbVar.e - jwbVar.d;
    }

    public final lpc i(Class cls) {
        String str;
        String a;
        ek2 a2 = rf9.a(cls);
        ou9 ou9Var = (ou9) this.b;
        Map map = ek2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = n4e.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = n4e.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return ou9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        eg6.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final void j(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        s9 s9Var = (s9) obj;
        Intent intent = s9Var.b;
        int i = s9Var.a;
        if (intent == null) {
            extras = null;
        } else {
            extras = intent.getExtras();
        }
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            bud.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = bud.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            bud.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            bud.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public void k() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public final boolean l() {
        cfd cfdVar = ((ped) this.b).d;
        if (cfdVar != null && cfdVar.g()) {
            return true;
        }
        return false;
    }

    public void m() {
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
                view.post(new gd(view, (byte) 7));
            }
        }
    }

    @Override
    public final void n(boolean z, float f) {
        jwb jwbVar = (jwb) this.b;
        ThemeActivity themeActivity = jwbVar.r;
        byte b = jwbVar.d;
        themeActivity.D0(Math.round(((jwbVar.e - b) * f) + b));
    }

    @Override
    public final void o(float f) {
        Point point = ul.q;
        if (point.x > point.y) {
            ((h7c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        drd drdVar = (drd) this.b;
        drdVar.getClass();
        zi6 zi6Var = drd.i;
        Log.w(zi6Var.a, zi6Var.d("Fail to store SessionState", new Object[0]), exc);
        drdVar.b(100);
    }

    public final void p(int i, Object obj, z9f z9fVar) {
        nwe nweVar = (nwe) this.b;
        sqe sqeVar = (sqe) obj;
        nweVar.c(i, 2);
        int c = sqeVar.c();
        if (c == -1) {
            c = z9fVar.zzb(sqeVar);
            sqeVar.b(c);
        }
        nweVar.g(c);
        z9fVar.d(sqeVar, nweVar.a);
    }

    public final void q(int i, uve uveVar) {
        nwe nweVar = (nwe) this.b;
        nweVar.c(i, 2);
        nweVar.g(uveVar.i());
        nweVar.k(uveVar.b, uveVar.m(), uveVar.i());
    }

    @Override
    public final float q1() {
        float f;
        dm0 d = d();
        dm0 e = e();
        if (d != null) {
            f = d.q1();
        } else {
            f = 0.0f;
        }
        if (e != null) {
            return ul.T1(e.q1(), f, ((jta) this.b).a);
        }
        return f;
    }

    public final void r(int i, Object obj, z9f z9fVar) {
        nwe nweVar = (nwe) this.b;
        nweVar.c(i, 3);
        z9fVar.d((sqe) obj, nweVar.a);
        nweVar.c(i, 4);
    }

    @Override
    public final int r1() {
        int i;
        dm0 d = d();
        dm0 e = e();
        if (d != null) {
            i = d.r1();
        } else {
            i = 0;
        }
        if (e != null) {
            return qo2.f(((jta) this.b).a, e.r1(), i);
        }
        return i;
    }

    @Override
    public final int s0() {
        int i;
        dm0 d = d();
        dm0 e = e();
        if (d != null) {
            i = d.s0();
        } else {
            i = 0;
        }
        if (e != null) {
            return qo2.f(((jta) this.b).a, e.s0(), i);
        }
        return i;
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        ((or9) this.b).u0(true);
    }

    @Override
    public final void v(wu2 wu2Var) {
        ngd ngdVar = (ngd) this.b;
        ReentrantLock reentrantLock = ngdVar.o;
        reentrantLock.lock();
        try {
            ngdVar.m = wu2Var;
            ngdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void w(sh3 sh3Var) {
        l7c l7cVar = ((h7c) this.b).w0;
        HashSet hashSet = l7c.s1;
        l7cVar.Q0(sh3Var);
    }

    @Override
    public final void y0(int i) {
        ngd ngdVar = (ngd) this.b;
        ReentrantLock reentrantLock = ngdVar.o;
        reentrantLock.lock();
        try {
            if (ngdVar.n) {
                ngdVar.n = false;
                ngdVar.b.y0(i);
                ngdVar.m = null;
                ngdVar.l = null;
            } else {
                ngdVar.n = true;
                ngdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void c() {
    }

    @Override
    public final void flush() {
    }

    @Override
    public final void s() {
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

    public sg9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public sg9(nwe nweVar) {
        this.a = (byte) 29;
        Charset charset = i1f.a;
        this.b = nweVar;
        nweVar.a = this;
    }

    public sg9(ppc ppcVar, opc opcVar) {
        this(ppcVar, opcVar, e43.b);
        this.a = (byte) 17;
        ppcVar.getClass();
    }

    public sg9(g45 g45Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public sg9(ns4 ns4Var) {
        this(ns4Var.f(), ns4Var.c(), ns4Var.d());
        this.a = (byte) 17;
        ns4Var.getClass();
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }

    @Override
    public final float get() {
        return ((bbb) this.b).G;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
