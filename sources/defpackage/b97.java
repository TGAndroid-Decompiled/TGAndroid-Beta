package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class b97 extends View implements vsb {
    public final gn a;
    public final ysb b;
    public final x87 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public b97(Context context, int i, String str, int i2, String str2, ysb ysbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = ysbVar;
        int i3 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i3, ysbVar), 2, -1);
        wtb M = aub.M(i3);
        setBackground(f0);
        aub.j(this, f0, null, M, ysbVar);
        gn gnVar = new gn(true, true, true);
        this.a = gnVar;
        gnVar.n(0.35f, 300L, q53.h);
        gnVar.w(gl.M(16.0f));
        gnVar.u(ctb.v0(ctb.E8, ysbVar));
        gnVar.setCallback(this);
        gnVar.q(!ve6.a0);
        if (ve6.a0) {
            gnVar.b = 5;
        }
        TextPaint textPaint = gnVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + gl.M(77.0f));
        this.n = max;
        gnVar.N = max;
        x87 x87Var = new x87((byte) 0);
        r69 r69Var = new r69(i, gl.M(24.0f), gl.M(24.0f));
        x87Var.c = r69Var;
        r69Var.M(this);
        r69Var.E(true);
        r69Var.h = true;
        r69Var.F(0);
        r69 r69Var2 = new r69(i2, gl.M(24.0f), gl.M(24.0f));
        x87Var.d = r69Var2;
        r69Var2.M(this);
        r69Var2.E(true);
        r69Var2.h = true;
        r69Var2.F(0);
        x87Var.e = r69Var;
        this.c = x87Var;
        aub.x(this, x87Var, ctb.F8, ysbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        r69 r69Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !ve6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        gn gnVar = this.a;
        gnVar.t(str, z3, true);
        x87 x87Var = this.c;
        r69 r69Var2 = (r69) x87Var.d;
        r69 r69Var3 = (r69) x87Var.c;
        x87Var.b = z;
        if (z2) {
            if (z) {
                r69Var = r69Var3;
            } else {
                r69Var = r69Var2;
            }
            x87Var.e = r69Var;
            r69Var3.H(0);
            r69Var2.H(0);
            ((r69) x87Var.e).start();
        } else {
            if (z) {
                r69Var2 = r69Var3;
            }
            x87Var.e = r69Var2;
            r69Var2.H(r69Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(gnVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.E8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = ve6.a0;
        gn gnVar = this.a;
        x87 x87Var = this.c;
        if (z) {
            x87Var.setBounds(getMeasuredWidth() - gl.M(41.0f), yo8.D(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - gl.M(17.0f), (gl.M(24.0f) + getMeasuredHeight()) / 2);
            gnVar.setBounds(0, 0, getMeasuredWidth() - gl.M(59.0f), getMeasuredHeight());
        } else {
            x87Var.setBounds(gl.M(17.0f), yo8.D(24.0f, getMeasuredHeight(), 2), gl.M(41.0f), (gl.M(24.0f) + getMeasuredHeight()) / 2);
            gnVar.setBounds(gl.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        gnVar.draw(canvas);
        x87Var.draw(canvas);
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
                gnVar.u(ctb.v0(ctb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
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
