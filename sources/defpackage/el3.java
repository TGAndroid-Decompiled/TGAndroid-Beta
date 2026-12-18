package defpackage;

import android.graphics.Canvas;
import android.text.StaticLayout;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class el3 extends ch0 {
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public TLRPC.RecentMeUrl e;
    public ImageReceiver f;
    public ld0 h;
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
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), j6c.r0);
        } else {
            canvas2 = canvas;
        }
        if (this.r != null) {
            canvas2.save();
            canvas2.translate(this.n, cm.M(13.0f));
            this.r.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            canvas2.save();
            canvas2.translate(this.x, this.w);
            try {
                this.y.draw(canvas2);
            } catch (Exception e) {
                pj4.g(e, true);
            }
            canvas2.restore();
        }
        if (this.H) {
            ch0.r(this.s, cm.M(16.5f), j6c.c1);
            ch0.r(this.s, cm.M(16.5f), j6c.g1);
            j6c.c1.draw(canvas2);
            j6c.g1.draw(canvas2);
        }
        this.f.g(canvas2);
    }

    @Override
    public final void onLayout(boolean r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el3.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(72.0f));
    }

    public void setDialogSelected(boolean z) {
        if (this.J != z) {
            invalidate();
        }
        this.J = z;
    }

    public void setRecentMeUrl(TLRPC.RecentMeUrl recentMeUrl) {
        this.e = recentMeUrl;
        requestLayout();
    }
}
