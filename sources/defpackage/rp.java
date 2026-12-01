package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
public final class rp extends ni2 {
    public boolean E;
    public final qp r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public rp(qp qpVar) {
        super(qpVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.E = false;
        this.r = qpVar;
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
        qp qpVar;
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
                float width = ((qpVar.getWidth() - qpVar.getPaddingLeft()) - qpVar.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(qpVar.getPaddingLeft(), qpVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.s.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    @Override
    public final void z(AttributeSet attributeSet, int i) {
        super.z(attributeSet, 2130968924);
        qp qpVar = this.r;
        Context context = qpVar.getContext();
        int[] iArr = o69.g;
        is9 s = is9.s(context, attributeSet, iArr, 2130968924);
        TypedArray typedArray = (TypedArray) s.c;
        pmc.k(qpVar, qpVar.getContext(), iArr, attributeSet, (TypedArray) s.c, 2130968924);
        Drawable l = s.l(0);
        if (l != null) {
            qpVar.setThumb(l);
        }
        Drawable k = s.k(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = k;
        if (k != null) {
            k.setCallback(qpVar);
            k.setLayoutDirection(qpVar.getLayoutDirection());
            if (k.isStateful()) {
                k.setState(qpVar.getDrawableState());
            }
            V();
        }
        qpVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = js3.b(typedArray.getInt(3, -1), this.x);
            this.E = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = s.j(2);
            this.y = true;
        }
        s.x();
        V();
    }
}
