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
public class if9 extends TextureView {
    public boolean E;
    public hf9 a;
    public eec b;
    public final v18 c;
    public gf9 d;
    public final bt5 e;
    public final zha f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public h11 y;

    public if9(Context context, v18 v18Var, Bitmap bitmap, Bitmap bitmap2, em0 em0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = v18Var;
        v18Var.f = this;
        setSurfaceTextureListener(new ef9(this, em0Var));
        this.e = new bt5(this);
        cf9 cf9Var = new cf9(this, (byte) 0);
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
        obj.b = cf9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(gl.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(gl.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(gl.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{gl.M(8.0f), gl.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        v18Var.a = new ic9(this, (byte) 1);
    }

    public final void a() {
        cf9 cf9Var = new cf9(this, (byte) 2);
        bt5 bt5Var = this.e;
        bt5Var.g = new kl8(bt5Var.a.getPainting().g.a, 0.0d, 1.0d);
        bt5Var.l = true;
        bt5Var.a(new Object(), false, cf9Var);
    }

    public final void b() {
        if9 if9Var;
        zha zhaVar = this.f;
        if (zhaVar != null && (if9Var = zhaVar.a) != null && if9Var.getPainting() != null && zhaVar.h != null) {
            v18 painting = if9Var.getPainting();
            painting.f.f(new s18(painting, (byte) 0));
            zhaVar.m.clear();
            zhaVar.n.clear();
            zhaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof g11) {
            this.f.e();
        }
        gf9 gf9Var = this.d;
        if (gf9Var != null && gf9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                gf9Var.postRunnable(new q17(gf9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                ae4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        qha qhaVar;
        if (this.y instanceof g11) {
            zha zhaVar = this.f;
            Paint paint = zhaVar.c;
            ArrayList arrayList = zhaVar.m;
            if9 if9Var = zhaVar.a;
            if (if9Var != null && if9Var.getPainting() != null) {
                pra praVar = if9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    yha yhaVar = (yha) arrayList.get(i);
                    if (yhaVar.c && !yhaVar.b) {
                        zhaVar.b(canvas, praVar, yhaVar);
                    }
                }
                qha qhaVar2 = zhaVar.h;
                if (qhaVar2 != null && qhaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-qhaVar.h) / 3.141592653589793d) * 180.0d), (zhaVar.h.b / praVar.a) * canvas.getWidth(), (zhaVar.h.c / praVar.b) * canvas.getHeight());
                }
                qha qhaVar3 = zhaVar.h;
                if (qhaVar3 != null && qhaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (zhaVar.h.b / praVar.a), canvas.getHeight() * (zhaVar.h.c / praVar.b), canvas.getWidth() * (zhaVar.h.i / praVar.a), canvas.getHeight() * (zhaVar.h.j / praVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (zhaVar.h.d / praVar.a), canvas2.getHeight() * (zhaVar.h.e / praVar.b), canvas2.getWidth() * (zhaVar.h.i / praVar.a), canvas2.getHeight() * (zhaVar.h.j / praVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    yha yhaVar2 = (yha) arrayList.get(i2);
                    if (yhaVar2.c && yhaVar2.b) {
                        zhaVar.b(canvas2, praVar, yhaVar2);
                    }
                }
                qha qhaVar4 = zhaVar.h;
                if (qhaVar4 != null && qhaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        gf9 gf9Var = this.d;
        if (gf9Var == null) {
            return;
        }
        gf9Var.postRunnable(new f49(this, runnable, (byte) 13));
    }

    public h11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public v18 getPainting() {
        return this.c;
    }

    public eec getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new cf9(this, (byte) 1));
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
        v18 v18Var = this.c;
        if (v18Var != null) {
            f = getWidth() / v18Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        pra praVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-praVar.a) / 2.0f, (-praVar.b) / 2.0f);
        if (this.y instanceof g11) {
            zha zhaVar = this.f;
            zhaVar.getClass();
            Matrix matrix2 = new Matrix();
            zhaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            bt5 bt5Var = this.e;
            bt5Var.getClass();
            Matrix matrix3 = new Matrix();
            bt5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        gf9 gf9Var = this.d;
        v18Var.y = fte.c(fte.b(gf9Var.n, gf9Var.r), fte.a(matrix));
    }

    public void setBrush(h11 h11Var) {
        boolean z = this.y instanceof g11;
        zha zhaVar = this.f;
        if (z) {
            zhaVar.e();
        }
        this.y = h11Var;
        i();
        this.c.q(this.y);
        h11 h11Var2 = this.y;
        if (h11Var2 instanceof g11) {
            int n = ((g11) h11Var2).n();
            ArrayList arrayList = zhaVar.n;
            ArrayList arrayList2 = zhaVar.m;
            if9 if9Var = zhaVar.a;
            if (if9Var != null && if9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                zhaVar.h = new qha(g11.o(n));
                pra praVar = if9Var.getPainting().g;
                qha qhaVar = zhaVar.h;
                float f = praVar.a;
                qhaVar.b = f / 2.0f;
                float f2 = praVar.b;
                qhaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                qhaVar.e = min;
                qhaVar.d = min;
                zhaVar.h.f = if9Var.getCurrentWeight();
                zhaVar.h.g = gl.M(32.0f);
                zhaVar.h.l = jb8.e(bgc.t0).k;
                if (zhaVar.h.a.n() == 4) {
                    qha qhaVar2 = zhaVar.h;
                    float f3 = praVar.a / 2.0f;
                    qhaVar2.d = f3;
                    qhaVar2.b = f3;
                    qhaVar2.i = f3 + 1.0f;
                    float f4 = praVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    qhaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    qhaVar2.j = f7;
                    qhaVar2.e = f5 * 2.0f;
                    qhaVar2.k = Math.abs(f6 - f7);
                    vha vhaVar = new vha(zhaVar, (byte) 0);
                    arrayList2.add(vhaVar);
                    wha whaVar = new wha(zhaVar, vhaVar, (byte) 0);
                    arrayList2.add(whaVar);
                    arrayList.add(whaVar);
                    wha whaVar2 = new wha(zhaVar, vhaVar, (byte) 1);
                    arrayList2.add(whaVar2);
                    arrayList.add(whaVar2);
                }
                if (zhaVar.h.a.n() == 0) {
                    arrayList2.add(new vha(zhaVar, (byte) 1));
                }
                if (zhaVar.h.a.n() == 2) {
                    arrayList2.add(new vha(zhaVar, (byte) 2));
                }
                if (zhaVar.h.a.n() == 1 || zhaVar.h.a.n() == 3) {
                    arrayList2.add(new xha(zhaVar, zhaVar.h, false, false));
                    arrayList2.add(new xha(zhaVar, zhaVar.h, true, false));
                    arrayList2.add(new xha(zhaVar, zhaVar.h, false, true));
                    arrayList2.add(new xha(zhaVar, zhaVar.h, true, true));
                    arrayList2.add(new vha(zhaVar, (byte) 3, false));
                }
                if (zhaVar.h.a.n() == 3) {
                    qha qhaVar3 = zhaVar.h;
                    qhaVar3.i = (qhaVar3.d * 0.8f) + qhaVar3.b;
                    qhaVar3.j = (qhaVar3.e * 1.2f) + qhaVar3.c + qhaVar3.f;
                    vha vhaVar2 = new vha(zhaVar, (byte) 4);
                    arrayList2.add(vhaVar2);
                    vhaVar2.b = false;
                    arrayList.add(vhaVar2);
                }
                zhaVar.l = new vha(zhaVar, (byte) 5, false);
                if (zhaVar.h.a.n() != 4) {
                    zhaVar.l.c = false;
                }
                vha vhaVar3 = zhaVar.l;
                vhaVar3.b = false;
                arrayList.add(vhaVar3);
                arrayList2.add(zhaVar.l);
                if9Var.getPainting().k(zhaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = m00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof g11) {
            zha zhaVar = this.f;
            if9 if9Var = zhaVar.a;
            qha qhaVar = zhaVar.h;
            if (qhaVar != null && qhaVar.f != if9Var.getCurrentWeight()) {
                zhaVar.h.f = if9Var.getCurrentWeight();
                if9Var.getPainting().k(zhaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof g11) {
            zha zhaVar = this.f;
            if (zhaVar.h != null) {
                zhaVar.a.getPainting().k(zhaVar.h);
            }
        }
    }

    public void setDelegate(hf9 hf9Var) {
        this.a = hf9Var;
    }

    public void setUndoStore(eec eecVar) {
        this.b = eecVar;
    }

    public void g(h11 h11Var) {
    }

    public void setQueue(bq3 bq3Var) {
    }
}
