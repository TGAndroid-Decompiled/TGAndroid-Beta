package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public class e29 extends ImageView {
    public static final int P = 0;
    public Paint H;
    public ImageReceiver I;
    public rn J;
    public float K;
    public boolean L;
    public boolean M;
    public jh1 N;
    public Integer O;
    public final byte a;
    public final float[] b;
    public final seb c;
    public final h8c d;
    public boolean e;
    public final float f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public LinearGradient w;
    Path x;
    public Paint y;

    public e29(int i, h8c h8cVar, Context context) {
        super(context);
        int i2;
        this.b = new float[3];
        this.f = 1.0f;
        this.h = false;
        this.n = -1;
        this.w = null;
        this.x = new Path();
        this.y = new Paint(1);
        this.K = 1.0f;
        this.a = i;
        this.d = h8cVar;
        if (i == 0) {
            i2 = 2131232323;
        } else {
            i2 = 2131232260;
        }
        setImageResource(i2);
        if (i == 0) {
            seb sebVar = new seb(5);
            this.c = sebVar;
            sebVar.g();
            sebVar.L = false;
            sebVar.s = (byte) 4;
            sebVar.t = (byte) 4;
            sebVar.r = (byte) 2;
            sebVar.o = 0.1f;
            sebVar.c();
        } else if (i == 2) {
            this.f = 0.8f;
            this.y.setColor(l8c.v0(null, l8c.U6, false));
        } else if (i == 3) {
            setScaleType(ImageView.ScaleType.CENTER);
            setImageResource(2131232068);
        } else if (i == 4) {
            setScaleType(ImageView.ScaleType.CENTER);
            setImageResource(2131232216);
        }
    }

    public final void a() {
        if (this.e && getMeasuredHeight() != 0 && getMeasuredWidth() != 0) {
            int i = this.n;
            float[] fArr = this.b;
            Color.colorToHSV(i, fArr);
            fArr[1] = fArr[1] * 1.0f;
            if (fArr[2] > 0.7f) {
                fArr[2] = 0.7f;
            }
            int HSVToColor = Color.HSVToColor(fArr);
            int i2 = l8c.X5;
            h8c h8cVar = this.d;
            int f = or2.f(0.5f, HSVToColor, l8c.u0(i2, h8cVar));
            int f2 = or2.f(0.4f, HSVToColor, l8c.u0(i2, h8cVar));
            if (this.w == null || this.r != f2 || this.s != f) {
                if (this.M) {
                    Paint paint = this.y;
                    this.H = paint;
                    paint.setAlpha(255);
                    this.K = 0.0f;
                }
                this.y = new Paint(1);
                this.r = f2;
                this.s = f;
                LinearGradient linearGradient = new LinearGradient(0.0f, getMeasuredHeight(), 0.0f, 0.0f, new int[]{f2, f}, (float[]) null, Shader.TileMode.CLAMP);
                this.w = linearGradient;
                this.y.setShader(linearGradient);
                invalidate();
            }
        }
    }

    public ImageReceiver getImageReceiver() {
        return this.I;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        if (this.a != 0) {
            a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        Paint paint = this.y;
        if (paint != null && this.a != 2) {
            paint.setShader(null);
            this.y = null;
        }
        this.w = null;
        this.M = false;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e29.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a == 0) {
            this.x.rewind();
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            Path.Direction direction = Path.Direction.CW;
            this.x.addCircle(rectF.width() / 2.0f, rectF.centerY(), rectF.width() / 2.0f, direction);
            rectF.set((getMeasuredWidth() / 2.0f) + cn.M(2.5f), cn.O(5.7f) + (getMeasuredHeight() / 2.0f), getMeasuredWidth() - cn.O(0.2f), getMeasuredHeight());
            this.x.addRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), direction);
            this.x.close();
            seb sebVar = this.c;
            sebVar.a.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            sebVar.a.inset(cn.M(6.0f), cn.M(6.0f));
            return;
        }
        a();
    }

    public void setAnimatedEmojiDrawable(rn rnVar) {
        this.J = rnVar;
        if (rnVar != null) {
            this.L = true;
            invalidate();
        }
    }

    public void setBlendWithColor(Integer num) {
        this.O = num;
    }

    public void setColor(int i) {
        this.h = true;
        Integer num = this.O;
        if (num != null) {
            i = l8c.s(i, num.intValue());
        }
        if (this.n != i) {
            this.n = i;
            byte b = this.a;
            if (b != 0 && b != 2) {
                a();
            } else {
                Paint paint = this.y;
                if (paint != null) {
                    paint.setColor(i);
                }
            }
            invalidate();
        }
    }

    public void setImageReceiver(ImageReceiver imageReceiver) {
        this.I = imageReceiver;
        if (imageReceiver != null) {
            this.L = true;
            invalidate();
        }
    }

    public void setLocked(boolean z) {
        int i;
        if (this.a != 0) {
            if (z) {
                i = 2131232260;
            } else {
                i = 2131232264;
            }
            setImageResource(i);
        }
    }
}
