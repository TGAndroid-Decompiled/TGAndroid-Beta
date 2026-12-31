package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Locale;
import org.telegram.ui.PhotoViewer;
public final class qi8 extends FrameLayout {
    public float a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public final dn4 n;
    public final ata r;
    public final PhotoViewer s;

    public qi8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.s = photoViewer;
        this.a = 1.0f;
        this.c = true;
        dn4 dn4Var = new dn4(0.0f);
        this.n = dn4Var;
        ata ataVar = new ata(dn4Var);
        ataVar.m = vp1.k(0.0f, 750.0f, 1.0f);
        ataVar.b(new e30(this, (byte) 12));
        this.r = ataVar;
        setWillNotDraw(false);
    }

    public final void a(float f) {
        PhotoViewer photoViewer = this.s;
        photoViewer.r3.setAlpha(f);
        photoViewer.s3.setAlpha(f);
        if (this.b) {
            kpa kpaVar = photoViewer.r3;
            kpaVar.setPivotX(kpaVar.getWidth());
            kpa kpaVar2 = photoViewer.r3;
            kpaVar2.setPivotY(kpaVar2.getHeight());
            float f2 = 1.0f - f;
            float f3 = 1.0f - (0.1f * f2);
            photoViewer.r3.setScaleX(f3);
            photoViewer.r3.setScaleY(f3);
            kof kofVar = photoViewer.t3;
            if (kofVar.y != f2) {
                kofVar.y = f2;
                kofVar.v.invalidate();
                return;
            }
            return;
        }
        if (this.c) {
            setTranslationY((1.0f - f) * pm.O(24.0f));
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
                kof kofVar = photoViewer.t3;
                if (kofVar.y != 0.0f) {
                    kofVar.y = 0.0f;
                    kofVar.v.invalidate();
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
        bof bofVar = photoViewer.J2;
        if (bofVar != null) {
            f = ((float) bofVar.S()) / ((float) photoViewer.J2.U());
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
            i3 = pm.M(48.0f);
            layoutParams.rightMargin = pm.M(47.0f);
        } else {
            if (imageView.getVisibility() != 4) {
                photoViewer.s3.setVisibility(4);
            }
            layoutParams.rightMargin = pm.M(12.0f);
            i3 = 0;
        }
        this.d = false;
        super.onMeasure(i, i2);
        bof bofVar = photoViewer.J2;
        long j = 0;
        if (bofVar != null) {
            long U = bofVar.U();
            if (U != -9223372036854775807L) {
                j = U;
            }
        } else {
            uh8 uh8Var = photoViewer.j0;
            if (uh8Var != null && uh8Var.y) {
                j = uh8Var.getVideoDuration();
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
        ata ataVar = this.r;
        ataVar.d();
        int i6 = this.h;
        dn4 dn4Var = this.n;
        if (i6 != 0) {
            float f = ceil;
            if (dn4Var.a != f) {
                ataVar.m.i = f;
                ataVar.h();
                this.h = ceil;
            }
        }
        kof kofVar = photoViewer.t3;
        int measuredHeight = getMeasuredHeight();
        kofVar.h = ((getMeasuredWidth() - pm.M(16.0f)) - ceil) - i3;
        kofVar.i = measuredHeight;
        View view = kofVar.v;
        if (view != null) {
            view.invalidate();
        }
        dn4Var.a = ceil;
        this.h = ceil;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        PhotoViewer photoViewer = this.s;
        if (photoViewer.t3.e(motionEvent.getX() - pm.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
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
