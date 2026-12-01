package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class a97 extends View implements xsb {
    public final gn a;
    public final atb b;
    public final w87 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public a97(Context context, int i, String str, int i2, String str2, atb atbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = atbVar;
        int i3 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i3, atbVar), 2, -1);
        ytb M = cub.M(i3);
        setBackground(f0);
        cub.j(this, f0, null, M, atbVar);
        gn gnVar = new gn(true, true, true);
        this.a = gnVar;
        gnVar.n(0.35f, 300L, q53.h);
        gnVar.w(gl.M(16.0f));
        gnVar.u(etb.v0(etb.E8, atbVar));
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
        t69 t69Var = new t69(i, gl.M(24.0f), gl.M(24.0f));
        w87Var.c = t69Var;
        t69Var.M(this);
        t69Var.E(true);
        t69Var.h = true;
        t69Var.F(0);
        t69 t69Var2 = new t69(i2, gl.M(24.0f), gl.M(24.0f));
        w87Var.d = t69Var2;
        t69Var2.M(this);
        t69Var2.E(true);
        t69Var2.h = true;
        t69Var2.F(0);
        w87Var.e = t69Var;
        this.c = w87Var;
        cub.x(this, w87Var, etb.F8, atbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        t69 t69Var;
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
        t69 t69Var2 = (t69) w87Var.d;
        t69 t69Var3 = (t69) w87Var.c;
        w87Var.b = z;
        if (z2) {
            if (z) {
                t69Var = t69Var3;
            } else {
                t69Var = t69Var2;
            }
            w87Var.e = t69Var;
            t69Var3.H(0);
            t69Var2.H(0);
            ((t69) w87Var.e).start();
        } else {
            if (z) {
                t69Var2 = t69Var3;
            }
            w87Var.e = t69Var2;
            t69Var2.H(t69Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(gnVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.E8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = ue6.a0;
        gn gnVar = this.a;
        w87 w87Var = this.c;
        if (z) {
            w87Var.setBounds(getMeasuredWidth() - gl.M(41.0f), zo8.D(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - gl.M(17.0f), (gl.M(24.0f) + getMeasuredHeight()) / 2);
            gnVar.setBounds(0, 0, getMeasuredWidth() - gl.M(59.0f), getMeasuredHeight());
        } else {
            w87Var.setBounds(gl.M(17.0f), zo8.D(24.0f, getMeasuredHeight(), 2), gl.M(41.0f), (gl.M(24.0f) + getMeasuredHeight()) / 2);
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
                gnVar.u(etb.v0(etb.E8, this.b));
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
