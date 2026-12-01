package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class a97 extends View implements ssb {
    public final gn a;
    public final vsb b;
    public final w87 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public a97(Context context, int i, String str, int i2, String str2, vsb vsbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = vsbVar;
        int i3 = zsb.i6;
        rf0 f0 = zsb.f0(zsb.v0(i3, vsbVar), 2, -1);
        ttb M = xtb.M(i3);
        setBackground(f0);
        xtb.j(this, f0, null, M, vsbVar);
        gn gnVar = new gn(true, true, true);
        this.a = gnVar;
        gnVar.n(0.35f, 300L, q53.h);
        gnVar.w(gl.M(16.0f));
        gnVar.u(zsb.v0(zsb.E8, vsbVar));
        gnVar.setCallback(this);
        gnVar.q(!ue6.a0);
        if (ue6.a0) {
            gnVar.b = 5;
        }
        TextPaint textPaint = gnVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + gl.M(77.0f));
        this.n = max;
        gnVar.N = max;
        w87 w87Var = new w87((byte) 0);
        o69 o69Var = new o69(i, gl.M(24.0f), gl.M(24.0f));
        w87Var.c = o69Var;
        o69Var.M(this);
        o69Var.E(true);
        o69Var.h = true;
        o69Var.F(0);
        o69 o69Var2 = new o69(i2, gl.M(24.0f), gl.M(24.0f));
        w87Var.d = o69Var2;
        o69Var2.M(this);
        o69Var2.E(true);
        o69Var2.h = true;
        o69Var2.F(0);
        w87Var.e = o69Var;
        this.c = w87Var;
        xtb.x(this, w87Var, zsb.F8, vsbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        o69 o69Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !ue6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        gn gnVar = this.a;
        gnVar.t(str, z3, true);
        w87 w87Var = this.c;
        o69 o69Var2 = (o69) w87Var.d;
        o69 o69Var3 = (o69) w87Var.c;
        w87Var.b = z;
        if (z2) {
            if (z) {
                o69Var = o69Var3;
            } else {
                o69Var = o69Var2;
            }
            w87Var.e = o69Var;
            o69Var3.H(0);
            o69Var2.H(0);
            ((o69) w87Var.e).start();
        } else {
            if (z) {
                o69Var2 = o69Var3;
            }
            w87Var.e = o69Var2;
            o69Var2.H(o69Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(gnVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.E8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = ue6.a0;
        gn gnVar = this.a;
        w87 w87Var = this.c;
        if (z) {
            w87Var.setBounds(getMeasuredWidth() - gl.M(41.0f), vo8.D(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - gl.M(17.0f), (gl.M(24.0f) + getMeasuredHeight()) / 2);
            gnVar.setBounds(0, 0, getMeasuredWidth() - gl.M(59.0f), getMeasuredHeight());
        } else {
            w87Var.setBounds(gl.M(17.0f), vo8.D(24.0f, getMeasuredHeight(), 2), gl.M(41.0f), (gl.M(24.0f) + getMeasuredHeight()) / 2);
            gnVar.setBounds(gl.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        gnVar.draw(canvas);
        w87Var.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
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
            gn gnVar = this.a;
            if (gnVar != null) {
                gnVar.u(zsb.v0(zsb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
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
