package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.media.MediaCodec;
import android.os.Bundle;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.ThemeActivity;
public class hm8 implements ltc, bad, atc, im0, mob, ouc, m9a, bk, aq9, vq9, jpa, l18, lia, jta, z83, n78, iu6, p9a, rd2, n97, ml2, l6a {
    public final byte a;
    public final Object b;

    public hm8() {
        this.a = (byte) 1;
        this.b = new Paint();
    }

    @Override
    public final boolean A0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final void A1(yd2 yd2Var, int i) {
        p3c p3cVar = (p3c) this.b;
        eyb eybVar = p3cVar.F;
        if (p3cVar.a()) {
            p3cVar.E = 2;
            yd2Var.invalidate();
            bm.r(eybVar);
            bm.h3(eybVar, 5000L);
        }
    }

    public final void A2() {
        kl9 kl9Var = ((ml9) this.b).d;
        if (kl9Var != null) {
            jl9 jl9Var = kl9Var.s;
            if (jl9Var != null) {
                kl9Var.cancelRunnable(jl9Var);
                kl9Var.s = null;
            }
            jl9 jl9Var2 = new jl9(kl9Var, (byte) 2);
            kl9Var.s = jl9Var2;
            kl9Var.postRunnable(jl9Var2, 1L);
        }
    }

    @Override
    public final int B0() {
        return 0;
    }

    @Override
    public final void C0() {
        ((hnc) this.b).h.c(false);
    }

    @Override
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        p3c p3cVar = (p3c) this.b;
        eyb eybVar = p3cVar.F;
        if (p3cVar.a()) {
            p3cVar.E = 2;
            bm.r(eybVar);
            bm.h3(eybVar, 5000L);
        }
    }

    @Override
    public final boolean D(p97 p97Var, MenuItem menuItem) {
        return false;
    }

    @Override
    public final void D0(Canvas canvas, p9d p9dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(p9dVar.j);
        paint.setAlpha(p9dVar.a);
        canvas.drawRect(p9dVar.b, paint);
    }

    @Override
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        s11.u(yd2Var.getContext(), str);
    }

    public void D2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean E0(wq9 wq9Var) {
        return false;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        sr9 sr9Var = (sr9) this.b;
        sr9Var.x0(i, i2, z);
        fe7 fe7Var = sr9Var.P0;
        if (fe7Var != null) {
            fe7Var.g();
            sr9Var.P0 = null;
        }
    }

    @Override
    public final boolean F1() {
        return false;
    }

    @Override
    public final boolean G0(long j) {
        return false;
    }

    @Override
    public final int H0() {
        im0 z2 = z2();
        if (z2 != null) {
            return z2.H0();
        }
        return 0;
    }

    @Override
    public final void H1(Editable editable) {
        ((iw9) this.b).g();
    }

    @Override
    public final long I(long j, long j2) {
        return 0L;
    }

    @Override
    public final void I0() {
        ((g16) this.b).k();
    }

    @Override
    public final boolean I1() {
        return true;
    }

    @Override
    public final void J(wq9 wq9Var, int i, int i2) {
        gw9 gw9Var;
        qyb textSelectionHelper;
        iw9 iw9Var = (iw9) this.b;
        if (!iw9Var.x && i != i2 && (gw9Var = iw9Var.s) != null && (textSelectionHelper = ((os9) gw9Var).a.getTextSelectionHelper()) != null) {
            wq9Var.post(new n01(this, wq9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final int K(View view) {
        return ni9.w(view) - ((ViewGroup.MarginLayoutParams) ((oi9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final long K0(long j, long j2) {
        return 0L;
    }

    @Override
    public final boolean K1(bn bnVar) {
        return false;
    }

    @Override
    public final void L(yd2 yd2Var, int i, float f, float f2, boolean z) {
        p3c p3cVar = (p3c) this.b;
        eyb eybVar = p3cVar.F;
        if (p3cVar.a()) {
            p3cVar.E = 0;
            yd2Var.invalidate();
            bm.r(eybVar);
            bm.h3(eybVar, 5000L);
        }
    }

    @Override
    public final void L1() {
        wt9 wt9Var = ((yt9) this.b).H;
        if (wt9Var != null) {
            ht9 ht9Var = ((dt9) wt9Var).a;
            wr9 wr9Var = ht9Var.R3;
            if (wr9Var != null) {
                wr9Var.g();
            }
            ht9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void M(float f, float f2) {
        Runnable runnable = ((hnc) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final c8 M0(String str) {
        c8 g = ((g16) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final boolean M1(int i) {
        return true;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final kp6 N0() {
        return null;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        hx5 J0 = bm.J0(bhdVar, false);
        g5a g5aVar = (g5a) this.b;
        g5aVar.w.setPadding(J0.a, J0.b, J0.c, J0.d);
        g5aVar.s.requestLayout();
        return bhd.b;
    }

    @Override
    public final qyb O0() {
        wt9 wt9Var = ((yt9) this.b).H;
        if (wt9Var != null) {
            return ((dt9) wt9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final int P0() {
        im0 z2 = z2();
        if (z2 != null) {
            ProfileActivity profileActivity = (ProfileActivity) this.b;
            if (ProfileActivity.p0(profileActivity) != null && ProfileActivity.z0(profileActivity).A0) {
                return z2.P0();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int P1() {
        im0 z2 = z2();
        if (z2 != null) {
            return z2.P1();
        }
        return 0;
    }

    @Override
    public final void Q() {
        byte b = this.a;
    }

    @Override
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    public final nma Q2(JSONObject jSONObject) {
        gna bm2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            bm2Var = new rof((byte) 17);
        } else {
            bm2Var = new bm2((byte) 26);
        }
        return bm2Var.g0((lif) this.b, jSONObject);
    }

    @Override
    public final long R(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final void R1(Location location) {
        pia piaVar = (pia) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = bm.c0(location.getLongitude());
        HashMap hashMap = piaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            fc7 fc7Var = (fc7) entry.getValue();
            piaVar.q0(nia.d(tL_messageMediaGeo, fc7.E0(fc7Var.k), fc7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    public final void R2(cj9 cj9Var, mb9 mb9Var, mb9 mb9Var2) {
        int i;
        int i2;
        boolean z;
        cj9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(cj9Var);
        recyclerView.h(cj9Var);
        cj9Var.q(false);
        vxa vxaVar = (vxa) recyclerView.d0;
        vxaVar.getClass();
        int i4 = mb9Var.b;
        int i5 = mb9Var.c;
        View view = cj9Var.a;
        if (mb9Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = mb9Var2.b;
            i = mb9Var2.c;
            i2 = i6;
        }
        if (!cj9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = vxaVar.r(cj9Var, mb9Var, i4, i5, i2, i);
        } else {
            int i7 = cj9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            cj9Var.i = (cj9Var.h - i8) + (i8 * 1000);
            vxaVar.s(cj9Var, mb9Var);
            z = true;
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override
    public final boolean S(wq9 wq9Var) {
        return false;
    }

    @Override
    public final float S0() {
        im0 z2 = z2();
        if (z2 != null) {
            return z2.S0();
        }
        return -1.0f;
    }

    public void S2() {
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
                view.post(new gd(view, (byte) 6));
            }
        }
    }

    @Override
    public final od9 T(long j) {
        return (od9) this.b;
    }

    @Override
    public final float T0() {
        im0 z2 = z2();
        if (z2 != null) {
            return z2.T0();
        }
        return -1.0f;
    }

    @Override
    public final void T1(wq9 wq9Var) {
        vl0 vl0Var;
        iw9 iw9Var = (iw9) this.b;
        gw9 gw9Var = iw9Var.s;
        if (gw9Var != null && (vl0Var = iw9Var.a) != null) {
            ht9 ht9Var = ((os9) gw9Var).a;
            ArrayList arrayList = ht9Var.t3;
            long j = vl0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((vl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    wr9 wr9Var = ht9Var.R3;
                    if (wr9Var != null) {
                        wr9Var.d();
                    }
                    vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = vl0Var.k;
                    ArrayList arrayList3 = vl0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        ho4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, vl0Var2);
                    ht9Var.B4();
                    ht9Var.g3.O(false);
                    wr9 wr9Var2 = ht9Var.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.h();
                    }
                    ht9Var.post(new ds9(ht9Var, vl0Var2, (byte) 26));
                }
            }
        }
    }

    public final void T2(cj9 cj9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        ni9 ni9Var = recyclerView.y;
        View view = cj9Var.a;
        yj2 yj2Var = recyclerView.b;
        b57 b57Var = ni9Var.a;
        wh8 wh8Var = (wh8) b57Var.b;
        int indexOfChild = ((RecyclerView) wh8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((jj2) b57Var.c).w(indexOfChild)) {
                b57Var.z0(view);
            }
            wh8Var.q0(indexOfChild);
        }
        yj2Var.h(view);
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final qo8 V1() {
        return null;
    }

    @Override
    public final int W(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final void W0(CharSequence charSequence) {
        wt9 wt9Var = ((yt9) this.b).H;
        if (wt9Var != null) {
            dt9 dt9Var = (dt9) wt9Var;
            if (charSequence != null && charSequence.length() > 0) {
                dt9Var.a.C4(charSequence.toString());
            }
        }
    }

    @Override
    public final String X0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final boolean X1(long j) {
        return false;
    }

    @Override
    public final jw1 Y() {
        return null;
    }

    @Override
    public final void Y1(float f) {
        ((gfb) this.b).setOutlineWidth(f);
    }

    @Override
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final View Z1(int i) {
        return ((ni9) this.b).q(i);
    }

    @Override
    public final long a(long j) {
        return 0L;
    }

    @Override
    public final boolean b() {
        return ((p3c) this.b).a();
    }

    @Override
    public final boolean b2(boolean z) {
        return false;
    }

    @Override
    public final void c(float f) {
        ym8 ym8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (photoViewer.G2 != null || ((ym8Var = photoViewer.g0) != null && ym8Var.y)) {
                    if (!photoViewer.I8 && photoViewer.Y7.getVisibility() == 0) {
                        f = ((photoViewer.Z7.getRightProgress() - photoViewer.Z7.getLeftProgress()) * f) + photoViewer.Z7.getLeftProgress();
                    }
                    long A0 = photoViewer.A0();
                    if (A0 == -9223372036854775807L) {
                        photoViewer.a3 = f;
                    } else {
                        photoViewer.D1((int) (f * ((float) A0)));
                    }
                    photoViewer.m2(false);
                    photoViewer.u3 = false;
                    return;
                }
                return;
            default:
                rp9 rp9Var = (rp9) obj;
                fc7 fc7Var = rp9Var.Q;
                if (fc7Var != null) {
                    fc7Var.b0 = f;
                    MediaController.y().f0(rp9Var.Q, f);
                    return;
                }
                return;
        }
    }

    @Override
    public final long c2() {
        return 0L;
    }

    @Override
    public final void d(wq9 wq9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                wt9 wt9Var = ((yt9) obj).H;
                if (wt9Var != null) {
                    ht9 ht9Var = ((dt9) wt9Var).a;
                    ht9Var.q4(wq9Var);
                    ht9Var.p3.x(wq9Var, true);
                    return;
                }
                return;
            default:
                gw9 gw9Var = ((iw9) obj).s;
                if (gw9Var != null) {
                    ht9 ht9Var2 = ((os9) gw9Var).a;
                    ht9Var2.q4(wq9Var);
                    ht9Var2.p3.x(wq9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final int d1() {
        ni9 ni9Var = (ni9) this.b;
        return ni9Var.m - ni9Var.D();
    }

    @Override
    public final void d2(p97 p97Var) {
        Toolbar toolbar = (Toolbar) this.b;
        e9 e9Var = toolbar.a.K;
        if (e9Var != null && e9Var.f()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) toolbar.a0.d).iterator();
        while (it.hasNext()) {
            ((au4) it.next()).a.t();
        }
    }

    @Override
    public final void e(int i, w63 w63Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, w63Var.i, j, i2);
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final boolean e2(fc7 fc7Var) {
        return true;
    }

    @Override
    public final void f(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final CharacterStyle f0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final pyb f1() {
        return (yt9) this.b;
    }

    @Override
    public final void g(float f) {
        km8 km8Var;
        km8 km8Var2;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                ym8 ym8Var = photoViewer.g0;
                if (ym8Var != null && ym8Var.y && (km8Var2 = photoViewer.s3) != null) {
                    int i = photoViewer.q3.h - mtc.S;
                    km8Var2.O = ym8Var;
                    if (km8Var2.a0 != 0) {
                        km8Var2.a0 = 0L;
                        km8Var2.g0 = null;
                        km8Var2.f0 = null;
                        km8Var2.e0 = null;
                        km8Var2.b(-1);
                    }
                    if (i != 0) {
                        km8Var2.r = i;
                        int i2 = ((int) (i * f)) / 5;
                        if (km8Var2.n != i2) {
                            km8Var2.n = i2;
                        }
                    }
                    String h0 = bm.h0((int) ((ym8Var.getVideoDuration() * f) / 1000), false, false);
                    km8Var2.E = h0;
                    km8Var2.F = (int) Math.ceil(km8Var2.G.measureText(h0));
                    km8Var2.invalidate();
                    if (km8Var2.f != null) {
                        Utilities.e.a(km8Var2.f);
                    }
                    double videoDuration = (f * ym8Var.getVideoDuration()) / 1000.0d;
                    km8Var2.P = videoDuration;
                    String b = ym8Var.b((int) videoDuration);
                    if (b != null) {
                        km8Var2.R.c0(b, null, null, null, 0L);
                    }
                } else if (photoViewer.G2 != null && (km8Var = photoViewer.s3) != null) {
                    km8Var.e(photoViewer.S4, f, photoViewer.q3.h - mtc.S);
                }
                ((PhotoViewer) this.b).m2(true);
                ((PhotoViewer) this.b).S2();
                return;
            default:
                fc7 fc7Var = ((rp9) this.b).Q;
                if (fc7Var != null) {
                    fc7Var.b0 = f;
                    return;
                }
                return;
        }
    }

    @Override
    public final void g0(long j, int i, fg8 fg8Var) {
        int i2 = ProfileStoriesView.t0;
        ((c19) this.b).f(true, false);
        fg8Var.run();
    }

    @Override
    public final float get() {
        return ((gfb) this.b).G;
    }

    @Override
    public final CharSequence getContentDescription() {
        k1c k1cVar = (k1c) this.b;
        byte b = k1cVar.c;
        return String.valueOf(Math.round((k1cVar.b.getProgress() * (k1cVar.d - b)) + b));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final boolean h0() {
        return ((p3c) this.b).a();
    }

    @Override
    public final boolean h1(float f, float f2) {
        int M = bm.M(9.0f);
        RectF rectF = ((hnc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final int i2(View view) {
        return ni9.x(view) + ((ViewGroup.MarginLayoutParams) ((oi9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final int j() {
        im0 z2 = z2();
        if (z2 != null) {
            return z2.j();
        }
        return p0c.u0(p0c.A8, ((ProfileActivity) this.b).A0);
    }

    @Override
    public final boolean j0() {
        return true;
    }

    @Override
    public final boolean j2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final boolean k1(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void l(boolean z, float f) {
        k1c k1cVar = (k1c) this.b;
        ThemeActivity themeActivity = k1cVar.I;
        byte b = k1cVar.c;
        themeActivity.F0(Math.round(((k1cVar.d - b) * f) + b));
    }

    @Override
    public final vl0 l1() {
        return ((yt9) this.b).a;
    }

    @Override
    public final long l2(long j) {
        return 1L;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final int m0() {
        k1c k1cVar = (k1c) this.b;
        return k1cVar.d - k1cVar.c;
    }

    @Override
    public final kp6 m1() {
        return null;
    }

    @Override
    public final c8 m2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        g16 g16Var = (g16) this.b;
        int A = g16Var.A();
        g16Var.b(i, str, new kz6(runnable, z2, g16Var, (byte) 23), z);
        View z3 = g16Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override
    public final boolean n1() {
        wt9 wt9Var = ((yt9) this.b).H;
        if (wt9Var != null && ((dt9) wt9Var).a.d5()) {
            return true;
        }
        return false;
    }

    @Override
    public final long n2(long j, long j2) {
        return 1L;
    }

    @Override
    public final int o0() {
        return ((ni9) this.b).C();
    }

    @Override
    public final boolean o2() {
        return false;
    }

    @Override
    public final void onError(ctc ctcVar, Exception exc) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 2:
                return;
            default:
                bm.g3(new gx9(this, (byte) 17));
                return;
        }
    }

    @Override
    public final void onSeekFinished(ok okVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(ok okVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                cx8 cx8Var = (cx8) obj;
                bx8 bx8Var = cx8Var.M;
                bm.r(bx8Var);
                ctc ctcVar = cx8Var.E;
                if (ctcVar != null && ctcVar.c0()) {
                    bm.g3(bx8Var);
                    return;
                }
                return;
            default:
                e9a e9aVar = (e9a) obj;
                if (i == 4) {
                    e9aVar.dismiss();
                    return;
                }
                bm.r(e9aVar.a0);
                bm.h3(e9aVar.a0, 16L);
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
        switch (this.a) {
            case 2:
                ((cx8) this.b).h();
                return;
            default:
                return;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        byte b = this.a;
    }

    @Override
    public final boolean p0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final void q(int i) {
        m8d m8dVar = (m8d) this.b;
        if (!m8dVar.r && i == m8dVar.K) {
            m8dVar.j0(m8dVar.O.getText().toString().trim());
        }
    }

    @Override
    public final boolean q1() {
        return false;
    }

    @Override
    public final int r0() {
        im0 z2 = z2();
        if (z2 != null) {
            ProfileActivity profileActivity = (ProfileActivity) this.b;
            if (ProfileActivity.p0(profileActivity) != null && ProfileActivity.z0(profileActivity).A0) {
                return z2.r0();
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final boolean r1(fc7 fc7Var) {
        return xr1.a(fc7Var);
    }

    @Override
    public final void s() {
        yt9 yt9Var = (yt9) this.b;
        wt9 wt9Var = yt9Var.H;
        if (wt9Var != null) {
            ((dt9) wt9Var).a.b4(yt9Var.a);
        }
    }

    @Override
    public final boolean s1(yd2 yd2Var, int i) {
        if (i == ((p3c) this.b).E) {
            return true;
        }
        return false;
    }

    @Override
    public final void s2() {
        wt9 wt9Var = ((yt9) this.b).H;
        if (wt9Var != null) {
            ((dt9) wt9Var).a.e4();
        }
    }

    @Override
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void u0() {
        ((hnc) this.b).h.c(true);
    }

    @Override
    public final boolean u2(int i) {
        return false;
    }

    @Override
    public final boolean v(long j, int i, int i2, int i3, nob nobVar) {
        ImageReceiver imageReceiver;
        k69 k69Var;
        k69 k69Var2;
        k69 k69Var3;
        k69 k69Var4;
        nobVar.b = null;
        nobVar.c = null;
        c19 c19Var = (c19) this.b;
        z09 z09Var = c19Var.h;
        ArrayList arrayList = c19Var.x;
        if (c19Var.O < 0.2f) {
            nobVar.b = z09Var.getImageReceiver();
            nobVar.c = null;
            nobVar.a = z09Var;
            nobVar.h = 0.0f;
            nobVar.i = bm.q.y;
            nobVar.g = (View) c19Var.getParent();
            nobVar.d = c19Var.E;
            nobVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                k69 k69Var5 = (k69) arrayList.get(i4);
                if (k69Var5.e >= 1.0f && k69Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        k69Var3 = (k69) arrayList.get(i5);
                    } else {
                        k69Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        k69Var4 = (k69) arrayList.get(i6);
                    } else {
                        k69Var4 = null;
                    }
                    k69 d = ProfileStoriesView.d(k69Var3, k69Var4, k69Var5);
                    imageReceiver = k69Var5.b;
                    k69Var2 = d;
                    k69Var = k69Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                k69Var = null;
                k69Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        nobVar.c = imageReceiver;
        nobVar.b = null;
        nobVar.a = c19Var;
        nobVar.h = 0.0f;
        nobVar.i = bm.q.y;
        nobVar.g = (View) c19Var.getParent();
        if (k69Var != null && k69Var2 != null) {
            nobVar.f = new rh(this, new RectF(k69Var.m), k69Var, new RectF(k69Var2.m), k69Var2);
            return true;
        }
        nobVar.f = null;
        return true;
    }

    @Override
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        return false;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final void w1(int i, int i2) {
        wr9 wr9Var;
        wt9 wt9Var = ((yt9) this.b).H;
        if (wt9Var != null && (wr9Var = ((dt9) wt9Var).a.R3) != null) {
            wr9Var.f(i, i2);
        }
    }

    @Override
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final float x1() {
        im0 z2 = z2();
        if (z2 != null) {
            return z2.x1();
        }
        return 0.0f;
    }

    @Override
    public final ryb x2() {
        return null;
    }

    @Override
    public final boolean y0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                if (bm.G3()) {
                    ((y1a) obj).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                b41 k = ((o6b) obj).j().k(false);
                k.u = true;
                k.j();
                return true;
        }
    }

    @Override
    public final int y1() {
        im0 z2 = z2();
        if (z2 != null) {
            return z2.y1();
        }
        return 0;
    }

    @Override
    public final void z1() {
        pia piaVar = (pia) this.b;
        HashMap hashMap = piaVar.n;
        piaVar.getNotificationCenter().k(xw7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    public final im0 z2() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        if (ProfileActivity.c0(profileActivity) != null) {
            return ProfileActivity.d0(profileActivity).getMenuGlassColorProvider();
        }
        return null;
    }

    public hm8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
        byte b = this.a;
    }

    private final void B2() {
    }

    private final void C2() {
    }

    private final void G2() {
    }

    @Override
    public final void A() {
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void flush() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void q2() {
    }

    @Override
    public final void shutdown() {
    }

    @Override
    public final void start() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void u1() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void w2() {
    }

    private final void H2(ok okVar) {
    }

    private final void I2(ok okVar) {
    }

    private final void J2(ok okVar) {
    }

    private final void K2(ok okVar) {
    }

    private final void L2(ok okVar) {
    }

    private final void M2(ok okVar) {
    }

    private final void N2(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void C(yd2 yd2Var) {
    }

    @Override
    public final void E1(yd2 yd2Var) {
    }

    @Override
    public final void H(yd2 yd2Var) {
    }

    @Override
    public final void L0(yd2 yd2Var) {
    }

    @Override
    public final void S1(yd2 yd2Var) {
    }

    @Override
    public final void U0(yd2 yd2Var) {
    }

    @Override
    public final void U1(yd2 yd2Var) {
    }

    @Override
    public final void V(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void Y0(yd2 yd2Var) {
    }

    @Override
    public final void Z(fc7 fc7Var) {
    }

    @Override
    public final void a2(yd2 yd2Var) {
    }

    @Override
    public final void b1(yd2 yd2Var) {
    }

    @Override
    public final void d0(int i) {
    }

    @Override
    public final void e1(yd2 yd2Var) {
    }

    @Override
    public final void g1(yd2 yd2Var) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void i0(fc7 fc7Var) {
    }

    @Override
    public final void i1(CharSequence charSequence) {
    }

    @Override
    public final void k0(String str) {
    }

    @Override
    public final void k2(ArrayList arrayList) {
    }

    @Override
    public final void n0(yd2 yd2Var) {
    }

    @Override
    public final void o(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r2(yd2 yd2Var) {
    }

    @Override
    public final void v1(cc7 cc7Var) {
    }

    @Override
    public final void y2(yd2 yd2Var) {
    }

    private final void E2(ctc ctcVar, Exception exc) {
    }

    private final void F2(ctc ctcVar, Exception exc) {
    }

    @Override
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
    }

    @Override
    public final void J0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void W1(String str, String str2) {
    }

    @Override
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void b0(yd2 yd2Var, n68 n68Var) {
    }

    @Override
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void l0(yd2 yd2Var, int i) {
    }

    @Override
    public final void p(float f, float f2) {
    }

    @Override
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void t1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final long x(long j, long j2) {
        return j2;
    }

    @Override
    public final void y(int i, int i2) {
    }

    @Override
    public final void z0(yd2 yd2Var, long j) {
    }

    @Override
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void O1(View view, float f, float f2) {
    }

    @Override
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void V0(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void n(View view, float f, float f2) {
    }

    @Override
    public final void o1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void p2(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void s0(yd2 yd2Var, int i, int i2) {
    }

    @Override
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }

    @Override
    public final void z(yd2 yd2Var, float f, float f2) {
    }

    private final void O2(int i, int i2, float f, int i3) {
    }

    private final void P2(int i, int i2, float f, int i3) {
    }

    @Override
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void v0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
