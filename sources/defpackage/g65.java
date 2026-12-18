package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class g65 extends View {
    public final f65 a;

    public g65(Context context) {
        super(context);
        f65 f65Var = new f65();
        this.a = f65Var;
        f65Var.r = this;
        f65Var.d.o0(this);
    }

    public f65 getDrawable() {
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
        f65 f65Var = this.a;
        f65Var.d.J();
        cn.release((View) null, f65Var.q);
        f65Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        f65 f65Var = this.a;
        f65Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        f65Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        f65 f65Var = this.a;
        f65Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + f65Var.t, getPaddingBottom() + getPaddingTop() + f65Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        f65 f65Var = this.a;
        f65Var.m = charSequence;
        f65Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
