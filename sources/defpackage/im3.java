package defpackage;

import android.graphics.Canvas;
import android.text.StaticLayout;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class im3 extends di0 {
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public TLRPC.RecentMeUrl e;
    public ImageReceiver f;
    public le0 h;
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
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), l8c.r0);
        } else {
            canvas2 = canvas;
        }
        if (this.r != null) {
            canvas2.save();
            canvas2.translate(this.n, cn.M(13.0f));
            this.r.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            canvas2.save();
            canvas2.translate(this.x, this.w);
            try {
                this.y.draw(canvas2);
            } catch (Exception e) {
                tk4.g(e, true);
            }
            canvas2.restore();
        }
        if (this.H) {
            di0.o(this.s, cn.M(16.5f), l8c.c1);
            di0.o(this.s, cn.M(16.5f), l8c.g1);
            l8c.c1.draw(canvas2);
            l8c.g1.draw(canvas2);
        }
        this.f.g(canvas2);
    }

    @Override
    public final void onLayout(boolean r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im3.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(72.0f));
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
