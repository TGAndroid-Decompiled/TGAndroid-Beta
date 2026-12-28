package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class h35 extends View {
    public final g35 a;

    public h35(Context context) {
        super(context);
        g35 g35Var = new g35();
        this.a = g35Var;
        g35Var.r = this;
        g35Var.d.n0(this);
    }

    public g35 getDrawable() {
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
        g35 g35Var = this.a;
        g35Var.d.J();
        nn.release((View) null, g35Var.q);
        g35Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        g35 g35Var = this.a;
        g35Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        g35Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        g35 g35Var = this.a;
        g35Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + g35Var.t, getPaddingBottom() + getPaddingTop() + g35Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        g35 g35Var = this.a;
        g35Var.m = charSequence;
        g35Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
