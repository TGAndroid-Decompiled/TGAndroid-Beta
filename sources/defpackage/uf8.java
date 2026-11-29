package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Locale;
import org.telegram.ui.PhotoViewer;
public final class uf8 extends FrameLayout {
    public float a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public final bm4 n;
    public final qsa r;
    public final PhotoViewer s;

    public uf8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.s = photoViewer;
        this.a = 1.0f;
        this.c = true;
        bm4 bm4Var = new bm4(0.0f);
        this.n = bm4Var;
        qsa qsaVar = new qsa(bm4Var);
        qsaVar.m = bq1.j(0.0f, 750.0f, 1.0f);
        qsaVar.b(new h20(this, (byte) 13));
        this.r = qsaVar;
        setWillNotDraw(false);
    }

    public final void a(float f) {
        PhotoViewer photoViewer = this.s;
        photoViewer.o3.setAlpha(f);
        photoViewer.p3.setAlpha(f);
        if (this.b) {
            yoa yoaVar = photoViewer.o3;
            yoaVar.setPivotX(yoaVar.getWidth());
            yoa yoaVar2 = photoViewer.o3;
            yoaVar2.setPivotY(yoaVar2.getHeight());
            float f2 = 1.0f - f;
            float f3 = 1.0f - (0.1f * f2);
            photoViewer.o3.setScaleX(f3);
            photoViewer.o3.setScaleY(f3);
            uic uicVar = photoViewer.q3;
            if (uicVar.y != f2) {
                uicVar.y = f2;
                uicVar.v.invalidate();
                return;
            }
            return;
        }
        if (this.c) {
            setTranslationY((1.0f - f) * hm.N(24.0f));
        }
        photoViewer.r3.setAlpha(f);
    }

    public final void b(float f) {
        if (this.a != f) {
            this.a = f;
            a(f);
        }
    }

    public final void c(boolean z) {
        if (this.b != z) {
            this.b = z;
            PhotoViewer photoViewer = this.s;
            if (z) {
                setTranslationY(0.0f);
                photoViewer.r3.setAlpha(1.0f);
            } else {
                photoViewer.o3.setScaleX(1.0f);
                photoViewer.o3.setScaleY(1.0f);
                uic uicVar = photoViewer.q3;
                if (uicVar.y != 0.0f) {
                    uicVar.y = 0.0f;
                    uicVar.v.invalidate();
                }
            }
            a(this.a);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.a = 0.0f;
        this.h = 0;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        super.onLayout(z, i, i2, i3, i4);
        PhotoViewer photoViewer = this.s;
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            f = ((float) micVar.S()) / ((float) photoViewer.G2.U());
        } else {
            f = 0.0f;
        }
        if (photoViewer.W2) {
            photoViewer.q3.h(false, f);
        }
        photoViewer.Y7.setProgress(f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        Locale locale;
        String format;
        this.d = true;
        PhotoViewer photoViewer = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) photoViewer.o3.getLayoutParams();
        int i4 = this.e;
        int i5 = this.f;
        ImageView imageView = photoViewer.p3;
        if (i4 > i5) {
            if (imageView.getVisibility() != 0) {
                photoViewer.p3.setVisibility(0);
            }
            i3 = hm.L(48.0f);
            layoutParams.rightMargin = hm.L(47.0f);
        } else {
            if (imageView.getVisibility() != 4) {
                photoViewer.p3.setVisibility(4);
            }
            layoutParams.rightMargin = hm.L(12.0f);
            i3 = 0;
        }
        this.d = false;
        super.onMeasure(i, i2);
        mic micVar = photoViewer.G2;
        long j = 0;
        if (micVar != null) {
            long U = micVar.U();
            if (U != -9223372036854775807L) {
                j = U;
            }
        } else {
            xe8 xe8Var = photoViewer.g0;
            if (xe8Var != null && xe8Var.y) {
                j = xe8Var.getVideoDuration();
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
        int ceil = (int) Math.ceil(photoViewer.o3.getPaint().measureText(String.format(locale, "%1$s / %1$s", format)));
        qsa qsaVar = this.r;
        qsaVar.d();
        int i6 = this.h;
        bm4 bm4Var = this.n;
        if (i6 != 0) {
            float f = ceil;
            if (bm4Var.a != f) {
                qsaVar.m.i = f;
                qsaVar.h();
                this.h = ceil;
            }
        }
        uic uicVar = photoViewer.q3;
        int measuredHeight = getMeasuredHeight();
        uicVar.h = ((getMeasuredWidth() - hm.L(16.0f)) - ceil) - i3;
        uicVar.i = measuredHeight;
        View view = uicVar.v;
        if (view != null) {
            view.invalidate();
        }
        bm4Var.a = ceil;
        this.h = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        PhotoViewer photoViewer = this.s;
        if (photoViewer.q3.e(motionEvent.getX() - hm.L(2.0f), motionEvent.getY(), motionEvent.getAction())) {
            getParent().requestDisallowInterceptTouchEvent(true);
            photoViewer.r3.invalidate();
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
