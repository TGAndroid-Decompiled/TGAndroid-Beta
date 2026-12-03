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
public final class jb1 extends ViewGroup {
    Path a;
    public final mb1 b;

    public jb1(mb1 mb1Var, Context context) {
        super(context);
        this.b = mb1Var;
        this.a = new Path();
    }

    public static RectF a(int i, int i2, int i3) {
        RectF rectF = pl.P;
        rectF.set(i - i3, i2 - i3, i + i3, i2 + i3);
        return rectF;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        mb1 mb1Var = this.b;
        Paint paint = mb1Var.r;
        Paint paint2 = mb1Var.n;
        if (mb1Var.f0() && view == mb1Var.d) {
            float min = Math.min(1.0f, Math.max(0.0f, ((float) (SystemClock.elapsedRealtime() - mb1Var.N)) / 75.0f));
            if (min < 1.0f) {
                mb1Var.fragmentView.invalidate();
            }
            RectF rectF = mb1Var.L;
            RectF rectF2 = mb1Var.M;
            RectF rectF3 = pl.P;
            pl.X1(min, rectF, rectF2, rectF3);
            if (mb1Var.d0 < 1.0f) {
                if (mb1Var.e0 == null) {
                    mb1Var.m0();
                }
                pl.X1(mb1Var.d0, mb1Var.e0, rectF3, rectF3);
            }
            int width = (int) (rectF3.width() * view.getWidth());
            int height = (int) (rectF3.height() * view.getHeight());
            int centerX = (int) (rectF3.centerX() * view.getWidth());
            float centerY = rectF3.centerY();
            float f = mb1Var.G;
            float f2 = (f * 0.5f) + 0.5f;
            int i = (int) (width * f2);
            int i2 = (int) (f2 * height);
            int i3 = centerX - (i / 2);
            int height2 = ((int) (centerY * view.getHeight())) - (i2 / 2);
            paint2.setAlpha((int) ((1.0f - (Math.min(1.0f, f) * (1.0f - mb1Var.y))) * 255.0f));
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
            paint2.setAlpha((int) (Math.max(0.0f, 1.0f - mb1Var.G) * 255.0f));
            canvas.drawRect(f5, f3, f6, f4, paint2);
            int W1 = pl.W1(Math.min(1.0f, mb1Var.G * 20.0f), 0, pl.M(4.0f));
            int i6 = W1 / 2;
            int W12 = pl.W1(Math.min(1.2f, (float) Math.pow(mb1Var.G, 1.7999999523162842d)), Math.min(i, i2), pl.M(20.0f));
            paint.setAlpha((int) (Math.min(1.0f, mb1Var.G) * 255.0f));
            this.a.reset();
            int i7 = height2 + W12;
            this.a.arcTo(a(i3, i7, i6), 0.0f, 180.0f);
            float f7 = W1 * 1.5f;
            int i8 = (int) (f5 + f7);
            int i9 = (int) (f3 + f7);
            int i10 = W1 << 1;
            this.a.arcTo(a(i8, i9, i10), 180.0f, 90.0f);
            int i11 = i3 + W12;
            this.a.arcTo(a(i11, height2, i6), 270.0f, 180.0f);
            this.a.lineTo(i3 + i6, height2 + i6);
            this.a.arcTo(a(i8, i9, W1), 270.0f, -90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            this.a.arcTo(a(i5, i7, i6), 180.0f, -180.0f);
            int i12 = (int) (f6 - f7);
            this.a.arcTo(a(i12, i9, i10), 0.0f, -90.0f);
            int i13 = i5 - W12;
            this.a.arcTo(a(i13, height2, i6), 270.0f, -180.0f);
            this.a.arcTo(a(i12, i9, W1), 270.0f, 90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            int i14 = i4 - W12;
            this.a.arcTo(a(i3, i14, i6), 0.0f, -180.0f);
            int i15 = (int) (f4 - f7);
            this.a.arcTo(a(i8, i15, i10), 180.0f, -90.0f);
            this.a.arcTo(a(i11, i4, i6), 90.0f, -180.0f);
            this.a.arcTo(a(i8, i15, W1), 90.0f, 90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            this.a.arcTo(a(i5, i14, i6), 180.0f, 180.0f);
            this.a.arcTo(a(i12, i15, i10), 0.0f, 90.0f);
            this.a.arcTo(a(i13, i4, i6), 90.0f, 180.0f);
            this.a.arcTo(a(i12, i15, W1), 90.0f, -90.0f);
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
        mb1 mb1Var = this.b;
        byte b = mb1Var.Y;
        if (b != 0) {
            aVar = ((e) mb1Var).actionBar;
            aVar2 = ((e) mb1Var).actionBar;
            int measuredWidth = aVar2.getMeasuredWidth();
            aVar3 = ((e) mb1Var).actionBar;
            aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
            CameraView cameraView = mb1Var.d;
            if (cameraView != null) {
                cameraView.layout(0, 0, cameraView.getMeasuredWidth(), mb1Var.d.getMeasuredHeight());
            }
            int min = (int) (Math.min(i5, i6) / 1.5f);
            kb1 kb1Var = mb1Var.b;
            if (b == 1) {
                measuredHeight = ((i6 - min) / 2) - kb1Var.getMeasuredHeight();
                M = pl.M(30.0f);
            } else {
                measuredHeight = ((i6 - min) / 2) - kb1Var.getMeasuredHeight();
                M = pl.M(64.0f);
            }
            int i7 = measuredHeight - M;
            mb1Var.b.layout(pl.M(36.0f), i7, mb1Var.b.getMeasuredWidth() + pl.M(36.0f), mb1Var.b.getMeasuredHeight() + i7);
            if (b == 3) {
                int v = ep9.v(8.0f, mb1Var.b.getMeasuredHeight(), i7);
                mb1Var.c.layout(pl.M(36.0f), v, mb1Var.c.getMeasuredWidth() + pl.M(36.0f), mb1Var.c.getMeasuredHeight() + v);
            }
            mb1Var.h.layout(0, getMeasuredHeight() - mb1Var.h.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            int measuredWidth2 = (i5 / 2) - (mb1Var.w.getMeasuredWidth() / 2);
            int M2 = pl.M(80.0f) + op8.g(i6, min, 2, min);
            ImageView imageView = mb1Var.w;
            imageView.layout(measuredWidth2, M2, imageView.getMeasuredWidth() + measuredWidth2, mb1Var.w.getMeasuredHeight() + M2);
        } else {
            CameraView cameraView2 = mb1Var.d;
            if (cameraView2 != null) {
                cameraView2.layout(0, 0, cameraView2.getMeasuredWidth(), mb1Var.d.getMeasuredHeight());
            }
            mb1Var.h.setTextSize(0, i6 / 22);
            mb1Var.h.setPadding(0, 0, 0, i6 / 15);
            int i8 = (int) (i6 * 0.65f);
            mb1Var.b.layout(pl.M(36.0f), i8, mb1Var.b.getMeasuredWidth() + pl.M(36.0f), mb1Var.b.getMeasuredHeight() + i8);
        }
        if (b != 3) {
            int i9 = (int) (i6 * 0.74f);
            int i10 = (int) (i5 * 0.05f);
            TextView textView = mb1Var.c;
            textView.layout(i10, i9, textView.getMeasuredWidth() + i10, mb1Var.c.getMeasuredHeight() + i9);
        }
        mb1Var.m0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        mb1 mb1Var = this.b;
        aVar = ((e) mb1Var).actionBar;
        aVar.measure(i, i2);
        byte b = mb1Var.Y;
        CameraView cameraView = mb1Var.d;
        if (b == 0) {
            if (cameraView != null) {
                cameraView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size * 0.704f), 1073741824));
            }
        } else {
            if (cameraView != null) {
                cameraView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            }
            mb1Var.h.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
            mb1Var.w.measure(View.MeasureSpec.makeMeasureSpec(pl.M(60.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(60.0f), 1073741824));
        }
        mb1Var.b.measure(op8.f(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        TextView textView = mb1Var.c;
        if (b == 3) {
            textView.measure(op8.f(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        } else {
            textView.measure(View.MeasureSpec.makeMeasureSpec((int) (size * 0.9f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        }
        setMeasuredDimension(size, size2);
    }
}
