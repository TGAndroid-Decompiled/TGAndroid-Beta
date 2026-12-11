package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class db7 extends View implements bwb {
    public final ho a;
    public final ewb b;
    public final za7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public db7(Context context, int i, String str, int i2, String str2, ewb ewbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = ewbVar;
        int i3 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i3, ewbVar), 2, -1);
        dxb M = hxb.M(i3);
        setBackground(f0);
        hxb.j(this, f0, null, M, ewbVar);
        ho hoVar = new ho(true, true, true);
        this.a = hoVar;
        hoVar.n(0.35f, 300L, r63.h);
        hoVar.w(am.M(16.0f));
        hoVar.u(jwb.w0(jwb.E8, ewbVar));
        hoVar.setCallback(this);
        hoVar.q(!jh6.a0);
        if (jh6.a0) {
            hoVar.b = 5;
        }
        TextPaint textPaint = hoVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + am.M(77.0f));
        this.n = max;
        hoVar.N = max;
        za7 za7Var = new za7((byte) 0);
        z99 z99Var = new z99(i, am.M(24.0f), am.M(24.0f));
        za7Var.c = z99Var;
        z99Var.N(this);
        z99Var.F(true);
        z99Var.h = true;
        z99Var.G(0);
        z99 z99Var2 = new z99(i2, am.M(24.0f), am.M(24.0f));
        za7Var.d = z99Var2;
        z99Var2.N(this);
        z99Var2.F(true);
        z99Var2.h = true;
        z99Var2.G(0);
        za7Var.e = z99Var;
        this.c = za7Var;
        hxb.x(this, za7Var, jwb.F8, ewbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        z99 z99Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !jh6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ho hoVar = this.a;
        hoVar.t(str, z3, true);
        za7 za7Var = this.c;
        z99 z99Var2 = (z99) za7Var.d;
        z99 z99Var3 = (z99) za7Var.c;
        za7Var.b = z;
        if (z2) {
            if (z) {
                z99Var = z99Var3;
            } else {
                z99Var = z99Var2;
            }
            za7Var.e = z99Var;
            z99Var3.I(0);
            z99Var2.I(0);
            ((z99) za7Var.e).start();
        } else {
            if (z) {
                z99Var2 = z99Var3;
            }
            za7Var.e = z99Var2;
            z99Var2.I(z99Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(hoVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.E8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = jh6.a0;
        ho hoVar = this.a;
        za7 za7Var = this.c;
        if (z) {
            za7Var.setBounds(getMeasuredWidth() - am.M(41.0f), zr8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - am.M(17.0f), (am.M(24.0f) + getMeasuredHeight()) / 2);
            hoVar.setBounds(0, 0, getMeasuredWidth() - am.M(59.0f), getMeasuredHeight());
        } else {
            za7Var.setBounds(am.M(17.0f), zr8.E(24.0f, getMeasuredHeight(), 2), am.M(41.0f), (am.M(24.0f) + getMeasuredHeight()) / 2);
            hoVar.setBounds(am.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        hoVar.draw(canvas);
        za7Var.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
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
            ho hoVar = this.a;
            if (hoVar != null) {
                hoVar.u(jwb.w0(jwb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
