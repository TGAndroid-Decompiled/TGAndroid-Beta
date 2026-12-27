package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class i75 extends View {
    public final h75 a;

    public i75(Context context) {
        super(context);
        h75 h75Var = new h75();
        this.a = h75Var;
        h75Var.r = this;
        h75Var.d.o0(this);
    }

    public h75 getDrawable() {
        return this.a;
    }

    public TextPaint getTextPaint() {
        return this.a.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.d.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h75 h75Var = this.a;
        h75Var.d.J();
        ao.release((View) null, h75Var.q);
        h75Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        h75 h75Var = this.a;
        h75Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        h75Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        h75 h75Var = this.a;
        h75Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + h75Var.t, getPaddingBottom() + getPaddingTop() + h75Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        h75 h75Var = this.a;
        h75Var.m = charSequence;
        h75Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
