package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class m25 extends View {
    public final l25 a;

    public m25(Context context) {
        super(context);
        l25 l25Var = new l25();
        this.a = l25Var;
        l25Var.r = this;
        l25Var.d.n0(this);
    }

    public l25 getDrawable() {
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
        l25 l25Var = this.a;
        l25Var.d.J();
        bn.release((View) null, l25Var.q);
        l25Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        l25 l25Var = this.a;
        l25Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        l25Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        l25 l25Var = this.a;
        l25Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + l25Var.t, getPaddingBottom() + getPaddingTop() + l25Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        l25 l25Var = this.a;
        l25Var.m = charSequence;
        l25Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
