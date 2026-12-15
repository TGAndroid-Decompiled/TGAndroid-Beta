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

    public final void S() {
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

    public final void T(Canvas canvas) {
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

    @Override
    public final void z(AttributeSet attributeSet, int i) {
        super.z(attributeSet, 2130968924);
        rq rqVar = this.r;
        Context context = rqVar.getContext();
        int[] iArr = bb9.g;
        en9 v = en9.v(context, attributeSet, iArr, 2130968924);
        TypedArray typedArray = (TypedArray) v.c;
        vrc.k(rqVar, rqVar.getContext(), iArr, attributeSet, (TypedArray) v.c, 2130968924);
        Drawable p = v.p(0);
        if (p != null) {
            rqVar.setThumb(p);
        }
        Drawable o = v.o(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = o;
        if (o != null) {
            o.setCallback(rqVar);
            o.setLayoutDirection(rqVar.getLayoutDirection());
            if (o.isStateful()) {
                o.setState(rqVar.getDrawableState());
            }
            S();
        }
        rqVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = cu3.b(typedArray.getInt(3, -1), this.x);
            this.E = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = v.m(2);
            this.y = true;
        }
        v.z();
        S();
    }
}
