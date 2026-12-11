package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class tf8 implements h63, ug8, ymc, h31, jm0, q45, cpc, um9, aq9, on9, na4, nnc, f3a, k6a, at5, OnCompleteListener, qy4, g9 {
    public final byte a;
    public Object b;

    public tf8(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                return;
            case 19:
                this.b = new HashSet();
                return;
            default:
                this.b = new a55((byte) 23);
                return;
        }
    }

    @Override
    public final boolean A1(int i) {
        if (i == ((dma) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final void B() {
        ((na4) this.b).B();
    }

    @Override
    public final void D(bq9 bq9Var, View view) {
        ko9 ko9Var = (ko9) this.b;
        uz5 K = uz5.K(ko9Var, view);
        K.h0 = true;
        ko9Var.getParentActivity();
        ko9Var.getResourceProvider();
        ko9Var.y0 = pq9.b(K, ko9Var, bq9Var, false);
    }

    @Override
    public final vn6 D0() {
        return null;
    }

    @Override
    public final void E() {
        ko9 ko9Var = (ko9) this.b;
        int i = 0;
        ko9Var.A0(false, true);
        int i2 = ko9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        ko9Var.D0(i, true);
    }

    @Override
    public final lub E0() {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var == null) {
                    return null;
                }
                return wp9Var.a.getTextSelectionHelper();
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var == null) {
                    return null;
                }
                return vp9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final int F() {
        kf9 kf9Var = (kf9) this.b;
        return kf9Var.n - kf9Var.B();
    }

    @Override
    public final int F0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return vo2.f(profileActivity.n2(), 352321535, xm0Var.a(xm0Var.d));
    }

    @Override
    public final int F1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return jwb.r1(profileActivity.n2(), xm0Var.a(xm0Var.b));
    }

    @Override
    public final void G(CharSequence charSequence) {
        jp9 jp9Var = ((kt9) this.b).F;
        if (jp9Var != null && charSequence != null && charSequence.length() > 0) {
            jp9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void G0() {
        vf8 vf8Var = ((wf8) this.b).a;
        if (vf8Var != null) {
            PhotoViewer photoViewer = ((gi8) vf8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override
    public final void H(i31 i31Var, s21 s21Var, t21 t21Var, cx cxVar) {
        ((nl8) this.b).g(false, s21Var, t21Var, cxVar);
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final void I(Editable editable) {
        kt9 kt9Var = (kt9) this.b;
        wl0 wl0Var = kt9Var.a;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = kt9Var.r.r2;
        }
        kt9Var.w();
        jp9 jp9Var = kt9Var.F;
        if (jp9Var != null && kt9Var.a != null) {
            jp9Var.a();
        }
    }

    @Override
    public final uz5 J(View view) {
        return uz5.K((ko9) this.b, view);
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void L() {
        ko9 ko9Var = (ko9) this.b;
        ko9Var.F0();
        kk3 kk3Var = ko9Var.z0;
        if (kk3Var == null) {
            return;
        }
        kk3Var.setLocked(ko9Var.k0());
    }

    @Override
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null && charSequence != null && charSequence.length() > 0) {
                    wp9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null && charSequence != null && charSequence.length() > 0) {
                    vp9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final kub M0() {
        switch (this.a) {
            case 12:
                return (lm9) this.b;
            default:
                return (zq9) this.b;
        }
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
    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        i09 i09Var = (i09) this.b;
        RectF rectF = i09Var.q;
        r45 r45Var = i09Var.h;
        if (i09Var.b == null) {
            return;
        }
        r45Var.b.set(i09Var.f);
        rectF.set(f, f2, f3, f4);
        r45Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override
    public final int Q(View view) {
        return kf9.v(view) + ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final void Q0(q6a q6aVar) {
        ((na4) this.b).Q0(q6aVar);
    }

    @Override
    public final void R(zp9 zp9Var, View view) {
        ko9 ko9Var = (ko9) this.b;
        uz5 K = uz5.K(ko9Var, view);
        K.h0 = true;
        ko9Var.y0 = pq9.c(K, ko9Var, ko9Var.getParentActivity(), ko9Var.getResourceProvider(), zp9Var, false);
    }

    public final void S(dh9 dh9Var) {
        for (int i = 0; i < dh9Var.d; i++) {
            ((HashSet) this.b).add(new zga(((Integer) dh9Var.get(i)).intValue()));
        }
    }

    public final defpackage.wo3 T(defpackage.jj2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf8.T(jj2):wo3");
    }

    @Override
    public final int U() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return vo2.f(profileActivity.n2(), 553648127, xm0Var.a(xm0Var.c));
    }

    @Override
    public final void V() {
        vf8 vf8Var = ((wf8) this.b).a;
        if (vf8Var != null) {
            ((gi8) vf8Var).a.f0.invalidate();
        }
    }

    @Override
    public final wl0 V0() {
        switch (this.a) {
            case 12:
                return ((lm9) this.b).a;
            default:
                return ((zq9) this.b).a;
        }
    }

    @Override
    public final vn6 W0() {
        return null;
    }

    public final void X(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        ko9 ko9Var = (ko9) this.b;
        FrameLayout frameLayout = ko9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        ko9Var.A0(z, true);
        return z;
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        z99 y;
        boolean[] zArr = (boolean[]) this.b;
        if (z && (y = imageReceiver.y()) != null && !zArr[0]) {
            y.J(0, false, false);
            am.f3(new im1(y, (byte) 0));
            zArr[0] = true;
        }
    }

    @Override
    public final boolean a1() {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var == null || !wp9Var.a.c5()) {
                    return false;
                }
                return true;
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var == null || !vp9Var.a.c5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void b(xt9 xt9Var, String str) {
        ko9 ko9Var = (ko9) this.b;
        x5c x5cVar = ko9Var.A0;
        if (x5cVar == null) {
            x5cVar = new x5c(new hj9(this, (byte) 3), ko9Var.getResourceProvider());
            ko9Var.A0 = x5cVar;
        }
        x5cVar.e(xt9Var, str);
    }

    @Override
    public final int b2() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return jwb.r1(profileActivity.n2(), xm0Var.a(xm0Var.e));
    }

    @Override
    public final void c(int i) {
        ((ko9) this.b).r0(74, i);
    }

    @Override
    public final void d(pn9 pn9Var) {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null) {
                    cq9 cq9Var = wp9Var.a;
                    cq9Var.p4(pn9Var);
                    cq9Var.q3.j(pn9Var, true);
                    return;
                }
                return;
            case 13:
            default:
                jp9 jp9Var = ((kt9) this.b).F;
                if (jp9Var != null) {
                    cq9 cq9Var2 = jp9Var.a;
                    cq9Var2.p4(pn9Var);
                    cq9Var2.q3.j(pn9Var, true);
                    return;
                }
                return;
            case 14:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null) {
                    cq9 cq9Var3 = vp9Var.a;
                    cq9Var3.p4(pn9Var);
                    cq9Var3.q3.j(pn9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void e() {
        dh8 dh8Var = (dh8) this.b;
        dh8Var.a.d0();
        dh8Var.b.d0();
    }

    @Override
    public final void f() {
        int i;
        ko9 ko9Var = (ko9) this.b;
        qp9 qp9Var = ko9Var.Q.w3;
        if (qp9Var != null && qp9Var.w() && ko9Var.Q.L4()) {
            i = 1;
        } else {
            i = 0;
        }
        ko9Var.D0(i, true);
        ko9Var.E0();
        ko9Var.C0();
    }

    @Override
    public final void f2() {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null) {
                    wp9Var.a.d4();
                    return;
                }
                return;
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null) {
                    vp9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void g() {
        ko9 ko9Var = (ko9) this.b;
        ko9Var.J0 = ko9Var.L0;
        ko9Var.A0(false, false);
        ko9Var.D0(2, true);
    }

    @Override
    public final CharSequence getContentDescription() {
        rkc rkcVar;
        gva gvaVar = (gva) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(gvaVar.s)) {
                sb.append(gvaVar.s);
            }
            fva fvaVar = gvaVar.r;
            if (fvaVar != null && (rkcVar = fvaVar.e) != null) {
                CharSequence charSequence = (CharSequence) rkcVar.g(0, Integer.valueOf(gvaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) gvaVar.r.e.g(-1, Integer.valueOf(gvaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) gvaVar.r.e.g(1, Integer.valueOf(gvaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            lf4.g(th, true);
            return gvaVar.s;
        }
    }

    @Override
    public final boolean h() {
        kt9 kt9Var = (kt9) this.b;
        jp9 jp9Var = kt9Var.F;
        if (jp9Var != null && kt9Var.a != null) {
            return jp9Var.a.c5();
        }
        return false;
    }

    @Override
    public final int h0() {
        fva fvaVar = ((gva) this.b).r;
        if (fvaVar == null) {
            return 0;
        }
        int[] iArr = fvaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * fvaVar.d;
        }
        return fvaVar.a() - fvaVar.b();
    }

    @Override
    public final void h1(int i, int i2) {
        oo9 oo9Var;
        oo9 oo9Var2;
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null && (oo9Var = wp9Var.a.S3) != null) {
                    oo9Var.f(i, i2);
                    return;
                }
                return;
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null && (oo9Var2 = vp9Var.a.S3) != null) {
                    oo9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final void i(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        ((nl8) this.b).g(true, s21Var, ct0Var, p62Var);
    }

    @Override
    public final void i0(boolean z) {
        ((wf8) this.b).c.setAspectLock(z);
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override
    public final void k(int i, int i2) {
        oo9 oo9Var;
        kt9 kt9Var = (kt9) this.b;
        jp9 jp9Var = kt9Var.F;
        if (jp9Var != null && kt9Var.a != null && (oo9Var = jp9Var.a.S3) != null) {
            oo9Var.f(i, i2);
        }
    }

    @Override
    public final boolean l() {
        if (((z5a) this.b).W.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void m(boolean z, float f) {
        int[] iArr;
        int round;
        gva gvaVar = (gva) this.b;
        fva fvaVar = gvaVar.r;
        if (fvaVar != null && gvaVar.n != null) {
            if (fvaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), gvaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), gvaVar.r.c.length - 1, 0);
                int[] iArr2 = gvaVar.r.c;
                round = Math.round(am.X1(Math.round(((float) (length - Math.floor(length))) * gvaVar.r.d) / gvaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((gvaVar.r.a() - gvaVar.r.b()) * f) + fvaVar.b());
            }
            int i = gvaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = gvaVar.f;
            if (i2 != round) {
                if (gvaVar.c(i2) != gvaVar.c(round)) {
                    am.Z3(gvaVar.e);
                }
                gvaVar.f = round;
                gvaVar.e(round, true);
                xkc xkcVar = gvaVar.n;
                if (xkcVar != null) {
                    xkcVar.a(Integer.valueOf(gvaVar.f));
                }
            }
        }
    }

    @Override
    public final void n(pn9 pn9Var, int i, int i2) {
        jp9 jp9Var;
        lub textSelectionHelper;
        kt9 kt9Var = (kt9) this.b;
        if (!kt9Var.H && i != i2 && (jp9Var = kt9Var.F) != null && (textSelectionHelper = jp9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != kt9Var) {
                kt9Var.post(new q01(this, pn9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final void o(int i) {
        dma dmaVar = (dma) this.b;
        gma gmaVar = dmaVar.L;
        dmaVar.s = i;
        if (dmaVar.w != i) {
            dmaVar.d.clear();
        }
        int i2 = dmaVar.K;
        if (dmaVar.b() == 0 && !dmaVar.e.e() && !dmaVar.J) {
            gmaVar.H1.e(false, true);
        } else {
            gmaVar.o2.b(i2);
        }
        dmaVar.f();
        int i3 = gma.P2;
        gmaVar.y0(true);
    }

    @Override
    public final dac o0(int i, int i2) {
        dac o0 = ((na4) this.b).o0(i, i2);
        if (i2 != 1) {
            return o0;
        }
        return new gs4(o0);
    }

    @Override
    public final void onComplete(Task task) {
        gc1 gc1Var = (gc1) this.b;
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                gc1Var.m(null);
                return;
            } else {
                gc1Var.resumeWith(task.getResult());
                return;
            }
        }
        gc1Var.resumeWith(new ul9(exception));
    }

    @Override
    public final void onContentChanged() {
        ko9 ko9Var = (ko9) this.b;
        if (ko9Var.z0 != null) {
            boolean p3 = ko9Var.Q.p3();
            ko9Var.M0 = p3;
            ko9Var.z0.h(p3);
            ko9Var.z0.invalidate();
        }
        kk3 kk3Var = ko9Var.z0;
        if (kk3Var != null) {
            kk3Var.setLocked(ko9Var.k0());
        }
        Runnable runnable = ko9Var.N0;
        am.r(runnable);
        am.g3(runnable, 1000L);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((zyb) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zyb zybVar = (zyb) this.b;
        Scroller scroller = zybVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            zybVar.c.fling((int) zybVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) zybVar.Y1, 0, Integer.MAX_VALUE);
            zybVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zyb zybVar = (zyb) this.b;
        Scroller scroller = zybVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        zybVar.Z1 = Utilities.i(zybVar.Z1 + f, zybVar.Y1, 0.0f);
        zybVar.Y0();
        zybVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void p() {
        switch (this.a) {
            case 12:
                lm9 lm9Var = (lm9) this.b;
                wp9 wp9Var = lm9Var.P;
                if (wp9Var != null) {
                    wp9Var.a.a4(lm9Var.a);
                    return;
                }
                return;
            default:
                zq9 zq9Var = (zq9) this.b;
                vp9 vp9Var = zq9Var.O;
                if (vp9Var != null) {
                    vp9Var.a.a4(zq9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final int q(View view) {
        return kf9.y(view) - ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void r(boolean z, float[] fArr) {
        ((z5a) this.b).W.d(z, fArr);
    }

    @Override
    public final float r1() {
        return 0.0f;
    }

    @Override
    public final void s(String str) {
        ((dh8) this.b).n0(str);
    }

    @Override
    public final int s1() {
        return 0;
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final void t1() {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null) {
                    cq9 cq9Var = wp9Var.a;
                    oo9 oo9Var = cq9Var.S3;
                    if (oo9Var != null) {
                        oo9Var.g();
                    }
                    cq9Var.q3.onContentChanged();
                    return;
                }
                return;
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null) {
                    cq9 cq9Var2 = vp9Var.a;
                    oo9 oo9Var2 = cq9Var2.S3;
                    if (oo9Var2 != null) {
                        oo9Var2.g();
                    }
                    cq9Var2.q3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final int u() {
        return ((kf9) this.b).F();
    }

    @Override
    public final void v(wl0 wl0Var) {
        ko9 ko9Var = (ko9) this.b;
        if (wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockMap) && am.K1(ko9Var)) {
            b32 b32Var = new b32(ko9Var.getParentActivity(), ko9Var, false, false, false, ko9Var.getResourceProvider());
            b32Var.d3 = new psf((byte) 24);
            b32Var.Q0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v4 = new zb8(ko9Var, wl0Var, b32Var, (byte) 6);
            b32Var.v0();
            b32Var.show();
        }
    }

    @Override
    public final boolean x(pn9 pn9Var) {
        return false;
    }

    @Override
    public final boolean z(pn9 pn9Var) {
        return false;
    }

    @Override
    public final void z0(boolean z) {
        vf8 vf8Var = ((wf8) this.b).a;
        if (vf8Var != null) {
            ((gi8) vf8Var).b(z);
        }
    }

    @Override
    public final void A() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void M(pn9 pn9Var) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void y(int i) {
    }

    public tf8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tf8(ArrayList arrayList) {
        this.a = (byte) 23;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final void j(pn9 pn9Var, boolean z) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }
}
