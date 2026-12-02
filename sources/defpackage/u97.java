package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class u97 extends View implements ptb {
    public final tn a;
    public final stb b;
    public final q97 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public u97(Context context, int i, String str, int i2, String str2, stb stbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = stbVar;
        int i3 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.v0(i3, stbVar), 2, -1);
        rub M = vub.M(i3);
        setBackground(f0);
        vub.j(this, f0, null, M, stbVar);
        tn tnVar = new tn(true, true, true);
        this.a = tnVar;
        tnVar.n(0.35f, 300L, j63.h);
        tnVar.w(ol.M(16.0f));
        tnVar.u(xtb.v0(xtb.E8, stbVar));
        tnVar.setCallback(this);
        tnVar.q(!pf6.a0);
        if (pf6.a0) {
            tnVar.b = 5;
        }
        TextPaint textPaint = tnVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + ol.M(77.0f));
        this.n = max;
        tnVar.N = max;
        q97 q97Var = new q97((byte) 0);
        l79 l79Var = new l79(i, ol.M(24.0f), ol.M(24.0f));
        q97Var.c = l79Var;
        l79Var.M(this);
        l79Var.E(true);
        l79Var.h = true;
        l79Var.F(0);
        l79 l79Var2 = new l79(i2, ol.M(24.0f), ol.M(24.0f));
        q97Var.d = l79Var2;
        l79Var2.M(this);
        l79Var2.E(true);
        l79Var2.h = true;
        l79Var2.F(0);
        q97Var.e = l79Var;
        this.c = q97Var;
        vub.x(this, q97Var, xtb.F8, stbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        l79 l79Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !pf6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        tn tnVar = this.a;
        tnVar.t(str, z3, true);
        q97 q97Var = this.c;
        l79 l79Var2 = (l79) q97Var.d;
        l79 l79Var3 = (l79) q97Var.c;
        q97Var.b = z;
        if (z2) {
            if (z) {
                l79Var = l79Var3;
            } else {
                l79Var = l79Var2;
            }
            q97Var.e = l79Var;
            l79Var3.H(0);
            l79Var2.H(0);
            ((l79) q97Var.e).start();
        } else {
            if (z) {
                l79Var2 = l79Var3;
            }
            q97Var.e = l79Var2;
            l79Var2.H(l79Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(tnVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.E8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = pf6.a0;
        tn tnVar = this.a;
        q97 q97Var = this.c;
        if (z) {
            q97Var.setBounds(getMeasuredWidth() - ol.M(41.0f), op8.D(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - ol.M(17.0f), (ol.M(24.0f) + getMeasuredHeight()) / 2);
            tnVar.setBounds(0, 0, getMeasuredWidth() - ol.M(59.0f), getMeasuredHeight());
        } else {
            q97Var.setBounds(ol.M(17.0f), op8.D(24.0f, getMeasuredHeight(), 2), ol.M(41.0f), (ol.M(24.0f) + getMeasuredHeight()) / 2);
            tnVar.setBounds(ol.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        tnVar.draw(canvas);
        q97Var.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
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
            tn tnVar = this.a;
            if (tnVar != null) {
                tnVar.u(xtb.v0(xtb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
