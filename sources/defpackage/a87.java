package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class a87 extends View implements qrb {
    public final hn a;
    public final trb b;
    public final w77 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public a87(Context context, int i, String str, int i2, String str2, trb trbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = trbVar;
        int i3 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i3, trbVar), 2, -1);
        rsb M = vsb.M(i3);
        setBackground(f0);
        vsb.j(this, f0, null, M, trbVar);
        hn hnVar = new hn(true, true, true);
        this.a = hnVar;
        hnVar.n(0.35f, 300L, v43.h);
        hnVar.w(hl.M(16.0f));
        hnVar.u(xrb.v0(xrb.E8, trbVar));
        hnVar.setCallback(this);
        hnVar.q(!xd6.a0);
        if (xd6.a0) {
            hnVar.b = 5;
        }
        TextPaint textPaint = hnVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + hl.M(77.0f));
        this.n = max;
        hnVar.N = max;
        w77 w77Var = new w77((byte) 0);
        p59 p59Var = new p59(i, hl.M(24.0f), hl.M(24.0f));
        w77Var.c = p59Var;
        p59Var.M(this);
        p59Var.E(true);
        p59Var.h = true;
        p59Var.F(0);
        p59 p59Var2 = new p59(i2, hl.M(24.0f), hl.M(24.0f));
        w77Var.d = p59Var2;
        p59Var2.M(this);
        p59Var2.E(true);
        p59Var2.h = true;
        p59Var2.F(0);
        w77Var.e = p59Var;
        this.c = w77Var;
        vsb.x(this, w77Var, xrb.F8, trbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        p59 p59Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !xd6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        hn hnVar = this.a;
        hnVar.t(str, z3, true);
        w77 w77Var = this.c;
        p59 p59Var2 = (p59) w77Var.d;
        p59 p59Var3 = (p59) w77Var.c;
        w77Var.b = z;
        if (z2) {
            if (z) {
                p59Var = p59Var3;
            } else {
                p59Var = p59Var2;
            }
            w77Var.e = p59Var;
            p59Var3.H(0);
            p59Var2.H(0);
            ((p59) w77Var.e).start();
        } else {
            if (z) {
                p59Var2 = p59Var3;
            }
            w77Var.e = p59Var2;
            p59Var2.H(p59Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(hnVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.E8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = xd6.a0;
        hn hnVar = this.a;
        w77 w77Var = this.c;
        if (z) {
            w77Var.setBounds(getMeasuredWidth() - hl.M(41.0f), tn8.D(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - hl.M(17.0f), (hl.M(24.0f) + getMeasuredHeight()) / 2);
            hnVar.setBounds(0, 0, getMeasuredWidth() - hl.M(59.0f), getMeasuredHeight());
        } else {
            w77Var.setBounds(hl.M(17.0f), tn8.D(24.0f, getMeasuredHeight(), 2), hl.M(41.0f), (hl.M(24.0f) + getMeasuredHeight()) / 2);
            hnVar.setBounds(hl.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        hnVar.draw(canvas);
        w77Var.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824));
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
            hn hnVar = this.a;
            if (hnVar != null) {
                hnVar.u(xrb.v0(xrb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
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
