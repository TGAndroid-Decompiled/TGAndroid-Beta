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
public abstract class as0 extends View {
    public int H;
    public final ImageReceiver I;
    public boolean J;
    public boolean K;
    public final int L;
    public boolean M;
    public final qw9 N;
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
    public pd6 r;
    public final ld6 s;
    public yr0 w;
    public final int x;
    public final ule y;

    public as0(int i, ule uleVar, Context context) {
        super(context);
        this.s = new ld6(this);
        this.L = nm.M(4.0f);
        this.x = i;
        this.y = uleVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.N0 = true;
        imageReceiver.E0 = true;
        imageReceiver.v1 = (short) 300;
        int u0 = yle.u0(yle.c6, uleVar);
        int i2 = apa.U0;
        this.O = i2;
        qw9 W = yle.W(u0, i2, i2);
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

    public final void b(boolean r30, long r31, java.lang.String r33, org.telegram.tgnet.TLObject r34, defpackage.wsb r35, java.lang.String r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as0.b(boolean, long, java.lang.String, org.telegram.tgnet.TLObject, wsb, java.lang.String):void");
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
        int M = nm.M(2.0f) + this.H;
        Drawable k = yle.k3.k();
        if (k != null) {
            k.setBounds(width, M, this.e + width, this.f + M);
            k.draw(canvas);
        }
        Point point = nm.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        ule uleVar = this.y;
        if (uleVar != null) {
            drawable = uleVar.getDrawable("drawableMsgInMedia");
        } else {
            drawable = null;
        }
        if (drawable == null) {
            drawable = yle.R0("drawableMsgInMedia");
        }
        db7 db7Var = (db7) drawable;
        db7Var.o((int) getY(), i, i2);
        db7Var.setBounds(width, 0, this.e + width, this.f);
        if (yle.h1(uleVar)) {
            int i3 = this.f;
            if (this.P == null) {
                this.P = new Paint(1);
                Paint paint = new Paint(1);
                this.Q = paint;
                paint.setStyle(Paint.Style.STROKE);
            }
            this.P.setColor(so2.l(yle.u0(yle.ya, uleVar), yle.u0(yle.oa, uleVar)));
            this.Q.setColor(yle.u0(yle.qa, uleVar));
            this.Q.setStrokeWidth(nm.O(0.6f));
            float M2 = nm.M(apa.U0);
            float strokeWidth = this.Q.getStrokeWidth() / 2.0f;
            RectF rectF = nm.P;
            rectF.set(width + strokeWidth, strokeWidth, (this.e + width) - strokeWidth, i3 - strokeWidth);
            canvas.drawRoundRect(rectF, M2, M2, this.P);
        } else {
            db7Var.draw(canvas);
        }
        qw9 qw9Var = this.N;
        if (qw9Var != null) {
            int i4 = this.O;
            int i5 = apa.U0;
            if (i4 != i5) {
                this.O = i5;
                yle.F1(qw9Var, i5, i5);
            }
            qw9Var.setBounds(nm.M(2.0f) + width, nm.M(2.0f), (this.e + width) - nm.M(2.0f), this.f - nm.M(2.0f));
            qw9Var.draw(canvas);
        }
        int i6 = this.L;
        float f2 = this.H - i6;
        ImageReceiver imageReceiver = this.I;
        imageReceiver.g0(width + i6, i6, this.e - (i6 << 1), f2);
        imageReceiver.g(canvas);
        yle.i2.setColor(yle.u0(yle.Pc, uleVar));
        yle.i2.linkColor = yle.u0(yle.Rc, uleVar);
        canvas.save();
        if (this.J) {
            f = 14.0f;
        } else {
            f = 11.0f;
        }
        int M3 = nm.M(f) + width;
        this.h = M3;
        float f3 = M3;
        int M4 = nm.M(11.0f) + M;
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
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), nm.M(8.0f) + this.f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as0.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAnimating(boolean z) {
        this.M = z;
    }

    public void setDelegate(yr0 yr0Var) {
        this.w = yr0Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.N && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
