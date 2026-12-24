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
public class ml9 extends TextureView {
    public boolean E;
    public ll9 a;
    public ylc b;
    public final v78 c;
    public kl9 d;
    public final xw5 e;
    public final loa f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public b21 y;

    public ml9(Context context, v78 v78Var, Bitmap bitmap, Bitmap bitmap2, an0 an0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = v78Var;
        v78Var.f = this;
        setSurfaceTextureListener(new il9(this, an0Var));
        this.e = new xw5(this);
        gl9 gl9Var = new gl9(this, (byte) 0);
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
        obj.b = gl9Var;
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
        v78Var.a = new hm8(this, (byte) 8);
    }

    public final void a() {
        gl9 gl9Var = new gl9(this, (byte) 2);
        xw5 xw5Var = this.e;
        xw5Var.g = new ir8(xw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        xw5Var.l = true;
        xw5Var.a(new Object(), false, gl9Var);
    }

    public final void b() {
        ml9 ml9Var;
        loa loaVar = this.f;
        if (loaVar != null && (ml9Var = loaVar.a) != null && ml9Var.getPainting() != null && loaVar.h != null) {
            v78 painting = ml9Var.getPainting();
            painting.f.f(new s78(painting, (byte) 0));
            loaVar.m.clear();
            loaVar.n.clear();
            loaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof a21) {
            this.f.e();
        }
        kl9 kl9Var = this.d;
        if (kl9Var != null && kl9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                kl9Var.postRunnable(new w57(kl9Var, z, z2, bitmapArr, countDownLatch));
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
        coa coaVar;
        if (this.y instanceof a21) {
            loa loaVar = this.f;
            Paint paint = loaVar.c;
            ArrayList arrayList = loaVar.m;
            ml9 ml9Var = loaVar.a;
            if (ml9Var != null && ml9Var.getPainting() != null) {
                jya jyaVar = ml9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    koa koaVar = (koa) arrayList.get(i);
                    if (koaVar.c && !koaVar.b) {
                        loaVar.b(canvas, jyaVar, koaVar);
                    }
                }
                coa coaVar2 = loaVar.h;
                if (coaVar2 != null && coaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-coaVar.h) / 3.141592653589793d) * 180.0d), (loaVar.h.b / jyaVar.a) * canvas.getWidth(), (loaVar.h.c / jyaVar.b) * canvas.getHeight());
                }
                coa coaVar3 = loaVar.h;
                if (coaVar3 != null && coaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (loaVar.h.b / jyaVar.a), canvas.getHeight() * (loaVar.h.c / jyaVar.b), canvas.getWidth() * (loaVar.h.i / jyaVar.a), canvas.getHeight() * (loaVar.h.j / jyaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (loaVar.h.d / jyaVar.a), canvas2.getHeight() * (loaVar.h.e / jyaVar.b), canvas2.getWidth() * (loaVar.h.i / jyaVar.a), canvas2.getHeight() * (loaVar.h.j / jyaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    koa koaVar2 = (koa) arrayList.get(i2);
                    if (koaVar2.c && koaVar2.b) {
                        loaVar.b(canvas2, jyaVar, koaVar2);
                    }
                }
                coa coaVar4 = loaVar.h;
                if (coaVar4 != null && coaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        kl9 kl9Var = this.d;
        if (kl9Var == null) {
            return;
        }
        kl9Var.postRunnable(new yc9(this, runnable, (byte) 3));
    }

    public b21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public v78 getPainting() {
        return this.c;
    }

    public ylc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new gl9(this, (byte) 1));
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
        v78 v78Var = this.c;
        if (v78Var != null) {
            f = getWidth() / v78Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        jya jyaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-jyaVar.a) / 2.0f, (-jyaVar.b) / 2.0f);
        if (this.y instanceof a21) {
            loa loaVar = this.f;
            loaVar.getClass();
            Matrix matrix2 = new Matrix();
            loaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            xw5 xw5Var = this.e;
            xw5Var.getClass();
            Matrix matrix3 = new Matrix();
            xw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        kl9 kl9Var = this.d;
        v78Var.y = y1f.c(y1f.b(kl9Var.n, kl9Var.r), y1f.a(matrix));
    }

    public void setBrush(b21 b21Var) {
        boolean z = this.y instanceof a21;
        loa loaVar = this.f;
        if (z) {
            loaVar.e();
        }
        this.y = b21Var;
        i();
        this.c.q(this.y);
        b21 b21Var2 = this.y;
        if (b21Var2 instanceof a21) {
            int n = ((a21) b21Var2).n();
            ArrayList arrayList = loaVar.n;
            ArrayList arrayList2 = loaVar.m;
            ml9 ml9Var = loaVar.a;
            if (ml9Var != null && ml9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                loaVar.h = new coa(a21.o(n));
                jya jyaVar = ml9Var.getPainting().g;
                coa coaVar = loaVar.h;
                float f = jyaVar.a;
                coaVar.b = f / 2.0f;
                float f2 = jyaVar.b;
                coaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                coaVar.e = min;
                coaVar.d = min;
                loaVar.h.f = ml9Var.getCurrentWeight();
                loaVar.h.g = bm.M(32.0f);
                loaVar.h.l = hh8.e(znc.t0).k;
                if (loaVar.h.a.n() == 4) {
                    coa coaVar2 = loaVar.h;
                    float f3 = jyaVar.a / 2.0f;
                    coaVar2.d = f3;
                    coaVar2.b = f3;
                    coaVar2.i = f3 + 1.0f;
                    float f4 = jyaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    coaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    coaVar2.j = f7;
                    coaVar2.e = f5 * 2.0f;
                    coaVar2.k = Math.abs(f6 - f7);
                    hoa hoaVar = new hoa(loaVar, (byte) 0);
                    arrayList2.add(hoaVar);
                    ioa ioaVar = new ioa(loaVar, hoaVar, (byte) 0);
                    arrayList2.add(ioaVar);
                    arrayList.add(ioaVar);
                    ioa ioaVar2 = new ioa(loaVar, hoaVar, (byte) 1);
                    arrayList2.add(ioaVar2);
                    arrayList.add(ioaVar2);
                }
                if (loaVar.h.a.n() == 0) {
                    arrayList2.add(new hoa(loaVar, (byte) 1));
                }
                if (loaVar.h.a.n() == 2) {
                    arrayList2.add(new hoa(loaVar, (byte) 2));
                }
                if (loaVar.h.a.n() == 1 || loaVar.h.a.n() == 3) {
                    arrayList2.add(new joa(loaVar, loaVar.h, false, false));
                    arrayList2.add(new joa(loaVar, loaVar.h, true, false));
                    arrayList2.add(new joa(loaVar, loaVar.h, false, true));
                    arrayList2.add(new joa(loaVar, loaVar.h, true, true));
                    arrayList2.add(new hoa(loaVar, (byte) 3, false));
                }
                if (loaVar.h.a.n() == 3) {
                    coa coaVar3 = loaVar.h;
                    coaVar3.i = (coaVar3.d * 0.8f) + coaVar3.b;
                    coaVar3.j = (coaVar3.e * 1.2f) + coaVar3.c + coaVar3.f;
                    hoa hoaVar2 = new hoa(loaVar, (byte) 4);
                    arrayList2.add(hoaVar2);
                    hoaVar2.b = false;
                    arrayList.add(hoaVar2);
                }
                loaVar.l = new hoa(loaVar, (byte) 5, false);
                if (loaVar.h.a.n() != 4) {
                    loaVar.l.c = false;
                }
                hoa hoaVar3 = loaVar.l;
                hoaVar3.b = false;
                arrayList.add(hoaVar3);
                arrayList2.add(loaVar.l);
                ml9Var.getPainting().k(loaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = o40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof a21) {
            loa loaVar = this.f;
            ml9 ml9Var = loaVar.a;
            coa coaVar = loaVar.h;
            if (coaVar != null && coaVar.f != ml9Var.getCurrentWeight()) {
                loaVar.h.f = ml9Var.getCurrentWeight();
                ml9Var.getPainting().k(loaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof a21) {
            loa loaVar = this.f;
            if (loaVar.h != null) {
                loaVar.a.getPainting().k(loaVar.h);
            }
        }
    }

    public void setDelegate(ll9 ll9Var) {
        this.a = ll9Var;
    }

    public void setUndoStore(ylc ylcVar) {
        this.b = ylcVar;
    }

    public void g(b21 b21Var) {
    }

    public void setQueue(xr3 xr3Var) {
    }
}
