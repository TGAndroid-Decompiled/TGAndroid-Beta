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
public class rj9 extends TextureView {
    public boolean E;
    public qj9 a;
    public kjc b;
    public final e68 c;
    public pj9 d;
    public final nw5 e;
    public final nma f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public rj9(Context context, e68 e68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = e68Var;
        e68Var.f = this;
        setSurfaceTextureListener(new nj9(this, cn0Var));
        this.e = new nw5(this);
        lj9 lj9Var = new lj9(this, (byte) 0);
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
        obj.b = lj9Var;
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
        e68Var.a = new lv8(this, (byte) 5);
    }

    public final void a() {
        lj9 lj9Var = new lj9(this, (byte) 2);
        nw5 nw5Var = this.e;
        nw5Var.g = new sp8(nw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        nw5Var.l = true;
        nw5Var.a(new Object(), false, lj9Var);
    }

    public final void b() {
        rj9 rj9Var;
        nma nmaVar = this.f;
        if (nmaVar != null && (rj9Var = nmaVar.a) != null && rj9Var.getPainting() != null && nmaVar.h != null) {
            e68 painting = rj9Var.getPainting();
            painting.f.f(new b68(painting, (byte) 0));
            nmaVar.m.clear();
            nmaVar.n.clear();
            nmaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        pj9 pj9Var = this.d;
        if (pj9Var != null && pj9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                pj9Var.postRunnable(new u47(pj9Var, z, z2, bitmapArr, countDownLatch));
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
        ema emaVar;
        if (this.y instanceof d21) {
            nma nmaVar = this.f;
            Paint paint = nmaVar.c;
            ArrayList arrayList = nmaVar.m;
            rj9 rj9Var = nmaVar.a;
            if (rj9Var != null && rj9Var.getPainting() != null) {
                kwa kwaVar = rj9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    mma mmaVar = (mma) arrayList.get(i);
                    if (mmaVar.c && !mmaVar.b) {
                        nmaVar.b(canvas, kwaVar, mmaVar);
                    }
                }
                ema emaVar2 = nmaVar.h;
                if (emaVar2 != null && emaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-emaVar.h) / 3.141592653589793d) * 180.0d), (nmaVar.h.b / kwaVar.a) * canvas.getWidth(), (nmaVar.h.c / kwaVar.b) * canvas.getHeight());
                }
                ema emaVar3 = nmaVar.h;
                if (emaVar3 != null && emaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (nmaVar.h.b / kwaVar.a), canvas.getHeight() * (nmaVar.h.c / kwaVar.b), canvas.getWidth() * (nmaVar.h.i / kwaVar.a), canvas.getHeight() * (nmaVar.h.j / kwaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (nmaVar.h.d / kwaVar.a), canvas2.getHeight() * (nmaVar.h.e / kwaVar.b), canvas2.getWidth() * (nmaVar.h.i / kwaVar.a), canvas2.getHeight() * (nmaVar.h.j / kwaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    mma mmaVar2 = (mma) arrayList.get(i2);
                    if (mmaVar2.c && mmaVar2.b) {
                        nmaVar.b(canvas2, kwaVar, mmaVar2);
                    }
                }
                ema emaVar4 = nmaVar.h;
                if (emaVar4 != null && emaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        pj9 pj9Var = this.d;
        if (pj9Var == null) {
            return;
        }
        pj9Var.postRunnable(new zz8(this, runnable, (byte) 28));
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

    public e68 getPainting() {
        return this.c;
    }

    public kjc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new lj9(this, (byte) 1));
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
        e68 e68Var = this.c;
        if (e68Var != null) {
            f = getWidth() / e68Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        kwa kwaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-kwaVar.a) / 2.0f, (-kwaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            nma nmaVar = this.f;
            nmaVar.getClass();
            Matrix matrix2 = new Matrix();
            nmaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            nw5 nw5Var = this.e;
            nw5Var.getClass();
            Matrix matrix3 = new Matrix();
            nw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        pj9 pj9Var = this.d;
        e68Var.y = uye.c(uye.b(pj9Var.n, pj9Var.r), uye.a(matrix));
    }

    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        nma nmaVar = this.f;
        if (z) {
            nmaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = nmaVar.n;
            ArrayList arrayList2 = nmaVar.m;
            rj9 rj9Var = nmaVar.a;
            if (rj9Var != null && rj9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                nmaVar.h = new ema(d21.o(n));
                kwa kwaVar = rj9Var.getPainting().g;
                ema emaVar = nmaVar.h;
                float f = kwaVar.a;
                emaVar.b = f / 2.0f;
                float f2 = kwaVar.b;
                emaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                emaVar.e = min;
                emaVar.d = min;
                nmaVar.h.f = rj9Var.getCurrentWeight();
                nmaVar.h.g = bm.M(32.0f);
                nmaVar.h.l = tf8.e(ilc.t0).k;
                if (nmaVar.h.a.n() == 4) {
                    ema emaVar2 = nmaVar.h;
                    float f3 = kwaVar.a / 2.0f;
                    emaVar2.d = f3;
                    emaVar2.b = f3;
                    emaVar2.i = f3 + 1.0f;
                    float f4 = kwaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    emaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    emaVar2.j = f7;
                    emaVar2.e = f5 * 2.0f;
                    emaVar2.k = Math.abs(f6 - f7);
                    jma jmaVar = new jma(nmaVar, (byte) 0);
                    arrayList2.add(jmaVar);
                    kma kmaVar = new kma(nmaVar, jmaVar, (byte) 0);
                    arrayList2.add(kmaVar);
                    arrayList.add(kmaVar);
                    kma kmaVar2 = new kma(nmaVar, jmaVar, (byte) 1);
                    arrayList2.add(kmaVar2);
                    arrayList.add(kmaVar2);
                }
                if (nmaVar.h.a.n() == 0) {
                    arrayList2.add(new jma(nmaVar, (byte) 1));
                }
                if (nmaVar.h.a.n() == 2) {
                    arrayList2.add(new jma(nmaVar, (byte) 2));
                }
                if (nmaVar.h.a.n() == 1 || nmaVar.h.a.n() == 3) {
                    arrayList2.add(new lma(nmaVar, nmaVar.h, false, false));
                    arrayList2.add(new lma(nmaVar, nmaVar.h, true, false));
                    arrayList2.add(new lma(nmaVar, nmaVar.h, false, true));
                    arrayList2.add(new lma(nmaVar, nmaVar.h, true, true));
                    arrayList2.add(new jma(nmaVar, (byte) 3, false));
                }
                if (nmaVar.h.a.n() == 3) {
                    ema emaVar3 = nmaVar.h;
                    emaVar3.i = (emaVar3.d * 0.8f) + emaVar3.b;
                    emaVar3.j = (emaVar3.e * 1.2f) + emaVar3.c + emaVar3.f;
                    jma jmaVar2 = new jma(nmaVar, (byte) 4);
                    arrayList2.add(jmaVar2);
                    jmaVar2.b = false;
                    arrayList.add(jmaVar2);
                }
                nmaVar.l = new jma(nmaVar, (byte) 5, false);
                if (nmaVar.h.a.n() != 4) {
                    nmaVar.l.c = false;
                }
                jma jmaVar3 = nmaVar.l;
                jmaVar3.b = false;
                arrayList.add(jmaVar3);
                arrayList2.add(nmaVar.l);
                rj9Var.getPainting().k(nmaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = o40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            nma nmaVar = this.f;
            rj9 rj9Var = nmaVar.a;
            ema emaVar = nmaVar.h;
            if (emaVar != null && emaVar.f != rj9Var.getCurrentWeight()) {
                nmaVar.h.f = rj9Var.getCurrentWeight();
                rj9Var.getPainting().k(nmaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            nma nmaVar = this.f;
            if (nmaVar.h != null) {
                nmaVar.a.getPainting().k(nmaVar.h);
            }
        }
    }

    public void setDelegate(qj9 qj9Var) {
        this.a = qj9Var;
    }

    public void setUndoStore(kjc kjcVar) {
        this.b = kjcVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(ur3 ur3Var) {
    }
}
