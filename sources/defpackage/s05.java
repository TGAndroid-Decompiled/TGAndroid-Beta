package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class s05 extends View {
    public final r05 a;

    public s05(Context context) {
        super(context);
        r05 r05Var = new r05();
        this.a = r05Var;
        r05Var.r = this;
        r05Var.d.n0(this);
    }

    public r05 getDrawable() {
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
        r05 r05Var = this.a;
        r05Var.d.J();
        pn.release((View) null, r05Var.q);
        r05Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        r05 r05Var = this.a;
        r05Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        r05Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        r05 r05Var = this.a;
        r05Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + r05Var.t, getPaddingBottom() + getPaddingTop() + r05Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        r05 r05Var = this.a;
        r05Var.m = charSequence;
        r05Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
