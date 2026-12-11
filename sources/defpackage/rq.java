package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
public final class rq extends jj2 {
    public boolean E;
    public final qq r;
    public Drawable s;
    public ColorStateList w;
    public PorterDuff.Mode x;
    public boolean y;

    public rq(qq qqVar) {
        super(qqVar, (byte) 1);
        this.w = null;
        this.x = null;
        this.y = false;
        this.E = false;
        this.r = qqVar;
    }

    @Override
    public final void B(AttributeSet attributeSet, int i) {
        super.B(attributeSet, 2130968924);
        qq qqVar = this.r;
        Context context = qqVar.getContext();
        int[] iArr = u99.g;
        op9 v = op9.v(context, attributeSet, iArr, 2130968924);
        TypedArray typedArray = (TypedArray) v.c;
        qpc.k(qqVar, qqVar.getContext(), iArr, attributeSet, (TypedArray) v.c, 2130968924);
        Drawable o = v.o(0);
        if (o != null) {
            qqVar.setThumb(o);
        }
        Drawable m = v.m(1);
        Drawable drawable = this.s;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.s = m;
        if (m != null) {
            m.setCallback(qqVar);
            m.setLayoutDirection(qqVar.getLayoutDirection());
            if (m.isStateful()) {
                m.setState(qqVar.getDrawableState());
            }
            T();
        }
        qqVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.x = lt3.b(typedArray.getInt(3, -1), this.x);
            this.E = true;
        }
        if (typedArray.hasValue(2)) {
            this.w = v.l(2);
            this.y = true;
        }
        v.y();
        T();
    }

    public final void T() {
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

    public final void U(Canvas canvas) {
        qq qqVar;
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
                float width = ((qqVar.getWidth() - qqVar.getPaddingLeft()) - qqVar.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(qqVar.getPaddingLeft(), qqVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.s.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
