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
public class si9 extends TextureView {
    public boolean E;
    public ri9 a;
    public rhc b;
    public final i58 c;
    public qi9 d;
    public final ov5 e;
    public final ela f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public si9(Context context, i58 i58Var, Bitmap bitmap, Bitmap bitmap2, bn0 bn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = i58Var;
        i58Var.f = this;
        setSurfaceTextureListener(new oi9(this, bn0Var));
        this.e = new ov5(this);
        mi9 mi9Var = new mi9(this, (byte) 0);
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
        obj.b = mi9Var;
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
        i58Var.a = new tm4(this, (byte) 29);
    }

    public final void a() {
        mi9 mi9Var = new mi9(this, (byte) 2);
        ov5 ov5Var = this.e;
        ov5Var.g = new wo8(ov5Var.a.getPainting().g.a, 0.0d, 1.0d);
        ov5Var.l = true;
        ov5Var.a(new Object(), false, mi9Var);
    }

    public final void b() {
        si9 si9Var;
        ela elaVar = this.f;
        if (elaVar != null && (si9Var = elaVar.a) != null && si9Var.getPainting() != null && elaVar.h != null) {
            i58 painting = si9Var.getPainting();
            painting.f.f(new f58(painting, (byte) 0));
            elaVar.m.clear();
            elaVar.n.clear();
            elaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        qi9 qi9Var = this.d;
        if (qi9Var != null && qi9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                qi9Var.postRunnable(new e47(qi9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                mf4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        uka ukaVar;
        if (this.y instanceof d21) {
            ela elaVar = this.f;
            Paint paint = elaVar.c;
            ArrayList arrayList = elaVar.m;
            si9 si9Var = elaVar.a;
            if (si9Var != null && si9Var.getPainting() != null) {
                cva cvaVar = si9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    dla dlaVar = (dla) arrayList.get(i);
                    if (dlaVar.c && !dlaVar.b) {
                        elaVar.b(canvas, cvaVar, dlaVar);
                    }
                }
                uka ukaVar2 = elaVar.h;
                if (ukaVar2 != null && ukaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-ukaVar.h) / 3.141592653589793d) * 180.0d), (elaVar.h.b / cvaVar.a) * canvas.getWidth(), (elaVar.h.c / cvaVar.b) * canvas.getHeight());
                }
                uka ukaVar3 = elaVar.h;
                if (ukaVar3 != null && ukaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (elaVar.h.b / cvaVar.a), canvas.getHeight() * (elaVar.h.c / cvaVar.b), canvas.getWidth() * (elaVar.h.i / cvaVar.a), canvas.getHeight() * (elaVar.h.j / cvaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (elaVar.h.d / cvaVar.a), canvas2.getHeight() * (elaVar.h.e / cvaVar.b), canvas2.getWidth() * (elaVar.h.i / cvaVar.a), canvas2.getHeight() * (elaVar.h.j / cvaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dla dlaVar2 = (dla) arrayList.get(i2);
                    if (dlaVar2.c && dlaVar2.b) {
                        elaVar.b(canvas2, cvaVar, dlaVar2);
                    }
                }
                uka ukaVar4 = elaVar.h;
                if (ukaVar4 != null && ukaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        qi9 qi9Var = this.d;
        if (qi9Var == null) {
            return;
        }
        qi9Var.postRunnable(new rz8(this, runnable, (byte) 27));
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

    public i58 getPainting() {
        return this.c;
    }

    public rhc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new mi9(this, (byte) 1));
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
        i58 i58Var = this.c;
        if (i58Var != null) {
            f = getWidth() / i58Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        cva cvaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-cvaVar.a) / 2.0f, (-cvaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            ela elaVar = this.f;
            elaVar.getClass();
            Matrix matrix2 = new Matrix();
            elaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            ov5 ov5Var = this.e;
            ov5Var.getClass();
            Matrix matrix3 = new Matrix();
            ov5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        qi9 qi9Var = this.d;
        i58Var.y = swe.c(swe.b(qi9Var.n, qi9Var.r), swe.a(matrix));
    }

    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        ela elaVar = this.f;
        if (z) {
            elaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = elaVar.n;
            ArrayList arrayList2 = elaVar.m;
            si9 si9Var = elaVar.a;
            if (si9Var != null && si9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                elaVar.h = new uka(d21.o(n));
                cva cvaVar = si9Var.getPainting().g;
                uka ukaVar = elaVar.h;
                float f = cvaVar.a;
                ukaVar.b = f / 2.0f;
                float f2 = cvaVar.b;
                ukaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                ukaVar.e = min;
                ukaVar.d = min;
                elaVar.h.f = si9Var.getCurrentWeight();
                elaVar.h.g = bm.M(32.0f);
                elaVar.h.l = ue8.e(njc.t0).k;
                if (elaVar.h.a.n() == 4) {
                    uka ukaVar2 = elaVar.h;
                    float f3 = cvaVar.a / 2.0f;
                    ukaVar2.d = f3;
                    ukaVar2.b = f3;
                    ukaVar2.i = f3 + 1.0f;
                    float f4 = cvaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    ukaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    ukaVar2.j = f7;
                    ukaVar2.e = f5 * 2.0f;
                    ukaVar2.k = Math.abs(f6 - f7);
                    ala alaVar = new ala(elaVar, (byte) 0);
                    arrayList2.add(alaVar);
                    bla blaVar = new bla(elaVar, alaVar, (byte) 0);
                    arrayList2.add(blaVar);
                    arrayList.add(blaVar);
                    bla blaVar2 = new bla(elaVar, alaVar, (byte) 1);
                    arrayList2.add(blaVar2);
                    arrayList.add(blaVar2);
                }
                if (elaVar.h.a.n() == 0) {
                    arrayList2.add(new ala(elaVar, (byte) 1));
                }
                if (elaVar.h.a.n() == 2) {
                    arrayList2.add(new ala(elaVar, (byte) 2));
                }
                if (elaVar.h.a.n() == 1 || elaVar.h.a.n() == 3) {
                    arrayList2.add(new cla(elaVar, elaVar.h, false, false));
                    arrayList2.add(new cla(elaVar, elaVar.h, true, false));
                    arrayList2.add(new cla(elaVar, elaVar.h, false, true));
                    arrayList2.add(new cla(elaVar, elaVar.h, true, true));
                    arrayList2.add(new ala(elaVar, (byte) 3, false));
                }
                if (elaVar.h.a.n() == 3) {
                    uka ukaVar3 = elaVar.h;
                    ukaVar3.i = (ukaVar3.d * 0.8f) + ukaVar3.b;
                    ukaVar3.j = (ukaVar3.e * 1.2f) + ukaVar3.c + ukaVar3.f;
                    ala alaVar2 = new ala(elaVar, (byte) 4);
                    arrayList2.add(alaVar2);
                    alaVar2.b = false;
                    arrayList.add(alaVar2);
                }
                elaVar.l = new ala(elaVar, (byte) 5, false);
                if (elaVar.h.a.n() != 4) {
                    elaVar.l.c = false;
                }
                ala alaVar3 = elaVar.l;
                alaVar3.b = false;
                arrayList.add(alaVar3);
                arrayList2.add(elaVar.l);
                si9Var.getPainting().k(elaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = k10.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            ela elaVar = this.f;
            si9 si9Var = elaVar.a;
            uka ukaVar = elaVar.h;
            if (ukaVar != null && ukaVar.f != si9Var.getCurrentWeight()) {
                elaVar.h.f = si9Var.getCurrentWeight();
                si9Var.getPainting().k(elaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            ela elaVar = this.f;
            if (elaVar.h != null) {
                elaVar.a.getPainting().k(elaVar.h);
            }
        }
    }

    public void setDelegate(ri9 ri9Var) {
        this.a = ri9Var;
    }

    public void setUndoStore(rhc rhcVar) {
        this.b = rhcVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(er3 er3Var) {
    }
}
