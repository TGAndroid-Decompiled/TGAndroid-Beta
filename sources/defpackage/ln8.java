package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Locale;
import org.telegram.ui.PhotoViewer;
public final class ln8 extends FrameLayout {
    public float a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public final pp4 n;
    public final sza r;
    public final PhotoViewer s;

    public ln8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.s = photoViewer;
        this.a = 1.0f;
        this.c = true;
        pp4 pp4Var = new pp4(0.0f);
        this.n = pp4Var;
        sza szaVar = new sza(pp4Var);
        szaVar.m = oq1.k(0.0f, 750.0f, 1.0f);
        szaVar.b(new j30(this, (byte) 12));
        this.r = szaVar;
        setWillNotDraw(false);
    }

    public final void a(float f) {
        PhotoViewer photoViewer = this.s;
        photoViewer.r3.setAlpha(f);
        photoViewer.s3.setAlpha(f);
        if (this.b) {
            bwa bwaVar = photoViewer.r3;
            bwaVar.setPivotX(bwaVar.getWidth());
            bwa bwaVar2 = photoViewer.r3;
            bwaVar2.setPivotY(bwaVar2.getHeight());
            float f2 = 1.0f - f;
            float f3 = 1.0f - (0.1f * f2);
            photoViewer.r3.setScaleX(f3);
            photoViewer.r3.setScaleY(f3);
            igf igfVar = photoViewer.t3;
            if (igfVar.y != f2) {
                igfVar.y = f2;
                igfVar.v.invalidate();
                return;
            }
            return;
        }
        if (this.c) {
            setTranslationY((1.0f - f) * nm.O(24.0f));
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
                igf igfVar = photoViewer.t3;
                if (igfVar.y != 0.0f) {
                    igfVar.y = 0.0f;
                    igfVar.v.invalidate();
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
        yff yffVar = photoViewer.J2;
        if (yffVar != null) {
            f = ((float) yffVar.S()) / ((float) photoViewer.J2.U());
        } else {
            f = 0.0f;
        }
        if (photoViewer.Z2) {
            photoViewer.t3.h(false, f);
        }
        photoViewer.g8.setProgress(f);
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
            i3 = nm.M(48.0f);
            layoutParams.rightMargin = nm.M(47.0f);
        } else {
            if (imageView.getVisibility() != 4) {
                photoViewer.s3.setVisibility(4);
            }
            layoutParams.rightMargin = nm.M(12.0f);
            i3 = 0;
        }
        this.d = false;
        super.onMeasure(i, i2);
        yff yffVar = photoViewer.J2;
        long j = 0;
        if (yffVar != null) {
            long U = yffVar.U();
            if (U != -9223372036854775807L) {
                j = U;
            }
        } else {
            pm8 pm8Var = photoViewer.j0;
            if (pm8Var != null && pm8Var.y) {
                j = pm8Var.getVideoDuration();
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
        sza szaVar = this.r;
        szaVar.d();
        int i6 = this.h;
        pp4 pp4Var = this.n;
        if (i6 != 0) {
            float f = ceil;
            if (pp4Var.a != f) {
                szaVar.m.i = f;
                szaVar.h();
                this.h = ceil;
            }
        }
        igf igfVar = photoViewer.t3;
        int measuredHeight = getMeasuredHeight();
        igfVar.h = ((getMeasuredWidth() - nm.M(16.0f)) - ceil) - i3;
        igfVar.i = measuredHeight;
        View view = igfVar.v;
        if (view != null) {
            view.invalidate();
        }
        pp4Var.a = ceil;
        this.h = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        PhotoViewer photoViewer = this.s;
        if (photoViewer.t3.e(motionEvent.getX() - nm.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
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
