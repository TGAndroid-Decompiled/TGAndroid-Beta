package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class d25 extends View {
    public final c25 a;

    public d25(Context context) {
        super(context);
        c25 c25Var = new c25();
        this.a = c25Var;
        c25Var.r = this;
        c25Var.d.p0(this);
    }

    public c25 getDrawable() {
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
        c25 c25Var = this.a;
        c25Var.d.K();
        bn.release((View) null, c25Var.q);
        c25Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        c25 c25Var = this.a;
        c25Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        c25Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        c25 c25Var = this.a;
        c25Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + c25Var.t, getPaddingBottom() + getPaddingTop() + c25Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        c25 c25Var = this.a;
        c25Var.m = charSequence;
        c25Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
