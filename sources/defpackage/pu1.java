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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.l;
import org.telegram.ui.Components.s;
public final class pu1 extends zua {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final nu1 j0;
    public final nu1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final yv1 s0;

    public pu1(yv1 yv1Var, Context context, jr5 jr5Var) {
        super(context, jr5Var);
        this.s0 = yv1Var;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new lp5(this) {
            public final pu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(wmb wmbVar, RectF rectF) {
                byte b = r2;
                wmbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        yv1 yv1Var2 = this.b.s0;
                        if (yv1Var2.E0.f1() && yv1Var2.E0.getOverScrollMode() != 2) {
                            yv1Var2.E0.e(canvas, rectF);
                            return;
                        }
                        yv1Var2.E0.I1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = yv1Var2.E0.getChildCount();
                            cs1 cs1Var = yv1Var2.E0;
                            if (i < childCount) {
                                View childAt = cs1Var.getChildAt(i);
                                if (!yv1Var2.ib(childAt, rectF)) {
                                    if (childAt instanceof od2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        od2 od2Var = (od2) childAt;
                                        if (od2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, od2Var.c0);
                                            od2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        yv1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (od2Var.t2()) {
                                            canvas.save();
                                            canvas.translate(od2Var.getX(), od2Var.getY());
                                            od2Var.k1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof om1;
                                        cs1 cs1Var2 = yv1Var2.E0;
                                        if (z) {
                                            cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((om1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                cs1Var.J1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        pu1 pu1Var = this.b;
                        yv1 yv1Var3 = pu1Var.s0;
                        RectF rectF2 = pu1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, pu1Var.getWidth(), pu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = yv1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, aje.k0(aje.q1(f * 0.85f, yv1Var3.getThemedColor(aje.X5))));
                            }
                            vm0.b(pu1Var.j0, canvas, rectF, yv1Var3.E0, pu1Var, i2);
                            ov ovVar = yv1Var3.e4;
                            if (ovVar != null) {
                                vm0.b(ovVar, canvas, rectF, ovVar, pu1Var, i3);
                            }
                            ms1 ms1Var = yv1Var3.J1;
                            if (ms1Var != null && ms1Var.getVisibility() == 0) {
                                int childCount2 = yv1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = yv1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof gw1) && childAt2.getVisibility() == 0) {
                                        pu1 pu1Var2 = ((gw1) childAt2).a.q1;
                                        vm0.a(pu1Var2.k0, canvas, rectF, pu1Var2, pu1Var);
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
        this.k0 = new lp5(this) {
            public final pu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(wmb wmbVar, RectF rectF) {
                byte b = r2;
                wmbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        yv1 yv1Var2 = this.b.s0;
                        if (yv1Var2.E0.f1() && yv1Var2.E0.getOverScrollMode() != 2) {
                            yv1Var2.E0.e(canvas, rectF);
                            return;
                        }
                        yv1Var2.E0.I1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = yv1Var2.E0.getChildCount();
                            cs1 cs1Var = yv1Var2.E0;
                            if (i < childCount) {
                                View childAt = cs1Var.getChildAt(i);
                                if (!yv1Var2.ib(childAt, rectF)) {
                                    if (childAt instanceof od2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        od2 od2Var = (od2) childAt;
                                        if (od2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, od2Var.c0);
                                            od2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        yv1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (od2Var.t2()) {
                                            canvas.save();
                                            canvas.translate(od2Var.getX(), od2Var.getY());
                                            od2Var.k1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof om1;
                                        cs1 cs1Var2 = yv1Var2.E0;
                                        if (z) {
                                            cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((om1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                cs1Var.J1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        pu1 pu1Var = this.b;
                        yv1 yv1Var3 = pu1Var.s0;
                        RectF rectF2 = pu1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, pu1Var.getWidth(), pu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = yv1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, aje.k0(aje.q1(f * 0.85f, yv1Var3.getThemedColor(aje.X5))));
                            }
                            vm0.b(pu1Var.j0, canvas, rectF, yv1Var3.E0, pu1Var, i2);
                            ov ovVar = yv1Var3.e4;
                            if (ovVar != null) {
                                vm0.b(ovVar, canvas, rectF, ovVar, pu1Var, i3);
                            }
                            ms1 ms1Var = yv1Var3.J1;
                            if (ms1Var != null && ms1Var.getVisibility() == 0) {
                                int childCount2 = yv1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = yv1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof gw1) && childAt2.getVisibility() == 0) {
                                        pu1 pu1Var2 = ((gw1) childAt2).a.q1;
                                        vm0.a(pu1Var2.k0, canvas, rectF, pu1Var2, pu1Var);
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
        this.l0 = new RectF();
        this.L = new ou1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        yv1 yv1Var = this.s0;
        yv1Var.q1.setTranslationY(f);
        aVar = ((e) yv1Var).actionBar;
        aVar.setTranslationY(0.0f);
        it1 it1Var = yv1Var.fc;
        if (it1Var != null) {
            bt1 bt1Var = yv1Var.H1;
            if (bt1Var != null) {
                i = bt1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            it1Var.setTranslationY(i);
        }
        ym5 ym5Var = yv1Var.P1;
        if (ym5Var != null) {
            ym5Var.setTranslationY(0.0f);
        }
        ym5 ym5Var2 = yv1Var.O1;
        if (ym5Var2 != null) {
            ym5Var2.setTranslationY(0.0f);
        }
        yv1Var.j1.setTranslationY(0.0f);
        yv1Var.V.setTranslationY(0.0f);
        yv1Var.ca = 0.0f;
        yv1Var.q1.setBackgroundTranslation(0);
        s sVar = yv1Var.u3;
        if (sVar != null) {
            sVar.A0 = 0.0f;
            sVar.f0();
        }
        t91 t91Var = yv1Var.R2;
        if (t91Var != null) {
            xm0 xm0Var = (xm0) t91Var.b;
            xm0Var.u = 0.0f;
            xm0Var.d.invalidate();
        }
        yv1Var.setFragmentPanTranslationOffset(0);
        yv1Var.W7();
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
        w51 w51Var = this.s0.c2;
        if (w51Var != null && w51Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.J();
    }

    @Override
    public final void M(Drawable drawable) {
        boolean z;
        boolean z2;
        yv1 yv1Var = this.s0;
        rsf rsfVar = yv1Var.c0;
        u65 c = rsfVar.c(drawable);
        float B = nm.B(rsfVar.b(c));
        float B2 = nm.B(rsfVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        yv1Var.Nc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        yv1Var.Oc = z2;
        yv1Var.R.a = c;
        d75 d75Var = yv1Var.N;
        if (d75Var != null) {
            Iterator it = d75Var.w.iterator();
            while (it.hasNext()) {
                gn0 gn0Var = ((in0) it.next()).k0;
                if (gn0Var != null) {
                    gn0Var.h = true;
                }
            }
        }
        d75 d75Var2 = yv1Var.O;
        if (d75Var2 != null) {
            Iterator it2 = d75Var2.w.iterator();
            while (it2.hasNext()) {
                gn0 gn0Var2 = ((in0) it2.next()).k0;
                if (gn0Var2 != null) {
                    gn0Var2.h = true;
                }
            }
        }
        n02 n02Var = yv1Var.d0;
        if (n02Var != null) {
            if (fna.B0) {
                i = yv1Var.getThemedColor(aje.pa);
            }
            n02Var.setOverlayColor(i);
            yv1Var.d0.invalidate();
        }
        tb2 tb2Var = yv1Var.Y;
        if (tb2Var != null) {
            tb2Var.invalidate();
        }
        yv1Var.q1.invalidate();
        Iterator it3 = yv1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        yv1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, od2 od2Var, int i) {
        float f2;
        int save = canvas.save();
        yv1 yv1Var = this.s0;
        float x = od2Var.getX() + yv1Var.E0.getLeft();
        float y = od2Var.getY() + yv1Var.E0.getY() + od2Var.getPaddingTop();
        if (od2Var.a()) {
            f2 = od2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(yv1Var.E0.getLeft(), f, yv1Var.E0.getRight(), ((((yv1Var.E0.getY() + yv1Var.E0.getMeasuredHeight()) - yv1Var.kb) - yv1Var.w.e()) - yv1Var.Jd) - nm.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        od2Var.setInvalidatesParent(true);
        if (i == 0) {
            od2Var.C1(f2, canvas, true);
        } else if (i == 1) {
            od2Var.j1(canvas, f2);
        } else if (i == 2) {
            if (od2Var.getCurrentPosition() == null || (od2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            od2Var.R0(f2, canvas, z);
        } else if (i == 3) {
            if (od2Var.getCurrentPosition() == null || (od2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            od2Var.W0(canvas, f2);
            if (!z) {
                od2Var.s1(canvas, f2, null);
            }
        } else if (i == 4 && ((od2Var.getCurrentPosition() == null || (od2Var.getCurrentPosition().l & 1) != 0) && yv1Var.l9 != null)) {
            float f3 = (yv1Var.g9 * yv1Var.j9) / 0.2f;
            canvas.save();
            od2Var.x1(canvas, yv1Var.l9, f3, yv1Var.h9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            od2Var.y1(this, canvas, yv1Var.m9, yv1Var.l9, f3);
            canvas.restore();
        }
        od2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.P) {
            yv1 yv1Var = this.s0;
            if (view != yv1Var.R2 && view != yv1Var.J1 && view != yv1Var.S9 && view != yv1Var.d0 && view != yv1Var.d4 && view != yv1Var.r0 && !(view instanceof vta)) {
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
        yv1 yv1Var = this.s0;
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null && view == rs1Var.q0) {
            n02 n02Var = yv1Var.d0;
            if (n02Var != null) {
                i2 = indexOfChild(n02Var);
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
        rs1 rs1Var2 = yv1Var.e0;
        if (rs1Var2 != null && view == rs1Var2.q0) {
            wq0 wq0Var = (wq0) view;
            wq0Var.setBackgroundDrawable(yv1Var.P.c(wq0Var.c, yv1Var.I, false));
        }
        rs1 rs1Var3 = yv1Var.e0;
        if (rs1Var3 != null && view == (lVar = rs1Var3.G2)) {
            lVar.setBlurredBackgroundFactory(yv1Var.P);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        yv1 yv1Var = this.s0;
        if (yv1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            yv1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        mt1 mt1Var;
        yv1 yv1Var = this.s0;
        w02 w02Var = yv1Var.g4;
        if (w02Var != null) {
            w02Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (mt1Var = yv1Var.ob) != null && mt1Var.s) {
            mt1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        yv1 yv1Var = this.s0;
        nve nveVar = yv1Var.r0;
        if (view != nveVar && ((view == null || (view != this.P && view != this.Q)) && view != yv1Var.d0 && !(view instanceof vta) && nveVar != null)) {
            f = nveVar.getProgress() * yv1Var.r0.getContentWidth();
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

    public yv1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(aje.oa);
        ColorDrawable colorDrawable = this.q0;
        if (colorDrawable != null && this.r0 == themedColor) {
            return colorDrawable;
        }
        ColorDrawable colorDrawable2 = new ColorDrawable(themedColor);
        this.q0 = colorDrawable2;
        this.r0 = themedColor;
        return colorDrawable2;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.s0.yb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public Drawable getNewDrawable() {
        if (fna.B0) {
            return getCompactBackground();
        }
        Drawable m = this.s0.Na.m();
        if (m != null) {
            return m;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        s1d s1dVar = this.s0.Na.g;
        if (s1dVar == null) {
            return super.getNewDrawableMotion();
        }
        t1d t1dVar = s1dVar.settings;
        if (t1dVar != null && t1dVar.motion) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        jr5 jr5Var;
        jr5 jr5Var2;
        jr5 jr5Var3;
        cs1 cs1Var;
        super.onAttachedToWindow();
        yv1 yv1Var = this.s0;
        if (!yv1Var.yb) {
            jr5Var = ((e) yv1Var).parentLayout;
            if (jr5Var != null) {
                jr5Var2 = ((e) yv1Var).parentLayout;
                if (((ActionBarLayout) jr5Var2).b) {
                    ib ibVar = this.L;
                    jr5Var3 = ((e) yv1Var).parentLayout;
                    ibVar.b = (FrameLayout) jr5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.L.b = yv1Var.q1;
        }
        this.L.c();
        yv1Var.e0.setAdjustPanLayoutHelper(this.L);
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null && ((xa7Var.t4() || xa7.Y4(xa7Var.k)) && xa7Var.T == 0 && xa7.E0(xa7Var.k) == yv1Var.q6)) {
            MediaController.x().o0(yv1Var.l6(false), yv1Var.S8, yv1Var.Q8, true);
        }
        ve2 ve2Var = yv1Var.ya;
        if (ve2Var != null) {
            ve2Var.J.H();
            cn cnVar = ve2Var.p0;
            if (cnVar != null && (cs1Var = ve2Var.e0) != null) {
                cnVar.b(cs1Var);
            }
            yv7.f(ve2Var.i0).b(ve2Var, 2);
        }
        yv1Var.gb.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        cs1 cs1Var;
        super.onDetachedFromWindow();
        this.L.d();
        yv1 yv1Var = this.s0;
        ve2 ve2Var = yv1Var.ya;
        if (ve2Var != null) {
            yv7.f(ve2Var.i0).n(ve2Var, 2);
            ve2Var.J.J();
            cn cnVar = ve2Var.p0;
            if (cnVar != null && (cs1Var = ve2Var.e0) != null) {
                cnVar.o(cs1Var);
            }
            ve2Var.U = 0.0f;
            ve2Var.T = 0L;
            yv1Var.ya = null;
        }
        yv1Var.gb.j();
        nm.h3(new sd((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        yv1 yv1Var;
        t91 t91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (t91Var = (yv1Var = this.s0).R2) != null && t91Var.a() && yv1Var.R2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        yv1 yv1Var = this.s0;
        vm0.d(yv1Var.Y8, yv1Var.fragmentView);
        yv1Var.Z8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.s0.Y4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        yv1 yv1Var = this.s0;
        yv1Var.ba = i2;
        yv1Var.W7();
        yv1Var.Y7();
    }
}
