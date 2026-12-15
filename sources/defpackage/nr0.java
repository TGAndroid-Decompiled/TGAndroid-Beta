package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.ImageReceiver;
public abstract class nr0 extends View {
    public int E;
    public final ImageReceiver F;
    public boolean G;
    public boolean H;
    public final int I;
    public boolean J;
    public final wv9 K;
    public int L;
    public StaticLayout a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public int h;
    public int n;
    public gd6 r;
    public final cd6 s;
    public lr0 w;
    public final int x;
    public final yxb y;

    public nr0(int i, yxb yxbVar, Context context) {
        super(context);
        this.s = new cd6(this);
        this.I = bm.M(4.0f);
        this.x = i;
        this.y = yxbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.K0 = true;
        imageReceiver.B0 = true;
        imageReceiver.t1 = (short) 300;
        int u0 = cyb.u0(cyb.c6, yxbVar);
        int i2 = goa.U0;
        this.L = i2;
        wv9 V = cyb.V(u0, i2, i2);
        this.K = V;
        V.setCallback(this);
    }

    public final void a() {
        if (this.r != null) {
            this.r = null;
        }
        this.s.e(true);
        invalidate();
    }

    public final void b(boolean r30, long r31, java.lang.String r33, org.telegram.tgnet.TLObject r34, org.telegram.tgnet.tl.TL_bots.BotInfo r35, java.lang.String r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr0.b(boolean, long, java.lang.String, org.telegram.tgnet.TLObject, org.telegram.tgnet.tl.TL_bots$BotInfo, java.lang.String):void");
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
        int M = bm.M(2.0f) + this.E;
        Drawable l = cyb.k3.l();
        if (l != null) {
            l.setBounds(width, M, this.e + width, this.f + M);
            l.draw(canvas);
        }
        Point point = bm.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        yxb yxbVar = this.y;
        if (yxbVar != null) {
            drawable = yxbVar.getDrawable("drawableMsgInMedia");
        } else {
            drawable = null;
        }
        if (drawable == null) {
            drawable = cyb.P0("drawableMsgInMedia");
        }
        z97 z97Var = (z97) drawable;
        z97Var.p((int) getY(), i, i2);
        z97Var.setBounds(width, 0, this.e + width, this.f);
        z97Var.draw(canvas);
        wv9 wv9Var = this.K;
        if (wv9Var != null) {
            int i3 = this.L;
            int i4 = goa.U0;
            if (i3 != i4) {
                this.L = i4;
                cyb.E1(wv9Var, i4, i4);
            }
            wv9Var.setBounds(bm.M(2.0f) + width, bm.M(2.0f), (this.e + width) - bm.M(2.0f), this.f - bm.M(2.0f));
            wv9Var.draw(canvas);
        }
        int i5 = this.I;
        float f2 = this.E - i5;
        ImageReceiver imageReceiver = this.F;
        imageReceiver.i0(width + i5, i5, this.e - (i5 << 1), f2);
        imageReceiver.h(canvas, null);
        cyb.i2.setColor(cyb.u0(cyb.Pc, yxbVar));
        cyb.i2.linkColor = cyb.u0(cyb.Rc, yxbVar);
        canvas.save();
        if (this.G) {
            f = 14.0f;
        } else {
            f = 11.0f;
        }
        int M2 = bm.M(f) + width;
        this.h = M2;
        float f3 = M2;
        int M3 = bm.M(11.0f) + M;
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
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), bm.M(8.0f) + this.f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr0.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAnimating(boolean z) {
        this.J = z;
    }

    public void setDelegate(lr0 lr0Var) {
        this.w = lr0Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.K && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
