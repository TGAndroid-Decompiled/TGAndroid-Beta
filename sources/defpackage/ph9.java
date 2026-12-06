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
public class ph9 extends TextureView {
    public boolean E;
    public oh9 a;
    public xgc b;
    public final a48 c;
    public nh9 d;
    public final ku5 e;
    public final ika f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public z11 y;

    public ph9(Context context, a48 a48Var, Bitmap bitmap, Bitmap bitmap2, wm0 wm0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = a48Var;
        a48Var.f = this;
        setSurfaceTextureListener(new lh9(this, wm0Var));
        this.e = new ku5(this);
        jh9 jh9Var = new jh9(this, (byte) 0);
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
        obj.b = jh9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(ul.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(ul.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(ul.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{ul.M(8.0f), ul.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        a48Var.a = new cp8(this, (byte) 6);
    }

    public final void a() {
        jh9 jh9Var = new jh9(this, (byte) 2);
        ku5 ku5Var = this.e;
        ku5Var.g = new pn8(ku5Var.a.getPainting().g.a, 0.0d, 1.0d);
        ku5Var.l = true;
        ku5Var.a(new Object(), false, jh9Var);
    }

    public final void b() {
        ph9 ph9Var;
        ika ikaVar = this.f;
        if (ikaVar != null && (ph9Var = ikaVar.a) != null && ph9Var.getPainting() != null && ikaVar.h != null) {
            a48 painting = ph9Var.getPainting();
            painting.f.f(new x38(painting, (byte) 0));
            ikaVar.m.clear();
            ikaVar.n.clear();
            ikaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof y11) {
            this.f.e();
        }
        nh9 nh9Var = this.d;
        if (nh9Var != null && nh9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                nh9Var.postRunnable(new a37(nh9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                if4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        zja zjaVar;
        if (this.y instanceof y11) {
            ika ikaVar = this.f;
            Paint paint = ikaVar.c;
            ArrayList arrayList = ikaVar.m;
            ph9 ph9Var = ikaVar.a;
            if (ph9Var != null && ph9Var.getPainting() != null) {
                fua fuaVar = ph9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    hka hkaVar = (hka) arrayList.get(i);
                    if (hkaVar.c && !hkaVar.b) {
                        ikaVar.b(canvas, fuaVar, hkaVar);
                    }
                }
                zja zjaVar2 = ikaVar.h;
                if (zjaVar2 != null && zjaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-zjaVar.h) / 3.141592653589793d) * 180.0d), (ikaVar.h.b / fuaVar.a) * canvas.getWidth(), (ikaVar.h.c / fuaVar.b) * canvas.getHeight());
                }
                zja zjaVar3 = ikaVar.h;
                if (zjaVar3 != null && zjaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (ikaVar.h.b / fuaVar.a), canvas.getHeight() * (ikaVar.h.c / fuaVar.b), canvas.getWidth() * (ikaVar.h.i / fuaVar.a), canvas.getHeight() * (ikaVar.h.j / fuaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (ikaVar.h.d / fuaVar.a), canvas2.getHeight() * (ikaVar.h.e / fuaVar.b), canvas2.getWidth() * (ikaVar.h.i / fuaVar.a), canvas2.getHeight() * (ikaVar.h.j / fuaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hka hkaVar2 = (hka) arrayList.get(i2);
                    if (hkaVar2.c && hkaVar2.b) {
                        ikaVar.b(canvas2, fuaVar, hkaVar2);
                    }
                }
                zja zjaVar4 = ikaVar.h;
                if (zjaVar4 != null && zjaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        nh9 nh9Var = this.d;
        if (nh9Var == null) {
            return;
        }
        nh9Var.postRunnable(new zy8(this, runnable, (byte) 24));
    }

    public z11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public a48 getPainting() {
        return this.c;
    }

    public xgc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new jh9(this, (byte) 1));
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
        a48 a48Var = this.c;
        if (a48Var != null) {
            f = getWidth() / a48Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        fua fuaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-fuaVar.a) / 2.0f, (-fuaVar.b) / 2.0f);
        if (this.y instanceof y11) {
            ika ikaVar = this.f;
            ikaVar.getClass();
            Matrix matrix2 = new Matrix();
            ikaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            ku5 ku5Var = this.e;
            ku5Var.getClass();
            Matrix matrix3 = new Matrix();
            ku5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        nh9 nh9Var = this.d;
        a48Var.y = zve.c(zve.b(nh9Var.n, nh9Var.r), zve.a(matrix));
    }

    public void setBrush(z11 z11Var) {
        boolean z = this.y instanceof y11;
        ika ikaVar = this.f;
        if (z) {
            ikaVar.e();
        }
        this.y = z11Var;
        i();
        this.c.q(this.y);
        z11 z11Var2 = this.y;
        if (z11Var2 instanceof y11) {
            int n = ((y11) z11Var2).n();
            ArrayList arrayList = ikaVar.n;
            ArrayList arrayList2 = ikaVar.m;
            ph9 ph9Var = ikaVar.a;
            if (ph9Var != null && ph9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                ikaVar.h = new zja(y11.o(n));
                fua fuaVar = ph9Var.getPainting().g;
                zja zjaVar = ikaVar.h;
                float f = fuaVar.a;
                zjaVar.b = f / 2.0f;
                float f2 = fuaVar.b;
                zjaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                zjaVar.e = min;
                zjaVar.d = min;
                ikaVar.h.f = ph9Var.getCurrentWeight();
                ikaVar.h.g = ul.M(32.0f);
                ikaVar.h.l = pd8.e(uic.t0).k;
                if (ikaVar.h.a.n() == 4) {
                    zja zjaVar2 = ikaVar.h;
                    float f3 = fuaVar.a / 2.0f;
                    zjaVar2.d = f3;
                    zjaVar2.b = f3;
                    zjaVar2.i = f3 + 1.0f;
                    float f4 = fuaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    zjaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    zjaVar2.j = f7;
                    zjaVar2.e = f5 * 2.0f;
                    zjaVar2.k = Math.abs(f6 - f7);
                    eka ekaVar = new eka(ikaVar, (byte) 0);
                    arrayList2.add(ekaVar);
                    fka fkaVar = new fka(ikaVar, ekaVar, (byte) 0);
                    arrayList2.add(fkaVar);
                    arrayList.add(fkaVar);
                    fka fkaVar2 = new fka(ikaVar, ekaVar, (byte) 1);
                    arrayList2.add(fkaVar2);
                    arrayList.add(fkaVar2);
                }
                if (ikaVar.h.a.n() == 0) {
                    arrayList2.add(new eka(ikaVar, (byte) 1));
                }
                if (ikaVar.h.a.n() == 2) {
                    arrayList2.add(new eka(ikaVar, (byte) 2));
                }
                if (ikaVar.h.a.n() == 1 || ikaVar.h.a.n() == 3) {
                    arrayList2.add(new gka(ikaVar, ikaVar.h, false, false));
                    arrayList2.add(new gka(ikaVar, ikaVar.h, true, false));
                    arrayList2.add(new gka(ikaVar, ikaVar.h, false, true));
                    arrayList2.add(new gka(ikaVar, ikaVar.h, true, true));
                    arrayList2.add(new eka(ikaVar, (byte) 3, false));
                }
                if (ikaVar.h.a.n() == 3) {
                    zja zjaVar3 = ikaVar.h;
                    zjaVar3.i = (zjaVar3.d * 0.8f) + zjaVar3.b;
                    zjaVar3.j = (zjaVar3.e * 1.2f) + zjaVar3.c + zjaVar3.f;
                    eka ekaVar2 = new eka(ikaVar, (byte) 4);
                    arrayList2.add(ekaVar2);
                    ekaVar2.b = false;
                    arrayList.add(ekaVar2);
                }
                ikaVar.l = new eka(ikaVar, (byte) 5, false);
                if (ikaVar.h.a.n() != 4) {
                    ikaVar.l.c = false;
                }
                eka ekaVar3 = ikaVar.l;
                ekaVar3.b = false;
                arrayList.add(ekaVar3);
                arrayList2.add(ikaVar.l);
                ph9Var.getPainting().k(ikaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = f10.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof y11) {
            ika ikaVar = this.f;
            ph9 ph9Var = ikaVar.a;
            zja zjaVar = ikaVar.h;
            if (zjaVar != null && zjaVar.f != ph9Var.getCurrentWeight()) {
                ikaVar.h.f = ph9Var.getCurrentWeight();
                ph9Var.getPainting().k(ikaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof y11) {
            ika ikaVar = this.f;
            if (ikaVar.h != null) {
                ikaVar.a.getPainting().k(ikaVar.h);
            }
        }
    }

    public void setDelegate(oh9 oh9Var) {
        this.a = oh9Var;
    }

    public void setUndoStore(xgc xgcVar) {
        this.b = xgcVar;
    }

    public void g(z11 z11Var) {
    }

    public void setQueue(br3 br3Var) {
    }
}
