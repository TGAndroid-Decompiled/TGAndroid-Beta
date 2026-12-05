package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class b05 extends View {
    public final a05 a;

    public b05(Context context) {
        super(context);
        a05 a05Var = new a05();
        this.a = a05Var;
        a05Var.r = this;
        a05Var.d.p0(this);
    }

    public a05 getDrawable() {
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
        a05 a05Var = this.a;
        a05Var.d.K();
        pm.release((View) null, a05Var.q);
        a05Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a05 a05Var = this.a;
        a05Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        a05Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        a05 a05Var = this.a;
        a05Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + a05Var.t, getPaddingBottom() + getPaddingTop() + a05Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        a05 a05Var = this.a;
        a05Var.m = charSequence;
        a05Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
