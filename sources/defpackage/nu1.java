package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.l;
import org.telegram.ui.Components.r;
public final class nu1 extends oya {
    public int U;
    public int V;
    public int W;
    public final ArrayList a0;
    public final ArrayList b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public Paint e0;
    public int f0;
    public final lu1 g0;
    public final lu1 h0;
    public final RectF i0;
    public float j0;
    public float k0;
    public long l0;
    public boolean m0;
    public ColorDrawable n0;
    public final zv1 o0;

    public nu1(zv1 zv1Var, Context context, tr5 tr5Var) {
        super(context, tr5Var);
        this.o0 = zv1Var;
        this.U = 0;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.g0 = new vp5(this) {
            public final nu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(erb erbVar, RectF rectF) {
                byte b = r2;
                erbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zv1 zv1Var2 = this.b.o0;
                        if (zv1Var2.B0.f1() && zv1Var2.B0.getOverScrollMode() != 2) {
                            zv1Var2.B0.e(canvas, rectF);
                            return;
                        }
                        zv1Var2.B0.H1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = zv1Var2.B0.getChildCount();
                            yr1 yr1Var = zv1Var2.B0;
                            if (i < childCount) {
                                View childAt = yr1Var.getChildAt(i);
                                if (!zv1Var2.Wa(childAt, rectF)) {
                                    if (childAt instanceof yd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        yd2 yd2Var = (yd2) childAt;
                                        if (yd2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, yd2Var.W);
                                            yd2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        zv1Var2.B0.drawChild(canvas, childAt, uptimeMillis);
                                        if (yd2Var.s2()) {
                                            canvas.save();
                                            canvas.translate(yd2Var.getX(), yd2Var.getY());
                                            yd2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof im1;
                                        yr1 yr1Var2 = zv1Var2.B0;
                                        if (z) {
                                            yr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((im1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            yr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                yr1Var.I1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        nu1 nu1Var = this.b;
                        zv1 zv1Var3 = nu1Var.o0;
                        RectF rectF2 = nu1Var.i0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nu1Var.getWidth(), nu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zv1Var3.Jd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, p0c.k0(p0c.p1(f * 0.85f, zv1Var3.getThemedColor(p0c.X5))));
                            }
                            dm0.b(nu1Var.g0, canvas, rectF, zv1Var3.B0, nu1Var, i2);
                            cv cvVar = zv1Var3.b4;
                            if (cvVar != null) {
                                dm0.b(cvVar, canvas, rectF, cvVar, nu1Var, i3);
                            }
                            ks1 ks1Var = zv1Var3.G1;
                            if (ks1Var != null && ks1Var.getVisibility() == 0) {
                                int childCount2 = zv1Var3.G1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zv1Var3.G1.getChildAt(i4);
                                    if ((childAt2 instanceof iw1) && childAt2.getVisibility() == 0) {
                                        nu1 nu1Var2 = ((iw1) childAt2).a.n1;
                                        dm0.a(nu1Var2.h0, canvas, rectF, nu1Var2, nu1Var);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.h0 = new vp5(this) {
            public final nu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(erb erbVar, RectF rectF) {
                byte b = r2;
                erbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zv1 zv1Var2 = this.b.o0;
                        if (zv1Var2.B0.f1() && zv1Var2.B0.getOverScrollMode() != 2) {
                            zv1Var2.B0.e(canvas, rectF);
                            return;
                        }
                        zv1Var2.B0.H1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = zv1Var2.B0.getChildCount();
                            yr1 yr1Var = zv1Var2.B0;
                            if (i < childCount) {
                                View childAt = yr1Var.getChildAt(i);
                                if (!zv1Var2.Wa(childAt, rectF)) {
                                    if (childAt instanceof yd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        yd2 yd2Var = (yd2) childAt;
                                        if (yd2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, yd2Var.W);
                                            yd2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        zv1Var2.B0.drawChild(canvas, childAt, uptimeMillis);
                                        if (yd2Var.s2()) {
                                            canvas.save();
                                            canvas.translate(yd2Var.getX(), yd2Var.getY());
                                            yd2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof im1;
                                        yr1 yr1Var2 = zv1Var2.B0;
                                        if (z) {
                                            yr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((im1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            yr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                yr1Var.I1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        nu1 nu1Var = this.b;
                        zv1 zv1Var3 = nu1Var.o0;
                        RectF rectF2 = nu1Var.i0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nu1Var.getWidth(), nu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zv1Var3.Jd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, p0c.k0(p0c.p1(f * 0.85f, zv1Var3.getThemedColor(p0c.X5))));
                            }
                            dm0.b(nu1Var.g0, canvas, rectF, zv1Var3.B0, nu1Var, i2);
                            cv cvVar = zv1Var3.b4;
                            if (cvVar != null) {
                                dm0.b(cvVar, canvas, rectF, cvVar, nu1Var, i3);
                            }
                            ks1 ks1Var = zv1Var3.G1;
                            if (ks1Var != null && ks1Var.getVisibility() == 0) {
                                int childCount2 = zv1Var3.G1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zv1Var3.G1.getChildAt(i4);
                                    if ((childAt2 instanceof iw1) && childAt2.getVisibility() == 0) {
                                        nu1 nu1Var2 = ((iw1) childAt2).a.n1;
                                        dm0.a(nu1Var2.h0, canvas, rectF, nu1Var2, nu1Var);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.i0 = new RectF();
        this.I = new mu1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        zv1 zv1Var = this.o0;
        zv1Var.n1.setTranslationY(f);
        aVar = ((e) zv1Var).actionBar;
        aVar.setTranslationY(0.0f);
        gt1 gt1Var = zv1Var.bc;
        if (gt1Var != null) {
            at1 at1Var = zv1Var.E1;
            if (at1Var != null) {
                i = at1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            gt1Var.setTranslationY(i);
        }
        in5 in5Var = zv1Var.M1;
        if (in5Var != null) {
            in5Var.setTranslationY(0.0f);
        }
        in5 in5Var2 = zv1Var.L1;
        if (in5Var2 != null) {
            in5Var2.setTranslationY(0.0f);
        }
        zv1Var.g1.setTranslationY(0.0f);
        zv1Var.S.setTranslationY(0.0f);
        zv1Var.X9 = 0.0f;
        zv1Var.n1.setBackgroundTranslation(0);
        r rVar = zv1Var.r3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        k91 k91Var = zv1Var.O2;
        if (k91Var != null) {
            fm0 fm0Var = (fm0) k91Var.b;
            fm0Var.u = 0.0f;
            fm0Var.d.invalidate();
        }
        zv1Var.setFragmentPanTranslationOffset(0);
        zv1Var.L7();
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final int J() {
        l51 l51Var = this.o0.Z1;
        if (l51Var != null && l51Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.J();
    }

    @Override
    public final void N(Drawable drawable) {
        boolean z;
        boolean z2;
        zv1 zv1Var = this.o0;
        j9d j9dVar = zv1Var.Z;
        p55 c = j9dVar.c(drawable);
        float B = bm.B(j9dVar.b(c));
        float B2 = bm.B(j9dVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        zv1Var.Hc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        zv1Var.Ic = z2;
        zv1Var.O.a = c;
        y55 y55Var = zv1Var.K;
        if (y55Var != null) {
            Iterator it = y55Var.w.iterator();
            while (it.hasNext()) {
                om0 om0Var = ((qm0) it.next()).h0;
                if (om0Var != null) {
                    om0Var.h = true;
                }
            }
        }
        y55 y55Var2 = zv1Var.L;
        if (y55Var2 != null) {
            Iterator it2 = y55Var2.w.iterator();
            while (it2.hasNext()) {
                om0 om0Var2 = ((qm0) it2.next()).h0;
                if (om0Var2 != null) {
                    om0Var2.h = true;
                }
            }
        }
        j02 j02Var = zv1Var.a0;
        if (j02Var != null) {
            if (zv1Var.R7()) {
                i = zv1Var.getThemedColor(p0c.pa);
            }
            j02Var.setOverlayColor(i);
            zv1Var.a0.invalidate();
        }
        zb2 zb2Var = zv1Var.V;
        if (zb2Var != null) {
            zb2Var.invalidate();
        }
        zv1Var.n1.invalidate();
        Iterator it3 = zv1Var.G.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        zv1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, yd2 yd2Var, int i) {
        float f2;
        int save = canvas.save();
        zv1 zv1Var = this.o0;
        float x = yd2Var.getX() + zv1Var.B0.getLeft();
        float y = yd2Var.getY() + zv1Var.B0.getY() + yd2Var.getPaddingTop();
        if (yd2Var.a()) {
            f2 = yd2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(zv1Var.B0.getLeft(), f, zv1Var.B0.getRight(), ((((zv1Var.B0.getY() + zv1Var.B0.getMeasuredHeight()) - zv1Var.fb) - zv1Var.w.e()) - zv1Var.Dd) - bm.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        yd2Var.setInvalidatesParent(true);
        if (i == 0) {
            yd2Var.z1(f2, canvas, true);
        } else if (i == 1) {
            yd2Var.h1(canvas, f2);
        } else if (i == 2) {
            if (yd2Var.getCurrentPosition() == null || (yd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            yd2Var.Q0(f2, canvas, z);
        } else if (i == 3) {
            if (yd2Var.getCurrentPosition() == null || (yd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            yd2Var.V0(canvas, f2);
            if (!z) {
                yd2Var.q1(canvas, f2, null);
            }
        } else if (i == 4 && ((yd2Var.getCurrentPosition() == null || (yd2Var.getCurrentPosition().l & 1) != 0) && zv1Var.g9 != null)) {
            float f3 = (zv1Var.b9 * zv1Var.e9) / 0.2f;
            canvas.save();
            yd2Var.u1(canvas, zv1Var.g9, f3, zv1Var.c9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            yd2Var.v1(this, canvas, zv1Var.h9, zv1Var.g9, f3);
            canvas.restore();
        }
        yd2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.M) {
            zv1 zv1Var = this.o0;
            if (view != zv1Var.O2 && view != zv1Var.G1 && view != zv1Var.N9 && view != zv1Var.a0 && view != zv1Var.a4 && view != zv1Var.o0 && !(view instanceof mxa)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        int i2;
        zv1 zv1Var = this.o0;
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null && view == ps1Var.n0) {
            j02 j02Var = zv1Var.a0;
            if (j02Var != null) {
                i2 = indexOfChild(j02Var);
            } else {
                i2 = -1;
            }
            if (i2 >= 0) {
                i = i2;
            }
            super.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
        ps1 ps1Var2 = zv1Var.b0;
        if (ps1Var2 != null && view == ps1Var2.n0) {
            hq0 hq0Var = (hq0) view;
            hq0Var.setBackgroundDrawable(zv1Var.M.c(hq0Var.c, zv1Var.F, false));
        }
        ps1 ps1Var3 = zv1Var.b0;
        if (ps1Var3 != null && view == (lVar = ps1Var3.D2)) {
            lVar.setBlurredBackgroundFactory(zv1Var.M);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        zv1 zv1Var = this.o0;
        if (zv1Var.d4 != null && motionEvent.getActionMasked() == 8) {
            zv1Var.d4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        kt1 kt1Var;
        zv1 zv1Var = this.o0;
        s02 s02Var = zv1Var.d4;
        if (s02Var != null) {
            s02Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (kt1Var = zv1Var.jb) != null && kt1Var.s) {
            kt1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        zv1 zv1Var = this.o0;
        ldc ldcVar = zv1Var.o0;
        if (view != ldcVar && ((view == null || (view != this.M && view != this.N)) && view != zv1Var.a0 && !(view instanceof mxa) && ldcVar != null)) {
            f = ldcVar.getProgress() * zv1Var.o0.getContentWidth();
        } else {
            f = 0.0f;
        }
        if (f <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-f, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public zv1 getChatActivity() {
        return this.o0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.o0.getThemedColor(p0c.oa);
        ColorDrawable colorDrawable = this.n0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.n0 = new ColorDrawable(themedColor);
        }
        return this.n0;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.o0.tb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public Drawable getNewDrawable() {
        zv1 zv1Var = this.o0;
        if (zv1Var.R7()) {
            return getCompactBackground();
        }
        Drawable l = zv1Var.Ia.l();
        if (l != null) {
            return l;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.o0.Ia.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        if (wallPaperSettings != null && wallPaperSettings.motion) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        tr5 tr5Var;
        tr5 tr5Var2;
        tr5 tr5Var3;
        yr1 yr1Var;
        super.onAttachedToWindow();
        zv1 zv1Var = this.o0;
        if (!zv1Var.tb) {
            tr5Var = ((e) zv1Var).parentLayout;
            if (tr5Var != null) {
                tr5Var2 = ((e) zv1Var).parentLayout;
                if (((ActionBarLayout) tr5Var2).b) {
                    kb kbVar = this.I;
                    tr5Var3 = ((e) zv1Var).parentLayout;
                    kbVar.b = (FrameLayout) tr5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.I.b = zv1Var.n1;
        }
        this.I.c();
        zv1Var.b0.setAdjustPanLayoutHelper(this.I);
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null && ((fc7Var.q4() || fc7.V4(fc7Var.k)) && fc7Var.T == 0 && fc7.E0(fc7Var.k) == zv1Var.m6)) {
            MediaController.y().o0(zv1Var.d6(false), zv1Var.O8, zv1Var.M8, true);
        }
        hf2 hf2Var = zv1Var.ta;
        if (hf2Var != null) {
            hf2Var.G.H();
            qm qmVar = hf2Var.m0;
            if (qmVar != null && (yr1Var = hf2Var.b0) != null) {
                qmVar.b(yr1Var);
            }
            xw7.f(hf2Var.f0).b(hf2Var, 2);
        }
        zv1Var.bb.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        yr1 yr1Var;
        super.onDetachedFromWindow();
        this.I.d();
        zv1 zv1Var = this.o0;
        hf2 hf2Var = zv1Var.ta;
        if (hf2Var != null) {
            xw7.f(hf2Var.f0).n(hf2Var, 2);
            hf2Var.G.J();
            qm qmVar = hf2Var.m0;
            if (qmVar != null && (yr1Var = hf2Var.b0) != null) {
                qmVar.o(yr1Var);
            }
            hf2Var.R = 0.0f;
            hf2Var.Q = 0L;
            zv1Var.ta = null;
        }
        zv1Var.bb.j();
        bm.g3(new vc((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zv1 zv1Var;
        k91 k91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (k91Var = (zv1Var = this.o0).O2) != null && k91Var.a() && zv1Var.O2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        zv1 zv1Var = this.o0;
        dm0.d(zv1Var.T8, zv1Var.fragmentView);
        zv1Var.U8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.o0.U4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        zv1 zv1Var = this.o0;
        zv1Var.W9 = i2;
        zv1Var.L7();
        zv1Var.N7();
    }
}
