package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class e8d extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final o6d e;
    public final RectF f;

    public e8d(Context context, o6d o6dVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = o6dVar;
        o6dVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, mgf.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, mgf.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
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
        o6d o6dVar = this.e;
        o6dVar.d(x, y);
        Paint paint = o6dVar.l;
        if (this.d) {
            b = paint;
        } else {
            b = o6dVar.b();
        }
        int alpha = b.getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        if (this.d) {
            b2 = paint;
        } else {
            b2 = o6dVar.b();
        }
        b2.setAlpha(255);
        float M = cn.M(16.0f);
        float M2 = cn.M(16.0f);
        if (this.d) {
            b3 = paint;
        } else {
            b3 = o6dVar.b();
        }
        canvas.drawRoundRect(rectF, M, M2, b3);
        if (!this.d) {
            paint = o6dVar.b();
        }
        paint.setAlpha(alpha);
        if (o6dVar.e) {
            int alpha2 = ((Paint) o6dVar.d.a).getAlpha();
            ((Paint) o6dVar.d.a).setAlpha(255);
            canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), (Paint) o6dVar.d.a);
            ((Paint) o6dVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
