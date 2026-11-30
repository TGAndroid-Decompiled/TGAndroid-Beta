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
public final class ka1 extends ViewGroup {
    Path a;
    public final na1 b;

    public ka1(na1 na1Var, Context context) {
        super(context);
        this.b = na1Var;
        this.a = new Path();
    }

    public static RectF a(int i, int i2, int i3) {
        RectF rectF = hl.P;
        rectF.set(i - i3, i2 - i3, i + i3, i2 + i3);
        return rectF;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        na1 na1Var = this.b;
        Paint paint = na1Var.r;
        Paint paint2 = na1Var.n;
        if (na1Var.e0() && view == na1Var.d) {
            float min = Math.min(1.0f, Math.max(0.0f, ((float) (SystemClock.elapsedRealtime() - na1Var.N)) / 75.0f));
            if (min < 1.0f) {
                na1Var.fragmentView.invalidate();
            }
            RectF rectF = na1Var.L;
            RectF rectF2 = na1Var.M;
            RectF rectF3 = hl.P;
            hl.W1(min, rectF, rectF2, rectF3);
            if (na1Var.d0 < 1.0f) {
                if (na1Var.e0 == null) {
                    na1Var.l0();
                }
                hl.W1(na1Var.d0, na1Var.e0, rectF3, rectF3);
            }
            int width = (int) (rectF3.width() * view.getWidth());
            int height = (int) (rectF3.height() * view.getHeight());
            int centerX = (int) (rectF3.centerX() * view.getWidth());
            float centerY = rectF3.centerY();
            float f = na1Var.G;
            float f2 = (f * 0.5f) + 0.5f;
            int i = (int) (width * f2);
            int i2 = (int) (f2 * height);
            int i3 = centerX - (i / 2);
            int height2 = ((int) (centerY * view.getHeight())) - (i2 / 2);
            paint2.setAlpha((int) ((1.0f - (Math.min(1.0f, f) * (1.0f - na1Var.y))) * 255.0f));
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
            paint2.setAlpha((int) (Math.max(0.0f, 1.0f - na1Var.G) * 255.0f));
            canvas.drawRect(f5, f3, f6, f4, paint2);
            int V1 = hl.V1(Math.min(1.0f, na1Var.G * 20.0f), 0, hl.M(4.0f));
            int i6 = V1 / 2;
            int V12 = hl.V1(Math.min(1.2f, (float) Math.pow(na1Var.G, 1.7999999523162842d)), Math.min(i, i2), hl.M(20.0f));
            paint.setAlpha((int) (Math.min(1.0f, na1Var.G) * 255.0f));
            this.a.reset();
            int i7 = height2 + V12;
            this.a.arcTo(a(i3, i7, i6), 0.0f, 180.0f);
            float f7 = V1 * 1.5f;
            int i8 = (int) (f5 + f7);
            int i9 = (int) (f3 + f7);
            int i10 = V1 << 1;
            this.a.arcTo(a(i8, i9, i10), 180.0f, 90.0f);
            int i11 = i3 + V12;
            this.a.arcTo(a(i11, height2, i6), 270.0f, 180.0f);
            this.a.lineTo(i3 + i6, height2 + i6);
            this.a.arcTo(a(i8, i9, V1), 270.0f, -90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            this.a.arcTo(a(i5, i7, i6), 180.0f, -180.0f);
            int i12 = (int) (f6 - f7);
            this.a.arcTo(a(i12, i9, i10), 0.0f, -90.0f);
            int i13 = i5 - V12;
            this.a.arcTo(a(i13, height2, i6), 270.0f, -180.0f);
            this.a.arcTo(a(i12, i9, V1), 270.0f, 90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            int i14 = i4 - V12;
            this.a.arcTo(a(i3, i14, i6), 0.0f, -180.0f);
            int i15 = (int) (f4 - f7);
            this.a.arcTo(a(i8, i15, i10), 180.0f, -90.0f);
            this.a.arcTo(a(i11, i4, i6), 90.0f, -180.0f);
            this.a.arcTo(a(i8, i15, V1), 90.0f, 90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            this.a.arcTo(a(i5, i14, i6), 180.0f, 180.0f);
            this.a.arcTo(a(i12, i15, i10), 0.0f, 90.0f);
            this.a.arcTo(a(i13, i4, i6), 90.0f, 180.0f);
            this.a.arcTo(a(i12, i15, V1), 90.0f, -90.0f);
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
        na1 na1Var = this.b;
        byte b = na1Var.Y;
        if (b != 0) {
            aVar = ((e) na1Var).actionBar;
            aVar2 = ((e) na1Var).actionBar;
            int measuredWidth = aVar2.getMeasuredWidth();
            aVar3 = ((e) na1Var).actionBar;
            aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
            CameraView cameraView = na1Var.d;
            if (cameraView != null) {
                cameraView.layout(0, 0, cameraView.getMeasuredWidth(), na1Var.d.getMeasuredHeight());
            }
            int min = (int) (Math.min(i5, i6) / 1.5f);
            la1 la1Var = na1Var.b;
            if (b == 1) {
                measuredHeight = ((i6 - min) / 2) - la1Var.getMeasuredHeight();
                M = hl.M(30.0f);
            } else {
                measuredHeight = ((i6 - min) / 2) - la1Var.getMeasuredHeight();
                M = hl.M(64.0f);
            }
            int i7 = measuredHeight - M;
            na1Var.b.layout(hl.M(36.0f), i7, na1Var.b.getMeasuredWidth() + hl.M(36.0f), na1Var.b.getMeasuredHeight() + i7);
            if (b == 3) {
                int v = jl9.v(8.0f, na1Var.b.getMeasuredHeight(), i7);
                na1Var.c.layout(hl.M(36.0f), v, na1Var.c.getMeasuredWidth() + hl.M(36.0f), na1Var.c.getMeasuredHeight() + v);
            }
            na1Var.h.layout(0, getMeasuredHeight() - na1Var.h.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            int measuredWidth2 = (i5 / 2) - (na1Var.w.getMeasuredWidth() / 2);
            int M2 = hl.M(80.0f) + tn8.g(i6, min, 2, min);
            ImageView imageView = na1Var.w;
            imageView.layout(measuredWidth2, M2, imageView.getMeasuredWidth() + measuredWidth2, na1Var.w.getMeasuredHeight() + M2);
        } else {
            CameraView cameraView2 = na1Var.d;
            if (cameraView2 != null) {
                cameraView2.layout(0, 0, cameraView2.getMeasuredWidth(), na1Var.d.getMeasuredHeight());
            }
            na1Var.h.setTextSize(0, i6 / 22);
            na1Var.h.setPadding(0, 0, 0, i6 / 15);
            int i8 = (int) (i6 * 0.65f);
            na1Var.b.layout(hl.M(36.0f), i8, na1Var.b.getMeasuredWidth() + hl.M(36.0f), na1Var.b.getMeasuredHeight() + i8);
        }
        if (b != 3) {
            int i9 = (int) (i6 * 0.74f);
            int i10 = (int) (i5 * 0.05f);
            TextView textView = na1Var.c;
            textView.layout(i10, i9, textView.getMeasuredWidth() + i10, na1Var.c.getMeasuredHeight() + i9);
        }
        na1Var.l0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        na1 na1Var = this.b;
        aVar = ((e) na1Var).actionBar;
        aVar.measure(i, i2);
        byte b = na1Var.Y;
        CameraView cameraView = na1Var.d;
        if (b == 0) {
            if (cameraView != null) {
                cameraView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size * 0.704f), 1073741824));
            }
        } else {
            if (cameraView != null) {
                cameraView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            }
            na1Var.h.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
            na1Var.w.measure(View.MeasureSpec.makeMeasureSpec(hl.M(60.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(60.0f), 1073741824));
        }
        na1Var.b.measure(tn8.f(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        TextView textView = na1Var.c;
        if (b == 3) {
            textView.measure(tn8.f(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        } else {
            textView.measure(View.MeasureSpec.makeMeasureSpec((int) (size * 0.9f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        }
        setMeasuredDimension(size, size2);
    }
}
