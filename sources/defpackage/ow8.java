package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ow8 extends FrameLayout implements h0c {
    public static final int f = 0;
    public final mf0 a;
    public final nw8 b;
    public final Paint c;
    public boolean d;
    public final ad0 e;

    public ow8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new ad0((k0c) null);
        mf0 mf0Var = new mf0(getContext());
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(f2));
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = p0c.U6;
        textPaint.setColor(p0c.v0(null, i, false));
        nu9.p(textPaint, bm.M(11.5f));
        this.b = view;
        view.setAlpha(0.0f);
        addView(mf0Var, o6f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView((View) view, o6f.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(p0c.v0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setColor(p0c.v0(null, p0c.U6, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
