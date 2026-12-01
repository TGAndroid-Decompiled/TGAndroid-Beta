package defpackage;

import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.StickersActivity;
public final class ic9 implements xlc, k3a, gj, bk9, vk9, yia, uv7, mkc, jca, dna, p73, tpa, njb, n3a, vnc, WebMessageListenerBoundaryInterface, le9, zea, r9 {
    public final byte a;
    public Object b;

    public ic9(View view) {
        this.a = (byte) 13;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? wm8Var = new wm8(view, (byte) 16);
            wm8Var.c = view;
            this.b = wm8Var;
            return;
        }
        this.b = new wm8(view, (byte) 16);
    }

    @Override
    public final d79 A(long j) {
        return (d79) this.b;
    }

    @Override
    public final boolean B(int i) {
        pnc pncVar = ((xnc) this.b).M;
        if (pncVar == null) {
            return false;
        }
        return pncVar.c(i);
    }

    @Override
    public final void C(sda sdaVar) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final int D() {
        return ((jc9) this.b).C();
    }

    @Override
    public final void E(sda sdaVar, boolean z) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final void E1() {
        wn9 wn9Var = ((yn9) this.b).H;
        if (wn9Var != null) {
            hn9 hn9Var = ((dn9) wn9Var).a;
            ul9 ul9Var = hn9Var.R3;
            if (ul9Var != null) {
                ul9Var.g();
            }
            hn9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void F(sda sdaVar, int i) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final boolean G() {
        switch (this.a) {
            case 6:
                if (gl.D3()) {
                    ((xv9) this.b).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                ((StickersActivity) this.b).d0();
                return true;
        }
    }

    @Override
    public final boolean H(wk9 wk9Var) {
        return false;
    }

    @Override
    public final erb H0() {
        wn9 wn9Var = ((yn9) this.b).H;
        if (wn9Var != null) {
            return ((dn9) wn9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final void J() {
        ((ix5) this.b).k();
    }

    @Override
    public final long K(long j, long j2) {
        return 0L;
    }

    @Override
    public final void L(sda sdaVar, int i) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final a8 M(String str) {
        a8 g = ((ix5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final int N() {
        jc9 jc9Var = (jc9) this.b;
        return jc9Var.m - jc9Var.D();
    }

    @Override
    public final void O(ArrayList arrayList) {
        pnc pncVar = ((xnc) this.b).M;
        if (pncVar == null) {
            return;
        }
        pncVar.a(arrayList);
    }

    @Override
    public final void O0(CharSequence charSequence) {
        wn9 wn9Var = ((yn9) this.b).H;
        if (wn9Var != null) {
            dn9 dn9Var = (dn9) wn9Var;
            if (charSequence != null && charSequence.length() > 0) {
                dn9Var.a.A4(charSequence.toString());
            }
        }
    }

    @Override
    public final void Q(sda sdaVar, String str) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final void R() {
        nca ncaVar = (nca) this.b;
        HashMap hashMap = ncaVar.n;
        ncaVar.getNotificationCenter().k(nr7.R0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final void S(sda sdaVar, String str) {
        ow6 ow6Var;
        ae1 ae1Var = (ae1) sdaVar;
        ph6 ph6Var = iod.i;
        iod iodVar = (iod) this.b;
        ph6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(iodVar.e));
        if (iodVar.a.E && iodVar.e == 2) {
            if (iodVar.h == null) {
                ph6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                oe9 a = iodVar.a();
                if (a == null) {
                    ph6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    ph6Var.b("resume SessionState to current session", new Object[0]);
                    efa efaVar = iodVar.h;
                    if (efaVar != null && (ow6Var = efaVar.a) != null) {
                        oe9.k.b("resume SessionState", new Object[0]);
                        w1f.e("Must be called from the main thread.");
                        if (!a.w()) {
                            oe9.t();
                        } else {
                            oe9.x(new zjd(a, ow6Var, (byte) 1));
                        }
                    }
                }
            }
        }
        iodVar.c();
    }

    @Override
    public final void T(Editable editable) {
        ((hq9) this.b).g();
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final void V(Location location) {
        nca ncaVar = (nca) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = gl.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = gl.c0(location.getLongitude());
        HashMap hashMap = ncaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            a87 a87Var = (a87) entry.getValue();
            ncaVar.q0(lca.d(tL_messageMediaGeo, a87.B0(a87Var.k), a87Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void W(wk9 wk9Var) {
        xk0 xk0Var;
        hq9 hq9Var = (hq9) this.b;
        fq9 fq9Var = hq9Var.s;
        if (fq9Var != null && (xk0Var = hq9Var.a) != null) {
            hn9 hn9Var = ((om9) fq9Var).a;
            ArrayList arrayList = hn9Var.t3;
            long j = xk0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((xk0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    ul9 ul9Var = hn9Var.R3;
                    if (ul9Var != null) {
                        ul9Var.d();
                    }
                    xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = xk0Var.k;
                    ArrayList arrayList3 = xk0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        of4.w(1, arrayList3);
                    }
                    arrayList.add(i + 1, xk0Var2);
                    hn9Var.z4();
                    hn9Var.g3.O(false);
                    ul9 ul9Var2 = hn9Var.R3;
                    if (ul9Var2 != null) {
                        ul9Var2.h();
                    }
                    hn9Var.post(new bm9(hn9Var, xk0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final View X(int i) {
        return ((jc9) this.b).q(i);
    }

    @Override
    public final boolean Y(boolean z) {
        return false;
    }

    @Override
    public final drb Y0() {
        return (yn9) this.b;
    }

    @Override
    public final long Z() {
        return 0L;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        xnc xncVar = (xnc) this.b;
        View[] viewArr = xncVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                xncVar.G();
                xncVar.h.put(xncVar.f[1], viewArr[1]);
                xncVar.removeView(viewArr[1]);
                xncVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            xncVar.A(xncVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (xncVar.E) {
            xncVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            xncVar.F(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            xncVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            xncVar.F(view3, view3.getMeasuredWidth() * f);
        }
        xncVar.x(false);
    }

    @Override
    public final int a0(View view) {
        return jc9.x(view) + ((ViewGroup.MarginLayoutParams) ((kc9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 24:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                jdd jddVar = (jdd) ((rdd) obj).k();
                Parcel c = jddVar.c();
                ncd.b(c, (lpb) this.b);
                try {
                    jddVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 25:
                ydd yddVar = new ydd((TaskCompletionSource) obj2);
                ued uedVar = (ued) ((aed) obj).k();
                String str = ((zdd) this.b).l;
                Parcel e = uedVar.e();
                int i = fed.a;
                e.writeStrongBinder(yddVar);
                e.writeString(str);
                uedVar.f(e, 2);
                return;
            case 26:
                rw5 rw5Var = (rw5) this.b;
                fgd fgdVar = (fgd) obj;
                fgdVar.getClass();
                wfd wfdVar = new wfd((TaskCompletionSource) obj2, (byte) 1);
                try {
                    dnf dnfVar = (dnf) fgdVar.k();
                    Bundle B = fgdVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = jrd.a;
                    obtain.writeInt(1);
                    rw5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(wfdVar);
                    dnfVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    q5f.a(Status.h, Boolean.FALSE, wfdVar.c);
                    return;
                }
            default:
                srf srfVar = (srf) obj;
                ihd ihdVar = (ihd) srfVar.k();
                dpd dpdVar = ((kpd) this.b).l;
                Parcel R = ihdVar.R();
                sqd.d(R, dpdVar);
                ihdVar.W(R, 18);
                ihd ihdVar2 = (ihd) srfVar.k();
                ihdVar2.W(ihdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override
    public final boolean b() {
        xnc xncVar = (xnc) this.b;
        if (!xncVar.y && !xncVar.I) {
            return true;
        }
        return false;
    }

    @Override
    public final long b0(long j) {
        return 1L;
    }

    @Override
    public final void c(int i, boolean z) {
        xnc xncVar = (xnc) this.b;
        xncVar.E = z;
        xncVar.d = i;
        xncVar.K(1);
        xncVar.z(i, z);
        View[] viewArr = xncVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                xncVar.F(view2, i2);
            } else {
                xncVar.F(view2, -i2);
            }
        }
    }

    @Override
    public final float c0() {
        int h;
        switch (this.a) {
            case 14:
                h = pg0.h(((l4b) this.b).c0);
                break;
            default:
                h = pg0.h(((vmb) this.b).c0);
                break;
        }
        return m00.d(9.66f, h, 0);
    }

    @Override
    public final void d() {
        ((xnc) this.b).p();
    }

    @Override
    public final xk0 d1() {
        return ((yn9) this.b).a;
    }

    @Override
    public final void e(wk9 wk9Var) {
        switch (this.a) {
            case 4:
                wn9 wn9Var = ((yn9) this.b).H;
                if (wn9Var != null) {
                    hn9 hn9Var = ((dn9) wn9Var).a;
                    hn9Var.o4(wk9Var);
                    hn9Var.p3.g(wk9Var, true);
                    return;
                }
                return;
            default:
                fq9 fq9Var = ((hq9) this.b).s;
                if (fq9Var != null) {
                    hn9 hn9Var2 = ((om9) fq9Var).a;
                    hn9Var2.o4(wk9Var);
                    hn9Var2.p3.g(wk9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final a8 e0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        ix5 ix5Var = (ix5) this.b;
        int A = ix5Var.A();
        ix5Var.b(i, str, new zu6(runnable, z2, ix5Var, (byte) 22), z);
        View z3 = ix5Var.z(A);
        if (z3 instanceof a8) {
            return (a8) z3;
        }
        return null;
    }

    @Override
    public final long f(long j) {
        return 0L;
    }

    public final void f0() {
        gf9 gf9Var = ((if9) this.b).d;
        if (gf9Var != null) {
            ff9 ff9Var = gf9Var.s;
            if (ff9Var != null) {
                gf9Var.cancelRunnable(ff9Var);
                gf9Var.s = null;
            }
            ff9 ff9Var2 = new ff9(gf9Var, (byte) 2);
            gf9Var.s = ff9Var2;
            gf9Var.postRunnable(ff9Var2, 1L);
        }
    }

    @Override
    public final void g(float f) {
        sj9 sj9Var = (sj9) this.b;
        a87 a87Var = sj9Var.Q;
        if (a87Var == null) {
            return;
        }
        a87Var.b0 = f;
        MediaController.z().k0(sj9Var.Q, f);
    }

    @Override
    public final long g0(long j, long j2) {
        return 1L;
    }

    @Override
    public final boolean g1() {
        wn9 wn9Var = ((yn9) this.b).H;
        if (wn9Var != null && ((dn9) wn9Var).a.b5()) {
            return true;
        }
        return false;
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int h0() {
        switch (this.a) {
            case 14:
                return ((l4b) this.b).d0;
            default:
                return ((vmb) this.b).d0;
        }
    }

    @Override
    public final void i(float f) {
        a87 a87Var = ((sj9) this.b).Q;
        if (a87Var == null) {
            return;
        }
        a87Var.b0 = f;
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final void j2() {
        wn9 wn9Var = ((yn9) this.b).H;
        if (wn9Var != null) {
            ((dn9) wn9Var).a.c4();
        }
    }

    @Override
    public final void k(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = grd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.N;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            grd.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public final ega k0(JSONObject jSONObject) {
        vga tk2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            tk2Var = new wff((byte) 17);
        } else {
            tk2Var = new tk2((byte) 26);
        }
        return tk2Var.q0((q9f) this.b, jSONObject);
    }

    @Override
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override
    public final void n(boolean z, float f) {
        svb svbVar = (svb) this.b;
        svbVar.n1 = f;
        svbVar.o1();
    }

    @Override
    public final void o(sda sdaVar, int i) {
        ae1 ae1Var = (ae1) sdaVar;
        ph6 ph6Var = iod.i;
        ph6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        iod iodVar = (iod) this.b;
        byte b = iodVar.e;
        if (b == 0) {
            ph6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (iodVar.h == null) {
            ph6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            ph6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), iodVar.h);
            Iterator it = new HashSet(iodVar.b).iterator();
            while (it.hasNext()) {
                hxe hxeVar = (hxe) it.next();
                byte b2 = iodVar.e;
                switch (hxeVar.a) {
                    case 0:
                        n2f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        n2f n2fVar = (n2f) hxeVar.b;
                        n2fVar.c();
                        eef b3 = n2fVar.c.b(n2fVar.g);
                        tdf m = udf.m(b3.d());
                        m.c();
                        udf.v((udf) m.b, b2);
                        b3.e((udf) m.a());
                        n2fVar.a.a((gef) b3.a(), 231);
                        n2fVar.i = false;
                        n2fVar.g = null;
                        break;
                }
            }
        }
        if (iodVar.e == 2) {
            return;
        }
        iodVar.c();
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic9.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onRenderedFirstFrame() {
        gl.d3(new w0a(this, (byte) 5));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        e3a e3aVar = (e3a) this.b;
        if (i == 4) {
            e3aVar.dismiss();
            return;
        }
        gl.r(e3aVar.a0);
        gl.e3(e3aVar.a0, 16L);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void p() {
        yn9 yn9Var = (yn9) this.b;
        wn9 wn9Var = yn9Var.H;
        if (wn9Var != null) {
            ((dn9) wn9Var).a.Z3(yn9Var.a);
        }
    }

    @Override
    public final void q(sda sdaVar) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        switch (this.a) {
            case 7:
                lt5 I0 = gl.I0(e8dVar, false);
                fz9 fz9Var = (fz9) this.b;
                fz9Var.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                fz9Var.s.requestLayout();
                return e8d.b;
            default:
                oyb oybVar = (oyb) this.b;
                lt5 g = e8dVar.a.g(519);
                oybVar.n = g;
                oybVar.c.setPadding(g.a, g.b, g.c, g.d);
                oybVar.b.requestLayout();
                return e8d.b;
        }
    }

    @Override
    public final void r(sda sdaVar, int i) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final void r1(int i, int i2) {
        ul9 ul9Var;
        wn9 wn9Var = ((yn9) this.b).H;
        if (wn9Var != null && (ul9Var = ((dn9) wn9Var).a.R3) != null) {
            ul9Var.f(i, i2);
        }
    }

    @Override
    public final void s(boolean z) {
        switch (this.a) {
            case 14:
                l4b l4bVar = (l4b) this.b;
                qm0 qm0Var = l4bVar.Z;
                if (qm0Var != null) {
                    qm0Var.a(z, true);
                }
                b45 b45Var = l4bVar.s;
                if (b45Var != null) {
                    b45Var.invalidate();
                    return;
                }
                return;
            default:
                vmb vmbVar = (vmb) this.b;
                qm0 qm0Var2 = vmbVar.Z;
                if (qm0Var2 != null) {
                    qm0Var2.a(z, true);
                }
                b45 b45Var2 = vmbVar.s;
                if (b45Var2 != null) {
                    b45Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final int t(View view) {
        return jc9.w(view) - ((ViewGroup.MarginLayoutParams) ((kc9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final void u(wk9 wk9Var, int i, int i2) {
        fq9 fq9Var;
        erb textSelectionHelper;
        hq9 hq9Var = (hq9) this.b;
        if (!hq9Var.x && i != i2 && (fq9Var = hq9Var.s) != null && (textSelectionHelper = ((om9) fq9Var).a.getTextSelectionHelper()) != null) {
            wk9Var.post(new tz0(this, wk9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final long v(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final void w() {
        switch (this.a) {
            case 6:
                return;
            default:
                ((StickersActivity) this.b).d0();
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ql9 ql9Var = (ql9) this.b;
        ql9Var.v0(i, i2, z);
        aa7 aa7Var = ql9Var.P0;
        if (aa7Var != null) {
            aa7Var.g();
            ql9Var.P0 = null;
        }
    }

    @Override
    public final boolean z(wk9 wk9Var) {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    private final void i0() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void d0() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void P(CharSequence charSequence) {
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

    public ic9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ic9(byte b) {
        this.a = b;
        switch (b) {
            case 20:
                return;
            default:
                this.b = new lof((byte) 17);
                return;
        }
    }

    @Override
    public final long j(long j, long j2) {
        return j2;
    }

    @Override
    public final void m(int i, int i2) {
    }

    @Override
    public final void onError(okc okcVar, Exception exc) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
