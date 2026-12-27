package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class sb8 extends View {
    public int a;
    public float b;
    public final tb8 c;

    public sb8(tb8 tb8Var, Context context) {
        super(context);
        this.c = tb8Var;
        setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        setLayoutParams(new bp9(-2, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        tb8 tb8Var = this.c;
        Paint paint = tb8Var.j3;
        tb8Var.i3.setColor(this.a);
        float min = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom()) / 2.0f;
        if (this.b != 0.0f) {
            min -= (paint.getStrokeWidth() + an.M(3.0f)) * this.b;
        }
        float width = ((getWidth() / 2.0f) + getPaddingLeft()) - getPaddingRight();
        float height = ((getHeight() / 2.0f) + getPaddingTop()) - getPaddingBottom();
        tb8.J1(width, height, min, this.a, canvas);
        if (this.b != 0.0f) {
            paint.setColor(this.a);
            paint.setAlpha(255);
            canvas.drawCircle(width, height, (Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom()) / 2.0f) - an.M(2.0f), paint);
        }
    }
}
