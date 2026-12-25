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
public class fr9 extends TextureView {
    public boolean H;
    public er9 a;
    public ysc b;
    public final hd8 c;
    public dr9 d;
    public final l26 e;
    public final bva f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public t31 y;

    public fr9(Context context, hd8 hd8Var, Bitmap bitmap, Bitmap bitmap2, so0 so0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = hd8Var;
        hd8Var.f = this;
        setSurfaceTextureListener(new br9(this, so0Var));
        this.e = new l26(this);
        zq9 zq9Var = new zq9(this, (byte) 0);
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
        obj.b = zq9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(cn.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(cn.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(cn.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{cn.M(8.0f), cn.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        hd8Var.a = new dv8(this, (byte) 8);
    }

    public final void a() {
        zq9 zq9Var = new zq9(this, (byte) 2);
        l26 l26Var = this.e;
        l26Var.g = new ww8(l26Var.a.getPainting().g.a, 0.0d, 1.0d);
        l26Var.l = true;
        l26Var.a(new Object(), false, zq9Var);
    }

    public final void b() {
        fr9 fr9Var;
        bva bvaVar = this.f;
        if (bvaVar != null && (fr9Var = bvaVar.a) != null && fr9Var.getPainting() != null && bvaVar.h != null) {
            hd8 painting = fr9Var.getPainting();
            painting.f.f(new ed8(painting, (byte) 0));
            bvaVar.m.clear();
            bvaVar.n.clear();
            bvaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof s31) {
            this.f.e();
        }
        dr9 dr9Var = this.d;
        if (dr9Var != null && dr9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                dr9Var.postRunnable(new hb7(dr9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                rk4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        sua suaVar;
        if (this.y instanceof s31) {
            bva bvaVar = this.f;
            Paint paint = bvaVar.c;
            ArrayList arrayList = bvaVar.m;
            fr9 fr9Var = bvaVar.a;
            if (fr9Var != null && fr9Var.getPainting() != null) {
                d5b d5bVar = fr9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    ava avaVar = (ava) arrayList.get(i);
                    if (avaVar.c && !avaVar.b) {
                        bvaVar.b(canvas, d5bVar, avaVar);
                    }
                }
                sua suaVar2 = bvaVar.h;
                if (suaVar2 != null && suaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-suaVar.h) / 3.141592653589793d) * 180.0d), (bvaVar.h.b / d5bVar.a) * canvas.getWidth(), (bvaVar.h.c / d5bVar.b) * canvas.getHeight());
                }
                sua suaVar3 = bvaVar.h;
                if (suaVar3 != null && suaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (bvaVar.h.b / d5bVar.a), canvas.getHeight() * (bvaVar.h.c / d5bVar.b), canvas.getWidth() * (bvaVar.h.i / d5bVar.a), canvas.getHeight() * (bvaVar.h.j / d5bVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (bvaVar.h.d / d5bVar.a), canvas2.getHeight() * (bvaVar.h.e / d5bVar.b), canvas2.getWidth() * (bvaVar.h.i / d5bVar.a), canvas2.getHeight() * (bvaVar.h.j / d5bVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ava avaVar2 = (ava) arrayList.get(i2);
                    if (avaVar2.c && avaVar2.b) {
                        bvaVar.b(canvas2, d5bVar, avaVar2);
                    }
                }
                sua suaVar4 = bvaVar.h;
                if (suaVar4 != null && suaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        dr9 dr9Var = this.d;
        if (dr9Var == null) {
            return;
        }
        dr9Var.postRunnable(new jg9(this, runnable, (byte) 12));
    }

    public t31 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public hd8 getPainting() {
        return this.c;
    }

    public ysc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new zq9(this, (byte) 1));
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
        hd8 hd8Var = this.c;
        if (hd8Var != null) {
            f = getWidth() / hd8Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        d5b d5bVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-d5bVar.a) / 2.0f, (-d5bVar.b) / 2.0f);
        if (this.y instanceof s31) {
            bva bvaVar = this.f;
            bvaVar.getClass();
            Matrix matrix2 = new Matrix();
            bvaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            l26 l26Var = this.e;
            l26Var.getClass();
            Matrix matrix3 = new Matrix();
            l26Var.t = matrix3;
            matrix.invert(matrix3);
        }
        dr9 dr9Var = this.d;
        hd8Var.y = waf.c(waf.b(dr9Var.n, dr9Var.r), waf.a(matrix));
    }

    public void setBrush(t31 t31Var) {
        boolean z = this.y instanceof s31;
        bva bvaVar = this.f;
        if (z) {
            bvaVar.e();
        }
        this.y = t31Var;
        i();
        this.c.q(this.y);
        t31 t31Var2 = this.y;
        if (t31Var2 instanceof s31) {
            int n = ((s31) t31Var2).n();
            ArrayList arrayList = bvaVar.n;
            ArrayList arrayList2 = bvaVar.m;
            fr9 fr9Var = bvaVar.a;
            if (fr9Var != null && fr9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                bvaVar.h = new sua(s31.o(n));
                d5b d5bVar = fr9Var.getPainting().g;
                sua suaVar = bvaVar.h;
                float f = d5bVar.a;
                suaVar.b = f / 2.0f;
                float f2 = d5bVar.b;
                suaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                suaVar.e = min;
                suaVar.d = min;
                bvaVar.h.f = fr9Var.getCurrentWeight();
                bvaVar.h.g = cn.M(32.0f);
                bvaVar.h.l = vm8.e(yuc.w0).k;
                if (bvaVar.h.a.n() == 4) {
                    sua suaVar2 = bvaVar.h;
                    float f3 = d5bVar.a / 2.0f;
                    suaVar2.d = f3;
                    suaVar2.b = f3;
                    suaVar2.i = f3 + 1.0f;
                    float f4 = d5bVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    suaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    suaVar2.j = f7;
                    suaVar2.e = f5 * 2.0f;
                    suaVar2.k = Math.abs(f6 - f7);
                    xua xuaVar = new xua(bvaVar, (byte) 0);
                    arrayList2.add(xuaVar);
                    yua yuaVar = new yua(bvaVar, xuaVar, (byte) 0);
                    arrayList2.add(yuaVar);
                    arrayList.add(yuaVar);
                    yua yuaVar2 = new yua(bvaVar, xuaVar, (byte) 1);
                    arrayList2.add(yuaVar2);
                    arrayList.add(yuaVar2);
                }
                if (bvaVar.h.a.n() == 0) {
                    arrayList2.add(new xua(bvaVar, (byte) 1));
                }
                if (bvaVar.h.a.n() == 2) {
                    arrayList2.add(new xua(bvaVar, (byte) 2));
                }
                if (bvaVar.h.a.n() == 1 || bvaVar.h.a.n() == 3) {
                    arrayList2.add(new zua(bvaVar, bvaVar.h, false, false));
                    arrayList2.add(new zua(bvaVar, bvaVar.h, true, false));
                    arrayList2.add(new zua(bvaVar, bvaVar.h, false, true));
                    arrayList2.add(new zua(bvaVar, bvaVar.h, true, true));
                    arrayList2.add(new xua(bvaVar, (byte) 3, false));
                }
                if (bvaVar.h.a.n() == 3) {
                    sua suaVar3 = bvaVar.h;
                    suaVar3.i = (suaVar3.d * 0.8f) + suaVar3.b;
                    suaVar3.j = (suaVar3.e * 1.2f) + suaVar3.c + suaVar3.f;
                    xua xuaVar2 = new xua(bvaVar, (byte) 4);
                    arrayList2.add(xuaVar2);
                    xuaVar2.b = false;
                    arrayList.add(xuaVar2);
                }
                bvaVar.l = new xua(bvaVar, (byte) 5, false);
                if (bvaVar.h.a.n() != 4) {
                    bvaVar.l.c = false;
                }
                xua xuaVar3 = bvaVar.l;
                xuaVar3.b = false;
                arrayList.add(xuaVar3);
                arrayList2.add(bvaVar.l);
                fr9Var.getPainting().k(bvaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = y50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof s31) {
            bva bvaVar = this.f;
            fr9 fr9Var = bvaVar.a;
            sua suaVar = bvaVar.h;
            if (suaVar != null && suaVar.f != fr9Var.getCurrentWeight()) {
                bvaVar.h.f = fr9Var.getCurrentWeight();
                fr9Var.getPainting().k(bvaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof s31) {
            bva bvaVar = this.f;
            if (bvaVar.h != null) {
                bvaVar.a.getPainting().k(bvaVar.h);
            }
        }
    }

    public void setDelegate(er9 er9Var) {
        this.a = er9Var;
    }

    public void setUndoStore(ysc yscVar) {
        this.b = yscVar;
    }

    public void g(t31 t31Var) {
    }

    public void setQueue(ov3 ov3Var) {
    }
}
