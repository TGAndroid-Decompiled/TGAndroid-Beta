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
public final class uu1 extends kua {
    public int T;
    public int U;
    public int V;
    public final ArrayList W;
    public final ArrayList a0;
    public final ArrayList b0;
    public final ArrayList c0;
    public Paint d0;
    public int e0;
    public final su1 f0;
    public final su1 g0;
    public final RectF h0;
    public float i0;
    public float j0;
    public long k0;
    public boolean l0;
    public ColorDrawable m0;
    public final gw1 n0;

    public uu1(gw1 gw1Var, Context context, fp5 fp5Var) {
        super(context, fp5Var);
        this.n0 = gw1Var;
        this.T = 0;
        this.W = new ArrayList();
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.f0 = new hn5(this) {
            public final uu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(imb imbVar, RectF rectF) {
                byte b = r2;
                imbVar.b = true;
            }

            @Override
            public final void f(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        gw1 gw1Var2 = this.b.n0;
                        if (gw1Var2.A0.e1() && gw1Var2.A0.getOverScrollMode() != 2) {
                            gw1Var2.A0.f(canvas, rectF);
                            return;
                        }
                        gw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = gw1Var2.A0.getChildCount();
                            cs1 cs1Var = gw1Var2.A0;
                            if (i < childCount) {
                                View childAt = cs1Var.getChildAt(i);
                                if (!gw1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof qd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        qd2 qd2Var = (qd2) childAt;
                                        if (qd2Var.K0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, qd2Var.V);
                                            qd2Var.L0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        gw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (qd2Var.k2()) {
                                            canvas.save();
                                            canvas.translate(qd2Var.getX(), qd2Var.getY());
                                            qd2Var.h1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof km1;
                                        cs1 cs1Var2 = gw1Var2.A0;
                                        if (z) {
                                            cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((km1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                cs1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        uu1 uu1Var = this.b;
                        gw1 gw1Var3 = uu1Var.n0;
                        RectF rectF2 = uu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, uu1Var.getWidth(), uu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = gw1Var3.Dd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, svb.l0(svb.r1(f * 0.85f, gw1Var3.getThemedColor(svb.d6))));
                            }
                            yl0.b(uu1Var.f0, canvas, rectF, gw1Var3.A0, uu1Var, i2);
                            xu xuVar = gw1Var3.a4;
                            if (xuVar != null) {
                                yl0.b(xuVar, canvas, rectF, xuVar, uu1Var, i3);
                            }
                            os1 os1Var = gw1Var3.F1;
                            if (os1Var != null && os1Var.getVisibility() == 0) {
                                int childCount2 = gw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = gw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof ow1) && childAt2.getVisibility() == 0) {
                                        uu1 uu1Var2 = ((ow1) childAt2).a.m1;
                                        yl0.a(uu1Var2.g0, canvas, rectF, uu1Var2, uu1Var);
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
        this.g0 = new hn5(this) {
            public final uu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(imb imbVar, RectF rectF) {
                byte b = r2;
                imbVar.b = true;
            }

            @Override
            public final void f(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        gw1 gw1Var2 = this.b.n0;
                        if (gw1Var2.A0.e1() && gw1Var2.A0.getOverScrollMode() != 2) {
                            gw1Var2.A0.f(canvas, rectF);
                            return;
                        }
                        gw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = gw1Var2.A0.getChildCount();
                            cs1 cs1Var = gw1Var2.A0;
                            if (i < childCount) {
                                View childAt = cs1Var.getChildAt(i);
                                if (!gw1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof qd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        qd2 qd2Var = (qd2) childAt;
                                        if (qd2Var.K0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, qd2Var.V);
                                            qd2Var.L0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        gw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (qd2Var.k2()) {
                                            canvas.save();
                                            canvas.translate(qd2Var.getX(), qd2Var.getY());
                                            qd2Var.h1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof km1;
                                        cs1 cs1Var2 = gw1Var2.A0;
                                        if (z) {
                                            cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((km1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            cs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                cs1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        uu1 uu1Var = this.b;
                        gw1 gw1Var3 = uu1Var.n0;
                        RectF rectF2 = uu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, uu1Var.getWidth(), uu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = gw1Var3.Dd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, svb.l0(svb.r1(f * 0.85f, gw1Var3.getThemedColor(svb.d6))));
                            }
                            yl0.b(uu1Var.f0, canvas, rectF, gw1Var3.A0, uu1Var, i2);
                            xu xuVar = gw1Var3.a4;
                            if (xuVar != null) {
                                yl0.b(xuVar, canvas, rectF, xuVar, uu1Var, i3);
                            }
                            os1 os1Var = gw1Var3.F1;
                            if (os1Var != null && os1Var.getVisibility() == 0) {
                                int childCount2 = gw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = gw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof ow1) && childAt2.getVisibility() == 0) {
                                        uu1 uu1Var2 = ((ow1) childAt2).a.m1;
                                        yl0.a(uu1Var2.g0, canvas, rectF, uu1Var2, uu1Var);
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
        this.I = new tu1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        gw1 gw1Var = this.n0;
        gw1Var.m1.setTranslationY(f);
        aVar = ((e) gw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        mt1 mt1Var = gw1Var.Vb;
        if (mt1Var != null) {
            ft1 ft1Var = gw1Var.D1;
            if (ft1Var != null) {
                i = ft1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            mt1Var.setTranslationY(i);
        }
        uk5 uk5Var = gw1Var.L1;
        if (uk5Var != null) {
            uk5Var.setTranslationY(0.0f);
        }
        uk5 uk5Var2 = gw1Var.K1;
        if (uk5Var2 != null) {
            uk5Var2.setTranslationY(0.0f);
        }
        gw1Var.f1.setTranslationY(0.0f);
        gw1Var.R.setTranslationY(0.0f);
        gw1Var.V9 = 0.0f;
        gw1Var.W9 = 0.0f;
        gw1Var.m1.setBackgroundTranslation(0);
        r rVar = gw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        e91 e91Var = gw1Var.N2;
        if (e91Var != null) {
            am0 am0Var = (am0) e91Var.b;
            am0Var.u = 0.0f;
            am0Var.d.invalidate();
        }
        gw1Var.setFragmentPanTranslationOffset(0);
        gw1Var.N7();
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
        j51 j51Var = this.n0.Y1;
        if (j51Var != null && j51Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.J();
    }

    @Override
    public final void N(Drawable drawable) {
        boolean z;
        boolean z2;
        gw1 gw1Var = this.n0;
        k3d k3dVar = gw1Var.Y;
        l35 c = k3dVar.c(drawable);
        float B = ul.B(k3dVar.b(c));
        float B2 = ul.B(k3dVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        gw1Var.Bc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        gw1Var.Cc = z2;
        gw1Var.N.a = c;
        q35 q35Var = gw1Var.J;
        if (q35Var != null) {
            Iterator it = q35Var.w.iterator();
            while (it.hasNext()) {
                jm0 jm0Var = ((lm0) it.next()).j0;
                if (jm0Var != null) {
                    jm0Var.h = true;
                }
            }
        }
        q35 q35Var2 = gw1Var.K;
        if (q35Var2 != null) {
            Iterator it2 = q35Var2.w.iterator();
            while (it2.hasNext()) {
                jm0 jm0Var2 = ((lm0) it2.next()).j0;
                if (jm0Var2 != null) {
                    jm0Var2.h = true;
                }
            }
        }
        p02 p02Var = gw1Var.Z;
        if (p02Var != null) {
            if (gw1Var.T7()) {
                i = gw1Var.getThemedColor(svb.va);
            }
            p02Var.setOverlayColor(i);
            gw1Var.Z.invalidate();
        }
        tb2 tb2Var = gw1Var.U;
        if (tb2Var != null) {
            tb2Var.invalidate();
        }
        gw1Var.m1.invalidate();
        Iterator it3 = gw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        gw1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, qd2 qd2Var, int i) {
        float f2;
        int save = canvas.save();
        gw1 gw1Var = this.n0;
        float x = qd2Var.getX() + gw1Var.A0.getLeft();
        float y = qd2Var.getY() + gw1Var.A0.getY() + qd2Var.getPaddingTop();
        if (qd2Var.a()) {
            f2 = qd2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(gw1Var.A0.getLeft(), f, gw1Var.A0.getRight(), ((((gw1Var.A0.getY() + gw1Var.A0.getMeasuredHeight()) - gw1Var.ab) - gw1Var.w.e()) - gw1Var.xd) - ul.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        qd2Var.setInvalidatesParent(true);
        if (i == 0) {
            qd2Var.z1(f2, canvas, true);
        } else if (i == 1) {
            qd2Var.g1(canvas, f2);
        } else if (i == 2) {
            if (qd2Var.getCurrentPosition() == null || (qd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            qd2Var.P0(f2, canvas, z);
        } else if (i == 3) {
            if (qd2Var.getCurrentPosition() == null || (qd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            qd2Var.U0(canvas, f2);
            if (!z) {
                qd2Var.p1(canvas, f2, null);
            }
        } else if (i == 4 && ((qd2Var.getCurrentPosition() == null || (qd2Var.getCurrentPosition().l & 1) != 0) && gw1Var.e9 != null)) {
            float f3 = (gw1Var.Z8 * gw1Var.c9) / 0.2f;
            canvas.save();
            qd2Var.t1(canvas, gw1Var.e9, f3, gw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            qd2Var.u1(this, canvas, gw1Var.f9, gw1Var.e9, f3);
            canvas.restore();
        }
        qd2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.M) {
            gw1 gw1Var = this.n0;
            if (view != gw1Var.N2 && view != gw1Var.F1 && view != gw1Var.L9 && view != gw1Var.Z && view != gw1Var.Z3 && view != gw1Var.n0 && !(view instanceof jta)) {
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
        gw1 gw1Var = this.n0;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null && view == ts1Var.n0) {
            p02 p02Var = gw1Var.Z;
            if (p02Var != null) {
                i2 = indexOfChild(p02Var);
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
        ts1 ts1Var2 = gw1Var.a0;
        if (ts1Var2 != null && view == ts1Var2.n0) {
            dq0 dq0Var = (dq0) view;
            dq0Var.setBackgroundDrawable(gw1Var.L.c(dq0Var.c, gw1Var.E, false));
        }
        ts1 ts1Var3 = gw1Var.a0;
        if (ts1Var3 != null && view == (lVar = ts1Var3.D2)) {
            lVar.setBlurredBackgroundFactory(gw1Var.L);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        gw1 gw1Var = this.n0;
        if (gw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            gw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        qt1 qt1Var;
        gw1 gw1Var = this.n0;
        y02 y02Var = gw1Var.c4;
        if (y02Var != null) {
            y02Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (qt1Var = gw1Var.eb) != null && qt1Var.s) {
            qt1Var.a(true);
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
        gw1 gw1Var = this.n0;
        f8c f8cVar = gw1Var.n0;
        if (view != f8cVar && ((view == null || (view != this.M && view != this.N)) && view != gw1Var.Z && !(view instanceof jta) && f8cVar != null)) {
            f = f8cVar.getProgress() * gw1Var.n0.getContentWidth();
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
        return this.n0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.n0.getThemedColor(svb.ua);
        ColorDrawable colorDrawable = this.m0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.m0 = new ColorDrawable(themedColor);
        }
        return this.m0;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.n0.ob) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public Drawable getNewDrawable() {
        gw1 gw1Var = this.n0;
        if (gw1Var.T7()) {
            return getCompactBackground();
        }
        Drawable m = gw1Var.Da.m();
        if (m != null) {
            return m;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.n0.Da.g;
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
        fp5 fp5Var;
        fp5 fp5Var2;
        fp5 fp5Var3;
        cs1 cs1Var;
        super.onAttachedToWindow();
        gw1 gw1Var = this.n0;
        if (!gw1Var.ob) {
            fp5Var = ((e) gw1Var).parentLayout;
            if (fp5Var != null) {
                fp5Var2 = ((e) gw1Var).parentLayout;
                if (((ActionBarLayout) fp5Var2).b) {
                    jb jbVar = this.I;
                    fp5Var3 = ((e) gw1Var).parentLayout;
                    jbVar.b = (FrameLayout) fp5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.I.b = gw1Var.m1;
        }
        this.I.c();
        gw1Var.a0.setAdjustPanLayoutHelper(this.I);
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null && ((k97Var.h4() || k97.L4(k97Var.k)) && k97Var.T == 0 && k97.B0(k97Var.k) == gw1Var.l6)) {
            MediaController.z().s0(gw1Var.e6(false), gw1Var.M8, gw1Var.K8, true);
        }
        ve2 ve2Var = gw1Var.oa;
        if (ve2Var != null) {
            ve2Var.G.I();
            jm jmVar = ve2Var.l0;
            if (jmVar != null && (cs1Var = ve2Var.b0) != null) {
                jmVar.b(cs1Var);
            }
            yt7.f(ve2Var.f0).b(ve2Var, 2);
        }
        gw1Var.Wa.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        cs1 cs1Var;
        super.onDetachedFromWindow();
        this.I.d();
        gw1 gw1Var = this.n0;
        ve2 ve2Var = gw1Var.oa;
        if (ve2Var != null) {
            yt7.f(ve2Var.f0).n(ve2Var, 2);
            ve2Var.G.K();
            jm jmVar = ve2Var.l0;
            if (jmVar != null && (cs1Var = ve2Var.b0) != null) {
                jmVar.o(cs1Var);
            }
            ve2Var.R = 0.0f;
            ve2Var.Q = 0L;
            gw1Var.oa = null;
        }
        gw1Var.Wa.j();
        ul.e3(new uc((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        gw1 gw1Var;
        e91 e91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (e91Var = (gw1Var = this.n0).N2) != null && e91Var.a() && gw1Var.N2.getTag() != null) {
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
        gw1 gw1Var = this.n0;
        yl0.d(gw1Var.R8, gw1Var.fragmentView);
        gw1Var.S8.d();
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
        gw1 gw1Var = this.n0;
        gw1Var.U9 = i2;
        gw1Var.N7();
        gw1Var.P7();
    }
}
