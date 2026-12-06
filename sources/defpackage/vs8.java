package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class vs8 extends FrameLayout implements kvb {
    public static final int f = 0;
    public final gf0 a;
    public final us8 b;
    public final Paint c;
    public boolean d;
    public final uc0 e;

    public vs8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new uc0((nvb) null);
        gf0 gf0Var = new gf0(getContext());
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(f2));
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = svb.a7;
        textPaint.setColor(svb.x0(null, i, false));
        to9.p(textPaint, ul.M(11.5f));
        this.b = view;
        view.setAlpha(0.0f);
        addView(gf0Var, n0f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView((View) view, n0f.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(svb.x0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - ul.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setColor(svb.x0(null, svb.a7, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
