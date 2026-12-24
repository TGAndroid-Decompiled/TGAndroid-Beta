package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class jga extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final tt4 f;
    public final g9b h;
    public final ro n;
    public final SecretMediaViewer r;

    public jga(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        tt4 tt4Var = new tt4(0.0f);
        this.f = tt4Var;
        g9b g9bVar = new g9b(tt4Var);
        g9bVar.m = ds1.k(0.0f, 750.0f, 1.0f);
        g9bVar.b(new a40(this, (byte) 15));
        this.h = g9bVar;
        this.n = new ro("progress", (byte) 16);
        setWillNotDraw(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a = 0.0f;
        this.e = 0;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        super.onLayout(z, i, i2, i3, i4);
        SecretMediaViewer secretMediaViewer = this.r;
        ys8 ys8Var = secretMediaViewer.H;
        if (ys8Var != null) {
            f = ((float) ys8Var.S()) / ((float) secretMediaViewer.H.U());
        } else {
            f = 0.0f;
        }
        secretMediaViewer.S.h(false, f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Locale locale;
        String format;
        this.d = true;
        SecretMediaViewer secretMediaViewer = this.r;
        ((FrameLayout.LayoutParams) secretMediaViewer.U.getLayoutParams()).rightMargin = cn.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        ys8 ys8Var = secretMediaViewer.H;
        long j = 0;
        if (ys8Var != null) {
            long U = ys8Var.U();
            if (U != -9223372036854775807L) {
                j = U;
            }
        }
        long j2 = j / 1000;
        long j3 = j2 / 60;
        if (j3 > 60) {
            locale = Locale.ROOT;
            format = String.format(locale, "%02d:%02d:%02d", Long.valueOf(j3 / 60), Long.valueOf(j3 % 60), Long.valueOf(j2 % 60));
        } else {
            locale = Locale.ROOT;
            format = String.format(locale, "%02d:%02d", Long.valueOf(j3), Long.valueOf(j2 % 60));
        }
        int ceil = (int) Math.ceil(secretMediaViewer.U.getPaint().measureText(String.format(locale, "%1$s / %1$s", format)));
        g9b g9bVar = this.h;
        g9bVar.d();
        int i3 = this.e;
        tt4 tt4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (tt4Var.a != f) {
                g9bVar.m.i = f;
                g9bVar.h();
                this.e = ceil;
            }
        }
        u2d u2dVar = secretMediaViewer.S;
        int y = yz6.y(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        u2dVar.h = y;
        u2dVar.i = measuredHeight;
        View view = u2dVar.v;
        if (view != null) {
            view.invalidate();
        }
        tt4Var.a = ceil;
        this.e = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.S.e(motionEvent.getX() - cn.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
            getParent().requestDisallowInterceptTouchEvent(true);
            secretMediaViewer.T.invalidate();
        }
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.d) {
            return;
        }
        super.requestLayout();
    }
}
