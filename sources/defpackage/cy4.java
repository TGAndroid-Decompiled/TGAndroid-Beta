package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class cy4 extends View {
    public final by4 a;

    public cy4(Context context) {
        super(context);
        by4 by4Var = new by4();
        this.a = by4Var;
        by4Var.r = this;
        by4Var.d.p0(this);
    }

    public by4 getDrawable() {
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
        by4 by4Var = this.a;
        by4Var.d.K();
        hn.release((View) null, by4Var.q);
        by4Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        by4 by4Var = this.a;
        by4Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        by4Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        by4 by4Var = this.a;
        by4Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + by4Var.t, getPaddingBottom() + getPaddingTop() + by4Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        by4 by4Var = this.a;
        by4Var.m = charSequence;
        by4Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
