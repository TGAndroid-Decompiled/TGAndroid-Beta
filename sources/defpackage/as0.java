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
    public final wu9 N;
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
    public ld6 r;
    public final hd6 s;
    public yr0 w;
    public final int x;
    public final wie y;

    public as0(int i, wie wieVar, Context context) {
        super(context);
        this.s = new hd6(this);
        this.L = nm.M(4.0f);
        this.x = i;
        this.y = wieVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.N0 = true;
        imageReceiver.E0 = true;
        imageReceiver.v1 = (short) 300;
        int u0 = aje.u0(aje.c6, wieVar);
        int i2 = fna.U0;
        this.O = i2;
        wu9 W = aje.W(u0, i2, i2);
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

    public final void b(boolean r30, long r31, java.lang.String r33, org.telegram.tgnet.TLObject r34, defpackage.oqb r35, java.lang.String r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as0.b(boolean, long, java.lang.String, org.telegram.tgnet.TLObject, oqb, java.lang.String):void");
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
        Drawable k = aje.k3.k();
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
        wie wieVar = this.y;
        if (wieVar != null) {
            drawable = wieVar.getDrawable("drawableMsgInMedia");
        } else {
            drawable = null;
        }
        if (drawable == null) {
            drawable = aje.R0("drawableMsgInMedia");
        }
        x97 x97Var = (x97) drawable;
        x97Var.o((int) getY(), i, i2);
        x97Var.setBounds(width, 0, this.e + width, this.f);
        if (aje.h1(wieVar)) {
            int i3 = this.f;
            if (this.P == null) {
                this.P = new Paint(1);
                Paint paint = new Paint(1);
                this.Q = paint;
                paint.setStyle(Paint.Style.STROKE);
            }
            this.P.setColor(ro2.l(aje.u0(aje.ya, wieVar), aje.u0(aje.oa, wieVar)));
            this.Q.setColor(aje.u0(aje.qa, wieVar));
            this.Q.setStrokeWidth(nm.O(0.6f));
            float M2 = nm.M(fna.U0);
            float strokeWidth = this.Q.getStrokeWidth() / 2.0f;
            RectF rectF = nm.P;
            rectF.set(width + strokeWidth, strokeWidth, (this.e + width) - strokeWidth, i3 - strokeWidth);
            canvas.drawRoundRect(rectF, M2, M2, this.P);
        } else {
            x97Var.draw(canvas);
        }
        wu9 wu9Var = this.N;
        if (wu9Var != null) {
            int i4 = this.O;
            int i5 = fna.U0;
            if (i4 != i5) {
                this.O = i5;
                aje.F1(wu9Var, i5, i5);
            }
            wu9Var.setBounds(nm.M(2.0f) + width, nm.M(2.0f), (this.e + width) - nm.M(2.0f), this.f - nm.M(2.0f));
            wu9Var.draw(canvas);
        }
        int i6 = this.L;
        float f2 = this.H - i6;
        ImageReceiver imageReceiver = this.I;
        imageReceiver.g0(width + i6, i6, this.e - (i6 << 1), f2);
        imageReceiver.g(canvas);
        aje.i2.setColor(aje.u0(aje.Pc, wieVar));
        aje.i2.linkColor = aje.u0(aje.Rc, wieVar);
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
