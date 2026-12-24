package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class fj7 extends View implements e8c {
    public final jp a;
    public final h8c b;
    public final bj7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public fj7(Context context, int i, String str, int i2, String str2, h8c h8cVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = h8cVar;
        int i3 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i3, h8cVar), 2, -1);
        j9c M = n9c.M(i3);
        setBackground(d0);
        n9c.j(this, d0, null, M, h8cVar);
        jp jpVar = new jp(true, true, true);
        this.a = jpVar;
        jpVar.n(0.35f, 300L, m93.h);
        jpVar.w(cn.M(16.0f));
        jpVar.u(l8c.u0(l8c.y8, h8cVar));
        jpVar.setCallback(this);
        jpVar.q(!xo6.a0);
        if (xo6.a0) {
            jpVar.b = 5;
        }
        TextPaint textPaint = jpVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + cn.M(77.0f));
        this.n = max;
        jpVar.N = max;
        bj7 bj7Var = new bj7((byte) 0);
        vj9 vj9Var = new vj9(i, cn.M(24.0f), cn.M(24.0f));
        bj7Var.c = vj9Var;
        vj9Var.N(this);
        vj9Var.F(true);
        vj9Var.h = true;
        vj9Var.G(0);
        vj9 vj9Var2 = new vj9(i2, cn.M(24.0f), cn.M(24.0f));
        bj7Var.d = vj9Var2;
        vj9Var2.N(this);
        vj9Var2.F(true);
        vj9Var2.h = true;
        vj9Var2.G(0);
        bj7Var.e = vj9Var;
        this.c = bj7Var;
        n9c.x(this, bj7Var, l8c.z8, h8cVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        vj9 vj9Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !xo6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        jp jpVar = this.a;
        jpVar.t(str, z3, true);
        bj7 bj7Var = this.c;
        vj9 vj9Var2 = (vj9) bj7Var.d;
        vj9 vj9Var3 = (vj9) bj7Var.c;
        bj7Var.b = z;
        if (z2) {
            if (z) {
                vj9Var = vj9Var3;
            } else {
                vj9Var = vj9Var2;
            }
            bj7Var.e = vj9Var;
            vj9Var3.I(0);
            vj9Var2.I(0);
            ((vj9) bj7Var.e).start();
        } else {
            if (z) {
                vj9Var2 = vj9Var3;
            }
            bj7Var.e = vj9Var2;
            vj9Var2.I(vj9Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(jpVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.y8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = xo6.a0;
        jp jpVar = this.a;
        bj7 bj7Var = this.c;
        if (z) {
            bj7Var.setBounds(getMeasuredWidth() - cn.M(41.0f), j19.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - cn.M(17.0f), (cn.M(24.0f) + getMeasuredHeight()) / 2);
            jpVar.setBounds(0, 0, getMeasuredWidth() - cn.M(59.0f), getMeasuredHeight());
        } else {
            bj7Var.setBounds(cn.M(17.0f), j19.E(24.0f, getMeasuredHeight(), 2), cn.M(41.0f), (cn.M(24.0f) + getMeasuredHeight()) / 2);
            jpVar.setBounds(cn.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        jpVar.draw(canvas);
        bj7Var.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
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
            jp jpVar = this.a;
            if (jpVar != null) {
                jpVar.u(l8c.u0(l8c.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
