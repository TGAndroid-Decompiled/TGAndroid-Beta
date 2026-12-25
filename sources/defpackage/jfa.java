package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;
public final class jfa extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final rt4 f;
    public final h8b h;
    public final ro n;
    public final SecretMediaViewer r;

    public jfa(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        rt4 rt4Var = new rt4(0.0f);
        this.f = rt4Var;
        h8b h8bVar = new h8b(rt4Var);
        h8bVar.m = bs1.k(0.0f, 750.0f, 1.0f);
        h8bVar.b(new a40(this, (byte) 15));
        this.h = h8bVar;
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
        yr8 yr8Var = secretMediaViewer.H;
        if (yr8Var != null) {
            f = ((float) yr8Var.S()) / ((float) secretMediaViewer.H.U());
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
        yr8 yr8Var = secretMediaViewer.H;
        long j = 0;
        if (yr8Var != null) {
            long U = yr8Var.U();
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
        h8b h8bVar = this.h;
        h8bVar.d();
        int i3 = this.e;
        rt4 rt4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (rt4Var.a != f) {
                h8bVar.m.i = f;
                h8bVar.h();
                this.e = ceil;
            }
        }
        i1d i1dVar = secretMediaViewer.S;
        int z = jz6.z(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        i1dVar.h = z;
        i1dVar.i = measuredHeight;
        View view = i1dVar.v;
        if (view != null) {
            view.invalidate();
        }
        rt4Var.a = ceil;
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
