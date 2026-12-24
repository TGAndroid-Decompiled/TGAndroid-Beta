package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
public final class s08 extends View implements e76 {
    public final Paint a;
    public int b;
    public int c;
    public final c18 d;

    public s08(c18 c18Var, Context context) {
        super(context);
        this.d = c18Var;
        this.a = new Paint();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(l8c.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, y50.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{or2.p(themedColor, (alpha * 232) / 285), or2.p(themedColor, (alpha * 176) / 285), or2.p(themedColor, (alpha * 96) / 285), or2.p(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
