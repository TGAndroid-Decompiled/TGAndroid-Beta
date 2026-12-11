package defpackage;

import android.graphics.SurfaceTexture;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.StickersActivity;
public final class q79 implements cpc, h6a, ak, um9, on9, vla, ty7, rnc, efa, cqa, q83, ssa, umb, k6a, arc, WebMessageListenerBoundaryInterface, mh9 {
    public final byte a;
    public Object b;

    public q79(View view) {
        this.a = (byte) 15;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? uj9Var = new uj9(view, (byte) 9);
            uj9Var.c = view;
            this.b = uj9Var;
            return;
        }
        this.b = new uj9(view, (byte) 9);
    }

    @Override
    public final void B() {
        ((uz5) this.b).k();
    }

    @Override
    public final boolean C() {
        switch (this.a) {
            case 8:
                if (am.F3()) {
                    ((uy9) this.b).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                ((StickersActivity) this.b).f0();
                return true;
        }
    }

    @Override
    public final long D(long j, long j2) {
        return 0L;
    }

    @Override
    public final c8 E(String str) {
        c8 g = ((uz5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final lub E0() {
        rq9 rq9Var = ((tq9) this.b).H;
        if (rq9Var != null) {
            return ((yp9) rq9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final int F() {
        kf9 kf9Var = (kf9) this.b;
        return kf9Var.m - kf9Var.D();
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        switch (this.a) {
            case 9:
                xv5 I0 = am.I0(kbdVar, false);
                a2a a2aVar = (a2a) this.b;
                a2aVar.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                a2aVar.s.requestLayout();
                return kbd.b;
            default:
                t1c t1cVar = (t1c) this.b;
                xv5 g = kbdVar.a.g(519);
                t1cVar.n = g;
                t1cVar.c.setPadding(g.a, g.b, g.c, g.d);
                t1cVar.b.requestLayout();
                return kbd.b;
        }
    }

    @Override
    public final void H() {
        ifa ifaVar = (ifa) this.b;
        HashMap hashMap = ifaVar.n;
        ifaVar.getNotificationCenter().k(ru7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final void I(Editable editable) {
        ((ct9) this.b).g();
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final void K(Location location) {
        ifa ifaVar = (ifa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = am.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = am.c0(location.getLongitude());
        HashMap hashMap = ifaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            ca7 ca7Var = (ca7) entry.getValue();
            ifaVar.q0(gfa.d(tL_messageMediaGeo, ca7.B0(ca7Var.k), ca7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void L(ArrayList arrayList) {
        uqc uqcVar = ((crc) this.b).M;
        if (uqcVar == null) {
            return;
        }
        uqcVar.a(arrayList);
    }

    @Override
    public final void L0(CharSequence charSequence) {
        rq9 rq9Var = ((tq9) this.b).H;
        if (rq9Var != null) {
            yp9 yp9Var = (yp9) rq9Var;
            if (charSequence != null && charSequence.length() > 0) {
                yp9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(pn9 pn9Var) {
        wl0 wl0Var;
        ct9 ct9Var = (ct9) this.b;
        at9 at9Var = ct9Var.s;
        if (at9Var != null && (wl0Var = ct9Var.a) != null) {
            cq9 cq9Var = ((ip9) at9Var).a;
            ArrayList arrayList = cq9Var.u3;
            long j = wl0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((wl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    oo9 oo9Var = cq9Var.S3;
                    if (oo9Var != null) {
                        oo9Var.d();
                    }
                    wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = wl0Var.k;
                    ArrayList arrayList3 = wl0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        ah4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, wl0Var2);
                    cq9Var.A4();
                    cq9Var.h3.O(false);
                    oo9 oo9Var2 = cq9Var.S3;
                    if (oo9Var2 != null) {
                        oo9Var2.h();
                    }
                    cq9Var.post(new vo9(cq9Var, wl0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final kub M0() {
        return (tq9) this.b;
    }

    @Override
    public final View N(int i) {
        return ((kf9) this.b).q(i);
    }

    @Override
    public final boolean O(boolean z) {
        return false;
    }

    @Override
    public final long P() {
        return 0L;
    }

    @Override
    public final int Q(View view) {
        return kf9.x(view) + ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final long S(long j) {
        return 1L;
    }

    @Override
    public final c8 T(int i, Runnable runnable, String str, boolean z, boolean z2) {
        uz5 uz5Var = (uz5) this.b;
        int A = uz5Var.A();
        uz5Var.b(i, str, new jx6(runnable, z2, uz5Var, (byte) 23), z);
        View z3 = uz5Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override
    public final long U(long j, long j2) {
        return 1L;
    }

    public final void V() {
        hi9 hi9Var = ((ji9) this.b).d;
        if (hi9Var != null) {
            gi9 gi9Var = hi9Var.s;
            if (gi9Var != null) {
                hi9Var.cancelRunnable(gi9Var);
                hi9Var.s = null;
            }
            gi9 gi9Var2 = new gi9(hi9Var, (byte) 2);
            hi9Var.s = gi9Var2;
            hi9Var.postRunnable(gi9Var2, 1L);
        }
    }

    @Override
    public final wl0 V0() {
        return ((tq9) this.b).a;
    }

    public final aja X(JSONObject jSONObject) {
        rja pl2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            pl2Var = new cjf((byte) 17);
        } else {
            pl2Var = new pl2((byte) 26);
        }
        return pl2Var.z0((wcf) this.b, jSONObject);
    }

    public final void Y(zf9 zf9Var, k89 k89Var, k89 k89Var2) {
        int i;
        int i2;
        boolean z;
        zf9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(zf9Var);
        recyclerView.h(zf9Var);
        zf9Var.q(false);
        iua iuaVar = (iua) recyclerView.d0;
        iuaVar.getClass();
        int i4 = k89Var.b;
        int i5 = k89Var.c;
        View view = zf9Var.a;
        if (k89Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = k89Var2.b;
            i = k89Var2.c;
            i2 = i6;
        }
        if (!zf9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = iuaVar.r(zf9Var, k89Var, i4, i5, i2, i);
        } else {
            int i7 = zf9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            zf9Var.i = (zf9Var.h - i8) + (i8 * 1000);
            iuaVar.s(zf9Var, k89Var);
            z = true;
        }
        if (z) {
            recyclerView.p0();
        }
    }

    public final void Z(zf9 zf9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        kf9 kf9Var = recyclerView.y;
        View view = zf9Var.a;
        mj2 mj2Var = recyclerView.b;
        x27 x27Var = kf9Var.a;
        tf8 tf8Var = (tf8) x27Var.b;
        int indexOfChild = ((RecyclerView) tf8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((xi2) x27Var.c).z(indexOfChild)) {
                x27Var.A0(view);
            }
            tf8Var.X(indexOfChild);
        }
        mj2Var.h(view);
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        crc crcVar = (crc) this.b;
        View[] viewArr = crcVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                crcVar.E();
                crcVar.h.put(crcVar.f[1], viewArr[1]);
                crcVar.removeView(viewArr[1]);
                crcVar.D(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            crcVar.y(crcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (crcVar.E) {
            crcVar.D(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            crcVar.D(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            crcVar.D(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            crcVar.D(view3, view3.getMeasuredWidth() * f);
        }
        crcVar.v(false);
    }

    @Override
    public final boolean a1() {
        rq9 rq9Var = ((tq9) this.b).H;
        if (rq9Var != null && ((yp9) rq9Var).a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 26:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                pgd pgdVar = (pgd) ((xgd) obj).k();
                Parcel c = pgdVar.c();
                tfd.b(c, (rsb) this.b);
                try {
                    pgdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 27:
                ehd ehdVar = new ehd((TaskCompletionSource) obj2);
                aid aidVar = (aid) ((ghd) obj).k();
                String str = ((fhd) this.b).l;
                Parcel e = aidVar.e();
                int i = lhd.a;
                e.writeStrongBinder(ehdVar);
                e.writeString(str);
                aidVar.f(e, 2);
                return;
            case 28:
                cz5 cz5Var = (cz5) this.b;
                kjd kjdVar = (kjd) obj;
                kjdVar.getClass();
                bjd bjdVar = new bjd((TaskCompletionSource) obj2, (byte) 1);
                try {
                    jqf jqfVar = (jqf) kjdVar.k();
                    Bundle B = kjdVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = qud.a;
                    obtain.writeInt(1);
                    cz5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(bjdVar);
                    jqfVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    z8f.a(Status.h, Boolean.FALSE, bjdVar.c);
                    return;
                }
            default:
                zuf zufVar = (zuf) obj;
                nkd nkdVar = (nkd) zufVar.k();
                ksd ksdVar = ((rsd) this.b).l;
                Parcel R = nkdVar.R();
                ztd.d(R, ksdVar);
                nkdVar.W(R, 18);
                nkd nkdVar2 = (nkd) zufVar.k();
                nkdVar2.W(nkdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override
    public final boolean b() {
        crc crcVar = (crc) this.b;
        if (!crcVar.y && !crcVar.I) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        crc crcVar = (crc) this.b;
        crcVar.E = z;
        crcVar.d = i;
        crcVar.J(1);
        crcVar.x(i, z);
        View[] viewArr = crcVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                crcVar.D(view2, i2);
            } else {
                crcVar.D(view2, -i2);
            }
        }
    }

    @Override
    public final void d(pn9 pn9Var) {
        switch (this.a) {
            case 6:
                rq9 rq9Var = ((tq9) this.b).H;
                if (rq9Var != null) {
                    cq9 cq9Var = ((yp9) rq9Var).a;
                    cq9Var.p4(pn9Var);
                    cq9Var.q3.j(pn9Var, true);
                    return;
                }
                return;
            default:
                at9 at9Var = ((ct9) this.b).s;
                if (at9Var != null) {
                    cq9 cq9Var2 = ((ip9) at9Var).a;
                    cq9Var2.p4(pn9Var);
                    cq9Var2.q3.j(pn9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final long e(long j) {
        return 0L;
    }

    @Override
    public final void f(float f) {
        lm9 lm9Var = (lm9) this.b;
        ca7 ca7Var = lm9Var.Q;
        if (ca7Var == null) {
            return;
        }
        ca7Var.b0 = f;
        MediaController.y().g0(lm9Var.Q, f);
    }

    @Override
    public final void f2() {
        rq9 rq9Var = ((tq9) this.b).H;
        if (rq9Var != null) {
            ((yp9) rq9Var).a.d4();
        }
    }

    @Override
    public final void g(float f) {
        ca7 ca7Var = ((lm9) this.b).Q;
        if (ca7Var == null) {
            return;
        }
        ca7Var.b0 = f;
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
        return 0;
    }

    @Override
    public final void h1(int i, int i2) {
        oo9 oo9Var;
        rq9 rq9Var = ((tq9) this.b).H;
        if (rq9Var != null && (oo9Var = ((yp9) rq9Var).a.S3) != null) {
            oo9Var.f(i, i2);
        }
    }

    @Override
    public final void i() {
        ((crc) this.b).o();
    }

    @Override
    public final float k0() {
        int h;
        switch (this.a) {
            case 16:
                h = oh0.h(((t7b) this.b).c0);
                break;
            default:
                h = oh0.h(((cqb) this.b).c0);
                break;
        }
        return j10.d(9.66f, h, 0);
    }

    @Override
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override
    public final void m(boolean z, float f) {
        zyb zybVar = (zyb) this.b;
        zybVar.n1 = f;
        zybVar.q1();
    }

    @Override
    public final void n(pn9 pn9Var, int i, int i2) {
        at9 at9Var;
        lub textSelectionHelper;
        ct9 ct9Var = (ct9) this.b;
        if (!ct9Var.x && i != i2 && (at9Var = ct9Var.s) != null && (textSelectionHelper = ((ip9) at9Var).a.getTextSelectionHelper()) != null) {
            pn9Var.post(new q01(this, pn9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final int n0() {
        switch (this.a) {
            case 16:
                return ((t7b) this.b).d0;
            default:
                return ((cqb) this.b).d0;
        }
    }

    @Override
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q79.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onRenderedFirstFrame() {
        am.f3(new mw9(this, (byte) 15));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        z5a z5aVar = (z5a) this.b;
        if (i == 4) {
            z5aVar.dismiss();
            return;
        }
        am.r(z5aVar.a0);
        am.g3(z5aVar.a0, 16L);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void p() {
        tq9 tq9Var = (tq9) this.b;
        rq9 rq9Var = tq9Var.H;
        if (rq9Var != null) {
            ((yp9) rq9Var).a.a4(tq9Var.a);
        }
    }

    @Override
    public final int q(View view) {
        return kf9.w(view) - ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final la9 r(long j) {
        return (la9) this.b;
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        ko9 ko9Var = (ko9) this.b;
        ko9Var.x0(i, i2, z);
        dc7 dc7Var = ko9Var.P0;
        if (dc7Var != null) {
            dc7Var.g();
            ko9Var.P0 = null;
        }
    }

    @Override
    public final boolean t(int i) {
        uqc uqcVar = ((crc) this.b).M;
        if (uqcVar == null) {
            return false;
        }
        return uqcVar.c(i);
    }

    @Override
    public final void t1() {
        rq9 rq9Var = ((tq9) this.b).H;
        if (rq9Var != null) {
            cq9 cq9Var = ((yp9) rq9Var).a;
            oo9 oo9Var = cq9Var.S3;
            if (oo9Var != null) {
                oo9Var.g();
            }
            cq9Var.q3.onContentChanged();
        }
    }

    @Override
    public final int u() {
        return ((kf9) this.b).C();
    }

    @Override
    public final void v(boolean z) {
        switch (this.a) {
            case 16:
                t7b t7bVar = (t7b) this.b;
                on0 on0Var = t7bVar.Z;
                if (on0Var != null) {
                    on0Var.a(z, true);
                }
                o65 o65Var = t7bVar.s;
                if (o65Var != null) {
                    o65Var.invalidate();
                    return;
                }
                return;
            default:
                cqb cqbVar = (cqb) this.b;
                on0 on0Var2 = cqbVar.Z;
                if (on0Var2 != null) {
                    on0Var2.a(z, true);
                }
                o65 o65Var2 = cqbVar.s;
                if (o65Var2 != null) {
                    o65Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean x(pn9 pn9Var) {
        return false;
    }

    @Override
    public final void y() {
        switch (this.a) {
            case 8:
                return;
            default:
                ((StickersActivity) this.b).f0();
                return;
        }
    }

    @Override
    public final boolean z(pn9 pn9Var) {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    private final void W() {
    }

    @Override
    public final void A() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void G(CharSequence charSequence) {
    }

    @Override
    public final void onSeekFinished(nk nkVar) {
    }

    @Override
    public final void onSeekStarted(nk nkVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public q79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public q79(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                return;
            default:
                this.b = new rrf((byte) 17);
                return;
        }
    }

    @Override
    public final long j(long j, long j2) {
        return j2;
    }

    @Override
    public final void k(int i, int i2) {
    }

    @Override
    public final void onError(tnc tncVar, Exception exc) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
