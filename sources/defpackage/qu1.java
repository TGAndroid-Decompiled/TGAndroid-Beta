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
public final class qu1 extends uwa {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final ou1 j0;
    public final ou1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final yv1 s0;

    public qu1(yv1 yv1Var, Context context, lr5 lr5Var) {
        super(context, lr5Var);
        this.s0 = yv1Var;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new np5(this) {
            public final qu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(epb epbVar, RectF rectF) {
                byte b = r2;
                epbVar.b = true;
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
                            es1 es1Var = yv1Var2.E0;
                            if (i < childCount) {
                                View childAt = es1Var.getChildAt(i);
                                if (!yv1Var2.ib(childAt, rectF)) {
                                    if (childAt instanceof pd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        pd2 pd2Var = (pd2) childAt;
                                        if (pd2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, pd2Var.c0);
                                            pd2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        yv1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (pd2Var.v2()) {
                                            canvas.save();
                                            canvas.translate(pd2Var.getX(), pd2Var.getY());
                                            pd2Var.k1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof pm1;
                                        es1 es1Var2 = yv1Var2.E0;
                                        if (z) {
                                            es1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((pm1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            es1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                es1Var.J1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        qu1 qu1Var = this.b;
                        yv1 yv1Var3 = qu1Var.s0;
                        RectF rectF2 = qu1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qu1Var.getWidth(), qu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = yv1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, yle.k0(yle.q1(f * 0.85f, yv1Var3.getThemedColor(yle.X5))));
                            }
                            vm0.b(qu1Var.j0, canvas, rectF, yv1Var3.E0, qu1Var, i2);
                            ov ovVar = yv1Var3.e4;
                            if (ovVar != null) {
                                vm0.b(ovVar, canvas, rectF, ovVar, qu1Var, i3);
                            }
                            os1 os1Var = yv1Var3.J1;
                            if (os1Var != null && os1Var.getVisibility() == 0) {
                                int childCount2 = yv1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = yv1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof gw1) && childAt2.getVisibility() == 0) {
                                        qu1 qu1Var2 = ((gw1) childAt2).a.q1;
                                        vm0.a(qu1Var2.k0, canvas, rectF, qu1Var2, qu1Var);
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
        this.k0 = new np5(this) {
            public final qu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(epb epbVar, RectF rectF) {
                byte b = r2;
                epbVar.b = true;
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
                            es1 es1Var = yv1Var2.E0;
                            if (i < childCount) {
                                View childAt = es1Var.getChildAt(i);
                                if (!yv1Var2.ib(childAt, rectF)) {
                                    if (childAt instanceof pd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        pd2 pd2Var = (pd2) childAt;
                                        if (pd2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, pd2Var.c0);
                                            pd2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        yv1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (pd2Var.v2()) {
                                            canvas.save();
                                            canvas.translate(pd2Var.getX(), pd2Var.getY());
                                            pd2Var.k1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof pm1;
                                        es1 es1Var2 = yv1Var2.E0;
                                        if (z) {
                                            es1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((pm1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            es1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                es1Var.J1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        qu1 qu1Var = this.b;
                        yv1 yv1Var3 = qu1Var.s0;
                        RectF rectF2 = qu1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qu1Var.getWidth(), qu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = yv1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, yle.k0(yle.q1(f * 0.85f, yv1Var3.getThemedColor(yle.X5))));
                            }
                            vm0.b(qu1Var.j0, canvas, rectF, yv1Var3.E0, qu1Var, i2);
                            ov ovVar = yv1Var3.e4;
                            if (ovVar != null) {
                                vm0.b(ovVar, canvas, rectF, ovVar, qu1Var, i3);
                            }
                            os1 os1Var = yv1Var3.J1;
                            if (os1Var != null && os1Var.getVisibility() == 0) {
                                int childCount2 = yv1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = yv1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof gw1) && childAt2.getVisibility() == 0) {
                                        qu1 qu1Var2 = ((gw1) childAt2).a.q1;
                                        vm0.a(qu1Var2.k0, canvas, rectF, qu1Var2, qu1Var);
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
        this.L = new pu1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        yv1 yv1Var = this.s0;
        yv1Var.q1.setTranslationY(f);
        aVar = ((e) yv1Var).actionBar;
        aVar.setTranslationY(0.0f);
        kt1 kt1Var = yv1Var.fc;
        if (kt1Var != null) {
            dt1 dt1Var = yv1Var.H1;
            if (dt1Var != null) {
                i = dt1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            kt1Var.setTranslationY(i);
        }
        an5 an5Var = yv1Var.P1;
        if (an5Var != null) {
            an5Var.setTranslationY(0.0f);
        }
        an5 an5Var2 = yv1Var.O1;
        if (an5Var2 != null) {
            an5Var2.setTranslationY(0.0f);
        }
        yv1Var.j1.setTranslationY(0.0f);
        yv1Var.V.setTranslationY(0.0f);
        yv1Var.ca = 0.0f;
        yv1Var.q1.setBackgroundTranslation(0);
        s sVar = yv1Var.u3;
        if (sVar != null) {
            sVar.B0 = 0.0f;
            sVar.f0();
        }
        u91 u91Var = yv1Var.R2;
        if (u91Var != null) {
            xm0 xm0Var = (xm0) u91Var.b;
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
        x51 x51Var = this.s0.c2;
        if (x51Var != null && x51Var.isShowing()) {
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
        lwf lwfVar = yv1Var.c0;
        v65 c = lwfVar.c(drawable);
        float B = nm.B(lwfVar.b(c));
        float B2 = nm.B(lwfVar.a(c));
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
        e75 e75Var = yv1Var.N;
        if (e75Var != null) {
            Iterator it = e75Var.w.iterator();
            while (it.hasNext()) {
                gn0 gn0Var = ((in0) it.next()).k0;
                if (gn0Var != null) {
                    gn0Var.h = true;
                }
            }
        }
        e75 e75Var2 = yv1Var.O;
        if (e75Var2 != null) {
            Iterator it2 = e75Var2.w.iterator();
            while (it2.hasNext()) {
                gn0 gn0Var2 = ((in0) it2.next()).k0;
                if (gn0Var2 != null) {
                    gn0Var2.h = true;
                }
            }
        }
        o02 o02Var = yv1Var.d0;
        if (o02Var != null) {
            if (apa.B0) {
                i = yv1Var.getThemedColor(yle.pa);
            }
            o02Var.setOverlayColor(i);
            yv1Var.d0.invalidate();
        }
        ub2 ub2Var = yv1Var.Y;
        if (ub2Var != null) {
            ub2Var.invalidate();
        }
        yv1Var.q1.invalidate();
        Iterator it3 = yv1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        yv1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, pd2 pd2Var, int i) {
        float f2;
        int save = canvas.save();
        yv1 yv1Var = this.s0;
        float x = pd2Var.getX() + yv1Var.E0.getLeft();
        float y = pd2Var.getY() + yv1Var.E0.getY() + pd2Var.getPaddingTop();
        if (pd2Var.a()) {
            f2 = pd2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(yv1Var.E0.getLeft(), f, yv1Var.E0.getRight(), ((((yv1Var.E0.getY() + yv1Var.E0.getMeasuredHeight()) - yv1Var.kb) - yv1Var.w.e()) - yv1Var.Jd) - nm.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        pd2Var.setInvalidatesParent(true);
        if (i == 0) {
            pd2Var.D1(f2, canvas, true);
        } else if (i == 1) {
            pd2Var.j1(canvas, f2);
        } else if (i == 2) {
            if (pd2Var.getCurrentPosition() == null || (pd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            pd2Var.R0(f2, canvas, z);
        } else if (i == 3) {
            if (pd2Var.getCurrentPosition() == null || (pd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            pd2Var.W0(canvas, f2);
            if (!z) {
                pd2Var.s1(canvas, f2, null);
            }
        } else if (i == 4 && ((pd2Var.getCurrentPosition() == null || (pd2Var.getCurrentPosition().l & 1) != 0) && yv1Var.l9 != null)) {
            float f3 = (yv1Var.g9 * yv1Var.j9) / 0.2f;
            canvas.save();
            pd2Var.x1(canvas, yv1Var.l9, f3, yv1Var.h9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            pd2Var.y1(this, canvas, yv1Var.m9, yv1Var.l9, f3);
            canvas.restore();
        }
        pd2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.P) {
            yv1 yv1Var = this.s0;
            if (view != yv1Var.R2 && view != yv1Var.J1 && view != yv1Var.S9 && view != yv1Var.d0 && view != yv1Var.d4 && view != yv1Var.r0 && !(view instanceof pva)) {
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
        ts1 ts1Var = yv1Var.e0;
        if (ts1Var != null && view == ts1Var.q0) {
            o02 o02Var = yv1Var.d0;
            if (o02Var != null) {
                i2 = indexOfChild(o02Var);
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
        ts1 ts1Var2 = yv1Var.e0;
        if (ts1Var2 != null && view == ts1Var2.q0) {
            wq0 wq0Var = (wq0) view;
            wq0Var.setBackgroundDrawable(yv1Var.P.c(wq0Var.c, yv1Var.I, false));
        }
        ts1 ts1Var3 = yv1Var.e0;
        if (ts1Var3 != null && view == (lVar = ts1Var3.G2)) {
            lVar.setBlurredBackgroundFactory(yv1Var.P);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.dispatchDraw(android.graphics.Canvas):void");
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
        ot1 ot1Var;
        yv1 yv1Var = this.s0;
        x02 x02Var = yv1Var.g4;
        if (x02Var != null) {
            x02Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (ot1Var = yv1Var.ob) != null && ot1Var.s) {
            ot1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        yv1 yv1Var = this.s0;
        rye ryeVar = yv1Var.r0;
        if (view != ryeVar && ((view == null || (view != this.P && view != this.Q)) && view != yv1Var.d0 && !(view instanceof pva) && ryeVar != null)) {
            f = ryeVar.getProgress() * yv1Var.r0.getContentWidth();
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
        int themedColor = this.s0.getThemedColor(yle.oa);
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
        if (apa.B0) {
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
        m4d m4dVar = this.s0.Na.g;
        if (m4dVar == null) {
            return super.getNewDrawableMotion();
        }
        n4d n4dVar = m4dVar.settings;
        if (n4dVar != null && n4dVar.motion) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        lr5 lr5Var;
        lr5 lr5Var2;
        lr5 lr5Var3;
        es1 es1Var;
        super.onAttachedToWindow();
        yv1 yv1Var = this.s0;
        if (!yv1Var.yb) {
            lr5Var = ((e) yv1Var).parentLayout;
            if (lr5Var != null) {
                lr5Var2 = ((e) yv1Var).parentLayout;
                if (((ActionBarLayout) lr5Var2).b) {
                    ib ibVar = this.L;
                    lr5Var3 = ((e) yv1Var).parentLayout;
                    ibVar.b = (FrameLayout) lr5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.L.b = yv1Var.q1;
        }
        this.L.c();
        yv1Var.e0.setAdjustPanLayoutHelper(this.L);
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null && ((dc7Var.u4() || dc7.Z4(dc7Var.k)) && dc7Var.T == 0 && dc7.E0(dc7Var.k) == yv1Var.q6)) {
            MediaController.x().o0(yv1Var.l6(false), yv1Var.S8, yv1Var.Q8, true);
        }
        we2 we2Var = yv1Var.ya;
        if (we2Var != null) {
            we2Var.J.H();
            cn cnVar = we2Var.p0;
            if (cnVar != null && (es1Var = we2Var.e0) != null) {
                cnVar.b(es1Var);
            }
            ex7.f(we2Var.i0).b(we2Var, 2);
        }
        yv1Var.gb.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        es1 es1Var;
        super.onDetachedFromWindow();
        this.L.d();
        yv1 yv1Var = this.s0;
        we2 we2Var = yv1Var.ya;
        if (we2Var != null) {
            ex7.f(we2Var.i0).n(we2Var, 2);
            we2Var.J.J();
            cn cnVar = we2Var.p0;
            if (cnVar != null && (es1Var = we2Var.e0) != null) {
                cnVar.o(es1Var);
            }
            we2Var.U = 0.0f;
            we2Var.T = 0L;
            yv1Var.ya = null;
        }
        yv1Var.gb.j();
        nm.h3(new sd((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        yv1 yv1Var;
        u91 u91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (u91Var = (yv1Var = this.s0).R2) != null && u91Var.a() && yv1Var.R2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.onMeasure(int, int):void");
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
