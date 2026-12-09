package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class c63 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public String f;
    public final TextPaint h;
    public float n;
    public final RectF r;
    public float s;
    public b63 w;

    public c63(Context context) {
        super(context);
        this.r = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setAlpha(255);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(style);
        paint2.setColor(-11420173);
        paint2.setAlpha(255);
        paint2.setAntiAlias(true);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232291);
        imageView.setBackgroundDrawable(nwb.f0(1090519039, 1, -1));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final c63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c63 c63Var = this.b;
                switch (b) {
                    case 0:
                        b63 b63Var = c63Var.w;
                        if (b63Var != null) {
                            c63Var.setMirrored(b63Var.a());
                            return;
                        }
                        return;
                    case 1:
                        b63 b63Var2 = c63Var.w;
                        if (b63Var2 != null) {
                            b63Var2.b();
                            return;
                        }
                        return;
                    default:
                        b63 b63Var3 = c63Var.w;
                        if (b63Var3 != null) {
                            c63Var.setRotated(b63Var3.d());
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setOnLongClickListener(new xt(this, (byte) 3));
        imageView.setContentDescription(kh6.M0(2131754835, null));
        addView(imageView, k1f.e(70, 64, 19));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232289);
        imageView2.setBackgroundDrawable(nwb.f0(1090519039, 1, -1));
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final c63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c63 c63Var = this.b;
                switch (b) {
                    case 0:
                        b63 b63Var = c63Var.w;
                        if (b63Var != null) {
                            c63Var.setMirrored(b63Var.a());
                            return;
                        }
                        return;
                    case 1:
                        b63 b63Var2 = c63Var.w;
                        if (b63Var2 != null) {
                            b63Var2.b();
                            return;
                        }
                        return;
                    default:
                        b63 b63Var3 = c63Var.w;
                        if (b63Var3 != null) {
                            c63Var.setRotated(b63Var3.d());
                            return;
                        }
                        return;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setContentDescription(kh6.M0(2131754918, null));
        addView(imageView2, k1f.e(70, 64, 19));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232292);
        imageView3.setBackgroundDrawable(nwb.f0(1090519039, 1, -1));
        imageView3.setScaleType(scaleType);
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final c63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c63 c63Var = this.b;
                switch (b) {
                    case 0:
                        b63 b63Var = c63Var.w;
                        if (b63Var != null) {
                            c63Var.setMirrored(b63Var.a());
                            return;
                        }
                        return;
                    case 1:
                        b63 b63Var2 = c63Var.w;
                        if (b63Var2 != null) {
                            b63Var2.b();
                            return;
                        }
                        return;
                    default:
                        b63 b63Var3 = c63Var.w;
                        if (b63Var3 != null) {
                            c63Var.setRotated(b63Var3.d());
                            return;
                        }
                        return;
                }
            }
        });
        imageView3.setContentDescription(kh6.M0(2131754778, null));
        addView(imageView3, k1f.e(70, 64, 21));
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(bm.M(14.0f));
        setWillNotDraw(false);
        b(0.0f);
    }

    public final void a(Canvas canvas, int i, float f, int i2, int i3, boolean z, Paint paint) {
        int cos;
        int M;
        int i4;
        int M2 = (int) ((i2 / 2.0f) - bm.M(70.0f));
        int cos2 = (i2 / 2) + ((int) (Math.cos(Math.toRadians(90.0f - ((i * 5) + f))) * M2));
        float abs = Math.abs(cos) / M2;
        int min = Math.min(255, Math.max(0, (int) ((1.0f - (abs * abs)) * 255.0f)));
        if (z) {
            paint = this.b;
        }
        Paint paint2 = paint;
        paint2.setAlpha(min);
        if (z) {
            M = bm.M(16.0f);
            i4 = 4;
        } else {
            M = bm.M(12.0f);
            i4 = 2;
        }
        int i5 = i4 / 2;
        canvas.drawRect(cos2 - i5, (i3 - M) / 2, cos2 + i5, (i3 + M) / 2, paint2);
    }

    public final void b(float f) {
        this.n = f;
        if (Math.abs(f) < 0.099d) {
            f = Math.abs(f);
        }
        this.f = String.format("%.1fº", Float.valueOf(f));
        invalidate();
    }

    @Override
    public float getRotation() {
        return this.n;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        Paint paint;
        boolean z;
        Paint paint2;
        boolean z2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        float f2 = ((-this.n) * 2.0f) % 5.0f;
        int floor = (int) Math.floor(f / 5.0f);
        int i = 0;
        while (true) {
            Paint paint3 = this.b;
            if (i < 16) {
                Paint paint4 = this.a;
                if (i >= floor && (i != 0 || f2 >= 0.0f)) {
                    paint = paint4;
                } else {
                    paint = paint3;
                }
                if (i != floor && (i != 0 || floor != -1)) {
                    z = false;
                } else {
                    z = true;
                }
                c63 c63Var = this;
                Canvas canvas2 = canvas;
                c63Var.a(canvas2, i, f2, width, height, z, paint);
                int i2 = i;
                if (i2 != 0) {
                    int i3 = -i2;
                    if (i3 > floor) {
                        paint2 = paint3;
                    } else {
                        paint2 = paint4;
                    }
                    if (i3 == floor + 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c63Var.a(canvas2, i3, f2, width, height, z2, paint2);
                }
                i = i2 + 1;
                this = c63Var;
                canvas = canvas2;
            } else {
                c63 c63Var2 = this;
                Canvas canvas3 = canvas;
                paint3.setAlpha(255);
                RectF rectF = c63Var2.r;
                rectF.left = (width - bm.M(2.5f)) / 2;
                rectF.top = js8.E(22.0f, height, 2);
                rectF.right = (bm.M(2.5f) + width) / 2;
                rectF.bottom = (bm.M(22.0f) + height) / 2;
                canvas3.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), paint3);
                String str = c63Var2.f;
                TextPaint textPaint = c63Var2.h;
                canvas3.drawText(c63Var2.f, (width - textPaint.measureText(str)) / 2.0f, bm.M(14.0f), textPaint);
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), bm.M(400.0f)), 1073741824), i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        if (actionMasked == 0) {
            this.s = x;
            b63 b63Var = this.w;
            if (b63Var != null) {
                b63Var.e();
                return true;
            }
        } else if (actionMasked != 1 && actionMasked != 3) {
            if (actionMasked == 2) {
                float f = kwb.f(this.n, (float) ((((this.s - x) / bm.p) / 3.141592653589793d) / 1.649999976158142d), 45.0f, -45.0f);
                if (Build.VERSION.SDK_INT >= 27) {
                    try {
                        if ((Math.abs(f - 45.0f) < 0.001f && Math.abs(this.n - 45.0f) >= 0.001f) || (Math.abs(f - (-45.0f)) < 0.001f && Math.abs(this.n - (-45.0f)) >= 0.001f)) {
                            performHapticFeedback(3, 1);
                        } else if (Math.floor(this.n / 2.5f) != Math.floor(f / 2.5f)) {
                            bm.Z3(this);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (Math.abs(f - this.n) > 0.001d) {
                    if (Math.abs(f) < 0.05d) {
                        f = 0.0f;
                    }
                    b(f);
                    b63 b63Var2 = this.w;
                    if (b63Var2 != null) {
                        b63Var2.f(this.n);
                    }
                    this.s = x;
                }
            }
        } else {
            b63 b63Var3 = this.w;
            if (b63Var3 != null) {
                b63Var3.c();
            }
            bm.j2(String.format("%.1f°", Float.valueOf(this.n)));
            return true;
        }
        return true;
    }

    public void setAspectLock(boolean z) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (z) {
            porterDuffColorFilter = new PorterDuffColorFilter(-11420173, PorterDuff.Mode.MULTIPLY);
        } else {
            porterDuffColorFilter = null;
        }
        this.c.setColorFilter(porterDuffColorFilter);
    }

    public void setListener(b63 b63Var) {
        this.w = b63Var;
    }

    public void setMirrored(boolean z) {
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (z) {
            porterDuffColorFilter = new PorterDuffColorFilter(nwb.x0(null, nwb.og, false), PorterDuff.Mode.MULTIPLY);
        }
        this.e.setColorFilter(porterDuffColorFilter);
    }

    public void setRotated(boolean z) {
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (z) {
            porterDuffColorFilter = new PorterDuffColorFilter(nwb.x0(null, nwb.og, false), PorterDuff.Mode.MULTIPLY);
        }
        this.d.setColorFilter(porterDuffColorFilter);
    }

    public void setFreeform(boolean z) {
    }
}
