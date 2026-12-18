package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class uh7 extends View implements c6c {
    public final jo a;
    public final f6c b;
    public final qh7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public uh7(Context context, int i, String str, int i2, String str2, f6c f6cVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = f6cVar;
        int i3 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i3, f6cVar), 2, -1);
        i7c M = m7c.M(i3);
        setBackground(c0);
        m7c.j(this, c0, null, M, f6cVar);
        jo joVar = new jo(true, true, true);
        this.a = joVar;
        joVar.n(0.35f, 300L, i83.h);
        joVar.w(cm.M(16.0f));
        joVar.u(j6c.u0(j6c.y8, f6cVar));
        joVar.setCallback(this);
        joVar.q(!on6.a0);
        if (on6.a0) {
            joVar.b = 5;
        }
        TextPaint textPaint = joVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + cm.M(77.0f));
        this.n = max;
        joVar.N = max;
        qh7 qh7Var = new qh7((byte) 0);
        bi9 bi9Var = new bi9(i, cm.M(24.0f), cm.M(24.0f));
        qh7Var.c = bi9Var;
        bi9Var.N(this);
        bi9Var.F(true);
        bi9Var.h = true;
        bi9Var.G(0);
        bi9 bi9Var2 = new bi9(i2, cm.M(24.0f), cm.M(24.0f));
        qh7Var.d = bi9Var2;
        bi9Var2.N(this);
        bi9Var2.F(true);
        bi9Var2.h = true;
        bi9Var2.G(0);
        qh7Var.e = bi9Var;
        this.c = qh7Var;
        m7c.x(this, qh7Var, j6c.z8, f6cVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        bi9 bi9Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !on6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        jo joVar = this.a;
        joVar.t(str, z3, true);
        qh7 qh7Var = this.c;
        bi9 bi9Var2 = (bi9) qh7Var.d;
        bi9 bi9Var3 = (bi9) qh7Var.c;
        qh7Var.b = z;
        if (z2) {
            if (z) {
                bi9Var = bi9Var3;
            } else {
                bi9Var = bi9Var2;
            }
            qh7Var.e = bi9Var;
            bi9Var3.I(0);
            bi9Var2.I(0);
            ((bi9) qh7Var.e).start();
        } else {
            if (z) {
                bi9Var2 = bi9Var3;
            }
            qh7Var.e = bi9Var2;
            bi9Var2.I(bi9Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(joVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.y8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = on6.a0;
        jo joVar = this.a;
        qh7 qh7Var = this.c;
        if (z) {
            qh7Var.setBounds(getMeasuredWidth() - cm.M(41.0f), wz8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - cm.M(17.0f), (cm.M(24.0f) + getMeasuredHeight()) / 2);
            joVar.setBounds(0, 0, getMeasuredWidth() - cm.M(59.0f), getMeasuredHeight());
        } else {
            qh7Var.setBounds(cm.M(17.0f), wz8.E(24.0f, getMeasuredHeight(), 2), cm.M(41.0f), (cm.M(24.0f) + getMeasuredHeight()) / 2);
            joVar.setBounds(cm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        joVar.draw(canvas);
        qh7Var.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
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
            jo joVar = this.a;
            if (joVar != null) {
                joVar.u(j6c.u0(j6c.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
