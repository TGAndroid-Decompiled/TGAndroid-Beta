package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.ImageReceiver;
public abstract class br0 extends View {
    public int E;
    public final ImageReceiver F;
    public boolean G;
    public boolean H;
    public final int I;
    public boolean J;
    public final eg0 K;
    public int L;
    public StaticLayout a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public int h;
    public int n;
    public na6 r;
    public final ja6 s;
    public zq0 w;
    public final int x;
    public final rtb y;

    public br0(int i, rtb rtbVar, Context context) {
        super(context);
        this.s = new ja6(this);
        this.I = ol.M(4.0f);
        this.x = i;
        this.y = rtbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.K0 = true;
        imageReceiver.B0 = true;
        imageReceiver.t1 = (short) 300;
        int v0 = wtb.v0(wtb.i6, rtbVar);
        int i2 = lka.T0;
        this.L = i2;
        eg0 Y = wtb.Y(v0, i2, i2);
        this.K = Y;
        Y.setCallback(this);
    }

    public final void a() {
        if (this.r != null) {
            this.r = null;
        }
        this.s.e(true);
        invalidate();
    }

    public final void b(boolean r30, long r31, java.lang.String r33, org.telegram.tgnet.TLObject r34, org.telegram.tgnet.tl.TL_bots.BotInfo r35, java.lang.String r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br0.b(boolean, long, java.lang.String, org.telegram.tgnet.TLObject, org.telegram.tgnet.tl.TL_bots$BotInfo, java.lang.String):void");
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
        this.F.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.F.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Drawable drawable;
        float f;
        canvas.save();
        canvas.translate(getSideMenuWidth() / 2.0f, 0.0f);
        int width = (getWidth() - this.e) / 2;
        int M = ol.M(2.0f) + this.E;
        Drawable k = wtb.q3.k();
        if (k != null) {
            k.setBounds(width, M, this.e + width, this.f + M);
            k.draw(canvas);
        }
        Point point = ol.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        rtb rtbVar = this.y;
        if (rtbVar != null) {
            drawable = rtbVar.getDrawable("drawableMsgInMedia");
        } else {
            drawable = null;
        }
        if (drawable == null) {
            drawable = wtb.P0("drawableMsgInMedia");
        }
        r77 r77Var = (r77) drawable;
        r77Var.o((int) getY(), i, i2);
        r77Var.setBounds(width, 0, this.e + width, this.f);
        r77Var.draw(canvas);
        eg0 eg0Var = this.K;
        if (eg0Var != null) {
            int i3 = this.L;
            int i4 = lka.T0;
            if (i3 != i4) {
                this.L = i4;
                wtb.E1(eg0Var, i4, i4);
            }
            eg0Var.setBounds(ol.M(2.0f) + width, ol.M(2.0f), (this.e + width) - ol.M(2.0f), this.f - ol.M(2.0f));
            eg0Var.draw(canvas);
        }
        int i5 = this.I;
        float f2 = this.E - i5;
        ImageReceiver imageReceiver = this.F;
        imageReceiver.i0(width + i5, i5, this.e - (i5 << 1), f2);
        imageReceiver.h(canvas, null);
        wtb.o2.setColor(wtb.v0(wtb.Vc, rtbVar));
        wtb.o2.linkColor = wtb.v0(wtb.Xc, rtbVar);
        canvas.save();
        if (this.G) {
            f = 14.0f;
        } else {
            f = 11.0f;
        }
        int M2 = ol.M(f) + width;
        this.h = M2;
        float f3 = M2;
        int M3 = ol.M(11.0f) + M;
        this.n = M3;
        canvas.translate(f3, M3);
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
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), ol.M(8.0f) + this.f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br0.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAnimating(boolean z) {
        this.J = z;
    }

    public void setDelegate(zq0 zq0Var) {
        this.w = zq0Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.K && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
