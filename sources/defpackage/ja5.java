package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class ja5 extends rpa {
    public boolean m0;
    public final RectF n0;
    public int o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public final HashMap s0;
    public final db5 t0;

    public ja5(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.t0 = db5Var;
        this.m0 = false;
        this.n0 = new RectF();
        this.s0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        db5 db5Var = this.t0;
        l85 l85Var = db5Var.o1;
        u85 u85Var = db5Var.e4;
        la5 la5Var = db5Var.J1;
        y85 y85Var = db5Var.T3;
        if (db5Var.k4) {
            if (view == la5Var) {
                int childCount = la5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = la5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == y85Var || view == l85Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (db5.v5 || y85Var.c != 1.0f || (view != db5Var.H1 && view != db5Var.Z1 && view != db5Var.G1 && view != db5Var.X2 && view != db5Var.u3)) {
            if (db5Var.v4 && view == y85Var) {
                canvas.save();
                canvas.translate(u85Var.getX() + y85Var.getX(), u85Var.getY() + y85Var.getY());
                u85Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != db5Var.s4 && view != db5Var.X3 && view != db5Var.M4 && (!db5Var.d4 || !db5Var.Z3 || (view != la5Var && view != l85Var && view != db5Var.V1 && view != db5Var.k3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.t0.S1.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.t0.S1.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int L;
        int L2 = hm.L(74.0f);
        db5 db5Var = this.t0;
        ImageReceiver imageReceiver = db5Var.S1;
        Drawable drawable = db5Var.Y1;
        y85 y85Var = db5Var.T3;
        float f2 = db5Var.s2 - L2;
        int L3 = hm.L(15.0f) + getMeasuredHeight();
        int i = db5Var.t0;
        int i2 = L3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - db5Var.t0) / ((L2 - db5Var.t0) - hm.L(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - L) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        db5Var.P1();
        if (y85Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                brb.s0.setColor(db5Var.O3);
                float L4 = db5Var.t0 + paddingTop + hm.L(24.0f);
                RectF rectF = this.n0;
                rectF.set(db5Var.u0, db5Var.t0 + paddingTop, getMeasuredWidth() - db5Var.u0, L4);
                canvas.drawRoundRect(rectF, hm.L(12.0f) * f, hm.L(12.0f) * f, brb.s0);
            }
            brb.s0.setColor(Color.argb((int) (db5Var.H1.getAlpha() * 255.0f), (int) (Color.red(db5Var.O3) * 0.8f), (int) (Color.green(db5Var.O3) * 0.8f), (int) (Color.blue(db5Var.O3) * 0.8f)));
            canvas.drawRect(db5Var.u0, 0.0f, getMeasuredWidth() - db5Var.u0, (int) (db5Var.h0 * 1.0f), brb.s0);
            u95 u95Var = db5Var.t2;
            if (u95Var != null) {
                brb.s0.setColor(u95Var.getBackgroundColor());
                canvas.drawRect(db5Var.u0, 0.0f, getMeasuredWidth() - db5Var.u0, (int) (db5Var.h0 * 1.0f), brb.s0);
            }
        }
        if (y85Var.c != 0.0f) {
            brb.s0.setColor(co2.p(brb.w0(null, brb.Xg, false), (int) (y85Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), brb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - hm.L(30.0f), (getMeasuredHeight() / 2.0f) - hm.L(30.0f), hm.L(60.0f), hm.L(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        db5 db5Var = this.t0;
        c95 c95Var = db5Var.s4;
        if (db5Var.M4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = db5Var.X3.getX();
            float y2 = db5Var.X3.getY();
            float x3 = db5Var.X3.getX() + db5Var.X3.getMeasuredWidth();
            float y3 = db5Var.X3.getY() + db5Var.X3.getMeasuredHeight();
            RectF rectF = this.n0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(c95Var.getX(), c95Var.getY(), c95Var.getX() + c95Var.getMeasuredWidth(), c95Var.getY() + c95Var.getMeasuredWidth() + db5Var.M4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                db5Var.U0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && db5Var.s2 != 0.0f && motionEvent.getY() < db5Var.s2 - hm.L(37.0f) && db5Var.H1.getAlpha() == 0.0f && !db5Var.Y3 && db5Var.t2 == null && !db5Var.T3.b) {
            db5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        db5 db5Var = this.t0;
        if (db5Var.M4 != null && i == 4) {
            db5Var.U0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        db5 db5Var = this.t0;
        View view = db5Var.A4;
        View view2 = db5Var.z4;
        l85 l85Var = db5Var.o1;
        y85 y85Var = db5Var.T3;
        la5 la5Var = db5Var.J1;
        if (db5.v5 && this.q0 != db5Var.y4 && this.r0) {
            f = la5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.q0 = db5Var.y4;
        y85Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        y85Var.s = false;
        db5Var.G1();
        this.r0 = true;
        if (z2 && la5Var.getLeft() != f) {
            float left = f - la5Var.getLeft();
            la5Var.setTranslationX(left);
            l85Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = la5Var.animate().translationX(0.0f).setDuration(350L);
            r53 r53Var = r53.f;
            duration.setInterpolator(r53Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(r53Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(r53Var).start();
            l85Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(r53Var).start();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int L;
        float f;
        float f2;
        int L2;
        int i3;
        int i4;
        int i5;
        int e;
        int i6;
        int i7;
        boolean z4;
        boolean z5;
        boolean z6;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        db5 db5Var = this.t0;
        k95 k95Var = db5Var.z1;
        r85 r85Var = db5Var.G1;
        LinearLayout linearLayout = db5Var.u3;
        w95 w95Var = db5Var.H1;
        md5 md5Var = db5Var.g4;
        jb5 jb5Var = db5Var.h4;
        ve4 ve4Var = db5Var.R1;
        npc npcVar = db5Var.v1;
        yoa yoaVar = db5Var.N1;
        View view = db5Var.Z1;
        View view2 = db5Var.A4;
        View view3 = db5Var.z4;
        ArrayList arrayList = db5Var.R3;
        yoa yoaVar2 = db5Var.P1;
        i95 i95Var = db5Var.A1;
        ArrayList arrayList2 = db5Var.S3;
        u99 u99Var = db5Var.f4;
        y85 y85Var = db5Var.T3;
        la5 la5Var = db5Var.J1;
        u85 u85Var = db5Var.e4;
        int size = View.MeasureSpec.getSize(i2);
        this.m0 = true;
        if (View.MeasureSpec.getSize(i) > size && !hm.O1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = db5Var.b2;
        if (launchActivity != null && hm.F1(launchActivity)) {
            z = db5.u5;
        }
        View.MeasureSpec.getSize(i);
        y85Var.getClass();
        if (hm.O1() && View.MeasureSpec.getSize(i) > size && !db5Var.j1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (db5.u5 != z) {
            db5.u5 = z;
            if (npcVar.getMeasuredWidth() == 0) {
                int i14 = npcVar.getLayoutParams().width;
            }
            db5Var.W = false;
            if (db5.u5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            ve4Var.x1(i12);
            la5Var.c0();
            u85Var.c0();
            this.p0 = true;
            TextView textView = db5Var.L1;
            if (textView != null) {
                if (!db5.u5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (db5.v5 != z2) {
            db5.v5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            u99Var.setVisibility(i11);
            la5Var.c0();
            u85Var.c0();
            z3 = true;
            this.p0 = true;
        } else {
            z3 = true;
        }
        if (this.p0) {
            db5Var.E0(z3);
            db5Var.I1.f();
            jb5Var.G(u99Var, false);
            if (db5.v5) {
                md5Var.I(u99Var, false);
            }
            if (db5.v5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            u99Var.setVisibility(i7);
            if (db5.v5 && !y85Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            md5Var.H(u99Var, z4, true);
            boolean z7 = db5.v5;
            if (z7 && !y85Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            db5Var.F4 = z5;
            if (!z7 && y85Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            jb5Var.F(u85Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            u85Var.setVisibility(i8);
            if (!db5.v5 && y85Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            la5Var.setVisibility(i9);
            if (db5.u5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            ve4Var.x1(i10);
            db5Var.M1(false, false);
            la5Var.c0();
            u85Var.c0();
            hm.V3(la5Var);
            this.p0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            y85Var.setIsTablet(db5.v5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((ec5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (db5Var.j1()) {
            L = hm.L(72.0f);
        } else {
            L = hm.L(245.0f);
        }
        int i16 = paddingTop - L;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) y85Var.getLayoutParams();
        if (db5.v5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) db5Var.c2[i17].getLayoutParams();
            if (db5.v5) {
                layoutParams2.rightMargin = hm.L(328.0f);
            } else {
                layoutParams2.rightMargin = hm.L(8.0f);
            }
        }
        if (u99Var != null) {
            ((FrameLayout.LayoutParams) u99Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (i95Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) i95Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (db5Var.j1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int L3 = hm.L(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) la5Var.getLayoutParams();
        if (db5.v5) {
            if (db5Var.y4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = hm.L(320.0f);
            int L4 = hm.L(4.0f);
            layoutParams3.leftMargin = L4;
            layoutParams3.rightMargin = L4;
            layoutParams3.bottomMargin = L3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            L2 = hm.L(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (db5.u5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = hm.L(14.0f);
                layoutParams3.rightMargin = hm.L(90.0f);
                layoutParams3.leftMargin = hm.L(14.0f);
                L2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                L2 = hm.L(60.0f);
                layoutParams3.bottomMargin = L3;
                layoutParams3.topMargin = hm.L(14.0f) + a.getCurrentActionBarHeight();
                int L5 = hm.L(14.0f);
                layoutParams3.leftMargin = L5;
                layoutParams3.rightMargin = L5;
            }
        }
        int i18 = 81;
        if (db5.u5 && !db5.v5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = L3;
            if (db5.v5) {
                if (db5Var.y4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = hm.L(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = L3;
            if (db5.v5) {
                if (db5Var.y4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = hm.L(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (db5.u5) {
            u85Var.setPadding(0, hm.L(9.0f), 0, hm.L(9.0f));
        } else {
            u85Var.setPadding(hm.L(9.0f), 0, hm.L(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) db5Var.o1.getLayoutParams();
        if (db5.v5) {
            layoutParams6.width = hm.L(320.0f);
            layoutParams6.height = hm.L(120.0f);
            if (db5Var.y4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (db5.u5) {
            layoutParams6.width = hm.L(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = hm.L(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (db5.u5 && !db5.v5) {
            ((FrameLayout.LayoutParams) w95Var.getLayoutParams()).rightMargin = hm.L(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = hm.L(f2);
            ((FrameLayout.LayoutParams) r85Var.getLayoutParams()).rightMargin = hm.L(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = hm.L(f2);
        } else {
            ((FrameLayout.LayoutParams) w95Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) r85Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) u85Var.getLayoutParams();
        if (db5.u5) {
            if (!((v66) u85Var.getLayoutManager()).o) {
                ((v66) u85Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = hm.L(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = hm.L(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((v66) u85Var.getLayoutManager()).o) {
                ((v66) u85Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = hm.L(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = hm.L(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        k95Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) k95Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (i95Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) i95Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(hm.L(259.0f), (i16 / 5) * 3);
        if (db5.v5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = ow6.e(8.0f, i16 - max, 0);
        }
        if (la5Var.getPaddingTop() != e || la5Var.getPaddingBottom() != L2) {
            la5Var.setPadding(i5, e, i5, L2);
        }
        if (yoaVar2 != null) {
            int L6 = ((hm.L(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) yoaVar.getLayoutParams();
            layoutParams9.topMargin = L6 - hm.L(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) yoaVar2.getLayoutParams();
            layoutParams10.topMargin = hm.L(80.0f) + L6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) db5Var.O1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (hm.L(20.0f) + layoutParams10.topMargin <= size - hm.L(231.0f)) {
                    yoaVar.setVisibility(0);
                    yoaVar2.setVisibility(0);
                    layoutParams11.topMargin = L6;
                }
            }
            yoaVar.setVisibility(4);
            yoaVar2.setVisibility(4);
            layoutParams11.topMargin = L6 - hm.L(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((ec5) arrayList.get(i19)).g(y85Var.b, true);
        }
        this.m0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.o0) {
            this.o0 = measuredHeight;
            db5Var.U0(false);
        }
        db5Var.j4.f = getMeasuredWidth();
        db5Var.P0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.t0.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.t0.P1();
    }
}
