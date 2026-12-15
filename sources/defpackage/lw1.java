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
public final class lw1 extends FrameLayout implements zxb {
    private Path a;
    public float b;
    public int c;
    public final boolean d;
    public int e;
    public int f;
    public final View h;
    public nq0 n;

    public lw1(Context context) {
        super(context);
        this.a = new Path();
        this.c = gyb.v0(null, gyb.xi, false);
        this.d = true;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        textView.setAlpha(0.0f);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        addView(textView, l3f.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.0f);
        radialProgressView.setScaleY(0.0f);
        addView(radialProgressView, l3f.d(28, 28.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        View view = new View(context);
        this.h = view;
        int i = gyb.zi;
        Drawable c0 = gyb.c0(gyb.v0(null, i, false), 2, -1);
        ezb M = izb.M(i);
        view.setBackground(c0);
        izb.j(view, c0, null, M, null);
        addView(view, l3f.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.Of));
        hashSet.add(Integer.valueOf(gyb.xi));
    }

    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        float height = (getHeight() - bm.M(32.0f)) / 2.0f;
        float max = Math.max((getWidth() - this.f) - bm.M(4.0f), getHeight()) * this.b;
        float M = bm.M(16.0f) + max;
        RectF rectF = bm.P;
        rectF.set(bm.M(14.0f) - max, (bm.M(4.0f) + height) - max, bm.M(6.0f) + this.f + max, (getHeight() - bm.M(12.0f)) + max);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.drawColor(this.e);
        canvas.saveLayerAlpha(rectF, (int) ((1.0f - (Math.min(0.5f, this.b) / 0.5f)) * 255.0f), 31);
        canvas.translate(bm.M(10.0f), height);
        nq0 nq0Var = this.n;
        if (nq0Var != null) {
            nq0Var.setDrawBackgroundDrawable(false);
            this.n.draw(canvas);
            this.n.setDrawBackgroundDrawable(true);
        }
        canvas.restore();
        canvas.translate((1.0f - this.b) * (-bm.M(8.0f)), 0.0f);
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

    public void setBotMenuButton(nq0 nq0Var) {
        this.n = nq0Var;
        invalidate();
    }

    public void setMeasuredButtonWidth(int i) {
        this.f = i;
        invalidate();
    }

    public void setProgress(float f) {
        this.b = f;
        this.e = hp2.f(f, gyb.v0(null, gyb.Of, false), this.c);
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).setAlpha(f);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            if (this.d) {
                this.c = gyb.v0(null, gyb.xi, false);
            }
            if (this.e != 0) {
                this.e = hp2.f(this.b, gyb.v0(null, gyb.Of, false), this.c);
                invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
