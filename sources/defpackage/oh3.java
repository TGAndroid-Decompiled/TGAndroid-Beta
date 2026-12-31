package defpackage;

import android.graphics.Canvas;
import android.text.StaticLayout;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class oh3 extends bh0 {
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public arc e;
    public ImageReceiver f;
    public nd0 h;
    public int n;
    public StaticLayout r;
    public int s;
    public int w;
    public int x;
    public StaticLayout y;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.J) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ave.r0);
        } else {
            canvas2 = canvas;
        }
        if (this.r != null) {
            canvas2.save();
            canvas2.translate(this.n, pm.M(13.0f));
            this.r.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            canvas2.save();
            canvas2.translate(this.x, this.w);
            try {
                this.y.draw(canvas2);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            canvas2.restore();
        }
        if (this.H) {
            bh0.q(this.s, pm.M(16.5f), ave.c1);
            bh0.q(this.s, pm.M(16.5f), ave.g1);
            ave.c1.draw(canvas2);
            ave.g1.draw(canvas2);
        }
        this.f.g(canvas2);
    }

    @Override
    public final void onLayout(boolean r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh3.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(72.0f));
    }

    public void setDialogSelected(boolean z) {
        if (this.J != z) {
            invalidate();
        }
        this.J = z;
    }

    public void setRecentMeUrl(arc arcVar) {
        this.e = arcVar;
        requestLayout();
    }
}
