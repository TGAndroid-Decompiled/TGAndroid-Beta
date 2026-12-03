package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class fw1 extends FrameLayout implements otb {
    private Path a;
    public float b;
    public int c;
    public final boolean d;
    public int e;
    public int f;
    public final View h;
    public bq0 n;

    public fw1(Context context) {
        super(context);
        this.a = new Path();
        this.c = wtb.w0(null, wtb.Fi, false);
        this.d = true;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        textView.setAlpha(0.0f);
        textView.setGravity(17);
        textView.setTypeface(ol.o());
        addView(textView, sye.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setSize(ol.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.0f);
        radialProgressView.setScaleY(0.0f);
        addView(radialProgressView, sye.d(28, 28.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        View view = new View(context);
        this.h = view;
        int i = wtb.Hi;
        Drawable f0 = wtb.f0(wtb.w0(null, i, false), 2, -1);
        qub M = uub.M(i);
        view.setBackground(f0);
        uub.j(view, f0, null, M, null);
        addView(view, sye.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Uf));
        hashSet.add(Integer.valueOf(wtb.Fi));
    }

    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        float height = (getHeight() - ol.M(32.0f)) / 2.0f;
        float max = Math.max((getWidth() - this.f) - ol.M(4.0f), getHeight()) * this.b;
        float M = ol.M(16.0f) + max;
        RectF rectF = ol.P;
        rectF.set(ol.M(14.0f) - max, (ol.M(4.0f) + height) - max, ol.M(6.0f) + this.f + max, (getHeight() - ol.M(12.0f)) + max);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.drawColor(this.e);
        canvas.saveLayerAlpha(rectF, (int) ((1.0f - (Math.min(0.5f, this.b) / 0.5f)) * 255.0f), 31);
        canvas.translate(ol.M(10.0f), height);
        bq0 bq0Var = this.n;
        if (bq0Var != null) {
            bq0Var.setDrawBackgroundDrawable(false);
            this.n.draw(canvas);
            this.n.setDrawBackgroundDrawable(true);
        }
        canvas.restore();
        canvas.translate((1.0f - this.b) * (-ol.M(8.0f)), 0.0f);
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        if (getParent() instanceof View) {
            i3 = ((View) getParent()).getHeight();
        } else {
            i3 = 0;
        }
        if (i3 > 0) {
            size = Math.min(size, i3);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
    }

    public void setBotMenuButton(bq0 bq0Var) {
        this.n = bq0Var;
        invalidate();
    }

    public void setMeasuredButtonWidth(int i) {
        this.f = i;
        invalidate();
    }

    public void setProgress(float f) {
        this.b = f;
        this.e = lo2.f(f, wtb.w0(null, wtb.Uf, false), this.c);
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).setAlpha(f);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            if (this.d) {
                this.c = wtb.w0(null, wtb.Fi, false);
            }
            if (this.e != 0) {
                this.e = lo2.f(this.b, wtb.w0(null, wtb.Uf, false), this.c);
                invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
