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
public class eh9 extends TextureView {
    public boolean E;
    public dh9 a;
    public qgc b;
    public final u38 c;
    public ch9 d;
    public final du5 e;
    public final xja f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public u11 y;

    public eh9(Context context, u38 u38Var, Bitmap bitmap, Bitmap bitmap2, rm0 rm0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = u38Var;
        u38Var.f = this;
        setSurfaceTextureListener(new ah9(this, rm0Var));
        this.e = new du5(this);
        yg9 yg9Var = new yg9(this, (byte) 0);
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
        obj.b = yg9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(pl.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(pl.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(pl.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{pl.M(8.0f), pl.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        u38Var.a = new vp8(this, (byte) 7);
    }

    public final void a() {
        yg9 yg9Var = new yg9(this, (byte) 2);
        du5 du5Var = this.e;
        du5Var.g = new in8(du5Var.a.getPainting().g.a, 0.0d, 1.0d);
        du5Var.l = true;
        du5Var.a(new Object(), false, yg9Var);
    }

    public final void b() {
        eh9 eh9Var;
        xja xjaVar = this.f;
        if (xjaVar != null && (eh9Var = xjaVar.a) != null && eh9Var.getPainting() != null && xjaVar.h != null) {
            u38 painting = eh9Var.getPainting();
            painting.f.f(new q38(painting, (byte) 0));
            xjaVar.m.clear();
            xjaVar.n.clear();
            xjaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof t11) {
            this.f.e();
        }
        ch9 ch9Var = this.d;
        if (ch9Var != null && ch9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                ch9Var.postRunnable(new u27(ch9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                ef4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        oja ojaVar;
        if (this.y instanceof t11) {
            xja xjaVar = this.f;
            Paint paint = xjaVar.c;
            ArrayList arrayList = xjaVar.m;
            eh9 eh9Var = xjaVar.a;
            if (eh9Var != null && eh9Var.getPainting() != null) {
                sta staVar = eh9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    wja wjaVar = (wja) arrayList.get(i);
                    if (wjaVar.c && !wjaVar.b) {
                        xjaVar.b(canvas, staVar, wjaVar);
                    }
                }
                oja ojaVar2 = xjaVar.h;
                if (ojaVar2 != null && ojaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-ojaVar.h) / 3.141592653589793d) * 180.0d), (xjaVar.h.b / staVar.a) * canvas.getWidth(), (xjaVar.h.c / staVar.b) * canvas.getHeight());
                }
                oja ojaVar3 = xjaVar.h;
                if (ojaVar3 != null && ojaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (xjaVar.h.b / staVar.a), canvas.getHeight() * (xjaVar.h.c / staVar.b), canvas.getWidth() * (xjaVar.h.i / staVar.a), canvas.getHeight() * (xjaVar.h.j / staVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (xjaVar.h.d / staVar.a), canvas2.getHeight() * (xjaVar.h.e / staVar.b), canvas2.getWidth() * (xjaVar.h.i / staVar.a), canvas2.getHeight() * (xjaVar.h.j / staVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wja wjaVar2 = (wja) arrayList.get(i2);
                    if (wjaVar2.c && wjaVar2.b) {
                        xjaVar.b(canvas2, staVar, wjaVar2);
                    }
                }
                oja ojaVar4 = xjaVar.h;
                if (ojaVar4 != null && ojaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        ch9 ch9Var = this.d;
        if (ch9Var == null) {
            return;
        }
        ch9Var.postRunnable(new qy8(this, runnable, (byte) 24));
    }

    public u11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public u38 getPainting() {
        return this.c;
    }

    public qgc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new yg9(this, (byte) 1));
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
        u38 u38Var = this.c;
        if (u38Var != null) {
            f = getWidth() / u38Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        sta staVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-staVar.a) / 2.0f, (-staVar.b) / 2.0f);
        if (this.y instanceof t11) {
            xja xjaVar = this.f;
            xjaVar.getClass();
            Matrix matrix2 = new Matrix();
            xjaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            du5 du5Var = this.e;
            du5Var.getClass();
            Matrix matrix3 = new Matrix();
            du5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        ch9 ch9Var = this.d;
        u38Var.y = uve.c(uve.b(ch9Var.n, ch9Var.r), uve.a(matrix));
    }

    public void setBrush(u11 u11Var) {
        boolean z = this.y instanceof t11;
        xja xjaVar = this.f;
        if (z) {
            xjaVar.e();
        }
        this.y = u11Var;
        i();
        this.c.q(this.y);
        u11 u11Var2 = this.y;
        if (u11Var2 instanceof t11) {
            int n = ((t11) u11Var2).n();
            ArrayList arrayList = xjaVar.n;
            ArrayList arrayList2 = xjaVar.m;
            eh9 eh9Var = xjaVar.a;
            if (eh9Var != null && eh9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                xjaVar.h = new oja(t11.o(n));
                sta staVar = eh9Var.getPainting().g;
                oja ojaVar = xjaVar.h;
                float f = staVar.a;
                ojaVar.b = f / 2.0f;
                float f2 = staVar.b;
                ojaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                ojaVar.e = min;
                ojaVar.d = min;
                xjaVar.h.f = eh9Var.getCurrentWeight();
                xjaVar.h.g = pl.M(32.0f);
                xjaVar.h.l = id8.e(nic.t0).k;
                if (xjaVar.h.a.n() == 4) {
                    oja ojaVar2 = xjaVar.h;
                    float f3 = staVar.a / 2.0f;
                    ojaVar2.d = f3;
                    ojaVar2.b = f3;
                    ojaVar2.i = f3 + 1.0f;
                    float f4 = staVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    ojaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    ojaVar2.j = f7;
                    ojaVar2.e = f5 * 2.0f;
                    ojaVar2.k = Math.abs(f6 - f7);
                    tja tjaVar = new tja(xjaVar, (byte) 0);
                    arrayList2.add(tjaVar);
                    uja ujaVar = new uja(xjaVar, tjaVar, (byte) 0);
                    arrayList2.add(ujaVar);
                    arrayList.add(ujaVar);
                    uja ujaVar2 = new uja(xjaVar, tjaVar, (byte) 1);
                    arrayList2.add(ujaVar2);
                    arrayList.add(ujaVar2);
                }
                if (xjaVar.h.a.n() == 0) {
                    arrayList2.add(new tja(xjaVar, (byte) 1));
                }
                if (xjaVar.h.a.n() == 2) {
                    arrayList2.add(new tja(xjaVar, (byte) 2));
                }
                if (xjaVar.h.a.n() == 1 || xjaVar.h.a.n() == 3) {
                    arrayList2.add(new vja(xjaVar, xjaVar.h, false, false));
                    arrayList2.add(new vja(xjaVar, xjaVar.h, true, false));
                    arrayList2.add(new vja(xjaVar, xjaVar.h, false, true));
                    arrayList2.add(new vja(xjaVar, xjaVar.h, true, true));
                    arrayList2.add(new tja(xjaVar, (byte) 3, false));
                }
                if (xjaVar.h.a.n() == 3) {
                    oja ojaVar3 = xjaVar.h;
                    ojaVar3.i = (ojaVar3.d * 0.8f) + ojaVar3.b;
                    ojaVar3.j = (ojaVar3.e * 1.2f) + ojaVar3.c + ojaVar3.f;
                    tja tjaVar2 = new tja(xjaVar, (byte) 4);
                    arrayList2.add(tjaVar2);
                    tjaVar2.b = false;
                    arrayList.add(tjaVar2);
                }
                xjaVar.l = new tja(xjaVar, (byte) 5, false);
                if (xjaVar.h.a.n() != 4) {
                    xjaVar.l.c = false;
                }
                tja tjaVar3 = xjaVar.l;
                tjaVar3.b = false;
                arrayList.add(tjaVar3);
                arrayList2.add(xjaVar.l);
                eh9Var.getPainting().k(xjaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = a10.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof t11) {
            xja xjaVar = this.f;
            eh9 eh9Var = xjaVar.a;
            oja ojaVar = xjaVar.h;
            if (ojaVar != null && ojaVar.f != eh9Var.getCurrentWeight()) {
                xjaVar.h.f = eh9Var.getCurrentWeight();
                eh9Var.getPainting().k(xjaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof t11) {
            xja xjaVar = this.f;
            if (xjaVar.h != null) {
                xjaVar.a.getPainting().k(xjaVar.h);
            }
        }
    }

    public void setDelegate(dh9 dh9Var) {
        this.a = dh9Var;
    }

    public void setUndoStore(qgc qgcVar) {
        this.b = qgcVar;
    }

    public void g(u11 u11Var) {
    }

    public void setQueue(wq3 wq3Var) {
    }
}
