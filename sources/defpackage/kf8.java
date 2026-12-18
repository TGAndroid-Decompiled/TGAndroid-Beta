package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.StickersActivity;
public final class kf8 implements pc1, jva, q7, ro8, j0d, chd, zm0, t95, o1d, cv9, iy9, xv9, re4, vzc, hca, w95, b2b, rwb {
    public final byte a;
    public Object b;

    public kf8(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = new HashMap();
                return;
            case 10:
                this.b = new sud((byte) 25);
                return;
            case 11:
                return;
            case 22:
                this.b = new HashSet();
                return;
            case 29:
                this.b = new jsf((byte) 18);
                return;
            default:
                this.b = new Paint();
                return;
        }
    }

    @Override
    public final void A(int i, int i2, float f, float f2, Matrix matrix) {
        boolean z;
        rt7 rt7Var = (rt7) this.b;
        if (rt7Var.t != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float intrinsicWidth = rt7Var.getIntrinsicWidth();
            float intrinsicHeight = rt7Var.getIntrinsicHeight();
            float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
            float f3 = intrinsicHeight * max;
            float f4 = (f2 - f3) / 2.0f;
            ((rt7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
            return;
        }
        rt7Var.e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final cu6 A0() {
        return null;
    }

    @Override
    public final void A1() {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null) {
                    ky9 ky9Var = ey9Var.a;
                    xw9 xw9Var = ky9Var.V3;
                    if (xw9Var != null) {
                        xw9Var.g();
                    }
                    ky9Var.t3.onContentChanged();
                    return;
                }
                return;
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null) {
                    ky9 ky9Var2 = dy9Var.a;
                    xw9 xw9Var2 = ky9Var2.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.g();
                    }
                    ky9Var2.t3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void B(boolean z, float[] fArr) {
        ((zea) this.b).a0.d(z, fArr);
    }

    @Override
    public final boolean B1(int i) {
        if (i == ((qva) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final int C1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        nn0 nn0Var = profileActivity.d6;
        return j6c.p1(profileActivity.u2(), nn0Var.a(nn0Var.b));
    }

    @Override
    public final void D(mm0 mm0Var) {
        tw9 tw9Var = (tw9) this.b;
        if (mm0Var != null && (mm0Var.b instanceof TL_iv.pageBlockMap) && cm.K1(tw9Var)) {
            d42 d42Var = new d42(tw9Var.getParentActivity(), tw9Var, false, false, false, tw9Var.getResourceProvider());
            d42Var.g3 = new e4g((byte) 25);
            d42Var.T0 = true;
            d42Var.E2.setVisibility(8);
            d42Var.y4 = new xj8(tw9Var, mm0Var, d42Var, (byte) 6);
            d42Var.u0();
            d42Var.show();
        }
    }

    @Override
    public final void E0() {
        ((re4) this.b).E0();
    }

    @Override
    public final void F(yv9 yv9Var, int i, int i2) {
        rx9 rx9Var;
        k4c textSelectionHelper;
        t1a t1aVar = (t1a) this.b;
        if (!t1aVar.K && i != i2 && (rx9Var = t1aVar.I) != null && (textSelectionHelper = rx9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != t1aVar) {
                t1aVar.post(new g11(this, yv9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final k4c F0() {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var == null) {
                    return null;
                }
                return ey9Var.a.getTextSelectionHelper();
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var == null) {
                    return null;
                }
                return dy9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final int G(View view) {
        return nn9.y(view) - ((ViewGroup.MarginLayoutParams) ((on9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final int G0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        nn0 nn0Var = profileActivity.d6;
        return lq2.f(profileActivity.u2(), 352321535, nn0Var.a(nn0Var.d));
    }

    @Override
    public final float H() {
        return y40.d(9.66f, zh0.h(((fhb) this.b).f0), 0);
    }

    @Override
    public final int I() {
        return ((fhb) this.b).g0;
    }

    @Override
    public final rkc I1(int i, int i2) {
        rkc I1 = ((re4) this.b).I1(i, i2);
        if (i2 != 1) {
            return I1;
        }
        return new sw4(I1);
    }

    @Override
    public final void J(jy9 jy9Var, View view) {
        tw9 tw9Var = (tw9) this.b;
        y56 K = y56.K(tw9Var, view);
        K.h0 = true;
        tw9Var.getParentActivity();
        tw9Var.getResourceProvider();
        tw9Var.B0 = xy9.b(K, tw9Var, jy9Var, false);
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void K() {
        tw9 tw9Var = (tw9) this.b;
        int i = 0;
        tw9Var.H0(false, true);
        int i2 = tw9Var.M0;
        if (i2 != 2) {
            i = i2;
        }
        tw9Var.K0(i, true);
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final void L() {
        switch (this.a) {
            case 1:
                return;
            default:
                ((StickersActivity) this.b).l0();
                return;
        }
    }

    @Override
    public final View L1(int i) {
        return ((nn9) this.b).q(i);
    }

    @Override
    public final boolean M(String str, ic1 ic1Var) {
        return false;
    }

    @Override
    public final boolean N(yv9 yv9Var) {
        return false;
    }

    @Override
    public final void N0(CharSequence charSequence) {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null && charSequence != null && charSequence.length() > 0) {
                    ey9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null && charSequence != null && charSequence.length() > 0) {
                    dy9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    @Override
    public final int O() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        nn0 nn0Var = profileActivity.d6;
        return lq2.f(profileActivity.u2(), 553648127, nn0Var.a(nn0Var.c));
    }

    @Override
    public final String O0() {
        return null;
    }

    public final void P() {
        HashMap hashMap = (HashMap) this.b;
        for (Map.Entry entry : hashMap.entrySet()) {
            cm.r((Runnable) entry.getValue());
        }
        hashMap.clear();
    }

    @Override
    public final y56 Q(View view) {
        return y56.K((tw9) this.b, view);
    }

    @Override
    public final void R() {
        tw9 tw9Var = (tw9) this.b;
        tw9Var.M0();
        ln3 ln3Var = tw9Var.C0;
        if (ln3Var == null) {
            return;
        }
        ln3Var.setLocked(tw9Var.q0());
    }

    @Override
    public final void S(hy9 hy9Var, View view) {
        tw9 tw9Var = (tw9) this.b;
        y56 K = y56.K(tw9Var, view);
        K.h0 = true;
        tw9Var.B0 = xy9.c(K, tw9Var, tw9Var.getParentActivity(), tw9Var.getResourceProvider(), hy9Var, false);
    }

    @Override
    public final void S1(sfa sfaVar) {
        ((re4) this.b).S1(sfaVar);
    }

    public final defpackage.e29 T(defpackage.yk2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf8.T(yk2):e29");
    }

    @Override
    public final int T1(View view) {
        return nn9.v(view) + ((ViewGroup.MarginLayoutParams) ((on9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final void U() {
        int i;
        int i2;
        so8 so8Var = (so8) this.b;
        c8 c8Var = so8Var.U;
        if (so8Var.c0) {
            i = 2131744944;
        } else {
            i = 2131744943;
        }
        c8Var.setText(on6.M0(i, null));
        c8 c8Var2 = so8Var.U;
        if (so8Var.c0) {
            i2 = 2131232233;
        } else {
            i2 = 2131232222;
        }
        c8Var2.setIcon(i2);
    }

    @Override
    public final int V0() {
        nn9 nn9Var = (nn9) this.b;
        return nn9Var.n - nn9Var.B();
    }

    public final void W(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final j4c X0() {
        switch (this.a) {
            case 15:
                return (tu9) this.b;
            default:
                return (hz9) this.b;
        }
    }

    @Override
    public final void Z0(CharSequence charSequence) {
        rx9 rx9Var = ((t1a) this.b).I;
        if (rx9Var != null && charSequence != null && charSequence.length() > 0) {
            rx9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void Z1() {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null) {
                    ey9Var.a.d4();
                    return;
                }
                return;
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null) {
                    dy9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(yv9 yv9Var) {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null) {
                    ky9 ky9Var = ey9Var.a;
                    ky9Var.p4(yv9Var);
                    ky9Var.t3.x(yv9Var, true);
                    return;
                }
                return;
            case 16:
            default:
                rx9 rx9Var = ((t1a) this.b).I;
                if (rx9Var != null) {
                    ky9 ky9Var2 = rx9Var.a;
                    ky9Var2.p4(yv9Var);
                    ky9Var2.t3.x(yv9Var, true);
                    return;
                }
                return;
            case 17:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null) {
                    ky9 ky9Var3 = dy9Var.a;
                    ky9Var3.p4(yv9Var);
                    ky9Var3.t3.x(yv9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean b(float f) {
        int[] iArr;
        tw9 tw9Var = (tw9) this.b;
        FrameLayout frameLayout = tw9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        tw9Var.H0(z, true);
        return z;
    }

    @Override
    public final mm0 b1() {
        switch (this.a) {
            case 15:
                return ((tu9) this.b).a;
            default:
                return ((hz9) this.b).a;
        }
    }

    @Override
    public final void c() {
        ap8 ap8Var = (ap8) this.b;
        ap8Var.a.j0();
        ap8Var.b.j0();
    }

    @Override
    public final cu6 c1() {
        return null;
    }

    @Override
    public final void d(g2a g2aVar, String str) {
        tw9 tw9Var = (tw9) this.b;
        igc igcVar = tw9Var.D0;
        if (igcVar == null) {
            igcVar = new igc(new dp9(this, (byte) 4), tw9Var.getResourceProvider());
            tw9Var.D0 = igcVar;
        }
        igcVar.e(g2aVar, str);
    }

    @Override
    public final void e(float f) {
        yr8 yr8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.J2 == null && ((yr8Var = photoViewer.j0) == null || !yr8Var.y)) {
            return;
        }
        if (!photoViewer.L8 && photoViewer.b8.getVisibility() == 0) {
            f = ((photoViewer.c8.getRightProgress() - photoViewer.c8.getLeftProgress()) * f) + photoViewer.c8.getLeftProgress();
        }
        long y0 = photoViewer.y0();
        if (y0 == -9223372036854775807L) {
            photoViewer.d3 = f;
        } else {
            photoViewer.C1((int) (f * ((float) y0)));
        }
        photoViewer.l2(false);
        photoViewer.x3 = false;
    }

    @Override
    public final boolean e1() {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var == null || !ey9Var.a.c5()) {
                    return false;
                }
                return true;
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var == null || !dy9Var.a.c5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final boolean f() {
        if (((zea) this.b).a0.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void g(float f) {
        jr8 jr8Var;
        jr8 jr8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        yr8 yr8Var = photoViewer.j0;
        if (yr8Var != null && yr8Var.y && (jr8Var2 = photoViewer.v3) != null) {
            int i = photoViewer.t3.h - k0d.S;
            jr8Var2.R = yr8Var;
            if (jr8Var2.d0 != 0) {
                jr8Var2.d0 = 0L;
                jr8Var2.j0 = null;
                jr8Var2.i0 = null;
                jr8Var2.h0 = null;
                jr8Var2.b(-1);
            }
            if (i != 0) {
                jr8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (jr8Var2.n != i2) {
                    jr8Var2.n = i2;
                }
            }
            String h0 = cm.h0((int) ((yr8Var.getVideoDuration() * f) / 1000), false, false);
            jr8Var2.H = h0;
            jr8Var2.I = (int) Math.ceil(jr8Var2.J.measureText(h0));
            jr8Var2.invalidate();
            if (jr8Var2.f != null) {
                Utilities.e.a(jr8Var2.f);
            }
            double videoDuration = (f * yr8Var.getVideoDuration()) / 1000.0d;
            jr8Var2.S = videoDuration;
            String b = yr8Var.b((int) videoDuration);
            if (b != null) {
                jr8Var2.U.d0(b, null, null, null, 0L);
            }
        } else if (photoViewer.J2 != null && (jr8Var = photoViewer.v3) != null) {
            jr8Var.e(photoViewer.V4, f, photoViewer.t3.h - k0d.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override
    public final long h() {
        return ((rt7) this.b).i0;
    }

    @Override
    public final void i(String str) {
        ((ap8) this.b).t0(str);
    }

    @Override
    public final int i0() {
        return ((nn9) this.b).F();
    }

    @Override
    public final int j() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        nn0 nn0Var = profileActivity.d6;
        return j6c.p1(profileActivity.u2(), nn0Var.a(nn0Var.e));
    }

    public final void k(hp9 hp9Var) {
        for (int i = 0; i < hp9Var.d; i++) {
            ((HashSet) this.b).add(new mqa(((Integer) hp9Var.get(i)).intValue()));
        }
    }

    @Override
    public final boolean l() {
        t1a t1aVar = (t1a) this.b;
        rx9 rx9Var = t1aVar.I;
        if (rx9Var != null && t1aVar.a != null) {
            return rx9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void m(int i) {
        ((tw9) this.b).x0(74, i);
    }

    @Override
    public final void m1(int i, int i2) {
        xw9 xw9Var;
        xw9 xw9Var2;
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null && (xw9Var = ey9Var.a.V3) != null) {
                    xw9Var.f(i, i2);
                    return;
                }
                return;
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null && (xw9Var2 = dy9Var.a.V3) != null) {
                    xw9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        int i;
        tw9 tw9Var = (tw9) this.b;
        xx9 xx9Var = tw9Var.T.z3;
        if (xx9Var != null && xx9Var.w() && tw9Var.T.L4()) {
            i = 1;
        } else {
            i = 0;
        }
        tw9Var.K0(i, true);
        tw9Var.L0();
        tw9Var.J0();
    }

    @Override
    public final float n1() {
        return 0.0f;
    }

    @Override
    public final void o(int i) {
        qva qvaVar = (qva) this.b;
        tva tvaVar = qvaVar.O;
        qvaVar.s = i;
        if (qvaVar.w != i) {
            qvaVar.d.clear();
        }
        int i2 = qvaVar.N;
        if (qvaVar.b() == 0 && !qvaVar.e.e() && !qvaVar.M) {
            tvaVar.K1.e(false, true);
        } else {
            tvaVar.r2.b(i2);
        }
        qvaVar.f();
        int i3 = tva.S2;
        tvaVar.x0(true);
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final void onContentChanged() {
        tw9 tw9Var = (tw9) this.b;
        if (tw9Var.C0 != null) {
            boolean p3 = tw9Var.T.p3();
            tw9Var.P0 = p3;
            tw9Var.C0.h(p3);
            tw9Var.C0.invalidate();
        }
        ln3 ln3Var = tw9Var.C0;
        if (ln3Var != null) {
            ln3Var.setLocked(tw9Var.q0());
        }
        Runnable runnable = tw9Var.Q0;
        cm.r(runnable);
        cm.g3(runnable, 1000L);
    }

    @Override
    public final void p(boolean z) {
        fhb fhbVar = (fhb) this.b;
        fo0 fo0Var = fhbVar.c0;
        if (fo0Var != null) {
            fo0Var.a(z, true);
        }
        xb5 xb5Var = fhbVar.s;
        if (xb5Var != null) {
            xb5Var.invalidate();
        }
    }

    @Override
    public final void q() {
        switch (this.a) {
            case 15:
                tu9 tu9Var = (tu9) this.b;
                ey9 ey9Var = tu9Var.S;
                if (ey9Var != null) {
                    ey9Var.a.a4(tu9Var.a);
                    return;
                }
                return;
            default:
                hz9 hz9Var = (hz9) this.b;
                dy9 dy9Var = hz9Var.R;
                if (dy9Var != null) {
                    dy9Var.a.a4(hz9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final void r() {
        tw9 tw9Var = (tw9) this.b;
        tw9Var.M0 = tw9Var.O0;
        tw9Var.H0(false, false);
        tw9Var.K0(2, true);
    }

    @Override
    public final boolean r0() {
        switch (this.a) {
            case 1:
                ((xl8) this.b).C0();
                return true;
            default:
                ((StickersActivity) this.b).l0();
                return true;
        }
    }

    @Override
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        i89 i89Var = (i89) this.b;
        RectF rectF = i89Var.q;
        x95 x95Var = i89Var.h;
        if (i89Var.b == null) {
            return;
        }
        x95Var.d(i89Var.f);
        rectF.set(f, f2, f3, f4);
        x95Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override
    public final void u(int i, int i2) {
        xw9 xw9Var;
        t1a t1aVar = (t1a) this.b;
        rx9 rx9Var = t1aVar.I;
        if (rx9Var != null && t1aVar.a != null && (xw9Var = rx9Var.a.V3) != null) {
            xw9Var.f(i, i2);
        }
    }

    @Override
    public final void v(Canvas canvas, qgd qgdVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(qgdVar.j);
        paint.setAlpha(qgdVar.a);
        canvas.drawRect(qgdVar.b, paint);
    }

    @Override
    public final boolean w0(yv9 yv9Var) {
        return false;
    }

    @Override
    public final void w1(Editable editable) {
        t1a t1aVar = (t1a) this.b;
        mm0 mm0Var = t1aVar.a;
        if (mm0Var != null) {
            mm0Var.s = true;
            mm0Var.r = t1aVar.r.u2;
        }
        t1aVar.w();
        rx9 rx9Var = t1aVar.I;
        if (rx9Var != null && t1aVar.a != null) {
            rx9Var.a();
        }
    }

    @Override
    public final void x1(pu7 pu7Var) {
        lg8 lg8Var = (lg8) this.b;
        if (!TextUtils.isEmpty(pu7Var.b)) {
            lg8Var.c0[0].setText(pu7Var.b);
        }
        if (!TextUtils.isEmpty(pu7Var.d)) {
            lg8Var.c0[1].setText(pu7Var.d);
        }
        if (!TextUtils.isEmpty(pu7Var.c)) {
            lg8Var.c0[2].setText(pu7Var.c);
        }
        int i = pu7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    lg8Var.x = "female";
                    lg8Var.c0[4].setText(on6.M0(2131747175, null));
                }
            } else {
                lg8Var.x = "male";
                lg8Var.c0[4].setText(on6.M0(2131747114, null));
            }
        }
        if (!TextUtils.isEmpty(pu7Var.m)) {
            String str = pu7Var.m;
            lg8Var.s = str;
            String str2 = (String) lg8Var.c1.get(str);
            if (str2 != null) {
                lg8Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(pu7Var.l)) {
            String str3 = pu7Var.l;
            lg8Var.w = str3;
            String str4 = (String) lg8Var.c1.get(str3);
            if (str4 != null) {
                lg8Var.c0[6].setText(str4);
            }
        }
        int i2 = pu7Var.k;
        if (i2 > 0 && pu7Var.j > 0 && pu7Var.i > 0) {
            lg8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(pu7Var.j), Integer.valueOf(pu7Var.i)));
        }
    }

    public final void z(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            cm.r(runnable2);
        }
    }

    @Override
    public final int z0() {
        return 0;
    }

    private final void V() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void C(String str) {
    }

    @Override
    public final void E(int i) {
    }

    @Override
    public final void F1(yv9 yv9Var) {
    }

    @Override
    public final void V1(ArrayList arrayList) {
    }

    @Override
    public final void x(yv9 yv9Var, boolean z) {
    }

    public kf8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public kf8(View view) {
        this.a = (byte) 26;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? it8Var = new it8(view, (byte) 19);
            it8Var.c = view;
            this.b = it8Var;
            return;
        }
        this.b = new it8(view, (byte) 19);
    }
}
