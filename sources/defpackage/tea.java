package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class tea extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final ns4 f;
    public final j7b h;
    public final qn n;
    public final SecretMediaViewer r;

    public tea(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        ns4 ns4Var = new ns4(0.0f);
        this.f = ns4Var;
        j7b j7bVar = new j7b(ns4Var);
        j7bVar.m = fr1.k(0.0f, 750.0f, 1.0f);
        j7bVar.b(new z20(this, (byte) 15));
        this.h = j7bVar;
        this.n = new qn("progress", (byte) 16);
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
        kr8 kr8Var = secretMediaViewer.H;
        if (kr8Var != null) {
            f = ((float) kr8Var.S()) / ((float) secretMediaViewer.H.U());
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
        ((FrameLayout.LayoutParams) secretMediaViewer.U.getLayoutParams()).rightMargin = cm.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        kr8 kr8Var = secretMediaViewer.H;
        long j = 0;
        if (kr8Var != null) {
            long U = kr8Var.U();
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
        j7b j7bVar = this.h;
        j7bVar.d();
        int i3 = this.e;
        ns4 ns4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (ns4Var.a != f) {
                j7bVar.m.i = f;
                j7bVar.h();
                this.e = ceil;
            }
        }
        k0d k0dVar = secretMediaViewer.S;
        int y = ny6.y(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        k0dVar.h = y;
        k0dVar.i = measuredHeight;
        View view = k0dVar.v;
        if (view != null) {
            view.invalidate();
        }
        ns4Var.a = ceil;
        this.e = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.S.e(motionEvent.getX() - cm.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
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
