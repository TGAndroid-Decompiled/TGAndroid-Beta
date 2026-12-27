package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class bga extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final mt4 f;
    public final z8b h;
    public final po n;
    public final SecretMediaViewer r;

    public bga(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        mt4 mt4Var = new mt4(0.0f);
        this.f = mt4Var;
        z8b z8bVar = new z8b(mt4Var);
        z8bVar.m = xr1.k(0.0f, 750.0f, 1.0f);
        z8bVar.b(new y30(this, (byte) 15));
        this.h = z8bVar;
        this.n = new po("progress", (byte) 16);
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
        us8 us8Var = secretMediaViewer.H;
        if (us8Var != null) {
            f = ((float) us8Var.S()) / ((float) secretMediaViewer.H.U());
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
        ((FrameLayout.LayoutParams) secretMediaViewer.U.getLayoutParams()).rightMargin = an.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        us8 us8Var = secretMediaViewer.H;
        long j = 0;
        if (us8Var != null) {
            long U = us8Var.U();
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
        z8b z8bVar = this.h;
        z8bVar.d();
        int i3 = this.e;
        mt4 mt4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (mt4Var.a != f) {
                z8bVar.m.i = f;
                z8bVar.h();
                this.e = ceil;
            }
        }
        ame ameVar = secretMediaViewer.S;
        int z = qz6.z(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        ameVar.h = z;
        ameVar.i = measuredHeight;
        View view = ameVar.v;
        if (view != null) {
            view.invalidate();
        }
        mt4Var.a = ceil;
        this.e = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.S.e(motionEvent.getX() - an.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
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
