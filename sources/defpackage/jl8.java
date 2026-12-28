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
public final class jl8 extends ava {
    public final Paint e0;
    public boolean f0;
    public boolean g0;
    public ArrayList h0;
    public final PhotoViewer i0;

    public jl8(PhotoViewer photoViewer, Activity activity, Activity activity2) {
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
            uj8 uj8Var = photoViewer.a1[0];
            if (getKeyboardHeight() <= nm.M(20.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            uj8Var.e(2, f, true);
        }
    }

    public final void Q() {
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
                this.h0.add(new Rect(0, vs8.E(200.0f, measuredHeight, 2), nm.M(100.0f), (nm.M(200.0f) + measuredHeight) / 2));
                this.h0.add(new Rect(measuredWidth - nm.M(100.0f), vs8.E(200.0f, measuredHeight, 2), measuredWidth, (nm.M(200.0f) + measuredHeight) / 2));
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
        nhe m = photoViewer.U.m(getContext());
        ohe oheVar = m.r;
        if (motionEvent.getAction() == 0) {
            m.h = motionEvent.getX();
            m.n = motionEvent.getY();
            oheVar.e = oheVar.w();
        } else if (oheVar.e && Math.abs(motionEvent.getX() - m.h) < nm.e && Math.abs(motionEvent.getY() - m.n) < nm.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1)) {
            motionEvent.getX();
            motionEvent.getY();
            if (!oheVar.i && oheVar.e) {
                oheVar.e(false);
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
        xk8 xk8Var = photoViewer.j0;
        if (xk8Var != null && xk8Var.y) {
            int measuredHeight = ((int) ((photoViewer.c6 - 1.0f) * xk8Var.getWebView().getMeasuredHeight())) / 2;
            jaf jafVar = photoViewer.D1;
            if (jafVar != null && jafVar.j) {
                jafVar.setBounds(photoViewer.j0.getLeft(), (photoViewer.j0.getWebView().getTop() - measuredHeight) + ((int) (photoViewer.a6 / photoViewer.c6)), photoViewer.j0.getRight(), photoViewer.j0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.a6 / photoViewer.c6)));
                photoViewer.D1.draw(canvas);
            }
            j7a j7aVar = photoViewer.E1;
            if (j7aVar != null && j7aVar.a()) {
                photoViewer.E1.setBounds(photoViewer.j0.getLeft(), (int) ((photoViewer.J.getAlpha() * nm.M(90.0f)) + nm.m), photoViewer.j0.getRight(), photoViewer.j0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.a6 / photoViewer.c6)));
                photoViewer.E1.draw(canvas);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        PhotoViewer photoViewer = this.i0;
        if (view != photoViewer.U.m(photoViewer.k0.getContext()) && view != photoViewer.u5 && view != photoViewer.B4 && view != photoViewer.C4 && view != photoViewer.b1) {
            FrameLayout frameLayout = photoViewer.b8;
            if (view == frameLayout && frameLayout.getTranslationY() > 0.0f && photoViewer.T0.getTranslationY() == 0.0f) {
                canvas.save();
                canvas.clipRect(photoViewer.b8.getX(), photoViewer.b8.getY(), photoViewer.b8.getX() + photoViewer.b8.getMeasuredWidth(), photoViewer.b8.getBottom());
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
        setTag(2131296353, new tz(this, (byte) 17));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        y30 y30Var;
        Canvas canvas2;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.i0;
        photoViewer.a1(canvas);
        if (nm.m != 0 && (y30Var = photoViewer.J) != null) {
            Paint paint = this.e0;
            paint.setAlpha((int) (y30Var.getAlpha() * 255.0f * 0.498f));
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
                float alpha = (1.0f - photoViewer.J.getAlpha()) * nm.O(24.0f);
                canvas2.drawRect(0.0f, (getMeasuredHeight() - getPaddingBottom()) + alpha, getMeasuredWidth(), getMeasuredHeight() + alpha, paint);
            }
        }
    }

    @Override
    public final void onLayout(boolean r22, int r23, int r24, int r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl8.onLayout(boolean, int, int, int, int):void");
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
        jl8 jl8Var = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (jl8Var.getLayoutParams().height > 0) {
            size2 = jl8Var.getLayoutParams().height;
        }
        int i8 = size2;
        jl8Var.setMeasuredDimension(size, i8);
        PhotoViewer photoViewer = jl8Var.i0;
        boolean z = true;
        if (!photoViewer.v1) {
            jl8Var.f0 = true;
            if (photoViewer.m2) {
                Point point = nm.q;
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
            jl8Var.f0 = false;
        }
        if (photoViewer.m0.getVisibility() != 8) {
            i3 = nm.M(48.0f);
        } else {
            i3 = 0;
        }
        kk5 kk5Var = photoViewer.p1;
        if (kk5Var != null && kk5Var.getVisibility() != 8) {
            ((ViewGroup.MarginLayoutParams) photoViewer.p1.getLayoutParams()).bottomMargin = i3;
            i4 = i;
            jl8Var.measureChildWithMargins(photoViewer.p1, i4, 0, i2, 0);
            int measuredHeight = photoViewer.p1.getMeasuredHeight();
            jl8Var.f0 = true;
            if (!nm.S1() && i8 < size) {
                if (photoViewer.p1.getVisibility() != 4) {
                    photoViewer.p1.setVisibility(4);
                }
            } else if (photoViewer.p1.getVisibility() != 0) {
                photoViewer.p1.setVisibility(0);
            }
            jl8Var.f0 = false;
            i5 = measuredHeight;
        } else {
            i4 = i;
            i5 = 0;
        }
        tl8 tl8Var = photoViewer.l3;
        if (tl8Var != null) {
            tl8Var.e = size;
            tl8Var.f = i8;
        }
        int paddingLeft = size - (jl8Var.getPaddingLeft() + jl8Var.getPaddingRight());
        int paddingBottom = i8 - jl8Var.getPaddingBottom();
        int childCount = jl8Var.getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = jl8Var.getChildAt(i9);
            if (childAt.getVisibility() != 8 && childAt != photoViewer.p1) {
                nk8 nk8Var = photoViewer.C2;
                if (childAt == nk8Var) {
                    childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(jl8Var.getMeasuredHeight(), 1073741824));
                } else if (childAt == photoViewer.A4) {
                    if (nk8Var != null && nk8Var.getVisibility() == 0) {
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
                            if (jl8Var.g0) {
                                i6 = i3 + i5;
                                int currentActionBarHeight = (paddingBottom - (a.getCurrentActionBarHeight() + nm.m)) - i6;
                                ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i6;
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight, 1073741824));
                            }
                            i6 = i3;
                            int currentActionBarHeight2 = (paddingBottom - (a.getCurrentActionBarHeight() + nm.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight2, 1073741824));
                        } else if (photoViewer.p1.c() && (nm.S1() || paddingBottom > paddingLeft)) {
                            i6 = i3 + i5;
                            jl8Var.g0 = z;
                            int currentActionBarHeight22 = (paddingBottom - (a.getCurrentActionBarHeight() + nm.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight22, 1073741824));
                        } else {
                            jl8Var.g0 = false;
                            i6 = i3;
                            int currentActionBarHeight222 = (paddingBottom - (a.getCurrentActionBarHeight() + nm.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.X1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight222, 1073741824));
                        }
                    } else if (childAt != photoViewer.c2 && childAt != photoViewer.U0) {
                        if (childAt == photoViewer.Z1.Q) {
                            childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + nm.m), 1073741824));
                        } else {
                            jl8Var.measureChildWithMargins(childAt, i4, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + nm.m), 1073741824));
                    }
                } else if (photoViewer.s) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
                } else if (nm.E) {
                    if (nm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(320.0f), paddingBottom - nm.m), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom - nm.m, 1073741824));
                    }
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height + nm.n, 1073741824));
                }
            }
            i9++;
            z = true;
            jl8Var = this;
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
