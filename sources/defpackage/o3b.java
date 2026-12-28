package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
public final class o3b extends View implements tie {
    public final eg0 a;
    public final m3b b;
    public final sn c;
    public boolean d;
    public n3b e;
    public boolean f;
    public boolean h;

    public o3b(Context context) {
        super(context);
        ?? obj = new Object();
        obj.c = -16777216;
        obj.d = -1;
        this.b = obj;
        sn snVar = new sn(new l3b(this, (byte) 0), 380L, h63.h);
        this.c = snVar;
        eg0 eg0Var = new eg0(context);
        this.a = eg0Var;
        eg0Var.setCallback(this);
        this.d = false;
        snVar.f(false, 0.0f);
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
        int E = vs8.E(24.0f, getMeasuredWidth(), 2);
        canvas.save();
        canvas.translate(E, (getMeasuredHeight() - nm.M(24.0f)) / 2);
        canvas.scale(e, e, 0.0f, nm.M(12.0f));
        int M = nm.M(24.0f);
        int M2 = nm.M(24.0f);
        eg0 eg0Var = this.a;
        eg0Var.setBounds(0, 0, M, M2);
        m3b m3bVar = this.b;
        int i = m3bVar.c;
        if (eg0Var.f != i) {
            eg0Var.f = i;
            if (eg0Var.c != null) {
                eg0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                eg0Var.invalidateSelf();
            }
        }
        int i2 = m3bVar.d;
        if (eg0Var.e != i2) {
            eg0Var.e = i2;
            Drawable drawable = eg0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                eg0Var.invalidateSelf();
            }
        }
        int i3 = m3bVar.c | (-16777216);
        if (eg0Var.h != i3) {
            eg0Var.h = i3;
            eg0Var.b.v(i3, false);
            eg0Var.invalidateSelf();
        }
        eg0Var.draw(canvas);
        canvas.restore();
    }

    public void set(oqc oqcVar) {
        boolean z;
        String str;
        int i;
        int b;
        if (oqcVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        a();
        if (oqcVar == null) {
            return;
        }
        int i2 = oqcVar.level;
        eg0 eg0Var = this.a;
        if (eg0Var.r != i2 || eg0Var.c == null || eg0Var.d == null) {
            uo uoVar = eg0Var.b;
            if (i2 >= 0) {
                str = Integer.toString(i2);
            } else {
                str = "!";
            }
            uoVar.t(str, true, true);
            eg0Var.r = i2;
            if (i2 < 0) {
                b = 18;
            } else {
                if (i2 <= 10) {
                    i = i2 - 1;
                } else {
                    i = (i2 / 10) + 8;
                }
                b = trh.b(i, 0, 17);
            }
            Context context = eg0Var.a;
            if (eg0Var.n != b || eg0Var.c == null || eg0Var.d == null) {
                int i3 = b << 1;
                Drawable mutate = context.getResources().getDrawable(eg0.s[i3]).mutate();
                eg0Var.c = mutate;
                int i4 = eg0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i4, mode);
                Drawable mutate2 = context.getResources().getDrawable(eg0.s[i3 + 1]).mutate();
                eg0Var.d = mutate2;
                mutate2.setColorFilter(eg0Var.f, mode);
                eg0Var.n = b;
                Drawable drawable = eg0Var.c;
                if (drawable != null) {
                    drawable.setBounds(eg0Var.getBounds());
                }
                Drawable drawable2 = eg0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(eg0Var.getBounds());
                }
            }
            eg0Var.invalidateSelf();
        }
        setContentDescription(ki6.M0(2131754792, null) + " " + oqcVar.level);
        invalidate();
    }

    public void setDelegate(n3b n3bVar) {
        this.e = n3bVar;
    }

    public void setParentExpanded(float f) {
        m3b m3bVar = this.b;
        m3bVar.e = f;
        m3bVar.a(m3bVar.a);
        invalidate();
    }

    public void setResourcesProvider(wie wieVar) {
        this.b.b = wieVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override
    public final void updateColors() {
        try {
            m3b m3bVar = this.b;
            m3bVar.a(m3bVar.a);
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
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
