package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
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
public final class nu1 extends rpa {
    public long A0;
    public boolean B0;
    public ColorDrawable C0;
    public final zv1 D0;
    public int m0;
    public int n0;
    public int o0;
    public final ArrayList p0;
    public final ArrayList q0;
    public final ArrayList r0;
    public final ArrayList s0;
    public Paint t0;
    public int u0;
    public final lu1 v0;
    public final lu1 w0;
    public final RectF x0;
    public float y0;
    public float z0;

    public nu1(zv1 zv1Var, Context context, qm5 qm5Var) {
        super(context, qm5Var);
        this.D0 = zv1Var;
        this.m0 = 0;
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.v0 = new sk5(this) {
            public final nu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(rhb rhbVar, RectF rectF) {
                byte b = r2;
                rhbVar.b = true;
            }

            @Override
            public final void g(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zv1 zv1Var2 = this.b.D0;
                        if (zv1Var2.A0.b1() && zv1Var2.A0.getOverScrollMode() != 2) {
                            zv1Var2.A0.g(canvas, rectF);
                            return;
                        }
                        zv1Var2.A0.B1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = zv1Var2.A0.getChildCount();
                            wr1 wr1Var = zv1Var2.A0;
                            if (i < childCount) {
                                View childAt = wr1Var.getChildAt(i);
                                if (!zv1Var2.Ya(childAt, rectF)) {
                                    if (childAt instanceof bd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        bd2 bd2Var = (bd2) childAt;
                                        if (bd2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, bd2Var.W);
                                            bd2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        zv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (bd2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(bd2Var.getX(), bd2Var.getY());
                                            bd2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof dm1;
                                        wr1 wr1Var2 = zv1Var2.A0;
                                        if (z) {
                                            wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((dm1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                wr1Var.C1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        nu1 nu1Var = this.b;
                        zv1 zv1Var3 = nu1Var.D0;
                        RectF rectF2 = nu1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nu1Var.getWidth(), nu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zv1Var3.xd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, brb.l0(brb.p1(f * 0.85f, zv1Var3.getThemedColor(brb.d6))));
                            }
                            ul0.b(nu1Var.v0, canvas, rectF, zv1Var3.A0, nu1Var, i2);
                            fv fvVar = zv1Var3.a4;
                            if (fvVar != null) {
                                ul0.b(fvVar, canvas, rectF, fvVar, nu1Var, i3);
                            }
                            is1 is1Var = zv1Var3.F1;
                            if (is1Var != null && is1Var.getVisibility() == 0) {
                                int childCount2 = zv1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zv1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof hw1) && childAt2.getVisibility() == 0) {
                                        nu1 nu1Var2 = ((hw1) childAt2).a.m1;
                                        ul0.a(nu1Var2.w0, canvas, rectF, nu1Var2, nu1Var);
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
        this.w0 = new sk5(this) {
            public final nu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(rhb rhbVar, RectF rectF) {
                byte b = r2;
                rhbVar.b = true;
            }

            @Override
            public final void g(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zv1 zv1Var2 = this.b.D0;
                        if (zv1Var2.A0.b1() && zv1Var2.A0.getOverScrollMode() != 2) {
                            zv1Var2.A0.g(canvas, rectF);
                            return;
                        }
                        zv1Var2.A0.B1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = zv1Var2.A0.getChildCount();
                            wr1 wr1Var = zv1Var2.A0;
                            if (i < childCount) {
                                View childAt = wr1Var.getChildAt(i);
                                if (!zv1Var2.Ya(childAt, rectF)) {
                                    if (childAt instanceof bd2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        bd2 bd2Var = (bd2) childAt;
                                        if (bd2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, bd2Var.W);
                                            bd2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        zv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (bd2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(bd2Var.getX(), bd2Var.getY());
                                            bd2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof dm1;
                                        wr1 wr1Var2 = zv1Var2.A0;
                                        if (z) {
                                            wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((dm1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                wr1Var.C1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        nu1 nu1Var = this.b;
                        zv1 zv1Var3 = nu1Var.D0;
                        RectF rectF2 = nu1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, nu1Var.getWidth(), nu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = zv1Var3.xd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, brb.l0(brb.p1(f * 0.85f, zv1Var3.getThemedColor(brb.d6))));
                            }
                            ul0.b(nu1Var.v0, canvas, rectF, zv1Var3.A0, nu1Var, i2);
                            fv fvVar = zv1Var3.a4;
                            if (fvVar != null) {
                                ul0.b(fvVar, canvas, rectF, fvVar, nu1Var, i3);
                            }
                            is1 is1Var = zv1Var3.F1;
                            if (is1Var != null && is1Var.getVisibility() == 0) {
                                int childCount2 = zv1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = zv1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof hw1) && childAt2.getVisibility() == 0) {
                                        nu1 nu1Var2 = ((hw1) childAt2).a.m1;
                                        ul0.a(nu1Var2.w0, canvas, rectF, nu1Var2, nu1Var);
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
        this.x0 = new RectF();
        this.I = new mu1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        zv1 zv1Var = this.D0;
        zv1Var.m1.setTranslationY(f);
        aVar = ((e) zv1Var).actionBar;
        aVar.setTranslationY(0.0f);
        gt1 gt1Var = zv1Var.Nb;
        if (gt1Var != null) {
            zs1 zs1Var = zv1Var.D1;
            if (zs1Var != null) {
                i = zs1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            gt1Var.setTranslationY(i);
        }
        ei5 ei5Var = zv1Var.L1;
        if (ei5Var != null) {
            ei5Var.setTranslationY(0.0f);
        }
        ei5 ei5Var2 = zv1Var.K1;
        if (ei5Var2 != null) {
            ei5Var2.setTranslationY(0.0f);
        }
        zv1Var.f1.setTranslationY(0.0f);
        zv1Var.R.setTranslationY(0.0f);
        zv1Var.U9 = 0.0f;
        zv1Var.V9 = 0.0f;
        zv1Var.m1.setBackgroundTranslation(0);
        r rVar = zv1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        b91 b91Var = zv1Var.N2;
        if (b91Var != null) {
            wl0 wl0Var = (wl0) b91Var.b;
            wl0Var.u = 0.0f;
            wl0Var.d.invalidate();
        }
        zv1Var.setFragmentPanTranslationOffset(0);
        zv1Var.O7();
    }

    @Override
    public final boolean O() {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final int Q() {
        f51 f51Var = this.D0.Y1;
        if (f51Var != null && f51Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.Q();
    }

    @Override
    public final void T(Drawable drawable) {
        boolean z;
        boolean z2;
        zv1 zv1Var = this.D0;
        gyc gycVar = zv1Var.Y;
        if (drawable instanceof lj7) {
            ((lj7) drawable).o();
        }
        f15 c = gycVar.c(drawable);
        float B = hm.B(gycVar.b(c));
        float B2 = hm.B(gycVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        zv1Var.vc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        zv1Var.wc = z2;
        zv1Var.N.a = c;
        k15 k15Var = zv1Var.J;
        if (k15Var != null) {
            Iterator it = k15Var.w.iterator();
            while (it.hasNext()) {
                hm0 hm0Var = ((jm0) it.next()).h0;
                if (hm0Var != null) {
                    hm0Var.h = true;
                }
            }
        }
        k15 k15Var2 = zv1Var.K;
        if (k15Var2 != null) {
            Iterator it2 = k15Var2.w.iterator();
            while (it2.hasNext()) {
                hm0 hm0Var2 = ((jm0) it2.next()).h0;
                if (hm0Var2 != null) {
                    hm0Var2.h = true;
                }
            }
        }
        i02 i02Var = zv1Var.Z;
        if (i02Var != null) {
            if (zv1Var.U7()) {
                i = zv1Var.getThemedColor(brb.va);
            }
            i02Var.setOverlayColor(i);
            zv1Var.Z.invalidate();
        }
        db2 db2Var = zv1Var.U;
        if (db2Var != null) {
            db2Var.invalidate();
        }
        zv1Var.m1.invalidate();
        Iterator it3 = zv1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        zv1Var.checkSystemBarColors();
    }

    public final void Y(Canvas canvas, float f, bd2 bd2Var, int i) {
        float f2;
        int save = canvas.save();
        zv1 zv1Var = this.D0;
        float x = bd2Var.getX() + zv1Var.A0.getLeft();
        float y = bd2Var.getY() + zv1Var.A0.getY() + bd2Var.getPaddingTop();
        if (bd2Var.a()) {
            f2 = bd2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(zv1Var.A0.getLeft(), f, zv1Var.A0.getRight(), ((((zv1Var.A0.getY() + zv1Var.A0.getMeasuredHeight()) - zv1Var.Za) - zv1Var.w.e()) - zv1Var.rd) - hm.L(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        bd2Var.setInvalidatesParent(true);
        if (i == 0) {
            bd2Var.A1(f2, canvas, true);
        } else if (i == 1) {
            bd2Var.h1(canvas, f2);
        } else if (i == 2) {
            if (bd2Var.getCurrentPosition() == null || (bd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            bd2Var.Q0(f2, canvas, z);
        } else if (i == 3) {
            if (bd2Var.getCurrentPosition() == null || (bd2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            bd2Var.V0(canvas, f2);
            if (!z) {
                bd2Var.q1(canvas, f2, null);
            }
        } else if (i == 4 && ((bd2Var.getCurrentPosition() == null || (bd2Var.getCurrentPosition().l & 1) != 0) && zv1Var.d9 != null)) {
            float f3 = (zv1Var.Y8 * zv1Var.b9) / 0.2f;
            canvas.save();
            bd2Var.u1(canvas, zv1Var.d9, f3, zv1Var.Z8);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            bd2Var.v1(this, canvas, zv1Var.e9, zv1Var.d9, f3);
            canvas.restore();
        }
        bd2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean Z(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu1.Z(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean a0(View view) {
        if (view != this.M) {
            zv1 zv1Var = this.D0;
            if (view != zv1Var.N2 && view != zv1Var.F1 && view != zv1Var.K9 && view != zv1Var.Z && view != zv1Var.Z3 && view != zv1Var.n0 && !(view instanceof ooa)) {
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
        zv1 zv1Var = this.D0;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null && view == ns1Var.n0) {
            i02 i02Var = zv1Var.Z;
            if (i02Var != null) {
                i2 = indexOfChild(i02Var);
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
        ns1 ns1Var2 = zv1Var.a0;
        if (ns1Var2 != null && view == ns1Var2.n0) {
            aq0 aq0Var = (aq0) view;
            aq0Var.setBackgroundDrawable(zv1Var.L.c(aq0Var.c, zv1Var.E, false));
        }
        ns1 ns1Var3 = zv1Var.a0;
        if (ns1Var3 != null && view == (lVar = ns1Var3.D2)) {
            lVar.setBlurredBackgroundFactory(zv1Var.L);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        zv1 zv1Var = this.D0;
        if (zv1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            zv1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        kt1 kt1Var;
        zv1 zv1Var = this.D0;
        r02 r02Var = zv1Var.c4;
        if (r02Var != null) {
            r02Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (kt1Var = zv1Var.db) != null && kt1Var.s) {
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
        zv1 zv1Var = this.D0;
        o3c o3cVar = zv1Var.n0;
        if (view != o3cVar && view != this.M && view != zv1Var.Z && !(view instanceof ooa) && o3cVar != null) {
            f = o3cVar.getProgress() * zv1Var.n0.getContentWidth();
        } else {
            f = 0.0f;
        }
        if (f <= 0.0f) {
            return Z(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-f, 0.0f);
        boolean Z = Z(canvas, view, j);
        canvas.restore();
        return Z;
    }

    @Override
    public float getBottomOffset() {
        return this.D0.A0.getBottom();
    }

    public zv1 getChatActivity() {
        return this.D0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.D0.getThemedColor(brb.ua);
        ColorDrawable colorDrawable = this.C0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.C0 = new ColorDrawable(themedColor);
        }
        return this.C0;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.D0.nb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public float getListTranslationY() {
        return this.D0.A0.getTranslationY();
    }

    @Override
    public Drawable getNewDrawable() {
        zv1 zv1Var = this.D0;
        if (zv1Var.U7()) {
            return getCompactBackground();
        }
        Drawable l = zv1Var.Ca.l();
        if (l != null) {
            return l;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.D0.Ca.g;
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
    public int getScrollOffset() {
        return this.D0.A0.computeVerticalScrollOffset();
    }

    @Override
    public final void onAttachedToWindow() {
        qm5 qm5Var;
        qm5 qm5Var2;
        qm5 qm5Var3;
        wr1 wr1Var;
        super.onAttachedToWindow();
        zv1 zv1Var = this.D0;
        if (!zv1Var.nb) {
            qm5Var = ((e) zv1Var).parentLayout;
            if (qm5Var != null) {
                qm5Var2 = ((e) zv1Var).parentLayout;
                if (((ActionBarLayout) qm5Var2).b) {
                    hb hbVar = this.I;
                    qm5Var3 = ((e) zv1Var).parentLayout;
                    hbVar.b = (FrameLayout) qm5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.I.b = zv1Var.m1;
        }
        this.I.c();
        zv1Var.a0.setAdjustPanLayoutHelper(this.I);
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null && ((s67Var.g4() || s67.K4(s67Var.k)) && s67Var.T == 0 && s67.B0(s67Var.k) == zv1Var.l6)) {
            MediaController.z().s0(zv1Var.e6(false), zv1Var.L8, zv1Var.J8, true);
        }
        ge2 ge2Var = zv1Var.na;
        if (ge2Var != null) {
            ge2Var.G.I();
            wm wmVar = ge2Var.l0;
            if (wmVar != null && (wr1Var = ge2Var.b0) != null) {
                wmVar.b(wr1Var);
            }
            op7.f(ge2Var.f0).b(ge2Var, 2);
        }
        zv1Var.Va.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        wr1 wr1Var;
        super.onDetachedFromWindow();
        this.I.d();
        zv1 zv1Var = this.D0;
        ge2 ge2Var = zv1Var.na;
        if (ge2Var != null) {
            op7.f(ge2Var.f0).n(ge2Var, 2);
            ge2Var.G.K();
            wm wmVar = ge2Var.l0;
            if (wmVar != null && (wr1Var = ge2Var.b0) != null) {
                wmVar.o(wr1Var);
            }
            ge2Var.R = 0.0f;
            ge2Var.Q = 0L;
            zv1Var.na = null;
        }
        zv1Var.Va.j();
        hm.c3(new kd((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zv1 zv1Var;
        b91 b91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (b91Var = (zv1Var = this.D0).N2) != null && b91Var.a() && zv1Var.N2.getTag() != null) {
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
        zv1 zv1Var = this.D0;
        ul0.c(zv1Var.Q8, zv1Var.fragmentView);
        zv1Var.R8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.D0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        zv1 zv1Var = this.D0;
        zv1Var.T9 = i2;
        zv1Var.O7();
        zv1Var.Q7();
    }

    @Override
    public final void K() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
