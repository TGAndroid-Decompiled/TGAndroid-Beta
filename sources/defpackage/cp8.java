package defpackage;

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.os.Build;
import android.os.Parcel;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class cp8 implements by7, gnc, zjb, soc, t5a, vj, jm9, dn9, gla, rea, mpa, n83, dsa, cmb, w5a, rqc, WebMessageListenerBoundaryInterface, rg9 {
    public final byte a;
    public Object b;

    public cp8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? sg9Var = new sg9(view, (byte) 10);
            sg9Var.c = view;
            this.b = sg9Var;
            return;
        }
        this.b = new sg9(view, (byte) 10);
    }

    @Override
    public final boolean A() {
        switch (this.a) {
            case 11:
                if (ul.E3()) {
                    ((hy9) this.b).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                ((StickersActivity) this.b).e0();
                return true;
        }
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        yn9 yn9Var = (yn9) this.b;
        yn9Var.w0(i, i2, z);
        kb7 kb7Var = yn9Var.P0;
        if (kb7Var != null) {
            kb7Var.g();
            yn9Var.P0 = null;
        }
    }

    @Override
    public final void C(long j, int i, nc8 nc8Var) {
        int i2 = ProfileStoriesView.t0;
        ((jx8) this.b).f(true, false);
        nc8Var.run();
    }

    @Override
    public final long D(long j, long j2) {
        return 0L;
    }

    @Override
    public final ttb D0() {
        dq9 dq9Var = ((fq9) this.b).H;
        if (dq9Var != null) {
            return ((kp9) dq9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final boolean E(en9 en9Var) {
        return false;
    }

    @Override
    public final void G() {
        ((sy5) this.b).k();
    }

    @Override
    public final c8 H(String str) {
        c8 g = ((sy5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final int I() {
        pe9 pe9Var = (pe9) this.b;
        return pe9Var.m - pe9Var.D();
    }

    @Override
    public final void I0(CharSequence charSequence) {
        dq9 dq9Var = ((fq9) this.b).H;
        if (dq9Var != null) {
            kp9 kp9Var = (kp9) dq9Var;
            if (charSequence != null && charSequence.length() > 0) {
                kp9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void K(ArrayList arrayList) {
        kqc kqcVar = ((tqc) this.b).M;
        if (kqcVar == null) {
            return;
        }
        kqcVar.a(arrayList);
    }

    @Override
    public final void L() {
        vea veaVar = (vea) this.b;
        HashMap hashMap = veaVar.n;
        veaVar.getNotificationCenter().k(yt7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final stb L0() {
        return (fq9) this.b;
    }

    @Override
    public final void M(Editable editable) {
        ((os9) this.b).g();
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final void O(Location location) {
        vea veaVar = (vea) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = ul.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = ul.c0(location.getLongitude());
        HashMap hashMap = veaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            k97 k97Var = (k97) entry.getValue();
            veaVar.q0(tea.d(tL_messageMediaGeo, k97.B0(k97Var.k), k97Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void P(en9 en9Var) {
        ql0 ql0Var;
        os9 os9Var = (os9) this.b;
        ms9 ms9Var = os9Var.s;
        if (ms9Var != null && (ql0Var = os9Var.a) != null) {
            op9 op9Var = ((vo9) ms9Var).a;
            ArrayList arrayList = op9Var.u3;
            long j = ql0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((ql0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    co9 co9Var = op9Var.S3;
                    if (co9Var != null) {
                        co9Var.d();
                    }
                    ql0 ql0Var2 = new ql0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = ql0Var.k;
                    ArrayList arrayList3 = ql0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        xg4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, ql0Var2);
                    op9Var.A4();
                    op9Var.h3.O(false);
                    co9 co9Var2 = op9Var.S3;
                    if (co9Var2 != null) {
                        co9Var2.h();
                    }
                    op9Var.post(new jo9(op9Var, ql0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final View Q(int i) {
        return ((pe9) this.b).q(i);
    }

    @Override
    public final boolean R(boolean z) {
        return false;
    }

    @Override
    public final long S() {
        return 0L;
    }

    @Override
    public final int T(View view) {
        return pe9.x(view) + ((ViewGroup.MarginLayoutParams) ((qe9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final ql0 U0() {
        return ((fq9) this.b).a;
    }

    @Override
    public final long V(long j) {
        return 1L;
    }

    @Override
    public final long W(long j, long j2) {
        return 1L;
    }

    @Override
    public final c8 X(int i, Runnable runnable, String str, boolean z, boolean z2) {
        sy5 sy5Var = (sy5) this.b;
        int A = sy5Var.A();
        sy5Var.b(i, str, new jw6(runnable, z2, sy5Var, (byte) 23), z);
        View z3 = sy5Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    public final void Y() {
        nh9 nh9Var = ((ph9) this.b).d;
        if (nh9Var != null) {
            mh9 mh9Var = nh9Var.s;
            if (mh9Var != null) {
                nh9Var.cancelRunnable(mh9Var);
                nh9Var.s = null;
            }
            mh9 mh9Var2 = new mh9(nh9Var, (byte) 2);
            nh9Var.s = mh9Var2;
            nh9Var.postRunnable(mh9Var2, 1L);
        }
    }

    @Override
    public final boolean Z0() {
        dq9 dq9Var = ((fq9) this.b).H;
        if (dq9Var != null && ((kp9) dq9Var).a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        tqc tqcVar = (tqc) this.b;
        View[] viewArr = tqcVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                tqcVar.G();
                tqcVar.h.put(tqcVar.f[1], viewArr[1]);
                tqcVar.removeView(viewArr[1]);
                tqcVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            tqcVar.A(tqcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (tqcVar.E) {
            tqcVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            tqcVar.F(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            tqcVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            tqcVar.F(view3, view3.getMeasuredWidth() * f);
        }
        tqcVar.x(false);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        dgd dgdVar = (dgd) ((lgd) obj).k();
        Parcel c = dgdVar.c();
        hfd.b(c, (asb) this.b);
        try {
            dgdVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override
    public final boolean b() {
        tqc tqcVar = (tqc) this.b;
        if (!tqcVar.y && !tqcVar.I) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        tqc tqcVar = (tqc) this.b;
        tqcVar.E = z;
        tqcVar.d = i;
        tqcVar.K(1);
        tqcVar.z(i, z);
        View[] viewArr = tqcVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                tqcVar.F(view2, i2);
            } else {
                tqcVar.F(view2, -i2);
            }
        }
    }

    @Override
    public final void d(en9 en9Var) {
        switch (this.a) {
            case 9:
                dq9 dq9Var = ((fq9) this.b).H;
                if (dq9Var != null) {
                    op9 op9Var = ((kp9) dq9Var).a;
                    op9Var.p4(en9Var);
                    op9Var.q3.k(en9Var, true);
                    return;
                }
                return;
            default:
                ms9 ms9Var = ((os9) this.b).s;
                if (ms9Var != null) {
                    op9 op9Var2 = ((vo9) ms9Var).a;
                    op9Var2.p4(en9Var);
                    op9Var2.q3.k(en9Var, true);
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
    public final void e2() {
        dq9 dq9Var = ((fq9) this.b).H;
        if (dq9Var != null) {
            ((kp9) dq9Var).a.d4();
        }
    }

    @Override
    public final void f(float f) {
        zl9 zl9Var = (zl9) this.b;
        k97 k97Var = zl9Var.Q;
        if (k97Var == null) {
            return;
        }
        k97Var.b0 = f;
        MediaController.z().k0(zl9Var.Q, f);
    }

    @Override
    public final void g(float f) {
        k97 k97Var = ((zl9) this.b).Q;
        if (k97Var == null) {
            return;
        }
        k97Var.b0 = f;
    }

    @Override
    public final void g1(int i, int i2) {
        co9 co9Var;
        dq9 dq9Var = ((fq9) this.b).H;
        if (dq9Var != null && (co9Var = ((kp9) dq9Var).a.S3) != null) {
            co9Var.f(i, i2);
        }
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
    public final int h0() {
        return 0;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void j() {
        ((tqc) this.b).q();
    }

    @Override
    public final boolean l(long j, int i, int i2, int i3, akb akbVar) {
        ImageReceiver imageReceiver;
        i29 i29Var;
        i29 i29Var2;
        i29 i29Var3;
        i29 i29Var4;
        akbVar.b = null;
        akbVar.c = null;
        jx8 jx8Var = (jx8) this.b;
        gx8 gx8Var = jx8Var.h;
        ArrayList arrayList = jx8Var.x;
        if (jx8Var.O < 0.2f) {
            akbVar.b = gx8Var.getImageReceiver();
            akbVar.c = null;
            akbVar.a = gx8Var;
            akbVar.h = 0.0f;
            akbVar.i = ul.q.y;
            akbVar.g = (View) jx8Var.getParent();
            akbVar.d = jx8Var.E;
            akbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                i29 i29Var5 = (i29) arrayList.get(i4);
                if (i29Var5.e >= 1.0f && i29Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        i29Var3 = (i29) arrayList.get(i5);
                    } else {
                        i29Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        i29Var4 = (i29) arrayList.get(i6);
                    } else {
                        i29Var4 = null;
                    }
                    i29 d = ProfileStoriesView.d(i29Var3, i29Var4, i29Var5);
                    imageReceiver = i29Var5.b;
                    i29Var2 = d;
                    i29Var = i29Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                i29Var = null;
                i29Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        akbVar.c = imageReceiver;
        akbVar.b = null;
        akbVar.a = jx8Var;
        akbVar.h = 0.0f;
        akbVar.i = ul.q.y;
        akbVar.g = (View) jx8Var.getParent();
        if (i29Var != null && i29Var2 != null) {
            akbVar.f = new lh(this, new RectF(i29Var.m), i29Var, new RectF(i29Var2.m), i29Var2);
            return true;
        }
        akbVar.f = null;
        return true;
    }

    @Override
    public final float l0() {
        int h;
        switch (this.a) {
            case 19:
                h = hh0.h(((c7b) this.b).c0);
                break;
            default:
                h = hh0.h(((kpb) this.b).c0);
                break;
        }
        return f10.d(9.66f, h, 0);
    }

    @Override
    public final void n(boolean z, float f) {
        jyb jybVar = (jyb) this.b;
        jybVar.n1 = f;
        jybVar.p1();
    }

    @Override
    public final void o() {
        fq9 fq9Var = (fq9) this.b;
        dq9 dq9Var = fq9Var.H;
        if (dq9Var != null) {
            ((kp9) dq9Var).a.a4(fq9Var.a);
        }
    }

    public final mia o0(JSONObject jSONObject) {
        dja ll2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            ll2Var = new rif((byte) 17);
        } else {
            ll2Var = new ll2((byte) 26);
        }
        return ll2Var.A0((lcf) this.b, jSONObject);
    }

    @Override
    public final void onError(inc incVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cp8.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 1:
                return;
            default:
                ul.e3(new lx9(this, (byte) 11));
                return;
        }
    }

    @Override
    public final void onSeekFinished(ik ikVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(ik ikVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                jt8 jt8Var = (jt8) this.b;
                inc incVar = jt8Var.y;
                if (incVar != null) {
                    boolean c0 = incVar.c0();
                    it8 it8Var = jt8Var.N;
                    if (c0) {
                        ul.e3(it8Var);
                        return;
                    } else {
                        ul.r(it8Var);
                        return;
                    }
                }
                return;
            default:
                n5a n5aVar = (n5a) this.b;
                if (i == 4) {
                    n5aVar.dismiss();
                    return;
                }
                ul.r(n5aVar.a0);
                ul.f3(n5aVar.a0, 16L);
                return;
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 1:
                rw9 rw9Var = ((jt8) this.b).x;
                if (rw9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(rw9Var.A0 - f2) >= 1.0E-4f) {
                        rw9Var.A0 = f2;
                        rw9Var.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final long p(long j, long j2) {
        return 0L;
    }

    @Override
    public final int p0() {
        switch (this.a) {
            case 19:
                return ((c7b) this.b).d0;
            default:
                return ((kpb) this.b).d0;
        }
    }

    @Override
    public final void q(en9 en9Var, int i, int i2) {
        ms9 ms9Var;
        ttb textSelectionHelper;
        os9 os9Var = (os9) this.b;
        if (!os9Var.x && i != i2 && (ms9Var = os9Var.s) != null && (textSelectionHelper = ((vo9) ms9Var).a.getTextSelectionHelper()) != null) {
            en9Var.post(new l01(this, en9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    public final void q0(ef9 ef9Var, n79 n79Var, n79 n79Var2) {
        int i;
        int i2;
        boolean z;
        ef9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(ef9Var);
        recyclerView.h(ef9Var);
        ef9Var.q(false);
        rta rtaVar = (rta) recyclerView.d0;
        rtaVar.getClass();
        int i4 = n79Var.b;
        int i5 = n79Var.c;
        View view = ef9Var.a;
        if (n79Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = n79Var2.b;
            i = n79Var2.c;
            i2 = i6;
        }
        if (!ef9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = rtaVar.r(ef9Var, n79Var, i4, i5, i2, i);
        } else {
            int i7 = ef9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            ef9Var.i = (ef9Var.h - i8) + (i8 * 1000);
            rtaVar.s(ef9Var, n79Var);
            z = true;
        }
        if (z) {
            recyclerView.p0();
        }
    }

    @Override
    public final int r(View view) {
        return pe9.w(view) - ((ViewGroup.MarginLayoutParams) ((qe9) view.getLayoutParams())).leftMargin;
    }

    public final void r0(ef9 ef9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        pe9 pe9Var = recyclerView.y;
        View view = ef9Var.a;
        ij2 ij2Var = recyclerView.b;
        f27 f27Var = pe9Var.a;
        n59 n59Var = (n59) f27Var.b;
        int indexOfChild = ((RecyclerView) n59Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((ti2) f27Var.c).z(indexOfChild)) {
                f27Var.A0(view);
            }
            n59Var.S(indexOfChild);
        }
        ij2Var.h(view);
    }

    @Override
    public final void r1() {
        dq9 dq9Var = ((fq9) this.b).H;
        if (dq9Var != null) {
            op9 op9Var = ((kp9) dq9Var).a;
            co9 co9Var = op9Var.S3;
            if (co9Var != null) {
                co9Var.g();
            }
            op9Var.q3.onContentChanged();
        }
    }

    @Override
    public final void s() {
        switch (this.a) {
            case 11:
                return;
            default:
                ((StickersActivity) this.b).e0();
                return;
        }
    }

    @Override
    public final long t(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final p99 u(long j) {
        return (p99) this.b;
    }

    @Override
    public final boolean v(int i) {
        kqc kqcVar = ((tqc) this.b).M;
        if (kqcVar == null) {
            return false;
        }
        return kqcVar.c(i);
    }

    @Override
    public final boolean w(en9 en9Var) {
        return false;
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        switch (this.a) {
            case 0:
                fp8 fp8Var = (fp8) this.b;
                uu5 g = zadVar.a.g(519);
                fp8Var.r = g;
                fp8Var.d.setPadding(g.a, g.b, g.c, g.d);
                fp8Var.c.requestLayout();
                return zad.b;
            case 12:
                uu5 I0 = ul.I0(zadVar, false);
                o1a o1aVar = (o1a) this.b;
                o1aVar.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                o1aVar.s.requestLayout();
                return zad.b;
            default:
                f1c f1cVar = (f1c) this.b;
                uu5 g2 = zadVar.a.g(519);
                f1cVar.n = g2;
                f1cVar.c.setPadding(g2.a, g2.b, g2.c, g2.d);
                f1cVar.b.requestLayout();
                return zad.b;
        }
    }

    @Override
    public final void y(boolean z) {
        switch (this.a) {
            case 19:
                c7b c7bVar = (c7b) this.b;
                in0 in0Var = c7bVar.Z;
                if (in0Var != null) {
                    in0Var.a(z, true);
                }
                k55 k55Var = c7bVar.s;
                if (k55Var != null) {
                    k55Var.invalidate();
                    return;
                }
                return;
            default:
                kpb kpbVar = (kpb) this.b;
                in0 in0Var2 = kpbVar.Z;
                if (in0Var2 != null) {
                    in0Var2.a(z, true);
                }
                k55 k55Var2 = kpbVar.s;
                if (k55Var2 != null) {
                    k55Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final int z() {
        return ((pe9) this.b).C();
    }

    @Override
    public final void onRenderedFirstFrame(ik ikVar) {
        byte b = this.a;
    }

    private final void Z() {
    }

    private final void c0() {
    }

    private final void d0(ik ikVar) {
    }

    private final void e0(ik ikVar) {
    }

    private final void f0(ik ikVar) {
    }

    private final void g0(ik ikVar) {
    }

    private final void i0(ik ikVar) {
    }

    private final void j0(ik ikVar) {
    }

    private final void k0(SurfaceTexture surfaceTexture) {
    }

    private final void m0(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void J(CharSequence charSequence) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void x() {
    }

    public cp8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public cp8(byte b) {
        this.a = b;
        switch (b) {
            case 25:
                return;
            default:
                this.b = new grf((byte) 17);
                return;
        }
    }

    private final void a0(inc incVar, Exception exc) {
    }

    private final void b0(inc incVar, Exception exc) {
    }

    @Override
    public final long k(long j, long j2) {
        return j2;
    }

    @Override
    public final void m(int i, int i2) {
    }

    private final void n0(int i, int i2, float f, int i3) {
    }
}
