package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
public final class rr extends sl2 {
    public boolean H;
    public final qr r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public rr(qr qrVar) {
        super(qrVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.H = false;
        this.r = qrVar;
    }

    @Override
    public final void W(AttributeSet attributeSet, int i) {
        super.W(attributeSet, 2130968924);
        qr qrVar = this.r;
        Context context = qrVar.getContext();
        int[] iArr = lj9.g;
        sh8 T = sh8.T(context, attributeSet, iArr, 2130968924);
        TypedArray typedArray = (TypedArray) T.c;
        sne.k(qrVar, qrVar.getContext(), iArr, attributeSet, (TypedArray) T.c, 2130968924);
        Drawable L = T.L(0);
        if (L != null) {
            qrVar.setThumb(L);
        }
        Drawable J = T.J(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = J;
        if (J != null) {
            J.setCallback(qrVar);
            J.setLayoutDirection(qrVar.getLayoutDirection());
            if (J.isStateful()) {
                J.setState(qrVar.getDrawableState());
            }
            h0();
        }
        qrVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = tx3.b(typedArray.getInt(3, -1), this.x);
            this.H = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = T.H(2);
            this.y = true;
        }
        T.X();
        h0();
    }

    public final void h0() {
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

    public final void i0(Canvas canvas) {
        qr qrVar;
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
                float width = ((qrVar.getWidth() - qrVar.getPaddingLeft()) - qrVar.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(qrVar.getPaddingLeft(), qrVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.s.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
