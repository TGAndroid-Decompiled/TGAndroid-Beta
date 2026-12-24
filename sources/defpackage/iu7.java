package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
public final class iu7 extends View implements e16 {
    public final Paint a;
    public int b;
    public int c;
    public final su7 d;

    public iu7(su7 su7Var, Context context) {
        super(context);
        this.d = su7Var;
        this.a = new Paint();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(p0c.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, o40.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{fp2.p(themedColor, (alpha * 232) / 285), fp2.p(themedColor, (alpha * 176) / 285), fp2.p(themedColor, (alpha * 96) / 285), fp2.p(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
