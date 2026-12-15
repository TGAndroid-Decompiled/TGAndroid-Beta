package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
public class oj9 extends TextureView {
    public boolean E;
    public nj9 a;
    public gjc b;
    public final b68 c;
    public mj9 d;
    public final kw5 e;
    public final kma f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public oj9(Context context, b68 b68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = b68Var;
        b68Var.f = this;
        setSurfaceTextureListener(new kj9(this, cn0Var));
        this.e = new kw5(this);
        ij9 ij9Var = new ij9(this, (byte) 0);
        ?? obj = new Object();
        Paint paint = new Paint(1);
        obj.c = paint;
        Paint paint2 = new Paint(1);
        obj.d = paint2;
        Paint paint3 = new Paint(1);
        obj.e = paint3;
        Paint paint4 = new Paint(1);
        obj.f = paint4;
        Paint paint5 = new Paint(1);
        obj.g = paint5;
        obj.m = new ArrayList();
        obj.n = new ArrayList();
        obj.p = new float[2];
        obj.a = this;
        obj.b = ij9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(bm.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(bm.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(bm.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{bm.M(8.0f), bm.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        b68Var.a = new iv8(this, (byte) 5);
    }

    public final void a() {
        ij9 ij9Var = new ij9(this, (byte) 2);
        kw5 kw5Var = this.e;
        kw5Var.g = new pp8(kw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        kw5Var.l = true;
        kw5Var.a(new Object(), false, ij9Var);
    }

    public final void b() {
        oj9 oj9Var;
        kma kmaVar = this.f;
        if (kmaVar != null && (oj9Var = kmaVar.a) != null && oj9Var.getPainting() != null && kmaVar.h != null) {
            b68 painting = oj9Var.getPainting();
            painting.f.f(new y58(painting, (byte) 0));
            kmaVar.m.clear();
            kmaVar.n.clear();
            kmaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        mj9 mj9Var = this.d;
        if (mj9Var != null && mj9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                mj9Var.postRunnable(new r47(mj9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                bg4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        bma bmaVar;
        if (this.y instanceof d21) {
            kma kmaVar = this.f;
            Paint paint = kmaVar.c;
            ArrayList arrayList = kmaVar.m;
            oj9 oj9Var = kmaVar.a;
            if (oj9Var != null && oj9Var.getPainting() != null) {
                hwa hwaVar = oj9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    jma jmaVar = (jma) arrayList.get(i);
                    if (jmaVar.c && !jmaVar.b) {
                        kmaVar.b(canvas, hwaVar, jmaVar);
                    }
                }
                bma bmaVar2 = kmaVar.h;
                if (bmaVar2 != null && bmaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-bmaVar.h) / 3.141592653589793d) * 180.0d), (kmaVar.h.b / hwaVar.a) * canvas.getWidth(), (kmaVar.h.c / hwaVar.b) * canvas.getHeight());
                }
                bma bmaVar3 = kmaVar.h;
                if (bmaVar3 != null && bmaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (kmaVar.h.b / hwaVar.a), canvas.getHeight() * (kmaVar.h.c / hwaVar.b), canvas.getWidth() * (kmaVar.h.i / hwaVar.a), canvas.getHeight() * (kmaVar.h.j / hwaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (kmaVar.h.d / hwaVar.a), canvas2.getHeight() * (kmaVar.h.e / hwaVar.b), canvas2.getWidth() * (kmaVar.h.i / hwaVar.a), canvas2.getHeight() * (kmaVar.h.j / hwaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    jma jmaVar2 = (jma) arrayList.get(i2);
                    if (jmaVar2.c && jmaVar2.b) {
                        kmaVar.b(canvas2, hwaVar, jmaVar2);
                    }
                }
                bma bmaVar4 = kmaVar.h;
                if (bmaVar4 != null && bmaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        mj9 mj9Var = this.d;
        if (mj9Var == null) {
            return;
        }
        mj9Var.postRunnable(new wz8(this, runnable, (byte) 28));
    }

    public e21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public b68 getPainting() {
        return this.c;
    }

    public gjc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new ij9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        float f;
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        float f2 = 1.0f;
        b68 b68Var = this.c;
        if (b68Var != null) {
            f = getWidth() / b68Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        hwa hwaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-hwaVar.a) / 2.0f, (-hwaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            kma kmaVar = this.f;
            kmaVar.getClass();
            Matrix matrix2 = new Matrix();
            kmaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            kw5 kw5Var = this.e;
            kw5Var.getClass();
            Matrix matrix3 = new Matrix();
            kw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        mj9 mj9Var = this.d;
        b68Var.y = qye.c(qye.b(mj9Var.n, mj9Var.r), qye.a(matrix));
    }

    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        kma kmaVar = this.f;
        if (z) {
            kmaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = kmaVar.n;
            ArrayList arrayList2 = kmaVar.m;
            oj9 oj9Var = kmaVar.a;
            if (oj9Var != null && oj9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                kmaVar.h = new bma(d21.o(n));
                hwa hwaVar = oj9Var.getPainting().g;
                bma bmaVar = kmaVar.h;
                float f = hwaVar.a;
                bmaVar.b = f / 2.0f;
                float f2 = hwaVar.b;
                bmaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                bmaVar.e = min;
                bmaVar.d = min;
                kmaVar.h.f = oj9Var.getCurrentWeight();
                kmaVar.h.g = bm.M(32.0f);
                kmaVar.h.l = qf8.e(dlc.t0).k;
                if (kmaVar.h.a.n() == 4) {
                    bma bmaVar2 = kmaVar.h;
                    float f3 = hwaVar.a / 2.0f;
                    bmaVar2.d = f3;
                    bmaVar2.b = f3;
                    bmaVar2.i = f3 + 1.0f;
                    float f4 = hwaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    bmaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    bmaVar2.j = f7;
                    bmaVar2.e = f5 * 2.0f;
                    bmaVar2.k = Math.abs(f6 - f7);
                    gma gmaVar = new gma(kmaVar, (byte) 0);
                    arrayList2.add(gmaVar);
                    hma hmaVar = new hma(kmaVar, gmaVar, (byte) 0);
                    arrayList2.add(hmaVar);
                    arrayList.add(hmaVar);
                    hma hmaVar2 = new hma(kmaVar, gmaVar, (byte) 1);
                    arrayList2.add(hmaVar2);
                    arrayList.add(hmaVar2);
                }
                if (kmaVar.h.a.n() == 0) {
                    arrayList2.add(new gma(kmaVar, (byte) 1));
                }
                if (kmaVar.h.a.n() == 2) {
                    arrayList2.add(new gma(kmaVar, (byte) 2));
                }
                if (kmaVar.h.a.n() == 1 || kmaVar.h.a.n() == 3) {
                    arrayList2.add(new ima(kmaVar, kmaVar.h, false, false));
                    arrayList2.add(new ima(kmaVar, kmaVar.h, true, false));
                    arrayList2.add(new ima(kmaVar, kmaVar.h, false, true));
                    arrayList2.add(new ima(kmaVar, kmaVar.h, true, true));
                    arrayList2.add(new gma(kmaVar, (byte) 3, false));
                }
                if (kmaVar.h.a.n() == 3) {
                    bma bmaVar3 = kmaVar.h;
                    bmaVar3.i = (bmaVar3.d * 0.8f) + bmaVar3.b;
                    bmaVar3.j = (bmaVar3.e * 1.2f) + bmaVar3.c + bmaVar3.f;
                    gma gmaVar2 = new gma(kmaVar, (byte) 4);
                    arrayList2.add(gmaVar2);
                    gmaVar2.b = false;
                    arrayList.add(gmaVar2);
                }
                kmaVar.l = new gma(kmaVar, (byte) 5, false);
                if (kmaVar.h.a.n() != 4) {
                    kmaVar.l.c = false;
                }
                gma gmaVar3 = kmaVar.l;
                gmaVar3.b = false;
                arrayList.add(gmaVar3);
                arrayList2.add(kmaVar.l);
                oj9Var.getPainting().k(kmaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = o40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            kma kmaVar = this.f;
            oj9 oj9Var = kmaVar.a;
            bma bmaVar = kmaVar.h;
            if (bmaVar != null && bmaVar.f != oj9Var.getCurrentWeight()) {
                kmaVar.h.f = oj9Var.getCurrentWeight();
                oj9Var.getPainting().k(kmaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            kma kmaVar = this.f;
            if (kmaVar.h != null) {
                kmaVar.a.getPainting().k(kmaVar.h);
            }
        }
    }

    public void setDelegate(nj9 nj9Var) {
        this.a = nj9Var;
    }

    public void setUndoStore(gjc gjcVar) {
        this.b = gjcVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(tr3 tr3Var) {
    }
}
