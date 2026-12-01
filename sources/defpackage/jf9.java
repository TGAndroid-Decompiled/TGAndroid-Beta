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
public class jf9 extends TextureView {
    public boolean E;
    public if9 a;
    public gec b;
    public final w18 c;
    public hf9 d;
    public final at5 e;
    public final aia f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public h11 y;

    public jf9(Context context, w18 w18Var, Bitmap bitmap, Bitmap bitmap2, em0 em0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = w18Var;
        w18Var.f = this;
        setSurfaceTextureListener(new ff9(this, em0Var));
        this.e = new at5(this);
        df9 df9Var = new df9(this, (byte) 0);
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
        obj.b = df9Var;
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
        w18Var.a = new jc9(this, (byte) 1);
    }

    public final void a() {
        df9 df9Var = new df9(this, (byte) 2);
        at5 at5Var = this.e;
        at5Var.g = new ll8(at5Var.a.getPainting().g.a, 0.0d, 1.0d);
        at5Var.l = true;
        at5Var.a(new Object(), false, df9Var);
    }

    public final void b() {
        jf9 jf9Var;
        aia aiaVar = this.f;
        if (aiaVar != null && (jf9Var = aiaVar.a) != null && jf9Var.getPainting() != null && aiaVar.h != null) {
            w18 painting = jf9Var.getPainting();
            painting.f.f(new t18(painting, (byte) 0));
            aiaVar.m.clear();
            aiaVar.n.clear();
            aiaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof g11) {
            this.f.e();
        }
        hf9 hf9Var = this.d;
        if (hf9Var != null && hf9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                hf9Var.postRunnable(new p17(hf9Var, z, z2, bitmapArr, countDownLatch));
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
        rha rhaVar;
        if (this.y instanceof g11) {
            aia aiaVar = this.f;
            Paint paint = aiaVar.c;
            ArrayList arrayList = aiaVar.m;
            jf9 jf9Var = aiaVar.a;
            if (jf9Var != null && jf9Var.getPainting() != null) {
                qra qraVar = jf9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    zha zhaVar = (zha) arrayList.get(i);
                    if (zhaVar.c && !zhaVar.b) {
                        aiaVar.b(canvas, qraVar, zhaVar);
                    }
                }
                rha rhaVar2 = aiaVar.h;
                if (rhaVar2 != null && rhaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-rhaVar.h) / 3.141592653589793d) * 180.0d), (aiaVar.h.b / qraVar.a) * canvas.getWidth(), (aiaVar.h.c / qraVar.b) * canvas.getHeight());
                }
                rha rhaVar3 = aiaVar.h;
                if (rhaVar3 != null && rhaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (aiaVar.h.b / qraVar.a), canvas.getHeight() * (aiaVar.h.c / qraVar.b), canvas.getWidth() * (aiaVar.h.i / qraVar.a), canvas.getHeight() * (aiaVar.h.j / qraVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (aiaVar.h.d / qraVar.a), canvas2.getHeight() * (aiaVar.h.e / qraVar.b), canvas2.getWidth() * (aiaVar.h.i / qraVar.a), canvas2.getHeight() * (aiaVar.h.j / qraVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    zha zhaVar2 = (zha) arrayList.get(i2);
                    if (zhaVar2.c && zhaVar2.b) {
                        aiaVar.b(canvas2, qraVar, zhaVar2);
                    }
                }
                rha rhaVar4 = aiaVar.h;
                if (rhaVar4 != null && rhaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        hf9 hf9Var = this.d;
        if (hf9Var == null) {
            return;
        }
        hf9Var.postRunnable(new b49(this, runnable, (byte) 14));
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

    public w18 getPainting() {
        return this.c;
    }

    public gec getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new df9(this, (byte) 1));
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
        w18 w18Var = this.c;
        if (w18Var != null) {
            f = getWidth() / w18Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        qra qraVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-qraVar.a) / 2.0f, (-qraVar.b) / 2.0f);
        if (this.y instanceof g11) {
            aia aiaVar = this.f;
            aiaVar.getClass();
            Matrix matrix2 = new Matrix();
            aiaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            at5 at5Var = this.e;
            at5Var.getClass();
            Matrix matrix3 = new Matrix();
            at5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        hf9 hf9Var = this.d;
        w18Var.y = gte.c(gte.b(hf9Var.n, hf9Var.r), gte.a(matrix));
    }

    public void setBrush(h11 h11Var) {
        boolean z = this.y instanceof g11;
        aia aiaVar = this.f;
        if (z) {
            aiaVar.e();
        }
        this.y = h11Var;
        i();
        this.c.q(this.y);
        h11 h11Var2 = this.y;
        if (h11Var2 instanceof g11) {
            int n = ((g11) h11Var2).n();
            ArrayList arrayList = aiaVar.n;
            ArrayList arrayList2 = aiaVar.m;
            jf9 jf9Var = aiaVar.a;
            if (jf9Var != null && jf9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                aiaVar.h = new rha(g11.o(n));
                qra qraVar = jf9Var.getPainting().g;
                rha rhaVar = aiaVar.h;
                float f = qraVar.a;
                rhaVar.b = f / 2.0f;
                float f2 = qraVar.b;
                rhaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                rhaVar.e = min;
                rhaVar.d = min;
                aiaVar.h.f = jf9Var.getCurrentWeight();
                aiaVar.h.g = gl.M(32.0f);
                aiaVar.h.l = kb8.e(dgc.t0).k;
                if (aiaVar.h.a.n() == 4) {
                    rha rhaVar2 = aiaVar.h;
                    float f3 = qraVar.a / 2.0f;
                    rhaVar2.d = f3;
                    rhaVar2.b = f3;
                    rhaVar2.i = f3 + 1.0f;
                    float f4 = qraVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    rhaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    rhaVar2.j = f7;
                    rhaVar2.e = f5 * 2.0f;
                    rhaVar2.k = Math.abs(f6 - f7);
                    wha whaVar = new wha(aiaVar, (byte) 0);
                    arrayList2.add(whaVar);
                    xha xhaVar = new xha(aiaVar, whaVar, (byte) 0);
                    arrayList2.add(xhaVar);
                    arrayList.add(xhaVar);
                    xha xhaVar2 = new xha(aiaVar, whaVar, (byte) 1);
                    arrayList2.add(xhaVar2);
                    arrayList.add(xhaVar2);
                }
                if (aiaVar.h.a.n() == 0) {
                    arrayList2.add(new wha(aiaVar, (byte) 1));
                }
                if (aiaVar.h.a.n() == 2) {
                    arrayList2.add(new wha(aiaVar, (byte) 2));
                }
                if (aiaVar.h.a.n() == 1 || aiaVar.h.a.n() == 3) {
                    arrayList2.add(new yha(aiaVar, aiaVar.h, false, false));
                    arrayList2.add(new yha(aiaVar, aiaVar.h, true, false));
                    arrayList2.add(new yha(aiaVar, aiaVar.h, false, true));
                    arrayList2.add(new yha(aiaVar, aiaVar.h, true, true));
                    arrayList2.add(new wha(aiaVar, (byte) 3, false));
                }
                if (aiaVar.h.a.n() == 3) {
                    rha rhaVar3 = aiaVar.h;
                    rhaVar3.i = (rhaVar3.d * 0.8f) + rhaVar3.b;
                    rhaVar3.j = (rhaVar3.e * 1.2f) + rhaVar3.c + rhaVar3.f;
                    wha whaVar2 = new wha(aiaVar, (byte) 4);
                    arrayList2.add(whaVar2);
                    whaVar2.b = false;
                    arrayList.add(whaVar2);
                }
                aiaVar.l = new wha(aiaVar, (byte) 5, false);
                if (aiaVar.h.a.n() != 4) {
                    aiaVar.l.c = false;
                }
                wha whaVar3 = aiaVar.l;
                whaVar3.b = false;
                arrayList.add(whaVar3);
                arrayList2.add(aiaVar.l);
                jf9Var.getPainting().k(aiaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = m00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof g11) {
            aia aiaVar = this.f;
            jf9 jf9Var = aiaVar.a;
            rha rhaVar = aiaVar.h;
            if (rhaVar != null && rhaVar.f != jf9Var.getCurrentWeight()) {
                aiaVar.h.f = jf9Var.getCurrentWeight();
                jf9Var.getPainting().k(aiaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof g11) {
            aia aiaVar = this.f;
            if (aiaVar.h != null) {
                aiaVar.a.getPainting().k(aiaVar.h);
            }
        }
    }

    public void setDelegate(if9 if9Var) {
        this.a = if9Var;
    }

    public void setUndoStore(gec gecVar) {
        this.b = gecVar;
    }

    public void g(h11 h11Var) {
    }

    public void setQueue(aq3 aq3Var) {
    }
}
