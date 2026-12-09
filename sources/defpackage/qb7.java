package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
public final class qb7 extends View implements fwb {
    public final ho a;
    public final iwb b;
    public final mb7 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public qb7(Context context, int i, String str, int i2, String str2, iwb iwbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = iwbVar;
        int i3 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i3, iwbVar), 2, -1);
        hxb M = lxb.M(i3);
        setBackground(f0);
        lxb.j(this, f0, null, M, iwbVar);
        ho hoVar = new ho(true, true, true);
        this.a = hoVar;
        hoVar.n(0.35f, 300L, t63.h);
        hoVar.w(bm.M(16.0f));
        hoVar.u(nwb.w0(nwb.E8, iwbVar));
        hoVar.setCallback(this);
        hoVar.q(!kh6.a0);
        if (kh6.a0) {
            hoVar.b = 5;
        }
        TextPaint textPaint = hoVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + bm.M(77.0f));
        this.n = max;
        hoVar.N = max;
        mb7 mb7Var = new mb7((byte) 0);
        ia9 ia9Var = new ia9(i, bm.M(24.0f), bm.M(24.0f));
        mb7Var.c = ia9Var;
        ia9Var.N(this);
        ia9Var.F(true);
        ia9Var.h = true;
        ia9Var.G(0);
        ia9 ia9Var2 = new ia9(i2, bm.M(24.0f), bm.M(24.0f));
        mb7Var.d = ia9Var2;
        ia9Var2.N(this);
        ia9Var2.F(true);
        ia9Var2.h = true;
        ia9Var2.G(0);
        mb7Var.e = ia9Var;
        this.c = mb7Var;
        lxb.x(this, mb7Var, nwb.F8, iwbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        String str;
        boolean z3;
        ia9 ia9Var;
        if (!this.d && z == this.e) {
            return;
        }
        this.e = z;
        if (z) {
            str = this.f;
        } else {
            str = this.h;
        }
        if (z2 && !kh6.a0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ho hoVar = this.a;
        hoVar.t(str, z3, true);
        mb7 mb7Var = this.c;
        ia9 ia9Var2 = (ia9) mb7Var.d;
        ia9 ia9Var3 = (ia9) mb7Var.c;
        mb7Var.b = z;
        if (z2) {
            if (z) {
                ia9Var = ia9Var3;
            } else {
                ia9Var = ia9Var2;
            }
            mb7Var.e = ia9Var;
            ia9Var3.I(0);
            ia9Var2.I(0);
            ((ia9) mb7Var.e).start();
        } else {
            if (z) {
                ia9Var2 = ia9Var3;
            }
            mb7Var.e = ia9Var2;
            ia9Var2.I(ia9Var2.e[0] - 1);
        }
        this.d = false;
        setContentDescription(hoVar.i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.E8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = kh6.a0;
        ho hoVar = this.a;
        mb7 mb7Var = this.c;
        if (z) {
            mb7Var.setBounds(getMeasuredWidth() - bm.M(41.0f), js8.E(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - bm.M(17.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            hoVar.setBounds(0, 0, getMeasuredWidth() - bm.M(59.0f), getMeasuredHeight());
        } else {
            mb7Var.setBounds(bm.M(17.0f), js8.E(24.0f, getMeasuredHeight(), 2), bm.M(41.0f), (bm.M(24.0f) + getMeasuredHeight()) / 2);
            hoVar.setBounds(bm.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        hoVar.draw(canvas);
        mb7Var.draw(canvas);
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
            ho hoVar = this.a;
            if (hoVar != null) {
                hoVar.u(nwb.w0(nwb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
