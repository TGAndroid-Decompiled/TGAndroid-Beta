package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.ImageReceiver;
public abstract class ds0 extends View {
    public int H;
    public final ImageReceiver I;
    public boolean J;
    public boolean K;
    public final int L;
    public boolean M;
    public final w2a N;
    public int O;
    public StaticLayout a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public int h;
    public int n;
    public ni6 r;
    public final ji6 s;
    public bs0 w;
    public final int x;
    public final f6c y;

    public ds0(int i, f6c f6cVar, Context context) {
        super(context);
        this.s = new ji6(this);
        this.L = cm.M(4.0f);
        this.x = i;
        this.y = f6cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.N0 = true;
        imageReceiver.E0 = true;
        imageReceiver.v1 = (short) 300;
        int u0 = j6c.u0(j6c.c6, f6cVar);
        int i2 = hwa.U0;
        this.O = i2;
        w2a V = j6c.V(u0, i2, i2);
        this.N = V;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds0.b(boolean, long, java.lang.String, org.telegram.tgnet.TLObject, org.telegram.tgnet.tl.TL_bots$BotInfo, java.lang.String):void");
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
        int M = cm.M(2.0f) + this.H;
        Drawable l = j6c.k3.l();
        if (l != null) {
            l.setBounds(width, M, this.e + width, this.f + M);
            l.draw(canvas);
        }
        Point point = cm.q;
        int i = point.x;
        int i2 = point.y;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            i = view.getMeasuredWidth();
            i2 = view.getMeasuredHeight();
        }
        f6c f6cVar = this.y;
        if (f6cVar != null) {
            drawable = f6cVar.getDrawable("drawableMsgInMedia");
        } else {
            drawable = null;
        }
        if (drawable == null) {
            drawable = j6c.P0("drawableMsgInMedia");
        }
        sf7 sf7Var = (sf7) drawable;
        sf7Var.p((int) getY(), i, i2);
        sf7Var.setBounds(width, 0, this.e + width, this.f);
        sf7Var.draw(canvas);
        w2a w2aVar = this.N;
        if (w2aVar != null) {
            int i3 = this.O;
            int i4 = hwa.U0;
            if (i3 != i4) {
                this.O = i4;
                j6c.E1(w2aVar, i4, i4);
            }
            w2aVar.setBounds(cm.M(2.0f) + width, cm.M(2.0f), (this.e + width) - cm.M(2.0f), this.f - cm.M(2.0f));
            w2aVar.draw(canvas);
        }
        int i5 = this.L;
        float f2 = this.H - i5;
        ImageReceiver imageReceiver = this.I;
        imageReceiver.h0(width + i5, i5, this.e - (i5 << 1), f2);
        imageReceiver.g(canvas);
        j6c.i2.setColor(j6c.u0(j6c.Pc, f6cVar));
        j6c.i2.linkColor = j6c.u0(j6c.Rc, f6cVar);
        canvas.save();
        if (this.J) {
            f = 14.0f;
        } else {
            f = 11.0f;
        }
        int M2 = cm.M(f) + width;
        this.h = M2;
        float f3 = M2;
        int M3 = cm.M(11.0f) + M;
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
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), cm.M(8.0f) + this.f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds0.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAnimating(boolean z) {
        this.M = z;
    }

    public void setDelegate(bs0 bs0Var) {
        this.w = bs0Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.N && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
