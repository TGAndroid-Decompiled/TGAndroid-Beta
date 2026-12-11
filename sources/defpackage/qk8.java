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
public final class qk8 extends cva {
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public ArrayList d0;
    public final PhotoViewer e0;

    public qk8(PhotoViewer photoViewer, Activity activity, Activity activity2) {
        super(activity, activity2);
        this.e0 = photoViewer;
        Paint paint = new Paint();
        this.a0 = paint;
        setWillNotDraw(false);
        paint.setColor(855638016);
        setLayerType(2, null);
    }

    @Override
    public final void K() {
        float f;
        super.K();
        PhotoViewer photoViewer = this.e0;
        if (photoViewer.s1) {
            xi8 xi8Var = photoViewer.X0[0];
            if (getKeyboardHeight() <= am.M(20.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            xi8Var.e(2, f, true);
        }
    }

    public final void R() {
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.d0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d0 = arrayList;
            }
            arrayList.clear();
            PhotoViewer photoViewer = this.e0;
            if (photoViewer.t4 == 1 || photoViewer.n6 == 1) {
                int measuredHeight = getMeasuredHeight();
                int measuredWidth = getMeasuredWidth();
                this.d0.add(new Rect(0, zr8.E(200.0f, measuredHeight, 2), am.M(100.0f), (am.M(200.0f) + measuredHeight) / 2));
                this.d0.add(new Rect(measuredWidth - am.M(100.0f), zr8.E(200.0f, measuredHeight, 2), measuredWidth, (am.M(200.0f) + measuredHeight) / 2));
            }
            setSystemGestureExclusionRects(this.d0);
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        PhotoViewer photoViewer = this.e0;
        photoViewer.R.m(photoViewer.h0.getContext()).draw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        PhotoViewer photoViewer = this.e0;
        wub m = photoViewer.R.m(getContext());
        xub xubVar = m.r;
        if (motionEvent.getAction() == 0) {
            m.h = motionEvent.getX();
            m.n = motionEvent.getY();
            xubVar.e = xubVar.w();
        } else if (xubVar.e && Math.abs(motionEvent.getX() - m.h) < am.e && Math.abs(motionEvent.getY() - m.n) < am.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1)) {
            motionEvent.getX();
            motionEvent.getY();
            if (!xubVar.i && xubVar.e) {
                xubVar.e(false);
            }
        }
        if (photoViewer.R.w()) {
            photoViewer.R.m(getContext()).onTouchEvent(motionEvent);
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        PhotoViewer photoViewer = this.e0;
        ck8 ck8Var = photoViewer.g0;
        if (ck8Var != null && ck8Var.y) {
            int measuredHeight = ((int) ((photoViewer.Z5 - 1.0f) * ck8Var.getWebView().getMeasuredHeight())) / 2;
            zmc zmcVar = photoViewer.A1;
            if (zmcVar != null && zmcVar.j) {
                zmcVar.setBounds(photoViewer.g0.getLeft(), (photoViewer.g0.getWebView().getTop() - measuredHeight) + ((int) (photoViewer.X5 / photoViewer.Z5)), photoViewer.g0.getRight(), photoViewer.g0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.X5 / photoViewer.Z5)));
                photoViewer.A1.draw(canvas);
            }
            t6a t6aVar = photoViewer.B1;
            if (t6aVar != null && t6aVar.a()) {
                photoViewer.B1.setBounds(photoViewer.g0.getLeft(), (int) ((photoViewer.G.getAlpha() * am.M(90.0f)) + am.m), photoViewer.g0.getRight(), photoViewer.g0.getWebView().getBottom() + measuredHeight + ((int) (photoViewer.X5 / photoViewer.Z5)));
                photoViewer.B1.draw(canvas);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        PhotoViewer photoViewer = this.e0;
        if (view != photoViewer.R.m(photoViewer.h0.getContext()) && view != photoViewer.r5 && view != photoViewer.y4 && view != photoViewer.z4 && view != photoViewer.Y0) {
            FrameLayout frameLayout = photoViewer.Y7;
            if (view == frameLayout && frameLayout.getTranslationY() > 0.0f && photoViewer.Q0.getTranslationY() == 0.0f) {
                canvas.save();
                canvas.clipRect(photoViewer.Y7.getX(), photoViewer.Y7.getY(), photoViewer.Y7.getX() + photoViewer.Y7.getMeasuredWidth(), photoViewer.Y7.getBottom());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            try {
                if (view != photoViewer.z2 && view != photoViewer.x4) {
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
        return this.e0.Q0.getHeight();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new cz(this, (byte) 16));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        e30 e30Var;
        Canvas canvas2;
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.e0;
        photoViewer.Z0(canvas);
        if (am.m != 0 && (e30Var = photoViewer.G) != null) {
            Paint paint = this.a0;
            paint.setAlpha((int) (e30Var.getAlpha() * 255.0f * 0.498f));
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
                float alpha = (1.0f - photoViewer.G.getAlpha()) * am.O(24.0f);
                canvas2.drawRect(0.0f, (getMeasuredHeight() - getPaddingBottom()) + alpha, getMeasuredWidth(), getMeasuredHeight() + alpha, paint);
            }
        }
    }

    @Override
    public final void onLayout(boolean r22, int r23, int r24, int r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int q;
        int o;
        View view;
        int i7;
        qk8 qk8Var = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (qk8Var.getLayoutParams().height > 0) {
            size2 = qk8Var.getLayoutParams().height;
        }
        int i8 = size2;
        qk8Var.setMeasuredDimension(size, i8);
        PhotoViewer photoViewer = qk8Var.e0;
        boolean z = true;
        if (!photoViewer.s1) {
            qk8Var.b0 = true;
            if (photoViewer.j2) {
                Point point = am.q;
                if (point.x > point.y) {
                    i7 = 5;
                } else {
                    i7 = 10;
                }
                photoViewer.R1.getCurrentView().setMaxLines(i7);
                photoViewer.R1.getNextView().setMaxLines(i7);
            } else {
                photoViewer.R1.getCurrentView().setMaxLines(Integer.MAX_VALUE);
                photoViewer.R1.getNextView().setMaxLines(Integer.MAX_VALUE);
            }
            qk8Var.b0 = false;
        }
        if (photoViewer.j0.getVisibility() != 8) {
            i3 = am.M(48.0f);
        } else {
            i3 = 0;
        }
        ij5 ij5Var = photoViewer.m1;
        if (ij5Var != null && ij5Var.getVisibility() != 8) {
            ((ViewGroup.MarginLayoutParams) photoViewer.m1.getLayoutParams()).bottomMargin = i3;
            i4 = i;
            qk8Var.measureChildWithMargins(photoViewer.m1, i4, 0, i2, 0);
            int measuredHeight = photoViewer.m1.getMeasuredHeight();
            qk8Var.b0 = true;
            if (!am.R1() && i8 < size) {
                if (photoViewer.m1.getVisibility() != 4) {
                    photoViewer.m1.setVisibility(4);
                }
            } else if (photoViewer.m1.getVisibility() != 0) {
                photoViewer.m1.setVisibility(0);
            }
            qk8Var.b0 = false;
            i5 = measuredHeight;
        } else {
            i4 = i;
            i5 = 0;
        }
        al8 al8Var = photoViewer.i3;
        if (al8Var != null) {
            al8Var.e = size;
            al8Var.f = i8;
        }
        int paddingLeft = size - (qk8Var.getPaddingLeft() + qk8Var.getPaddingRight());
        int paddingBottom = i8 - qk8Var.getPaddingBottom();
        int childCount = qk8Var.getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = qk8Var.getChildAt(i9);
            if (childAt.getVisibility() != 8 && childAt != photoViewer.m1) {
                rj8 rj8Var = photoViewer.z2;
                if (childAt == rj8Var) {
                    childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(qk8Var.getMeasuredHeight(), 1073741824));
                } else if (childAt == photoViewer.x4) {
                    if (rj8Var != null && rj8Var.getVisibility() == 0) {
                        if (photoViewer.E2) {
                            view = photoViewer.D2;
                        } else {
                            view = photoViewer.C2;
                        }
                        q = view.getMeasuredWidth();
                        o = view.getMeasuredHeight();
                    } else {
                        q = photoViewer.B4.q();
                        o = photoViewer.B4.o();
                    }
                    if (q == 0 || o == 0) {
                        q = paddingLeft;
                        o = paddingBottom;
                    }
                    photoViewer.x4.measure(View.MeasureSpec.makeMeasureSpec(q, 1073741824), View.MeasureSpec.makeMeasureSpec(o, 1073741824));
                } else if (!photoViewer.V1.f.n(childAt) && !photoViewer.W1.f.n(childAt)) {
                    if (childAt == photoViewer.U1) {
                        if (photoViewer.n2) {
                            if (qk8Var.c0) {
                                i6 = i3 + i5;
                                int currentActionBarHeight = (paddingBottom - (a.getCurrentActionBarHeight() + am.m)) - i6;
                                ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i6;
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight, 1073741824));
                            }
                            i6 = i3;
                            int currentActionBarHeight2 = (paddingBottom - (a.getCurrentActionBarHeight() + am.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight2, 1073741824));
                        } else if (photoViewer.m1.c() && (am.R1() || paddingBottom > paddingLeft)) {
                            i6 = i3 + i5;
                            qk8Var.c0 = z;
                            int currentActionBarHeight22 = (paddingBottom - (a.getCurrentActionBarHeight() + am.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight22, 1073741824));
                        } else {
                            qk8Var.c0 = false;
                            i6 = i3;
                            int currentActionBarHeight222 = (paddingBottom - (a.getCurrentActionBarHeight() + am.m)) - i6;
                            ((ViewGroup.MarginLayoutParams) photoViewer.U1.getLayoutParams()).bottomMargin = i6;
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(currentActionBarHeight222, 1073741824));
                        }
                    } else if (childAt != photoViewer.Z1 && childAt != photoViewer.R0) {
                        if (childAt == photoViewer.W1.N) {
                            childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + am.m), 1073741824));
                        } else {
                            qk8Var.measureChildWithMargins(childAt, i4, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(i4, View.MeasureSpec.makeMeasureSpec(paddingBottom - (a.getCurrentActionBarHeight() + am.m), 1073741824));
                    }
                } else if (photoViewer.s) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
                } else if (am.E) {
                    if (am.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(am.M(320.0f), paddingBottom - am.m), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom - am.m, 1073741824));
                    }
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height + am.n, 1073741824));
                }
            }
            i9++;
            z = true;
            qk8Var = this;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.b0) {
            return;
        }
        super.requestLayout();
    }
}
