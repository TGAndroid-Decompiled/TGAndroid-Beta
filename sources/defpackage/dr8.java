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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class dr8 implements bm0, hfb, wjc, j1a, hk, zh9, ui9, tga, st7, kic, faa, yka, r73, ona, lhb, m1a, vlc, WebMessageListenerBoundaryInterface, kc9 {
    public final byte a;
    public Object b;

    public dr8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? et8Var = new et8(view, (byte) 14);
            et8Var.c = view;
            this.b = et8Var;
            return;
        }
        this.b = new et8(view, (byte) 14);
    }

    @Override
    public final int A() {
        return ((ia9) this.b).C();
    }

    @Override
    public final boolean B() {
        switch (this.a) {
            case 11:
                if (hm.C3()) {
                    ((wt9) this.b).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                ((StickersActivity) this.b).e0();
                return true;
        }
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final void B1() {
        wl9 wl9Var = ((yl9) this.b).H;
        if (wl9Var != null) {
            hl9 hl9Var = ((dl9) wl9Var).a;
            uj9 uj9Var = hl9Var.R3;
            if (uj9Var != null) {
                uj9Var.g();
            }
            hl9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void C() {
        ((bw5) this.b).j();
    }

    @Override
    public final void D(long j, int i, g88 g88Var) {
        int i2 = ProfileStoriesView.t0;
        ((at8) this.b).f(true, false);
        g88Var.run();
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final boolean E(vi9 vi9Var) {
        return false;
    }

    @Override
    public final cpb E0() {
        wl9 wl9Var = ((yl9) this.b).H;
        if (wl9Var != null) {
            return ((dl9) wl9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final long G(long j, long j2) {
        return 0L;
    }

    @Override
    public final a8 H(String str) {
        a8 g = ((bw5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final int I() {
        ia9 ia9Var = (ia9) this.b;
        return ia9Var.m - ia9Var.D();
    }

    @Override
    public final void J(ArrayList arrayList) {
        plc plcVar = ((xlc) this.b).M;
        if (plcVar == null) {
            return;
        }
        plcVar.a(arrayList);
    }

    @Override
    public final void L() {
        jaa jaaVar = (jaa) this.b;
        HashMap hashMap = jaaVar.n;
        jaaVar.getNotificationCenter().k(op7.R0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final void L0(CharSequence charSequence) {
        wl9 wl9Var = ((yl9) this.b).H;
        if (wl9Var != null) {
            dl9 dl9Var = (dl9) wl9Var;
            if (charSequence != null && charSequence.length() > 0) {
                dl9Var.a.w4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(Editable editable) {
        ((ho9) this.b).g();
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final void O(Location location) {
        jaa jaaVar = (jaa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = hm.b0(location.getLatitude());
        tL_messageMediaGeo.geo._long = hm.b0(location.getLongitude());
        HashMap hashMap = jaaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            s67 s67Var = (s67) entry.getValue();
            jaaVar.q0(haa.d(tL_messageMediaGeo, s67.B0(s67Var.k), s67Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void P(vi9 vi9Var) {
        ml0 ml0Var;
        ho9 ho9Var = (ho9) this.b;
        fo9 fo9Var = ho9Var.s;
        if (fo9Var != null && (ml0Var = ho9Var.a) != null) {
            hl9 hl9Var = ((ok9) fo9Var).a;
            ArrayList arrayList = hl9Var.t3;
            long j = ml0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((ml0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    uj9 uj9Var = hl9Var.R3;
                    if (uj9Var != null) {
                        uj9Var.d();
                    }
                    ml0 ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = ml0Var.k;
                    ArrayList arrayList3 = ml0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        te4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, ml0Var2);
                    hl9Var.v4();
                    hl9Var.g3.O(false);
                    uj9 uj9Var2 = hl9Var.R3;
                    if (uj9Var2 != null) {
                        uj9Var2.h();
                    }
                    hl9Var.post(new bk9(hl9Var, ml0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final View Q(int i) {
        return ((ia9) this.b).q(i);
    }

    @Override
    public final int Q1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        om0 om0Var = profileActivity.R5;
        return brb.p1(profileActivity.g2(), om0Var.a(om0Var.e));
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        switch (this.a) {
            case 12:
                gs5 H0 = hm.H0(t5dVar, false);
                ex9 ex9Var = (ex9) this.b;
                ex9Var.w.setPadding(H0.a, H0.b, H0.c, H0.d);
                ex9Var.s.requestLayout();
                return t5d.b;
            default:
                lwb lwbVar = (lwb) this.b;
                gs5 g = t5dVar.a.g(519);
                lwbVar.n = g;
                lwbVar.c.setPadding(g.a, g.b, g.c, g.d);
                lwbVar.b.requestLayout();
                return t5d.b;
        }
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final bpb S0() {
        return (yl9) this.b;
    }

    @Override
    public final long T() {
        return 0L;
    }

    @Override
    public final int U(View view) {
        return ia9.x(view) + ((ViewGroup.MarginLayoutParams) ((ja9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final long W(long j) {
        return 1L;
    }

    @Override
    public final int X() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        om0 om0Var = profileActivity.R5;
        return co2.f(profileActivity.g2(), 553648127, om0Var.a(om0Var.c));
    }

    @Override
    public final a8 Y(int i, Runnable runnable, String str, boolean z, boolean z2) {
        bw5 bw5Var = (bw5) this.b;
        int y = bw5Var.y();
        bw5Var.b(i, str, new tt6(runnable, z2, bw5Var, (byte) 22), z);
        View x = bw5Var.x(y);
        if (x instanceof a8) {
            return (a8) x;
        }
        return null;
    }

    @Override
    public final ml0 Y0() {
        return ((yl9) this.b).a;
    }

    @Override
    public final long Z(long j, long j2) {
        return 1L;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        xlc xlcVar = (xlc) this.b;
        View[] viewArr = xlcVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                xlcVar.H();
                xlcVar.h.put(xlcVar.f[1], viewArr[1]);
                xlcVar.removeView(viewArr[1]);
                xlcVar.G(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            xlcVar.B(xlcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (xlcVar.E) {
            xlcVar.G(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            xlcVar.G(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            xlcVar.G(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            xlcVar.G(view3, view3.getMeasuredWidth() * f);
        }
        xlcVar.y(false);
    }

    public final void a0() {
        fd9 fd9Var = ((hd9) this.b).d;
        if (fd9Var != null) {
            ed9 ed9Var = fd9Var.s;
            if (ed9Var != null) {
                fd9Var.cancelRunnable(ed9Var);
                fd9Var.s = null;
            }
            ed9 ed9Var2 = new ed9(fd9Var, (byte) 2);
            fd9Var.s = ed9Var2;
            fd9Var.postRunnable(ed9Var2, 1L);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        abd abdVar = (abd) ((ibd) obj).k();
        Parcel c = abdVar.c();
        ead.b(c, (jnb) this.b);
        try {
            abdVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override
    public final boolean b() {
        xlc xlcVar = (xlc) this.b;
        if (!xlcVar.y && !xlcVar.I) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        xlc xlcVar = (xlc) this.b;
        xlcVar.E = z;
        xlcVar.d = i;
        xlcVar.L(1);
        xlcVar.A(i, z);
        View[] viewArr = xlcVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                xlcVar.G(view2, i2);
            } else {
                xlcVar.G(view2, -i2);
            }
        }
    }

    @Override
    public final float c0() {
        int f;
        switch (this.a) {
            case 19:
                f = fh0.f(((h2b) this.b).c0);
                break;
            default:
                f = fh0.f(((tkb) this.b).c0);
                break;
        }
        return b10.d(9.66f, f, 0);
    }

    @Override
    public final void d() {
        ((xlc) this.b).q();
    }

    public final aea d0(JSONObject jSONObject) {
        rea yk2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            yk2Var = new odf((byte) 17);
        } else {
            yk2Var = new yk2((byte) 26);
        }
        return yk2Var.t0((i7f) this.b, jSONObject);
    }

    @Override
    public final boolean d1() {
        wl9 wl9Var = ((yl9) this.b).H;
        if (wl9Var != null && ((dl9) wl9Var).a.X4()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(vi9 vi9Var) {
        switch (this.a) {
            case 9:
                wl9 wl9Var = ((yl9) this.b).H;
                if (wl9Var != null) {
                    hl9 hl9Var = ((dl9) wl9Var).a;
                    hl9Var.k4(vi9Var);
                    hl9Var.p3.k(vi9Var, true);
                    return;
                }
                return;
            default:
                fo9 fo9Var = ((ho9) this.b).s;
                if (fo9Var != null) {
                    hl9 hl9Var2 = ((ok9) fo9Var).a;
                    hl9Var2.k4(vi9Var);
                    hl9Var2.p3.k(vi9Var, true);
                    return;
                }
                return;
        }
    }

    public final void e0(xa9 xa9Var, b39 b39Var, b39 b39Var2) {
        int i;
        int i2;
        boolean z;
        xa9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(xa9Var);
        recyclerView.h(xa9Var);
        xa9Var.q(false);
        woa woaVar = (woa) recyclerView.d0;
        woaVar.getClass();
        int i4 = b39Var.b;
        int i5 = b39Var.c;
        View view = xa9Var.a;
        if (b39Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = b39Var2.b;
            i = b39Var2.c;
            i2 = i6;
        }
        if (!xa9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = woaVar.r(xa9Var, b39Var, i4, i5, i2, i);
        } else {
            int i7 = xa9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            xa9Var.i = (xa9Var.h - i8) + (i8 * 1000);
            woaVar.s(xa9Var, b39Var);
            z = true;
        }
        if (z) {
            recyclerView.o0();
        }
    }

    @Override
    public final long f(long j) {
        return 0L;
    }

    public final void f0(xa9 xa9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        ia9 ia9Var = recyclerView.y;
        View view = xa9Var.a;
        vi2 vi2Var = recyclerView.b;
        oz6 oz6Var = ia9Var.a;
        a54 a54Var = (a54) oz6Var.b;
        int indexOfChild = ((RecyclerView) a54Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((gi2) oz6Var.c).z(indexOfChild)) {
                oz6Var.x0(view);
            }
            a54Var.W(indexOfChild);
        }
        vi2Var.h(view);
    }

    @Override
    public final void f2() {
        wl9 wl9Var = ((yl9) this.b).H;
        if (wl9Var != null) {
            ((dl9) wl9Var).a.Y3();
        }
    }

    @Override
    public final void g(float f) {
        qh9 qh9Var = (qh9) this.b;
        s67 s67Var = qh9Var.Q;
        if (s67Var == null) {
            return;
        }
        s67Var.b0 = f;
        MediaController.z().k0(qh9Var.Q, f);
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
            case 19:
                return ((h2b) this.b).d0;
            default:
                return ((tkb) this.b).d0;
        }
    }

    @Override
    public final void i(float f) {
        s67 s67Var = ((qh9) this.b).Q;
        if (s67Var == null) {
            return;
        }
        s67Var.b0 = f;
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final boolean l(long j, int i, int i2, int i3, ifb ifbVar) {
        ImageReceiver imageReceiver;
        xx8 xx8Var;
        xx8 xx8Var2;
        xx8 xx8Var3;
        xx8 xx8Var4;
        ifbVar.b = null;
        ifbVar.c = null;
        at8 at8Var = (at8) this.b;
        xs8 xs8Var = at8Var.h;
        ArrayList arrayList = at8Var.x;
        if (at8Var.O < 0.2f) {
            ifbVar.b = xs8Var.getImageReceiver();
            ifbVar.c = null;
            ifbVar.a = xs8Var;
            ifbVar.h = 0.0f;
            ifbVar.i = hm.q.y;
            ifbVar.g = (View) at8Var.getParent();
            ifbVar.d = at8Var.E;
            ifbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                xx8 xx8Var5 = (xx8) arrayList.get(i4);
                if (xx8Var5.e >= 1.0f && xx8Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        xx8Var3 = (xx8) arrayList.get(i5);
                    } else {
                        xx8Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        xx8Var4 = (xx8) arrayList.get(i6);
                    } else {
                        xx8Var4 = null;
                    }
                    xx8 d = ProfileStoriesView.d(xx8Var3, xx8Var4, xx8Var5);
                    imageReceiver = xx8Var5.b;
                    xx8Var2 = d;
                    xx8Var = xx8Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                xx8Var = null;
                xx8Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        ifbVar.c = imageReceiver;
        ifbVar.b = null;
        ifbVar.a = at8Var;
        ifbVar.h = 0.0f;
        ifbVar.i = hm.q.y;
        ifbVar.g = (View) at8Var.getParent();
        if (xx8Var != null && xx8Var2 != null) {
            ifbVar.f = new xh(this, new RectF(xx8Var.m), xx8Var, new RectF(xx8Var2.m), xx8Var2);
            return true;
        }
        ifbVar.f = null;
        return true;
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final void n() {
        yl9 yl9Var = (yl9) this.b;
        wl9 wl9Var = yl9Var.H;
        if (wl9Var != null) {
            ((dl9) wl9Var).a.V3(yl9Var.a);
        }
    }

    @Override
    public final void o(boolean z, float f) {
        stb stbVar = (stb) this.b;
        stbVar.n1 = f;
        stbVar.p1();
    }

    @Override
    public final void o1(int i, int i2) {
        uj9 uj9Var;
        wl9 wl9Var = ((yl9) this.b).H;
        if (wl9Var != null && (uj9Var = ((dl9) wl9Var).a.R3) != null) {
            uj9Var.f(i, i2);
        }
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr8.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onRenderedFirstFrame() {
        hm.c3(new xy9(this, (byte) 4));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        d1a d1aVar = (d1a) this.b;
        if (i == 4) {
            d1aVar.dismiss();
            return;
        }
        hm.r(d1aVar.a0);
        hm.d3(d1aVar.a0, 16L);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final long p(long j, long j2) {
        return 0L;
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final void q(vi9 vi9Var, int i, int i2) {
        fo9 fo9Var;
        cpb textSelectionHelper;
        ho9 ho9Var = (ho9) this.b;
        if (!ho9Var.x && i != i2 && (fo9Var = ho9Var.s) != null && (textSelectionHelper = ((ok9) fo9Var).a.getTextSelectionHelper()) != null) {
            vi9Var.post(new h01(this, vi9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final int r(View view) {
        return ia9.w(view) - ((ViewGroup.MarginLayoutParams) ((ja9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final long s(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final void t(boolean z) {
        switch (this.a) {
            case 19:
                h2b h2bVar = (h2b) this.b;
                fn0 fn0Var = h2bVar.Z;
                if (fn0Var != null) {
                    fn0Var.a(z, true);
                }
                d35 d35Var = h2bVar.s;
                if (d35Var != null) {
                    d35Var.invalidate();
                    return;
                }
                return;
            default:
                tkb tkbVar = (tkb) this.b;
                fn0 fn0Var2 = tkbVar.Z;
                if (fn0Var2 != null) {
                    fn0Var2.a(z, true);
                }
                d35 d35Var2 = tkbVar.s;
                if (d35Var2 != null) {
                    d35Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void u() {
        switch (this.a) {
            case 11:
                return;
            default:
                ((StickersActivity) this.b).e0();
                return;
        }
    }

    @Override
    public final boolean v(vi9 vi9Var) {
        return false;
    }

    @Override
    public final c59 w(long j) {
        return (c59) this.b;
    }

    @Override
    public final int x0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        om0 om0Var = profileActivity.R5;
        return co2.f(profileActivity.g2(), 352321535, om0Var.a(om0Var.d));
    }

    @Override
    public final int x1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        om0 om0Var = profileActivity.R5;
        return brb.p1(profileActivity.g2(), om0Var.a(om0Var.b));
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        qj9 qj9Var = (qj9) this.b;
        qj9Var.w0(i, i2, z);
        r87 r87Var = qj9Var.P0;
        if (r87Var != null) {
            r87Var.g();
            qj9Var.P0 = null;
        }
    }

    @Override
    public final boolean z(int i) {
        plc plcVar = ((xlc) this.b).M;
        if (plcVar == null) {
            return false;
        }
        return plcVar.c(i);
    }

    @Override
    public final void onRenderedFirstFrame(uk ukVar) {
    }

    private final void b0() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void K(CharSequence charSequence) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void onSeekFinished(uk ukVar) {
    }

    @Override
    public final void onSeekStarted(uk ukVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public dr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public dr8(byte b) {
        this.a = b;
        switch (b) {
            case 25:
                return;
            default:
                this.b = new dmf((byte) 17);
                return;
        }
    }

    @Override
    public final long k(long j, long j2) {
        return j2;
    }

    @Override
    public final void m(int i, int i2) {
    }

    @Override
    public final void onError(mic micVar, Exception exc) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
