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
import org.telegram.ui.Components.s;
public final class nv1 extends l4b {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final lv1 j0;
    public final lv1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public final zw1 r0;

    public nv1(zw1 zw1Var, Context context, aw5 aw5Var) {
        super(context, aw5Var);
        this.r0 = zw1Var;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new cu5(this) {
            public final nv1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(xwb xwbVar, RectF rectF) {
                byte b = r2;
                xwbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zw1 zw1Var2 = this.b.r0;
                        if (zw1Var2.D0.e1() && zw1Var2.D0.getOverScrollMode() != 2) {
                            zw1Var2.D0.e(canvas, rectF);
                            return;
                        }
                        zw1Var2.D0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = zw1Var2.D0.getChildCount();
                            xs1 xs1Var = zw1Var2.D0;
                            if (i < childCount) {
                                View childAt = xs1Var.getChildAt(i);
                                if (!zw1Var2.bb(childAt, rectF)) {
                                    if (childAt instanceof bf2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        bf2 bf2Var = (bf2) childAt;
                                        if (bf2Var.K0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, bf2Var.c0);
                                            bf2Var.L0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        zw1Var2.D0.drawChild(canvas, childAt, uptimeMillis);
                                        if (bf2Var.n2()) {
                                            canvas.save();
                                            canvas.translate(bf2Var.getX(), bf2Var.getY());
                                            bf2Var.h1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof hn1;
                                        xs1 xs1Var2 = zw1Var2.D0;
                                        if (z) {
                                            xs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((hn1) childAt).J(canvas);
                                            canvas.restore();
                                        } else {
                                            xs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                xs1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        nv1 nv1Var = this.b;
                        zw1 zw1Var3 = nv1Var.r0;
                        RectF rectF2 = nv1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nv1Var.getWidth(), nv1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zw1Var3.Kd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, j6c.j0(j6c.p1(f * 0.85f, zw1Var3.getThemedColor(j6c.X5))));
                            }
                            um0.b(nv1Var.j0, canvas, rectF, zw1Var3.D0, nv1Var, i2);
                            ev evVar = zw1Var3.d4;
                            if (evVar != null) {
                                um0.b(evVar, canvas, rectF, evVar, nv1Var, i3);
                            }
                            jt1 jt1Var = zw1Var3.I1;
                            if (jt1Var != null && jt1Var.getVisibility() == 0) {
                                int childCount2 = zw1Var3.I1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zw1Var3.I1.getChildAt(i4);
                                    if ((childAt2 instanceof ix1) && childAt2.getVisibility() == 0) {
                                        nv1 nv1Var2 = ((ix1) childAt2).a.p1;
                                        um0.a(nv1Var2.k0, canvas, rectF, nv1Var2, nv1Var);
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
        this.k0 = new cu5(this) {
            public final nv1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(xwb xwbVar, RectF rectF) {
                byte b = r2;
                xwbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zw1 zw1Var2 = this.b.r0;
                        if (zw1Var2.D0.e1() && zw1Var2.D0.getOverScrollMode() != 2) {
                            zw1Var2.D0.e(canvas, rectF);
                            return;
                        }
                        zw1Var2.D0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = zw1Var2.D0.getChildCount();
                            xs1 xs1Var = zw1Var2.D0;
                            if (i < childCount) {
                                View childAt = xs1Var.getChildAt(i);
                                if (!zw1Var2.bb(childAt, rectF)) {
                                    if (childAt instanceof bf2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        bf2 bf2Var = (bf2) childAt;
                                        if (bf2Var.K0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, bf2Var.c0);
                                            bf2Var.L0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        zw1Var2.D0.drawChild(canvas, childAt, uptimeMillis);
                                        if (bf2Var.n2()) {
                                            canvas.save();
                                            canvas.translate(bf2Var.getX(), bf2Var.getY());
                                            bf2Var.h1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof hn1;
                                        xs1 xs1Var2 = zw1Var2.D0;
                                        if (z) {
                                            xs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((hn1) childAt).J(canvas);
                                            canvas.restore();
                                        } else {
                                            xs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                xs1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        nv1 nv1Var = this.b;
                        zw1 zw1Var3 = nv1Var.r0;
                        RectF rectF2 = nv1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nv1Var.getWidth(), nv1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zw1Var3.Kd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, j6c.j0(j6c.p1(f * 0.85f, zw1Var3.getThemedColor(j6c.X5))));
                            }
                            um0.b(nv1Var.j0, canvas, rectF, zw1Var3.D0, nv1Var, i2);
                            ev evVar = zw1Var3.d4;
                            if (evVar != null) {
                                um0.b(evVar, canvas, rectF, evVar, nv1Var, i3);
                            }
                            jt1 jt1Var = zw1Var3.I1;
                            if (jt1Var != null && jt1Var.getVisibility() == 0) {
                                int childCount2 = zw1Var3.I1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zw1Var3.I1.getChildAt(i4);
                                    if ((childAt2 instanceof ix1) && childAt2.getVisibility() == 0) {
                                        nv1 nv1Var2 = ((ix1) childAt2).a.p1;
                                        um0.a(nv1Var2.k0, canvas, rectF, nv1Var2, nv1Var);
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
        this.L = new mv1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        zw1 zw1Var = this.r0;
        zw1Var.p1.setTranslationY(f);
        aVar = ((e) zw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        fu1 fu1Var = zw1Var.cc;
        if (fu1Var != null) {
            zt1 zt1Var = zw1Var.G1;
            if (zt1Var != null) {
                i = zt1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            fu1Var.setTranslationY(i);
        }
        pr5 pr5Var = zw1Var.O1;
        if (pr5Var != null) {
            pr5Var.setTranslationY(0.0f);
        }
        pr5 pr5Var2 = zw1Var.N1;
        if (pr5Var2 != null) {
            pr5Var2.setTranslationY(0.0f);
        }
        zw1Var.i1.setTranslationY(0.0f);
        zw1Var.U.setTranslationY(0.0f);
        zw1Var.Z9 = 0.0f;
        zw1Var.p1.setBackgroundTranslation(0);
        s sVar = zw1Var.t3;
        if (sVar != null) {
            sVar.A0 = 0.0f;
            sVar.c0();
        }
        ea1 ea1Var = zw1Var.Q2;
        if (ea1Var != null) {
            wm0 wm0Var = (wm0) ea1Var.b;
            wm0Var.u = 0.0f;
            wm0Var.d.invalidate();
        }
        zw1Var.setFragmentPanTranslationOffset(0);
        zw1Var.R7();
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
        f61 f61Var = this.r0.b2;
        if (f61Var != null && f61Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.J();
    }

    @Override
    public final void M(Drawable drawable) {
        boolean z;
        boolean z2;
        zw1 zw1Var = this.r0;
        kgd kgdVar = zw1Var.b0;
        t95 c = kgdVar.c(drawable);
        float B = cm.B(kgdVar.b(c));
        float B2 = cm.B(kgdVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        zw1Var.Ic = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        zw1Var.Jc = z2;
        zw1Var.Q.a = c;
        ca5 ca5Var = zw1Var.M;
        if (ca5Var != null) {
            Iterator it = ca5Var.w.iterator();
            while (it.hasNext()) {
                fn0 fn0Var = ((hn0) it.next()).m0;
                if (fn0Var != null) {
                    fn0Var.h = true;
                }
            }
        }
        ca5 ca5Var2 = zw1Var.N;
        if (ca5Var2 != null) {
            Iterator it2 = ca5Var2.w.iterator();
            while (it2.hasNext()) {
                fn0 fn0Var2 = ((hn0) it2.next()).m0;
                if (fn0Var2 != null) {
                    fn0Var2.h = true;
                }
            }
        }
        s12 s12Var = zw1Var.c0;
        if (s12Var != null) {
            if (zw1Var.X7()) {
                i = zw1Var.getThemedColor(j6c.pa);
            }
            s12Var.setOverlayColor(i);
            zw1Var.c0.invalidate();
        }
        dd2 dd2Var = zw1Var.X;
        if (dd2Var != null) {
            dd2Var.invalidate();
        }
        zw1Var.p1.invalidate();
        Iterator it3 = zw1Var.I.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        zw1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, bf2 bf2Var, int i) {
        float f2;
        int save = canvas.save();
        zw1 zw1Var = this.r0;
        float x = bf2Var.getX() + zw1Var.D0.getLeft();
        float y = bf2Var.getY() + zw1Var.D0.getY() + bf2Var.getPaddingTop();
        if (bf2Var.a()) {
            f2 = bf2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(zw1Var.D0.getLeft(), f, zw1Var.D0.getRight(), ((((zw1Var.D0.getY() + zw1Var.D0.getMeasuredHeight()) - zw1Var.hb) - zw1Var.w.e()) - zw1Var.Ed) - cm.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        bf2Var.setInvalidatesParent(true);
        if (i == 0) {
            bf2Var.z1(f2, canvas, true);
        } else if (i == 1) {
            bf2Var.g1(canvas, f2);
        } else if (i == 2) {
            if (bf2Var.getCurrentPosition() == null || (bf2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            bf2Var.P0(f2, canvas, z);
        } else if (i == 3) {
            if (bf2Var.getCurrentPosition() == null || (bf2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            bf2Var.U0(canvas, f2);
            if (!z) {
                bf2Var.p1(canvas, f2, null);
            }
        } else if (i == 4 && ((bf2Var.getCurrentPosition() == null || (bf2Var.getCurrentPosition().l & 1) != 0) && zw1Var.i9 != null)) {
            float f3 = (zw1Var.d9 * zw1Var.g9) / 0.2f;
            canvas.save();
            bf2Var.u1(canvas, zw1Var.i9, f3, zw1Var.e9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            bf2Var.v1(this, canvas, zw1Var.j9, zw1Var.i9, f3);
            canvas.restore();
        }
        bf2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.P) {
            zw1 zw1Var = this.r0;
            if (view != zw1Var.Q2 && view != zw1Var.I1 && view != zw1Var.P9 && view != zw1Var.c0 && view != zw1Var.c4 && view != zw1Var.q0 && !(view instanceof i3b)) {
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
        zw1 zw1Var = this.r0;
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null && view == ot1Var.q0) {
            s12 s12Var = zw1Var.c0;
            if (s12Var != null) {
                i2 = indexOfChild(s12Var);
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
        ot1 ot1Var2 = zw1Var.d0;
        if (ot1Var2 != null && view == ot1Var2.q0) {
            zq0 zq0Var = (zq0) view;
            zq0Var.setBackgroundDrawable(zw1Var.O.c(zq0Var.c, zw1Var.H, false));
        }
        ot1 ot1Var3 = zw1Var.d0;
        if (ot1Var3 != null && view == (lVar = ot1Var3.G2)) {
            lVar.setBlurredBackgroundFactory(zw1Var.O);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        zw1 zw1Var = this.r0;
        if (zw1Var.f4 != null && motionEvent.getActionMasked() == 8) {
            zw1Var.f4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ju1 ju1Var;
        zw1 zw1Var = this.r0;
        b22 b22Var = zw1Var.f4;
        if (b22Var != null) {
            b22Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (ju1Var = zw1Var.lb) != null && ju1Var.s) {
            ju1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        zw1 zw1Var = this.r0;
        fjc fjcVar = zw1Var.q0;
        if (view != fjcVar && ((view == null || (view != this.P && view != this.Q)) && view != zw1Var.c0 && !(view instanceof i3b) && fjcVar != null)) {
            f = fjcVar.getProgress() * zw1Var.q0.getContentWidth();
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

    public zw1 getChatActivity() {
        return this.r0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.r0.getThemedColor(j6c.oa);
        ColorDrawable colorDrawable = this.q0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.q0 = new ColorDrawable(themedColor);
        }
        return this.q0;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.r0.vb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public Drawable getNewDrawable() {
        zw1 zw1Var = this.r0;
        if (zw1Var.X7()) {
            return getCompactBackground();
        }
        Drawable m = zw1Var.Ka.m();
        if (m != null) {
            return m;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.r0.Ka.g;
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
        aw5 aw5Var;
        aw5 aw5Var2;
        aw5 aw5Var3;
        xs1 xs1Var;
        super.onAttachedToWindow();
        zw1 zw1Var = this.r0;
        if (!zw1Var.vb) {
            aw5Var = ((e) zw1Var).parentLayout;
            if (aw5Var != null) {
                aw5Var2 = ((e) zw1Var).parentLayout;
                if (((ActionBarLayout) aw5Var2).b) {
                    kb kbVar = this.L;
                    aw5Var3 = ((e) zw1Var).parentLayout;
                    kbVar.b = (FrameLayout) aw5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.L.b = zw1Var.p1;
        }
        this.L.c();
        zw1Var.d0.setAdjustPanLayoutHelper(this.L);
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null && ((ug7Var.l4() || ug7.Q4(ug7Var.k)) && ug7Var.T == 0 && ug7.B0(ug7Var.k) == zw1Var.o6)) {
            MediaController.x().o0(zw1Var.k6(false), zw1Var.P8, zw1Var.N8, true);
        }
        jg2 jg2Var = zw1Var.va;
        if (jg2Var != null) {
            jg2Var.J.H();
            rm rmVar = jg2Var.p0;
            if (rmVar != null && (xs1Var = jg2Var.e0) != null) {
                rmVar.b(xs1Var);
            }
            v18.f(jg2Var.i0).b(jg2Var, 2);
        }
        zw1Var.db.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        xs1 xs1Var;
        super.onDetachedFromWindow();
        this.L.d();
        zw1 zw1Var = this.r0;
        jg2 jg2Var = zw1Var.va;
        if (jg2Var != null) {
            v18.f(jg2Var.i0).n(jg2Var, 2);
            jg2Var.J.J();
            rm rmVar = jg2Var.p0;
            if (rmVar != null && (xs1Var = jg2Var.e0) != null) {
                rmVar.o(xs1Var);
            }
            jg2Var.U = 0.0f;
            jg2Var.T = 0L;
            zw1Var.va = null;
        }
        zw1Var.db.j();
        cm.f3(new vc((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zw1 zw1Var;
        ea1 ea1Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (ea1Var = (zw1Var = this.r0).Q2) != null && ea1Var.a() && zw1Var.Q2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        zw1 zw1Var = this.r0;
        um0.d(zw1Var.V8, zw1Var.fragmentView);
        zw1Var.W8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.r0.W4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        zw1 zw1Var = this.r0;
        zw1Var.Y9 = i2;
        zw1Var.R7();
        zw1Var.T7();
    }
}
