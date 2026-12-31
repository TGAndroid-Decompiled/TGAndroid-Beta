package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fx1 extends opf {
    public long n0;
    public final ChatActivityEnterView o0;

    public fx1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.o0 = chatActivityEnterView;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.o0;
        boolean q3 = chatActivityEnterView.q3();
        this.a0 = q3;
        if (q3) {
            this.b0 = chatActivityEnterView.G2;
            if (getVideoLength() > 1000) {
                setMinProgressDiff(1000.0f / ((float) getVideoLength()));
            }
        }
        if (!this.a0) {
            this.n0 = 0L;
            super.onDraw(canvas);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.n0 == 0 || getAlpha() <= 0.0f) {
            this.n0 = uptimeMillis;
        }
        float interpolation = t43.g.getInterpolation(Utilities.i(((float) (uptimeMillis - this.n0)) / 180.0f, 1.0f, 0.0f));
        if (interpolation < 1.0f) {
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (interpolation * 255.0f));
        } else {
            canvas2 = canvas;
            i = -1;
        }
        super.onDraw(canvas2);
        chatActivityEnterView.A0(canvas2, this);
        if (i >= 0) {
            canvas2.restoreToCount(i);
            invalidate();
        }
    }

    @Override
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            this.n0 = 0L;
        }
    }
}
