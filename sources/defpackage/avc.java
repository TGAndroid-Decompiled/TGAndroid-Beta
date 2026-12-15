package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class avc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final ktc e;
    public final RectF f;

    public avc(Context context, ktc ktcVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = ktcVar;
        ktcVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, x2f.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, x2f.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint b;
        Paint b2;
        Paint b3;
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        ktc ktcVar = this.e;
        ktcVar.d(x, y);
        Paint paint = ktcVar.l;
        if (this.d) {
            b = paint;
        } else {
            b = ktcVar.b();
        }
        int alpha = b.getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        if (this.d) {
            b2 = paint;
        } else {
            b2 = ktcVar.b();
        }
        b2.setAlpha(255);
        float M = bm.M(16.0f);
        float M2 = bm.M(16.0f);
        if (this.d) {
            b3 = paint;
        } else {
            b3 = ktcVar.b();
        }
        canvas.drawRoundRect(rectF, M, M2, b3);
        if (!this.d) {
            paint = ktcVar.b();
        }
        paint.setAlpha(alpha);
        if (ktcVar.e) {
            int alpha2 = ((Paint) ktcVar.d.a).getAlpha();
            ((Paint) ktcVar.d.a).setAlpha(255);
            canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), (Paint) ktcVar.d.a);
            ((Paint) ktcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
