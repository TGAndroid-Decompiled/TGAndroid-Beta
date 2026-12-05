package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
public final class fq extends aj2 {
    public boolean E;
    public final eq r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public fq(eq eqVar) {
        super(eqVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.E = false;
        this.r = eqVar;
    }

    @Override
    public final void E(AttributeSet attributeSet, int i) {
        super.E(attributeSet, 2130968924);
        eq eqVar = this.r;
        Context context = eqVar.getContext();
        int[] iArr = p89.g;
        du9 u = du9.u(context, attributeSet, iArr, 2130968924);
        TypedArray typedArray = (TypedArray) u.c;
        zoc.k(eqVar, eqVar.getContext(), iArr, attributeSet, (TypedArray) u.c, 2130968924);
        Drawable n = u.n(0);
        if (n != null) {
            eqVar.setThumb(n);
        }
        Drawable l = u.l(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = l;
        if (l != null) {
            l.setCallback(eqVar);
            l.setLayoutDirection(eqVar.getLayoutDirection());
            if (l.isStateful()) {
                l.setState(eqVar.getDrawableState());
            }
            V();
        }
        eqVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = ft3.b(typedArray.getInt(3, -1), this.x);
            this.E = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = u.j(2);
            this.y = true;
        }
        u.x();
        V();
    }

    public final void V() {
        Drawable drawable = this.s;
        if (drawable != null) {
            if (this.y || this.E) {
                Drawable mutate = drawable.mutate();
                this.s = mutate;
                if (this.y) {
                    mutate.setTintList(this.w);
                }
                if (this.E) {
                    this.s.setTintMode(this.x);
                }
                if (this.s.isStateful()) {
                    this.s.setState(this.r.getDrawableState());
                }
            }
        }
    }

    public final void W(Canvas canvas) {
        eq eqVar;
        int i;
        if (this.s != null) {
            int max = this.r.getMax();
            int i2 = 1;
            if (max > 1) {
                int intrinsicWidth = this.s.getIntrinsicWidth();
                int intrinsicHeight = this.s.getIntrinsicHeight();
                if (intrinsicWidth >= 0) {
                    i = intrinsicWidth / 2;
                } else {
                    i = 1;
                }
                if (intrinsicHeight >= 0) {
                    i2 = intrinsicHeight / 2;
                }
                this.s.setBounds(-i, -i2, i, i2);
                float width = ((eqVar.getWidth() - eqVar.getPaddingLeft()) - eqVar.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(eqVar.getPaddingLeft(), eqVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.s.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
