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
public final class v83 extends FrameLayout {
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
    public u83 w;

    public v83(Context context) {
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
        imageView.setBackgroundDrawable(l8c.d0(1090519039, 1, -1));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final v83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                v83 v83Var = this.b;
                switch (b) {
                    case 0:
                        u83 u83Var = v83Var.w;
                        if (u83Var != null) {
                            v83Var.setMirrored(u83Var.a());
                            return;
                        }
                        return;
                    case 1:
                        u83 u83Var2 = v83Var.w;
                        if (u83Var2 != null) {
                            u83Var2.b();
                            return;
                        }
                        return;
                    default:
                        u83 u83Var3 = v83Var.w;
                        if (u83Var3 != null) {
                            v83Var.setRotated(u83Var3.d());
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setOnLongClickListener(new av(this, (byte) 3));
        imageView.setContentDescription(xo6.M0(2131754835, null));
        addView(imageView, mgf.e(70, 64, 19));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232294);
        imageView2.setBackgroundDrawable(l8c.d0(1090519039, 1, -1));
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final v83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                v83 v83Var = this.b;
                switch (b) {
                    case 0:
                        u83 u83Var = v83Var.w;
                        if (u83Var != null) {
                            v83Var.setMirrored(u83Var.a());
                            return;
                        }
                        return;
                    case 1:
                        u83 u83Var2 = v83Var.w;
                        if (u83Var2 != null) {
                            u83Var2.b();
                            return;
                        }
                        return;
                    default:
                        u83 u83Var3 = v83Var.w;
                        if (u83Var3 != null) {
                            v83Var.setRotated(u83Var3.d());
                            return;
                        }
                        return;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setContentDescription(xo6.M0(2131754918, null));
        addView(imageView2, mgf.e(70, 64, 19));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232297);
        imageView3.setBackgroundDrawable(l8c.d0(1090519039, 1, -1));
        imageView3.setScaleType(scaleType);
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final v83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                v83 v83Var = this.b;
                switch (b) {
                    case 0:
                        u83 u83Var = v83Var.w;
                        if (u83Var != null) {
                            v83Var.setMirrored(u83Var.a());
                            return;
                        }
                        return;
                    case 1:
                        u83 u83Var2 = v83Var.w;
                        if (u83Var2 != null) {
                            u83Var2.b();
                            return;
                        }
                        return;
                    default:
                        u83 u83Var3 = v83Var.w;
                        if (u83Var3 != null) {
                            v83Var.setRotated(u83Var3.d());
                            return;
                        }
                        return;
                }
            }
        });
        imageView3.setContentDescription(xo6.M0(2131754778, null));
        addView(imageView3, mgf.e(70, 64, 21));
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(cn.M(14.0f));
        setWillNotDraw(false);
        b(0.0f);
    }

    public final void a(Canvas canvas, int i, float f, int i2, int i3, boolean z, Paint paint) {
        int cos;
        int M;
        int i4;
        int M2 = (int) ((i2 / 2.0f) - cn.M(70.0f));
        int cos2 = (i2 / 2) + ((int) (Math.cos(Math.toRadians(90.0f - ((i * 5) + f))) * M2));
        float abs = Math.abs(cos) / M2;
        int min = Math.min(255, Math.max(0, (int) ((1.0f - (abs * abs)) * 255.0f)));
        if (z) {
            paint = this.b;
        }
        Paint paint2 = paint;
        paint2.setAlpha(min);
        if (z) {
            M = cn.M(16.0f);
            i4 = 4;
        } else {
            M = cn.M(12.0f);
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
                v83 v83Var = this;
                Canvas canvas2 = canvas;
                v83Var.a(canvas2, i, f2, width, height, z, paint);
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
                    v83Var.a(canvas2, i3, f2, width, height, z2, paint2);
                }
                i = i2 + 1;
                this = v83Var;
                canvas = canvas2;
            } else {
                v83 v83Var2 = this;
                Canvas canvas3 = canvas;
                paint3.setAlpha(255);
                RectF rectF = v83Var2.r;
                rectF.left = (width - cn.M(2.5f)) / 2;
                rectF.top = j19.E(22.0f, height, 2);
                rectF.right = (cn.M(2.5f) + width) / 2;
                rectF.bottom = (cn.M(22.0f) + height) / 2;
                canvas3.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), paint3);
                String str = v83Var2.f;
                TextPaint textPaint = v83Var2.h;
                canvas3.drawText(v83Var2.f, (width - textPaint.measureText(str)) / 2.0f, cn.M(14.0f), textPaint);
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), cn.M(400.0f)), 1073741824), i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        if (actionMasked == 0) {
            this.s = x;
            u83 u83Var = this.w;
            if (u83Var != null) {
                u83Var.e();
                return true;
            }
        } else if (actionMasked != 1 && actionMasked != 3) {
            if (actionMasked == 2) {
                float y = xyb.y(this.n, (float) ((((this.s - x) / cn.p) / 3.141592653589793d) / 1.649999976158142d), 45.0f, -45.0f);
                if (Build.VERSION.SDK_INT >= 27) {
                    try {
                        if ((Math.abs(y - 45.0f) < 0.001f && Math.abs(this.n - 45.0f) >= 0.001f) || (Math.abs(y - (-45.0f)) < 0.001f && Math.abs(this.n - (-45.0f)) >= 0.001f)) {
                            performHapticFeedback(3, 1);
                        } else if (Math.floor(this.n / 2.5f) != Math.floor(y / 2.5f)) {
                            cn.b4(this);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (Math.abs(y - this.n) > 0.001d) {
                    if (Math.abs(y) < 0.05d) {
                        y = 0.0f;
                    }
                    b(y);
                    u83 u83Var2 = this.w;
                    if (u83Var2 != null) {
                        u83Var2.f(this.n);
                    }
                    this.s = x;
                }
            }
        } else {
            u83 u83Var3 = this.w;
            if (u83Var3 != null) {
                u83Var3.c();
            }
            cn.k2(String.format("%.1f°", Float.valueOf(this.n)));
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

    public void setListener(u83 u83Var) {
        this.w = u83Var;
    }

    public void setMirrored(boolean z) {
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (z) {
            porterDuffColorFilter = new PorterDuffColorFilter(l8c.v0(null, l8c.ig, false), PorterDuff.Mode.MULTIPLY);
        }
        this.e.setColorFilter(porterDuffColorFilter);
    }

    public void setRotated(boolean z) {
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (z) {
            porterDuffColorFilter = new PorterDuffColorFilter(l8c.v0(null, l8c.ig, false), PorterDuff.Mode.MULTIPLY);
        }
        this.d.setColorFilter(porterDuffColorFilter);
    }

    public void setFreeform(boolean z) {
    }
}
