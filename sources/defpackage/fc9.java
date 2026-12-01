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
public final class fc9 implements ulc, h3a, gj, yj9, sk9, via, rv7, jkc, gca, ana, p73, qpa, kjb, k3a, snc, WebMessageListenerBoundaryInterface, ie9, wea, r9 {
    public final byte a;
    public Object b;

    public fc9(View view) {
        this.a = (byte) 13;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? tm8Var = new tm8(view, (byte) 16);
            tm8Var.c = view;
            this.b = tm8Var;
            return;
        }
        this.b = new tm8(view, (byte) 16);
    }

    @Override
    public final a79 A(long j) {
        return (a79) this.b;
    }

    @Override
    public final boolean B(int i) {
        mnc mncVar = ((unc) this.b).M;
        if (mncVar == null) {
            return false;
        }
        return mncVar.c(i);
    }

    @Override
    public final void C(pda pdaVar) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final int D() {
        return ((gc9) this.b).C();
    }

    @Override
    public final void E(pda pdaVar, boolean z) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final void E1() {
        tn9 tn9Var = ((vn9) this.b).H;
        if (tn9Var != null) {
            en9 en9Var = ((an9) tn9Var).a;
            rl9 rl9Var = en9Var.R3;
            if (rl9Var != null) {
                rl9Var.g();
            }
            en9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void F(pda pdaVar, int i) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final boolean G() {
        switch (this.a) {
            case 6:
                if (gl.D3()) {
                    ((uv9) this.b).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                ((StickersActivity) this.b).d0();
                return true;
        }
    }

    @Override
    public final boolean H(tk9 tk9Var) {
        return false;
    }

    @Override
    public final brb H0() {
        tn9 tn9Var = ((vn9) this.b).H;
        if (tn9Var != null) {
            return ((an9) tn9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final void J() {
        ((hx5) this.b).k();
    }

    @Override
    public final long K(long j, long j2) {
        return 0L;
    }

    @Override
    public final void L(pda pdaVar, int i) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final a8 M(String str) {
        a8 g = ((hx5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final int N() {
        gc9 gc9Var = (gc9) this.b;
        return gc9Var.m - gc9Var.D();
    }

    @Override
    public final void O(ArrayList arrayList) {
        mnc mncVar = ((unc) this.b).M;
        if (mncVar == null) {
            return;
        }
        mncVar.a(arrayList);
    }

    @Override
    public final void O0(CharSequence charSequence) {
        tn9 tn9Var = ((vn9) this.b).H;
        if (tn9Var != null) {
            an9 an9Var = (an9) tn9Var;
            if (charSequence != null && charSequence.length() > 0) {
                an9Var.a.A4(charSequence.toString());
            }
        }
    }

    @Override
    public final void Q(pda pdaVar, String str) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final void R() {
        kca kcaVar = (kca) this.b;
        HashMap hashMap = kcaVar.n;
        kcaVar.getNotificationCenter().k(kr7.R0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final void S(pda pdaVar, String str) {
        nw6 nw6Var;
        ae1 ae1Var = (ae1) pdaVar;
        oh6 oh6Var = fod.i;
        fod fodVar = (fod) this.b;
        oh6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(fodVar.e));
        if (fodVar.a.E && fodVar.e == 2) {
            if (fodVar.h == null) {
                oh6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                le9 a = fodVar.a();
                if (a == null) {
                    oh6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    oh6Var.b("resume SessionState to current session", new Object[0]);
                    bfa bfaVar = fodVar.h;
                    if (bfaVar != null && (nw6Var = bfaVar.a) != null) {
                        le9.k.b("resume SessionState", new Object[0]);
                        t1f.e("Must be called from the main thread.");
                        if (!a.w()) {
                            le9.t();
                        } else {
                            le9.x(new wjd(a, nw6Var, (byte) 1));
                        }
                    }
                }
            }
        }
        fodVar.c();
    }

    @Override
    public final void T(Editable editable) {
        ((eq9) this.b).g();
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final void V(Location location) {
        kca kcaVar = (kca) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = gl.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = gl.c0(location.getLongitude());
        HashMap hashMap = kcaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            z77 z77Var = (z77) entry.getValue();
            kcaVar.q0(ica.d(tL_messageMediaGeo, z77.B0(z77Var.k), z77Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void W(tk9 tk9Var) {
        xk0 xk0Var;
        eq9 eq9Var = (eq9) this.b;
        cq9 cq9Var = eq9Var.s;
        if (cq9Var != null && (xk0Var = eq9Var.a) != null) {
            en9 en9Var = ((lm9) cq9Var).a;
            ArrayList arrayList = en9Var.t3;
            long j = xk0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((xk0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    rl9 rl9Var = en9Var.R3;
                    if (rl9Var != null) {
                        rl9Var.d();
                    }
                    xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = xk0Var.k;
                    ArrayList arrayList3 = xk0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        nf4.w(1, arrayList3);
                    }
                    arrayList.add(i + 1, xk0Var2);
                    en9Var.z4();
                    en9Var.g3.O(false);
                    rl9 rl9Var2 = en9Var.R3;
                    if (rl9Var2 != null) {
                        rl9Var2.h();
                    }
                    en9Var.post(new yl9(en9Var, xk0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final View X(int i) {
        return ((gc9) this.b).q(i);
    }

    @Override
    public final boolean Y(boolean z) {
        return false;
    }

    @Override
    public final arb Y0() {
        return (vn9) this.b;
    }

    @Override
    public final long Z() {
        return 0L;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        unc uncVar = (unc) this.b;
        View[] viewArr = uncVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                uncVar.G();
                uncVar.h.put(uncVar.f[1], viewArr[1]);
                uncVar.removeView(viewArr[1]);
                uncVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            uncVar.A(uncVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (uncVar.E) {
            uncVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            uncVar.F(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            uncVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            uncVar.F(view3, view3.getMeasuredWidth() * f);
        }
        uncVar.x(false);
    }

    @Override
    public final int a0(View view) {
        return gc9.x(view) + ((ViewGroup.MarginLayoutParams) ((hc9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 24:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                gdd gddVar = (gdd) ((odd) obj).k();
                Parcel c = gddVar.c();
                kcd.b(c, (ipb) this.b);
                try {
                    gddVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 25:
                vdd vddVar = new vdd((TaskCompletionSource) obj2);
                red redVar = (red) ((xdd) obj).k();
                String str = ((wdd) this.b).l;
                Parcel e = redVar.e();
                int i = ced.a;
                e.writeStrongBinder(vddVar);
                e.writeString(str);
                redVar.f(e, 2);
                return;
            case 26:
                qw5 qw5Var = (qw5) this.b;
                cgd cgdVar = (cgd) obj;
                cgdVar.getClass();
                tfd tfdVar = new tfd((TaskCompletionSource) obj2, (byte) 1);
                try {
                    anf anfVar = (anf) cgdVar.k();
                    Bundle B = cgdVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = grd.a;
                    obtain.writeInt(1);
                    qw5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(tfdVar);
                    anfVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    n5f.a(Status.h, Boolean.FALSE, tfdVar.c);
                    return;
                }
            default:
                prf prfVar = (prf) obj;
                fhd fhdVar = (fhd) prfVar.k();
                apd apdVar = ((hpd) this.b).l;
                Parcel R = fhdVar.R();
                pqd.d(R, apdVar);
                fhdVar.W(R, 18);
                fhd fhdVar2 = (fhd) prfVar.k();
                fhdVar2.W(fhdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override
    public final boolean b() {
        unc uncVar = (unc) this.b;
        if (!uncVar.y && !uncVar.I) {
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
        unc uncVar = (unc) this.b;
        uncVar.E = z;
        uncVar.d = i;
        uncVar.K(1);
        uncVar.z(i, z);
        View[] viewArr = uncVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                uncVar.F(view2, i2);
            } else {
                uncVar.F(view2, -i2);
            }
        }
    }

    @Override
    public final float c0() {
        int h;
        switch (this.a) {
            case 14:
                h = pg0.h(((i4b) this.b).c0);
                break;
            default:
                h = pg0.h(((smb) this.b).c0);
                break;
        }
        return m00.d(9.66f, h, 0);
    }

    @Override
    public final void d() {
        ((unc) this.b).p();
    }

    @Override
    public final xk0 d1() {
        return ((vn9) this.b).a;
    }

    @Override
    public final void e(tk9 tk9Var) {
        switch (this.a) {
            case 4:
                tn9 tn9Var = ((vn9) this.b).H;
                if (tn9Var != null) {
                    en9 en9Var = ((an9) tn9Var).a;
                    en9Var.o4(tk9Var);
                    en9Var.p3.g(tk9Var, true);
                    return;
                }
                return;
            default:
                cq9 cq9Var = ((eq9) this.b).s;
                if (cq9Var != null) {
                    en9 en9Var2 = ((lm9) cq9Var).a;
                    en9Var2.o4(tk9Var);
                    en9Var2.p3.g(tk9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final a8 e0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        hx5 hx5Var = (hx5) this.b;
        int A = hx5Var.A();
        hx5Var.b(i, str, new yu6(runnable, z2, hx5Var, (byte) 22), z);
        View z3 = hx5Var.z(A);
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
        df9 df9Var = ((ff9) this.b).d;
        if (df9Var != null) {
            cf9 cf9Var = df9Var.s;
            if (cf9Var != null) {
                df9Var.cancelRunnable(cf9Var);
                df9Var.s = null;
            }
            cf9 cf9Var2 = new cf9(df9Var, (byte) 2);
            df9Var.s = cf9Var2;
            df9Var.postRunnable(cf9Var2, 1L);
        }
    }

    @Override
    public final void g(float f) {
        pj9 pj9Var = (pj9) this.b;
        z77 z77Var = pj9Var.Q;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.z().k0(pj9Var.Q, f);
    }

    @Override
    public final long g0(long j, long j2) {
        return 1L;
    }

    @Override
    public final boolean g1() {
        tn9 tn9Var = ((vn9) this.b).H;
        if (tn9Var != null && ((an9) tn9Var).a.b5()) {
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
                return ((i4b) this.b).d0;
            default:
                return ((smb) this.b).d0;
        }
    }

    @Override
    public final void i(float f) {
        z77 z77Var = ((pj9) this.b).Q;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final void j2() {
        tn9 tn9Var = ((vn9) this.b).H;
        if (tn9Var != null) {
            ((an9) tn9Var).a.c4();
        }
    }

    @Override
    public final void k(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = drd.e("ProxyBillingActivityV2", intent).a;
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
            drd.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public final bga k0(JSONObject jSONObject) {
        sga tk2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            tk2Var = new tff((byte) 17);
        } else {
            tk2Var = new tk2((byte) 26);
        }
        return tk2Var.q0((n9f) this.b, jSONObject);
    }

    @Override
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override
    public final void n(boolean z, float f) {
        pvb pvbVar = (pvb) this.b;
        pvbVar.n1 = f;
        pvbVar.o1();
    }

    @Override
    public final void o(pda pdaVar, int i) {
        ae1 ae1Var = (ae1) pdaVar;
        oh6 oh6Var = fod.i;
        oh6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        fod fodVar = (fod) this.b;
        byte b = fodVar.e;
        if (b == 0) {
            oh6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (fodVar.h == null) {
            oh6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            oh6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), fodVar.h);
            Iterator it = new HashSet(fodVar.b).iterator();
            while (it.hasNext()) {
                exe exeVar = (exe) it.next();
                byte b2 = fodVar.e;
                switch (exeVar.a) {
                    case 0:
                        k2f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        k2f k2fVar = (k2f) exeVar.b;
                        k2fVar.c();
                        bef b3 = k2fVar.c.b(k2fVar.g);
                        qdf m = rdf.m(b3.d());
                        m.c();
                        rdf.v((rdf) m.b, b2);
                        b3.e((rdf) m.a());
                        k2fVar.a.a((def) b3.a(), 231);
                        k2fVar.i = false;
                        k2fVar.g = null;
                        break;
                }
            }
        }
        if (fodVar.e == 2) {
            return;
        }
        fodVar.c();
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc9.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onRenderedFirstFrame() {
        gl.d3(new j0a(this, (byte) 7));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        b3a b3aVar = (b3a) this.b;
        if (i == 4) {
            b3aVar.dismiss();
            return;
        }
        gl.r(b3aVar.a0);
        gl.e3(b3aVar.a0, 16L);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void p() {
        vn9 vn9Var = (vn9) this.b;
        tn9 tn9Var = vn9Var.H;
        if (tn9Var != null) {
            ((an9) tn9Var).a.Z3(vn9Var.a);
        }
    }

    @Override
    public final void q(pda pdaVar) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        switch (this.a) {
            case 7:
                kt5 I0 = gl.I0(b8dVar, false);
                cz9 cz9Var = (cz9) this.b;
                cz9Var.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                cz9Var.s.requestLayout();
                return b8d.b;
            default:
                lyb lybVar = (lyb) this.b;
                kt5 g = b8dVar.a.g(519);
                lybVar.n = g;
                lybVar.c.setPadding(g.a, g.b, g.c, g.d);
                lybVar.b.requestLayout();
                return b8d.b;
        }
    }

    @Override
    public final void r(pda pdaVar, int i) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final void r1(int i, int i2) {
        rl9 rl9Var;
        tn9 tn9Var = ((vn9) this.b).H;
        if (tn9Var != null && (rl9Var = ((an9) tn9Var).a.R3) != null) {
            rl9Var.f(i, i2);
        }
    }

    @Override
    public final void s(boolean z) {
        switch (this.a) {
            case 14:
                i4b i4bVar = (i4b) this.b;
                qm0 qm0Var = i4bVar.Z;
                if (qm0Var != null) {
                    qm0Var.a(z, true);
                }
                a45 a45Var = i4bVar.s;
                if (a45Var != null) {
                    a45Var.invalidate();
                    return;
                }
                return;
            default:
                smb smbVar = (smb) this.b;
                qm0 qm0Var2 = smbVar.Z;
                if (qm0Var2 != null) {
                    qm0Var2.a(z, true);
                }
                a45 a45Var2 = smbVar.s;
                if (a45Var2 != null) {
                    a45Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final int t(View view) {
        return gc9.w(view) - ((ViewGroup.MarginLayoutParams) ((hc9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final void u(tk9 tk9Var, int i, int i2) {
        cq9 cq9Var;
        brb textSelectionHelper;
        eq9 eq9Var = (eq9) this.b;
        if (!eq9Var.x && i != i2 && (cq9Var = eq9Var.s) != null && (textSelectionHelper = ((lm9) cq9Var).a.getTextSelectionHelper()) != null) {
            tk9Var.post(new tz0(this, tk9Var, i2, textSelectionHelper, i, (byte) 4));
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
        nl9 nl9Var = (nl9) this.b;
        nl9Var.v0(i, i2, z);
        z97 z97Var = nl9Var.P0;
        if (z97Var != null) {
            z97Var.g();
            nl9Var.P0 = null;
        }
    }

    @Override
    public final boolean z(tk9 tk9Var) {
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

    public fc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fc9(byte b) {
        this.a = b;
        switch (b) {
            case 20:
                return;
            default:
                this.b = new iof((byte) 17);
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
    public final void onError(lkc lkcVar, Exception exc) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
