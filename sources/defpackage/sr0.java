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
public abstract class sr0 extends View {
    public int H;
    public final ImageReceiver I;
    public boolean J;
    public boolean K;
    public final int L;
    public boolean M;
    public final rq9 N;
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
    public ba6 r;
    public final x96 s;
    public qr0 w;
    public final int x;
    public final wue y;

    public sr0(int i, wue wueVar, Context context) {
        super(context);
        this.s = new x96(this);
        this.L = pm.M(4.0f);
        this.x = i;
        this.y = wueVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.N0 = true;
        imageReceiver.E0 = true;
        imageReceiver.v1 = (short) 300;
        int u0 = ave.u0(ave.c6, wueVar);
        int i2 = oia.U0;
        this.O = i2;
        rq9 W = ave.W(u0, i2, i2);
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

    public final void b(boolean r30, long r31, java.lang.String r33, org.telegram.tgnet.TLObject r34, defpackage.qlb r35, java.lang.String r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr0.b(boolean, long, java.lang.String, org.telegram.tgnet.TLObject, qlb, java.lang.String):void");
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
        int M = pm.M(2.0f) + this.H;
        Drawable k = ave.k3.k();
        if (k != null) {
            k.setBounds(width, M, this.e + width, this.f + M);
            k.draw(canvas);
        }
        Point point = pm.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        wue wueVar = this.y;
        if (wueVar != null) {
            drawable = wueVar.getDrawable("drawableMsgInMedia");
        } else {
            drawable = null;
        }
        if (drawable == null) {
            drawable = ave.R0("drawableMsgInMedia");
        }
        c77 c77Var = (c77) drawable;
        c77Var.o((int) getY(), i, i2);
        c77Var.setBounds(width, 0, this.e + width, this.f);
        if (ave.h1(wueVar)) {
            int i3 = this.f;
            if (this.P == null) {
                this.P = new Paint(1);
                Paint paint = new Paint(1);
                this.Q = paint;
                paint.setStyle(Paint.Style.STROKE);
            }
            this.P.setColor(en2.l(ave.u0(ave.ya, wueVar), ave.u0(ave.oa, wueVar)));
            this.Q.setColor(ave.u0(ave.qa, wueVar));
            this.Q.setStrokeWidth(pm.O(0.6f));
            float M2 = pm.M(oia.U0);
            float strokeWidth = this.Q.getStrokeWidth() / 2.0f;
            RectF rectF = pm.P;
            rectF.set(width + strokeWidth, strokeWidth, (this.e + width) - strokeWidth, i3 - strokeWidth);
            canvas.drawRoundRect(rectF, M2, M2, this.P);
        } else {
            c77Var.draw(canvas);
        }
        rq9 rq9Var = this.N;
        if (rq9Var != null) {
            int i4 = this.O;
            int i5 = oia.U0;
            if (i4 != i5) {
                this.O = i5;
                ave.F1(rq9Var, i5, i5);
            }
            rq9Var.setBounds(pm.M(2.0f) + width, pm.M(2.0f), (this.e + width) - pm.M(2.0f), this.f - pm.M(2.0f));
            rq9Var.draw(canvas);
        }
        int i6 = this.L;
        float f2 = this.H - i6;
        ImageReceiver imageReceiver = this.I;
        imageReceiver.g0(width + i6, i6, this.e - (i6 << 1), f2);
        imageReceiver.g(canvas);
        ave.i2.setColor(ave.u0(ave.Pc, wueVar));
        ave.i2.linkColor = ave.u0(ave.Rc, wueVar);
        canvas.save();
        if (this.J) {
            f = 14.0f;
        } else {
            f = 11.0f;
        }
        int M3 = pm.M(f) + width;
        this.h = M3;
        float f3 = M3;
        int M4 = pm.M(11.0f) + M;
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
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), pm.M(8.0f) + this.f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr0.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAnimating(boolean z) {
        this.M = z;
    }

    public void setDelegate(qr0 qr0Var) {
        this.w = qr0Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.N && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
