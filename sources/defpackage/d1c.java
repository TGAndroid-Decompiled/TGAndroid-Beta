package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PhotoViewer;
public final class d1c extends LinearLayout {
    public final byte a;
    public Object b;

    public d1c(ContextThemeWrapper contextThemeWrapper, final nk8 nk8Var) {
        super(contextThemeWrapper);
        this.a = (byte) 16;
        this.b = r1;
        setOrientation(1);
        c8 c = t7.c(false, false, this, 2131232383, wi6.M0(2131744744, null), false, null);
        c.d(-328966, -328966);
        c.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                nk8 nk8Var2 = nk8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = nk8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.f9;
                        photoViewer.x(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = nk8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.f9;
                        photoViewer2.x(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = nk8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.f9;
                        photoViewer3.x(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = nk8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.f9;
                        photoViewer4.x(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = nk8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.f9;
                        photoViewer5.x(true, true, 2.0f);
                        return;
                }
            }
        });
        c.setSelectorColor(268435455);
        c8 c2 = t7.c(false, false, this, 2131232387, wi6.M0(2131744747, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                nk8 nk8Var2 = nk8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = nk8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.f9;
                        photoViewer.x(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = nk8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.f9;
                        photoViewer2.x(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = nk8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.f9;
                        photoViewer3.x(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = nk8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.f9;
                        photoViewer4.x(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = nk8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.f9;
                        photoViewer5.x(true, true, 2.0f);
                        return;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8 c3 = t7.c(false, false, this, 2131232386, wi6.M0(2131744748, null), false, null);
        c3.d(-328966, -328966);
        c3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                nk8 nk8Var2 = nk8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = nk8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.f9;
                        photoViewer.x(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = nk8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.f9;
                        photoViewer2.x(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = nk8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.f9;
                        photoViewer3.x(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = nk8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.f9;
                        photoViewer4.x(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = nk8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.f9;
                        photoViewer5.x(true, true, 2.0f);
                        return;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8 c4 = t7.c(false, false, this, 2131232384, wi6.M0(2131744751, null), false, null);
        c4.d(-328966, -328966);
        c4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                nk8 nk8Var2 = nk8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = nk8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.f9;
                        photoViewer.x(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = nk8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.f9;
                        photoViewer2.x(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = nk8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.f9;
                        photoViewer3.x(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = nk8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.f9;
                        photoViewer4.x(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = nk8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.f9;
                        photoViewer5.x(true, true, 2.0f);
                        return;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8 c5 = t7.c(false, false, this, 2131232388, wi6.M0(2131744745, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r2;
                nk8 nk8Var2 = nk8Var;
                switch (b) {
                    case 0:
                        PhotoViewer photoViewer = nk8Var2.a;
                        Drawable[] drawableArr = PhotoViewer.f9;
                        photoViewer.x(true, true, 0.2f);
                        return;
                    case 1:
                        PhotoViewer photoViewer2 = nk8Var2.a;
                        Drawable[] drawableArr2 = PhotoViewer.f9;
                        photoViewer2.x(true, true, 0.5f);
                        return;
                    case 2:
                        PhotoViewer photoViewer3 = nk8Var2.a;
                        Drawable[] drawableArr3 = PhotoViewer.f9;
                        photoViewer3.x(true, true, 1.0f);
                        return;
                    case 3:
                        PhotoViewer photoViewer4 = nk8Var2.a;
                        Drawable[] drawableArr4 = PhotoViewer.f9;
                        photoViewer4.x(true, true, 1.5f);
                        return;
                    default:
                        PhotoViewer photoViewer5 = nk8Var2.a;
                        Drawable[] drawableArr5 = PhotoViewer.f9;
                        photoViewer5.x(true, true, 2.0f);
                        return;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8[] c8VarArr = {c, c2, c3, c4, c5};
        View y19Var = new y19(contextThemeWrapper, (byte) 8);
        y19Var.setMinimumWidth(bm.M(196.0f));
        y19Var.setBackgroundColor(-15198184);
        addView(y19Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) y19Var.getLayoutParams();
        if (wi6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = bm.M(8.0f);
        y19Var.setLayoutParams(layoutParams);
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
            case 10:
                int width = getWidth() / 2;
                int height = getHeight() / 2;
                byc bycVar = (byc) this.b;
                Camera camera = bycVar.M;
                camera.save();
                camera.rotateY(7.0f);
                Matrix matrix = bycVar.N;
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
                Matrix matrix2 = bycVar.O;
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
            case 11:
                da9 da9Var = (da9) this.b;
                d1c d1cVar = da9Var.c;
                int i = da9Var.e;
                if (i >= 0 && i < d1cVar.getChildCount()) {
                    float width2 = (childAt.getWidth() / 2.0f) + childAt.getLeft();
                    if (d1cVar.getChildAt(da9Var.e).getWidth() != 0) {
                        if (Float.isNaN(da9Var.f)) {
                            da9Var.f = width2;
                        } else {
                            float f6 = da9Var.f;
                            if (f6 != width2) {
                                float f7 = width2 - f6;
                                if (Math.abs(f7) >= 0.5f) {
                                    width2 = (f7 * 0.3f) + da9Var.f;
                                }
                                da9Var.f = width2;
                                d1cVar.invalidate();
                            }
                        }
                        canvas.drawCircle(da9Var.f, d1cVar.getHeight() / 2.0f, (da9Var.getHeight() - bm.M(6.0f)) / 2.0f, da9Var.d);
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
            case 15:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                SparseIntArray sparseIntArray = scrollSlidingTextTabStrip.P;
                if (scrollSlidingTextTabStrip.b != null && scrollSlidingTextTabStrip.p0) {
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
                            if (motionEvent.getX() < bm.M(16.0f)) {
                                scrollSlidingTextTabStrip.scrollBy(-bm.M(1.0f), 0);
                            } else if (motionEvent.getX() >= getWidth() - bm.M(16.0f)) {
                                scrollSlidingTextTabStrip.scrollBy(bm.M(1.0f), 0);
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
                                v5a v5aVar = scrollSlidingTextTabStrip.b;
                                sparseIntArray.get(i);
                                v5aVar.getClass();
                            }
                        }
                    } else if (motionEvent.getAction() == 1) {
                        View view3 = scrollSlidingTextTabStrip.d0;
                        if (view3 != null) {
                            view3.animate().translationX(0.0f).translationY(0.0f).setDuration(320L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                                public final d1c b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b = r2;
                                    d1c d1cVar = this.b;
                                    switch (b) {
                                        case 0:
                                            d1cVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) d1cVar.b).invalidate();
                                            return;
                                        default:
                                            d1cVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) d1cVar.b).invalidate();
                                            return;
                                    }
                                }
                            }).setInterpolator(a73.h).start();
                        }
                        scrollSlidingTextTabStrip.d0 = null;
                    } else if (motionEvent.getAction() == 3) {
                        View view4 = scrollSlidingTextTabStrip.d0;
                        if (view4 != null) {
                            view4.animate().translationX(0.0f).translationY(0.0f).setDuration(320L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                                public final d1c b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b = r2;
                                    d1c d1cVar = this.b;
                                    switch (b) {
                                        case 0:
                                            d1cVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) d1cVar.b).invalidate();
                                            return;
                                        default:
                                            d1cVar.invalidate();
                                            ((ScrollSlidingTextTabStrip) d1cVar.b).invalidate();
                                            return;
                                    }
                                }
                            }).setInterpolator(a73.h).start();
                        }
                        scrollSlidingTextTabStrip.d0 = null;
                    }
                    if (scrollSlidingTextTabStrip.d0 == null && !super.dispatchTouchEvent(motionEvent)) {
                        return false;
                    }
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 16:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 17:
                if (!((k6b) this.b).c0.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 18:
                if (!((fbb) this.b).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 8:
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
                if ((view instanceof l8) && ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).O != null) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 2:
                if (view == ((xc0) this.b).a) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 9:
                yv8 yv8Var = (yv8) ((sy0) this.b).d;
                if (view == yv8Var.i2 && yv8Var.y2) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 14:
                r5a r5aVar = (r5a) this.b;
                if (view instanceof qfb) {
                    ((qfb) view).a(r5aVar.j0);
                }
                if (view == r5aVar.s) {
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
                    qc2[] qc2VarArr = (qc2[]) this.b;
                    if (i < qc2VarArr.length) {
                        qc2VarArr[i].invalidate();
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
            case 23:
                super.onAttachedToWindow();
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                u8d u8dVar = (u8d) this.b;
                viewTreeObserver.addOnPreDrawListener(u8dVar.T);
                getViewTreeObserver().addOnWindowFocusChangeListener(u8dVar.W);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 23:
                ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                u8d u8dVar = (u8d) this.b;
                viewTreeObserver.removeOnPreDrawListener(u8dVar.T);
                getViewTreeObserver().removeOnWindowFocusChangeListener(u8dVar.W);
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
            case 21:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setVisibleToUser(((hyc) this.b).B0);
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
                return ((gq4) this.b).d();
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
                    if (childAt != ((w14) this.b).s.F && childAt != null) {
                        childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                        paddingLeft = nu9.w(2.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                return;
            case 7:
                ((ou4) this.b).c.a(getMeasuredWidth());
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 15:
                super.onLayout(z, i, i2, i3, i4);
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                SparseIntArray sparseIntArray = scrollSlidingTextTabStrip.Q;
                if (scrollSlidingTextTabStrip.n0 && sparseIntArray.indexOfKey(scrollSlidingTextTabStrip.r) >= 0 && scrollSlidingTextTabStrip.a.getChildAt(sparseIntArray.get(scrollSlidingTextTabStrip.r)) != null) {
                    scrollSlidingTextTabStrip.i(sparseIntArray.get(scrollSlidingTextTabStrip.r), false);
                    scrollSlidingTextTabStrip.n0 = false;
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
        int i4 = i2;
        int i5 = 0;
        switch (this.a) {
            case 0:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(123.0f), 1073741824));
                return;
            case 1:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout.P) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.F = -1000000;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.G = -1000000;
                    int childCount = getChildCount();
                    ArrayList arrayList = null;
                    int i6 = 0;
                    int i7 = 0;
                    int i8 = 0;
                    while (i6 < childCount) {
                        View childAt = getChildAt(i6);
                        if (childAt.getVisibility() != 8) {
                            Object tag = childAt.getTag(2131296741);
                            Object tag2 = childAt.getTag(2131296587);
                            Object tag3 = childAt.getTag(2131296439);
                            if (tag != null) {
                                childAt.getLayoutParams().width = -2;
                            }
                            measureChildWithMargins(childAt, i, 0, i4, 0);
                            if (tag3 == null) {
                                if (!(tag instanceof Integer)) {
                                    if (tag2 == null) {
                                        i7 = Math.max(i7, childAt.getMeasuredWidth());
                                    }
                                } else {
                                    i8 = Math.max(((Integer) tag).intValue(), childAt.getMeasuredWidth());
                                    int measuredHeight = childAt.getMeasuredHeight();
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.F = measuredHeight;
                                    actionBarPopupWindow$ActionBarPopupWindowLayout.G = bm.M(6.0f) + measuredHeight;
                                }
                            }
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(childAt);
                        }
                        i6++;
                        i4 = i2;
                    }
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        while (i5 < size2) {
                            ((View) arrayList.get(i5)).getLayoutParams().width = Math.max(i7, i8);
                            i5++;
                        }
                    }
                }
                super.onMeasure(i, i2);
                return;
            case 5:
                super.onMeasure(Math.max(View.MeasureSpec.getSize(i), View.MeasureSpec.makeMeasureSpec(bm.M(((w14) this.b).b.getChildCount() << 5), 1073741824)), i4);
                return;
            case 6:
                int i9 = i;
                gq4 gq4Var = (gq4) this.b;
                if (gq4Var.d() && (size = gq4Var.J) != null) {
                    i9 = View.MeasureSpec.makeMeasureSpec(size.getWidth(), 1073741824);
                }
                super.onMeasure(i9, i4);
                return;
            case 8:
                int childCount2 = getChildCount();
                int i10 = 0;
                for (int i11 = 0; i11 < childCount2; i11++) {
                    if (getChildAt(i11).getVisibility() == 0) {
                        i10++;
                    }
                }
                int size3 = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
                int size4 = View.MeasureSpec.getSize(i4);
                if (i10 != 0) {
                    int min = Math.min(bm.M(56.0f), size3 / i10);
                    if (((PhotoViewer) this.b).k1.getVisibility() == 0) {
                        if (((PhotoViewer) this.b).f8 < 2) {
                            i3 = 48;
                        } else {
                            i3 = 64;
                        }
                        int max = Math.max(0, (min - bm.M(i3)) / 2);
                        ((PhotoViewer) this.b).k1.setPadding(max, 0, max, 0);
                    }
                    while (i5 < childCount2) {
                        View childAt2 = getChildAt(i5);
                        if (childAt2.getVisibility() != 8) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(size4, 1073741824));
                        }
                        i5++;
                    }
                    setMeasuredDimension(getPaddingRight() + getPaddingLeft() + (min * i10), size4);
                    return;
                }
                setMeasuredDimension(getPaddingRight() + getPaddingLeft() + size3, size4);
                return;
            case 12:
                int size5 = View.MeasureSpec.getSize(i);
                int paddingRight = getPaddingRight() + getPaddingLeft();
                sr9 sr9Var = (sr9) this.b;
                LinearLayout linearLayout = sr9Var.n0;
                if (linearLayout != null) {
                    linearLayout.measure(View.MeasureSpec.makeMeasureSpec(size5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sr9Var.n0.getLayoutParams();
                    paddingRight += sr9Var.n0.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                }
                LinearLayout linearLayout2 = sr9Var.o0;
                if (linearLayout2 != null) {
                    linearLayout2.measure(View.MeasureSpec.makeMeasureSpec(size5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) sr9Var.o0.getLayoutParams();
                    paddingRight += sr9Var.o0.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                }
                LinearLayout linearLayout3 = sr9Var.p0;
                if (linearLayout3 != null) {
                    linearLayout3.measure(View.MeasureSpec.makeMeasureSpec(size5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) sr9Var.p0.getLayoutParams();
                    paddingRight += sr9Var.p0.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                }
                sr9Var.l0 = Math.max(0, size5 - paddingRight);
                super.onMeasure(i, i2);
                return;
            case 13:
                int size6 = View.MeasureSpec.getSize(i);
                int paddingRight2 = getPaddingRight() + getPaddingLeft();
                mt9 mt9Var = (mt9) this.b;
                LinearLayout linearLayout4 = mt9Var.O;
                LinearLayout linearLayout5 = mt9Var.N;
                LinearLayout linearLayout6 = mt9Var.M;
                if (linearLayout6 != null) {
                    linearLayout6.measure(View.MeasureSpec.makeMeasureSpec(size6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) linearLayout6.getLayoutParams();
                    paddingRight2 += linearLayout6.getMeasuredWidth() + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin;
                }
                if (linearLayout5 != null) {
                    linearLayout5.measure(View.MeasureSpec.makeMeasureSpec(size6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) linearLayout5.getLayoutParams();
                    paddingRight2 += linearLayout5.getMeasuredWidth() + marginLayoutParams5.leftMargin + marginLayoutParams5.rightMargin;
                }
                if (linearLayout4 != null) {
                    linearLayout4.measure(View.MeasureSpec.makeMeasureSpec(size6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), 1073741824));
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) linearLayout4.getLayoutParams();
                    paddingRight2 += linearLayout4.getMeasuredWidth() + marginLayoutParams6.leftMargin + marginLayoutParams6.rightMargin;
                }
                mt9Var.L = Math.max(0, size6 - paddingRight2);
                super.onMeasure(i, i2);
                return;
            case 20:
                super.onMeasure(i, i2);
                if (wi6.a0) {
                    ((ngc) this.b).c.setPivotX(getMeasuredWidth());
                    return;
                }
                return;
            case 22:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round((1.0f - ((s4d) this.b).I0) * getMeasuredHeight()));
                return;
            case 23:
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
            case 15:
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
            case 19:
                teb tebVar = (teb) this.b;
                mf0 mf0Var = tebVar.b;
                if (getVisibility() == 8 && i == 0) {
                    tebVar.c();
                    if (nf6.e(3)) {
                        mf0Var.getImageReceiver().u0(false);
                    }
                } else if (i == 8) {
                    mf0Var.getImageReceiver().f();
                }
                super.setVisibility(i);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public d1c(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public d1c(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
