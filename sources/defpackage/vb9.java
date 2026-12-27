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
public class vb9 extends FrameLayout {
    public final Paint a;
    private final Path b;
    public final ub9 c;
    public float d;
    public float e;
    public float f;
    public boolean h;
    public n28 n;

    public vb9(Context context) {
        super(context);
        float f;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        paint.setColor(-16777216);
        if (Build.VERSION.SDK_INT >= 31 && pxa.o() >= 1) {
            if (pxa.o() == 2) {
                f = 1.0f;
            } else {
                f = 1.5f;
            }
            this.c = new tb9(this, f);
        } else {
            this.c = new sb9(this);
        }
        setIntensity(15.0f);
        setBlurIntensity(0.0f);
        setWillNotDraw(false);
    }

    public final void b(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, an.M(32.0f));
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void draw(Canvas canvas) {
        if (!this.h) {
            super.draw(canvas);
            return;
        }
        this.c.a(new ha8(this, (byte) 25), canvas);
    }

    public float getAvatarEndScale() {
        float min;
        int M;
        n28 n28Var = this.n;
        if (n28Var == null) {
            return 0.8f;
        }
        boolean z = n28Var.c;
        RectF rectF = n28Var.e;
        if (z) {
            min = rectF.width() - an.M(2.0f);
            M = an.M(100.0f);
        } else {
            min = Math.min(rectF.width(), this.n.e.height());
            M = an.M(100.0f);
        }
        return Math.min(0.8f, min / M);
    }

    public float getHiddenAvatarSizeDp() {
        n28 n28Var = this.n;
        if (n28Var != null && n28Var.c) {
            return (n28Var.e.width() * 0.5f) / an.p;
        }
        return 24.0f;
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        n28 n28Var;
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
                        trim = sw2.n(3, 0, trim);
                    }
                    if (trim.contains("@bottom")) {
                        trim = trim.split("@bottom", 2)[0].trim();
                    }
                    try {
                        hi8[] c = m3h.c(trim);
                        Path path = new Path();
                        m3h.f(c, path);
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
                        if (b != 17 && Math.abs(rectF.centerX() - (displayMetrics2.widthPixels / 2.0f)) <= an.M(2.0f)) {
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
                        if (rectF.width() <= an.M(32.0f) || rectF.width() <= rectF.height()) {
                            z2 = true;
                        }
                        obj.c = z2;
                        n28Var = obj;
                    } catch (Throwable th) {
                        mk4.e("Failed to parse notch info", th);
                    }
                    this.n = n28Var;
                    if ((n28Var != null && n28Var.a != 17) || getWidth() > getHeight()) {
                        this.n = null;
                    }
                    this.c.d(i, i2);
                }
            }
        }
        n28Var = null;
        this.n = n28Var;
        if (n28Var != null) {
            this.n = null;
            this.c.d(i, i2);
        }
        this.n = null;
        this.c.d(i, i2);
    }

    public void setBlurIntensity(float f) {
        this.f = f;
        this.c.c(f);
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
        setBlurIntensity(Math.min((x0h.a(f, 0.2f, 0.7f) - 0.2f) / 0.5f, 0.75f));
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
        this.c.b(f);
        invalidate();
    }

    public void setPullProgress(float f) {
        this.e = f;
        invalidate();
    }
}
