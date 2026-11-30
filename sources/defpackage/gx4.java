package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class gx4 extends View {
    public final fx4 a;

    public gx4(Context context) {
        super(context);
        fx4 fx4Var = new fx4();
        this.a = fx4Var;
        fx4Var.r = this;
        fx4Var.d.p0(this);
    }

    public fx4 getDrawable() {
        return this.a;
    }

    public TextPaint getTextPaint() {
        return this.a.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.d.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fx4 fx4Var = this.a;
        fx4Var.d.K();
        gm.release((View) null, fx4Var.q);
        fx4Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fx4 fx4Var = this.a;
        fx4Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        fx4Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        fx4 fx4Var = this.a;
        fx4Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + fx4Var.t, getPaddingBottom() + getPaddingTop() + fx4Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        fx4 fx4Var = this.a;
        fx4Var.m = charSequence;
        fx4Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
