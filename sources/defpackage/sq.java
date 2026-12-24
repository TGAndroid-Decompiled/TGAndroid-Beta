package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
public final class sq extends vj2 {
    public boolean E;
    public final rq r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public sq(rq rqVar) {
        super(rqVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.E = false;
        this.r = rqVar;
    }

    @Override
    public final void O(AttributeSet attributeSet, int i) {
        super.O(attributeSet, 2130968924);
        rq rqVar = this.r;
        Context context = rqVar.getContext();
        int[] iArr = wc9.g;
        on9 G = on9.G(context, attributeSet, iArr, 2130968924);
        TypedArray typedArray = (TypedArray) G.c;
        cvc.k(rqVar, rqVar.getContext(), iArr, attributeSet, (TypedArray) G.c, 2130968924);
        Drawable x = G.x(0);
        if (x != null) {
            rqVar.setThumb(x);
        }
        Drawable u = G.u(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = u;
        if (u != null) {
            u.setCallback(rqVar);
            u.setLayoutDirection(rqVar.getLayoutDirection());
            if (u.isStateful()) {
                u.setState(rqVar.getDrawableState());
            }
            g0();
        }
        rqVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = fu3.b(typedArray.getInt(3, -1), this.x);
            this.E = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = G.s(2);
            this.y = true;
        }
        G.M();
        g0();
    }

    public final void g0() {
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

    public final void h0(Canvas canvas) {
        rq rqVar;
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
                float width = ((rqVar.getWidth() - rqVar.getPaddingLeft()) - rqVar.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(rqVar.getPaddingLeft(), rqVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.s.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
