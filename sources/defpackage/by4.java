package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class by4 extends View {
    public final ay4 a;

    public by4(Context context) {
        super(context);
        ay4 ay4Var = new ay4();
        this.a = ay4Var;
        ay4Var.r = this;
        ay4Var.d.p0(this);
    }

    public ay4 getDrawable() {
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
        ay4 ay4Var = this.a;
        ay4Var.d.K();
        hm.release((View) null, ay4Var.q);
        ay4Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ay4 ay4Var = this.a;
        ay4Var.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        ay4Var.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        ay4 ay4Var = this.a;
        ay4Var.b(size);
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + ay4Var.t, getPaddingBottom() + getPaddingTop() + ay4Var.u);
    }

    public void setMessage(CharSequence charSequence) {
        ay4 ay4Var = this.a;
        ay4Var.m = charSequence;
        ay4Var.s = -1;
        requestLayout();
    }

    public void setUser(TLObject tLObject) {
        this.a.c(tLObject);
        invalidate();
    }
}
