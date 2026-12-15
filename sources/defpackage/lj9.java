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
public class lj9 extends TextureView {
    public boolean E;
    public kj9 a;
    public zic b;
    public final y58 c;
    public jj9 d;
    public final iw5 e;
    public final hma f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public lj9(Context context, y58 y58Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = y58Var;
        y58Var.f = this;
        setSurfaceTextureListener(new hj9(this, cn0Var));
        this.e = new iw5(this);
        fj9 fj9Var = new fj9(this, (byte) 0);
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
        obj.b = fj9Var;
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
        y58Var.a = new fv8(this, (byte) 5);
    }

    public final void a() {
        fj9 fj9Var = new fj9(this, (byte) 2);
        iw5 iw5Var = this.e;
        iw5Var.g = new mp8(iw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        iw5Var.l = true;
        iw5Var.a(new Object(), false, fj9Var);
    }

    public final void b() {
        lj9 lj9Var;
        hma hmaVar = this.f;
        if (hmaVar != null && (lj9Var = hmaVar.a) != null && lj9Var.getPainting() != null && hmaVar.h != null) {
            y58 painting = lj9Var.getPainting();
            painting.f.f(new v58(painting, (byte) 0));
            hmaVar.m.clear();
            hmaVar.n.clear();
            hmaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        jj9 jj9Var = this.d;
        if (jj9Var != null && jj9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                jj9Var.postRunnable(new o47(jj9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                zf4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        yla ylaVar;
        if (this.y instanceof d21) {
            hma hmaVar = this.f;
            Paint paint = hmaVar.c;
            ArrayList arrayList = hmaVar.m;
            lj9 lj9Var = hmaVar.a;
            if (lj9Var != null && lj9Var.getPainting() != null) {
                ewa ewaVar = lj9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    gma gmaVar = (gma) arrayList.get(i);
                    if (gmaVar.c && !gmaVar.b) {
                        hmaVar.b(canvas, ewaVar, gmaVar);
                    }
                }
                yla ylaVar2 = hmaVar.h;
                if (ylaVar2 != null && ylaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-ylaVar.h) / 3.141592653589793d) * 180.0d), (hmaVar.h.b / ewaVar.a) * canvas.getWidth(), (hmaVar.h.c / ewaVar.b) * canvas.getHeight());
                }
                yla ylaVar3 = hmaVar.h;
                if (ylaVar3 != null && ylaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (hmaVar.h.b / ewaVar.a), canvas.getHeight() * (hmaVar.h.c / ewaVar.b), canvas.getWidth() * (hmaVar.h.i / ewaVar.a), canvas.getHeight() * (hmaVar.h.j / ewaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (hmaVar.h.d / ewaVar.a), canvas2.getHeight() * (hmaVar.h.e / ewaVar.b), canvas2.getWidth() * (hmaVar.h.i / ewaVar.a), canvas2.getHeight() * (hmaVar.h.j / ewaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    gma gmaVar2 = (gma) arrayList.get(i2);
                    if (gmaVar2.c && gmaVar2.b) {
                        hmaVar.b(canvas2, ewaVar, gmaVar2);
                    }
                }
                yla ylaVar4 = hmaVar.h;
                if (ylaVar4 != null && ylaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        jj9 jj9Var = this.d;
        if (jj9Var == null) {
            return;
        }
        jj9Var.postRunnable(new j09(this, runnable, (byte) 27));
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

    public y58 getPainting() {
        return this.c;
    }

    public zic getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new fj9(this, (byte) 1));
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
        y58 y58Var = this.c;
        if (y58Var != null) {
            f = getWidth() / y58Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        ewa ewaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-ewaVar.a) / 2.0f, (-ewaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            hma hmaVar = this.f;
            hmaVar.getClass();
            Matrix matrix2 = new Matrix();
            hmaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            iw5 iw5Var = this.e;
            iw5Var.getClass();
            Matrix matrix3 = new Matrix();
            iw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        jj9 jj9Var = this.d;
        y58Var.y = gye.c(gye.b(jj9Var.n, jj9Var.r), gye.a(matrix));
    }

    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        hma hmaVar = this.f;
        if (z) {
            hmaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = hmaVar.n;
            ArrayList arrayList2 = hmaVar.m;
            lj9 lj9Var = hmaVar.a;
            if (lj9Var != null && lj9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                hmaVar.h = new yla(d21.o(n));
                ewa ewaVar = lj9Var.getPainting().g;
                yla ylaVar = hmaVar.h;
                float f = ewaVar.a;
                ylaVar.b = f / 2.0f;
                float f2 = ewaVar.b;
                ylaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                ylaVar.e = min;
                ylaVar.d = min;
                hmaVar.h.f = lj9Var.getCurrentWeight();
                hmaVar.h.g = bm.M(32.0f);
                hmaVar.h.l = nf8.e(wkc.t0).k;
                if (hmaVar.h.a.n() == 4) {
                    yla ylaVar2 = hmaVar.h;
                    float f3 = ewaVar.a / 2.0f;
                    ylaVar2.d = f3;
                    ylaVar2.b = f3;
                    ylaVar2.i = f3 + 1.0f;
                    float f4 = ewaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    ylaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    ylaVar2.j = f7;
                    ylaVar2.e = f5 * 2.0f;
                    ylaVar2.k = Math.abs(f6 - f7);
                    dma dmaVar = new dma(hmaVar, (byte) 0);
                    arrayList2.add(dmaVar);
                    ema emaVar = new ema(hmaVar, dmaVar, (byte) 0);
                    arrayList2.add(emaVar);
                    arrayList.add(emaVar);
                    ema emaVar2 = new ema(hmaVar, dmaVar, (byte) 1);
                    arrayList2.add(emaVar2);
                    arrayList.add(emaVar2);
                }
                if (hmaVar.h.a.n() == 0) {
                    arrayList2.add(new dma(hmaVar, (byte) 1));
                }
                if (hmaVar.h.a.n() == 2) {
                    arrayList2.add(new dma(hmaVar, (byte) 2));
                }
                if (hmaVar.h.a.n() == 1 || hmaVar.h.a.n() == 3) {
                    arrayList2.add(new fma(hmaVar, hmaVar.h, false, false));
                    arrayList2.add(new fma(hmaVar, hmaVar.h, true, false));
                    arrayList2.add(new fma(hmaVar, hmaVar.h, false, true));
                    arrayList2.add(new fma(hmaVar, hmaVar.h, true, true));
                    arrayList2.add(new dma(hmaVar, (byte) 3, false));
                }
                if (hmaVar.h.a.n() == 3) {
                    yla ylaVar3 = hmaVar.h;
                    ylaVar3.i = (ylaVar3.d * 0.8f) + ylaVar3.b;
                    ylaVar3.j = (ylaVar3.e * 1.2f) + ylaVar3.c + ylaVar3.f;
                    dma dmaVar2 = new dma(hmaVar, (byte) 4);
                    arrayList2.add(dmaVar2);
                    dmaVar2.b = false;
                    arrayList.add(dmaVar2);
                }
                hmaVar.l = new dma(hmaVar, (byte) 5, false);
                if (hmaVar.h.a.n() != 4) {
                    hmaVar.l.c = false;
                }
                dma dmaVar3 = hmaVar.l;
                dmaVar3.b = false;
                arrayList.add(dmaVar3);
                arrayList2.add(hmaVar.l);
                lj9Var.getPainting().k(hmaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = o40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            hma hmaVar = this.f;
            lj9 lj9Var = hmaVar.a;
            yla ylaVar = hmaVar.h;
            if (ylaVar != null && ylaVar.f != lj9Var.getCurrentWeight()) {
                hmaVar.h.f = lj9Var.getCurrentWeight();
                lj9Var.getPainting().k(hmaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            hma hmaVar = this.f;
            if (hmaVar.h != null) {
                hmaVar.a.getPainting().k(hmaVar.h);
            }
        }
    }

    public void setDelegate(kj9 kj9Var) {
        this.a = kj9Var;
    }

    public void setUndoStore(zic zicVar) {
        this.b = zicVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(rr3 rr3Var) {
    }
}
