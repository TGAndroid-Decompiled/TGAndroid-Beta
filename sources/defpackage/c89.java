package defpackage;

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.ThemeActivity;
public class c89 implements wn0, awb, ene, rga, bl, nw9, hx9, rwa, s78, ple, spa, r0b, gb3, ud8, e07, uga, pf2, h9, dpe, WebMessageListenerBoundaryInterface, cr9 {
    public final byte a;
    public Object b;

    public c89() {
        this.a = (byte) 25;
    }

    @Override
    public final void A0() {
        ((y66) this.b).k();
    }

    @Override
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override
    public final long C(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final long C0(long j, long j2) {
        return 0L;
    }

    @Override
    public final void C1() {
        j0a j0aVar = ((l0a) this.b).K;
        if (j0aVar != null) {
            uz9 uz9Var = ((qz9) j0aVar).a;
            iy9 iy9Var = uz9Var.U3;
            if (iy9Var != null) {
                iy9Var.g();
            }
            uz9Var.s3.onContentChanged();
        }
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        ey9 ey9Var = (ey9) this.b;
        ey9Var.E0(i, i2, z);
        vj7 vj7Var = ey9Var.S0;
        if (vj7Var != null) {
            vj7Var.g();
            ey9Var.S0 = null;
        }
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        t26 J0 = an.J0(w9fVar, false);
        ica icaVar = (ica) this.b;
        icaVar.w.setPadding(J0.a, J0.b, J0.c, J0.d);
        icaVar.s.requestLayout();
        return w9f.b;
    }

    @Override
    public final c8 E0(String str) {
        c8 g = ((y66) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final int E1() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.E1();
        }
        return 0;
    }

    @Override
    public final qpd F0() {
        j0a j0aVar = ((l0a) this.b).K;
        if (j0aVar != null) {
            return ((qz9) j0aVar).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final void G(ix9 ix9Var, int i, int i2) {
        s2a s2aVar;
        qpd textSelectionHelper;
        u2a u2aVar = (u2a) this.b;
        if (!u2aVar.x && i != i2 && (s2aVar = u2aVar.s) != null && (textSelectionHelper = ((bz9) s2aVar).a.getTextSelectionHelper()) != null) {
            ix9Var.post(new a21(this, ix9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final int G0() {
        wn0 g2 = g2();
        if (g2 != null) {
            ProfileActivity profileActivity = (ProfileActivity) this.b;
            if (ProfileActivity.w0(profileActivity) != null && ProfileActivity.G0(profileActivity).D0) {
                return g2.G0();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void G1(Location location) {
        wpa wpaVar = (wpa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = an.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = an.c0(location.getLongitude());
        HashMap hashMap = wpaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            vh7 vh7Var = (vh7) entry.getValue();
            wpaVar.q0(upa.d(tL_messageMediaGeo, vh7.E0(vh7Var.k), vh7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void H(wf2 wf2Var, int i, float f, float f2, boolean z) {
        oud oudVar = (oud) this.b;
        oub oubVar = oudVar.I;
        if (oudVar.a()) {
            oudVar.H = 0;
            wf2Var.invalidate();
            an.r(oubVar);
            an.i3(oubVar, 5000L);
        }
    }

    @Override
    public final void H0(float f) {
        vh7 vh7Var = ((ew9) this.b).T;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
    }

    @Override
    public final int I(View view) {
        return ap9.w(view) - ((ViewGroup.MarginLayoutParams) ((bp9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final void I1(ix9 ix9Var) {
        jn0 jn0Var;
        u2a u2aVar = (u2a) this.b;
        s2a s2aVar = u2aVar.s;
        if (s2aVar != null && (jn0Var = u2aVar.a) != null) {
            uz9 uz9Var = ((bz9) s2aVar).a;
            ArrayList arrayList = uz9Var.w3;
            long j = jn0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((jn0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    iy9 iy9Var = uz9Var.U3;
                    if (iy9Var != null) {
                        iy9Var.d();
                    }
                    jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = jn0Var.k;
                    ArrayList arrayList3 = jn0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        kl4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, jn0Var2);
                    uz9Var.C4();
                    uz9Var.j3.O(false);
                    iy9 iy9Var2 = uz9Var.U3;
                    if (iy9Var2 != null) {
                        iy9Var2.h();
                    }
                    uz9Var.post(new py9(uz9Var, jn0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final float J0() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.J0();
        }
        return -1.0f;
    }

    @Override
    public final float K0() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.K0();
        }
        return -1.0f;
    }

    @Override
    public final yu8 K1() {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean M(ix9 ix9Var) {
        return false;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final dk9 N(long j) {
        return (dk9) this.b;
    }

    @Override
    public final void N0(CharSequence charSequence) {
        j0a j0aVar = ((l0a) this.b).K;
        if (j0aVar != null) {
            qz9 qz9Var = (qz9) j0aVar;
            if (charSequence != null && charSequence.length() > 0) {
                qz9Var.a.D4(charSequence.toString());
            }
        }
    }

    @Override
    public final void N1(float f) {
        ((umb) this.b).setOutlineWidth(f);
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override
    public final View O1(int i) {
        return ((ap9) this.b).q(i);
    }

    @Override
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override
    public final boolean Q1(boolean z) {
        return false;
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final long R1() {
        return 0L;
    }

    @Override
    public final boolean S(int i) {
        xoe xoeVar = ((fpe) this.b).P;
        if (xoeVar == null) {
            return false;
        }
        return xoeVar.c(i);
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override
    public final by1 T() {
        return null;
    }

    @Override
    public final int V0() {
        ap9 ap9Var = (ap9) this.b;
        return ap9Var.m - ap9Var.D();
    }

    @Override
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final void X0(ArrayList arrayList) {
        xoe xoeVar = ((fpe) this.b).P;
        if (xoeVar == null) {
            return;
        }
        xoeVar.a(arrayList);
    }

    @Override
    public final int X1(View view) {
        return ap9.x(view) + ((ViewGroup.MarginLayoutParams) ((bp9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final void Y(float f) {
        ew9 ew9Var = (ew9) this.b;
        vh7 vh7Var = ew9Var.T;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
        MediaController.x().f0(ew9Var.T, f);
    }

    @Override
    public final ppd Y0() {
        return (l0a) this.b;
    }

    @Override
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override
    public final long Z1(long j) {
        return 1L;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        fpe fpeVar = (fpe) this.b;
        View[] viewArr = fpeVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                fpeVar.G();
                fpeVar.h.put(fpeVar.f[1], viewArr[1]);
                fpeVar.removeView(viewArr[1]);
                fpeVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            fpeVar.A(fpeVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (fpeVar.H) {
            fpeVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            fpeVar.F(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            fpeVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            fpeVar.F(view3, view3.getMeasuredWidth() * f);
        }
        fpeVar.w(false);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final c8 a2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        y66 y66Var = (y66) this.b;
        int A = y66Var.A();
        y66Var.b(i, str, new y47(runnable, z2, y66Var, (byte) 24), z);
        View z3 = y66Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        aff affVar = (aff) ((kff) obj).k();
        Parcel c = affVar.c();
        eef.b(c, (vnd) this.b);
        try {
            affVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 23:
                return ((oud) this.b).a();
            default:
                fpe fpeVar = (fpe) this.b;
                if (!fpeVar.y && !fpeVar.L) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final long b2(long j, long j2) {
        return 1L;
    }

    @Override
    public final void c(int i, z83 z83Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, z83Var.i, j, i2);
    }

    @Override
    public final void c0(long j, int i, pm8 pm8Var) {
        int i2 = ProfileStoriesView.w0;
        ((q79) this.b).f(true, false);
        pm8Var.run();
    }

    @Override
    public final jn0 c1() {
        return ((l0a) this.b).a;
    }

    @Override
    public final void d(int i, boolean z) {
        fpe fpeVar = (fpe) this.b;
        fpeVar.H = z;
        fpeVar.d = i;
        fpeVar.K(1);
        fpeVar.y(i, z);
        View[] viewArr = fpeVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                fpeVar.F(view2, i2);
            } else {
                fpeVar.F(view2, -i2);
            }
        }
    }

    @Override
    public final boolean d0() {
        return ((oud) this.b).a();
    }

    @Override
    public final boolean d1() {
        j0a j0aVar = ((l0a) this.b).K;
        if (j0aVar != null && ((qz9) j0aVar).a.e5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(ix9 ix9Var) {
        switch (this.a) {
            case 8:
                j0a j0aVar = ((l0a) this.b).K;
                if (j0aVar != null) {
                    uz9 uz9Var = ((qz9) j0aVar).a;
                    uz9Var.r4(ix9Var);
                    uz9Var.s3.X(ix9Var, true);
                    return;
                }
                return;
            default:
                s2a s2aVar = ((u2a) this.b).s;
                if (s2aVar != null) {
                    uz9 uz9Var2 = ((bz9) s2aVar).a;
                    uz9Var2.r4(ix9Var);
                    uz9Var2.s3.X(ix9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final long f(long j) {
        return 0L;
    }

    @Override
    public final void f2() {
        j0a j0aVar = ((l0a) this.b).K;
        if (j0aVar != null) {
            ((qz9) j0aVar).a.f4();
        }
    }

    public final wn0 g2() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        if (ProfileActivity.k0(profileActivity) != null) {
            return ProfileActivity.l0(profileActivity).getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final float get() {
        return ((umb) this.b).J;
    }

    @Override
    public final CharSequence getContentDescription() {
        jsd jsdVar = (jsd) this.b;
        byte b = jsdVar.c;
        return String.valueOf(Math.round((jsdVar.b.getProgress() * (jsdVar.d - b)) + b));
    }

    @Override
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override
    public final void h(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final int h0() {
        jsd jsdVar = (jsd) this.b;
        return jsdVar.d - jsdVar.c;
    }

    @Override
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final int j0() {
        return ((ap9) this.b).C();
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    @Override
    public final void k() {
        ((fpe) this.b).q();
    }

    @Override
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        if (i == ((oud) this.b).H) {
            return true;
        }
        return false;
    }

    @Override
    public final int l() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.l();
        }
        return ord.u0(ord.A8, ((ProfileActivity) this.b).D0);
    }

    @Override
    public final rpd l2() {
        return null;
    }

    @Override
    public final boolean m(long j, int i, int i2, int i3, bwb bwbVar) {
        ImageReceiver imageReceiver;
        vc9 vc9Var;
        vc9 vc9Var2;
        vc9 vc9Var3;
        vc9 vc9Var4;
        bwbVar.b = null;
        bwbVar.c = null;
        q79 q79Var = (q79) this.b;
        n79 n79Var = q79Var.h;
        ArrayList arrayList = q79Var.x;
        if (q79Var.R < 0.2f) {
            bwbVar.b = n79Var.getImageReceiver();
            bwbVar.c = null;
            bwbVar.a = n79Var;
            bwbVar.h = 0.0f;
            bwbVar.i = an.q.y;
            bwbVar.g = (View) q79Var.getParent();
            bwbVar.d = q79Var.H;
            bwbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                vc9 vc9Var5 = (vc9) arrayList.get(i4);
                if (vc9Var5.e >= 1.0f && vc9Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        vc9Var3 = (vc9) arrayList.get(i5);
                    } else {
                        vc9Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        vc9Var4 = (vc9) arrayList.get(i6);
                    } else {
                        vc9Var4 = null;
                    }
                    vc9 d = ProfileStoriesView.d(vc9Var3, vc9Var4, vc9Var5);
                    imageReceiver = vc9Var5.b;
                    vc9Var2 = d;
                    vc9Var = vc9Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                vc9Var = null;
                vc9Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        bwbVar.c = imageReceiver;
        bwbVar.b = null;
        bwbVar.a = q79Var;
        bwbVar.h = 0.0f;
        bwbVar.i = an.q.y;
        bwbVar.g = (View) q79Var.getParent();
        if (vc9Var != null && vc9Var2 != null) {
            bwbVar.f = new ri(this, new RectF(vc9Var.m), vc9Var, new RectF(vc9Var2.m), vc9Var2);
            return true;
        }
        bwbVar.f = null;
        return true;
    }

    @Override
    public final int m0() {
        wn0 g2 = g2();
        if (g2 != null) {
            ProfileActivity profileActivity = (ProfileActivity) this.b;
            if (ProfileActivity.w0(profileActivity) != null && ProfileActivity.G0(profileActivity).D0) {
                return g2.m0();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void n1(int i, int i2) {
        iy9 iy9Var;
        j0a j0aVar = ((l0a) this.b).K;
        if (j0aVar != null && (iy9Var = ((qz9) j0aVar).a.U3) != null) {
            iy9Var.f(i, i2);
        }
    }

    public final void n2() {
        xr9 xr9Var = ((zr9) this.b).d;
        if (xr9Var != null) {
            wr9 wr9Var = xr9Var.s;
            if (wr9Var != null) {
                xr9Var.cancelRunnable(wr9Var);
                xr9Var.s = null;
            }
            wr9 wr9Var2 = new wr9(xr9Var, (byte) 2);
            xr9Var.s = wr9Var2;
            xr9Var.postRunnable(wr9Var2, 1L);
        }
    }

    @Override
    public final void o(boolean z, float f) {
        jsd jsdVar = (jsd) this.b;
        ThemeActivity themeActivity = jsdVar.L;
        byte b = jsdVar.c;
        themeActivity.M0(Math.round(((jsdVar.d - b) * f) + b));
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final float o1() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.o1();
        }
        return 0.0f;
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c89.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onRenderedFirstFrame() {
        an.h3(new ay9(this, (byte) 24));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        iga igaVar = (iga) this.b;
        if (i == 4) {
            igaVar.dismiss();
            return;
        }
        an.r(igaVar.e0);
        an.i3(igaVar.e0, 16L);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final int p1() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.p1();
        }
        return 0;
    }

    @Override
    public final void q1() {
        wpa wpaVar = (wpa) this.b;
        HashMap hashMap = wpaVar.n;
        wpaVar.getNotificationCenter().k(e38.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    public void q2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
        oud oudVar = (oud) this.b;
        oub oubVar = oudVar.I;
        if (oudVar.a()) {
            oudVar.H = 2;
            wf2Var.invalidate();
            an.r(oubVar);
            an.i3(oubVar, 5000L);
        }
    }

    public final xta r2(JSONObject jSONObject) {
        oua vqhVar;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            vqhVar = new bbh((byte) 18);
        } else {
            vqhVar = new vqh((byte) 26);
        }
        return vqhVar.c1((yhg) this.b, jSONObject);
    }

    @Override
    public final void s() {
        l0a l0aVar = (l0a) this.b;
        j0a j0aVar = l0aVar.K;
        if (j0aVar != null) {
            ((qz9) j0aVar).a.c4(l0aVar.a);
        }
    }

    @Override
    public final boolean s0() {
        switch (this.a) {
            case 10:
                if (an.H3()) {
                    ((y8a) this.b).M.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                q51 k = ((geb) this.b).j().k(false);
                k.u = true;
                k.j();
                return true;
        }
    }

    public final void s2(pp9 pp9Var, ai9 ai9Var, ai9 ai9Var2) {
        int i;
        int i2;
        boolean z;
        pp9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(pp9Var);
        recyclerView.h(pp9Var);
        pp9Var.q(false);
        g5b g5bVar = (g5b) recyclerView.g0;
        g5bVar.getClass();
        int i4 = ai9Var.b;
        int i5 = ai9Var.c;
        View view = pp9Var.a;
        if (ai9Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = ai9Var2.b;
            i = ai9Var2.c;
            i2 = i6;
        }
        if (!pp9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = g5bVar.r(pp9Var, ai9Var, i4, i5, i2, i);
        } else {
            int i7 = pp9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            pp9Var.i = (pp9Var.h - i8) + (i8 * 1000);
            g5bVar.s(pp9Var, ai9Var);
            z = true;
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override
    public final boolean t1() {
        return true;
    }

    public void t2() {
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
                view.post(new he(view, (byte) 6));
            }
        }
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        oud oudVar = (oud) this.b;
        oub oubVar = oudVar.I;
        if (oudVar.a()) {
            oudVar.H = 2;
            an.r(oubVar);
            an.i3(oubVar, 5000L);
        }
    }

    public final void u2(pp9 pp9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        ap9 ap9Var = recyclerView.y;
        View view = pp9Var.a;
        vl2 vl2Var = recyclerView.b;
        ta7 ta7Var = ap9Var.a;
        kc5 kc5Var = (kc5) ta7Var.b;
        int indexOfChild = ((RecyclerView) kc5Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((gl2) ta7Var.c).H(indexOfChild)) {
                ta7Var.D0(view);
            }
            kc5Var.g1(indexOfChild);
        }
        vl2Var.h(view);
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override
    public final boolean w0(ix9 ix9Var) {
        return false;
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final long y(long j, long j2) {
        return 0L;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void z() {
        byte b = this.a;
    }

    @Override
    public final int z0() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.z0();
        }
        return 0;
    }

    @Override
    public final void z1(Editable editable) {
        ((u2a) this.b).h();
    }

    public c89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    private final void o2() {
    }

    private final void p2() {
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void T1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void e1() {
    }

    @Override
    public final void flush() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void r() {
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

    @Override
    public final void x0() {
    }

    @Override
    public final void B(wf2 wf2Var) {
    }

    @Override
    public final void D0(wf2 wf2Var) {
    }

    @Override
    public final void F(wf2 wf2Var) {
    }

    @Override
    public final void H1(wf2 wf2Var) {
    }

    @Override
    public final void J1(wf2 wf2Var) {
    }

    @Override
    public final void L0(wf2 wf2Var) {
    }

    @Override
    public final void P(wf2 wf2Var) {
    }

    @Override
    public final void P1(wf2 wf2Var) {
    }

    @Override
    public final void Q0(wf2 wf2Var) {
    }

    @Override
    public final void R(wf2 wf2Var) {
    }

    @Override
    public final void T0(wf2 wf2Var) {
    }

    @Override
    public final void U(vh7 vh7Var) {
    }

    @Override
    public final void W0(wf2 wf2Var) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void Z0(wf2 wf2Var) {
    }

    @Override
    public final void a1(CharSequence charSequence) {
    }

    @Override
    public final void e0(vh7 vh7Var) {
    }

    @Override
    public final void e2(wf2 wf2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g(boolean z) {
    }

    @Override
    public final void g1(wf2 wf2Var) {
    }

    @Override
    public final void i0(wf2 wf2Var) {
    }

    @Override
    public final void m1(sh7 sh7Var) {
    }

    @Override
    public final void m2(wf2 wf2Var) {
    }

    @Override
    public final void n(wf2 wf2Var) {
    }

    @Override
    public final void onSeekFinished(nl nlVar) {
    }

    @Override
    public final void onSeekStarted(nl nlVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void w1(wf2 wf2Var) {
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void onError(rle rleVar, Exception exc) {
    }

    @Override
    public final long t(long j, long j2) {
        return j2;
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override
    public final void v(int i, int i2) {
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void c2(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void f1(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void p0(wf2 wf2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
