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
public class ff9 extends TextureView {
    public boolean E;
    public ef9 a;
    public bec b;
    public final s18 c;
    public df9 d;
    public final at5 e;
    public final wha f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public h11 y;

    public ff9(Context context, s18 s18Var, Bitmap bitmap, Bitmap bitmap2, em0 em0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = s18Var;
        s18Var.f = this;
        setSurfaceTextureListener(new bf9(this, em0Var));
        this.e = new at5(this);
        ze9 ze9Var = new ze9(this, (byte) 0);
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
        obj.b = ze9Var;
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
        s18Var.a = new fc9(this, (byte) 1);
    }

    public final void a() {
        ze9 ze9Var = new ze9(this, (byte) 2);
        at5 at5Var = this.e;
        at5Var.g = new hl8(at5Var.a.getPainting().g.a, 0.0d, 1.0d);
        at5Var.l = true;
        at5Var.a(new Object(), false, ze9Var);
    }

    public final void b() {
        ff9 ff9Var;
        wha whaVar = this.f;
        if (whaVar != null && (ff9Var = whaVar.a) != null && ff9Var.getPainting() != null && whaVar.h != null) {
            s18 painting = ff9Var.getPainting();
            painting.f.f(new p18(painting, (byte) 0));
            whaVar.m.clear();
            whaVar.n.clear();
            whaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof g11) {
            this.f.e();
        }
        df9 df9Var = this.d;
        if (df9Var != null && df9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                df9Var.postRunnable(new p17(df9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                zd4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        nha nhaVar;
        if (this.y instanceof g11) {
            wha whaVar = this.f;
            Paint paint = whaVar.c;
            ArrayList arrayList = whaVar.m;
            ff9 ff9Var = whaVar.a;
            if (ff9Var != null && ff9Var.getPainting() != null) {
                mra mraVar = ff9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    vha vhaVar = (vha) arrayList.get(i);
                    if (vhaVar.c && !vhaVar.b) {
                        whaVar.b(canvas, mraVar, vhaVar);
                    }
                }
                nha nhaVar2 = whaVar.h;
                if (nhaVar2 != null && nhaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-nhaVar.h) / 3.141592653589793d) * 180.0d), (whaVar.h.b / mraVar.a) * canvas.getWidth(), (whaVar.h.c / mraVar.b) * canvas.getHeight());
                }
                nha nhaVar3 = whaVar.h;
                if (nhaVar3 != null && nhaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (whaVar.h.b / mraVar.a), canvas.getHeight() * (whaVar.h.c / mraVar.b), canvas.getWidth() * (whaVar.h.i / mraVar.a), canvas.getHeight() * (whaVar.h.j / mraVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (whaVar.h.d / mraVar.a), canvas2.getHeight() * (whaVar.h.e / mraVar.b), canvas2.getWidth() * (whaVar.h.i / mraVar.a), canvas2.getHeight() * (whaVar.h.j / mraVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    vha vhaVar2 = (vha) arrayList.get(i2);
                    if (vhaVar2.c && vhaVar2.b) {
                        whaVar.b(canvas2, mraVar, vhaVar2);
                    }
                }
                nha nhaVar4 = whaVar.h;
                if (nhaVar4 != null && nhaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        df9 df9Var = this.d;
        if (df9Var == null) {
            return;
        }
        df9Var.postRunnable(new c49(this, runnable, (byte) 13));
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

    public s18 getPainting() {
        return this.c;
    }

    public bec getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new ze9(this, (byte) 1));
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
        s18 s18Var = this.c;
        if (s18Var != null) {
            f = getWidth() / s18Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        mra mraVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-mraVar.a) / 2.0f, (-mraVar.b) / 2.0f);
        if (this.y instanceof g11) {
            wha whaVar = this.f;
            whaVar.getClass();
            Matrix matrix2 = new Matrix();
            whaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            at5 at5Var = this.e;
            at5Var.getClass();
            Matrix matrix3 = new Matrix();
            at5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        df9 df9Var = this.d;
        s18Var.y = cte.c(cte.b(df9Var.n, df9Var.r), cte.a(matrix));
    }

    public void setBrush(h11 h11Var) {
        boolean z = this.y instanceof g11;
        wha whaVar = this.f;
        if (z) {
            whaVar.e();
        }
        this.y = h11Var;
        i();
        this.c.q(this.y);
        h11 h11Var2 = this.y;
        if (h11Var2 instanceof g11) {
            int n = ((g11) h11Var2).n();
            ArrayList arrayList = whaVar.n;
            ArrayList arrayList2 = whaVar.m;
            ff9 ff9Var = whaVar.a;
            if (ff9Var != null && ff9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                whaVar.h = new nha(g11.o(n));
                mra mraVar = ff9Var.getPainting().g;
                nha nhaVar = whaVar.h;
                float f = mraVar.a;
                nhaVar.b = f / 2.0f;
                float f2 = mraVar.b;
                nhaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                nhaVar.e = min;
                nhaVar.d = min;
                whaVar.h.f = ff9Var.getCurrentWeight();
                whaVar.h.g = gl.M(32.0f);
                whaVar.h.l = gb8.e(yfc.t0).k;
                if (whaVar.h.a.n() == 4) {
                    nha nhaVar2 = whaVar.h;
                    float f3 = mraVar.a / 2.0f;
                    nhaVar2.d = f3;
                    nhaVar2.b = f3;
                    nhaVar2.i = f3 + 1.0f;
                    float f4 = mraVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    nhaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    nhaVar2.j = f7;
                    nhaVar2.e = f5 * 2.0f;
                    nhaVar2.k = Math.abs(f6 - f7);
                    sha shaVar = new sha(whaVar, (byte) 0);
                    arrayList2.add(shaVar);
                    tha thaVar = new tha(whaVar, shaVar, (byte) 0);
                    arrayList2.add(thaVar);
                    arrayList.add(thaVar);
                    tha thaVar2 = new tha(whaVar, shaVar, (byte) 1);
                    arrayList2.add(thaVar2);
                    arrayList.add(thaVar2);
                }
                if (whaVar.h.a.n() == 0) {
                    arrayList2.add(new sha(whaVar, (byte) 1));
                }
                if (whaVar.h.a.n() == 2) {
                    arrayList2.add(new sha(whaVar, (byte) 2));
                }
                if (whaVar.h.a.n() == 1 || whaVar.h.a.n() == 3) {
                    arrayList2.add(new uha(whaVar, whaVar.h, false, false));
                    arrayList2.add(new uha(whaVar, whaVar.h, true, false));
                    arrayList2.add(new uha(whaVar, whaVar.h, false, true));
                    arrayList2.add(new uha(whaVar, whaVar.h, true, true));
                    arrayList2.add(new sha(whaVar, (byte) 3, false));
                }
                if (whaVar.h.a.n() == 3) {
                    nha nhaVar3 = whaVar.h;
                    nhaVar3.i = (nhaVar3.d * 0.8f) + nhaVar3.b;
                    nhaVar3.j = (nhaVar3.e * 1.2f) + nhaVar3.c + nhaVar3.f;
                    sha shaVar2 = new sha(whaVar, (byte) 4);
                    arrayList2.add(shaVar2);
                    shaVar2.b = false;
                    arrayList.add(shaVar2);
                }
                whaVar.l = new sha(whaVar, (byte) 5, false);
                if (whaVar.h.a.n() != 4) {
                    whaVar.l.c = false;
                }
                sha shaVar3 = whaVar.l;
                shaVar3.b = false;
                arrayList.add(shaVar3);
                arrayList2.add(whaVar.l);
                ff9Var.getPainting().k(whaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = m00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof g11) {
            wha whaVar = this.f;
            ff9 ff9Var = whaVar.a;
            nha nhaVar = whaVar.h;
            if (nhaVar != null && nhaVar.f != ff9Var.getCurrentWeight()) {
                whaVar.h.f = ff9Var.getCurrentWeight();
                ff9Var.getPainting().k(whaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof g11) {
            wha whaVar = this.f;
            if (whaVar.h != null) {
                whaVar.a.getPainting().k(whaVar.h);
            }
        }
    }

    public void setDelegate(ef9 ef9Var) {
        this.a = ef9Var;
    }

    public void setUndoStore(bec becVar) {
        this.b = becVar;
    }

    public void g(h11 h11Var) {
    }

    public void setQueue(aq3 aq3Var) {
    }
}
