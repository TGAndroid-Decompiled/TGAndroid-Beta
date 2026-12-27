package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
public final class o08 extends View implements w66 {
    public final Paint a;
    public int b;
    public int c;
    public final y08 d;

    public o08(y08 y08Var, Context context) {
        super(context);
        this.d = y08Var;
        this.a = new Paint();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(ord.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, w50.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{gr2.p(themedColor, (alpha * 232) / 285), gr2.p(themedColor, (alpha * 176) / 285), gr2.p(themedColor, (alpha * 96) / 285), gr2.p(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
