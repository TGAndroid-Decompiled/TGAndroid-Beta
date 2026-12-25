package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class ri7 extends View implements w6c {
    public final jp a;
    public final z6c b;
    public final ni7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public ri7(Context context, int i, String str, int i2, String str2, z6c z6cVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = z6cVar;
        int i3 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i3, z6cVar), 2, -1);
        b8c M = f8c.M(i3);
        setBackground(d0);
        f8c.j(this, d0, null, M, z6cVar);
        jp jpVar = new jp(true, true, true);
        this.a = jpVar;
        jpVar.n(0.35f, 300L, k93.h);
        jpVar.w(cn.M(16.0f));
        jpVar.u(d7c.u0(d7c.y8, z6cVar));
        jpVar.setCallback(this);
        jpVar.q(!uo6.a0);
        if (uo6.a0) {
            jpVar.b = 5;
        }
        TextPaint textPaint = jpVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + cn.M(77.0f));
        this.n = max;
        jpVar.N = max;
        ni7 ni7Var = new ni7((byte) 0);
        vi9 vi9Var = new vi9(i, cn.M(24.0f), cn.M(24.0f));
        ni7Var.c = vi9Var;
        vi9Var.N(this);
        vi9Var.F(true);
        vi9Var.h = true;
        vi9Var.G(0);
        vi9 vi9Var2 = new vi9(i2, cn.M(24.0f), cn.M(24.0f));
        ni7Var.d = vi9Var2;
        vi9Var2.N(this);
        vi9Var2.F(true);
        vi9Var2.h = true;
        vi9Var2.G(0);
        ni7Var.e = vi9Var;
        this.c = ni7Var;
        f8c.x(this, ni7Var, d7c.z8, z6cVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        vi9 vi9Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !uo6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        jp jpVar = this.a;
        jpVar.t(str, z3, true);
        ni7 ni7Var = this.c;
        vi9 vi9Var2 = (vi9) ni7Var.d;
        vi9 vi9Var3 = (vi9) ni7Var.c;
        ni7Var.b = z;
        if (z2) {
            if (z) {
                vi9Var = vi9Var3;
            } else {
                vi9Var = vi9Var2;
            }
            ni7Var.e = vi9Var;
            vi9Var3.I(0);
            vi9Var2.I(0);
            ((vi9) ni7Var.e).start();
        } else {
            if (z) {
                vi9Var2 = vi9Var3;
            }
            ni7Var.e = vi9Var2;
            vi9Var2.I(vi9Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(jpVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.y8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = uo6.a0;
        jp jpVar = this.a;
        ni7 ni7Var = this.c;
        if (z) {
            ni7Var.setBounds(getMeasuredWidth() - cn.M(41.0f), k09.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - cn.M(17.0f), (cn.M(24.0f) + getMeasuredHeight()) / 2);
            jpVar.setBounds(0, 0, getMeasuredWidth() - cn.M(59.0f), getMeasuredHeight());
        } else {
            ni7Var.setBounds(cn.M(17.0f), k09.E(24.0f, getMeasuredHeight(), 2), cn.M(41.0f), (cn.M(24.0f) + getMeasuredHeight()) / 2);
            jpVar.setBounds(cn.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        jpVar.draw(canvas);
        ni7Var.draw(canvas);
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
                jpVar.u(d7c.u0(d7c.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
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
