package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class g34 extends FrameLayout implements tue {
    public static final int h = 0;
    public final byte a = 1;
    public boolean b;
    public final View c;
    public final View d;
    public final Object e;
    public final Object f;

    public g34(w34 w34Var, Context context) {
        super(context);
        this.f = w34Var;
        awe aweVar = bwe.a;
        ImageView imageView = new ImageView(getContext());
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231224);
        int i = ave.xf;
        wue wueVar = w34Var.d2;
        bwe.s(imageView, i, wueVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, g2i.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.d = textView;
        of4.v(16.0f, 2131747743, 1, textView, null);
        bwe.X(textView, i, wueVar);
        addView(textView, g2i.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, wueVar);
        this.e = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(w34Var.x(ave.b6));
        addView(radialProgressView, g2i.e(-2, -2, 17));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        byte b = this.a;
    }

    public final void c(boolean z) {
        int i;
        int i2;
        if (this.b != z) {
            this.b = z;
            ImageView imageView = (ImageView) this.c;
            int i3 = 0;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            imageView.setVisibility(i);
            TextView textView = (TextView) this.d;
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            textView.setVisibility(i2);
            RadialProgressView radialProgressView = (RadialProgressView) this.e;
            if (!z) {
                i3 = 8;
            }
            radialProgressView.setVisibility(i3);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                if (this.b) {
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - pm.M(2.0f), (Paint) this.e);
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        switch (this.a) {
            case 0:
                w34 w34Var = (w34) this.f;
                int measuredHeight = w34Var.l0.getMeasuredHeight();
                if (!this.b) {
                    M = (int) (qp8.E(8.0f, measuredHeight - w34Var.f1, 3) * 1.7f);
                } else {
                    M = measuredHeight - pm.M(80.0f);
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void updateColors() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                try {
                    ((RadialProgressView) obj).setProgressColor(((w34) this.f).x(ave.b6));
                    invalidate();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                try {
                    ((Paint) obj).setColor(ave.v0(null, ave.U6, false));
                    invalidate();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }

    private final void a(HashSet hashSet) {
    }

    private final void b(HashSet hashSet) {
    }

    public g34(Context context, float f) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.b = true;
        this.f = new nd0((wue) null);
        wf0 wf0Var = new wf0(getContext());
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(f));
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = ave.U6;
        textPaint.setColor(ave.v0(null, i, false));
        dd8.n(textPaint, pm.M(11.5f));
        this.d = view;
        view.setAlpha(0.0f);
        addView(wf0Var, g2i.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView((View) view, g2i.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(ave.v0(null, i, false));
    }
}
