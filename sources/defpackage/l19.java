package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
public class l19 extends View {
    public final u51 E;
    public int F;
    public boolean G;
    public float H;
    public int I;
    public boolean J;
    public RadialGradient K;
    public float L;
    public final Paint M;
    public final Matrix N;
    public hm0 O;
    public float P;
    public float Q;
    public final PorterDuffColorFilter a;
    public final PorterDuffColorFilter b;
    public asb c;
    public asb d;
    public l19 e;
    public l19 f;
    public final Paint h;
    public final Paint n;
    private final Path r;
    public final Drawable s;
    public final RectF w;
    public final Paint x;
    private final Path y;

    public l19(Context context) {
        super(context);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.a = new PorterDuffColorFilter(-1, mode);
        this.b = new PorterDuffColorFilter(-16777216, mode);
        this.h = new Paint();
        Paint paint = new Paint();
        this.n = paint;
        Path path = new Path();
        this.r = path;
        this.w = new RectF();
        this.x = new Paint(1);
        this.y = new Path();
        this.E = new u51(this);
        this.F = -1;
        this.M = new Paint(1);
        this.N = new Matrix();
        this.s = a10.e(context, 2131231078);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        path.moveTo(0.0f, -pl.O(3.33f));
        path.lineTo(pl.O(3.16f), 0.0f);
        path.lineTo(0.0f, pl.O(3.33f));
        setColor(null);
        e("Author", " - Title");
    }

    public final void a() {
        boolean z;
        int i;
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.H < 0.8f && pl.B(this.I) > 0.72f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = -16777216;
        } else {
            i = -1;
        }
        this.F = i;
        if (z) {
            porterDuffColorFilter = this.b;
        } else {
            porterDuffColorFilter = this.a;
        }
        this.s.setColorFilter(porterDuffColorFilter);
        this.h.setColor(this.F);
        this.n.setColor(lvb.p1(0.85f, this.F));
        invalidate();
    }

    public void b(Canvas canvas, float f) {
        float height = getHeight() / 2.0f;
        int M = pl.M(13.0f);
        int i = (int) height;
        int i2 = M / 2;
        int i3 = i - i2;
        int i4 = i + i2;
        Drawable drawable = this.s;
        drawable.setBounds(0, i3, M, i4);
        drawable.draw(canvas);
        canvas.translate(pl.M(16.6f), 0.0f);
        this.c.c(0.0f, height, f, this.F, canvas);
        canvas.translate(this.c.j(), 0.0f);
        this.d.c(0.0f, height, f * 0.85f, this.F, canvas);
        canvas.translate(this.d.j(), 0.0f);
        float O = pl.O(1.16f);
        Paint paint = this.n;
        paint.setStrokeWidth(O);
        canvas.translate(pl.O(4.8f), height);
        canvas.drawPath(this.r, paint);
    }

    public float c(float f) {
        float max = Math.max(0.0f, ((f - pl.M(16.0f)) - pl.M(16.6f)) - pl.M(8.0f));
        asb asbVar = this.c;
        asbVar.p = max / 2.0f;
        this.d.p = Math.max(0.0f, max - asbVar.j());
        float j = this.c.j();
        return this.d.j() + j + pl.M(16.6f) + pl.M(8.0f);
    }

    public final void d(int i, boolean z) {
        l19 l19Var = this.e;
        if (l19Var != null) {
            l19Var.d(i, z);
        }
        if (this.I == i && this.J == z) {
            return;
        }
        this.I = i;
        this.J = z;
        this.K = null;
        this.x.setColor(i);
        a();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (Utilities.l(this.Q / pl.M(21.0f)) <= 0.0f) {
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = this.w;
        u51 u51Var = this.E;
        if (action == 0) {
            u51Var.c(rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2 && u51Var.i) {
            if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                u51Var.c(false);
            }
        } else if (motionEvent.getAction() == 3) {
            u51Var.c(false);
        } else if (motionEvent.getAction() == 1) {
            if (u51Var.i) {
                performClick();
            }
            u51Var.c(false);
        }
        return u51Var.i;
    }

    public final void e(String str, String str2) {
        this.c = new asb(str, 11.0f, pl.o());
        this.d = new asb(str2, 11.0f, null);
        setContentDescription(ag6.M0(2131754794, null) + " " + ((Object) str) + " — " + ((Object) str2));
    }

    public final void f(float f, float f2) {
        l19 l19Var = this.e;
        if (l19Var != null) {
            l19Var.f(f, f2);
        }
        this.Q = f2;
        setTranslationY(f - pl.M(12.0f));
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float c;
        float width;
        float f;
        if (this.c != null && this.d != null) {
            float l = Utilities.l(this.Q / pl.M(21.0f));
            float a = this.E.a(0.02f);
            if (l <= 0.0f) {
                hm0 hm0Var = this.O;
                if (hm0Var != null) {
                    hm0Var.setAlpha(0);
                    return;
                }
                return;
            }
            int width2 = getWidth() - (pl.M(12.0f) << 1);
            l19 l19Var = this.e;
            if (l19Var == null) {
                l19Var = this.f;
            }
            if (l19Var != null && l19Var.getVisibility() == 0) {
                l19 l19Var2 = this.f;
                if (l19Var2 == null) {
                    l19Var2 = this;
                }
                l19 l19Var3 = this.e;
                if (l19Var3 == null) {
                    l19Var3 = this;
                }
                float f2 = width2;
                c = l19Var3.c(f2 / 2.0f) + pl.M(16.0f);
                float c2 = l19Var2.c(Math.max(0.0f, (f2 - c) - pl.M(6.0f))) + pl.M(16.0f);
                width = (((getWidth() - c2) - pl.M(6.0f)) - c) / 2.0f;
                if (this.f != null) {
                    width += c2 + pl.M(6.0f);
                } else {
                    c = c2;
                }
            } else {
                c = c(width2) + pl.M(16.0f);
                width = (getWidth() - c) / 2.0f;
            }
            RectF rectF = this.w;
            rectF.set(width, pl.M(10.0f), c + width, (pl.M(17.0f) * l) + pl.M(10.0f));
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), getHeight() / 2.0f);
            if (this.O != null) {
                float height = rectF.height() / 2.0f;
                if (this.P != height) {
                    this.P = height;
                    this.O.s(height);
                }
                this.O.setBounds((int) rectF.left, (int) rectF.top, (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
                this.O.setAlpha((int) (255.0f * l));
                this.O.draw(canvas);
            } else {
                if (this.J) {
                    f = 0.1f;
                } else {
                    f = 1.0f;
                }
                Paint paint = this.x;
                paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (alpha * l * f));
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
                paint.setAlpha(alpha);
                if (this.J && this.I != 0) {
                    RadialGradient radialGradient = this.K;
                    Paint paint2 = this.M;
                    if (radialGradient == null || this.L != rectF.width()) {
                        this.L = rectF.width();
                        RadialGradient radialGradient2 = new RadialGradient(rectF.width() / 2.0f, pl.M(17.0f) / 2.0f, rectF.width() * 0.65f, lvb.p1(0.8f, this.I), this.I, Shader.TileMode.CLAMP);
                        this.K = radialGradient2;
                        paint2.setShader(radialGradient2);
                    }
                    float f3 = rectF.left;
                    float f4 = rectF.top;
                    Matrix matrix = this.N;
                    matrix.setTranslate(f3, f4);
                    this.K.setLocalMatrix(matrix);
                    paint2.setAlpha((int) (255.0f * l));
                    canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint2);
                }
            }
            this.y.rewind();
            this.y.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.y);
            canvas.translate(rectF.left + pl.M(8.0f), 0.0f);
            b(canvas, l);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(37.0f), 1073741824));
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        l19 l19Var = this.e;
        if (l19Var != null) {
            l19Var.setAlpha(f);
        }
    }

    public void setColor(ah7 ah7Var) {
        boolean z;
        if (ah7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.G = z;
        l19 l19Var = this.e;
        if (l19Var != null) {
            l19Var.setColor(ah7Var);
        }
        invalidate();
    }

    public void setGlassFactory(jm0 jm0Var) {
        hm0 hm0Var;
        l19 l19Var = this.e;
        if (l19Var != null) {
            l19Var.setGlassFactory(jm0Var);
        }
        if (jm0Var != null) {
            hm0Var = jm0Var.c(this, iz8.o, false);
        } else {
            hm0Var = null;
        }
        this.O = hm0Var;
        this.P = 0.0f;
        invalidate();
    }

    public void setMusicDocument(org.telegram.tgnet.TLRPC.Document r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l19.setMusicDocument(org.telegram.tgnet.TLRPC$Document):void");
    }

    public void setParentExpanded(float f) {
        l19 l19Var = this.e;
        if (l19Var != null) {
            l19Var.setParentExpanded(f);
        }
        if (this.H != f) {
            this.H = f;
            a();
            invalidate();
        }
    }

    public void setTrailingView(l19 l19Var) {
        this.e = l19Var;
        l19Var.f = this;
        invalidate();
        l19Var.invalidate();
    }
}
