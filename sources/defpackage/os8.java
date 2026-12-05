package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class os8 extends FrameLayout implements evb {
    public static final int f = 0;
    public final bf0 a;
    public final ns8 b;
    public final Paint c;
    public boolean d;
    public final pc0 e;

    public os8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new pc0((hvb) null);
        bf0 bf0Var = new bf0(getContext());
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(f2));
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = lvb.a7;
        textPaint.setColor(lvb.w0(null, i, false));
        io9.o(textPaint, pl.M(11.5f));
        this.b = view;
        view.setAlpha(0.0f);
        addView(bf0Var, j0f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView((View) view, j0f.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(lvb.w0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - pl.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setColor(lvb.w0(null, lvb.a7, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
