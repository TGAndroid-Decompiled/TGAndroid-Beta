package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Locale;
import org.telegram.ui.PhotoViewer;
public final class eu8 extends FrameLayout {
    public float a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public final mt4 n;
    public final z8b r;
    public final PhotoViewer s;

    public eu8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.s = photoViewer;
        this.a = 1.0f;
        this.c = true;
        mt4 mt4Var = new mt4(0.0f);
        this.n = mt4Var;
        z8b z8bVar = new z8b(mt4Var);
        z8bVar.m = xr1.k(0.0f, 750.0f, 1.0f);
        z8bVar.b(new y30(this, (byte) 12));
        this.r = z8bVar;
        setWillNotDraw(false);
    }

    public final void a(float f) {
        PhotoViewer photoViewer = this.s;
        photoViewer.r3.setAlpha(f);
        photoViewer.s3.setAlpha(f);
        if (this.b) {
            i5b i5bVar = photoViewer.r3;
            i5bVar.setPivotX(i5bVar.getWidth());
            i5b i5bVar2 = photoViewer.r3;
            i5bVar2.setPivotY(i5bVar2.getHeight());
            float f2 = 1.0f - f;
            float f3 = 1.0f - (0.1f * f2);
            photoViewer.r3.setScaleX(f3);
            photoViewer.r3.setScaleY(f3);
            ame ameVar = photoViewer.t3;
            if (ameVar.y != f2) {
                ameVar.y = f2;
                ameVar.v.invalidate();
                return;
            }
            return;
        }
        if (this.c) {
            setTranslationY((1.0f - f) * an.O(24.0f));
        }
        photoViewer.u3.setAlpha(f);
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
                photoViewer.u3.setAlpha(1.0f);
            } else {
                photoViewer.r3.setScaleX(1.0f);
                photoViewer.r3.setScaleY(1.0f);
                ame ameVar = photoViewer.t3;
                if (ameVar.y != 0.0f) {
                    ameVar.y = 0.0f;
                    ameVar.v.invalidate();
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
        rle rleVar = photoViewer.J2;
        if (rleVar != null) {
            f = ((float) rleVar.S()) / ((float) photoViewer.J2.U());
        } else {
            f = 0.0f;
        }
        if (photoViewer.Z2) {
            photoViewer.t3.h(false, f);
        }
        photoViewer.c8.setProgress(f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        Locale locale;
        String format;
        this.d = true;
        PhotoViewer photoViewer = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) photoViewer.r3.getLayoutParams();
        int i4 = this.e;
        int i5 = this.f;
        ImageView imageView = photoViewer.s3;
        if (i4 > i5) {
            if (imageView.getVisibility() != 0) {
                photoViewer.s3.setVisibility(0);
            }
            i3 = an.M(48.0f);
            layoutParams.rightMargin = an.M(47.0f);
        } else {
            if (imageView.getVisibility() != 4) {
                photoViewer.s3.setVisibility(4);
            }
            layoutParams.rightMargin = an.M(12.0f);
            i3 = 0;
        }
        this.d = false;
        super.onMeasure(i, i2);
        rle rleVar = photoViewer.J2;
        long j = 0;
        if (rleVar != null) {
            long U = rleVar.U();
            if (U != -9223372036854775807L) {
                j = U;
            }
        } else {
            ht8 ht8Var = photoViewer.j0;
            if (ht8Var != null && ht8Var.y) {
                j = ht8Var.getVideoDuration();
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
        int ceil = (int) Math.ceil(photoViewer.r3.getPaint().measureText(String.format(locale, "%1$s / %1$s", format)));
        z8b z8bVar = this.r;
        z8bVar.d();
        int i6 = this.h;
        mt4 mt4Var = this.n;
        if (i6 != 0) {
            float f = ceil;
            if (mt4Var.a != f) {
                z8bVar.m.i = f;
                z8bVar.h();
                this.h = ceil;
            }
        }
        ame ameVar = photoViewer.t3;
        int measuredHeight = getMeasuredHeight();
        ameVar.h = ((getMeasuredWidth() - an.M(16.0f)) - ceil) - i3;
        ameVar.i = measuredHeight;
        View view = ameVar.v;
        if (view != null) {
            view.invalidate();
        }
        mt4Var.a = ceil;
        this.h = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        PhotoViewer photoViewer = this.s;
        if (photoViewer.t3.e(motionEvent.getX() - an.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
            getParent().requestDisallowInterceptTouchEvent(true);
            photoViewer.u3.invalidate();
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
