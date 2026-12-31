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
public class cf9 extends TextureView {
    public boolean H;
    public bf9 a;
    public zff b;
    public final q38 c;
    public af9 d;
    public final jt5 e;
    public final uga f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public c21 y;

    public cf9(Context context, q38 q38Var, Bitmap bitmap, Bitmap bitmap2, nn0 nn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = q38Var;
        q38Var.f = this;
        setSurfaceTextureListener(new ye9(this, nn0Var));
        this.e = new jt5(this);
        we9 we9Var = new we9(this, (byte) 0);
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
        obj.b = we9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(pm.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(pm.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(pm.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{pm.M(8.0f), pm.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        q38Var.a = new g88(this, (byte) 13);
    }

    public final void a() {
        we9 we9Var = new we9(this, (byte) 2);
        jt5 jt5Var = this.e;
        jt5Var.g = new fm8(jt5Var.a.getPainting().g.a, 0.0d, 1.0d);
        jt5Var.l = true;
        jt5Var.a(new Object(), false, we9Var);
    }

    public final void b() {
        cf9 cf9Var;
        uga ugaVar = this.f;
        if (ugaVar != null && (cf9Var = ugaVar.a) != null && cf9Var.getPainting() != null && ugaVar.h != null) {
            q38 painting = cf9Var.getPainting();
            painting.f.f(new n38(painting, (byte) 0));
            ugaVar.m.clear();
            ugaVar.n.clear();
            ugaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof b21) {
            this.f.e();
        }
        af9 af9Var = this.d;
        if (af9Var != null && af9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                af9Var.postRunnable(new d27(af9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                qe4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        kga kgaVar;
        if (this.y instanceof b21) {
            uga ugaVar = this.f;
            Paint paint = ugaVar.c;
            ArrayList arrayList = ugaVar.m;
            cf9 cf9Var = ugaVar.a;
            if (cf9Var != null && cf9Var.getPainting() != null) {
                xpa xpaVar = cf9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    tga tgaVar = (tga) arrayList.get(i);
                    if (tgaVar.c && !tgaVar.b) {
                        ugaVar.b(canvas, xpaVar, tgaVar);
                    }
                }
                kga kgaVar2 = ugaVar.h;
                if (kgaVar2 != null && kgaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-kgaVar.h) / 3.141592653589793d) * 180.0d), (ugaVar.h.b / xpaVar.a) * canvas.getWidth(), (ugaVar.h.c / xpaVar.b) * canvas.getHeight());
                }
                kga kgaVar3 = ugaVar.h;
                if (kgaVar3 != null && kgaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (ugaVar.h.b / xpaVar.a), canvas.getHeight() * (ugaVar.h.c / xpaVar.b), canvas.getWidth() * (ugaVar.h.i / xpaVar.a), canvas.getHeight() * (ugaVar.h.j / xpaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (ugaVar.h.d / xpaVar.a), canvas2.getHeight() * (ugaVar.h.e / xpaVar.b), canvas2.getWidth() * (ugaVar.h.i / xpaVar.a), canvas2.getHeight() * (ugaVar.h.j / xpaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    tga tgaVar2 = (tga) arrayList.get(i2);
                    if (tgaVar2.c && tgaVar2.b) {
                        ugaVar.b(canvas2, xpaVar, tgaVar2);
                    }
                }
                kga kgaVar4 = ugaVar.h;
                if (kgaVar4 != null && kgaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        af9 af9Var = this.d;
        if (af9Var == null) {
            return;
        }
        af9Var.postRunnable(new e49(this, runnable, (byte) 17));
    }

    public c21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public q38 getPainting() {
        return this.c;
    }

    public zff getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new we9(this, (byte) 1));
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
        q38 q38Var = this.c;
        if (q38Var != null) {
            f = getWidth() / q38Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        xpa xpaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-xpaVar.a) / 2.0f, (-xpaVar.b) / 2.0f);
        if (this.y instanceof b21) {
            uga ugaVar = this.f;
            ugaVar.getClass();
            Matrix matrix2 = new Matrix();
            ugaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            jt5 jt5Var = this.e;
            jt5Var.getClass();
            Matrix matrix3 = new Matrix();
            jt5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        af9 af9Var = this.d;
        q38Var.y = kyh.c(kyh.b(af9Var.n, af9Var.r), kyh.a(matrix));
    }

    public void setBrush(c21 c21Var) {
        boolean z = this.y instanceof b21;
        uga ugaVar = this.f;
        if (z) {
            ugaVar.e();
        }
        this.y = c21Var;
        i();
        this.c.q(this.y);
        c21 c21Var2 = this.y;
        if (c21Var2 instanceof b21) {
            int n = ((b21) c21Var2).n();
            ArrayList arrayList = ugaVar.n;
            ArrayList arrayList2 = ugaVar.m;
            cf9 cf9Var = ugaVar.a;
            if (cf9Var != null && cf9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                ugaVar.h = new kga(b21.o(n));
                xpa xpaVar = cf9Var.getPainting().g;
                kga kgaVar = ugaVar.h;
                float f = xpaVar.a;
                kgaVar.b = f / 2.0f;
                float f2 = xpaVar.b;
                kgaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                kgaVar.e = min;
                kgaVar.d = min;
                ugaVar.h.f = cf9Var.getCurrentWeight();
                ugaVar.h.g = pm.M(32.0f);
                ugaVar.h.l = jc8.e(zhf.w0).k;
                if (ugaVar.h.a.n() == 4) {
                    kga kgaVar2 = ugaVar.h;
                    float f3 = xpaVar.a / 2.0f;
                    kgaVar2.d = f3;
                    kgaVar2.b = f3;
                    kgaVar2.i = f3 + 1.0f;
                    float f4 = xpaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    kgaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    kgaVar2.j = f7;
                    kgaVar2.e = f5 * 2.0f;
                    kgaVar2.k = Math.abs(f6 - f7);
                    qga qgaVar = new qga(ugaVar, (byte) 0);
                    arrayList2.add(qgaVar);
                    rga rgaVar = new rga(ugaVar, qgaVar, (byte) 0);
                    arrayList2.add(rgaVar);
                    arrayList.add(rgaVar);
                    rga rgaVar2 = new rga(ugaVar, qgaVar, (byte) 1);
                    arrayList2.add(rgaVar2);
                    arrayList.add(rgaVar2);
                }
                if (ugaVar.h.a.n() == 0) {
                    arrayList2.add(new qga(ugaVar, (byte) 1));
                }
                if (ugaVar.h.a.n() == 2) {
                    arrayList2.add(new qga(ugaVar, (byte) 2));
                }
                if (ugaVar.h.a.n() == 1 || ugaVar.h.a.n() == 3) {
                    arrayList2.add(new sga(ugaVar, ugaVar.h, false, false));
                    arrayList2.add(new sga(ugaVar, ugaVar.h, true, false));
                    arrayList2.add(new sga(ugaVar, ugaVar.h, false, true));
                    arrayList2.add(new sga(ugaVar, ugaVar.h, true, true));
                    arrayList2.add(new qga(ugaVar, (byte) 3, false));
                }
                if (ugaVar.h.a.n() == 3) {
                    kga kgaVar3 = ugaVar.h;
                    kgaVar3.i = (kgaVar3.d * 0.8f) + kgaVar3.b;
                    kgaVar3.j = (kgaVar3.e * 1.2f) + kgaVar3.c + kgaVar3.f;
                    qga qgaVar2 = new qga(ugaVar, (byte) 4);
                    arrayList2.add(qgaVar2);
                    qgaVar2.b = false;
                    arrayList.add(qgaVar2);
                }
                ugaVar.l = new qga(ugaVar, (byte) 5, false);
                if (ugaVar.h.a.n() != 4) {
                    ugaVar.l.c = false;
                }
                qga qgaVar3 = ugaVar.l;
                qgaVar3.b = false;
                arrayList.add(qgaVar3);
                arrayList2.add(ugaVar.l);
                cf9Var.getPainting().k(ugaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = c50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof b21) {
            uga ugaVar = this.f;
            cf9 cf9Var = ugaVar.a;
            kga kgaVar = ugaVar.h;
            if (kgaVar != null && kgaVar.f != cf9Var.getCurrentWeight()) {
                ugaVar.h.f = cf9Var.getCurrentWeight();
                cf9Var.getPainting().k(ugaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof b21) {
            uga ugaVar = this.f;
            if (ugaVar.h != null) {
                ugaVar.a.getPainting().k(ugaVar.h);
            }
        }
    }

    public void setDelegate(bf9 bf9Var) {
        this.a = bf9Var;
    }

    public void setUndoStore(zff zffVar) {
        this.b = zffVar;
    }

    public void g(c21 c21Var) {
    }

    public void setQueue(uq3 uq3Var) {
    }
}
