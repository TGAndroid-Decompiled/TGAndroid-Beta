package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
public final class tq extends yk2 {
    public boolean H;
    public final sq r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public tq(sq sqVar) {
        super(sqVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.H = false;
        this.r = sqVar;
    }

    @Override
    public final void M(AttributeSet attributeSet, int i) {
        super.M(attributeSet, 2130968924);
        sq sqVar = this.r;
        Context context = sqVar.getContext();
        int[] iArr = wh9.g;
        e29 T = e29.T(context, attributeSet, iArr, 2130968924);
        TypedArray typedArray = (TypedArray) T.c;
        c2d.k(sqVar, sqVar.getContext(), iArr, attributeSet, (TypedArray) T.c, 2130968924);
        Drawable H = T.H(0);
        if (H != null) {
            sqVar.setThumb(H);
        }
        Drawable G = T.G(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = G;
        if (G != null) {
            G.setCallback(sqVar);
            G.setLayoutDirection(sqVar.getLayoutDirection());
            if (G.isStateful()) {
                G.setState(sqVar.getDrawableState());
            }
            g0();
        }
        sqVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = sw3.b(typedArray.getInt(3, -1), this.x);
            this.H = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = T.D(2);
            this.y = true;
        }
        T.X();
        g0();
    }

    public final void g0() {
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

    public final void h0(Canvas canvas) {
        sq sqVar;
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
                float width = ((sqVar.getWidth() - sqVar.getPaddingLeft()) - sqVar.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(sqVar.getPaddingLeft(), sqVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.s.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
