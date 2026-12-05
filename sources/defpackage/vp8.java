package defpackage;

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.os.Build;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class vp8 implements zl0, qjb, loc, j5a, pj, yl9, sm9, vka, ux7, zmc, gea, apa, i83, qra, ulb, m5a, kqc, WebMessageListenerBoundaryInterface {
    public final byte a;
    public Object b;

    public vp8(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = new arf((byte) 17);
                return;
            case 26:
                return;
            default:
                this.b = new HashMap();
                return;
        }
    }

    @Override
    public final int A() {
        return ((fe9) this.b).C();
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        switch (this.a) {
            case 13:
                nu5 I0 = pl.I0(tadVar, false);
                d1a d1aVar = (d1a) this.b;
                d1aVar.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                d1aVar.s.requestLayout();
                return tad.b;
            default:
                y0c y0cVar = (y0c) this.b;
                nu5 g = tadVar.a.g(519);
                y0cVar.n = g;
                y0cVar.c.setPadding(g.a, g.b, g.c, g.d);
                y0cVar.b.requestLayout();
                return tad.b;
        }
    }

    @Override
    public final void B(long j, int i, gc8 gc8Var) {
        int i2 = ProfileStoriesView.t0;
        ((bx8) this.b).f(true, false);
        gc8Var.run();
    }

    @Override
    public final long C(long j, long j2) {
        return 0L;
    }

    @Override
    public final float C0() {
        return -1.0f;
    }

    @Override
    public final void C1() {
        sp9 sp9Var = ((up9) this.b).H;
        if (sp9Var != null) {
            dp9 dp9Var = ((zo9) sp9Var).a;
            rn9 rn9Var = dp9Var.R3;
            if (rn9Var != null) {
                rn9Var.g();
            }
            dp9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void D() {
        ((ny5) this.b).k();
    }

    @Override
    public final boolean E() {
        switch (this.a) {
            case 12:
                if (pl.E3()) {
                    ((wx9) this.b).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                ((StickersActivity) this.b).e0();
                return true;
        }
    }

    @Override
    public final boolean F(tm9 tm9Var) {
        return false;
    }

    @Override
    public final mtb F0() {
        sp9 sp9Var = ((up9) this.b).H;
        if (sp9Var != null) {
            return ((zo9) sp9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final b8 H(String str) {
        b8 g = ((ny5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final int I() {
        fe9 fe9Var = (fe9) this.b;
        return fe9Var.m - fe9Var.D();
    }

    @Override
    public final void K(ArrayList arrayList) {
        dqc dqcVar = ((mqc) this.b).M;
        if (dqcVar == null) {
            return;
        }
        dqcVar.a(arrayList);
    }

    @Override
    public final void L() {
        kea keaVar = (kea) this.b;
        HashMap hashMap = keaVar.n;
        keaVar.getNotificationCenter().k(rt7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final void M(Editable editable) {
        ((ds9) this.b).g();
    }

    @Override
    public final void M0(CharSequence charSequence) {
        sp9 sp9Var = ((up9) this.b).H;
        if (sp9Var != null) {
            zo9 zo9Var = (zo9) sp9Var;
            if (charSequence != null && charSequence.length() > 0) {
                zo9Var.a.A4(charSequence.toString());
            }
        }
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final void O(Location location) {
        kea keaVar = (kea) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = pl.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = pl.c0(location.getLongitude());
        HashMap hashMap = keaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            e97 e97Var = (e97) entry.getValue();
            keaVar.q0(iea.d(tL_messageMediaGeo, e97.B0(e97Var.k), e97Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void P(tm9 tm9Var) {
        kl0 kl0Var;
        ds9 ds9Var = (ds9) this.b;
        bs9 bs9Var = ds9Var.s;
        if (bs9Var != null && (kl0Var = ds9Var.a) != null) {
            dp9 dp9Var = ((ko9) bs9Var).a;
            ArrayList arrayList = dp9Var.t3;
            long j = kl0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((kl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    rn9 rn9Var = dp9Var.R3;
                    if (rn9Var != null) {
                        rn9Var.d();
                    }
                    kl0 kl0Var2 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = kl0Var.k;
                    ArrayList arrayList3 = kl0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        tg4.w(1, arrayList3);
                    }
                    arrayList.add(i + 1, kl0Var2);
                    dp9Var.z4();
                    dp9Var.g3.O(false);
                    rn9 rn9Var2 = dp9Var.R3;
                    if (rn9Var2 != null) {
                        rn9Var2.h();
                    }
                    dp9Var.post(new yn9(dp9Var, kl0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final View Q(int i) {
        return ((fe9) this.b).q(i);
    }

    @Override
    public final int Q1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        mm0 mm0Var = profileActivity.M5;
        return lvb.p1(profileActivity.f2(), mm0Var.a(mm0Var.e));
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
        return fe9.x(view) + ((ViewGroup.MarginLayoutParams) ((ge9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final int V() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        mm0 mm0Var = profileActivity.M5;
        return mo2.f(profileActivity.f2(), 553648127, mm0Var.a(mm0Var.c));
    }

    @Override
    public final ltb V0() {
        return (up9) this.b;
    }

    @Override
    public final long W(long j) {
        return 1L;
    }

    @Override
    public final b8 X(int i, Runnable runnable, String str, boolean z, boolean z2) {
        ny5 ny5Var = (ny5) this.b;
        int A = ny5Var.A();
        ny5Var.b(i, str, new dw6(runnable, z2, ny5Var, (byte) 22), z);
        View z3 = ny5Var.z(A);
        if (z3 instanceof b8) {
            return (b8) z3;
        }
        return null;
    }

    @Override
    public final long Y(long j, long j2) {
        return 1L;
    }

    public final void Z(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            pl.r(runnable2);
        }
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        mqc mqcVar = (mqc) this.b;
        View[] viewArr = mqcVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                mqcVar.F();
                mqcVar.h.put(mqcVar.f[1], viewArr[1]);
                mqcVar.removeView(viewArr[1]);
                mqcVar.E(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            mqcVar.z(mqcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (mqcVar.E) {
            mqcVar.E(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            mqcVar.E(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            mqcVar.E(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            mqcVar.E(view3, view3.getMeasuredWidth() * f);
        }
        mqcVar.w(false);
    }

    public final void a0() {
        HashMap hashMap = (HashMap) this.b;
        for (Map.Entry entry : hashMap.entrySet()) {
            pl.r((Runnable) entry.getValue());
        }
        hashMap.clear();
    }

    @Override
    public final kl0 a1() {
        return ((up9) this.b).a;
    }

    @Override
    public final boolean b() {
        mqc mqcVar = (mqc) this.b;
        if (!mqcVar.y && !mqcVar.I) {
            return true;
        }
        return false;
    }

    @Override
    public final float b0() {
        int h;
        switch (this.a) {
            case 20:
                h = dh0.h(((t6b) this.b).c0);
                break;
            default:
                h = dh0.h(((cpb) this.b).c0);
                break;
        }
        return a10.d(9.66f, h, 0);
    }

    @Override
    public final void c(int i, boolean z) {
        mqc mqcVar = (mqc) this.b;
        mqcVar.E = z;
        mqcVar.d = i;
        mqcVar.J(1);
        mqcVar.y(i, z);
        View[] viewArr = mqcVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                mqcVar.E(view2, i2);
            } else {
                mqcVar.E(view2, -i2);
            }
        }
    }

    public final void c0() {
        ch9 ch9Var = ((eh9) this.b).d;
        if (ch9Var != null) {
            bh9 bh9Var = ch9Var.s;
            if (bh9Var != null) {
                ch9Var.cancelRunnable(bh9Var);
                ch9Var.s = null;
            }
            bh9 bh9Var2 = new bh9(ch9Var, (byte) 2);
            ch9Var.s = bh9Var2;
            ch9Var.postRunnable(bh9Var2, 1L);
        }
    }

    @Override
    public final void d() {
        ((mqc) this.b).q();
    }

    @Override
    public final void e(tm9 tm9Var) {
        switch (this.a) {
            case 10:
                sp9 sp9Var = ((up9) this.b).H;
                if (sp9Var != null) {
                    dp9 dp9Var = ((zo9) sp9Var).a;
                    dp9Var.o4(tm9Var);
                    dp9Var.p3.g(tm9Var, true);
                    return;
                }
                return;
            default:
                bs9 bs9Var = ((ds9) this.b).s;
                if (bs9Var != null) {
                    dp9 dp9Var2 = ((ko9) bs9Var).a;
                    dp9Var2.o4(tm9Var);
                    dp9Var2.p3.g(tm9Var, true);
                    return;
                }
                return;
        }
    }

    public final bia e0(JSONObject jSONObject) {
        sia gl2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            gl2Var = new lif((byte) 17);
        } else {
            gl2Var = new gl2((byte) 26);
        }
        return gl2Var.u0((fcf) this.b, jSONObject);
    }

    @Override
    public final boolean e1() {
        sp9 sp9Var = ((up9) this.b).H;
        if (sp9Var != null && ((zo9) sp9Var).a.b5()) {
            return true;
        }
        return false;
    }

    @Override
    public final long f(long j) {
        return 0L;
    }

    public final void f0(ue9 ue9Var, e79 e79Var, e79 e79Var2) {
        int i;
        int i2;
        boolean z;
        ue9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(ue9Var);
        recyclerView.h(ue9Var);
        ue9Var.q(false);
        eta etaVar = (eta) recyclerView.d0;
        etaVar.getClass();
        int i4 = e79Var.b;
        int i5 = e79Var.c;
        View view = ue9Var.a;
        if (e79Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = e79Var2.b;
            i = e79Var2.c;
            i2 = i6;
        }
        if (!ue9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = etaVar.r(ue9Var, e79Var, i4, i5, i2, i);
        } else {
            int i7 = ue9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            ue9Var.i = (ue9Var.h - i8) + (i8 * 1000);
            etaVar.s(ue9Var, e79Var);
            z = true;
        }
        if (z) {
            recyclerView.p0();
        }
    }

    @Override
    public final void g(float f) {
        ol9 ol9Var = (ol9) this.b;
        e97 e97Var = ol9Var.Q;
        if (e97Var == null) {
            return;
        }
        e97Var.b0 = f;
        MediaController.z().k0(ol9Var.Q, f);
    }

    @Override
    public final int g0() {
        switch (this.a) {
            case 20:
                return ((t6b) this.b).d0;
            default:
                return ((cpb) this.b).d0;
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
    public final void h(float f) {
        e97 e97Var = ((ol9) this.b).Q;
        if (e97Var == null) {
            return;
        }
        e97Var.b0 = f;
    }

    public final void h0(ue9 ue9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        fe9 fe9Var = recyclerView.y;
        View view = ue9Var.a;
        dj2 dj2Var = recyclerView.b;
        z17 z17Var = fe9Var.a;
        e59 e59Var = (e59) z17Var.b;
        int indexOfChild = ((RecyclerView) e59Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((oi2) z17Var.c).z(indexOfChild)) {
                z17Var.C0(view);
            }
            e59Var.O(indexOfChild);
        }
        dj2Var.h(view);
    }

    @Override
    public final void h2() {
        sp9 sp9Var = ((up9) this.b).H;
        if (sp9Var != null) {
            ((zo9) sp9Var).a.c4();
        }
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override
    public final boolean m(long j, int i, int i2, int i3, rjb rjbVar) {
        ImageReceiver imageReceiver;
        z19 z19Var;
        z19 z19Var2;
        z19 z19Var3;
        z19 z19Var4;
        rjbVar.b = null;
        rjbVar.c = null;
        bx8 bx8Var = (bx8) this.b;
        yw8 yw8Var = bx8Var.h;
        ArrayList arrayList = bx8Var.x;
        if (bx8Var.O < 0.2f) {
            rjbVar.b = yw8Var.getImageReceiver();
            rjbVar.c = null;
            rjbVar.a = yw8Var;
            rjbVar.h = 0.0f;
            rjbVar.i = pl.q.y;
            rjbVar.g = (View) bx8Var.getParent();
            rjbVar.d = bx8Var.E;
            rjbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                z19 z19Var5 = (z19) arrayList.get(i4);
                if (z19Var5.e >= 1.0f && z19Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        z19Var3 = (z19) arrayList.get(i5);
                    } else {
                        z19Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        z19Var4 = (z19) arrayList.get(i6);
                    } else {
                        z19Var4 = null;
                    }
                    z19 d = ProfileStoriesView.d(z19Var3, z19Var4, z19Var5);
                    imageReceiver = z19Var5.b;
                    z19Var2 = d;
                    z19Var = z19Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                z19Var = null;
                z19Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        rjbVar.c = imageReceiver;
        rjbVar.b = null;
        rjbVar.a = bx8Var;
        rjbVar.h = 0.0f;
        rjbVar.i = pl.q.y;
        rjbVar.g = (View) bx8Var.getParent();
        if (z19Var != null && z19Var2 != null) {
            rjbVar.f = new fh(this, new RectF(z19Var.m), z19Var, new RectF(z19Var2.m), z19Var2);
            return true;
        }
        rjbVar.f = null;
        return true;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final void n(boolean z, float f) {
        cyb cybVar = (cyb) this.b;
        cybVar.n1 = f;
        cybVar.p1();
    }

    @Override
    public final float n1() {
        return 0.0f;
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 12:
                return;
            default:
                ((StickersActivity) this.b).e0();
                return;
        }
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp8.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onRenderedFirstFrame() {
        pl.e3(new ax9(this, (byte) 11));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        d5a d5aVar = (d5a) this.b;
        if (i == 4) {
            d5aVar.dismiss();
            return;
        }
        pl.r(d5aVar.a0);
        pl.f3(d5aVar.a0, 16L);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void p1(int i, int i2) {
        rn9 rn9Var;
        sp9 sp9Var = ((up9) this.b).H;
        if (sp9Var != null && (rn9Var = ((zo9) sp9Var).a.R3) != null) {
            rn9Var.f(i, i2);
        }
    }

    @Override
    public final void q() {
        up9 up9Var = (up9) this.b;
        sp9 sp9Var = up9Var.H;
        if (sp9Var != null) {
            ((zo9) sp9Var).a.Z3(up9Var.a);
        }
    }

    @Override
    public final int q1() {
        return 0;
    }

    @Override
    public final int r(View view) {
        return fe9.w(view) - ((ViewGroup.MarginLayoutParams) ((ge9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final void s(tm9 tm9Var, int i, int i2) {
        bs9 bs9Var;
        mtb textSelectionHelper;
        ds9 ds9Var = (ds9) this.b;
        if (!ds9Var.x && i != i2 && (bs9Var = ds9Var.s) != null && (textSelectionHelper = ((ko9) bs9Var).a.getTextSelectionHelper()) != null) {
            tm9Var.post(new g01(this, tm9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final void t(boolean z) {
        switch (this.a) {
            case 20:
                t6b t6bVar = (t6b) this.b;
                dn0 dn0Var = t6bVar.Z;
                if (dn0Var != null) {
                    dn0Var.a(z, true);
                }
                e55 e55Var = t6bVar.s;
                if (e55Var != null) {
                    e55Var.invalidate();
                    return;
                }
                return;
            default:
                cpb cpbVar = (cpb) this.b;
                dn0 dn0Var2 = cpbVar.Z;
                if (dn0Var2 != null) {
                    dn0Var2.a(z, true);
                }
                e55 e55Var2 = cpbVar.s;
                if (e55Var2 != null) {
                    e55Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final int t1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        mm0 mm0Var = profileActivity.M5;
        return lvb.p1(profileActivity.f2(), mm0Var.a(mm0Var.b));
    }

    @Override
    public final long u(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final g99 v(long j) {
        return (g99) this.b;
    }

    @Override
    public final boolean w(tm9 tm9Var) {
        return false;
    }

    @Override
    public final int w0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        mm0 mm0Var = profileActivity.M5;
        return mo2.f(profileActivity.f2(), 352321535, mm0Var.a(mm0Var.d));
    }

    @Override
    public final float x0() {
        return -1.0f;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        nn9 nn9Var = (nn9) this.b;
        nn9Var.w0(i, i2, z);
        eb7 eb7Var = nn9Var.P0;
        if (eb7Var != null) {
            eb7Var.g();
            nn9Var.P0 = null;
        }
    }

    @Override
    public final boolean z(int i) {
        dqc dqcVar = ((mqc) this.b).M;
        if (dqcVar == null) {
            return false;
        }
        return dqcVar.c(i);
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    private final void d0() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void J(CharSequence charSequence) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void i(boolean z) {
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

    @Override
    public final void x() {
    }

    public vp8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public vp8(View view) {
        this.a = (byte) 19;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? mc9Var = new mc9(view, (byte) 11);
            mc9Var.c = view;
            this.b = mc9Var;
            return;
        }
        this.b = new mc9(view, (byte) 11);
    }

    @Override
    public final long k(long j, long j2) {
        return j2;
    }

    @Override
    public final void onError(bnc bncVar, Exception exc) {
    }

    @Override
    public final void p(int i, int i2) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
