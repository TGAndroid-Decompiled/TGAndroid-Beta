package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class v97 extends View implements ptb {
    public final un a;
    public final stb b;
    public final r97 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public v97(Context context, int i, String str, int i2, String str2, stb stbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = stbVar;
        int i3 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i3, stbVar), 2, -1);
        qub M = uub.M(i3);
        setBackground(f0);
        uub.j(this, f0, null, M, stbVar);
        un unVar = new un(true, true, true);
        this.a = unVar;
        unVar.n(0.35f, 300L, k63.h);
        unVar.w(pl.M(16.0f));
        unVar.u(wtb.v0(wtb.E8, stbVar));
        unVar.setCallback(this);
        unVar.q(!qf6.a0);
        if (qf6.a0) {
            unVar.b = 5;
        }
        TextPaint textPaint = unVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + pl.M(77.0f));
        this.n = max;
        unVar.N = max;
        r97 r97Var = new r97((byte) 0);
        l79 l79Var = new l79(i, pl.M(24.0f), pl.M(24.0f));
        r97Var.c = l79Var;
        l79Var.N(this);
        l79Var.F(true);
        l79Var.h = true;
        l79Var.G(0);
        l79 l79Var2 = new l79(i2, pl.M(24.0f), pl.M(24.0f));
        r97Var.d = l79Var2;
        l79Var2.N(this);
        l79Var2.F(true);
        l79Var2.h = true;
        l79Var2.G(0);
        r97Var.e = l79Var;
        this.c = r97Var;
        uub.x(this, r97Var, wtb.F8, stbVar, PorterDuff.Mode.SRC_IN);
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
        if (z2 && !qf6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        un unVar = this.a;
        unVar.t(str, z3, true);
        r97 r97Var = this.c;
        l79 l79Var2 = (l79) r97Var.d;
        l79 l79Var3 = (l79) r97Var.c;
        r97Var.b = z;
        if (z2) {
            if (z) {
                l79Var = l79Var3;
            } else {
                l79Var = l79Var2;
            }
            r97Var.e = l79Var;
            l79Var3.I(0);
            l79Var2.I(0);
            ((l79) r97Var.e).start();
        } else {
            if (z) {
                l79Var2 = l79Var3;
            }
            r97Var.e = l79Var2;
            l79Var2.I(l79Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(unVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.E8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = qf6.a0;
        un unVar = this.a;
        r97 r97Var = this.c;
        if (z) {
            r97Var.setBounds(getMeasuredWidth() - pl.M(41.0f), op8.D(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - pl.M(17.0f), (pl.M(24.0f) + getMeasuredHeight()) / 2);
            unVar.setBounds(0, 0, getMeasuredWidth() - pl.M(59.0f), getMeasuredHeight());
        } else {
            r97Var.setBounds(pl.M(17.0f), op8.D(24.0f, getMeasuredHeight(), 2), pl.M(41.0f), (pl.M(24.0f) + getMeasuredHeight()) / 2);
            unVar.setBounds(pl.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        unVar.draw(canvas);
        r97Var.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, mode), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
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
            un unVar = this.a;
            if (unVar != null) {
                unVar.u(wtb.v0(wtb.E8, this.b));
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
