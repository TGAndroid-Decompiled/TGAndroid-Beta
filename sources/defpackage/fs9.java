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
public class fs9 extends TextureView {
    public boolean H;
    public es9 a;
    public huc b;
    public final he8 c;
    public ds9 d;
    public final p26 e;
    public final bwa f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public v31 y;

    public fs9(Context context, he8 he8Var, Bitmap bitmap, Bitmap bitmap2, to0 to0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = he8Var;
        he8Var.f = this;
        setSurfaceTextureListener(new bs9(this, to0Var));
        this.e = new p26(this);
        zr9 zr9Var = new zr9(this, (byte) 0);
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
        obj.b = zr9Var;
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
        he8Var.a = new dw8(this, (byte) 8);
    }

    public final void a() {
        zr9 zr9Var = new zr9(this, (byte) 2);
        p26 p26Var = this.e;
        p26Var.g = new wx8(p26Var.a.getPainting().g.a, 0.0d, 1.0d);
        p26Var.l = true;
        p26Var.a(new Object(), false, zr9Var);
    }

    public final void b() {
        fs9 fs9Var;
        bwa bwaVar = this.f;
        if (bwaVar != null && (fs9Var = bwaVar.a) != null && fs9Var.getPainting() != null && bwaVar.h != null) {
            he8 painting = fs9Var.getPainting();
            painting.f.f(new ee8(painting, (byte) 0));
            bwaVar.m.clear();
            bwaVar.n.clear();
            bwaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof u31) {
            this.f.e();
        }
        ds9 ds9Var = this.d;
        if (ds9Var != null && ds9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                ds9Var.postRunnable(new wb7(ds9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                tk4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        sva svaVar;
        if (this.y instanceof u31) {
            bwa bwaVar = this.f;
            Paint paint = bwaVar.c;
            ArrayList arrayList = bwaVar.m;
            fs9 fs9Var = bwaVar.a;
            if (fs9Var != null && fs9Var.getPainting() != null) {
                c6b c6bVar = fs9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    awa awaVar = (awa) arrayList.get(i);
                    if (awaVar.c && !awaVar.b) {
                        bwaVar.b(canvas, c6bVar, awaVar);
                    }
                }
                sva svaVar2 = bwaVar.h;
                if (svaVar2 != null && svaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-svaVar.h) / 3.141592653589793d) * 180.0d), (bwaVar.h.b / c6bVar.a) * canvas.getWidth(), (bwaVar.h.c / c6bVar.b) * canvas.getHeight());
                }
                sva svaVar3 = bwaVar.h;
                if (svaVar3 != null && svaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (bwaVar.h.b / c6bVar.a), canvas.getHeight() * (bwaVar.h.c / c6bVar.b), canvas.getWidth() * (bwaVar.h.i / c6bVar.a), canvas.getHeight() * (bwaVar.h.j / c6bVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (bwaVar.h.d / c6bVar.a), canvas2.getHeight() * (bwaVar.h.e / c6bVar.b), canvas2.getWidth() * (bwaVar.h.i / c6bVar.a), canvas2.getHeight() * (bwaVar.h.j / c6bVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    awa awaVar2 = (awa) arrayList.get(i2);
                    if (awaVar2.c && awaVar2.b) {
                        bwaVar.b(canvas2, c6bVar, awaVar2);
                    }
                }
                sva svaVar4 = bwaVar.h;
                if (svaVar4 != null && svaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        ds9 ds9Var = this.d;
        if (ds9Var == null) {
            return;
        }
        ds9Var.postRunnable(new bh9(this, runnable, (byte) 15));
    }

    public v31 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public he8 getPainting() {
        return this.c;
    }

    public huc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new zr9(this, (byte) 1));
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
        he8 he8Var = this.c;
        if (he8Var != null) {
            f = getWidth() / he8Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        c6b c6bVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-c6bVar.a) / 2.0f, (-c6bVar.b) / 2.0f);
        if (this.y instanceof u31) {
            bwa bwaVar = this.f;
            bwaVar.getClass();
            Matrix matrix2 = new Matrix();
            bwaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            p26 p26Var = this.e;
            p26Var.getClass();
            Matrix matrix3 = new Matrix();
            p26Var.t = matrix3;
            matrix.invert(matrix3);
        }
        ds9 ds9Var = this.d;
        he8Var.y = ecf.c(ecf.b(ds9Var.n, ds9Var.r), ecf.a(matrix));
    }

    public void setBrush(v31 v31Var) {
        boolean z = this.y instanceof u31;
        bwa bwaVar = this.f;
        if (z) {
            bwaVar.e();
        }
        this.y = v31Var;
        i();
        this.c.q(this.y);
        v31 v31Var2 = this.y;
        if (v31Var2 instanceof u31) {
            int n = ((u31) v31Var2).n();
            ArrayList arrayList = bwaVar.n;
            ArrayList arrayList2 = bwaVar.m;
            fs9 fs9Var = bwaVar.a;
            if (fs9Var != null && fs9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                bwaVar.h = new sva(u31.o(n));
                c6b c6bVar = fs9Var.getPainting().g;
                sva svaVar = bwaVar.h;
                float f = c6bVar.a;
                svaVar.b = f / 2.0f;
                float f2 = c6bVar.b;
                svaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                svaVar.e = min;
                svaVar.d = min;
                bwaVar.h.f = fs9Var.getCurrentWeight();
                bwaVar.h.g = cn.M(32.0f);
                bwaVar.h.l = vn8.e(hwc.w0).k;
                if (bwaVar.h.a.n() == 4) {
                    sva svaVar2 = bwaVar.h;
                    float f3 = c6bVar.a / 2.0f;
                    svaVar2.d = f3;
                    svaVar2.b = f3;
                    svaVar2.i = f3 + 1.0f;
                    float f4 = c6bVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    svaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    svaVar2.j = f7;
                    svaVar2.e = f5 * 2.0f;
                    svaVar2.k = Math.abs(f6 - f7);
                    xva xvaVar = new xva(bwaVar, (byte) 0);
                    arrayList2.add(xvaVar);
                    yva yvaVar = new yva(bwaVar, xvaVar, (byte) 0);
                    arrayList2.add(yvaVar);
                    arrayList.add(yvaVar);
                    yva yvaVar2 = new yva(bwaVar, xvaVar, (byte) 1);
                    arrayList2.add(yvaVar2);
                    arrayList.add(yvaVar2);
                }
                if (bwaVar.h.a.n() == 0) {
                    arrayList2.add(new xva(bwaVar, (byte) 1));
                }
                if (bwaVar.h.a.n() == 2) {
                    arrayList2.add(new xva(bwaVar, (byte) 2));
                }
                if (bwaVar.h.a.n() == 1 || bwaVar.h.a.n() == 3) {
                    arrayList2.add(new zva(bwaVar, bwaVar.h, false, false));
                    arrayList2.add(new zva(bwaVar, bwaVar.h, true, false));
                    arrayList2.add(new zva(bwaVar, bwaVar.h, false, true));
                    arrayList2.add(new zva(bwaVar, bwaVar.h, true, true));
                    arrayList2.add(new xva(bwaVar, (byte) 3, false));
                }
                if (bwaVar.h.a.n() == 3) {
                    sva svaVar3 = bwaVar.h;
                    svaVar3.i = (svaVar3.d * 0.8f) + svaVar3.b;
                    svaVar3.j = (svaVar3.e * 1.2f) + svaVar3.c + svaVar3.f;
                    xva xvaVar2 = new xva(bwaVar, (byte) 4);
                    arrayList2.add(xvaVar2);
                    xvaVar2.b = false;
                    arrayList.add(xvaVar2);
                }
                bwaVar.l = new xva(bwaVar, (byte) 5, false);
                if (bwaVar.h.a.n() != 4) {
                    bwaVar.l.c = false;
                }
                xva xvaVar3 = bwaVar.l;
                xvaVar3.b = false;
                arrayList.add(xvaVar3);
                arrayList2.add(bwaVar.l);
                fs9Var.getPainting().k(bwaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = y50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof u31) {
            bwa bwaVar = this.f;
            fs9 fs9Var = bwaVar.a;
            sva svaVar = bwaVar.h;
            if (svaVar != null && svaVar.f != fs9Var.getCurrentWeight()) {
                bwaVar.h.f = fs9Var.getCurrentWeight();
                fs9Var.getPainting().k(bwaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof u31) {
            bwa bwaVar = this.f;
            if (bwaVar.h != null) {
                bwaVar.a.getPainting().k(bwaVar.h);
            }
        }
    }

    public void setDelegate(es9 es9Var) {
        this.a = es9Var;
    }

    public void setUndoStore(huc hucVar) {
        this.b = hucVar;
    }

    public void g(v31 v31Var) {
    }

    public void setQueue(qv3 qv3Var) {
    }
}
