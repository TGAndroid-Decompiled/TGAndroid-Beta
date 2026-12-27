package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public final class tee implements kn2, nda, n6f, pdf, ydf, cr9, glf, zk6, OnCompleteListener, qsa {
    public final byte a;
    public final Object b;

    public tee(aj4 aj4Var, String[] strArr) {
        this.a = (byte) 12;
        this.b = strArr;
    }

    @Override
    public final void B() {
        rdf rdfVar = (rdf) this.b;
        Iterator it = ((iu) rdfVar.f.values()).iterator();
        while (it.hasNext()) {
            ((sb5) it.next()).c();
        }
        rdfVar.o.J = Collections.EMPTY_SET;
    }

    @Override
    public final void C(defpackage.jra r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tee.C(jra, java.lang.String):void");
    }

    @Override
    public final void D(jra jraVar, String str) {
        y3h.j.b("onSessionStarted with sessionId = %s", str);
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3hVar.c();
        h8h h8hVar = y3hVar.g;
        h8hVar.f = str;
        y3hVar.a.a((sfh) y3hVar.c.b(h8hVar).a(), 222);
        y3h.b(y3hVar);
        y3hVar.e();
    }

    @Override
    public final fv6 F() {
        return null;
    }

    @Override
    public final boolean G(float f, float f2) {
        int M = an.M(9.0f);
        RectF rectF = ((uee) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override
    public final fv6 H() {
        return null;
    }

    @Override
    public final boolean I(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean J(int i) {
        return true;
    }

    @Override
    public final void M(Bundle bundle) {
        mff mffVar = (mff) this.b;
        ReentrantLock reentrantLock = mffVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = mffVar.k;
            if (bundle2 == null) {
                mffVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            mffVar.l = nx2.f;
            mffVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void a() {
        rdf rdfVar = (rdf) this.b;
        ReentrantLock reentrantLock = rdfVar.a;
        reentrantLock.lock();
        try {
            rdfVar.m = new jdf(rdfVar, rdfVar.j, rdfVar.k, rdfVar.d, rdfVar.l, reentrantLock, rdfVar.c);
            rdfVar.m.B();
            rdfVar.b.signalAll();
        } finally {
            rdfVar.a.unlock();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                mi8 mi8Var = (mi8) obj3;
                zhf zhfVar = (zhf) obj;
                Bundle B = zhfVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                qhf qhfVar = new qhf((TaskCompletionSource) obj2, (byte) 0);
                try {
                    ooh oohVar = (ooh) zhfVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = ysf.a;
                    obtain.writeInt(1);
                    mi8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(qhfVar);
                    oohVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    qhfVar.R(Status.h, null);
                    return;
                }
            case 8:
            case 10:
            case 11:
            default:
                g46 g46Var = new g46((TaskCompletionSource) obj2, (byte) 1);
                hq hqVar = new hq(new nu2(-1, -1, 0, true), false);
                hqVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = osf.a;
                obtain2.writeStrongBinder(g46Var);
                osf.b(obtain2, (GetCredentialRequest) obj3);
                osf.b(obtain2, hqVar);
                ((mv5) ((ov5) ((ey5) obj).k())).a(obtain2, 1);
                return;
            case 9:
                teh tehVar = (teh) ((ozf) obj).k();
                gwf gwfVar = new gwf((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = tehVar.R();
                int i3 = psf.a;
                R.writeInt(1);
                ((qq6) obj3).writeToParcel(R, 0);
                psf.c(R, gwfVar);
                R.writeString(null);
                tehVar.V(R, 63);
                return;
            case 12:
                w3h w3hVar = new w3h((TaskCompletionSource) obj2, (byte) 0);
                pjf pjfVar = (pjf) ((ygh) obj).k();
                Parcel R2 = pjfVar.R();
                hsf.d(R2, w3hVar);
                R2.writeStringArray((String[]) obj3);
                pjfVar.W(R2, 5);
                return;
            case 13:
                myg mygVar = new myg((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = wsf.a;
                obtain3.writeStrongBinder(mygVar);
                obtain3.writeInt(1);
                ((v16) obj3).writeToParcel(obtain3, 0);
                ((lag) ((sbh) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final cj0 b(cj0 cj0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) g11.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final void d(jra jraVar, int i) {
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3h.a(y3hVar, i);
    }

    @Override
    public final void e(nx2 nx2Var) {
        mff mffVar = (mff) this.b;
        ReentrantLock reentrantLock = mffVar.o;
        reentrantLock.lock();
        try {
            mffVar.l = nx2Var;
            mffVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) g11.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final void i(Object obj) {
        yk6 yk6Var;
        fc5 fc5Var = (fc5) obj;
        rz rzVar = ((cyf) this.b).b;
        synchronized (rzVar) {
            rzVar.b = false;
            yk6Var = ((al6) rzVar.c).b;
        }
        if (yk6Var != null) {
            ((aj4) rzVar.d).c(yk6Var, 2441);
        }
    }

    @Override
    public final void k(int i) {
        k1f k1fVar = (k1f) this.b;
        if (!k1fVar.r && i == k1fVar.N) {
            k1fVar.r0(k1fVar.R.getText().toString().trim());
        }
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        mpf mpfVar = (mpf) this.b;
        try {
            mpfVar.a(new vof(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            lr6 lr6Var = fr9.k;
            Log.e(lr6Var.a, lr6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = mpfVar.q.i.iterator();
        while (it.hasNext()) {
            ((er9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void m(jra jraVar) {
        lr6 lr6Var = y3h.j;
        lr6Var.b("onSessionStarting", new Object[0]);
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        if (y3hVar.g != null) {
            Log.w(lr6Var.a, lr6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        y3hVar.d();
        xbh xbhVar = y3hVar.c;
        h8h h8hVar = y3hVar.g;
        qfh b = xbhVar.b(h8hVar);
        if (h8hVar.j == 1) {
            efh m = ffh.m(b.d());
            m.c();
            ffh.r((ffh) m.b, 17);
            b.e((ffh) m.a());
        }
        y3hVar.a.a((sfh) b.a(), 221);
    }

    @Override
    public final void n(jra jraVar, int i) {
        y3h.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3hVar.c();
        g4h.h(y3hVar.g);
        y3hVar.a.a(y3hVar.c.a(y3hVar.g, i), 225);
        y3h.b(y3hVar);
        y3hVar.e.removeCallbacks(y3hVar.d);
    }

    @Override
    public final void o(jra jraVar) {
        ((y3h) this.b).h = (lg1) jraVar;
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                ((CountDownLatch) obj).countDown();
                return;
            default:
                lg1.h((lg1) ((whf) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void p(float f, float f2) {
        Runnable runnable = ((uee) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final void r(jra jraVar, boolean z) {
        y3h.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3hVar.c();
        g4h.h(y3hVar.g);
        qfh b = y3hVar.c.b(y3hVar.g);
        efh m = ffh.m(b.d());
        m.c();
        ffh.p((ffh) m.b, z);
        b.c();
        sfh.p((sfh) b.b, (ffh) m.a());
        y3hVar.a.a((sfh) b.a(), 227);
        y3h.b(y3hVar);
        y3hVar.e();
    }

    @Override
    public final void s(int i) {
        nx2 nx2Var;
        mff mffVar = (mff) this.b;
        ReentrantLock reentrantLock = mffVar.o;
        reentrantLock.lock();
        try {
            if (!mffVar.n && (nx2Var = mffVar.m) != null && nx2Var.d()) {
                mffVar.n = true;
                mffVar.e.onConnectionSuspended(i);
            } else {
                mffVar.n = false;
                mffVar.b.s(i);
                mffVar.m = null;
                mffVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void t(jra jraVar, int i) {
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3h.a(y3hVar, i);
    }

    @Override
    public final void u() {
        ((uee) this.b).h.c(true);
    }

    @Override
    public final String[] v() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override
    public final void w() {
        ((uee) this.b).h.c(false);
    }

    @Override
    public final void x(java.lang.String r13, long r14, int r16, defpackage.s8f r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tee.x(java.lang.String, long, int, s8f, long, long):void");
    }

    @Override
    public final void y(jra jraVar, int i) {
        y3h y3hVar = (y3h) this.b;
        y3hVar.h = (lg1) jraVar;
        y3h.a(y3hVar, i);
    }

    @Override
    public final boolean z() {
        return true;
    }

    public tee(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void L(ArrayList arrayList) {
    }

    @Override
    public final void f(Bundle bundle) {
    }

    @Override
    public final void j(int i) {
    }

    @Override
    public final void g(float f, float f2) {
    }

    @Override
    public final void A(nx2 nx2Var, zp zpVar, boolean z) {
    }

    @Override
    public final void K(View view, float f, float f2) {
    }

    @Override
    public final void c(View view, float f, float f2) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }
}
