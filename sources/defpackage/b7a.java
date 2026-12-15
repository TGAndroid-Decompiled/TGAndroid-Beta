package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class b7a extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final vo4 f;
    public final nza h;
    public final pn n;
    public final SecretMediaViewer r;

    public b7a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        vo4 vo4Var = new vo4(0.0f);
        this.f = vo4Var;
        nza nzaVar = new nza(vo4Var);
        nzaVar.m = ds1.n(0.0f, 750.0f, 1.0f);
        nzaVar.b(new p20(this, (byte) 15));
        this.h = nzaVar;
        this.n = new pn("progress", (byte) 16);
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
        sk8 sk8Var = secretMediaViewer.E;
        if (sk8Var != null) {
            f = ((float) sk8Var.S()) / ((float) secretMediaViewer.E.U());
        } else {
            f = 0.0f;
        }
        secretMediaViewer.P.h(false, f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Locale locale;
        String format;
        this.d = true;
        SecretMediaViewer secretMediaViewer = this.r;
        ((FrameLayout.LayoutParams) secretMediaViewer.R.getLayoutParams()).rightMargin = bm.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        sk8 sk8Var = secretMediaViewer.E;
        long j = 0;
        if (sk8Var != null) {
            long U = sk8Var.U();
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
        int ceil = (int) Math.ceil(secretMediaViewer.R.getPaint().measureText(String.format(locale, "%1$s / %1$s", format)));
        nza nzaVar = this.h;
        nzaVar.d();
        int i3 = this.e;
        vo4 vo4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (vo4Var.a != f) {
                nzaVar.m.i = f;
                nzaVar.h();
                this.e = ceil;
            }
        }
        eqc eqcVar = secretMediaViewer.P;
        int x = e37.x(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        eqcVar.h = x;
        eqcVar.i = measuredHeight;
        View view = eqcVar.v;
        if (view != null) {
            view.invalidate();
        }
        vo4Var.a = ceil;
        this.e = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.P.e(motionEvent.getX() - bm.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
            getParent().requestDisallowInterceptTouchEvent(true);
            secretMediaViewer.Q.invalidate();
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
