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
public class q9c extends FrameLayout implements r18, c6c {
    public ValueAnimator H;
    public TextPaint I;
    public StaticLayout J;
    public xh2 K;
    public final xf0 L;
    public final int M;
    public stb N;
    public final byte O;
    public int P;
    public float Q;
    public eb2 R;
    public boolean S;
    public final ImageReceiver T;
    public ld0 U;
    public final sf7 V;
    public final sf7 W;
    public final float a;
    public TLRPC.WallPaper a0;
    public final float b;
    public long b0;
    public final float c;
    public int c0;
    public final float d;
    public boolean d0;
    public final float e;
    public p9c f;
    public p9c h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final f6c y;

    public q9c(int i, int i2, f6c f6cVar, Context context) {
        super(context);
        this.a = cm.M(8.0f);
        this.b = cm.M(6.0f);
        this.c = cm.M(4.0f);
        this.d = cm.M(21.0f);
        this.e = cm.M(41.0f);
        this.f = new p9c(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.V = new sf7(0, true, false, null);
        this.W = new sf7(0, false, false, null);
        this.O = i2;
        this.M = i;
        this.y = f6cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.T = imageReceiver;
        imageReceiver.p0(cm.M(8.0f));
        m7c.h(j6c.c5, f6cVar, this);
        xf0 xf0Var = new xf0(context);
        this.L = xf0Var;
        xf0Var.getImageReceiver().E0 = true;
        xf0Var.getImageReceiver().y0 = false;
        xf0Var.getImageReceiver().L(0);
        if (i2 != 0 && i2 != 3 && i2 != 2) {
            addView(xf0Var, zdf.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(xf0Var, zdf.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(cm.M(120.0f) / bitmap.getWidth(), cm.M(140.0f) / bitmap.getHeight());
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
        textPaint.setColor(j6c.u0(j6c.If, this.y));
        this.I.setTextSize(cm.M(d()));
        this.I.setTypeface(cm.o());
        int M = cm.M(52.0f);
        byte b = this.O;
        if (b == 3 || b == 4) {
            M = cm.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.I;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = gib.d(c, textPaint2, true, M, 3);
        this.J = d;
        return d;
    }

    public String c() {
        return on6.M0(2131752176, null);
    }

    public int d() {
        return 14;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        p9c p9cVar;
        p9c p9cVar2;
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
        if (this.n != 1.0f && (p9cVar2 = this.h) != null) {
            p9cVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (p9cVar = this.h) != null) {
            p9cVar.a(canvas, 1.0f);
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
            cm.r(this.N);
            this.L.setVisibility(0);
            if (!this.L.getImageReceiver().x().m0) {
                this.L.getImageReceiver().x().J(0, true, false);
                this.L.getImageReceiver().x().start();
            }
            this.L.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(cm.H).start();
            stb stbVar = new stb(this, (byte) 16);
            this.N = stbVar;
            cm.g3(stbVar, 2500L);
        }
    }

    public final void g(defpackage.xh2 r23, long r24, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q9c.g(xh2, long, boolean):void");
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
            ofFloat.addUpdateListener(new grb(this, (byte) 8));
            this.H.addListener(new tsa((byte) 6, this, z));
            this.H.setDuration(250L);
            this.H.start();
        }
        this.d0 = z;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
        this.S = true;
        eb2 eb2Var = this.R;
        if (eb2Var != null) {
            eb2Var.f(this);
        }
        this.T.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
        this.S = false;
        eb2 eb2Var = this.R;
        if (eb2Var != null) {
            eb2Var.g(this);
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
            int M = cm.M(f);
            int size = View.MeasureSpec.getSize(i2);
            if (size == 0) {
                size = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        } else {
            int size2 = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 1.2f), 1073741824));
        }
        xf0 xf0Var = this.L;
        xf0Var.setPivotY(xf0Var.getMeasuredHeight());
        xf0Var.setPivotX(xf0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = j6c.c5;
        f6c f6cVar = this.y;
        this.s.setColor(j6c.u0(i2, f6cVar));
        TextPaint textPaint = this.I;
        if (textPaint != null) {
            textPaint.setColor(j6c.u0(j6c.If, f6cVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.a0 != wallPaper) {
            this.a0 = wallPaper;
            xh2 xh2Var = this.K;
            if (xh2Var != null) {
                this.K = null;
                g(xh2Var, 0L, false);
            }
        }
    }

    @Override
    public final void updateColors() {
        f6c f6cVar = this.y;
        try {
            this.s.setColor(j6c.u0(j6c.c5, f6cVar));
            TextPaint textPaint = this.I;
            if (textPaint != null) {
                textPaint.setColor(j6c.u0(j6c.If, f6cVar));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
