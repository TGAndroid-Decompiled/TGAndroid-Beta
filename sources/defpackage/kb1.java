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
public final class kb1 extends ViewGroup {
    Path a;
    public final nb1 b;

    public kb1(nb1 nb1Var, Context context) {
        super(context);
        this.b = nb1Var;
        this.a = new Path();
    }

    public static RectF a(int i, int i2, int i3) {
        RectF rectF = hm.P;
        rectF.set(i - i3, i2 - i3, i + i3, i2 + i3);
        return rectF;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        nb1 nb1Var = this.b;
        Paint paint = nb1Var.r;
        Paint paint2 = nb1Var.n;
        if (nb1Var.f0() && view == nb1Var.d) {
            float min = Math.min(1.0f, Math.max(0.0f, ((float) (SystemClock.elapsedRealtime() - nb1Var.N)) / 75.0f));
            if (min < 1.0f) {
                nb1Var.fragmentView.invalidate();
            }
            RectF rectF = nb1Var.L;
            RectF rectF2 = nb1Var.M;
            RectF rectF3 = hm.P;
            hm.X1(rectF, rectF2, min, rectF3);
            if (nb1Var.d0 < 1.0f) {
                if (nb1Var.e0 == null) {
                    nb1Var.m0();
                }
                hm.X1(nb1Var.e0, rectF3, nb1Var.d0, rectF3);
            }
            int width = (int) (rectF3.width() * view.getWidth());
            int height = (int) (rectF3.height() * view.getHeight());
            int centerX = (int) (rectF3.centerX() * view.getWidth());
            float centerY = rectF3.centerY();
            float f = nb1Var.G;
            float f2 = (f * 0.5f) + 0.5f;
            int i = (int) (width * f2);
            int i2 = (int) (f2 * height);
            int i3 = centerX - (i / 2);
            int height2 = ((int) (centerY * view.getHeight())) - (i2 / 2);
            paint2.setAlpha((int) ((1.0f - (Math.min(1.0f, f) * (1.0f - nb1Var.y))) * 255.0f));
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
            paint2.setAlpha((int) (Math.max(0.0f, 1.0f - nb1Var.G) * 255.0f));
            canvas.drawRect(f5, f3, f6, f4, paint2);
            int U1 = hm.U1(Math.min(1.0f, nb1Var.G * 20.0f), 0, hm.L(4.0f));
            int i6 = U1 / 2;
            int U12 = hm.U1(Math.min(1.2f, (float) Math.pow(nb1Var.G, 1.7999999523162842d)), Math.min(i, i2), hm.L(20.0f));
            paint.setAlpha((int) (Math.min(1.0f, nb1Var.G) * 255.0f));
            this.a.reset();
            int i7 = height2 + U12;
            this.a.arcTo(a(i3, i7, i6), 0.0f, 180.0f);
            float f7 = U1 * 1.5f;
            int i8 = (int) (f5 + f7);
            int i9 = (int) (f3 + f7);
            int i10 = U1 << 1;
            this.a.arcTo(a(i8, i9, i10), 180.0f, 90.0f);
            int i11 = i3 + U12;
            this.a.arcTo(a(i11, height2, i6), 270.0f, 180.0f);
            this.a.lineTo(i3 + i6, height2 + i6);
            this.a.arcTo(a(i8, i9, U1), 270.0f, -90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            this.a.arcTo(a(i5, i7, i6), 180.0f, -180.0f);
            int i12 = (int) (f6 - f7);
            this.a.arcTo(a(i12, i9, i10), 0.0f, -90.0f);
            int i13 = i5 - U12;
            this.a.arcTo(a(i13, height2, i6), 270.0f, -180.0f);
            this.a.arcTo(a(i12, i9, U1), 270.0f, 90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            int i14 = i4 - U12;
            this.a.arcTo(a(i3, i14, i6), 0.0f, -180.0f);
            int i15 = (int) (f4 - f7);
            this.a.arcTo(a(i8, i15, i10), 180.0f, -90.0f);
            this.a.arcTo(a(i11, i4, i6), 90.0f, -180.0f);
            this.a.arcTo(a(i8, i15, U1), 90.0f, 90.0f);
            this.a.close();
            canvas.drawPath(this.a, paint);
            this.a.reset();
            this.a.arcTo(a(i5, i14, i6), 180.0f, 180.0f);
            this.a.arcTo(a(i12, i15, i10), 0.0f, 90.0f);
            this.a.arcTo(a(i13, i4, i6), 90.0f, 180.0f);
            this.a.arcTo(a(i12, i15, U1), 90.0f, -90.0f);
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
        int L;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        nb1 nb1Var = this.b;
        byte b = nb1Var.Y;
        if (b != 0) {
            aVar = ((e) nb1Var).actionBar;
            aVar2 = ((e) nb1Var).actionBar;
            int measuredWidth = aVar2.getMeasuredWidth();
            aVar3 = ((e) nb1Var).actionBar;
            aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
            CameraView cameraView = nb1Var.d;
            if (cameraView != null) {
                cameraView.layout(0, 0, cameraView.getMeasuredWidth(), nb1Var.d.getMeasuredHeight());
            }
            int min = (int) (Math.min(i5, i6) / 1.5f);
            lb1 lb1Var = nb1Var.b;
            if (b == 1) {
                measuredHeight = ((i6 - min) / 2) - lb1Var.getMeasuredHeight();
                L = hm.L(30.0f);
            } else {
                measuredHeight = ((i6 - min) / 2) - lb1Var.getMeasuredHeight();
                L = hm.L(64.0f);
            }
            int i7 = measuredHeight - L;
            nb1Var.b.layout(hm.L(36.0f), i7, nb1Var.b.getMeasuredWidth() + hm.L(36.0f), nb1Var.b.getMeasuredHeight() + i7);
            if (b == 3) {
                int w = mk9.w(8.0f, nb1Var.b.getMeasuredHeight(), i7);
                nb1Var.c.layout(hm.L(36.0f), w, nb1Var.c.getMeasuredWidth() + hm.L(36.0f), nb1Var.c.getMeasuredHeight() + w);
            }
            nb1Var.h.layout(0, getMeasuredHeight() - nb1Var.h.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            int measuredWidth2 = (i5 / 2) - (nb1Var.w.getMeasuredWidth() / 2);
            int L2 = hm.L(80.0f) + um8.g(i6, min, 2, min);
            ImageView imageView = nb1Var.w;
            imageView.layout(measuredWidth2, L2, imageView.getMeasuredWidth() + measuredWidth2, nb1Var.w.getMeasuredHeight() + L2);
        } else {
            CameraView cameraView2 = nb1Var.d;
            if (cameraView2 != null) {
                cameraView2.layout(0, 0, cameraView2.getMeasuredWidth(), nb1Var.d.getMeasuredHeight());
            }
            nb1Var.h.setTextSize(0, i6 / 22);
            nb1Var.h.setPadding(0, 0, 0, i6 / 15);
            int i8 = (int) (i6 * 0.65f);
            nb1Var.b.layout(hm.L(36.0f), i8, nb1Var.b.getMeasuredWidth() + hm.L(36.0f), nb1Var.b.getMeasuredHeight() + i8);
        }
        if (b != 3) {
            int i9 = (int) (i6 * 0.74f);
            int i10 = (int) (i5 * 0.05f);
            TextView textView = nb1Var.c;
            textView.layout(i10, i9, textView.getMeasuredWidth() + i10, nb1Var.c.getMeasuredHeight() + i9);
        }
        nb1Var.m0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        nb1 nb1Var = this.b;
        aVar = ((e) nb1Var).actionBar;
        aVar.measure(i, i2);
        byte b = nb1Var.Y;
        CameraView cameraView = nb1Var.d;
        if (b == 0) {
            if (cameraView != null) {
                cameraView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size * 0.704f), 1073741824));
            }
        } else {
            if (cameraView != null) {
                cameraView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            }
            nb1Var.h.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
            nb1Var.w.measure(View.MeasureSpec.makeMeasureSpec(hm.L(60.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(60.0f), 1073741824));
        }
        nb1Var.b.measure(um8.f(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        TextView textView = nb1Var.c;
        if (b == 3) {
            textView.measure(um8.f(72.0f, size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        } else {
            textView.measure(View.MeasureSpec.makeMeasureSpec((int) (size * 0.9f), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 0));
        }
        setMeasuredDimension(size, size2);
    }
}
