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
public class hd9 extends TextureView {
    public boolean E;
    public gd9 a;
    public dcc b;
    public final wz7 c;
    public fd9 d;
    public final wr5 e;
    public final vfa f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public v11 y;

    public hd9(Context context, wz7 wz7Var, Bitmap bitmap, Bitmap bitmap2, tm0 tm0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = wz7Var;
        wz7Var.f = this;
        setSurfaceTextureListener(new dd9(this, tm0Var));
        this.e = new wr5(this);
        bd9 bd9Var = new bd9(this, (byte) 0);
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
        obj.b = bd9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(hm.L(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(hm.L(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(hm.L(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{hm.L(8.0f), hm.L(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        wz7Var.a = new dr8(this, (byte) 6);
    }

    public final void a() {
        bd9 bd9Var = new bd9(this, (byte) 2);
        wr5 wr5Var = this.e;
        wr5Var.g = new hj8(wr5Var.a.getPainting().g.a, 0.0d, 1.0d);
        wr5Var.l = true;
        wr5Var.a(new Object(), false, bd9Var);
    }

    public final void b() {
        hd9 hd9Var;
        vfa vfaVar = this.f;
        if (vfaVar != null && (hd9Var = vfaVar.a) != null && hd9Var.getPainting() != null && vfaVar.h != null) {
            wz7 painting = hd9Var.getPainting();
            painting.f.f(new tz7(painting, (byte) 0));
            vfaVar.m.clear();
            vfaVar.n.clear();
            vfaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof u11) {
            this.f.e();
        }
        fd9 fd9Var = this.d;
        if (fd9Var != null && fd9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                fd9Var.postRunnable(new j07(fd9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                fd4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        mfa mfaVar;
        if (this.y instanceof u11) {
            vfa vfaVar = this.f;
            Paint paint = vfaVar.c;
            ArrayList arrayList = vfaVar.m;
            hd9 hd9Var = vfaVar.a;
            if (hd9Var != null && hd9Var.getPainting() != null) {
                kpa kpaVar = hd9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    ufa ufaVar = (ufa) arrayList.get(i);
                    if (ufaVar.c && !ufaVar.b) {
                        vfaVar.b(canvas, kpaVar, ufaVar);
                    }
                }
                mfa mfaVar2 = vfaVar.h;
                if (mfaVar2 != null && mfaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-mfaVar.h) / 3.141592653589793d) * 180.0d), (vfaVar.h.b / kpaVar.a) * canvas.getWidth(), (vfaVar.h.c / kpaVar.b) * canvas.getHeight());
                }
                mfa mfaVar3 = vfaVar.h;
                if (mfaVar3 != null && mfaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (vfaVar.h.b / kpaVar.a), canvas.getHeight() * (vfaVar.h.c / kpaVar.b), canvas.getWidth() * (vfaVar.h.i / kpaVar.a), canvas.getHeight() * (vfaVar.h.j / kpaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (vfaVar.h.d / kpaVar.a), canvas2.getHeight() * (vfaVar.h.e / kpaVar.b), canvas2.getWidth() * (vfaVar.h.i / kpaVar.a), canvas2.getHeight() * (vfaVar.h.j / kpaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ufa ufaVar2 = (ufa) arrayList.get(i2);
                    if (ufaVar2.c && ufaVar2.b) {
                        vfaVar.b(canvas2, kpaVar, ufaVar2);
                    }
                }
                mfa mfaVar4 = vfaVar.h;
                if (mfaVar4 != null && mfaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        fd9 fd9Var = this.d;
        if (fd9Var == null) {
            return;
        }
        fd9Var.postRunnable(new d29(this, runnable, (byte) 10));
    }

    public v11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public wz7 getPainting() {
        return this.c;
    }

    public dcc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new bd9(this, (byte) 1));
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
        wz7 wz7Var = this.c;
        if (wz7Var != null) {
            f = getWidth() / wz7Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        kpa kpaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-kpaVar.a) / 2.0f, (-kpaVar.b) / 2.0f);
        if (this.y instanceof u11) {
            vfa vfaVar = this.f;
            vfaVar.getClass();
            Matrix matrix2 = new Matrix();
            vfaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            wr5 wr5Var = this.e;
            wr5Var.getClass();
            Matrix matrix3 = new Matrix();
            wr5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        fd9 fd9Var = this.d;
        wz7Var.y = tqe.c(tqe.b(fd9Var.n, fd9Var.r), tqe.a(matrix));
    }

    public void setBrush(v11 v11Var) {
        boolean z = this.y instanceof u11;
        vfa vfaVar = this.f;
        if (z) {
            vfaVar.e();
        }
        this.y = v11Var;
        i();
        this.c.q(this.y);
        v11 v11Var2 = this.y;
        if (v11Var2 instanceof u11) {
            int n = ((u11) v11Var2).n();
            ArrayList arrayList = vfaVar.n;
            ArrayList arrayList2 = vfaVar.m;
            hd9 hd9Var = vfaVar.a;
            if (hd9Var != null && hd9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                vfaVar.h = new mfa(u11.o(n));
                kpa kpaVar = hd9Var.getPainting().g;
                mfa mfaVar = vfaVar.h;
                float f = kpaVar.a;
                mfaVar.b = f / 2.0f;
                float f2 = kpaVar.b;
                mfaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                mfaVar.e = min;
                mfaVar.d = min;
                vfaVar.h.f = hd9Var.getCurrentWeight();
                vfaVar.h.g = hm.L(32.0f);
                vfaVar.h.l = j98.e(aec.t0).k;
                if (vfaVar.h.a.n() == 4) {
                    mfa mfaVar2 = vfaVar.h;
                    float f3 = kpaVar.a / 2.0f;
                    mfaVar2.d = f3;
                    mfaVar2.b = f3;
                    mfaVar2.i = f3 + 1.0f;
                    float f4 = kpaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    mfaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    mfaVar2.j = f7;
                    mfaVar2.e = f5 * 2.0f;
                    mfaVar2.k = Math.abs(f6 - f7);
                    rfa rfaVar = new rfa(vfaVar, (byte) 0);
                    arrayList2.add(rfaVar);
                    sfa sfaVar = new sfa(vfaVar, rfaVar, (byte) 0);
                    arrayList2.add(sfaVar);
                    arrayList.add(sfaVar);
                    sfa sfaVar2 = new sfa(vfaVar, rfaVar, (byte) 1);
                    arrayList2.add(sfaVar2);
                    arrayList.add(sfaVar2);
                }
                if (vfaVar.h.a.n() == 0) {
                    arrayList2.add(new rfa(vfaVar, (byte) 1));
                }
                if (vfaVar.h.a.n() == 2) {
                    arrayList2.add(new rfa(vfaVar, (byte) 2));
                }
                if (vfaVar.h.a.n() == 1 || vfaVar.h.a.n() == 3) {
                    arrayList2.add(new tfa(vfaVar, vfaVar.h, false, false));
                    arrayList2.add(new tfa(vfaVar, vfaVar.h, true, false));
                    arrayList2.add(new tfa(vfaVar, vfaVar.h, false, true));
                    arrayList2.add(new tfa(vfaVar, vfaVar.h, true, true));
                    arrayList2.add(new rfa(vfaVar, (byte) 3, false));
                }
                if (vfaVar.h.a.n() == 3) {
                    mfa mfaVar3 = vfaVar.h;
                    mfaVar3.i = (mfaVar3.d * 0.8f) + mfaVar3.b;
                    mfaVar3.j = (mfaVar3.e * 1.2f) + mfaVar3.c + mfaVar3.f;
                    rfa rfaVar2 = new rfa(vfaVar, (byte) 4);
                    arrayList2.add(rfaVar2);
                    rfaVar2.b = false;
                    arrayList.add(rfaVar2);
                }
                vfaVar.l = new rfa(vfaVar, (byte) 5, false);
                if (vfaVar.h.a.n() != 4) {
                    vfaVar.l.c = false;
                }
                rfa rfaVar3 = vfaVar.l;
                rfaVar3.b = false;
                arrayList.add(rfaVar3);
                arrayList2.add(vfaVar.l);
                hd9Var.getPainting().k(vfaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = b10.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof u11) {
            vfa vfaVar = this.f;
            hd9 hd9Var = vfaVar.a;
            mfa mfaVar = vfaVar.h;
            if (mfaVar != null && mfaVar.f != hd9Var.getCurrentWeight()) {
                vfaVar.h.f = hd9Var.getCurrentWeight();
                hd9Var.getPainting().k(vfaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof u11) {
            vfa vfaVar = this.f;
            if (vfaVar.h != null) {
                vfaVar.a.getPainting().k(vfaVar.h);
            }
        }
    }

    public void setDelegate(gd9 gd9Var) {
        this.a = gd9Var;
    }

    public void setUndoStore(dcc dccVar) {
        this.b = dccVar;
    }

    public void g(v11 v11Var) {
    }

    public void setQueue(bq3 bq3Var) {
    }
}
