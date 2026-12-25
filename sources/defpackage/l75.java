package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class l75 extends View {
    public final k75 a;

    public l75(Context context) {
        super(context);
        k75 k75Var = new k75();
        this.a = k75Var;
        k75Var.r = this;
        k75Var.d.o0(this);
    }

    public k75 getDrawable() {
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
        k75 k75Var = this.a;
        k75Var.d.J();
        co.release((View) null, k75Var.q);
        k75Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        k75 k75Var = this.a;
        k75Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        k75Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        k75 k75Var = this.a;
        k75Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + k75Var.t, getPaddingBottom() + getPaddingTop() + k75Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        k75 k75Var = this.a;
        k75Var.m = charSequence;
        k75Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
