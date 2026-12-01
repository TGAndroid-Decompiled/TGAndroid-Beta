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
public final class sv1 extends FrameLayout implements xsb {
    private Path a;
    public float b;
    public int c;
    public final boolean d;
    public int e;
    public int f;
    public final View h;
    public pp0 n;

    public sv1(Context context) {
        super(context);
        this.a = new Path();
        this.c = etb.w0(null, etb.Fi, false);
        this.d = true;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        textView.setAlpha(0.0f);
        textView.setGravity(17);
        textView.setTypeface(gl.o());
        addView(textView, vxe.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setSize(gl.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.0f);
        radialProgressView.setScaleY(0.0f);
        addView(radialProgressView, vxe.d(28, 28.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        View view = new View(context);
        this.h = view;
        int i = etb.Hi;
        Drawable f0 = etb.f0(etb.w0(null, i, false), 2, -1);
        ytb M = cub.M(i);
        view.setBackground(f0);
        cub.j(view, f0, null, M, null);
        addView(view, vxe.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.Uf));
        hashSet.add(Integer.valueOf(etb.Fi));
    }

    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        float height = (getHeight() - gl.M(32.0f)) / 2.0f;
        float max = Math.max((getWidth() - this.f) - gl.M(4.0f), getHeight()) * this.b;
        float M = gl.M(16.0f) + max;
        RectF rectF = gl.P;
        rectF.set(gl.M(14.0f) - max, (gl.M(4.0f) + height) - max, gl.M(6.0f) + this.f + max, (getHeight() - gl.M(12.0f)) + max);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.drawColor(this.e);
        canvas.saveLayerAlpha(rectF, (int) ((1.0f - (Math.min(0.5f, this.b) / 0.5f)) * 255.0f), 31);
        canvas.translate(gl.M(10.0f), height);
        pp0 pp0Var = this.n;
        if (pp0Var != null) {
            pp0Var.setDrawBackgroundDrawable(false);
            this.n.draw(canvas);
            this.n.setDrawBackgroundDrawable(true);
        }
        canvas.restore();
        canvas.translate((1.0f - this.b) * (-gl.M(8.0f)), 0.0f);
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

    public void setBotMenuButton(pp0 pp0Var) {
        this.n = pp0Var;
        invalidate();
    }

    public void setMeasuredButtonWidth(int i) {
        this.f = i;
        invalidate();
    }

    public void setProgress(float f) {
        this.b = f;
        this.e = yn2.f(f, etb.w0(null, etb.Uf, false), this.c);
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).setAlpha(f);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            if (this.d) {
                this.c = etb.w0(null, etb.Fi, false);
            }
            if (this.e != 0) {
                this.e = yn2.f(this.b, etb.w0(null, etb.Uf, false), this.c);
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
