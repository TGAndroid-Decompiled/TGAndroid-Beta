package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
public final class ijb extends Drawable {
    public static float u;
    public static float v;
    public static long w;
    public static doa x;
    public static WeakReference y;
    public Paint c;
    public int d;
    public int e;
    public Bitmap f;
    public Canvas g;
    public LinearGradient h;
    public Matrix i;
    public ImageReceiver j;
    public int k;
    public int l;
    public Integer m;
    public wue n;
    public float o;
    public static final int[] t = new int[2];
    public static boolean z = a3i.e(32);
    public final ArrayList a = new ArrayList();
    public final HashMap b = new HashMap();
    public float p = 1.0f;
    public final SparseArray q = new SparseArray();
    public boolean r = true;
    public boolean s = false;

    public final void a(Object obj, Paint paint) {
        this.a.add(obj);
        this.b.put(obj, new Paint(paint));
    }

    public final ijb clone() {
        ijb ijbVar = new ijb();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i < arrayList.size()) {
                ijbVar.a.add(arrayList.get(i));
                Paint paint = (Paint) this.b.get(arrayList.get(i));
                if (paint != null) {
                    Paint paint2 = new Paint();
                    paint2.setColor(paint.getColor());
                    paint2.setStrokeCap(paint.getStrokeCap());
                    paint2.setStrokeJoin(paint.getStrokeJoin());
                    paint2.setStrokeWidth(paint.getStrokeWidth());
                    paint2.setStyle(paint.getStyle());
                    ijbVar.b.put(arrayList.get(i), paint2);
                }
                i++;
            } else {
                ijbVar.d = this.d;
                ijbVar.e = this.e;
                return ijbVar;
            }
        }
    }

    public final void c(int i, wue wueVar) {
        this.l = i;
        this.n = wueVar;
    }

    public final void d(float f, int i, wue wueVar) {
        int intValue;
        Shader bitmapShader;
        Integer num = this.m;
        if (num == null) {
            intValue = ave.u0(i, wueVar);
        } else {
            intValue = num.intValue();
        }
        this.n = wueVar;
        if (this.k != intValue) {
            this.o = f;
            this.l = i;
            this.k = intValue;
            v = pm.q.x << 1;
            boolean z2 = z;
            HashMap hashMap = this.b;
            if (!z2) {
                int p = en2.p(intValue, 70);
                for (Paint paint : hashMap.values()) {
                    paint.setShader(null);
                    paint.setColor(p);
                }
                return;
            }
            float M = pm.M(180.0f) / v;
            int argb = Color.argb((int) ((Color.alpha(intValue) / 2) * this.o), Color.red(intValue), Color.green(intValue), Color.blue(intValue));
            float f2 = (1.0f - M) / 2.0f;
            float f3 = M / 2.0f;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.h = new LinearGradient(0.0f, 0.0f, v, 0.0f, new int[]{0, 0, argb, 0, 0}, new float[]{0.0f, f2 - f3, f2, f3 + f2, 1.0f}, tileMode);
            if (Build.VERSION.SDK_INT >= 28) {
                bitmapShader = new LinearGradient(0.0f, 0.0f, v, 0.0f, new int[]{argb, argb}, (float[]) null, tileMode);
            } else {
                if (this.f == null) {
                    this.f = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                    this.g = new Canvas(this.f);
                }
                this.g.drawColor(argb);
                bitmapShader = new BitmapShader(this.f, tileMode, tileMode);
            }
            Matrix matrix = new Matrix();
            this.i = matrix;
            this.h.setLocalMatrix(matrix);
            for (Paint paint2 : hashMap.values()) {
                paint2.setShader(new ComposeShader(this.h, bitmapShader, PorterDuff.Mode.ADD));
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        float min;
        int i;
        long currentTimeMillis = System.currentTimeMillis();
        float f = getBounds().left;
        float f2 = getBounds().top;
        float width = getBounds().width();
        float height = getBounds().height();
        int i2 = this.l;
        if (i2 >= 0) {
            d(this.o, i2, this.n);
        }
        float f3 = ((int) width) / this.d;
        float f4 = ((int) height) / this.e;
        if (this.r) {
            min = Math.max(f3, f4);
        } else {
            min = Math.min(f3, f4);
        }
        if (this.h != null && v > 0.0f && z) {
            if (x == null || y.get() == this) {
                long j = currentTimeMillis - w;
                if (j > 64) {
                    j = 64;
                }
                if (j < 0) {
                    j = 0;
                }
                w = currentTimeMillis;
                u = zo6.e((float) j, v, 1800.0f, u);
                while (true) {
                    float f5 = u;
                    float f6 = v;
                    if (f5 < f6 / 2.0f) {
                        break;
                    }
                    u = f5 - f6;
                }
                y = new WeakReference(this);
                doa doaVar = x;
                if (doaVar != null) {
                    pm.r(doaVar);
                }
                doa doaVar2 = new doa((byte) 9);
                x = doaVar2;
                pm.i3(doaVar2, ((int) (1000.0f / pm.r)) - 1);
            }
            ImageReceiver imageReceiver = this.j;
            if (imageReceiver != null) {
                View view = imageReceiver.e;
                int[] iArr = t;
                if (view != null) {
                    view.getLocationInWindow(iArr);
                }
                i = iArr[0];
            } else {
                i = 0;
            }
            Matrix matrix = this.i;
            if (matrix != null) {
                matrix.reset();
                this.i.postTranslate(((-i) + u) - f, 0.0f);
                float f7 = 1.0f / min;
                this.i.postScale(f7, f7);
                this.h.setLocalMatrix(this.i);
                ImageReceiver imageReceiver2 = this.j;
                if (imageReceiver2 != null) {
                    imageReceiver2.invalidate();
                }
            }
        }
        canvas.save();
        canvas.translate(f, f2);
        if (!this.r || this.s) {
            canvas.translate(c50.c(this.d, min, width, 2.0f), c50.c(this.e, min, height, 2.0f));
        }
        canvas.scale(min, min);
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = arrayList.get(i3);
            if (obj instanceof Matrix) {
                canvas.save();
                canvas.concat((Matrix) obj);
            } else if (obj == null) {
                canvas.restore();
            } else {
                Paint paint = (Paint) this.q.get(i3);
                if (paint == null) {
                    paint = this.c;
                }
                if (paint == null) {
                    paint = (Paint) this.b.get(obj);
                }
                Paint paint2 = paint;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (this.p * alpha));
                if (obj instanceof Path) {
                    canvas.drawPath((Path) obj, paint2);
                } else if (obj instanceof Rect) {
                    canvas.drawRect((Rect) obj, paint2);
                } else if (obj instanceof RectF) {
                    canvas.drawRect((RectF) obj, paint2);
                } else if (obj instanceof cjb) {
                    cjb cjbVar = (cjb) obj;
                    canvas.drawLine(cjbVar.a, cjbVar.b, cjbVar.c, cjbVar.d, paint2);
                } else if (obj instanceof bjb) {
                    bjb bjbVar = (bjb) obj;
                    canvas.drawCircle(bjbVar.a, bjbVar.b, bjbVar.c, paint2);
                } else if (obj instanceof djb) {
                    canvas.drawOval(((djb) obj).a, paint2);
                } else if (obj instanceof fjb) {
                    fjb fjbVar = (fjb) obj;
                    RectF rectF = fjbVar.a;
                    float f8 = fjbVar.b;
                    canvas.drawRoundRect(rectF, f8, f8, paint2);
                }
                paint2.setAlpha(alpha);
            }
        }
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return this.d;
    }

    @Override
    public final int getIntrinsicWidth() {
        return this.e;
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.p = i / 255.0f;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
