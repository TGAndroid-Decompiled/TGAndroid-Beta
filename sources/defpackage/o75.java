package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class o75 extends View {
    public final n75 a;

    public o75(Context context) {
        super(context);
        n75 n75Var = new n75();
        this.a = n75Var;
        n75Var.r = this;
        n75Var.d.o0(this);
    }

    public n75 getDrawable() {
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
        n75 n75Var = this.a;
        n75Var.d.J();
        co.release((View) null, n75Var.q);
        n75Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        n75 n75Var = this.a;
        n75Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        n75Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        n75 n75Var = this.a;
        n75Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + n75Var.t, getPaddingBottom() + getPaddingTop() + n75Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        n75 n75Var = this.a;
        n75Var.m = charSequence;
        n75Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
