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
public class ji9 extends TextureView {
    public boolean E;
    public ii9 a;
    public ghc b;
    public final x48 c;
    public hi9 d;
    public final nv5 e;
    public final xka f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public ji9(Context context, x48 x48Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = x48Var;
        x48Var.f = this;
        setSurfaceTextureListener(new fi9(this, cn0Var));
        this.e = new nv5(this);
        di9 di9Var = new di9(this, (byte) 0);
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
        obj.b = di9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(am.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(am.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(am.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{am.M(8.0f), am.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        x48Var.a = new q79(this, (byte) 3);
    }

    public final void a() {
        di9 di9Var = new di9(this, (byte) 2);
        nv5 nv5Var = this.e;
        nv5Var.g = new mo8(nv5Var.a.getPainting().g.a, 0.0d, 1.0d);
        nv5Var.l = true;
        nv5Var.a(new Object(), false, di9Var);
    }

    public final void b() {
        ji9 ji9Var;
        xka xkaVar = this.f;
        if (xkaVar != null && (ji9Var = xkaVar.a) != null && ji9Var.getPainting() != null && xkaVar.h != null) {
            x48 painting = ji9Var.getPainting();
            painting.f.f(new t48(painting, (byte) 0));
            xkaVar.m.clear();
            xkaVar.n.clear();
            xkaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        hi9 hi9Var = this.d;
        if (hi9Var != null && hi9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                hi9Var.postRunnable(new s37(hi9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                lf4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        oka okaVar;
        if (this.y instanceof d21) {
            xka xkaVar = this.f;
            Paint paint = xkaVar.c;
            ArrayList arrayList = xkaVar.m;
            ji9 ji9Var = xkaVar.a;
            if (ji9Var != null && ji9Var.getPainting() != null) {
                wua wuaVar = ji9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    wka wkaVar = (wka) arrayList.get(i);
                    if (wkaVar.c && !wkaVar.b) {
                        xkaVar.b(canvas, wuaVar, wkaVar);
                    }
                }
                oka okaVar2 = xkaVar.h;
                if (okaVar2 != null && okaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-okaVar.h) / 3.141592653589793d) * 180.0d), (xkaVar.h.b / wuaVar.a) * canvas.getWidth(), (xkaVar.h.c / wuaVar.b) * canvas.getHeight());
                }
                oka okaVar3 = xkaVar.h;
                if (okaVar3 != null && okaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (xkaVar.h.b / wuaVar.a), canvas.getHeight() * (xkaVar.h.c / wuaVar.b), canvas.getWidth() * (xkaVar.h.i / wuaVar.a), canvas.getHeight() * (xkaVar.h.j / wuaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (xkaVar.h.d / wuaVar.a), canvas2.getHeight() * (xkaVar.h.e / wuaVar.b), canvas2.getWidth() * (xkaVar.h.i / wuaVar.a), canvas2.getHeight() * (xkaVar.h.j / wuaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wka wkaVar2 = (wka) arrayList.get(i2);
                    if (wkaVar2.c && wkaVar2.b) {
                        xkaVar.b(canvas2, wuaVar, wkaVar2);
                    }
                }
                oka okaVar4 = xkaVar.h;
                if (okaVar4 != null && okaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        hi9 hi9Var = this.d;
        if (hi9Var == null) {
            return;
        }
        hi9Var.postRunnable(new iz8(this, runnable, (byte) 27));
    }

    public e21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public x48 getPainting() {
        return this.c;
    }

    public ghc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new di9(this, (byte) 1));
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
        x48 x48Var = this.c;
        if (x48Var != null) {
            f = getWidth() / x48Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        wua wuaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-wuaVar.a) / 2.0f, (-wuaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            xka xkaVar = this.f;
            xkaVar.getClass();
            Matrix matrix2 = new Matrix();
            xkaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            nv5 nv5Var = this.e;
            nv5Var.getClass();
            Matrix matrix3 = new Matrix();
            nv5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        hi9 hi9Var = this.d;
        x48Var.y = kwe.c(kwe.b(hi9Var.n, hi9Var.r), kwe.a(matrix));
    }

    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        xka xkaVar = this.f;
        if (z) {
            xkaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = xkaVar.n;
            ArrayList arrayList2 = xkaVar.m;
            ji9 ji9Var = xkaVar.a;
            if (ji9Var != null && ji9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                xkaVar.h = new oka(d21.o(n));
                wua wuaVar = ji9Var.getPainting().g;
                oka okaVar = xkaVar.h;
                float f = wuaVar.a;
                okaVar.b = f / 2.0f;
                float f2 = wuaVar.b;
                okaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                okaVar.e = min;
                okaVar.d = min;
                xkaVar.h.f = ji9Var.getCurrentWeight();
                xkaVar.h.g = am.M(32.0f);
                xkaVar.h.l = le8.e(djc.t0).k;
                if (xkaVar.h.a.n() == 4) {
                    oka okaVar2 = xkaVar.h;
                    float f3 = wuaVar.a / 2.0f;
                    okaVar2.d = f3;
                    okaVar2.b = f3;
                    okaVar2.i = f3 + 1.0f;
                    float f4 = wuaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    okaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    okaVar2.j = f7;
                    okaVar2.e = f5 * 2.0f;
                    okaVar2.k = Math.abs(f6 - f7);
                    tka tkaVar = new tka(xkaVar, (byte) 0);
                    arrayList2.add(tkaVar);
                    uka ukaVar = new uka(xkaVar, tkaVar, (byte) 0);
                    arrayList2.add(ukaVar);
                    arrayList.add(ukaVar);
                    uka ukaVar2 = new uka(xkaVar, tkaVar, (byte) 1);
                    arrayList2.add(ukaVar2);
                    arrayList.add(ukaVar2);
                }
                if (xkaVar.h.a.n() == 0) {
                    arrayList2.add(new tka(xkaVar, (byte) 1));
                }
                if (xkaVar.h.a.n() == 2) {
                    arrayList2.add(new tka(xkaVar, (byte) 2));
                }
                if (xkaVar.h.a.n() == 1 || xkaVar.h.a.n() == 3) {
                    arrayList2.add(new vka(xkaVar, xkaVar.h, false, false));
                    arrayList2.add(new vka(xkaVar, xkaVar.h, true, false));
                    arrayList2.add(new vka(xkaVar, xkaVar.h, false, true));
                    arrayList2.add(new vka(xkaVar, xkaVar.h, true, true));
                    arrayList2.add(new tka(xkaVar, (byte) 3, false));
                }
                if (xkaVar.h.a.n() == 3) {
                    oka okaVar3 = xkaVar.h;
                    okaVar3.i = (okaVar3.d * 0.8f) + okaVar3.b;
                    okaVar3.j = (okaVar3.e * 1.2f) + okaVar3.c + okaVar3.f;
                    tka tkaVar2 = new tka(xkaVar, (byte) 4);
                    arrayList2.add(tkaVar2);
                    tkaVar2.b = false;
                    arrayList.add(tkaVar2);
                }
                xkaVar.l = new tka(xkaVar, (byte) 5, false);
                if (xkaVar.h.a.n() != 4) {
                    xkaVar.l.c = false;
                }
                tka tkaVar3 = xkaVar.l;
                tkaVar3.b = false;
                arrayList.add(tkaVar3);
                arrayList2.add(xkaVar.l);
                ji9Var.getPainting().k(xkaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = j10.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            xka xkaVar = this.f;
            ji9 ji9Var = xkaVar.a;
            oka okaVar = xkaVar.h;
            if (okaVar != null && okaVar.f != ji9Var.getCurrentWeight()) {
                xkaVar.h.f = ji9Var.getCurrentWeight();
                ji9Var.getPainting().k(xkaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            xka xkaVar = this.f;
            if (xkaVar.h != null) {
                xkaVar.a.getPainting().k(xkaVar.h);
            }
        }
    }

    public void setDelegate(ii9 ii9Var) {
        this.a = ii9Var;
    }

    public void setUndoStore(ghc ghcVar) {
        this.b = ghcVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(dr3 dr3Var) {
    }
}
