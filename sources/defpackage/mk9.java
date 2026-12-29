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
public class mk9 extends TextureView {
    public boolean H;
    public lk9 a;
    public u7f b;
    public final a88 c;
    public kk9 d;
    public final tw5 e;
    public final fna f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public o21 y;

    public mk9(Context context, a88 a88Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = a88Var;
        a88Var.f = this;
        setSurfaceTextureListener(new ik9(this, tn0Var));
        this.e = new tw5(this);
        gk9 gk9Var = new gk9(this, (byte) 0);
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
        obj.b = gk9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(nm.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(nm.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(nm.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{nm.M(8.0f), nm.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        a88Var.a = new v87(this, (byte) 16);
    }

    public final void a() {
        gk9 gk9Var = new gk9(this, (byte) 2);
        tw5 tw5Var = this.e;
        tw5Var.g = new zq8(tw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        tw5Var.l = true;
        tw5Var.a(new Object(), false, gk9Var);
    }

    public final void b() {
        mk9 mk9Var;
        fna fnaVar = this.f;
        if (fnaVar != null && (mk9Var = fnaVar.a) != null && mk9Var.getPainting() != null && fnaVar.h != null) {
            a88 painting = mk9Var.getPainting();
            painting.f.f(new x78(painting, (byte) 0));
            fnaVar.m.clear();
            fnaVar.n.clear();
            fnaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof n21) {
            this.f.e();
        }
        kk9 kk9Var = this.d;
        if (kk9Var != null && kk9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                kk9Var.postRunnable(new a67(kk9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                ug4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        vma vmaVar;
        if (this.y instanceof n21) {
            fna fnaVar = this.f;
            Paint paint = fnaVar.c;
            ArrayList arrayList = fnaVar.m;
            mk9 mk9Var = fnaVar.a;
            if (mk9Var != null && mk9Var.getPainting() != null) {
                owa owaVar = mk9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    ena enaVar = (ena) arrayList.get(i);
                    if (enaVar.c && !enaVar.b) {
                        fnaVar.b(canvas, owaVar, enaVar);
                    }
                }
                vma vmaVar2 = fnaVar.h;
                if (vmaVar2 != null && vmaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-vmaVar.h) / 3.141592653589793d) * 180.0d), (fnaVar.h.b / owaVar.a) * canvas.getWidth(), (fnaVar.h.c / owaVar.b) * canvas.getHeight());
                }
                vma vmaVar3 = fnaVar.h;
                if (vmaVar3 != null && vmaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (fnaVar.h.b / owaVar.a), canvas.getHeight() * (fnaVar.h.c / owaVar.b), canvas.getWidth() * (fnaVar.h.i / owaVar.a), canvas.getHeight() * (fnaVar.h.j / owaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (fnaVar.h.d / owaVar.a), canvas2.getHeight() * (fnaVar.h.e / owaVar.b), canvas2.getWidth() * (fnaVar.h.i / owaVar.a), canvas2.getHeight() * (fnaVar.h.j / owaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ena enaVar2 = (ena) arrayList.get(i2);
                    if (enaVar2.c && enaVar2.b) {
                        fnaVar.b(canvas2, owaVar, enaVar2);
                    }
                }
                vma vmaVar4 = fnaVar.h;
                if (vmaVar4 != null && vmaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        kk9 kk9Var = this.d;
        if (kk9Var == null) {
            return;
        }
        kk9Var.postRunnable(new n99(this, runnable, (byte) 17));
    }

    public o21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public a88 getPainting() {
        return this.c;
    }

    public u7f getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new gk9(this, (byte) 1));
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
        a88 a88Var = this.c;
        if (a88Var != null) {
            f = getWidth() / a88Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        owa owaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-owaVar.a) / 2.0f, (-owaVar.b) / 2.0f);
        if (this.y instanceof n21) {
            fna fnaVar = this.f;
            fnaVar.getClass();
            Matrix matrix2 = new Matrix();
            fnaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            tw5 tw5Var = this.e;
            tw5Var.getClass();
            Matrix matrix3 = new Matrix();
            tw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        kk9 kk9Var = this.d;
        a88Var.y = vph.c(vph.b(kk9Var.n, kk9Var.r), vph.a(matrix));
    }

    public void setBrush(o21 o21Var) {
        boolean z = this.y instanceof n21;
        fna fnaVar = this.f;
        if (z) {
            fnaVar.e();
        }
        this.y = o21Var;
        i();
        this.c.q(this.y);
        o21 o21Var2 = this.y;
        if (o21Var2 instanceof n21) {
            int n = ((n21) o21Var2).n();
            ArrayList arrayList = fnaVar.n;
            ArrayList arrayList2 = fnaVar.m;
            mk9 mk9Var = fnaVar.a;
            if (mk9Var != null && mk9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                fnaVar.h = new vma(n21.o(n));
                owa owaVar = mk9Var.getPainting().g;
                vma vmaVar = fnaVar.h;
                float f = owaVar.a;
                vmaVar.b = f / 2.0f;
                float f2 = owaVar.b;
                vmaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                vmaVar.e = min;
                vmaVar.d = min;
                fnaVar.h.f = mk9Var.getCurrentWeight();
                fnaVar.h.g = nm.M(32.0f);
                fnaVar.h.l = fh8.e(t9f.w0).k;
                if (fnaVar.h.a.n() == 4) {
                    vma vmaVar2 = fnaVar.h;
                    float f3 = owaVar.a / 2.0f;
                    vmaVar2.d = f3;
                    vmaVar2.b = f3;
                    vmaVar2.i = f3 + 1.0f;
                    float f4 = owaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    vmaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    vmaVar2.j = f7;
                    vmaVar2.e = f5 * 2.0f;
                    vmaVar2.k = Math.abs(f6 - f7);
                    bna bnaVar = new bna(fnaVar, (byte) 0);
                    arrayList2.add(bnaVar);
                    cna cnaVar = new cna(fnaVar, bnaVar, (byte) 0);
                    arrayList2.add(cnaVar);
                    arrayList.add(cnaVar);
                    cna cnaVar2 = new cna(fnaVar, bnaVar, (byte) 1);
                    arrayList2.add(cnaVar2);
                    arrayList.add(cnaVar2);
                }
                if (fnaVar.h.a.n() == 0) {
                    arrayList2.add(new bna(fnaVar, (byte) 1));
                }
                if (fnaVar.h.a.n() == 2) {
                    arrayList2.add(new bna(fnaVar, (byte) 2));
                }
                if (fnaVar.h.a.n() == 1 || fnaVar.h.a.n() == 3) {
                    arrayList2.add(new dna(fnaVar, fnaVar.h, false, false));
                    arrayList2.add(new dna(fnaVar, fnaVar.h, true, false));
                    arrayList2.add(new dna(fnaVar, fnaVar.h, false, true));
                    arrayList2.add(new dna(fnaVar, fnaVar.h, true, true));
                    arrayList2.add(new bna(fnaVar, (byte) 3, false));
                }
                if (fnaVar.h.a.n() == 3) {
                    vma vmaVar3 = fnaVar.h;
                    vmaVar3.i = (vmaVar3.d * 0.8f) + vmaVar3.b;
                    vmaVar3.j = (vmaVar3.e * 1.2f) + vmaVar3.c + vmaVar3.f;
                    bna bnaVar2 = new bna(fnaVar, (byte) 4);
                    arrayList2.add(bnaVar2);
                    bnaVar2.b = false;
                    arrayList.add(bnaVar2);
                }
                fnaVar.l = new bna(fnaVar, (byte) 5, false);
                if (fnaVar.h.a.n() != 4) {
                    fnaVar.l.c = false;
                }
                bna bnaVar3 = fnaVar.l;
                bnaVar3.b = false;
                arrayList.add(bnaVar3);
                arrayList2.add(fnaVar.l);
                mk9Var.getPainting().k(fnaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = h50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof n21) {
            fna fnaVar = this.f;
            mk9 mk9Var = fnaVar.a;
            vma vmaVar = fnaVar.h;
            if (vmaVar != null && vmaVar.f != mk9Var.getCurrentWeight()) {
                fnaVar.h.f = mk9Var.getCurrentWeight();
                mk9Var.getPainting().k(fnaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof n21) {
            fna fnaVar = this.f;
            if (fnaVar.h != null) {
                fnaVar.a.getPainting().k(fnaVar.h);
            }
        }
    }

    public void setDelegate(lk9 lk9Var) {
        this.a = lk9Var;
    }

    public void setUndoStore(u7f u7fVar) {
        this.b = u7fVar;
    }

    public void g(o21 o21Var) {
    }

    public void setQueue(ks3 ks3Var) {
    }
}
