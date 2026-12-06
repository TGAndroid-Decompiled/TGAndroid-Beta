package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class h05 extends View {
    public final g05 a;

    public h05(Context context) {
        super(context);
        g05 g05Var = new g05();
        this.a = g05Var;
        g05Var.r = this;
        g05Var.d.p0(this);
    }

    public g05 getDrawable() {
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
        g05 g05Var = this.a;
        g05Var.d.K();
        um.release((View) null, g05Var.q);
        g05Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        g05 g05Var = this.a;
        g05Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        g05Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        g05 g05Var = this.a;
        g05Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + g05Var.t, getPaddingBottom() + getPaddingTop() + g05Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        g05 g05Var = this.a;
        g05Var.m = charSequence;
        g05Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
