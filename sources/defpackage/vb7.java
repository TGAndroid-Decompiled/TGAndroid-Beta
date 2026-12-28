package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class vb7 extends View implements tie {
    public final uo a;
    public final wie b;
    public final rb7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public vb7(Context context, int i, String str, int i2, String str2, wie wieVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = wieVar;
        int i3 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i3, wieVar), 2, -1);
        yje M = cke.M(i3);
        setBackground(d0);
        cke.j(this, d0, null, M, wieVar);
        uo uoVar = new uo(true, true, true);
        this.a = uoVar;
        uoVar.n(0.35f, 300L, h63.h);
        uoVar.w(nm.M(16.0f));
        uoVar.u(aje.u0(aje.y8, wieVar));
        uoVar.setCallback(this);
        uoVar.q(!ki6.a0);
        if (ki6.a0) {
            uoVar.b = 5;
        }
        TextPaint textPaint = uoVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + nm.M(77.0f));
        this.n = max;
        uoVar.N = max;
        rb7 rb7Var = new rb7((byte) 0);
        pa9 pa9Var = new pa9(i, nm.M(24.0f), nm.M(24.0f));
        rb7Var.c = pa9Var;
        pa9Var.N(this);
        pa9Var.F(true);
        pa9Var.h = true;
        pa9Var.G(0);
        pa9 pa9Var2 = new pa9(i2, nm.M(24.0f), nm.M(24.0f));
        rb7Var.d = pa9Var2;
        pa9Var2.N(this);
        pa9Var2.F(true);
        pa9Var2.h = true;
        pa9Var2.G(0);
        rb7Var.e = pa9Var;
        this.c = rb7Var;
        cke.x(this, rb7Var, aje.z8, wieVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        pa9 pa9Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !ki6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        uo uoVar = this.a;
        uoVar.t(str, z3, true);
        rb7 rb7Var = this.c;
        pa9 pa9Var2 = (pa9) rb7Var.d;
        pa9 pa9Var3 = (pa9) rb7Var.c;
        rb7Var.b = z;
        if (z2) {
            if (z) {
                pa9Var = pa9Var3;
            } else {
                pa9Var = pa9Var2;
            }
            rb7Var.e = pa9Var;
            pa9Var3.I(0);
            pa9Var2.I(0);
            ((pa9) rb7Var.e).start();
        } else {
            if (z) {
                pa9Var2 = pa9Var3;
            }
            rb7Var.e = pa9Var2;
            pa9Var2.I(pa9Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(uoVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.y8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = ki6.a0;
        uo uoVar = this.a;
        rb7 rb7Var = this.c;
        if (z) {
            rb7Var.setBounds(getMeasuredWidth() - nm.M(41.0f), vs8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - nm.M(17.0f), (nm.M(24.0f) + getMeasuredHeight()) / 2);
            uoVar.setBounds(0, 0, getMeasuredWidth() - nm.M(59.0f), getMeasuredHeight());
        } else {
            rb7Var.setBounds(nm.M(17.0f), vs8.E(24.0f, getMeasuredHeight(), 2), nm.M(41.0f), (nm.M(24.0f) + getMeasuredHeight()) / 2);
            uoVar.setBounds(nm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        uoVar.draw(canvas);
        rb7Var.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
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
            uo uoVar = this.a;
            if (uoVar != null) {
                uoVar.u(aje.u0(aje.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
