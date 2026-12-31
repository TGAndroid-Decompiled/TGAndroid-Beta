package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.q;
public final class ina implements e45, xq5, OnCompleteListener, qm2, ac2, h9, srf, zc8, l8g, jfg, sfg, fe9, xmg, kb6, uda {
    public final byte a;
    public Object b;

    public ina(Context context) {
        boolean isEmpty;
        this.a = (byte) 4;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    synchronized (this) {
                        isEmpty = sharedPreferences.getAll().isEmpty();
                    }
                    if (!isEmpty) {
                        Log.i("FirebaseMessaging", "App restored, clearing state");
                        G0();
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public final boolean B0(long j) {
        return false;
    }

    @Override
    public final void C(java.lang.String r13, long r14, int r16, defpackage.shf r17, long r18, long r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ina.C(java.lang.String, long, int, shf, long, long):void");
    }

    @Override
    public final void C0() {
        lfg lfgVar = (lfg) this.b;
        Iterator it = ((vt) lfgVar.f.values()).iterator();
        while (it.hasNext()) {
            ((w45) it.next()).c();
        }
        lfgVar.o.J = Collections.EMPTY_SET;
    }

    @Override
    public final void E(tca tcaVar, boolean z) {
        n5i.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5iVar.c();
        z6i.h(n5iVar.g);
        ehi b = n5iVar.c.b(n5iVar.g);
        sgi m = tgi.m(b.d());
        m.c();
        tgi.p((tgi) m.b, z);
        b.c();
        ghi.p((ghi) b.b, (tgi) m.a());
        n5iVar.a.a((ghi) b.a(), 227);
        n5i.b(n5iVar);
        n5iVar.e();
    }

    @Override
    public final void F(String str, long j, long j2, long j3) {
        drg drgVar = (drg) this.b;
        try {
            drgVar.a(new lqg(new Status(2103, null, null, null), (byte) 1));
        } catch (IllegalStateException e) {
            ii6 ii6Var = ie9.k;
            Log.e(ii6Var.a, ii6Var.d("Result already set when calling onRequestReplaced", new Object[0]), e);
        }
        Iterator it = drgVar.q.i.iterator();
        while (it.hasNext()) {
            ((he9) it.next()).h(str, j, 2103, j2, j3);
        }
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
        pxe pxeVar = (pxe) this.b;
        ocb ocbVar = pxeVar.I;
        if (pxeVar.a()) {
            pxeVar.H = 0;
            hc2Var.invalidate();
            pm.r(ocbVar);
            pm.i3(ocbVar, 5000L);
        }
    }

    public final synchronized void G0() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L(int i, int i2, float f, float f2, Matrix matrix) {
        boolean z;
        vk7 vk7Var = (vk7) this.b;
        if (vk7Var.t != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float intrinsicWidth = vk7Var.getIntrinsicWidth();
            float intrinsicHeight = vk7Var.getIntrinsicHeight();
            float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
            float f3 = intrinsicHeight * max;
            float f4 = (f2 - f3) / 2.0f;
            ((vk7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
            return;
        }
        vk7Var.e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final mj8 L1() {
        return null;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean N1(long j) {
        return false;
    }

    @Override
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override
    public final boolean Q(int i) {
        mrf mrfVar = ((urf) this.b).P;
        if (mrfVar == null) {
            return false;
        }
        return mrfVar.c(i);
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override
    public final fv1 R() {
        return null;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        a79 x;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (x = imageReceiver.x()) != null && !zArr[0]) {
            x.J(0, false, false);
            pm.h3(new sy4(x, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override
    public final void V(tca tcaVar, int i) {
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5i.a(n5iVar, i);
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override
    public final void Z(int i) {
        gt2 gt2Var;
        fhg fhgVar = (fhg) this.b;
        ReentrantLock reentrantLock = fhgVar.o;
        reentrantLock.lock();
        try {
            if (!fhgVar.n && (gt2Var = fhgVar.m) != null && gt2Var.d()) {
                fhgVar.n = true;
                fhgVar.e.onConnectionSuspended(i);
            } else {
                fhgVar.n = false;
                fhgVar.b.Z(i);
                fhgVar.m = null;
                fhgVar.l = null;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        urf urfVar = (urf) this.b;
        View[] viewArr = urfVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                urfVar.E();
                urfVar.h.put(urfVar.f[1], viewArr[1]);
                urfVar.removeView(viewArr[1]);
                urfVar.D(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            urfVar.y(urfVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (urfVar.H) {
            urfVar.D(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            urfVar.D(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            urfVar.D(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            urfVar.D(view3, view3.getMeasuredWidth() * f);
        }
        urfVar.v(false);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 17:
                q78 q78Var = (q78) this.b;
                pjg pjgVar = (pjg) obj;
                Bundle B = pjgVar.B();
                B.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                gjg gjgVar = new gjg((TaskCompletionSource) obj2, (byte) 0);
                try {
                    bqi bqiVar = (bqi) pjgVar.k();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i = pug.a;
                    obtain.writeInt(1);
                    q78Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(gjgVar);
                    bqiVar.a.transact(19, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e);
                    Bundle bundle = Bundle.EMPTY;
                    gjgVar.R(Status.h, null);
                    return;
                }
            case 19:
                hgi hgiVar = (hgi) ((e1h) obj).k();
                vxg vxgVar = new vxg((TaskCompletionSource) obj2, (byte) 1);
                Parcel R = hgiVar.R();
                int i2 = gug.a;
                R.writeInt(1);
                ((nh6) this.b).writeToParcel(R, 0);
                gug.c(R, vxgVar);
                R.writeString(null);
                hgiVar.V(R, 63);
                return;
            case 22:
                l5i l5iVar = new l5i((TaskCompletionSource) obj2, (byte) 0);
                flg flgVar = (flg) ((mii) obj).k();
                Parcel R2 = flgVar.R();
                ytg.d(R2, l5iVar);
                R2.writeStringArray((String[]) this.b);
                flgVar.W(R2, 5);
                return;
            default:
                b0i b0iVar = new b0i((TaskCompletionSource) obj2, (byte) 1);
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i3 = nug.a;
                obtain2.writeStrongBinder(b0iVar);
                obtain2.writeInt(1);
                ((xs5) this.b).writeToParcel(obtain2, 0);
                ((bch) ((hdi) obj).k()).a(obtain2, 1);
                return;
        }
    }

    @Override
    public final void b(int i, boolean z) {
        urf urfVar = (urf) this.b;
        urfVar.H = z;
        urfVar.d = i;
        urfVar.J(1);
        urfVar.x(i, z);
        View[] viewArr = urfVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                urfVar.D(view2, i2);
            } else {
                urfVar.D(view2, -i2);
            }
        }
    }

    @Override
    public final boolean b0() {
        return ((pxe) this.b).a();
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 7:
                return ((pxe) this.b).a();
            default:
                urf urfVar = (urf) this.b;
                if (!urfVar.y && !urfVar.L) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) uz0.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override
    public final void d() {
        lfg lfgVar = (lfg) this.b;
        ReentrantLock reentrantLock = lfgVar.a;
        reentrantLock.lock();
        try {
            lfgVar.m = new dfg(lfgVar, lfgVar.j, lfgVar.k, lfgVar.d, lfgVar.l, reentrantLock, lfgVar.c);
            lfgVar.m.C0();
            lfgVar.b.signalAll();
        } finally {
            lfgVar.a.unlock();
        }
    }

    @Override
    public final boolean d2(int i) {
        return false;
    }

    @Override
    public final di0 e(di0 di0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final void f(boolean z) {
        kxe kxeVar = (kxe) this.b;
        yue yueVar = kxeVar.w;
        if (z) {
            if (yueVar.r == null) {
                kxeVar.finishFragment();
                gg7.w1(kxe.j0(kxeVar)).O4(yueVar.b, yueVar);
                ws7.e().k(ws7.B4, yueVar.b, yueVar);
                return;
            }
            String str = "https://" + gg7.w1(kxe.k0(kxeVar)).S2 + "/addtheme/" + yueVar.r.slug;
            kxeVar.showDialog(new bia(kxeVar.getParentActivity(), null, str, false, str, false, null));
            return;
        }
        sk.T(kxeVar, 1, null, null);
    }

    @Override
    public final void g() {
        kxe kxeVar = (kxe) this.b;
        if (kxeVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kxeVar.getParentActivity());
            String M0 = rf6.M0(2131751407, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131751408, null);
            alertDialog$Builder.j(rf6.M0(2131751521, null), new i9b(this, (byte) 8));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            kxeVar.showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, kxeVar.a);
            }
        }
    }

    @Override
    public final void g0(tca tcaVar, int i) {
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5i.a(n5iVar, i);
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) uz0.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override
    public final void h(tca tcaVar, int i) {
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5i.a(n5iVar, i);
    }

    @Override
    public final int h0(int i) {
        yue yueVar;
        kxe kxeVar = (kxe) this.b;
        if (kxeVar.n == 3) {
            zue zueVar = kxeVar.j0;
            if (zueVar.W && i == 0 && (yueVar = (yue) zueVar.e0.get(ave.n)) != null) {
                return yueVar.e;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override
    public final void j(gt2 gt2Var) {
        fhg fhgVar = (fhg) this.b;
        ReentrantLock reentrantLock = fhgVar.o;
        reentrantLock.lock();
        try {
            fhgVar.l = gt2Var;
            fhgVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        if (i == ((pxe) this.b).H) {
            return true;
        }
        return false;
    }

    @Override
    public final bte j2() {
        return null;
    }

    @Override
    public final void l(ArrayList arrayList) {
        hm2 hm2Var = (hm2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                gba gbaVar = (gba) arrayList.get(0);
                if (gbaVar.c != null) {
                    File B = le4.B(4);
                    hm2Var.f = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = pm.f1();
                    Bitmap H = sq5.H(gbaVar.c, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) hm2Var.f));
                    ((y4g) hm2Var.e).h((File) hm2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override
    public final String[] l0() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override
    public final void n(Object obj) {
        jb6 jb6Var;
        j55 j55Var = (j55) obj;
        yy yyVar = ((tzg) this.b).b;
        synchronized (yyVar) {
            yyVar.b = false;
            jb6Var = ((lb6) yyVar.c).b;
        }
        if (jb6Var != null) {
            ((fd4) yyVar.d).c(jb6Var, 2441);
        }
    }

    @Override
    public final void n0(ArrayList arrayList) {
        mrf mrfVar = ((urf) this.b).P;
        if (mrfVar == null) {
            return;
        }
        mrfVar.a(arrayList);
    }

    @Override
    public final boolean o0() {
        return true;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 5:
                xb1 xb1Var = (xb1) this.b;
                Exception exception = task.getException();
                if (exception == null) {
                    if (task.isCanceled()) {
                        xb1Var.m(null);
                        return;
                    } else {
                        xb1Var.resumeWith(task.getResult());
                        return;
                    }
                }
                xb1Var.resumeWith(new oi9(exception));
                return;
            case 21:
                ((CountDownLatch) this.b).countDown();
                return;
            default:
                oe1.h((oe1) ((mjg) this.b).c, "joinApplication", task);
                return;
        }
    }

    @Override
    public final void p() {
        ((urf) this.b).p();
    }

    @Override
    public final void p0(Bundle bundle) {
        fhg fhgVar = (fhg) this.b;
        ReentrantLock reentrantLock = fhgVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = fhgVar.k;
            if (bundle2 == null) {
                fhgVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            fhgVar.l = gt2.f;
            fhgVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
        pxe pxeVar = (pxe) this.b;
        ocb ocbVar = pxeVar.I;
        if (pxeVar.a()) {
            pxeVar.H = 2;
            hc2Var.invalidate();
            pm.r(ocbVar);
            pm.i3(ocbVar, 5000L);
        }
    }

    @Override
    public final void r(tca tcaVar) {
        ii6 ii6Var = n5i.j;
        ii6Var.b("onSessionStarting", new Object[0]);
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        if (n5iVar.g != null) {
            Log.w(ii6Var.a, ii6Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        n5iVar.d();
        mdi mdiVar = n5iVar.c;
        w9i w9iVar = n5iVar.g;
        ehi b = mdiVar.b(w9iVar);
        if (w9iVar.j == 1) {
            sgi m = tgi.m(b.d());
            m.c();
            tgi.r((tgi) m.b, 17);
            b.e((tgi) m.a());
        }
        n5iVar.a.a((ghi) b.a(), 221);
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        pxe pxeVar = (pxe) this.b;
        ocb ocbVar = pxeVar.I;
        if (pxeVar.a()) {
            pxeVar.H = 2;
            pm.r(ocbVar);
            pm.i3(ocbVar, 5000L);
        }
    }

    @Override
    public final void v(int i, int i2, boolean z) {
        kxe kxeVar = (kxe) this.b;
        if (kxeVar.b == 2) {
            kxeVar.n1(i, i2, true);
            return;
        }
        Runnable runnable = kxeVar.d0;
        yue yueVar = kxeVar.w;
        if (i2 == -1) {
            int i3 = kxeVar.n;
            if (i3 == 1 || i3 == 2) {
                long j = kxeVar.N;
                if (j != 0) {
                    yueVar.j = j;
                } else {
                    yueVar.j = 0L;
                }
                long j2 = kxeVar.O;
                if (j2 != 0) {
                    yueVar.k = j2;
                } else {
                    yueVar.k = 0L;
                }
                long j3 = kxeVar.P;
                if (j3 != 0) {
                    yueVar.l = j3;
                } else {
                    yueVar.l = 0L;
                }
                long j4 = kxeVar.Q;
                if (j4 != 0) {
                    yueVar.m = j4;
                } else {
                    yueVar.m = 0L;
                }
                yueVar.n = kxeVar.T;
                if (i3 == 2) {
                    int C0 = ave.C0(ave.ye);
                    int C02 = ave.C0(ave.ze);
                    int C03 = ave.C0(ave.Ae);
                    int C04 = ave.C0(ave.Be);
                    int i4 = (int) yueVar.k;
                    int i5 = (int) yueVar.l;
                    int i6 = (int) yueVar.m;
                    int i7 = (int) yueVar.j;
                    q qVar = kxeVar.a0;
                    if (i6 != 0) {
                        C04 = i6;
                    }
                    qVar.e(C04, 3);
                    q qVar2 = kxeVar.a0;
                    if (i5 != 0) {
                        C03 = i5;
                    }
                    qVar2.e(C03, 2);
                    q qVar3 = kxeVar.a0;
                    if (i4 != 0) {
                        C02 = i4;
                    }
                    qVar3.e(C02, 1);
                    q qVar4 = kxeVar.a0;
                    if (i7 != 0) {
                        C0 = i7;
                    }
                    qVar4.e(C0, 0);
                }
            }
            int i8 = kxeVar.n;
            if (i8 == 1 || i8 == 3) {
                int i9 = kxeVar.I;
                if (i9 != 0) {
                    yueVar.e = i9;
                } else {
                    yueVar.e = 0;
                }
                int i10 = kxeVar.J;
                if (i10 != 0) {
                    yueVar.f = i10;
                } else {
                    yueVar.f = 0;
                }
                int i11 = kxeVar.K;
                if (i11 != 0) {
                    yueVar.g = i11;
                } else {
                    yueVar.g = 0;
                }
                int i12 = kxeVar.L;
                if (i12 != 0) {
                    yueVar.h = i12;
                } else {
                    yueVar.h = 0;
                    i12 = 0;
                }
                if (i8 == 3) {
                    kxeVar.a0.e(i12, 3);
                    kxeVar.a0.e(yueVar.g, 2);
                    kxeVar.a0.e(yueVar.f, 1);
                    q qVar5 = kxeVar.a0;
                    int i13 = yueVar.e;
                    if (i13 == 0) {
                        i13 = yueVar.c;
                    }
                    qVar5.e(i13, 0);
                }
            }
            ave.s1(false, false);
            kxeVar.z0.n1();
            return;
        }
        int i14 = kxeVar.c0;
        if (i14 != -1 && i14 != i2) {
            runnable.run();
        }
        kxeVar.b0 = i;
        kxeVar.c0 = i2;
        if (z) {
            runnable.run();
        } else if (!kxeVar.e0) {
            kxeVar.e0 = true;
            kxeVar.fragmentView.postDelayed(runnable, 16L);
        }
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final void x(tca tcaVar, int i) {
        n5i.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5iVar.c();
        z6i.h(n5iVar.g);
        n5iVar.a.a(n5iVar.c.a(n5iVar.g, i), 225);
        n5i.b(n5iVar);
        n5iVar.e.removeCallbacks(n5iVar.d);
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final void y(tca tcaVar) {
        ((n5i) this.b).h = (oe1) tcaVar;
    }

    @Override
    public final void y0(defpackage.tca r10, java.lang.String r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ina.y0(tca, java.lang.String):void");
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final long z() {
        return ((vk7) this.b).i0;
    }

    @Override
    public final void z0(tca tcaVar, String str) {
        n5i.j.b("onSessionStarted with sessionId = %s", str);
        n5i n5iVar = (n5i) this.b;
        n5iVar.h = (oe1) tcaVar;
        n5iVar.c();
        w9i w9iVar = n5iVar.g;
        w9iVar.f = str;
        n5iVar.a.a((ghi) n5iVar.c.b(w9iVar).a(), 222);
        n5i.b(n5iVar);
        n5iVar.e();
    }

    @Override
    public final void z1() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((hm2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J1(hc2 hc2Var) {
    }

    @Override
    public final void K1(hc2 hc2Var) {
    }

    @Override
    public final void N(hc2 hc2Var) {
    }

    @Override
    public final void N0(hc2 hc2Var) {
    }

    @Override
    public final void P(hc2 hc2Var) {
    }

    @Override
    public final void P1(hc2 hc2Var) {
    }

    @Override
    public final void S(z77 z77Var) {
    }

    @Override
    public final void U0(hc2 hc2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(hc2 hc2Var) {
    }

    @Override
    public final void Y0(hc2 hc2Var) {
    }

    @Override
    public final void Z0(hc2 hc2Var) {
    }

    @Override
    public final void a0(int i) {
    }

    @Override
    public final void a2(hc2 hc2Var) {
    }

    @Override
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k(Bundle bundle) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void M1(String str, String str2) {
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override
    public final void A0(gt2 gt2Var, op opVar, boolean z) {
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void X1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(hc2 hc2Var, float f, float f2) {
    }

    public ina(fd4 fd4Var, String[] strArr) {
        this.a = (byte) 22;
        this.b = strArr;
    }

    public ina(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ina(View view) {
        this.a = (byte) 2;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? g88Var = new g88(view, (byte) 28);
            g88Var.c = view;
            this.b = g88Var;
            return;
        }
        this.b = new g88(view, (byte) 28);
    }

    public ina(byte b) {
        this.a = b;
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
    }
}
