package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class i35 extends View {
    public final h35 a;

    public i35(Context context) {
        super(context);
        h35 h35Var = new h35();
        this.a = h35Var;
        h35Var.r = this;
        h35Var.d.n0(this);
    }

    public h35 getDrawable() {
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
        h35 h35Var = this.a;
        h35Var.d.J();
        nn.release((View) null, h35Var.q);
        h35Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        h35 h35Var = this.a;
        h35Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        h35Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        h35 h35Var = this.a;
        h35Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + h35Var.t, getPaddingBottom() + getPaddingTop() + h35Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        h35 h35Var = this.a;
        h35Var.m = charSequence;
        h35Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
