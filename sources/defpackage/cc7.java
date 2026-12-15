package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class cc7 extends View implements xxb {
    public final io a;
    public final ayb b;
    public final yb7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public cc7(Context context, int i, String str, int i2, String str2, ayb aybVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = aybVar;
        int i3 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i3, aybVar), 2, -1);
        czb M = gzb.M(i3);
        setBackground(c0);
        gzb.j(this, c0, null, M, aybVar);
        io ioVar = new io(true, true, true);
        this.a = ioVar;
        ioVar.n(0.35f, 300L, f73.h);
        ioVar.w(bm.M(16.0f));
        ioVar.u(eyb.u0(eyb.y8, aybVar));
        ioVar.setCallback(this);
        ioVar.q(!ii6.a0);
        if (ii6.a0) {
            ioVar.b = 5;
        }
        TextPaint textPaint = ioVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + bm.M(77.0f));
        this.n = max;
        ioVar.N = max;
        yb7 yb7Var = new yb7((byte) 0);
        eb9 eb9Var = new eb9(i, bm.M(24.0f), bm.M(24.0f));
        yb7Var.c = eb9Var;
        eb9Var.N(this);
        eb9Var.F(true);
        eb9Var.h = true;
        eb9Var.G(0);
        eb9 eb9Var2 = new eb9(i2, bm.M(24.0f), bm.M(24.0f));
        yb7Var.d = eb9Var2;
        eb9Var2.N(this);
        eb9Var2.F(true);
        eb9Var2.h = true;
        eb9Var2.G(0);
        yb7Var.e = eb9Var;
        this.c = yb7Var;
        gzb.x(this, yb7Var, eyb.z8, aybVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        eb9 eb9Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !ii6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        io ioVar = this.a;
        ioVar.t(str, z3, true);
        yb7 yb7Var = this.c;
        eb9 eb9Var2 = (eb9) yb7Var.d;
        eb9 eb9Var3 = (eb9) yb7Var.c;
        yb7Var.b = z;
        if (z2) {
            if (z) {
                eb9Var = eb9Var3;
            } else {
                eb9Var = eb9Var2;
            }
            yb7Var.e = eb9Var;
            eb9Var3.I(0);
            eb9Var2.I(0);
            ((eb9) yb7Var.e).start();
        } else {
            if (z) {
                eb9Var2 = eb9Var3;
            }
            yb7Var.e = eb9Var2;
            eb9Var2.I(eb9Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(ioVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.y8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = ii6.a0;
        io ioVar = this.a;
        yb7 yb7Var = this.c;
        if (z) {
            yb7Var.setBounds(getMeasuredWidth() - bm.M(41.0f), dt8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - bm.M(17.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(0, 0, getMeasuredWidth() - bm.M(59.0f), getMeasuredHeight());
        } else {
            yb7Var.setBounds(bm.M(17.0f), dt8.E(24.0f, getMeasuredHeight(), 2), bm.M(41.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(bm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        ioVar.draw(canvas);
        yb7Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min;
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        if (mode == 1073741824) {
            min = Math.max(View.MeasureSpec.getSize(i), i3);
        } else {
            min = Math.min(View.MeasureSpec.getSize(i), i3);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() == 0 && getAlpha() >= 0.5f) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override
    public final void updateColors() {
        try {
            io ioVar = this.a;
            if (ioVar != null) {
                ioVar.u(eyb.u0(eyb.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
