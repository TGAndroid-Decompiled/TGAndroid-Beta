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
public final class q53 extends FrameLayout {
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
    public p53 w;

    public q53(Context context) {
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
        imageView.setImageResource(2131232296);
        imageView.setBackgroundDrawable(aje.d0(1090519039, 1, -1));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final q53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q53 q53Var = this.b;
                switch (b) {
                    case 0:
                        p53 p53Var = q53Var.w;
                        if (p53Var != null) {
                            q53Var.setMirrored(p53Var.a());
                            return;
                        }
                        return;
                    case 1:
                        p53 p53Var2 = q53Var.w;
                        if (p53Var2 != null) {
                            p53Var2.b();
                            return;
                        }
                        return;
                    default:
                        p53 p53Var3 = q53Var.w;
                        if (p53Var3 != null) {
                            q53Var.setRotated(p53Var3.d());
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setOnLongClickListener(new ku(this, (byte) 3));
        imageView.setContentDescription(ki6.M0(2131754835, null));
        addView(imageView, nqh.e(70, 64, 19));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232294);
        imageView2.setBackgroundDrawable(aje.d0(1090519039, 1, -1));
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final q53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q53 q53Var = this.b;
                switch (b) {
                    case 0:
                        p53 p53Var = q53Var.w;
                        if (p53Var != null) {
                            q53Var.setMirrored(p53Var.a());
                            return;
                        }
                        return;
                    case 1:
                        p53 p53Var2 = q53Var.w;
                        if (p53Var2 != null) {
                            p53Var2.b();
                            return;
                        }
                        return;
                    default:
                        p53 p53Var3 = q53Var.w;
                        if (p53Var3 != null) {
                            q53Var.setRotated(p53Var3.d());
                            return;
                        }
                        return;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setContentDescription(ki6.M0(2131754918, null));
        addView(imageView2, nqh.e(70, 64, 19));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232297);
        imageView3.setBackgroundDrawable(aje.d0(1090519039, 1, -1));
        imageView3.setScaleType(scaleType);
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final q53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q53 q53Var = this.b;
                switch (b) {
                    case 0:
                        p53 p53Var = q53Var.w;
                        if (p53Var != null) {
                            q53Var.setMirrored(p53Var.a());
                            return;
                        }
                        return;
                    case 1:
                        p53 p53Var2 = q53Var.w;
                        if (p53Var2 != null) {
                            p53Var2.b();
                            return;
                        }
                        return;
                    default:
                        p53 p53Var3 = q53Var.w;
                        if (p53Var3 != null) {
                            q53Var.setRotated(p53Var3.d());
                            return;
                        }
                        return;
                }
            }
        });
        imageView3.setContentDescription(ki6.M0(2131754778, null));
        addView(imageView3, nqh.e(70, 64, 21));
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(nm.M(14.0f));
        setWillNotDraw(false);
        b(0.0f);
    }

    public final void a(Canvas canvas, int i, float f, int i2, int i3, boolean z, Paint paint) {
        int cos;
        int M;
        int i4;
        int M2 = (int) ((i2 / 2.0f) - nm.M(70.0f));
        int cos2 = (i2 / 2) + ((int) (Math.cos(Math.toRadians(90.0f - ((i * 5) + f))) * M2));
        float abs = Math.abs(cos) / M2;
        int min = Math.min(255, Math.max(0, (int) ((1.0f - (abs * abs)) * 255.0f)));
        if (z) {
            paint = this.b;
        }
        Paint paint2 = paint;
        paint2.setAlpha(min);
        if (z) {
            M = nm.M(16.0f);
            i4 = 4;
        } else {
            M = nm.M(12.0f);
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
                q53 q53Var = this;
                Canvas canvas2 = canvas;
                q53Var.a(canvas2, i, f2, width, height, z, paint);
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
                    q53Var.a(canvas2, i3, f2, width, height, z2, paint2);
                }
                i = i2 + 1;
                this = q53Var;
                canvas = canvas2;
            } else {
                q53 q53Var2 = this;
                Canvas canvas3 = canvas;
                paint3.setAlpha(255);
                RectF rectF = q53Var2.r;
                rectF.left = (width - nm.M(2.5f)) / 2;
                rectF.top = vs8.E(22.0f, height, 2);
                rectF.right = (nm.M(2.5f) + width) / 2;
                rectF.bottom = (nm.M(22.0f) + height) / 2;
                canvas3.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), paint3);
                String str = q53Var2.f;
                TextPaint textPaint = q53Var2.h;
                canvas3.drawText(q53Var2.f, (width - textPaint.measureText(str)) / 2.0f, nm.M(14.0f), textPaint);
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), nm.M(400.0f)), 1073741824), i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        if (actionMasked == 0) {
            this.s = x;
            p53 p53Var = this.w;
            if (p53Var != null) {
                p53Var.e();
                return true;
            }
        } else if (actionMasked != 1 && actionMasked != 3) {
            if (actionMasked == 2) {
                float y = emb.y(this.n, (float) ((((this.s - x) / nm.p) / 3.141592653589793d) / 1.649999976158142d), 45.0f, -45.0f);
                if (Build.VERSION.SDK_INT >= 27) {
                    try {
                        if ((Math.abs(y - 45.0f) < 0.001f && Math.abs(this.n - 45.0f) >= 0.001f) || (Math.abs(y - (-45.0f)) < 0.001f && Math.abs(this.n - (-45.0f)) >= 0.001f)) {
                            performHapticFeedback(3, 1);
                        } else if (Math.floor(this.n / 2.5f) != Math.floor(y / 2.5f)) {
                            nm.c4(this);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (Math.abs(y - this.n) > 0.001d) {
                    if (Math.abs(y) < 0.05d) {
                        y = 0.0f;
                    }
                    b(y);
                    p53 p53Var2 = this.w;
                    if (p53Var2 != null) {
                        p53Var2.f(this.n);
                    }
                    this.s = x;
                }
            }
        } else {
            p53 p53Var3 = this.w;
            if (p53Var3 != null) {
                p53Var3.c();
            }
            nm.k2(String.format("%.1f°", Float.valueOf(this.n)));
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

    public void setListener(p53 p53Var) {
        this.w = p53Var;
    }

    public void setMirrored(boolean z) {
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (z) {
            porterDuffColorFilter = new PorterDuffColorFilter(aje.v0(null, aje.ig, false), PorterDuff.Mode.MULTIPLY);
        }
        this.e.setColorFilter(porterDuffColorFilter);
    }

    public void setRotated(boolean z) {
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (z) {
            porterDuffColorFilter = new PorterDuffColorFilter(aje.v0(null, aje.ig, false), PorterDuff.Mode.MULTIPLY);
        }
        this.d.setColorFilter(porterDuffColorFilter);
    }

    public void setFreeform(boolean z) {
    }
}
