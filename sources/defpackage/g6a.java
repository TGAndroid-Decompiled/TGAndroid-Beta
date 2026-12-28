package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class g6a extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final op4 f;
    public final xxa h;
    public final bo n;
    public final SecretMediaViewer r;

    public g6a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        op4 op4Var = new op4(0.0f);
        this.f = op4Var;
        xxa xxaVar = new xxa(op4Var);
        xxaVar.m = mq1.k(0.0f, 750.0f, 1.0f);
        xxaVar.b(new j30(this, (byte) 15));
        this.h = xxaVar;
        this.n = new bo("progress", (byte) 16);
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
        kk8 kk8Var = secretMediaViewer.H;
        if (kk8Var != null) {
            f = ((float) kk8Var.S()) / ((float) secretMediaViewer.H.U());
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
        ((FrameLayout.LayoutParams) secretMediaViewer.U.getLayoutParams()).rightMargin = nm.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        kk8 kk8Var = secretMediaViewer.H;
        long j = 0;
        if (kk8Var != null) {
            long U = kk8Var.U();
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
        xxa xxaVar = this.h;
        xxaVar.d();
        int i3 = this.e;
        op4 op4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (op4Var.a != f) {
                xxaVar.m.i = f;
                xxaVar.h();
                this.e = ceil;
            }
        }
        lcf lcfVar = secretMediaViewer.S;
        int A = ss6.A(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        lcfVar.h = A;
        lcfVar.i = measuredHeight;
        View view = lcfVar.v;
        if (view != null) {
            view.invalidate();
        }
        op4Var.a = ceil;
        this.e = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.S.e(motionEvent.getX() - nm.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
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
