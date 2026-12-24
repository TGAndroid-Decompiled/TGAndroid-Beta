package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.ImageReceiver;
public abstract class lr0 extends View {
    public int E;
    public final ImageReceiver F;
    public boolean G;
    public boolean H;
    public final int I;
    public boolean J;
    public final tx9 K;
    public int L;
    public Paint M;
    public Paint N;
    public StaticLayout a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public int h;
    public int n;
    public vd6 r;
    public final rd6 s;
    public jr0 w;
    public final int x;
    public final k0c y;

    public lr0(int i, k0c k0cVar, Context context) {
        super(context);
        this.s = new rd6(this);
        this.I = bm.M(4.0f);
        this.x = i;
        this.y = k0cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.K0 = true;
        imageReceiver.B0 = true;
        imageReceiver.s1 = (short) 300;
        int u0 = p0c.u0(p0c.c6, k0cVar);
        int i2 = hqa.V0;
        this.L = i2;
        tx9 W = p0c.W(u0, i2, i2);
        this.K = W;
        W.setCallback(this);
    }

    public final void a() {
        if (this.r != null) {
            this.r = null;
        }
        this.s.e(true);
        invalidate();
    }

    public final void b(boolean r30, long r31, java.lang.String r33, org.telegram.tgnet.TLObject r34, org.telegram.tgnet.tl.TL_bots.BotInfo r35, java.lang.String r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr0.b(boolean, long, java.lang.String, org.telegram.tgnet.TLObject, org.telegram.tgnet.tl.TL_bots$BotInfo, java.lang.String):void");
    }

    public int getSideMenuWidth() {
        return 0;
    }

    public CharSequence getText() {
        StaticLayout staticLayout = this.a;
        if (staticLayout == null) {
            return null;
        }
        return staticLayout.getText();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.F.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.F.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Drawable drawable;
        float f;
        canvas.save();
        canvas.translate(getSideMenuWidth() / 2.0f, 0.0f);
        int width = (getWidth() - this.e) / 2;
        int M = bm.M(2.0f) + this.E;
        Drawable k = p0c.k3.k();
        if (k != null) {
            k.setBounds(width, M, this.e + width, this.f + M);
            k.draw(canvas);
        }
        Point point = bm.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        k0c k0cVar = this.y;
        if (k0cVar != null) {
            drawable = k0cVar.getDrawable("drawableMsgInMedia");
        } else {
            drawable = null;
        }
        if (drawable == null) {
            drawable = p0c.Q0("drawableMsgInMedia");
        }
        eb7 eb7Var = (eb7) drawable;
        eb7Var.o((int) getY(), i, i2);
        eb7Var.setBounds(width, 0, this.e + width, this.f);
        if (p0c.g1(k0cVar)) {
            int i3 = this.f;
            if (this.M == null) {
                this.M = new Paint(1);
                Paint paint = new Paint(1);
                this.N = paint;
                paint.setStyle(Paint.Style.STROKE);
            }
            this.M.setColor(fp2.l(p0c.u0(p0c.ya, k0cVar), p0c.u0(p0c.oa, k0cVar)));
            this.N.setColor(p0c.u0(p0c.qa, k0cVar));
            this.N.setStrokeWidth(bm.O(0.6f));
            float M2 = bm.M(hqa.V0);
            float strokeWidth = this.N.getStrokeWidth() / 2.0f;
            RectF rectF = bm.P;
            rectF.set(width + strokeWidth, strokeWidth, (this.e + width) - strokeWidth, i3 - strokeWidth);
            canvas.drawRoundRect(rectF, M2, M2, this.M);
        } else {
            eb7Var.draw(canvas);
        }
        tx9 tx9Var = this.K;
        if (tx9Var != null) {
            int i4 = this.L;
            int i5 = hqa.V0;
            if (i4 != i5) {
                this.L = i5;
                p0c.E1(tx9Var, i5, i5);
            }
            tx9Var.setBounds(bm.M(2.0f) + width, bm.M(2.0f), (this.e + width) - bm.M(2.0f), this.f - bm.M(2.0f));
            tx9Var.draw(canvas);
        }
        int i6 = this.I;
        float f2 = this.E - i6;
        ImageReceiver imageReceiver = this.F;
        imageReceiver.g0(width + i6, i6, this.e - (i6 << 1), f2);
        imageReceiver.g(canvas);
        p0c.i2.setColor(p0c.u0(p0c.Pc, k0cVar));
        p0c.i2.linkColor = p0c.u0(p0c.Rc, k0cVar);
        canvas.save();
        if (this.G) {
            f = 14.0f;
        } else {
            f = 11.0f;
        }
        int M3 = bm.M(f) + width;
        this.h = M3;
        float f3 = M3;
        int M4 = bm.M(11.0f) + M;
        this.n = M4;
        canvas.translate(f3, M4);
        if (this.s.g(canvas)) {
            invalidate();
        }
        StaticLayout staticLayout = this.a;
        if (staticLayout != null) {
            staticLayout.draw(canvas);
        }
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StaticLayout staticLayout = this.a;
        if (staticLayout != null) {
            accessibilityNodeInfo.setText(staticLayout.getText());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), bm.M(8.0f) + this.f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr0.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAnimating(boolean z) {
        this.J = z;
    }

    public void setDelegate(jr0 jr0Var) {
        this.w = jr0Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.K && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
