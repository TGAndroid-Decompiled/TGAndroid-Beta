package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class la7 extends View implements kvb {
    public final zn a;
    public final nvb b;
    public final ha7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public la7(Context context, int i, String str, int i2, String str2, nvb nvbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = nvbVar;
        int i3 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i3, nvbVar), 2, -1);
        mwb M = qwb.M(i3);
        setBackground(f0);
        qwb.j(this, f0, null, M, nvbVar);
        zn znVar = new zn(true, true, true);
        this.a = znVar;
        znVar.n(0.35f, 300L, n63.h);
        znVar.w(ul.M(16.0f));
        znVar.u(svb.w0(svb.E8, nvbVar));
        znVar.setCallback(this);
        znVar.q(!fg6.a0);
        if (fg6.a0) {
            znVar.b = 5;
        }
        TextPaint textPaint = znVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + ul.M(77.0f));
        this.n = max;
        znVar.N = max;
        ha7 ha7Var = new ha7((byte) 0);
        d99 d99Var = new d99(i, ul.M(24.0f), ul.M(24.0f));
        ha7Var.c = d99Var;
        d99Var.N(this);
        d99Var.F(true);
        d99Var.h = true;
        d99Var.G(0);
        d99 d99Var2 = new d99(i2, ul.M(24.0f), ul.M(24.0f));
        ha7Var.d = d99Var2;
        d99Var2.N(this);
        d99Var2.F(true);
        d99Var2.h = true;
        d99Var2.G(0);
        ha7Var.e = d99Var;
        this.c = ha7Var;
        qwb.x(this, ha7Var, svb.F8, nvbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        d99 d99Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !fg6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        zn znVar = this.a;
        znVar.t(str, z3, true);
        ha7 ha7Var = this.c;
        d99 d99Var2 = (d99) ha7Var.d;
        d99 d99Var3 = (d99) ha7Var.c;
        ha7Var.b = z;
        if (z2) {
            if (z) {
                d99Var = d99Var3;
            } else {
                d99Var = d99Var2;
            }
            ha7Var.e = d99Var;
            d99Var3.I(0);
            d99Var2.I(0);
            ((d99) ha7Var.e).start();
        } else {
            if (z) {
                d99Var2 = d99Var3;
            }
            ha7Var.e = d99Var2;
            d99Var2.I(d99Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(znVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.E8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = fg6.a0;
        zn znVar = this.a;
        ha7 ha7Var = this.c;
        if (z) {
            ha7Var.setBounds(getMeasuredWidth() - ul.M(41.0f), er8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - ul.M(17.0f), (ul.M(24.0f) + getMeasuredHeight()) / 2);
            znVar.setBounds(0, 0, getMeasuredWidth() - ul.M(59.0f), getMeasuredHeight());
        } else {
            ha7Var.setBounds(ul.M(17.0f), er8.E(24.0f, getMeasuredHeight(), 2), ul.M(41.0f), (ul.M(24.0f) + getMeasuredHeight()) / 2);
            znVar.setBounds(ul.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        znVar.draw(canvas);
        ha7Var.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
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
            zn znVar = this.a;
            if (znVar != null) {
                znVar.u(svb.w0(svb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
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
