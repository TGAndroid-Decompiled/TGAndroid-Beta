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
public class pj9 extends TextureView {
    public boolean E;
    public oj9 a;
    public ijc b;
    public final c68 c;
    public nj9 d;
    public final lw5 e;
    public final lma f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public pj9(Context context, c68 c68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = c68Var;
        c68Var.f = this;
        setSurfaceTextureListener(new lj9(this, cn0Var));
        this.e = new lw5(this);
        jj9 jj9Var = new jj9(this, (byte) 0);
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
        obj.b = jj9Var;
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
        c68Var.a = new jv8(this, (byte) 5);
    }

    public final void a() {
        jj9 jj9Var = new jj9(this, (byte) 2);
        lw5 lw5Var = this.e;
        lw5Var.g = new qp8(lw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        lw5Var.l = true;
        lw5Var.a(new Object(), false, jj9Var);
    }

    public final void b() {
        pj9 pj9Var;
        lma lmaVar = this.f;
        if (lmaVar != null && (pj9Var = lmaVar.a) != null && pj9Var.getPainting() != null && lmaVar.h != null) {
            c68 painting = pj9Var.getPainting();
            painting.f.f(new z58(painting, (byte) 0));
            lmaVar.m.clear();
            lmaVar.n.clear();
            lmaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        nj9 nj9Var = this.d;
        if (nj9Var != null && nj9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                nj9Var.postRunnable(new s47(nj9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                cg4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        cma cmaVar;
        if (this.y instanceof d21) {
            lma lmaVar = this.f;
            Paint paint = lmaVar.c;
            ArrayList arrayList = lmaVar.m;
            pj9 pj9Var = lmaVar.a;
            if (pj9Var != null && pj9Var.getPainting() != null) {
                iwa iwaVar = pj9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    kma kmaVar = (kma) arrayList.get(i);
                    if (kmaVar.c && !kmaVar.b) {
                        lmaVar.b(canvas, iwaVar, kmaVar);
                    }
                }
                cma cmaVar2 = lmaVar.h;
                if (cmaVar2 != null && cmaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-cmaVar.h) / 3.141592653589793d) * 180.0d), (lmaVar.h.b / iwaVar.a) * canvas.getWidth(), (lmaVar.h.c / iwaVar.b) * canvas.getHeight());
                }
                cma cmaVar3 = lmaVar.h;
                if (cmaVar3 != null && cmaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (lmaVar.h.b / iwaVar.a), canvas.getHeight() * (lmaVar.h.c / iwaVar.b), canvas.getWidth() * (lmaVar.h.i / iwaVar.a), canvas.getHeight() * (lmaVar.h.j / iwaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (lmaVar.h.d / iwaVar.a), canvas2.getHeight() * (lmaVar.h.e / iwaVar.b), canvas2.getWidth() * (lmaVar.h.i / iwaVar.a), canvas2.getHeight() * (lmaVar.h.j / iwaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    kma kmaVar2 = (kma) arrayList.get(i2);
                    if (kmaVar2.c && kmaVar2.b) {
                        lmaVar.b(canvas2, iwaVar, kmaVar2);
                    }
                }
                cma cmaVar4 = lmaVar.h;
                if (cmaVar4 != null && cmaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        nj9 nj9Var = this.d;
        if (nj9Var == null) {
            return;
        }
        nj9Var.postRunnable(new xz8(this, runnable, (byte) 28));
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

    public c68 getPainting() {
        return this.c;
    }

    public ijc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new jj9(this, (byte) 1));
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
        c68 c68Var = this.c;
        if (c68Var != null) {
            f = getWidth() / c68Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        iwa iwaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-iwaVar.a) / 2.0f, (-iwaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            lma lmaVar = this.f;
            lmaVar.getClass();
            Matrix matrix2 = new Matrix();
            lmaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            lw5 lw5Var = this.e;
            lw5Var.getClass();
            Matrix matrix3 = new Matrix();
            lw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        nj9 nj9Var = this.d;
        c68Var.y = sye.c(sye.b(nj9Var.n, nj9Var.r), sye.a(matrix));
    }

    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        lma lmaVar = this.f;
        if (z) {
            lmaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = lmaVar.n;
            ArrayList arrayList2 = lmaVar.m;
            pj9 pj9Var = lmaVar.a;
            if (pj9Var != null && pj9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                lmaVar.h = new cma(d21.o(n));
                iwa iwaVar = pj9Var.getPainting().g;
                cma cmaVar = lmaVar.h;
                float f = iwaVar.a;
                cmaVar.b = f / 2.0f;
                float f2 = iwaVar.b;
                cmaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                cmaVar.e = min;
                cmaVar.d = min;
                lmaVar.h.f = pj9Var.getCurrentWeight();
                lmaVar.h.g = bm.M(32.0f);
                lmaVar.h.l = rf8.e(glc.t0).k;
                if (lmaVar.h.a.n() == 4) {
                    cma cmaVar2 = lmaVar.h;
                    float f3 = iwaVar.a / 2.0f;
                    cmaVar2.d = f3;
                    cmaVar2.b = f3;
                    cmaVar2.i = f3 + 1.0f;
                    float f4 = iwaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    cmaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    cmaVar2.j = f7;
                    cmaVar2.e = f5 * 2.0f;
                    cmaVar2.k = Math.abs(f6 - f7);
                    hma hmaVar = new hma(lmaVar, (byte) 0);
                    arrayList2.add(hmaVar);
                    ima imaVar = new ima(lmaVar, hmaVar, (byte) 0);
                    arrayList2.add(imaVar);
                    arrayList.add(imaVar);
                    ima imaVar2 = new ima(lmaVar, hmaVar, (byte) 1);
                    arrayList2.add(imaVar2);
                    arrayList.add(imaVar2);
                }
                if (lmaVar.h.a.n() == 0) {
                    arrayList2.add(new hma(lmaVar, (byte) 1));
                }
                if (lmaVar.h.a.n() == 2) {
                    arrayList2.add(new hma(lmaVar, (byte) 2));
                }
                if (lmaVar.h.a.n() == 1 || lmaVar.h.a.n() == 3) {
                    arrayList2.add(new jma(lmaVar, lmaVar.h, false, false));
                    arrayList2.add(new jma(lmaVar, lmaVar.h, true, false));
                    arrayList2.add(new jma(lmaVar, lmaVar.h, false, true));
                    arrayList2.add(new jma(lmaVar, lmaVar.h, true, true));
                    arrayList2.add(new hma(lmaVar, (byte) 3, false));
                }
                if (lmaVar.h.a.n() == 3) {
                    cma cmaVar3 = lmaVar.h;
                    cmaVar3.i = (cmaVar3.d * 0.8f) + cmaVar3.b;
                    cmaVar3.j = (cmaVar3.e * 1.2f) + cmaVar3.c + cmaVar3.f;
                    hma hmaVar2 = new hma(lmaVar, (byte) 4);
                    arrayList2.add(hmaVar2);
                    hmaVar2.b = false;
                    arrayList.add(hmaVar2);
                }
                lmaVar.l = new hma(lmaVar, (byte) 5, false);
                if (lmaVar.h.a.n() != 4) {
                    lmaVar.l.c = false;
                }
                hma hmaVar3 = lmaVar.l;
                hmaVar3.b = false;
                arrayList.add(hmaVar3);
                arrayList2.add(lmaVar.l);
                pj9Var.getPainting().k(lmaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = o40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            lma lmaVar = this.f;
            pj9 pj9Var = lmaVar.a;
            cma cmaVar = lmaVar.h;
            if (cmaVar != null && cmaVar.f != pj9Var.getCurrentWeight()) {
                lmaVar.h.f = pj9Var.getCurrentWeight();
                pj9Var.getPainting().k(lmaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            lma lmaVar = this.f;
            if (lmaVar.h != null) {
                lmaVar.a.getPainting().k(lmaVar.h);
            }
        }
    }

    public void setDelegate(oj9 oj9Var) {
        this.a = oj9Var;
    }

    public void setUndoStore(ijc ijcVar) {
        this.b = ijcVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(ur3 ur3Var) {
    }
}
