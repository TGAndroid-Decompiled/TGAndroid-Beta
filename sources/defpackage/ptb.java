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
public class ptb extends FrameLayout implements ap7, hqb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public we2 H;
    public final de0 I;
    public final int J;
    public ibb K;
    public final byte L;
    public int M;
    public float N;
    public m82 O;
    public boolean P;
    public final ImageReceiver Q;
    public rb0 R;
    public final y47 S;
    public final y47 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public otb f;
    public otb h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final kqb y;

    public ptb(int i, int i2, kqb kqbVar, Context context) {
        super(context);
        this.a = gl.M(8.0f);
        this.b = gl.M(6.0f);
        this.c = gl.M(4.0f);
        this.d = gl.M(21.0f);
        this.e = gl.M(41.0f);
        this.f = new otb(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new y47(0, true, false, null);
        this.T = new y47(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = kqbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(gl.M(8.0f));
        nrb.h(pqb.i5, kqbVar, this);
        de0 de0Var = new de0(context);
        this.I = de0Var;
        de0Var.getImageReceiver().B0 = true;
        de0Var.getImageReceiver().v0 = false;
        de0Var.getImageReceiver().M(0);
        if (i2 != 0 && i2 != 3 && i2 != 2) {
            addView(de0Var, que.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(de0Var, que.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(gl.M(120.0f) / bitmap.getWidth(), gl.M(140.0f) / bitmap.getHeight());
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
        StaticLayout staticLayout = this.G;
        if (staticLayout != null) {
            return staticLayout;
        }
        TextPaint textPaint = new TextPaint(129);
        this.F = textPaint;
        textPaint.setColor(pqb.v0(pqb.Of, this.y));
        this.F.setTextSize(gl.M(d()));
        this.F.setTypeface(gl.o());
        int M = gl.M(52.0f);
        byte b = this.L;
        if (b == 3 || b == 4) {
            M = gl.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.F;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = c3b.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return sc6.M0(2131752174, null);
    }

    public int d() {
        return 14;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l4) {
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        otb otbVar;
        otb otbVar2;
        if (this.H == null) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.O != null) {
            canvas.save();
            canvas.clipPath(this.x);
            this.O.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.O.draw(canvas);
            canvas.restore();
        }
        if (this.n != 1.0f && (otbVar2 = this.h) != null) {
            otbVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (otbVar = this.h) != null) {
            otbVar.a(canvas, 1.0f);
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
        if (this.I.getImageReceiver().y() != null) {
            gl.r(this.K);
            this.I.setVisibility(0);
            if (!this.I.getImageReceiver().y().l0) {
                this.I.getImageReceiver().y().I(0, true, false);
                this.I.getImageReceiver().y().start();
            }
            this.I.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(gl.H).start();
            ibb ibbVar = new ibb(this, (byte) 24);
            this.K = ibbVar;
            gl.e3(ibbVar, 2500L);
        }
    }

    public final void g(defpackage.we2 r26, long r27, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ptb.g(we2, long, boolean):void");
    }

    public final void h(boolean z, boolean z2) {
        float f = 0.0f;
        if (!z2) {
            ValueAnimator valueAnimator = this.E;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            if (z) {
                f = 1.0f;
            }
            this.N = f;
            invalidate();
            return;
        }
        if (this.a0 != z) {
            float f2 = this.N;
            ValueAnimator valueAnimator2 = this.E;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.E = ofFloat;
            ofFloat.addUpdateListener(new hoa(this, (byte) 25));
            this.E.addListener(new t3a((byte) 7, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.l4);
        this.P = true;
        m82 m82Var = this.O;
        if (m82Var != null) {
            m82Var.f(this);
        }
        this.Q.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
        this.P = false;
        m82 m82Var = this.O;
        if (m82Var != null) {
            m82Var.g(this);
        }
        this.Q.K();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setSelected(this.a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        byte b = this.L;
        if (b != 1 && b != 4) {
            if (b == 0) {
                f = 77.0f;
            } else {
                f = 83.0f;
            }
            int M = gl.M(f);
            int size = View.MeasureSpec.getSize(i2);
            if (size == 0) {
                size = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        } else {
            int size2 = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size2 * 1.2f), 1073741824));
        }
        de0 de0Var = this.I;
        de0Var.setPivotY(de0Var.getMeasuredHeight());
        de0Var.setPivotX(de0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = pqb.i5;
        kqb kqbVar = this.y;
        this.s.setColor(pqb.v0(i2, kqbVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(pqb.v0(pqb.Of, kqbVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            we2 we2Var = this.H;
            if (we2Var != null) {
                this.H = null;
                g(we2Var, 0L, false);
            }
        }
    }

    @Override
    public final void updateColors() {
        kqb kqbVar = this.y;
        try {
            this.s.setColor(pqb.v0(pqb.i5, kqbVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(pqb.v0(pqb.Of, kqbVar));
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
