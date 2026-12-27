package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class sd2 extends TextView {
    public meb a;
    private final Path b;

    public sd2(Context context) {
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
        meb mebVar = new meb(10);
        this.a = mebVar;
        mebVar.N = 100;
        mebVar.I = false;
        mebVar.L = true;
        mebVar.G = false;
        mebVar.J = true;
        mebVar.H = true;
        mebVar.r = (byte) 1;
        mebVar.w = 0.98f;
        mebVar.v = 0.98f;
        mebVar.u = 0.98f;
        mebVar.g = false;
        mebVar.o = 0.0f;
        mebVar.x = (short) 750;
        mebVar.y = (short) 750;
        mebVar.c();
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
