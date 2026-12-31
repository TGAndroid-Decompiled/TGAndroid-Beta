package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
public final class gr extends uh2 {
    public boolean H;
    public final fr r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public gr(fr frVar) {
        super(frVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.H = false;
        this.r = frVar;
    }

    public final void A0() {
        Drawable drawable = this.s;
        if (drawable != null) {
            if (this.y || this.H) {
                Drawable mutate = drawable.mutate();
                this.s = mutate;
                if (this.y) {
                    mutate.setTintList(this.w);
                }
                if (this.H) {
                    this.s.setTintMode(this.x);
                }
                if (this.s.isStateful()) {
                    this.s.setState(this.r.getDrawableState());
                }
            }
        }
    }

    public final void B0(Canvas canvas) {
        fr frVar;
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
                float width = ((frVar.getWidth() - frVar.getPaddingLeft()) - frVar.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(frVar.getPaddingLeft(), frVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.s.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    @Override
    public final void e0(AttributeSet attributeSet, int i) {
        super.e0(attributeSet, 2130968924);
        fr frVar = this.r;
        Context context = frVar.getContext();
        int[] iArr = v69.g;
        c27 I = c27.I(context, attributeSet, iArr, 2130968924);
        TypedArray typedArray = (TypedArray) I.c;
        fqf.k(frVar, frVar.getContext(), iArr, attributeSet, (TypedArray) I.c, 2130968924);
        Drawable D = I.D(0);
        if (D != null) {
            frVar.setThumb(D);
        }
        Drawable B = I.B(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = B;
        if (B != null) {
            B.setCallback(frVar);
            B.setLayoutDirection(frVar.getLayoutDirection());
            if (B.isStateful()) {
                B.setState(frVar.getDrawableState());
            }
            A0();
        }
        frVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = dt3.b(typedArray.getInt(3, -1), this.x);
            this.H = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = I.A(2);
            this.y = true;
        }
        I.N();
        A0();
    }
}
