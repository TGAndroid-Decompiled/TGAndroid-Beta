package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class da2 extends TextView {
    public yya a;
    private final Path b;

    public da2(Context context) {
        super(context);
        this.b = new Path();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a != null) {
            canvas.save();
            canvas.clipPath(this.b);
            this.a.d(canvas);
            canvas.restore();
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        yya yyaVar = new yya(10);
        this.a = yyaVar;
        yyaVar.N = 100;
        yyaVar.I = false;
        yyaVar.L = true;
        yyaVar.G = false;
        yyaVar.J = true;
        yyaVar.H = true;
        yyaVar.r = (byte) 1;
        yyaVar.w = 0.98f;
        yyaVar.v = 0.98f;
        yyaVar.u = 0.98f;
        yyaVar.g = false;
        yyaVar.o = 0.0f;
        yyaVar.x = (short) 750;
        yyaVar.y = (short) 750;
        yyaVar.c();
        RectF rectF = hl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
