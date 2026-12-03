package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class p3a extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final qn4 f;
    public final nva h;
    public final dn n;
    public final SecretMediaViewer r;

    public p3a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        qn4 qn4Var = new qn4(0.0f);
        this.f = qn4Var;
        nva nvaVar = new nva(qn4Var);
        nvaVar.m = dq1.k(0.0f, 750.0f, 1.0f);
        nvaVar.b(new g20(this, (byte) 15));
        this.h = nvaVar;
        this.n = new dn("progress", (byte) 16);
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
        dh8 dh8Var = secretMediaViewer.E;
        if (dh8Var != null) {
            f = ((float) dh8Var.S()) / ((float) secretMediaViewer.E.U());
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
        ((FrameLayout.LayoutParams) secretMediaViewer.R.getLayoutParams()).rightMargin = pl.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        dh8 dh8Var = secretMediaViewer.E;
        long j = 0;
        if (dh8Var != null) {
            long U = dh8Var.U();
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
        nva nvaVar = this.h;
        nvaVar.d();
        int i3 = this.e;
        qn4 qn4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (qn4Var.a != f) {
                nvaVar.m.i = f;
                nvaVar.h();
                this.e = ceil;
            }
        }
        ulc ulcVar = secretMediaViewer.P;
        int x = x07.x(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        ulcVar.h = x;
        ulcVar.i = measuredHeight;
        View view = ulcVar.v;
        if (view != null) {
            view.invalidate();
        }
        qn4Var.a = ceil;
        this.e = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.P.e(motionEvent.getX() - pl.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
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
