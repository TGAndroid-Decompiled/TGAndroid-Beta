package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class b2a extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final dn4 f;
    public final ata h;
    public final eo n;
    public final SecretMediaViewer r;

    public b2a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        dn4 dn4Var = new dn4(0.0f);
        this.f = dn4Var;
        ata ataVar = new ata(dn4Var);
        ataVar.m = vp1.k(0.0f, 750.0f, 1.0f);
        ataVar.b(new e30(this, (byte) 15));
        this.h = ataVar;
        this.n = new eo("progress", (byte) 16);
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
        hh8 hh8Var = secretMediaViewer.H;
        if (hh8Var != null) {
            f = ((float) hh8Var.S()) / ((float) secretMediaViewer.H.U());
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
        ((FrameLayout.LayoutParams) secretMediaViewer.U.getLayoutParams()).rightMargin = pm.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        hh8 hh8Var = secretMediaViewer.H;
        long j = 0;
        if (hh8Var != null) {
            long U = hh8Var.U();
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
        ata ataVar = this.h;
        ataVar.d();
        int i3 = this.e;
        dn4 dn4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (dn4Var.a != f) {
                ataVar.m.i = f;
                ataVar.h();
                this.e = ceil;
            }
        }
        kof kofVar = secretMediaViewer.S;
        int A = zo6.A(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        kofVar.h = A;
        kofVar.i = measuredHeight;
        View view = kofVar.v;
        if (view != null) {
            view.invalidate();
        }
        dn4Var.a = ceil;
        this.e = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.S.e(motionEvent.getX() - pm.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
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
