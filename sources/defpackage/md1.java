package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class md1 extends ViewGroup {
    Path a;
    public final pd1 b;

    public md1(pd1 pd1Var, Context context) {
        super(context);
        this.b = pd1Var;
        this.a = new Path();
    }

    public static RectF a(int i, int i2, int i3) {
        RectF rectF = cn.P;
        rectF.set(i - i3, i2 - i3, i + i3, i2 + i3);
        return rectF;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        pd1 pd1Var = this.b;
        Paint paint = pd1Var.r;
        Paint paint2 = pd1Var.n;
        if (pd1Var.m0() && view == pd1Var.d) {
            float min = Math.min(1.0f, Math.max(0.0f, ((float) (SystemClock.elapsedRealtime() - pd1Var.Q)) / 75.0f));
            if (min < 1.0f) {
                pd1Var.fragmentView.invalidate();
            }
            RectF rectF = pd1Var.O;
            RectF rectF2 = pd1Var.P;
            RectF rectF3 = cn.P;
            cn.Z1(min, rectF, rectF2, rectF3);
            if (pd1Var.g0 < 1.0f) {
                if (pd1Var.h0 == null) {
                    pd1Var.t0();
                }
                cn.Z1(pd1Var.g0, pd1Var.h0, rectF3, rectF3);
            }
            int width = (int) (rectF3.width() * view.getWidth());
            int height = (int) (rectF3.height() * view.getHeight());
            int centerX = (int) (rectF3.centerX() * view.getWidth());
            float centerY = rectF3.centerY();
            float f = pd1Var.J;
            float f2 = (f * 0.5f) + 0.5f;
            int i = (int) (width * f2);
            int i2 = (int) (f2 * height);
            int i3 = centerX - (i / 2);
            int height2 = ((int) (centerY * view.getHeight())) - (i2 / 2);
            paint2.setAlpha((int) ((1.0f - (Math.min(1.0f, f) * (1.0f - pd1Var.y))) * 255.0f));
            float f3 = height2;
            canvas.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), f3, paint2);
            int i4 = height2 + i2;
            float f4 = i4;
            canvas.drawRect(0.0f, f4, view.getMeasuredWidth(), view.getMeasuredHeight(), paint2);
            float f5 = i3;
            canvas.drawRect(0.0f, f3, f5, f4, paint2);
            int i5 = i3 + i;
            float f6 = i5;
            canvas.drawRect(f6, f3, view.getMeasuredWidth(), f4, paint2);
            paint2.setAlpha((int) (Math.max(0.0f, 1.0f - pd1Var.J) * 255.0f));
            canvas.drawRect(f5, f3, f6, f4, paint2);
            int Y1 = cn.Y1(Math.min(1.0f, pd1Var.J * 20.0f), 0, cn.M(4.0f));
            int i6 = Y1 / 2;
            int Y12 = cn.Y1(Math.min(1.2f, (float) Math.pow(pd1Var.J, 1.7999999523162842d)), Math.min(i, i2), cn.M(20.0f));
            paint.setAlpha((int) (Math.min(1.0f, pd1Var.J) * 255.0f));
            this.a.reset();
            int i7 = height2 + Y12;
            this.a.arcTo(a(i3, i7, i6), 0.0f, 180.0f);
            float f7 = Y1 * 1.5f;
            int i8 = (int) (f5 + f7);
            int i9 = (int) (f3 + f7);
            int i10 = Y1 << 1;
            this.a.arcTo(a(i8, i9, i10), 180.0f, 90.0f);
            int i11 = i3 + Y12;
            this.a.arcTo(a(i11, height2, i6), 270.0f, 180.0f);
            this.a.lineTo(i3 + i6, height2 + i6);
            this.a.arcTo(a(i8, i9, Y1), 270.0f, -90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            this.a.arcTo(a(i5, i7, i6), 180.0f, -180.0f);
            int i12 = (int) (f6 - f7);
            this.a.arcTo(a(i12, i9, i10), 0.0f, -90.0f);
            int i13 = i5 - Y12;
            this.a.arcTo(a(i13, height2, i6), 270.0f, -180.0f);
            this.a.arcTo(a(i12, i9, Y1), 270.0f, 90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            int i14 = i4 - Y12;
            this.a.arcTo(a(i3, i14, i6), 0.0f, -180.0f);
            int i15 = (int) (f4 - f7);
            this.a.arcTo(a(i8, i15, i10), 180.0f, -90.0f);
            this.a.arcTo(a(i11, i4, i6), 90.0f, -180.0f);
            this.a.arcTo(a(i8, i15, Y1), 90.0f, 90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            this.a.arcTo(a(i5, i14, i6), 180.0f, 180.0f);
            this.a.arcTo(a(i12, i15, i10), 0.0f, 90.0f);
            this.a.arcTo(a(i13, i4, i6), 90.0f, 180.0f);
            this.a.arcTo(a(i12, i15, Y1), 90.0f, -90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            return drawChild;
        }
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        int measuredHeight;
        int M;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        pd1 pd1Var = this.b;
        byte b = pd1Var.b0;
        if (b != 0) {
            aVar = ((e) pd1Var).actionBar;
            aVar2 = ((e) pd1Var).actionBar;
            int measuredWidth = aVar2.getMeasuredWidth();
            aVar3 = ((e) pd1Var).actionBar;
            aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
            CameraView cameraView = pd1Var.d;
            if (cameraView != null) {
                cameraView.layout(0, 0, cameraView.getMeasuredWidth(), pd1Var.d.getMeasuredHeight());
            }
            int min = (int) (Math.min(i5, i6) / 1.5f);
            nd1 nd1Var = pd1Var.b;
            if (b == 1) {
                measuredHeight = ((i6 - min) / 2) - nd1Var.getMeasuredHeight();
                M = cn.M(30.0f);
            } else {
                measuredHeight = ((i6 - min) / 2) - nd1Var.getMeasuredHeight();
                M = cn.M(64.0f);
            }
            int i7 = measuredHeight - M;
            pd1Var.b.layout(cn.M(36.0f), i7, pd1Var.b.getMeasuredWidth() + cn.M(36.0f), pd1Var.b.getMeasuredHeight() + i7);
            if (b == 3) {
                int w = dg9.w(8.0f, pd1Var.b.getMeasuredHeight(), i7);
                pd1Var.c.layout(cn.M(36.0f), w, pd1Var.c.getMeasuredWidth() + cn.M(36.0f), pd1Var.c.getMeasuredHeight() + w);
            }
            pd1Var.h.layout(0, getMeasuredHeight() - pd1Var.h.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            int measuredWidth2 = (i5 / 2) - (pd1Var.w.getMeasuredWidth() / 2);
            int M2 = cn.M(80.0f) + j19.h(i6, min, 2, min);
            ImageView imageView = pd1Var.w;
            imageView.layout(measuredWidth2, M2, imageView.getMeasuredWidth() + measuredWidth2, pd1Var.w.getMeasuredHeight() + M2);
        } else {
            CameraView cameraView2 = pd1Var.d;
            if (cameraView2 != null) {
                cameraView2.layout(0, 0, cameraView2.getMeasuredWidth(), pd1Var.d.getMeasuredHeight());
            }
            pd1Var.h.setTextSize(0, i6 / 22);
            pd1Var.h.setPadding(0, 0, 0, i6 / 15);
            int i8 = (int) (i6 * 0.65f);
            pd1Var.b.layout(cn.M(36.0f), i8, pd1Var.b.getMeasuredWidth() + cn.M(36.0f), pd1Var.b.getMeasuredHeight() + i8);
        }
        if (b != 3) {
            int i9 = (int) (i6 * 0.74f);
            int i10 = (int) (i5 * 0.05f);
            TextView textView = pd1Var.c;
            textView.layout(i10, i9, textView.getMeasuredWidth() + i10, pd1Var.c.getMeasuredHeight() + i9);
        }
        pd1Var.t0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        pd1 pd1Var = this.b;
        aVar = ((e) pd1Var).actionBar;
        aVar.measure(i, i2);
        byte b = pd1Var.b0;
        CameraView cameraView = pd1Var.d;
        if (b == 0) {
            if (cameraView != null) {
                cameraView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size * 0.704f), 1073741824));
            }
        } else {
            if (cameraView != null) {
                cameraView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            }
            pd1Var.h.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
            pd1Var.w.measure(View.MeasureSpec.makeMeasureSpec(cn.M(60.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(60.0f), 1073741824));
        }
        pd1Var.b.measure(j19.g(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        TextView textView = pd1Var.c;
        if (b == 3) {
            textView.measure(j19.g(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        } else {
            textView.measure(View.MeasureSpec.makeMeasureSpec((int) (size * 0.9f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        }
        setMeasuredDimension(size, size2);
    }
}
