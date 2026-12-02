package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PhotoViewer;
public final class stb extends LinearLayout {
    public final byte a;
    public Object b;

    public stb(ContextThemeWrapper contextThemeWrapper, final qe8 qe8Var) {
        super(contextThemeWrapper);
        this.a = (byte) 17;
        this.b = r1;
        setOrientation(1);
        a8 c = r7.c(false, false, this, 2131232377, ue6.M0(2131744907, null), false, null);
        c.d(-328966, -328966);
        c.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                qe8 qe8Var2 = qe8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = qe8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.e9;
                        photoViewer.x(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = qe8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.e9;
                        photoViewer2.x(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = qe8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.e9;
                        photoViewer3.x(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = qe8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.e9;
                        photoViewer4.x(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = qe8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.e9;
                        photoViewer5.x(true, true, 2.0f);
                        return;
                }
            }
        });
        c.setSelectorColor(268435455);
        a8 c2 = r7.c(false, false, this, 2131232381, ue6.M0(2131744910, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                qe8 qe8Var2 = qe8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = qe8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.e9;
                        photoViewer.x(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = qe8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.e9;
                        photoViewer2.x(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = qe8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.e9;
                        photoViewer3.x(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = qe8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.e9;
                        photoViewer4.x(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = qe8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.e9;
                        photoViewer5.x(true, true, 2.0f);
                        return;
                }
            }
        });
        c2.setSelectorColor(268435455);
        a8 c3 = r7.c(false, false, this, 2131232380, ue6.M0(2131744911, null), false, null);
        c3.d(-328966, -328966);
        c3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                qe8 qe8Var2 = qe8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = qe8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.e9;
                        photoViewer.x(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = qe8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.e9;
                        photoViewer2.x(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = qe8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.e9;
                        photoViewer3.x(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = qe8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.e9;
                        photoViewer4.x(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = qe8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.e9;
                        photoViewer5.x(true, true, 2.0f);
                        return;
                }
            }
        });
        c3.setSelectorColor(268435455);
        a8 c4 = r7.c(false, false, this, 2131232378, ue6.M0(2131744914, null), false, null);
        c4.d(-328966, -328966);
        c4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                qe8 qe8Var2 = qe8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = qe8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.e9;
                        photoViewer.x(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = qe8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.e9;
                        photoViewer2.x(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = qe8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.e9;
                        photoViewer3.x(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = qe8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.e9;
                        photoViewer4.x(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = qe8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.e9;
                        photoViewer5.x(true, true, 2.0f);
                        return;
                }
            }
        });
        c4.setSelectorColor(268435455);
        a8 c5 = r7.c(false, false, this, 2131232382, ue6.M0(2131744908, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                qe8 qe8Var2 = qe8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = qe8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.e9;
                        photoViewer.x(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = qe8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.e9;
                        photoViewer2.x(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = qe8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.e9;
                        photoViewer3.x(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = qe8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.e9;
                        photoViewer4.x(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = qe8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.e9;
                        photoViewer5.x(true, true, 2.0f);
                        return;
                }
            }
        });
        c5.setSelectorColor(268435455);
        a8[] a8VarArr = {c, c2, c3, c4, c5};
        View bw8Var = new bw8(contextThemeWrapper, (byte) 9);
        bw8Var.setMinimumWidth(gl.M(196.0f));
        bw8Var.setBackgroundColor(-15198184);
        addView(bw8Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) bw8Var.getLayoutParams();
        if (ue6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = gl.M(8.0f);
        bw8Var.setLayoutParams(layoutParams);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        switch (this.a) {
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                float f = chatActivityEnterView.y1;
                if (f < 1.0f) {
                    if (f > 0.0f) {
                        int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - chatActivityEnterView.y1) * 255.0f));
                        super.dispatchDraw(canvas);
                        canvas.restoreToCount(saveLayerAlpha);
                        return;
                    }
                    super.dispatchDraw(canvas);
                    return;
                }
                return;
            case 11:
                int width = getWidth() / 2;
                int height = getHeight() / 2;
                ppc ppcVar = (ppc) this.b;
                Camera camera = ppcVar.M;
                camera.save();
                camera.rotateY(7.0f);
                Matrix matrix = ppcVar.N;
                camera.getMatrix(matrix);
                camera.restore();
                float f2 = -width;
                float f3 = -height;
                matrix.preTranslate(f2, f3);
                float f4 = width;
                float f5 = height;
                matrix.postTranslate(f4, f5);
                canvas.save();
                canvas.clipRect(width, 0, getWidth(), getHeight());
                canvas.concat(matrix);
                super.dispatchDraw(canvas);
                canvas.restore();
                camera.save();
                camera.rotateY(-7.0f);
                Matrix matrix2 = ppcVar.O;
                camera.getMatrix(matrix2);
                camera.restore();
                matrix2.preTranslate(f2, f3);
                matrix2.postTranslate(f4, f5);
                canvas.save();
                canvas.clipRect(0, 0, width, getHeight());
                canvas.concat(matrix2);
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            case 12:
                u39 u39Var = (u39) this.b;
                stb stbVar = u39Var.c;
                int i = u39Var.e;
                if (i >= 0 && i < stbVar.getChildCount()) {
                    float width2 = (childAt.getWidth() / 2.0f) + childAt.getLeft();
                    if (stbVar.getChildAt(u39Var.e).getWidth() != 0) {
                        if (Float.isNaN(u39Var.f)) {
                            u39Var.f = width2;
                        } else {
                            float f6 = u39Var.f;
                            if (f6 != width2) {
                                float f7 = width2 - f6;
                                if (Math.abs(f7) >= 0.5f) {
                                    width2 = (f7 * 0.3f) + u39Var.f;
                                }
                                u39Var.f = width2;
                                stbVar.invalidate();
                            }
                        }
                        canvas.drawCircle(u39Var.f, stbVar.getHeight() / 2.0f, (u39Var.getHeight() - gl.M(6.0f)) / 2.0f, u39Var.d);
                    }
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        View view;
        switch (this.a) {
            case 16:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                SparseIntArray sparseIntArray = scrollSlidingTextTabStrip.P;
                if (scrollSlidingTextTabStrip.b != null && scrollSlidingTextTabStrip.o0) {
                    if (motionEvent.getAction() == 0) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        int i2 = 0;
                        while (true) {
                            if (i2 < getChildCount()) {
                                view = getChildAt(i2);
                                if (x < view.getX() || x > view.getX() + view.getWidth() || y < view.getY() || y > view.getY() + view.getHeight()) {
                                    i2++;
                                }
                            } else {
                                view = null;
                            }
                        }
                        scrollSlidingTextTabStrip.d0 = view;
                        if (view != null && getParent() != null) {
                            sparseIntArray.get(indexOfChild(scrollSlidingTextTabStrip.d0));
                            scrollSlidingTextTabStrip.b.getClass();
                            scrollSlidingTextTabStrip.d0 = null;
                            return super.dispatchTouchEvent(motionEvent);
                        }
                    } else if (motionEvent.getAction() == 2) {
                        View view2 = scrollSlidingTextTabStrip.d0;
                        if (view2 != null) {
                            view2.setTranslationX(motionEvent.getX() - 0.0f);
                            int indexOfChild = indexOfChild(scrollSlidingTextTabStrip.d0);
                            if (scrollSlidingTextTabStrip.n == indexOfChild) {
                                scrollSlidingTextTabStrip.invalidate();
                            }
                            if (motionEvent.getX() < gl.M(16.0f)) {
                                scrollSlidingTextTabStrip.scrollBy(-gl.M(1.0f), 0);
                            } else if (motionEvent.getX() >= getWidth() - gl.M(16.0f)) {
                                scrollSlidingTextTabStrip.scrollBy(gl.M(1.0f), 0);
                            }
                            float width = (scrollSlidingTextTabStrip.d0.getWidth() / 2.0f) + scrollSlidingTextTabStrip.d0.getX();
                            int width2 = scrollSlidingTextTabStrip.d0.getWidth();
                            if (width < 0.0f) {
                                i = 0;
                            } else {
                                i = 0;
                                while (true) {
                                    if (i < getChildCount()) {
                                        View childAt = getChildAt(i);
                                        float width3 = (childAt.getWidth() / 2.0f) + childAt.getLeft();
                                        if (width < width3 - (Math.min(width2, childAt.getWidth()) / 2.0f) || width > (Math.min(width2, childAt.getWidth()) / 2.0f) + width3) {
                                            i++;
                                        }
                                    } else {
                                        i = getChildCount() - 1;
                                    }
                                }
                            }
                            if (i != indexOfChild) {
                                vz9 vz9Var = scrollSlidingTextTabStrip.b;
                                sparseIntArray.get(i);
                                vz9Var.getClass();
                            }
                        }
                    } else if (motionEvent.getAction() == 1) {
                        View view3 = scrollSlidingTextTabStrip.d0;
                        if (view3 != null) {
                            view3.animate().translationX(0.0f).translationY(0.0f).setDuration(320L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                                public final stb b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b = r2;
                                    stb stbVar = this.b;
                                    switch (b) {
                                        case 0:
                                            stbVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) stbVar.b).invalidate();
                                            return;
                                        default:
                                            stbVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) stbVar.b).invalidate();
                                            return;
                                    }
                                }
                            }).setInterpolator(q53.h).start();
                        }
                        scrollSlidingTextTabStrip.d0 = null;
                    } else if (motionEvent.getAction() == 3) {
                        View view4 = scrollSlidingTextTabStrip.d0;
                        if (view4 != null) {
                            view4.animate().translationX(0.0f).translationY(0.0f).setDuration(320L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                                public final stb b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b = r2;
                                    stb stbVar = this.b;
                                    switch (b) {
                                        case 0:
                                            stbVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) stbVar.b).invalidate();
                                            return;
                                        default:
                                            stbVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) stbVar.b).invalidate();
                                            return;
                                    }
                                }
                            }).setInterpolator(q53.h).start();
                        }
                        scrollSlidingTextTabStrip.d0 = null;
                    }
                    if (scrollSlidingTextTabStrip.d0 == null && !super.dispatchTouchEvent(motionEvent)) {
                        return false;
                    }
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 17:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 18:
                if (!((tza) this.b).b0.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 19:
                if (!((m4b) this.b).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 9:
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    if (getChildAt(i).getVisibility() == 0) {
                        super.draw(canvas);
                        return;
                    }
                }
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 1:
                if ((view instanceof j8) && ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).O != null) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 2:
                if (view == ((yb0) this.b).a) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 8:
                boolean drawChild = super.drawChild(canvas, view, j);
                xf5 xf5Var = (xf5) this.b;
                if (view == xf5Var.b && xf5Var.y != null) {
                    int measuredHeight = xf5Var.s.getMeasuredHeight();
                    xf5Var.y.setBounds(0, measuredHeight, getMeasuredWidth(), xf5Var.y.getIntrinsicHeight() + measuredHeight);
                    xf5Var.y.draw(canvas);
                }
                return drawChild;
            case 10:
                bq8 bq8Var = (bq8) ((zx0) this.b).d;
                if (view == bq8Var.i2 && bq8Var.y2) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 15:
                rz9 rz9Var = (rz9) this.b;
                if (view instanceof w8b) {
                    ((w8b) view).a(rz9Var.j0);
                }
                if (view == rz9Var.s) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                int i = 0;
                while (true) {
                    rb2[] rb2VarArr = (rb2[]) this.b;
                    if (i < rb2VarArr.length) {
                        rb2VarArr[i].invalidate();
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 25:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener(((e0d) this.b).T);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 25:
                getViewTreeObserver().removeOnPreDrawListener(((e0d) this.b).T);
                super.onDetachedFromWindow();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 23:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setVisibleToUser(((vpc) this.b).B0);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 6:
                return ((io4) this.b).d();
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                setPivotX(getWidth());
                return;
            case 5:
                int paddingLeft = getPaddingLeft();
                int i5 = (i4 - i2) / 2;
                for (int i6 = 0; i6 < getChildCount(); i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt != ((e04) this.b).s.F && childAt != null) {
                        childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                        paddingLeft = nm9.v(2.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                return;
            case 7:
                ((ps4) this.b).c.a(getMeasuredWidth());
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 16:
                super.onLayout(z, i, i2, i3, i4);
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                SparseIntArray sparseIntArray = scrollSlidingTextTabStrip.Q;
                if (scrollSlidingTextTabStrip.m0 && sparseIntArray.indexOfKey(scrollSlidingTextTabStrip.r) >= 0 && scrollSlidingTextTabStrip.a.getChildAt(sparseIntArray.get(scrollSlidingTextTabStrip.r)) != null) {
                    scrollSlidingTextTabStrip.h(sparseIntArray.get(scrollSlidingTextTabStrip.r), false);
                    scrollSlidingTextTabStrip.m0 = false;
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Size size;
        int i3;
        int i4;
        int i5 = i2;
        int i6 = 0;
        switch (this.a) {
            case 0:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(123.0f), 1073741824));
                return;
            case 1:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout.P) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.F = -1000000;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.G = -1000000;
                    int childCount = getChildCount();
                    ArrayList arrayList = null;
                    int i7 = 0;
                    int i8 = 0;
                    int i9 = 0;
                    while (i7 < childCount) {
                        View childAt = getChildAt(i7);
                        if (childAt.getVisibility() != 8) {
                            Object tag = childAt.getTag(2131296741);
                            Object tag2 = childAt.getTag(2131296587);
                            Object tag3 = childAt.getTag(2131296439);
                            if (tag != null) {
                                childAt.getLayoutParams().width = -2;
                            }
                            measureChildWithMargins(childAt, i, 0, i5, 0);
                            if (tag3 == null) {
                                if (!(tag instanceof Integer)) {
                                    if (tag2 == null) {
                                        i8 = Math.max(i8, childAt.getMeasuredWidth());
                                    }
                                } else {
                                    i9 = Math.max(((Integer) tag).intValue(), childAt.getMeasuredWidth());
                                    int measuredHeight = childAt.getMeasuredHeight();
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.F = measuredHeight;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.G = gl.M(6.0f) + measuredHeight;
                                }
                            }
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(childAt);
                        }
                        i7++;
                        i5 = i2;
                    }
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        while (i6 < size2) {
                            ((View) arrayList.get(i6)).getLayoutParams().width = Math.max(i8, i9);
                            i6++;
                        }
                    }
                }
                super.onMeasure(i, i2);
                return;
            case 5:
                super.onMeasure(Math.max(View.MeasureSpec.getSize(i), View.MeasureSpec.makeMeasureSpec(gl.M(((e04) this.b).b.getChildCount() << 5), 1073741824)), i5);
                return;
            case 6:
                int i10 = i;
                io4 io4Var = (io4) this.b;
                if (io4Var.d() && (size = io4Var.J) != null) {
                    i10 = View.MeasureSpec.makeMeasureSpec(size.getWidth(), 1073741824);
                }
                super.onMeasure(i10, i5);
                return;
            case 9:
                int childCount2 = getChildCount();
                int i11 = 0;
                for (int i12 = 0; i12 < childCount2; i12++) {
                    if (getChildAt(i12).getVisibility() == 0) {
                        i11++;
                    }
                }
                int size3 = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
                int size4 = View.MeasureSpec.getSize(i5);
                if (i11 != 0) {
                    int min = Math.min(gl.M(56.0f), size3 / i11);
                    if (((PhotoViewer) this.b).k1.getVisibility() == 0) {
                        if (((PhotoViewer) this.b).e8 < 2) {
                            i3 = 48;
                        } else {
                            i3 = 64;
                        }
                        int max = Math.max(0, (min - gl.M(i3)) / 2);
                        ((PhotoViewer) this.b).k1.setPadding(max, 0, max, 0);
                    }
                    while (i6 < childCount2) {
                        View childAt2 = getChildAt(i6);
                        if (childAt2.getVisibility() != 8) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                        }
                        i6++;
                    }
                    setMeasuredDimension(getPaddingRight() + getPaddingLeft() + (min * i11), size4);
                    return;
                }
                setMeasuredDimension(getPaddingRight() + getPaddingLeft() + size3, size4);
                return;
            case 13:
                int size5 = View.MeasureSpec.getSize(i);
                int paddingRight = getPaddingRight() + getPaddingLeft();
                rl9 rl9Var = (rl9) this.b;
                LinearLayout linearLayout = rl9Var.n0;
                if (linearLayout != null) {
                    linearLayout.measure(View.MeasureSpec.makeMeasureSpec(size5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rl9Var.n0.getLayoutParams();
                    paddingRight += rl9Var.n0.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                }
                LinearLayout linearLayout2 = rl9Var.o0;
                if (linearLayout2 != null) {
                    linearLayout2.measure(View.MeasureSpec.makeMeasureSpec(size5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) rl9Var.o0.getLayoutParams();
                    paddingRight += rl9Var.o0.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                }
                LinearLayout linearLayout3 = rl9Var.p0;
                if (linearLayout3 != null) {
                    linearLayout3.measure(View.MeasureSpec.makeMeasureSpec(size5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) rl9Var.p0.getLayoutParams();
                    paddingRight += rl9Var.p0.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                }
                rl9Var.l0 = Math.max(0, size5 - paddingRight);
                super.onMeasure(i, i2);
                return;
            case 14:
                int size6 = View.MeasureSpec.getSize(i);
                int paddingRight2 = getPaddingRight() + getPaddingLeft();
                nn9 nn9Var = (nn9) this.b;
                LinearLayout linearLayout4 = nn9Var.O;
                LinearLayout linearLayout5 = nn9Var.N;
                LinearLayout linearLayout6 = nn9Var.M;
                if (linearLayout6 != null) {
                    linearLayout6.measure(View.MeasureSpec.makeMeasureSpec(size6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) linearLayout6.getLayoutParams();
                    paddingRight2 += linearLayout6.getMeasuredWidth() + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin;
                }
                if (linearLayout5 != null) {
                    linearLayout5.measure(View.MeasureSpec.makeMeasureSpec(size6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) linearLayout5.getLayoutParams();
                    paddingRight2 += linearLayout5.getMeasuredWidth() + marginLayoutParams5.leftMargin + marginLayoutParams5.rightMargin;
                }
                if (linearLayout4 != null) {
                    linearLayout4.measure(View.MeasureSpec.makeMeasureSpec(size6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) linearLayout4.getLayoutParams();
                    paddingRight2 += linearLayout4.getMeasuredWidth() + marginLayoutParams6.leftMargin + marginLayoutParams6.rightMargin;
                }
                nn9Var.L = Math.max(0, size6 - paddingRight2);
                super.onMeasure(i, i2);
                return;
            case 21:
                super.onMeasure(i, i2);
                if (ue6.a0) {
                    ((t8c) this.b).c.setPivotX(getMeasuredWidth());
                    return;
                }
                return;
            case 22:
                super.onMeasure(i, i2);
                ucc uccVar = (ucc) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) uccVar.c.getLayoutParams();
                if (uccVar.a.getVisibility() == 8) {
                    i4 = gl.m;
                } else {
                    i4 = 0;
                }
                int M = gl.M(8.0f) + i4;
                if (uccVar.P == 2 && gl.N1()) {
                    Point point = gl.q;
                    if (point.x <= point.y) {
                        i6 = gl.M(32.0f);
                    }
                }
                marginLayoutParams7.topMargin = M + i6;
                return;
            case 24:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round((1.0f - ((dwc) this.b).I0) * getMeasuredHeight()));
                return;
            case 25:
                super.onMeasure(i, 0);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 16:
                super.setAlpha(f);
                ((ScrollSlidingTextTabStrip) this.b).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 20:
                a8b a8bVar = (a8b) this.b;
                ne0 ne0Var = a8bVar.b;
                if (getVisibility() == 8 && i == 0) {
                    a8bVar.c();
                    if (mb6.e(3)) {
                        ne0Var.getImageReceiver().w0(false);
                    }
                } else if (i == 8) {
                    ne0Var.getImageReceiver().f();
                }
                super.setVisibility(i);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public stb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public stb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
