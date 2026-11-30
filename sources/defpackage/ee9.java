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
public class ee9 extends TextureView {
    public boolean E;
    public de9 a;
    public zcc b;
    public final r08 c;
    public ce9 d;
    public final es5 e;
    public final vga f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public w01 y;

    public ee9(Context context, r08 r08Var, Bitmap bitmap, Bitmap bitmap2, tl0 tl0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = r08Var;
        r08Var.f = this;
        setSurfaceTextureListener(new ae9(this, tl0Var));
        this.e = new es5(this);
        yd9 yd9Var = new yd9(this, (byte) 0);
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
        obj.b = yd9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(hl.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(hl.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(hl.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{hl.M(8.0f), hl.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        r08Var.a = new es8(this, (byte) 6);
    }

    public final void a() {
        yd9 yd9Var = new yd9(this, (byte) 2);
        es5 es5Var = this.e;
        es5Var.g = new fk8(es5Var.a.getPainting().g.a, 0.0d, 1.0d);
        es5Var.l = true;
        es5Var.a(new Object(), false, yd9Var);
    }

    public final void b() {
        ee9 ee9Var;
        vga vgaVar = this.f;
        if (vgaVar != null && (ee9Var = vgaVar.a) != null && ee9Var.getPainting() != null && vgaVar.h != null) {
            r08 painting = ee9Var.getPainting();
            painting.f.f(new o08(painting, (byte) 0));
            vgaVar.m.clear();
            vgaVar.n.clear();
            vgaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof v01) {
            this.f.e();
        }
        ce9 ce9Var = this.d;
        if (ce9Var != null && ce9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                ce9Var.postRunnable(new r07(ce9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                ed4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        mga mgaVar;
        if (this.y instanceof v01) {
            vga vgaVar = this.f;
            Paint paint = vgaVar.c;
            ArrayList arrayList = vgaVar.m;
            ee9 ee9Var = vgaVar.a;
            if (ee9Var != null && ee9Var.getPainting() != null) {
                jqa jqaVar = ee9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    uga ugaVar = (uga) arrayList.get(i);
                    if (ugaVar.c && !ugaVar.b) {
                        vgaVar.b(canvas, jqaVar, ugaVar);
                    }
                }
                mga mgaVar2 = vgaVar.h;
                if (mgaVar2 != null && mgaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-mgaVar.h) / 3.141592653589793d) * 180.0d), (vgaVar.h.b / jqaVar.a) * canvas.getWidth(), (vgaVar.h.c / jqaVar.b) * canvas.getHeight());
                }
                mga mgaVar3 = vgaVar.h;
                if (mgaVar3 != null && mgaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (vgaVar.h.b / jqaVar.a), canvas.getHeight() * (vgaVar.h.c / jqaVar.b), canvas.getWidth() * (vgaVar.h.i / jqaVar.a), canvas.getHeight() * (vgaVar.h.j / jqaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (vgaVar.h.d / jqaVar.a), canvas2.getHeight() * (vgaVar.h.e / jqaVar.b), canvas2.getWidth() * (vgaVar.h.i / jqaVar.a), canvas2.getHeight() * (vgaVar.h.j / jqaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    uga ugaVar2 = (uga) arrayList.get(i2);
                    if (ugaVar2.c && ugaVar2.b) {
                        vgaVar.b(canvas2, jqaVar, ugaVar2);
                    }
                }
                mga mgaVar4 = vgaVar.h;
                if (mgaVar4 != null && mgaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        ce9 ce9Var = this.d;
        if (ce9Var == null) {
            return;
        }
        ce9Var.postRunnable(new c39(this, runnable, (byte) 13));
    }

    public w01 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public r08 getPainting() {
        return this.c;
    }

    public zcc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new yd9(this, (byte) 1));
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
        r08 r08Var = this.c;
        if (r08Var != null) {
            f = getWidth() / r08Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        jqa jqaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-jqaVar.a) / 2.0f, (-jqaVar.b) / 2.0f);
        if (this.y instanceof v01) {
            vga vgaVar = this.f;
            vgaVar.getClass();
            Matrix matrix2 = new Matrix();
            vgaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            es5 es5Var = this.e;
            es5Var.getClass();
            Matrix matrix3 = new Matrix();
            es5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        ce9 ce9Var = this.d;
        r08Var.y = cse.c(cse.b(ce9Var.n, ce9Var.r), cse.a(matrix));
    }

    public void setBrush(w01 w01Var) {
        boolean z = this.y instanceof v01;
        vga vgaVar = this.f;
        if (z) {
            vgaVar.e();
        }
        this.y = w01Var;
        i();
        this.c.q(this.y);
        w01 w01Var2 = this.y;
        if (w01Var2 instanceof v01) {
            int n = ((v01) w01Var2).n();
            ArrayList arrayList = vgaVar.n;
            ArrayList arrayList2 = vgaVar.m;
            ee9 ee9Var = vgaVar.a;
            if (ee9Var != null && ee9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                vgaVar.h = new mga(v01.o(n));
                jqa jqaVar = ee9Var.getPainting().g;
                mga mgaVar = vgaVar.h;
                float f = jqaVar.a;
                mgaVar.b = f / 2.0f;
                float f2 = jqaVar.b;
                mgaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                mgaVar.e = min;
                mgaVar.d = min;
                vgaVar.h.f = ee9Var.getCurrentWeight();
                vgaVar.h.g = hl.M(32.0f);
                vgaVar.h.l = fa8.e(wec.t0).k;
                if (vgaVar.h.a.n() == 4) {
                    mga mgaVar2 = vgaVar.h;
                    float f3 = jqaVar.a / 2.0f;
                    mgaVar2.d = f3;
                    mgaVar2.b = f3;
                    mgaVar2.i = f3 + 1.0f;
                    float f4 = jqaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    mgaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    mgaVar2.j = f7;
                    mgaVar2.e = f5 * 2.0f;
                    mgaVar2.k = Math.abs(f6 - f7);
                    rga rgaVar = new rga(vgaVar, (byte) 0);
                    arrayList2.add(rgaVar);
                    sga sgaVar = new sga(vgaVar, rgaVar, (byte) 0);
                    arrayList2.add(sgaVar);
                    arrayList.add(sgaVar);
                    sga sgaVar2 = new sga(vgaVar, rgaVar, (byte) 1);
                    arrayList2.add(sgaVar2);
                    arrayList.add(sgaVar2);
                }
                if (vgaVar.h.a.n() == 0) {
                    arrayList2.add(new rga(vgaVar, (byte) 1));
                }
                if (vgaVar.h.a.n() == 2) {
                    arrayList2.add(new rga(vgaVar, (byte) 2));
                }
                if (vgaVar.h.a.n() == 1 || vgaVar.h.a.n() == 3) {
                    arrayList2.add(new tga(vgaVar, vgaVar.h, false, false));
                    arrayList2.add(new tga(vgaVar, vgaVar.h, true, false));
                    arrayList2.add(new tga(vgaVar, vgaVar.h, false, true));
                    arrayList2.add(new tga(vgaVar, vgaVar.h, true, true));
                    arrayList2.add(new rga(vgaVar, (byte) 3, false));
                }
                if (vgaVar.h.a.n() == 3) {
                    mga mgaVar3 = vgaVar.h;
                    mgaVar3.i = (mgaVar3.d * 0.8f) + mgaVar3.b;
                    mgaVar3.j = (mgaVar3.e * 1.2f) + mgaVar3.c + mgaVar3.f;
                    rga rgaVar2 = new rga(vgaVar, (byte) 4);
                    arrayList2.add(rgaVar2);
                    rgaVar2.b = false;
                    arrayList.add(rgaVar2);
                }
                vgaVar.l = new rga(vgaVar, (byte) 5, false);
                if (vgaVar.h.a.n() != 4) {
                    vgaVar.l.c = false;
                }
                rga rgaVar3 = vgaVar.l;
                rgaVar3.b = false;
                arrayList.add(rgaVar3);
                arrayList2.add(vgaVar.l);
                ee9Var.getPainting().k(vgaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = b00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof v01) {
            vga vgaVar = this.f;
            ee9 ee9Var = vgaVar.a;
            mga mgaVar = vgaVar.h;
            if (mgaVar != null && mgaVar.f != ee9Var.getCurrentWeight()) {
                vgaVar.h.f = ee9Var.getCurrentWeight();
                ee9Var.getPainting().k(vgaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof v01) {
            vga vgaVar = this.f;
            if (vgaVar.h != null) {
                vgaVar.a.getPainting().k(vgaVar.h);
            }
        }
    }

    public void setDelegate(de9 de9Var) {
        this.a = de9Var;
    }

    public void setUndoStore(zcc zccVar) {
        this.b = zccVar;
    }

    public void g(w01 w01Var) {
    }

    public void setQueue(hp3 hp3Var) {
    }
}
