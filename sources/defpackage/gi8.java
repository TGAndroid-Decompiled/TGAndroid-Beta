package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class gi8 extends dqa {
    public final Paint e0;
    public boolean f0;
    public boolean g0;
    public ArrayList h0;
    public final PhotoViewer i0;

    public gi8(PhotoViewer photoViewer, Activity activity, Activity activity2) {
        super(activity, activity2);
        this.i0 = photoViewer;
        Paint paint = new Paint();
        this.e0 = paint;
        setWillNotDraw(false);
        paint.setColor(855638016);
        setLayerType(2, null);
    }

    @Override
    public final void K() {
        float f;
        super.K();
        PhotoViewer photoViewer = this.i0;
        if (photoViewer.v1) {
            rg8 rg8Var = photoViewer.a1[0];
            if (getKeyboardHeight() <= pm.M(20.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            rg8Var.e(2, f, true);
        }
    }

    public final void R() {
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.h0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.h0 = arrayList;
            }
            arrayList.clear();
            PhotoViewer photoViewer = this.i0;
            if (photoViewer.w4 == 1 || photoViewer.q6 == 1) {
                int measuredHeight = getMeasuredHeight();
                int measuredWidth = getMeasuredWidth();
                this.h0.add(new Rect(0, qp8.E(200.0f, measuredHeight, 2), pm.M(100.0f), (pm.M(200.0f) + measuredHeight) / 2));
                this.h0.add(new Rect(measuredWidth - pm.M(100.0f), qp8.E(200.0f, measuredHeight, 2), measuredWidth, (pm.M(200.0f) + measuredHeight) / 2));
            }
            setSystemGestureExclusionRects(this.h0);
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        PhotoViewer photoViewer = this.i0;
        photoViewer.U.m(photoViewer.k0.getContext()).draw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        PhotoViewer photoViewer = this.i0;
        lte m = photoViewer.U.m(getContext());
        mte mteVar = m.r;
        if (motionEvent.getAction() == 0) {
            m.h = motionEvent.getX();
            m.n = motionEvent.getY();
            mteVar.e = mteVar.w();
        } else if (mteVar.e && Math.abs(motionEvent.getX() - m.h) < pm.e && Math.abs(motionEvent.getY() - m.n) < pm.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1)) {
            motionEvent.getX();
            motionEvent.getY();
            if (!mteVar.i && mteVar.e) {
                mteVar.e(false);
            }
        }
        if (photoViewer.U.w()) {
            photoViewer.U.m(getContext()).onTouchEvent(motionEvent);
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        PhotoViewer photoViewer = this.i0;
        uh8 uh8Var = photoViewer.j0;
        if (uh8Var != null && uh8Var.y) {
            int measuredHeight = ((int) ((photoViewer.c6 - 1.0f) * uh8Var.getWebView().getMeasuredHeight())) / 2;
            imf imfVar = photoViewer.D1;
            if (imfVar != null && imfVar.j) {
                imfVar.setBounds(photoViewer.j0.getLeft(), (photoViewer.j0.getWebView().getTop() - measuredHeight) + ((int) (photoViewer.a6 / photoViewer.c6)), photoViewer.j0.getRight(), photoViewer.j0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.a6 / photoViewer.c6)));
                photoViewer.D1.draw(canvas);
            }
            d3a d3aVar = photoViewer.E1;
            if (d3aVar != null && d3aVar.a()) {
                photoViewer.E1.setBounds(photoViewer.j0.getLeft(), (int) ((photoViewer.J.getAlpha() * pm.M(90.0f)) + pm.m), photoViewer.j0.getRight(), photoViewer.j0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.a6 / photoViewer.c6)));
                photoViewer.E1.draw(canvas);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        PhotoViewer photoViewer = this.i0;
        if (view != photoViewer.U.m(photoViewer.k0.getContext()) && view != photoViewer.u5 && view != photoViewer.B4 && view != photoViewer.C4 && view != photoViewer.b1) {
            FrameLayout frameLayout = photoViewer.f8;
            if (view == frameLayout && frameLayout.getTranslationY() > 0.0f && photoViewer.T0.getTranslationY() == 0.0f) {
                canvas.save();
                canvas.clipRect(photoViewer.f8.getX(), photoViewer.f8.getY(), photoViewer.f8.getX() + photoViewer.f8.getMeasuredWidth(), photoViewer.f8.getBottom());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            try {
                if (view != photoViewer.C2 && view != photoViewer.A4) {
                    if (super.drawChild(canvas, view, j)) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Throwable unused) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int getBottomPadding() {
        return this.i0.T0.getHeight();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new pz(this, (byte) 17));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        t30 t30Var;
        Canvas canvas2;
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.i0;
        photoViewer.a1(canvas);
        if (pm.m != 0 && (t30Var = photoViewer.J) != null) {
            Paint paint = this.e0;
            paint.setAlpha((int) (t30Var.getAlpha() * 255.0f * 0.498f));
            if (getPaddingRight() > 0) {
                canvas2 = canvas;
                canvas2.drawRect(getMeasuredWidth() - getPaddingRight(), 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
            } else {
                canvas2 = canvas;
            }
            if (getPaddingLeft() > 0) {
                canvas2.drawRect(0.0f, 0.0f, getPaddingLeft(), getMeasuredHeight(), paint);
            }
            if (getPaddingBottom() > 0) {
                float alpha = (1.0f - photoViewer.J.getAlpha()) * pm.O(24.0f);
                canvas2.drawRect(0.0f, (getMeasuredHeight() - getPaddingBottom()) + alpha, getMeasuredWidth(), getMeasuredHeight() + alpha, paint);
            }
        }
    }

    @Override
    public final void onLayout(boolean r22, int r23, int r24, int r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gi8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int p;
        int n;
        View view;
        int i7;
        gi8 gi8Var = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (gi8Var.getLayoutParams().height > 0) {
            size2 = gi8Var.getLayoutParams().height;
        }
        int i8 = size2;
        gi8Var.setMeasuredDimension(size, i8);
        PhotoViewer photoViewer = gi8Var.i0;
        boolean z = true;
        if (!photoViewer.v1) {
            gi8Var.f0 = true;
            if (photoViewer.m2) {
                Point point = pm.q;
                if (point.x > point.y) {
                    i7 = 5;
                } else {
                    i7 = 10;
                }
                photoViewer.U1.getCurrentView().setMaxLines(i7);
                photoViewer.U1.getNextView().setMaxLines(i7);
            } else {
                photoViewer.U1.getCurrentView().setMaxLines(Integer.MAX_VALUE);
                photoViewer.U1.getNextView().setMaxLines(Integer.MAX_VALUE);
            }
            gi8Var.f0 = false;
        }
        if (photoViewer.m0.getVisibility() != 8) {
            i3 = pm.M(48.0f);
        } else {
            i3 = 0;
        }
        kh5 kh5Var = photoViewer.p1;
        if (kh5Var != null && kh5Var.getVisibility() != 8) {
            ((ViewGroup.MarginLayoutParams) photoViewer.p1.getLayoutParams()).bottomMargin = i3;
            i4 = i;
            gi8Var.measureChildWithMargins(photoViewer.p1, i4, 0, i2, 0);
            int measuredHeight = photoViewer.p1.getMeasuredHeight();
            gi8Var.f0 = true;
            if (!pm.S1() && i8 < size) {
                if (photoViewer.p1.getVisibility() != 4) {
                    photoViewer.p1.setVisibility(4);
                }
            } else if (photoViewer.p1.getVisibility() != 0) {
                photoViewer.p1.setVisibility(0);
            }
            gi8Var.f0 = false;
            i5 = measuredHeight;
        } else {
            i4 = i;
            i5 = 0;
        }
        qi8 qi8Var = photoViewer.l3;
        if (qi8Var != null) {
            qi8Var.e = size;
            qi8Var.f = i8;
        }
        int paddingLeft = size - (gi8Var.getPaddingLeft() + gi8Var.getPaddingRight());
        int paddingBottom = i8 - gi8Var.getPaddingBottom();
        int childCount = gi8Var.getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = gi8Var.getChildAt(i9);
            if (childAt.getVisibility() != 8 && childAt != photoViewer.p1) {
                kh8 kh8Var = photoViewer.C2;
                if (childAt == kh8Var) {
                    childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(gi8Var.getMeasuredHeight(), 1073741824));
                } else if (childAt == photoViewer.A4) {
                    if (kh8Var != null && kh8Var.getVisibility() == 0) {
                        if (photoViewer.H2) {
                            view = photoViewer.G2;
                        } else {
                            view = photoViewer.F2;
                        }
                        p = view.getMeasuredWidth();
                        n = view.getMeasuredHeight();
                    } else {
                        p = photoViewer.E4.p();
                        n = photoViewer.E4.n();
                    }
                    if (p == 0 || n == 0) {
                        p = paddingLeft;
                        n = paddingBottom;
                    }
                    photoViewer.A4.measure(View.MeasureSpec.makeMeasureSpec(p, 1073741824), View.MeasureSpec.makeMeasureSpec(n, 1073741824));
                } else if (!photoViewer.Y1.f.n(childAt) && !photoViewer.Z1.f.n(childAt)) {
                    if (childAt == photoViewer.X1) {
                        if (photoViewer.q2) {
                            if (gi8Var.g0) {
                                i6 = i3 + i5;
                                int currentActionBarHeight = (paddingBottom - (a.getCurrentActionBarHeight() + pm.m)) - i6;
                                ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i6;
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight, 1073741824));
                            }
                            i6 = i3;
                            int currentActionBarHeight2 = (paddingBottom - (a.getCurrentActionBarHeight() + pm.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight2, 1073741824));
                        } else if (photoViewer.p1.c() && (pm.S1() || paddingBottom > paddingLeft)) {
                            i6 = i3 + i5;
                            gi8Var.g0 = z;
                            int currentActionBarHeight22 = (paddingBottom - (a.getCurrentActionBarHeight() + pm.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight22, 1073741824));
                        } else {
                            gi8Var.g0 = false;
                            i6 = i3;
                            int currentActionBarHeight222 = (paddingBottom - (a.getCurrentActionBarHeight() + pm.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight222, 1073741824));
                        }
                    } else if (childAt != photoViewer.c2 && childAt != photoViewer.U0) {
                        if (childAt == photoViewer.Z1.Q) {
                            childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + pm.m), 1073741824));
                        } else {
                            gi8Var.measureChildWithMargins(childAt, i4, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + pm.m), 1073741824));
                    }
                } else if (photoViewer.s) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
                } else if (pm.E) {
                    if (pm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(320.0f), paddingBottom - pm.m), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom - pm.m, 1073741824));
                    }
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height + pm.n, 1073741824));
                }
            }
            i9++;
            z = true;
            gi8Var = this;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.f0) {
            return;
        }
        super.requestLayout();
    }
}
