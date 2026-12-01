package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class qq8 extends FrameLayout implements xsb {
    public static final int f = 0;
    public final ne0 a;
    public final pq8 b;
    public final Paint c;
    public boolean d;
    public final bc0 e;

    public qq8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new bc0((atb) null);
        ne0 ne0Var = new ne0(getContext());
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(f2));
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = etb.a7;
        textPaint.setColor(etb.w0(null, i, false));
        nm9.o(textPaint, gl.M(11.5f));
        this.b = view;
        view.setAlpha(0.0f);
        addView(ne0Var, vxe.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView((View) view, vxe.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(etb.w0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - gl.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setColor(etb.w0(null, etb.a7, false));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
