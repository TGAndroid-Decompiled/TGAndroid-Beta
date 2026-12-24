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
public abstract class dt0 extends View {
    public int H;
    public final ImageReceiver I;
    public boolean J;
    public boolean K;
    public final int L;
    public boolean M;
    public final l4a N;
    public int O;
    public Paint P;
    public Paint Q;
    public StaticLayout a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public int h;
    public int n;
    public wj6 r;
    public final sj6 s;
    public bt0 w;
    public final int x;
    public final h8c y;

    public dt0(int i, h8c h8cVar, Context context) {
        super(context);
        this.s = new sj6(this);
        this.L = cn.M(4.0f);
        this.x = i;
        this.y = h8cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.N0 = true;
        imageReceiver.E0 = true;
        imageReceiver.v1 = (short) 300;
        int u0 = l8c.u0(l8c.c6, h8cVar);
        int i2 = yxa.U0;
        this.O = i2;
        l4a W = l8c.W(u0, i2, i2);
        this.N = W;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt0.b(boolean, long, java.lang.String, org.telegram.tgnet.TLObject, org.telegram.tgnet.tl.TL_bots$BotInfo, java.lang.String):void");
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
        this.I.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Drawable drawable;
        float f;
        canvas.save();
        canvas.translate(getSideMenuWidth() / 2.0f, 0.0f);
        int width = (getWidth() - this.e) / 2;
        int M = cn.M(2.0f) + this.H;
        Drawable k = l8c.k3.k();
        if (k != null) {
            k.setBounds(width, M, this.e + width, this.f + M);
            k.draw(canvas);
        }
        Point point = cn.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        h8c h8cVar = this.y;
        if (h8cVar != null) {
            drawable = h8cVar.getDrawable("drawableMsgInMedia");
        } else {
            drawable = null;
        }
        if (drawable == null) {
            drawable = l8c.R0("drawableMsgInMedia");
        }
        fh7 fh7Var = (fh7) drawable;
        fh7Var.o((int) getY(), i, i2);
        fh7Var.setBounds(width, 0, this.e + width, this.f);
        if (l8c.h1(h8cVar)) {
            int i3 = this.f;
            if (this.P == null) {
                this.P = new Paint(1);
                Paint paint = new Paint(1);
                this.Q = paint;
                paint.setStyle(Paint.Style.STROKE);
            }
            this.P.setColor(or2.l(l8c.u0(l8c.ya, h8cVar), l8c.u0(l8c.oa, h8cVar)));
            this.Q.setColor(l8c.u0(l8c.qa, h8cVar));
            this.Q.setStrokeWidth(cn.O(0.6f));
            float M2 = cn.M(yxa.U0);
            float strokeWidth = this.Q.getStrokeWidth() / 2.0f;
            RectF rectF = cn.P;
            rectF.set(width + strokeWidth, strokeWidth, (this.e + width) - strokeWidth, i3 - strokeWidth);
            canvas.drawRoundRect(rectF, M2, M2, this.P);
        } else {
            fh7Var.draw(canvas);
        }
        l4a l4aVar = this.N;
        if (l4aVar != null) {
            int i4 = this.O;
            int i5 = yxa.U0;
            if (i4 != i5) {
                this.O = i5;
                l8c.F1(l4aVar, i5, i5);
            }
            l4aVar.setBounds(cn.M(2.0f) + width, cn.M(2.0f), (this.e + width) - cn.M(2.0f), this.f - cn.M(2.0f));
            l4aVar.draw(canvas);
        }
        int i6 = this.L;
        float f2 = this.H - i6;
        ImageReceiver imageReceiver = this.I;
        imageReceiver.h0(width + i6, i6, this.e - (i6 << 1), f2);
        imageReceiver.g(canvas);
        l8c.i2.setColor(l8c.u0(l8c.Pc, h8cVar));
        l8c.i2.linkColor = l8c.u0(l8c.Rc, h8cVar);
        canvas.save();
        if (this.J) {
            f = 14.0f;
        } else {
            f = 11.0f;
        }
        int M3 = cn.M(f) + width;
        this.h = M3;
        float f3 = M3;
        int M4 = cn.M(11.0f) + M;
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
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), cn.M(8.0f) + this.f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt0.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAnimating(boolean z) {
        this.M = z;
    }

    public void setDelegate(bt0 bt0Var) {
        this.w = bt0Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.N && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
