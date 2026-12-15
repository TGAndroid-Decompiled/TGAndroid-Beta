package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class a25 extends View {
    public final z15 a;

    public a25(Context context) {
        super(context);
        z15 z15Var = new z15();
        this.a = z15Var;
        z15Var.r = this;
        z15Var.d.p0(this);
    }

    public z15 getDrawable() {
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
        z15 z15Var = this.a;
        z15Var.d.K();
        bn.release((View) null, z15Var.q);
        z15Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        z15 z15Var = this.a;
        z15Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        z15Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        z15 z15Var = this.a;
        z15Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + z15Var.t, getPaddingBottom() + getPaddingTop() + z15Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        z15 z15Var = this.a;
        z15Var.m = charSequence;
        z15Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
