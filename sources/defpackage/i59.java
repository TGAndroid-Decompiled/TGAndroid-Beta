package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
public class i59 extends FrameLayout {
    public final Paint a;
    private final Path b;
    public final h59 c;
    public float d;
    public float e;
    public float f;
    public boolean h;
    public hw7 n;

    public i59(Context context) {
        super(context);
        float f;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        paint.setColor(-16777216);
        if (Build.VERSION.SDK_INT >= 31 && hqa.o() >= 1) {
            if (hqa.o() == 2) {
                f = 1.0f;
            } else {
                f = 1.5f;
            }
            this.c = new g59(this, f);
        } else {
            this.c = new f59(this);
        }
        setIntensity(15.0f);
        setBlurIntensity(0.0f);
        setWillNotDraw(false);
    }

    public final void b(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, bm.M(32.0f));
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void draw(Canvas canvas) {
        if (!this.h) {
            super.draw(canvas);
            return;
        }
        this.c.d(new e78(this, (byte) 22), canvas);
    }

    public float getAvatarEndScale() {
        float min;
        int M;
        hw7 hw7Var = this.n;
        if (hw7Var == null) {
            return 0.8f;
        }
        boolean z = hw7Var.c;
        RectF rectF = hw7Var.e;
        if (z) {
            min = rectF.width() - bm.M(2.0f);
            M = bm.M(100.0f);
        } else {
            min = Math.min(rectF.width(), this.n.e.height());
            M = bm.M(100.0f);
        }
        return Math.min(0.8f, min / M);
    }

    public float getHiddenAvatarSizeDp() {
        hw7 hw7Var = this.n;
        if (hw7Var != null && hw7Var.c) {
            return (hw7Var.e.width() * 0.5f) / bm.p;
        }
        return 24.0f;
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        hw7 hw7Var;
        float f;
        byte b;
        boolean z;
        super.onSizeChanged(i, i2, i3, i4);
        Context context = getContext();
        if (Build.VERSION.SDK_INT >= 28) {
            ?? obj = new Object();
            int identifier = context.getResources().getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");
            if (identifier != 0) {
                String string = context.getString(identifier);
                if (!string.isEmpty()) {
                    String trim = string.trim();
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    int i5 = displayMetrics.widthPixels;
                    float f2 = displayMetrics.density;
                    byte b2 = 3;
                    byte b3 = 5;
                    boolean z2 = false;
                    if (trim.endsWith("@right")) {
                        f = i5;
                        trim = trim.substring(0, trim.length() - 6).trim();
                        b = 5;
                    } else if (trim.endsWith("@left")) {
                        trim = trim.substring(0, trim.length() - 5).trim();
                        f = 0.0f;
                        b = 3;
                    } else {
                        f = i5 / 2.0f;
                        b = 17;
                    }
                    boolean endsWith = trim.endsWith("@dp");
                    if (endsWith) {
                        trim = xu2.l(3, 0, trim);
                    }
                    if (trim.contains("@bottom")) {
                        trim = trim.split("@bottom", 2)[0].trim();
                    }
                    try {
                        yb8[] c = caf.c(trim);
                        Path path = new Path();
                        caf.f(c, path);
                        Matrix matrix = new Matrix();
                        if (endsWith) {
                            matrix.postScale(f2, f2);
                        }
                        matrix.postTranslate(f, 0.0f);
                        path.transform(matrix);
                        obj.d = path;
                        RectF rectF = new RectF();
                        path.computeBounds(rectF, true);
                        obj.e = rectF;
                        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                        if (b != 17 && Math.abs(rectF.centerX() - (displayMetrics2.widthPixels / 2.0f)) <= bm.M(2.0f)) {
                            b = 17;
                        }
                        if (b != 17 || rectF.left >= displayMetrics2.widthPixels / 4.0f) {
                            b2 = b;
                        }
                        if (b2 != 17 || rectF.right <= (displayMetrics2.widthPixels / 4.0f) * 3.0f) {
                            b3 = b2;
                        }
                        obj.a = b3;
                        if (!trim.contains("C") && !trim.contains("S") && !trim.contains("Q")) {
                            z = false;
                        } else {
                            z = true;
                        }
                        obj.b = z;
                        if (rectF.width() <= bm.M(32.0f) || rectF.width() <= rectF.height()) {
                            z2 = true;
                        }
                        obj.c = z2;
                        hw7Var = obj;
                    } catch (Throwable th) {
                        zf4.e("Failed to parse notch info", th);
                    }
                    this.n = hw7Var;
                    if ((hw7Var != null && hw7Var.a != 17) || getWidth() > getHeight()) {
                        this.n = null;
                    }
                    this.c.c(i, i2);
                }
            }
        }
        hw7Var = null;
        this.n = hw7Var;
        if (hw7Var != null) {
            this.n = null;
            this.c.c(i, i2);
        }
        this.n = null;
        this.c.c(i, i2);
    }

    public void setBlurIntensity(float f) {
        this.f = f;
        this.c.b(f);
        invalidate();
    }

    public void setGooeyEnabled(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setHideProgress(float f) {
        boolean z;
        setPullProgress(f);
        setBlurIntensity(Math.min((t7f.a(f, 0.2f, 0.7f) - 0.2f) / 0.5f, 0.75f));
        int i = 0;
        if (f > 0.0f && f < 1.0f) {
            z = true;
        } else {
            z = false;
        }
        setGooeyEnabled(z);
        if (f >= 1.0f) {
            i = 8;
        }
        setVisibility(i);
    }

    public void setIntensity(float f) {
        this.d = f;
        this.c.a(f);
        invalidate();
    }

    public void setPullProgress(float f) {
        this.e = f;
        invalidate();
    }
}
