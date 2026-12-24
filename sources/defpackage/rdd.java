package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.webkit.WebView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public final class rdd implements qdd, tkd, cld, pk9, lsd, ef6, OnCompleteListener, gla {
    public final byte a;
    public final Object b;

    public rdd(ne4 ne4Var, String[] strArr) {
        this.a = (byte) 10;
        this.b = strArr;
    }

    @Override
    public final void C(defpackage.zja r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rdd.C(zja, java.lang.String):void");
    }

    @Override
    public final void D(zja zjaVar, String str) {
        hbf.j.b("onSessionStarted with sessionId = %s", str);
        hbf hbfVar = (hbf) this.b;
        hbfVar.h = (we1) zjaVar;
        hbfVar.c();
        qff qffVar = hbfVar.g;
        qffVar.f = str;
        hbfVar.a.a((cnf) hbfVar.c.b(qffVar).a(), 222);
        hbf.b(hbfVar);
        hbfVar.e();
    }

    @Override
    public final void a() {
        vkd vkdVar = (vkd) this.b;
        ReentrantLock reentrantLock = vkdVar.a;
        reentrantLock.lock();
        try {
            vkdVar.m = new nkd(vkdVar, vkdVar.j, vkdVar.k, vkdVar.d, vkdVar.l, reentrantLock, vkdVar.c);
            vkdVar.m.r();
            vkdVar.b.signalAll();
        } finally {
            vkdVar.a.unlock();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 5:
                dc8 dc8Var = (dc8) obj3;
                zod zodVar = (zod) obj;
                Bundle B = zodVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                qod qodVar = new qod((TaskCompletionSource) obj2, (byte) 0);
                try {
                    yvf yvfVar = (yvf) zodVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = g0e.a;
                    obtain.writeInt(1);
                    dc8Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(qodVar);
                    yvfVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    qodVar.R(Status.h, null);
                    return;
                }
            case 6:
            case 8:
            case 9:
            default:
                py5 py5Var = new py5((TaskCompletionSource) obj2, (byte) 1);
                ip ipVar = new ip(new ls2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = vzd.a;
                obtain2.writeStrongBinder(py5Var);
                vzd.b(obtain2, (GetCredentialRequest) obj3);
                vzd.b(obtain2, ipVar);
                ((hq5) ((jq5) ((zs5) obj).k())).a(obtain2, 1);
                return;
            case 7:
                cmf cmfVar = (cmf) ((v6e) obj).k();
                n3e n3eVar = new n3e((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = cmfVar.R();
                int i3 = wzd.a;
                R.writeInt(1);
                ((vk6) obj3).writeToParcel(R, 0);
                wzd.c(R, n3eVar);
                R.writeString(null);
                cmfVar.V(R, 63);
                return;
            case 10:
                fbf fbfVar = new fbf((TaskCompletionSource) obj2, (byte) 0);
                sqd sqdVar = (sqd) ((hof) obj).k();
                Parcel R2 = sqdVar.R();
                ozd.d(R2, fbfVar);
                R2.writeStringArray((String[]) obj3);
                sqdVar.W(R2, 5);
                return;
            case 11:
                v5f v5fVar = new v5f((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i4 = e0e.a;
                obtain3.writeStrongBinder(v5fVar);
                obtain3.writeInt(1);
                ((lw5) obj3).writeToParcel(obtain3, 0);
                ((the) ((cjf) obj).k()).a(obtain3, 1);
                return;
        }
    }

    @Override
    public final th0 b(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final void c(kv2 kv2Var) {
        omd omdVar = (omd) this.b;
        ReentrantLock reentrantLock = omdVar.o;
        reentrantLock.lock();
        try {
            omdVar.l = kv2Var;
            omdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) uz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final void e(Object obj) {
        df6 df6Var;
        x65 x65Var = (x65) obj;
        oy oyVar = ((i5e) this.b).b;
        synchronized (oyVar) {
            oyVar.b = false;
            df6Var = ((ff6) oyVar.c).b;
        }
        if (df6Var != null) {
            ((ne4) oyVar.d).c(df6Var, 2441);
        }
    }

    @Override
    public final void f(zja zjaVar, int i) {
        hbf hbfVar = (hbf) this.b;
        hbfVar.h = (we1) zjaVar;
        hbf.a(hbfVar, i);
    }

    @Override
    public final void g(java.lang.String r13, long r14, int r16, defpackage.wrd r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rdd.g(java.lang.String, long, int, wrd, long, long):void");
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) uz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final void h(zja zjaVar) {
        ql6 ql6Var = hbf.j;
        ql6Var.b("onSessionStarting", new Object[0]);
        hbf hbfVar = (hbf) this.b;
        hbfVar.h = (we1) zjaVar;
        if (hbfVar.g != null) {
            Log.w(ql6Var.a, ql6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        hbfVar.d();
        hjf hjfVar = hbfVar.c;
        qff qffVar = hbfVar.g;
        anf b = hjfVar.b(qffVar);
        if (qffVar.j == 1) {
            omf m = pmf.m(b.d());
            m.c();
            pmf.r((pmf) m.b, 17);
            b.e((pmf) m.a());
        }
        hbfVar.a.a((cnf) b.a(), 221);
    }

    @Override
    public final void j(zja zjaVar, int i) {
        hbf.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        hbf hbfVar = (hbf) this.b;
        hbfVar.h = (we1) zjaVar;
        hbfVar.c();
        saf.h(hbfVar.g);
        hbfVar.a.a(hbfVar.c.a(hbfVar.g, i), 225);
        hbf.b(hbfVar);
        hbfVar.e.removeCallbacks(hbfVar.d);
    }

    @Override
    public final void k(zja zjaVar) {
        ((hbf) this.b).h = (we1) zjaVar;
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        twd twdVar = (twd) this.b;
        try {
            twdVar.a(new cwd(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ql6 ql6Var = sk9.k;
            Log.e(ql6Var.a, ql6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = twdVar.q.i.iterator();
        while (it.hasNext()) {
            ((rk9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final void m(zja zjaVar, boolean z) {
        hbf.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        hbf hbfVar = (hbf) this.b;
        hbfVar.h = (we1) zjaVar;
        hbfVar.c();
        saf.h(hbfVar.g);
        anf b = hbfVar.c.b(hbfVar.g);
        omf m = pmf.m(b.d());
        m.c();
        pmf.p((pmf) m.b, z);
        b.c();
        cnf.p((cnf) b.b, (pmf) m.a());
        hbfVar.a.a((cnf) b.a(), 227);
        hbf.b(hbfVar);
        hbfVar.e();
    }

    @Override
    public final void n(int i) {
        kv2 kv2Var;
        omd omdVar = (omd) this.b;
        ReentrantLock reentrantLock = omdVar.o;
        reentrantLock.lock();
        try {
            if (!omdVar.n && (kv2Var = omdVar.m) != null && kv2Var.d()) {
                omdVar.n = true;
                omdVar.e.onConnectionSuspended(i);
            } else {
                omdVar.n = false;
                omdVar.b.n(i);
                omdVar.m = null;
                omdVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void o(Bundle bundle) {
        omd omdVar = (omd) this.b;
        ReentrantLock reentrantLock = omdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = omdVar.k;
            if (bundle2 == null) {
                omdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            omdVar.l = kv2.f;
            omdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((CountDownLatch) obj).countDown();
                return;
            default:
                we1.h((we1) ((wod) obj).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final boolean p() {
        return true;
    }

    @Override
    public final void r() {
        vkd vkdVar = (vkd) this.b;
        Iterator it = ((jt) vkdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((k65) it.next()).c();
        }
        vkdVar.o.G = Collections.EMPTY_SET;
    }

    @Override
    public final void v(zja zjaVar, int i) {
        hbf hbfVar = (hbf) this.b;
        hbfVar.h = (we1) zjaVar;
        hbf.a(hbfVar, i);
    }

    @Override
    public final void y(zja zjaVar, int i) {
        hbf hbfVar = (hbf) this.b;
        hbfVar.h = (we1) zjaVar;
        hbf.a(hbfVar, i);
    }

    @Override
    public final String[] y0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    public rdd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(Bundle bundle) {
    }

    @Override
    public final void i(int i) {
    }

    @Override
    public final void q(kv2 kv2Var, ap apVar, boolean z) {
    }
}
