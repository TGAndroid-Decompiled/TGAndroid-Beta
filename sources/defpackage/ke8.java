package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.Map;
import org.telegram.ui.PhotoViewer;
public final class ke8 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public je8 h;
    public boolean n;
    public final kk7 r;

    public ke8(Context context) {
        super(context);
        this.e = true;
        this.r = new kk7(this, (byte) 5);
    }

    public final void a() {
        this.a = null;
        this.d = null;
        setBackground(null);
        HashMap hashMap = this.b;
        if (hashMap != null) {
            hashMap.clear();
        }
        removeAllViews();
    }

    public final void b(java.util.ArrayList r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke8.b(java.util.ArrayList, boolean, boolean, boolean):void");
    }

    public final void c() {
        this.f = false;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setVisibility(0);
        }
        setBackground(this.d);
    }

    public final void d() {
        je8 je8Var;
        long j;
        boolean z;
        if (this.b != null && (je8Var = this.h) != null) {
            PhotoViewer photoViewer = ((cr8) je8Var).a;
            Drawable[] drawableArr = PhotoViewer.i9;
            m2d m2dVar = photoViewer.J2;
            if (m2dVar != null) {
                j = m2dVar.S();
            } else {
                j = 0;
            }
            for (Map.Entry entry : this.b.entrySet()) {
                l0d l0dVar = (l0d) entry.getValue();
                if (l0dVar.a == 11) {
                    boolean z2 = true;
                    int i = 0;
                    if (!this.f && j >= l0dVar.V && j < l0dVar.W) {
                        z = true;
                    } else {
                        z = false;
                    }
                    View view = (View) entry.getKey();
                    if (view.getVisibility() != 0) {
                        z2 = false;
                    }
                    if (z2 != z) {
                        if (!z) {
                            i = 4;
                        }
                        view.setVisibility(i);
                    }
                    if (z && (view instanceof h14)) {
                        ((h14) view).B(j);
                    }
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.e) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public Bitmap getBitmap() {
        return this.a;
    }

    public Bitmap getThumb() {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float max = Math.max(measuredWidth / cn.M(120.0f), measuredHeight / cn.M(120.0f));
        Bitmap createBitmap = Bitmap.createBitmap((int) (measuredWidth / max), (int) (measuredHeight / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f = 1.0f / max;
        canvas.scale(f, f);
        draw(canvas);
        return createBitmap;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kk7 kk7Var = this.r;
        removeCallbacks(kk7Var);
        if (this.n) {
            postOnAnimation(kk7Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.r);
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int measuredHeight;
        if (this.b != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight2 = getMeasuredHeight();
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                l0d l0dVar = (l0d) this.b.get(childAt);
                if (l0dVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof h14) {
                        if (l0dVar.A) {
                            i5 = ((int) (((l0dVar.f / 2.0f) + l0dVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((l0dVar.g / 2.0f) + l0dVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * l0dVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * l0dVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * l0dVar.c);
                        i6 = (int) (measuredHeight2 * l0dVar.d);
                    }
                    childAt.layout(i5, i6, measuredWidth2 + i5, measuredHeight3 + i6);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.c = true;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.b != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                l0d l0dVar = (l0d) this.b.get(childAt);
                if (l0dVar != null) {
                    if (childAt instanceof h14) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(l0dVar.q, 1073741824), 0);
                        if (l0dVar.A) {
                            f = (l0dVar.f * getMeasuredWidth()) / l0dVar.q;
                        } else {
                            f = l0dVar.v * ((l0dVar.w * measuredWidth) / l0dVar.q);
                        }
                        childAt.setScaleX(f);
                        childAt.setScaleY(f);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * l0dVar.f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * l0dVar.g), 1073741824));
                    }
                }
            }
        }
        this.c = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        BitmapDrawable bitmapDrawable = this.d;
        if (bitmapDrawable != null) {
            bitmapDrawable.setAlpha((int) (255.0f * f));
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null && childAt.getParent() == this) {
                childAt.setAlpha(f);
            }
        }
    }

    public void setBitmap(Bitmap bitmap) {
        this.a = bitmap;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
        this.d = bitmapDrawable;
        setBackground(bitmapDrawable);
    }

    public void setVideoPosition(je8 je8Var) {
        this.h = je8Var;
    }
}
