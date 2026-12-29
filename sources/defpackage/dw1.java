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
public final class dw1 extends FrameLayout implements rle {
    private Path a;
    public float b;
    public int c;
    public final boolean d;
    public int e;
    public int f;
    public final View h;
    public ar0 n;

    public dw1(Context context) {
        super(context);
        this.a = new Path();
        this.c = yle.v0(null, yle.xi, false);
        this.d = true;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        textView.setAlpha(0.0f);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        addView(textView, euh.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setSize(nm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.0f);
        radialProgressView.setScaleY(0.0f);
        addView(radialProgressView, euh.d(28, 28.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        View view = new View(context);
        this.h = view;
        int i = yle.zi;
        Drawable d0 = yle.d0(yle.v0(null, i, false), 2, -1);
        wme M = ane.M(i);
        view.setBackground(d0);
        ane.j(view, d0, null, M, null);
        addView(view, euh.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Of));
        hashSet.add(Integer.valueOf(yle.xi));
    }

    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        float height = (getHeight() - nm.M(32.0f)) / 2.0f;
        float max = Math.max((getWidth() - this.f) - nm.M(4.0f), getHeight()) * this.b;
        float M = nm.M(16.0f) + max;
        RectF rectF = nm.P;
        rectF.set(nm.M(14.0f) - max, (nm.M(4.0f) + height) - max, nm.M(6.0f) + this.f + max, (getHeight() - nm.M(12.0f)) + max);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.drawColor(this.e);
        canvas.saveLayerAlpha(rectF, (int) ((1.0f - (Math.min(0.5f, this.b) / 0.5f)) * 255.0f), 31);
        canvas.translate(nm.M(10.0f), height);
        ar0 ar0Var = this.n;
        if (ar0Var != null) {
            ar0Var.setDrawBackgroundDrawable(false);
            this.n.draw(canvas);
            this.n.setDrawBackgroundDrawable(true);
        }
        canvas.restore();
        canvas.translate((1.0f - this.b) * (-nm.M(8.0f)), 0.0f);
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

    public void setBotMenuButton(ar0 ar0Var) {
        this.n = ar0Var;
        invalidate();
    }

    public void setMeasuredButtonWidth(int i) {
        this.f = i;
        invalidate();
    }

    public void setProgress(float f) {
        this.b = f;
        this.e = so2.f(f, yle.v0(null, yle.Of, false), this.c);
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).setAlpha(f);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            if (this.d) {
                this.c = yle.v0(null, yle.xi, false);
            }
            if (this.e != 0) {
                this.e = so2.f(this.b, yle.v0(null, yle.Of, false), this.c);
                invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
