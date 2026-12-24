package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class gd7 extends View implements h0c {
    public final io a;
    public final k0c b;
    public final cd7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public gd7(Context context, int i, String str, int i2, String str2, k0c k0cVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = k0cVar;
        int i3 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i3, k0cVar), 2, -1);
        n1c M = r1c.M(i3);
        setBackground(d0);
        r1c.j(this, d0, null, M, k0cVar);
        io ioVar = new io(true, true, true);
        this.a = ioVar;
        ioVar.n(0.35f, 300L, a73.h);
        ioVar.w(bm.M(16.0f));
        ioVar.u(p0c.u0(p0c.y8, k0cVar));
        ioVar.setCallback(this);
        ioVar.q(!wi6.a0);
        if (wi6.a0) {
            ioVar.b = 5;
        }
        TextPaint textPaint = ioVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + bm.M(77.0f));
        this.n = max;
        ioVar.N = max;
        cd7 cd7Var = new cd7((byte) 0);
        cd9 cd9Var = new cd9(i, bm.M(24.0f), bm.M(24.0f));
        cd7Var.c = cd9Var;
        cd9Var.N(this);
        cd9Var.F(true);
        cd9Var.h = true;
        cd9Var.G(0);
        cd9 cd9Var2 = new cd9(i2, bm.M(24.0f), bm.M(24.0f));
        cd7Var.d = cd9Var2;
        cd9Var2.N(this);
        cd9Var2.F(true);
        cd9Var2.h = true;
        cd9Var2.G(0);
        cd7Var.e = cd9Var;
        this.c = cd7Var;
        r1c.x(this, cd7Var, p0c.z8, k0cVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        cd9 cd9Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !wi6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        io ioVar = this.a;
        ioVar.t(str, z3, true);
        cd7 cd7Var = this.c;
        cd9 cd9Var2 = (cd9) cd7Var.d;
        cd9 cd9Var3 = (cd9) cd7Var.c;
        cd7Var.b = z;
        if (z2) {
            if (z) {
                cd9Var = cd9Var3;
            } else {
                cd9Var = cd9Var2;
            }
            cd7Var.e = cd9Var;
            cd9Var3.I(0);
            cd9Var2.I(0);
            ((cd9) cd7Var.e).start();
        } else {
            if (z) {
                cd9Var2 = cd9Var3;
            }
            cd7Var.e = cd9Var2;
            cd9Var2.I(cd9Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(ioVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.y8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = wi6.a0;
        io ioVar = this.a;
        cd7 cd7Var = this.c;
        if (z) {
            cd7Var.setBounds(getMeasuredWidth() - bm.M(41.0f), vu8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - bm.M(17.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(0, 0, getMeasuredWidth() - bm.M(59.0f), getMeasuredHeight());
        } else {
            cd7Var.setBounds(bm.M(17.0f), vu8.E(24.0f, getMeasuredHeight(), 2), bm.M(41.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            ioVar.setBounds(bm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        ioVar.draw(canvas);
        cd7Var.draw(canvas);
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
                ioVar.u(p0c.u0(p0c.y8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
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
