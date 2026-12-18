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
public class r09 extends ImageView {
    public static final int P = 0;
    public Paint H;
    public ImageReceiver I;
    public rm J;
    public float K;
    public boolean L;
    public boolean M;
    public lg1 N;
    public Integer O;
    public final byte a;
    public final float[] b;
    public final vcb c;
    public final f6c d;
    public boolean e;
    public final float f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public LinearGradient w;
    Path x;
    public Paint y;

    public r09(int i, f6c f6cVar, Context context) {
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
        this.d = f6cVar;
        if (i == 0) {
            i2 = 2131232322;
        } else {
            i2 = 2131232259;
        }
        setImageResource(i2);
        if (i == 0) {
            vcb vcbVar = new vcb(5);
            this.c = vcbVar;
            vcbVar.g();
            vcbVar.L = false;
            vcbVar.s = (byte) 4;
            vcbVar.t = (byte) 4;
            vcbVar.r = (byte) 2;
            vcbVar.o = 0.1f;
            vcbVar.c();
        } else if (i == 2) {
            this.f = 0.8f;
            this.y.setColor(j6c.v0(null, j6c.U6, false));
        } else if (i == 3) {
            setScaleType(ImageView.ScaleType.CENTER);
            setImageResource(2131232067);
        } else if (i == 4) {
            setScaleType(ImageView.ScaleType.CENTER);
            setImageResource(2131232215);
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
            int i2 = j6c.X5;
            f6c f6cVar = this.d;
            int f = lq2.f(0.5f, HSVToColor, j6c.u0(i2, f6cVar));
            int f2 = lq2.f(0.4f, HSVToColor, j6c.u0(i2, f6cVar));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r09.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a == 0) {
            this.x.rewind();
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            Path.Direction direction = Path.Direction.CW;
            this.x.addCircle(rectF.width() / 2.0f, rectF.centerY(), rectF.width() / 2.0f, direction);
            rectF.set((getMeasuredWidth() / 2.0f) + cm.M(2.5f), cm.O(5.7f) + (getMeasuredHeight() / 2.0f), getMeasuredWidth() - cm.O(0.2f), getMeasuredHeight());
            this.x.addRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), direction);
            this.x.close();
            vcb vcbVar = this.c;
            vcbVar.a.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            vcbVar.a.inset(cm.M(6.0f), cm.M(6.0f));
            return;
        }
        a();
    }

    public void setAnimatedEmojiDrawable(rm rmVar) {
        this.J = rmVar;
        if (rmVar != null) {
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
            i = j6c.s(i, num.intValue());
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
                i = 2131232259;
            } else {
                i = 2131232263;
            }
            setImageResource(i);
        }
    }
}
