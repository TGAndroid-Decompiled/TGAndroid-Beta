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
public final class uu1 extends pwa {
    public int U;
    public int V;
    public int W;
    public final ArrayList a0;
    public final ArrayList b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public Paint e0;
    public int f0;
    public final su1 g0;
    public final su1 h0;
    public final RectF i0;
    public float j0;
    public float k0;
    public long l0;
    public boolean m0;
    public ColorDrawable n0;
    public final gw1 o0;

    public uu1(gw1 gw1Var, Context context, ir5 ir5Var) {
        super(context, ir5Var);
        this.o0 = gw1Var;
        this.U = 0;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.g0 = new kp5(this) {
            public final uu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(xob xobVar, RectF rectF) {
                byte b = r2;
                xobVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        gw1 gw1Var2 = this.b.o0;
                        if (gw1Var2.A0.e1() && gw1Var2.A0.getOverScrollMode() != 2) {
                            gw1Var2.A0.e(canvas, rectF);
                            return;
                        }
                        gw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = gw1Var2.A0.getChildCount();
                            es1 es1Var = gw1Var2.A0;
                            if (i < childCount) {
                                View childAt = es1Var.getChildAt(i);
                                if (!gw1Var2.Ua(childAt, rectF)) {
                                    if (childAt instanceof yd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        yd2 yd2Var = (yd2) childAt;
                                        if (yd2Var.K0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, yd2Var.W);
                                            yd2Var.L0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        gw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (yd2Var.m2()) {
                                            canvas.save();
                                            canvas.translate(yd2Var.getX(), yd2Var.getY());
                                            yd2Var.h1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof lm1;
                                        es1 es1Var2 = gw1Var2.A0;
                                        if (z) {
                                            es1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((lm1) childAt).L(canvas);
                                            canvas.restore();
                                        } else {
                                            es1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                es1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        uu1 uu1Var = this.b;
                        gw1 gw1Var3 = uu1Var.o0;
                        RectF rectF2 = uu1Var.i0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, uu1Var.getWidth(), uu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = gw1Var3.Gd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, gyb.j0(gyb.p1(f * 0.85f, gw1Var3.getThemedColor(gyb.X5))));
                            }
                            em0.b(uu1Var.g0, canvas, rectF, gw1Var3.A0, uu1Var, i2);
                            cv cvVar = gw1Var3.a4;
                            if (cvVar != null) {
                                em0.b(cvVar, canvas, rectF, cvVar, uu1Var, i3);
                            }
                            rs1 rs1Var = gw1Var3.F1;
                            if (rs1Var != null && rs1Var.getVisibility() == 0) {
                                int childCount2 = gw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = gw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof pw1) && childAt2.getVisibility() == 0) {
                                        uu1 uu1Var2 = ((pw1) childAt2).a.m1;
                                        em0.a(uu1Var2.h0, canvas, rectF, uu1Var2, uu1Var);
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
        this.h0 = new kp5(this) {
            public final uu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(xob xobVar, RectF rectF) {
                byte b = r2;
                xobVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        gw1 gw1Var2 = this.b.o0;
                        if (gw1Var2.A0.e1() && gw1Var2.A0.getOverScrollMode() != 2) {
                            gw1Var2.A0.e(canvas, rectF);
                            return;
                        }
                        gw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = gw1Var2.A0.getChildCount();
                            es1 es1Var = gw1Var2.A0;
                            if (i < childCount) {
                                View childAt = es1Var.getChildAt(i);
                                if (!gw1Var2.Ua(childAt, rectF)) {
                                    if (childAt instanceof yd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        yd2 yd2Var = (yd2) childAt;
                                        if (yd2Var.K0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, yd2Var.W);
                                            yd2Var.L0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        gw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (yd2Var.m2()) {
                                            canvas.save();
                                            canvas.translate(yd2Var.getX(), yd2Var.getY());
                                            yd2Var.h1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof lm1;
                                        es1 es1Var2 = gw1Var2.A0;
                                        if (z) {
                                            es1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((lm1) childAt).L(canvas);
                                            canvas.restore();
                                        } else {
                                            es1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                es1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        uu1 uu1Var = this.b;
                        gw1 gw1Var3 = uu1Var.o0;
                        RectF rectF2 = uu1Var.i0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, uu1Var.getWidth(), uu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = gw1Var3.Gd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, gyb.j0(gyb.p1(f * 0.85f, gw1Var3.getThemedColor(gyb.X5))));
                            }
                            em0.b(uu1Var.g0, canvas, rectF, gw1Var3.A0, uu1Var, i2);
                            cv cvVar = gw1Var3.a4;
                            if (cvVar != null) {
                                em0.b(cvVar, canvas, rectF, cvVar, uu1Var, i3);
                            }
                            rs1 rs1Var = gw1Var3.F1;
                            if (rs1Var != null && rs1Var.getVisibility() == 0) {
                                int childCount2 = gw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = gw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof pw1) && childAt2.getVisibility() == 0) {
                                        uu1 uu1Var2 = ((pw1) childAt2).a.m1;
                                        em0.a(uu1Var2.h0, canvas, rectF, uu1Var2, uu1Var);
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
        this.I = new tu1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        gw1 gw1Var = this.o0;
        gw1Var.m1.setTranslationY(f);
        aVar = ((e) gw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        nt1 nt1Var = gw1Var.Yb;
        if (nt1Var != null) {
            ht1 ht1Var = gw1Var.D1;
            if (ht1Var != null) {
                i = ht1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            nt1Var.setTranslationY(i);
        }
        xm5 xm5Var = gw1Var.L1;
        if (xm5Var != null) {
            xm5Var.setTranslationY(0.0f);
        }
        xm5 xm5Var2 = gw1Var.K1;
        if (xm5Var2 != null) {
            xm5Var2.setTranslationY(0.0f);
        }
        gw1Var.f1.setTranslationY(0.0f);
        gw1Var.R.setTranslationY(0.0f);
        gw1Var.V9 = 0.0f;
        gw1Var.m1.setBackgroundTranslation(0);
        r rVar = gw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        n91 n91Var = gw1Var.N2;
        if (n91Var != null) {
            gm0 gm0Var = (gm0) n91Var.b;
            gm0Var.u = 0.0f;
            gm0Var.d.invalidate();
        }
        gw1Var.setFragmentPanTranslationOffset(0);
        gw1Var.K7();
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
        o51 o51Var = this.o0.Y1;
        if (o51Var != null && o51Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.J();
    }

    @Override
    public final void N(Drawable drawable) {
        boolean z;
        boolean z2;
        gw1 gw1Var = this.o0;
        c6d c6dVar = gw1Var.Y;
        g55 c = c6dVar.c(drawable);
        float B = bm.B(c6dVar.b(c));
        float B2 = bm.B(c6dVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        gw1Var.Ec = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        gw1Var.Fc = z2;
        gw1Var.N.a = c;
        p55 p55Var = gw1Var.J;
        if (p55Var != null) {
            Iterator it = p55Var.w.iterator();
            while (it.hasNext()) {
                pm0 pm0Var = ((rm0) it.next()).j0;
                if (pm0Var != null) {
                    pm0Var.h = true;
                }
            }
        }
        p55 p55Var2 = gw1Var.K;
        if (p55Var2 != null) {
            Iterator it2 = p55Var2.w.iterator();
            while (it2.hasNext()) {
                pm0 pm0Var2 = ((rm0) it2.next()).j0;
                if (pm0Var2 != null) {
                    pm0Var2.h = true;
                }
            }
        }
        q02 q02Var = gw1Var.Z;
        if (q02Var != null) {
            if (gw1Var.Q7()) {
                i = gw1Var.getThemedColor(gyb.pa);
            }
            q02Var.setOverlayColor(i);
            gw1Var.Z.invalidate();
        }
        ac2 ac2Var = gw1Var.U;
        if (ac2Var != null) {
            ac2Var.invalidate();
        }
        gw1Var.m1.invalidate();
        Iterator it3 = gw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        gw1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, yd2 yd2Var, int i) {
        float f2;
        int save = canvas.save();
        gw1 gw1Var = this.o0;
        float x = yd2Var.getX() + gw1Var.A0.getLeft();
        float y = yd2Var.getY() + gw1Var.A0.getY() + yd2Var.getPaddingTop();
        if (yd2Var.a()) {
            f2 = yd2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(gw1Var.A0.getLeft(), f, gw1Var.A0.getRight(), ((((gw1Var.A0.getY() + gw1Var.A0.getMeasuredHeight()) - gw1Var.db) - gw1Var.w.e()) - gw1Var.Ad) - bm.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        yd2Var.setInvalidatesParent(true);
        if (i == 0) {
            yd2Var.y1(f2, canvas, true);
        } else if (i == 1) {
            yd2Var.g1(canvas, f2);
        } else if (i == 2) {
            if (yd2Var.getCurrentPosition() == null || (yd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            yd2Var.P0(f2, canvas, z);
        } else if (i == 3) {
            if (yd2Var.getCurrentPosition() == null || (yd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            yd2Var.U0(canvas, f2);
            if (!z) {
                yd2Var.p1(canvas, f2, null);
            }
        } else if (i == 4 && ((yd2Var.getCurrentPosition() == null || (yd2Var.getCurrentPosition().l & 1) != 0) && gw1Var.e9 != null)) {
            float f3 = (gw1Var.Z8 * gw1Var.c9) / 0.2f;
            canvas.save();
            yd2Var.t1(canvas, gw1Var.e9, f3, gw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            yd2Var.u1(this, canvas, gw1Var.f9, gw1Var.e9, f3);
            canvas.restore();
        }
        yd2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.M) {
            gw1 gw1Var = this.o0;
            if (view != gw1Var.N2 && view != gw1Var.F1 && view != gw1Var.L9 && view != gw1Var.Z && view != gw1Var.Z3 && view != gw1Var.n0 && !(view instanceof nva)) {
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
        gw1 gw1Var = this.o0;
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null && view == ws1Var.n0) {
            q02 q02Var = gw1Var.Z;
            if (q02Var != null) {
                i2 = indexOfChild(q02Var);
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
        ws1 ws1Var2 = gw1Var.a0;
        if (ws1Var2 != null && view == ws1Var2.n0) {
            jq0 jq0Var = (jq0) view;
            jq0Var.setBackgroundDrawable(gw1Var.L.c(jq0Var.c, gw1Var.E, false));
        }
        ws1 ws1Var3 = gw1Var.a0;
        if (ws1Var3 != null && view == (lVar = ws1Var3.D2)) {
            lVar.setBlurredBackgroundFactory(gw1Var.L);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        gw1 gw1Var = this.o0;
        if (gw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            gw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        rt1 rt1Var;
        gw1 gw1Var = this.o0;
        z02 z02Var = gw1Var.c4;
        if (z02Var != null) {
            z02Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (rt1Var = gw1Var.hb) != null && rt1Var.s) {
            rt1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        gw1 gw1Var = this.o0;
        wac wacVar = gw1Var.n0;
        if (view != wacVar && ((view == null || (view != this.M && view != this.N)) && view != gw1Var.Z && !(view instanceof nva) && wacVar != null)) {
            f = wacVar.getProgress() * gw1Var.n0.getContentWidth();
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

    public gw1 getChatActivity() {
        return this.o0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.o0.getThemedColor(gyb.oa);
        ColorDrawable colorDrawable = this.n0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.n0 = new ColorDrawable(themedColor);
        }
        return this.n0;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.o0.rb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public Drawable getNewDrawable() {
        gw1 gw1Var = this.o0;
        if (gw1Var.Q7()) {
            return getCompactBackground();
        }
        Drawable m = gw1Var.Ga.m();
        if (m != null) {
            return m;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.o0.Ga.g;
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
        ir5 ir5Var;
        ir5 ir5Var2;
        ir5 ir5Var3;
        es1 es1Var;
        super.onAttachedToWindow();
        gw1 gw1Var = this.o0;
        if (!gw1Var.rb) {
            ir5Var = ((e) gw1Var).parentLayout;
            if (ir5Var != null) {
                ir5Var2 = ((e) gw1Var).parentLayout;
                if (((ActionBarLayout) ir5Var2).b) {
                    kb kbVar = this.I;
                    ir5Var3 = ((e) gw1Var).parentLayout;
                    kbVar.b = (FrameLayout) ir5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.I.b = gw1Var.m1;
        }
        this.I.c();
        gw1Var.a0.setAdjustPanLayoutHelper(this.I);
        db7 db7Var = MediaController.y().v0;
        if (db7Var != null && ((db7Var.i4() || db7.N4(db7Var.k)) && db7Var.T == 0 && db7.B0(db7Var.k) == gw1Var.l6)) {
            MediaController.y().o0(gw1Var.d6(false), gw1Var.M8, gw1Var.K8, true);
        }
        hf2 hf2Var = gw1Var.ra;
        if (hf2Var != null) {
            hf2Var.G.I();
            qm qmVar = hf2Var.m0;
            if (qmVar != null && (es1Var = hf2Var.b0) != null) {
                qmVar.b(es1Var);
            }
            uv7.f(hf2Var.f0).b(hf2Var, 2);
        }
        gw1Var.Za.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        es1 es1Var;
        super.onDetachedFromWindow();
        this.I.d();
        gw1 gw1Var = this.o0;
        hf2 hf2Var = gw1Var.ra;
        if (hf2Var != null) {
            uv7.f(hf2Var.f0).n(hf2Var, 2);
            hf2Var.G.K();
            qm qmVar = hf2Var.m0;
            if (qmVar != null && (es1Var = hf2Var.b0) != null) {
                qmVar.o(es1Var);
            }
            hf2Var.R = 0.0f;
            hf2Var.Q = 0L;
            gw1Var.ra = null;
        }
        gw1Var.Za.j();
        bm.f3(new vc((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        gw1 gw1Var;
        n91 n91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (n91Var = (gw1Var = this.o0).N2) != null && n91Var.a() && gw1Var.N2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        gw1 gw1Var = this.o0;
        em0.d(gw1Var.R8, gw1Var.fragmentView);
        gw1Var.S8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.o0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        gw1 gw1Var = this.o0;
        gw1Var.U9 = i2;
        gw1Var.K7();
        gw1Var.M7();
    }
}
