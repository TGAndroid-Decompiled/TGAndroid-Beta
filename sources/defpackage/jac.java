package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class jac extends FrameLayout implements r28, w6c {
    public ValueAnimator H;
    public TextPaint I;
    public StaticLayout J;
    public zi2 K;
    public final yg0 L;
    public final int M;
    public tsb N;
    public final byte O;
    public int P;
    public float Q;
    public dc2 R;
    public boolean S;
    public final ImageReceiver T;
    public le0 U;
    public final qg7 V;
    public final qg7 W;
    public final float a;
    public TLRPC.WallPaper a0;
    public final float b;
    public long b0;
    public final float c;
    public int c0;
    public final float d;
    public boolean d0;
    public final float e;
    public iac f;
    public iac h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final z6c y;

    public jac(int i, int i2, z6c z6cVar, Context context) {
        super(context);
        this.a = cn.M(8.0f);
        this.b = cn.M(6.0f);
        this.c = cn.M(4.0f);
        this.d = cn.M(21.0f);
        this.e = cn.M(41.0f);
        this.f = new iac(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.V = new qg7(0, true, false, null);
        this.W = new qg7(0, false, false, null);
        this.O = i2;
        this.M = i;
        this.y = z6cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.T = imageReceiver;
        imageReceiver.p0(cn.M(8.0f));
        f8c.h(d7c.c5, z6cVar, this);
        yg0 yg0Var = new yg0(context);
        this.L = yg0Var;
        yg0Var.getImageReceiver().E0 = true;
        yg0Var.getImageReceiver().y0 = false;
        yg0Var.getImageReceiver().L(0);
        if (i2 != 0 && i2 != 3 && i2 != 2) {
            addView(yg0Var, eff.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(yg0Var, eff.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(cn.M(120.0f) / bitmap.getWidth(), cn.M(140.0f) / bitmap.getHeight());
        if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && Math.abs(max - 1.0f) >= 0.0125f) {
            int width = (int) (bitmap.getWidth() * max);
            int height = (int) (bitmap.getHeight() * max);
            if (height > 0 && width > 0) {
                return Bitmap.createScaledBitmap(bitmap, width, height, true);
            }
            return bitmap;
        }
        return bitmap;
    }

    public StaticLayout getNoThemeStaticLayout() {
        StaticLayout staticLayout = this.J;
        if (staticLayout != null) {
            return staticLayout;
        }
        TextPaint textPaint = new TextPaint(129);
        this.I = textPaint;
        textPaint.setColor(d7c.u0(d7c.If, this.y));
        this.I.setTextSize(cn.M(d()));
        this.I.setTypeface(cn.o());
        int M = cn.M(52.0f);
        byte b = this.O;
        if (b == 3 || b == 4) {
            M = cn.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.I;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = fjb.d(c, textPaint2, true, M, 3);
        this.J = d;
        return d;
    }

    public String c() {
        return uo6.M0(2131752141, null);
    }

    public int d() {
        return 14;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        iac iacVar;
        iac iacVar2;
        if (this.K == null) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.R != null) {
            canvas.save();
            canvas.clipPath(this.x);
            this.R.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.R.draw(canvas);
            canvas.restore();
        }
        if (this.n != 1.0f && (iacVar2 = this.h) != null) {
            iacVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (iacVar = this.h) != null) {
            iacVar.a(canvas, 1.0f);
        }
        float f2 = this.n;
        if (f2 != 0.0f) {
            this.f.a(canvas, f2);
        }
        float f3 = this.n;
        if (f3 != 1.0f) {
            float f4 = f3 + 0.10666667f;
            this.n = f4;
            if (f4 >= 1.0f) {
                this.n = 1.0f;
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        if (this.L.getImageReceiver().x() != null) {
            cn.r(this.N);
            this.L.setVisibility(0);
            if (!this.L.getImageReceiver().x().m0) {
                this.L.getImageReceiver().x().J(0, true, false);
                this.L.getImageReceiver().x().start();
            }
            this.L.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(cn.H).start();
            tsb tsbVar = new tsb(this, (byte) 21);
            this.N = tsbVar;
            cn.h3(tsbVar, 2500L);
        }
    }

    public final void g(defpackage.zi2 r23, long r24, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jac.g(zi2, long, boolean):void");
    }

    public final void h(boolean z, boolean z2) {
        float f = 0.0f;
        if (!z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            if (z) {
                f = 1.0f;
            }
            this.Q = f;
            invalidate();
            return;
        }
        if (this.d0 != z) {
            float f2 = this.Q;
            ValueAnimator valueAnimator2 = this.H;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new grb(this, (byte) 10));
            this.H.addListener(new kta((byte) 6, this, z));
            this.H.setDuration(250L);
            this.H.start();
        }
        this.d0 = z;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.r4);
        this.S = true;
        dc2 dc2Var = this.R;
        if (dc2Var != null) {
            dc2Var.f(this);
        }
        this.T.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.r4);
        this.S = false;
        dc2 dc2Var = this.R;
        if (dc2Var != null) {
            dc2Var.g(this);
        }
        this.T.J();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setSelected(this.d0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        byte b = this.O;
        if (b != 1 && b != 4) {
            if (b == 0) {
                f = 77.0f;
            } else {
                f = 83.0f;
            }
            int M = cn.M(f);
            int size = View.MeasureSpec.getSize(i2);
            if (size == 0) {
                size = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        } else {
            int size2 = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 1.2f), 1073741824));
        }
        yg0 yg0Var = this.L;
        yg0Var.setPivotY(yg0Var.getMeasuredHeight());
        yg0Var.setPivotX(yg0Var.getMeasuredWidth() / 2.0f);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        float f = this.c;
        RectF rectF = this.w;
        rectF.set(f, f, i - f, i2 - f);
        this.x.reset();
        Path path = this.x;
        float f2 = this.b;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
    }

    @Override
    public void setBackgroundColor(int i) {
        int i2 = d7c.c5;
        z6c z6cVar = this.y;
        this.s.setColor(d7c.u0(i2, z6cVar));
        TextPaint textPaint = this.I;
        if (textPaint != null) {
            textPaint.setColor(d7c.u0(d7c.If, z6cVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.a0 != wallPaper) {
            this.a0 = wallPaper;
            zi2 zi2Var = this.K;
            if (zi2Var != null) {
                this.K = null;
                g(zi2Var, 0L, false);
            }
        }
    }

    @Override
    public final void updateColors() {
        z6c z6cVar = this.y;
        try {
            this.s.setColor(d7c.u0(d7c.c5, z6cVar));
            TextPaint textPaint = this.I;
            if (textPaint != null) {
                textPaint.setColor(d7c.u0(d7c.If, z6cVar));
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
