package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
public final class lya extends View implements tue {
    public final yf0 a;
    public final jya b;
    public final un c;
    public boolean d;
    public kya e;
    public boolean f;
    public boolean h;

    public lya(Context context) {
        super(context);
        ?? obj = new Object();
        obj.c = -16777216;
        obj.d = -1;
        this.b = obj;
        un unVar = new un(new iya(this, (byte) 0), 380L, t43.h);
        this.c = unVar;
        yf0 yf0Var = new yf0(context);
        this.a = yf0Var;
        yf0Var.setCallback(this);
        this.d = false;
        unVar.f(false, 0.0f);
        a();
    }

    public final void a() {
        boolean z;
        if (this.h && this.f) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.c.e(z);
        setEnabled(this.d);
        setClickable(this.d);
        invalidate();
    }

    public float getVisibilityFactor() {
        return this.c.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.getClass();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.getClass();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float e = this.c.e(this.d);
        int E = qp8.E(24.0f, getMeasuredWidth(), 2);
        canvas.save();
        canvas.translate(E, (getMeasuredHeight() - pm.M(24.0f)) / 2);
        canvas.scale(e, e, 0.0f, pm.M(12.0f));
        int M = pm.M(24.0f);
        int M2 = pm.M(24.0f);
        yf0 yf0Var = this.a;
        yf0Var.setBounds(0, 0, M, M2);
        jya jyaVar = this.b;
        int i = jyaVar.c;
        if (yf0Var.f != i) {
            yf0Var.f = i;
            if (yf0Var.c != null) {
                yf0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                yf0Var.invalidateSelf();
            }
        }
        int i2 = jyaVar.d;
        if (yf0Var.e != i2) {
            yf0Var.e = i2;
            Drawable drawable = yf0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                yf0Var.invalidateSelf();
            }
        }
        int i3 = jyaVar.c | (-16777216);
        if (yf0Var.h != i3) {
            yf0Var.h = i3;
            yf0Var.b.v(i3, false);
            yf0Var.invalidateSelf();
        }
        yf0Var.draw(canvas);
        canvas.restore();
    }

    public void set(dyc dycVar) {
        boolean z;
        String str;
        int i;
        int b;
        if (dycVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        a();
        if (dycVar == null) {
            return;
        }
        int i2 = dycVar.level;
        yf0 yf0Var = this.a;
        if (yf0Var.r != i2 || yf0Var.c == null || yf0Var.d == null) {
            wo woVar = yf0Var.b;
            if (i2 >= 0) {
                str = Integer.toString(i2);
            } else {
                str = "!";
            }
            woVar.t(str, true, true);
            yf0Var.r = i2;
            if (i2 < 0) {
                b = 18;
            } else {
                if (i2 <= 10) {
                    i = i2 - 1;
                } else {
                    i = (i2 / 10) + 8;
                }
                b = o3i.b(i, 0, 17);
            }
            Context context = yf0Var.a;
            if (yf0Var.n != b || yf0Var.c == null || yf0Var.d == null) {
                int i3 = b << 1;
                Drawable mutate = context.getResources().getDrawable(yf0.s[i3]).mutate();
                yf0Var.c = mutate;
                int i4 = yf0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i4, mode);
                Drawable mutate2 = context.getResources().getDrawable(yf0.s[i3 + 1]).mutate();
                yf0Var.d = mutate2;
                mutate2.setColorFilter(yf0Var.f, mode);
                yf0Var.n = b;
                Drawable drawable = yf0Var.c;
                if (drawable != null) {
                    drawable.setBounds(yf0Var.getBounds());
                }
                Drawable drawable2 = yf0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(yf0Var.getBounds());
                }
            }
            yf0Var.invalidateSelf();
        }
        setContentDescription(rf6.M0(2131754792, null) + " " + dycVar.level);
        invalidate();
    }

    public void setDelegate(kya kyaVar) {
        this.e = kyaVar;
    }

    public void setParentExpanded(float f) {
        jya jyaVar = this.b;
        jyaVar.e = f;
        jyaVar.a(jyaVar.a);
        invalidate();
    }

    public void setResourcesProvider(wue wueVar) {
        this.b.b = wueVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override
    public final void updateColors() {
        try {
            jya jyaVar = this.b;
            jyaVar.a(jyaVar.a);
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.a) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
