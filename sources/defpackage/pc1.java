package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pc1 extends View {
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final le0 c;
    public final hn0 d;
    public final hn0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public long x;

    public pc1(Context context) {
        super(context);
        this.a = new ImageReceiver(this);
        this.b = new ImageReceiver(this);
        this.c = new le0((h8c) null);
        hn0 hn0Var = new hn0(9);
        this.d = hn0Var;
        hn0 hn0Var2 = new hn0(12);
        this.e = hn0Var2;
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setColor(Integer.MIN_VALUE);
        paint.setColor(l8c.v0(null, l8c.Zg, false));
        hn0Var.a = 48.0f;
        hn0Var.b = 58.999996f;
        hn0Var2.a = 51.0f;
        hn0Var2.b = 61.0f;
        hn0Var.b();
        hn0Var2.b();
    }

    public final void a(TLObject tLObject) {
        xz5 xz5Var;
        xz5 a;
        le0 le0Var = this.c;
        le0Var.o(tLObject);
        this.a.T(tLObject, le0Var, null);
        if (tLObject instanceof TLRPC.User) {
            a = xz5.l(hwc.w0, 1, (TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            a = xz5.a(1, (TLRPC.Chat) tLObject);
        } else {
            xz5Var = null;
            this.b.c0(xz5Var, "50_50_b", new ColorDrawable(l8c.v0(null, l8c.ch, false)), null, tLObject, 0);
            invalidate();
        }
        xz5Var = a;
        this.b.c0(xz5Var, "50_50_b", new ColorDrawable(l8c.v0(null, l8c.ch, false)), null, tLObject, 0);
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
        this.b.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.b.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int height;
        long min;
        float f;
        int width = getWidth();
        float f2 = width;
        float height2 = getHeight();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(0.0f, 0.0f, f2, height2);
        imageReceiver.g(canvas);
        canvas.drawRect(0.0f, 0.0f, f2, height2, this.h);
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.x;
        if (j == 0) {
            min = 16;
        } else {
            min = Math.min(48L, uptimeMillis - j);
        }
        this.x = uptimeMillis;
        float f3 = this.n;
        float f4 = (float) min;
        this.n = (Math.min(1.0f, f4 / 120.0f) * (this.r - f3)) + f3;
        float f5 = this.s;
        if (this.w) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.s = (Math.min(1.0f, f4 / 200.0f) * (f - f5)) + f5;
        float min2 = Math.min(width, height) * 0.42f;
        float f6 = f2 / 2.0f;
        float min3 = (height2 / 2.0f) - (Math.min(width, height) * 0.04f);
        if (this.s > 0.01f) {
            float f7 = this.n;
            hn0 hn0Var = this.e;
            hn0Var.e(f7, 1.0f);
            float f8 = this.n;
            hn0 hn0Var2 = this.d;
            hn0Var2.e(f8, 1.0f);
            float f9 = (((this.n * 0.8f) + 1.0f) * min2) / 100.0f;
            canvas.save();
            canvas.translate(f6, min3);
            canvas.scale(f9, f9);
            int i = (int) (this.s * 76.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            hn0Var.a(0.0f, 0.0f, canvas, paint);
            paint.setAlpha((int) (this.s * 110.0f));
            hn0Var2.a(0.0f, 0.0f, canvas, paint);
            canvas.restore();
        }
        float f10 = (this.n * 0.2f * this.s) + 1.0f;
        float f11 = min2 / 2.0f;
        ImageReceiver imageReceiver2 = this.a;
        imageReceiver2.p0((int) f11);
        imageReceiver2.h0(f6 - f11, min3 - f11, min2, min2);
        canvas.save();
        canvas.scale(f10, f10, f6, min3);
        imageReceiver2.g(canvas);
        canvas.restore();
        if (this.s <= 0.01f && Math.abs(this.r - this.n) <= 0.005f) {
            this.x = 0L;
        } else {
            invalidate();
        }
    }
}
