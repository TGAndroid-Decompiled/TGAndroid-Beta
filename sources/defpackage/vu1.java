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
public final class vu1 extends bva {
    public int T;
    public int U;
    public int V;
    public final ArrayList W;
    public final ArrayList a0;
    public final ArrayList b0;
    public final ArrayList c0;
    public Paint d0;
    public int e0;
    public final tu1 f0;
    public final tu1 g0;
    public final RectF h0;
    public float i0;
    public float j0;
    public long k0;
    public boolean l0;
    public ColorDrawable m0;
    public final hw1 n0;

    public vu1(hw1 hw1Var, Context context, iq5 iq5Var) {
        super(context, iq5Var);
        this.n0 = hw1Var;
        this.T = 0;
        this.W = new ArrayList();
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.f0 = new ko5(this) {
            public final vu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(anb anbVar, RectF rectF) {
                byte b = r2;
                anbVar.b = true;
            }

            @Override
            public final void f(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        hw1 hw1Var2 = this.b.n0;
                        if (hw1Var2.A0.e1() && hw1Var2.A0.getOverScrollMode() != 2) {
                            hw1Var2.A0.f(canvas, rectF);
                            return;
                        }
                        hw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = hw1Var2.A0.getChildCount();
                            fs1 fs1Var = hw1Var2.A0;
                            if (i < childCount) {
                                View childAt = fs1Var.getChildAt(i);
                                if (!hw1Var2.Ya(childAt, rectF)) {
                                    if (childAt instanceof td2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        td2 td2Var = (td2) childAt;
                                        if (td2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, td2Var.V);
                                            td2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        hw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (td2Var.n2()) {
                                            canvas.save();
                                            canvas.translate(td2Var.getX(), td2Var.getY());
                                            td2Var.j1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof mm1;
                                        fs1 fs1Var2 = hw1Var2.A0;
                                        if (z) {
                                            fs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((mm1) childAt).G(canvas);
                                            canvas.restore();
                                        } else {
                                            fs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                fs1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        vu1 vu1Var = this.b;
                        hw1 hw1Var3 = vu1Var.n0;
                        RectF rectF2 = vu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, vu1Var.getWidth(), vu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = hw1Var3.Hd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, jwb.l0(jwb.r1(f * 0.85f, hw1Var3.getThemedColor(jwb.d6))));
                            }
                            em0.b(vu1Var.f0, canvas, rectF, hw1Var3.A0, vu1Var, i2);
                            bv bvVar = hw1Var3.a4;
                            if (bvVar != null) {
                                em0.b(bvVar, canvas, rectF, bvVar, vu1Var, i3);
                            }
                            rs1 rs1Var = hw1Var3.F1;
                            if (rs1Var != null && rs1Var.getVisibility() == 0) {
                                int childCount2 = hw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = hw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof pw1) && childAt2.getVisibility() == 0) {
                                        vu1 vu1Var2 = ((pw1) childAt2).a.m1;
                                        em0.a(vu1Var2.g0, canvas, rectF, vu1Var2, vu1Var);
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
        this.g0 = new ko5(this) {
            public final vu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(anb anbVar, RectF rectF) {
                byte b = r2;
                anbVar.b = true;
            }

            @Override
            public final void f(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        hw1 hw1Var2 = this.b.n0;
                        if (hw1Var2.A0.e1() && hw1Var2.A0.getOverScrollMode() != 2) {
                            hw1Var2.A0.f(canvas, rectF);
                            return;
                        }
                        hw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = hw1Var2.A0.getChildCount();
                            fs1 fs1Var = hw1Var2.A0;
                            if (i < childCount) {
                                View childAt = fs1Var.getChildAt(i);
                                if (!hw1Var2.Ya(childAt, rectF)) {
                                    if (childAt instanceof td2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        td2 td2Var = (td2) childAt;
                                        if (td2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, td2Var.V);
                                            td2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        hw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (td2Var.n2()) {
                                            canvas.save();
                                            canvas.translate(td2Var.getX(), td2Var.getY());
                                            td2Var.j1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof mm1;
                                        fs1 fs1Var2 = hw1Var2.A0;
                                        if (z) {
                                            fs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((mm1) childAt).G(canvas);
                                            canvas.restore();
                                        } else {
                                            fs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                fs1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        vu1 vu1Var = this.b;
                        hw1 hw1Var3 = vu1Var.n0;
                        RectF rectF2 = vu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, vu1Var.getWidth(), vu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = hw1Var3.Hd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, jwb.l0(jwb.r1(f * 0.85f, hw1Var3.getThemedColor(jwb.d6))));
                            }
                            em0.b(vu1Var.f0, canvas, rectF, hw1Var3.A0, vu1Var, i2);
                            bv bvVar = hw1Var3.a4;
                            if (bvVar != null) {
                                em0.b(bvVar, canvas, rectF, bvVar, vu1Var, i3);
                            }
                            rs1 rs1Var = hw1Var3.F1;
                            if (rs1Var != null && rs1Var.getVisibility() == 0) {
                                int childCount2 = hw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = hw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof pw1) && childAt2.getVisibility() == 0) {
                                        vu1 vu1Var2 = ((pw1) childAt2).a.m1;
                                        em0.a(vu1Var2.g0, canvas, rectF, vu1Var2, vu1Var);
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
        this.h0 = new RectF();
        this.I = new uu1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        hw1 hw1Var = this.n0;
        hw1Var.m1.setTranslationY(f);
        aVar = ((e) hw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        nt1 nt1Var = hw1Var.Zb;
        if (nt1Var != null) {
            ht1 ht1Var = hw1Var.D1;
            if (ht1Var != null) {
                i = ht1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            nt1Var.setTranslationY(i);
        }
        xl5 xl5Var = hw1Var.L1;
        if (xl5Var != null) {
            xl5Var.setTranslationY(0.0f);
        }
        xl5 xl5Var2 = hw1Var.K1;
        if (xl5Var2 != null) {
            xl5Var2.setTranslationY(0.0f);
        }
        hw1Var.f1.setTranslationY(0.0f);
        hw1Var.R.setTranslationY(0.0f);
        hw1Var.V9 = 0.0f;
        hw1Var.W9 = 0.0f;
        hw1Var.m1.setBackgroundTranslation(0);
        r rVar = hw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        k91 k91Var = hw1Var.N2;
        if (k91Var != null) {
            gm0 gm0Var = (gm0) k91Var.b;
            gm0Var.u = 0.0f;
            gm0Var.d.invalidate();
        }
        hw1Var.setFragmentPanTranslationOffset(0);
        hw1Var.O7();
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
        o51 o51Var = this.n0.Y1;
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
        hw1 hw1Var = this.n0;
        v3d v3dVar = hw1Var.Y;
        q45 c = v3dVar.c(drawable);
        float B = am.B(v3dVar.b(c));
        float B2 = am.B(v3dVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        hw1Var.Fc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        hw1Var.Gc = z2;
        hw1Var.N.a = c;
        v45 v45Var = hw1Var.J;
        if (v45Var != null) {
            Iterator it = v45Var.w.iterator();
            while (it.hasNext()) {
                pm0 pm0Var = ((rm0) it.next()).j0;
                if (pm0Var != null) {
                    pm0Var.h = true;
                }
            }
        }
        v45 v45Var2 = hw1Var.K;
        if (v45Var2 != null) {
            Iterator it2 = v45Var2.w.iterator();
            while (it2.hasNext()) {
                pm0 pm0Var2 = ((rm0) it2.next()).j0;
                if (pm0Var2 != null) {
                    pm0Var2.h = true;
                }
            }
        }
        q02 q02Var = hw1Var.Z;
        if (q02Var != null) {
            if (hw1Var.U7()) {
                i = hw1Var.getThemedColor(jwb.va);
            }
            q02Var.setOverlayColor(i);
            hw1Var.Z.invalidate();
        }
        wb2 wb2Var = hw1Var.U;
        if (wb2Var != null) {
            wb2Var.invalidate();
        }
        hw1Var.m1.invalidate();
        Iterator it3 = hw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        hw1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, td2 td2Var, int i) {
        float f2;
        int save = canvas.save();
        hw1 hw1Var = this.n0;
        float x = td2Var.getX() + hw1Var.A0.getLeft();
        float y = td2Var.getY() + hw1Var.A0.getY() + td2Var.getPaddingTop();
        if (td2Var.a()) {
            f2 = td2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(hw1Var.A0.getLeft(), f, hw1Var.A0.getRight(), ((((hw1Var.A0.getY() + hw1Var.A0.getMeasuredHeight()) - hw1Var.eb) - hw1Var.w.e()) - hw1Var.Bd) - am.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        td2Var.setInvalidatesParent(true);
        if (i == 0) {
            td2Var.B1(f2, canvas, true);
        } else if (i == 1) {
            td2Var.i1(canvas, f2);
        } else if (i == 2) {
            if (td2Var.getCurrentPosition() == null || (td2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            td2Var.R0(f2, canvas, z);
        } else if (i == 3) {
            if (td2Var.getCurrentPosition() == null || (td2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            td2Var.W0(canvas, f2);
            if (!z) {
                td2Var.r1(canvas, f2, null);
            }
        } else if (i == 4 && ((td2Var.getCurrentPosition() == null || (td2Var.getCurrentPosition().l & 1) != 0) && hw1Var.e9 != null)) {
            float f3 = (hw1Var.Z8 * hw1Var.c9) / 0.2f;
            canvas.save();
            td2Var.v1(canvas, hw1Var.e9, f3, hw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            td2Var.w1(this, canvas, hw1Var.f9, hw1Var.e9, f3);
            canvas.restore();
        }
        td2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.M) {
            hw1 hw1Var = this.n0;
            if (view != hw1Var.N2 && view != hw1Var.F1 && view != hw1Var.L9 && view != hw1Var.Z && view != hw1Var.Z3 && view != hw1Var.n0 && !(view instanceof zta)) {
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
        hw1 hw1Var = this.n0;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null && view == ws1Var.n0) {
            q02 q02Var = hw1Var.Z;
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
        ws1 ws1Var2 = hw1Var.a0;
        if (ws1Var2 != null && view == ws1Var2.n0) {
            jq0 jq0Var = (jq0) view;
            jq0Var.setBackgroundDrawable(hw1Var.L.c(jq0Var.c, hw1Var.E, false));
        }
        ws1 ws1Var3 = hw1Var.a0;
        if (ws1Var3 != null && view == (lVar = ws1Var3.D2)) {
            lVar.setBlurredBackgroundFactory(hw1Var.L);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        hw1 hw1Var = this.n0;
        if (hw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            hw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        rt1 rt1Var;
        hw1 hw1Var = this.n0;
        z02 z02Var = hw1Var.c4;
        if (z02Var != null) {
            z02Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (rt1Var = hw1Var.ib) != null && rt1Var.s) {
            rt1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        hw1 hw1Var = this.n0;
        s8c s8cVar = hw1Var.n0;
        if (view != s8cVar && ((view == null || (view != this.M && view != this.N)) && view != hw1Var.Z && !(view instanceof zta) && s8cVar != null)) {
            f = s8cVar.getProgress() * hw1Var.n0.getContentWidth();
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

    public hw1 getChatActivity() {
        return this.n0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.n0.getThemedColor(jwb.ua);
        ColorDrawable colorDrawable = this.m0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.m0 = new ColorDrawable(themedColor);
        }
        return this.m0;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.n0.sb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public Drawable getNewDrawable() {
        hw1 hw1Var = this.n0;
        if (hw1Var.U7()) {
            return getCompactBackground();
        }
        Drawable m = hw1Var.Ha.m();
        if (m != null) {
            return m;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.n0.Ha.g;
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
        iq5 iq5Var;
        iq5 iq5Var2;
        iq5 iq5Var3;
        fs1 fs1Var;
        super.onAttachedToWindow();
        hw1 hw1Var = this.n0;
        if (!hw1Var.sb) {
            iq5Var = ((e) hw1Var).parentLayout;
            if (iq5Var != null) {
                iq5Var2 = ((e) hw1Var).parentLayout;
                if (((ActionBarLayout) iq5Var2).b) {
                    jb jbVar = this.I;
                    iq5Var3 = ((e) hw1Var).parentLayout;
                    jbVar.b = (FrameLayout) iq5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.I.b = hw1Var.m1;
        }
        this.I.c();
        hw1Var.a0.setAdjustPanLayoutHelper(this.I);
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null && ((ca7Var.h4() || ca7.L4(ca7Var.k)) && ca7Var.T == 0 && ca7.B0(ca7Var.k) == hw1Var.l6)) {
            MediaController.y().p0(hw1Var.f6(false), hw1Var.M8, hw1Var.K8, true);
        }
        ye2 ye2Var = hw1Var.sa;
        if (ye2Var != null) {
            ye2Var.G.I();
            pm pmVar = ye2Var.l0;
            if (pmVar != null && (fs1Var = ye2Var.b0) != null) {
                pmVar.b(fs1Var);
            }
            ru7.f(ye2Var.f0).b(ye2Var, 2);
        }
        hw1Var.ab.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        fs1 fs1Var;
        super.onDetachedFromWindow();
        this.I.d();
        hw1 hw1Var = this.n0;
        ye2 ye2Var = hw1Var.sa;
        if (ye2Var != null) {
            ru7.f(ye2Var.f0).n(ye2Var, 2);
            ye2Var.G.K();
            pm pmVar = ye2Var.l0;
            if (pmVar != null && (fs1Var = ye2Var.b0) != null) {
                pmVar.o(fs1Var);
            }
            ye2Var.R = 0.0f;
            ye2Var.Q = 0L;
            hw1Var.sa = null;
        }
        hw1Var.ab.j();
        am.f3(new uc((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hw1 hw1Var;
        k91 k91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (k91Var = (hw1Var = this.n0).N2) != null && k91Var.a() && hw1Var.N2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        hw1 hw1Var = this.n0;
        em0.d(hw1Var.R8, hw1Var.fragmentView);
        hw1Var.S8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.n0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        hw1 hw1Var = this.n0;
        hw1Var.U9 = i2;
        hw1Var.O7();
        hw1Var.Q7();
    }
}
