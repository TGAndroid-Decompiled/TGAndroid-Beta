package defpackage;

import android.graphics.Canvas;
import android.text.StaticLayout;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class pi3 extends rg0 {
    public boolean E;
    public int F;
    public boolean G;
    public int H;
    public TLRPC.RecentMeUrl e;
    public ImageReceiver f;
    public ad0 h;
    public int n;
    public StaticLayout r;
    public int s;
    public int w;
    public int x;
    public StaticLayout y;

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.G) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), vxb.r0);
        } else {
            canvas2 = canvas;
        }
        if (this.r != null) {
            canvas2.save();
            canvas2.translate(this.n, bm.M(13.0f));
            this.r.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            canvas2.save();
            canvas2.translate(this.x, this.w);
            try {
                this.y.draw(canvas2);
            } catch (Exception e) {
                zf4.g(e, true);
            }
            canvas2.restore();
        }
        if (this.E) {
            rg0.r(this.s, bm.M(16.5f), vxb.c1);
            rg0.r(this.s, bm.M(16.5f), vxb.g1);
            vxb.c1.draw(canvas2);
            vxb.g1.draw(canvas2);
        }
        this.f.h(canvas2, null);
    }

    @Override
    public final void onLayout(boolean r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pi3.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(72.0f));
    }

    public void setDialogSelected(boolean z) {
        if (this.G != z) {
            invalidate();
        }
        this.G = z;
    }

    public void setRecentMeUrl(TLRPC.RecentMeUrl recentMeUrl) {
        this.e = recentMeUrl;
        requestLayout();
    }
}
