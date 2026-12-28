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
public class ui9 extends TextureView {
    public boolean H;
    public ti9 a;
    public d4f b;
    public final i68 c;
    public si9 d;
    public final rw5 e;
    public final jla f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public n21 y;

    public ui9(Context context, i68 i68Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = i68Var;
        i68Var.f = this;
        setSurfaceTextureListener(new qi9(this, tn0Var));
        this.e = new rw5(this);
        oi9 oi9Var = new oi9(this, (byte) 0);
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
        obj.b = oi9Var;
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
        i68Var.a = new p77(this, (byte) 16);
    }

    public final void a() {
        oi9 oi9Var = new oi9(this, (byte) 2);
        rw5 rw5Var = this.e;
        rw5Var.g = new hp8(rw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        rw5Var.l = true;
        rw5Var.a(new Object(), false, oi9Var);
    }

    public final void b() {
        ui9 ui9Var;
        jla jlaVar = this.f;
        if (jlaVar != null && (ui9Var = jlaVar.a) != null && ui9Var.getPainting() != null && jlaVar.h != null) {
            i68 painting = ui9Var.getPainting();
            painting.f.f(new f68(painting, (byte) 0));
            jlaVar.m.clear();
            jlaVar.n.clear();
            jlaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof m21) {
            this.f.e();
        }
        si9 si9Var = this.d;
        if (si9Var != null && si9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                si9Var.postRunnable(new r47(si9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                tg4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        ala alaVar;
        if (this.y instanceof m21) {
            jla jlaVar = this.f;
            Paint paint = jlaVar.c;
            ArrayList arrayList = jlaVar.m;
            ui9 ui9Var = jlaVar.a;
            if (ui9Var != null && ui9Var.getPainting() != null) {
                uua uuaVar = ui9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    ila ilaVar = (ila) arrayList.get(i);
                    if (ilaVar.c && !ilaVar.b) {
                        jlaVar.b(canvas, uuaVar, ilaVar);
                    }
                }
                ala alaVar2 = jlaVar.h;
                if (alaVar2 != null && alaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-alaVar.h) / 3.141592653589793d) * 180.0d), (jlaVar.h.b / uuaVar.a) * canvas.getWidth(), (jlaVar.h.c / uuaVar.b) * canvas.getHeight());
                }
                ala alaVar3 = jlaVar.h;
                if (alaVar3 != null && alaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (jlaVar.h.b / uuaVar.a), canvas.getHeight() * (jlaVar.h.c / uuaVar.b), canvas.getWidth() * (jlaVar.h.i / uuaVar.a), canvas.getHeight() * (jlaVar.h.j / uuaVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (jlaVar.h.d / uuaVar.a), canvas2.getHeight() * (jlaVar.h.e / uuaVar.b), canvas2.getWidth() * (jlaVar.h.i / uuaVar.a), canvas2.getHeight() * (jlaVar.h.j / uuaVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ila ilaVar2 = (ila) arrayList.get(i2);
                    if (ilaVar2.c && ilaVar2.b) {
                        jlaVar.b(canvas2, uuaVar, ilaVar2);
                    }
                }
                ala alaVar4 = jlaVar.h;
                if (alaVar4 != null && alaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        si9 si9Var = this.d;
        if (si9Var == null) {
            return;
        }
        si9Var.postRunnable(new e89(this, runnable, (byte) 12));
    }

    public n21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public i68 getPainting() {
        return this.c;
    }

    public d4f getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new oi9(this, (byte) 1));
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
        i68 i68Var = this.c;
        if (i68Var != null) {
            f = getWidth() / i68Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        uua uuaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-uuaVar.a) / 2.0f, (-uuaVar.b) / 2.0f);
        if (this.y instanceof m21) {
            jla jlaVar = this.f;
            jlaVar.getClass();
            Matrix matrix2 = new Matrix();
            jlaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            rw5 rw5Var = this.e;
            rw5Var.getClass();
            Matrix matrix3 = new Matrix();
            rw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        si9 si9Var = this.d;
        i68Var.y = fmh.c(fmh.b(si9Var.n, si9Var.r), fmh.a(matrix));
    }

    public void setBrush(n21 n21Var) {
        boolean z = this.y instanceof m21;
        jla jlaVar = this.f;
        if (z) {
            jlaVar.e();
        }
        this.y = n21Var;
        i();
        this.c.q(this.y);
        n21 n21Var2 = this.y;
        if (n21Var2 instanceof m21) {
            int n = ((m21) n21Var2).n();
            ArrayList arrayList = jlaVar.n;
            ArrayList arrayList2 = jlaVar.m;
            ui9 ui9Var = jlaVar.a;
            if (ui9Var != null && ui9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                jlaVar.h = new ala(m21.o(n));
                uua uuaVar = ui9Var.getPainting().g;
                ala alaVar = jlaVar.h;
                float f = uuaVar.a;
                alaVar.b = f / 2.0f;
                float f2 = uuaVar.b;
                alaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                alaVar.e = min;
                alaVar.d = min;
                jlaVar.h.f = ui9Var.getCurrentWeight();
                jlaVar.h.g = nm.M(32.0f);
                jlaVar.h.l = nf8.e(b6f.w0).k;
                if (jlaVar.h.a.n() == 4) {
                    ala alaVar2 = jlaVar.h;
                    float f3 = uuaVar.a / 2.0f;
                    alaVar2.d = f3;
                    alaVar2.b = f3;
                    alaVar2.i = f3 + 1.0f;
                    float f4 = uuaVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    alaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    alaVar2.j = f7;
                    alaVar2.e = f5 * 2.0f;
                    alaVar2.k = Math.abs(f6 - f7);
                    fla flaVar = new fla(jlaVar, (byte) 0);
                    arrayList2.add(flaVar);
                    gla glaVar = new gla(jlaVar, flaVar, (byte) 0);
                    arrayList2.add(glaVar);
                    arrayList.add(glaVar);
                    gla glaVar2 = new gla(jlaVar, flaVar, (byte) 1);
                    arrayList2.add(glaVar2);
                    arrayList.add(glaVar2);
                }
                if (jlaVar.h.a.n() == 0) {
                    arrayList2.add(new fla(jlaVar, (byte) 1));
                }
                if (jlaVar.h.a.n() == 2) {
                    arrayList2.add(new fla(jlaVar, (byte) 2));
                }
                if (jlaVar.h.a.n() == 1 || jlaVar.h.a.n() == 3) {
                    arrayList2.add(new hla(jlaVar, jlaVar.h, false, false));
                    arrayList2.add(new hla(jlaVar, jlaVar.h, true, false));
                    arrayList2.add(new hla(jlaVar, jlaVar.h, false, true));
                    arrayList2.add(new hla(jlaVar, jlaVar.h, true, true));
                    arrayList2.add(new fla(jlaVar, (byte) 3, false));
                }
                if (jlaVar.h.a.n() == 3) {
                    ala alaVar3 = jlaVar.h;
                    alaVar3.i = (alaVar3.d * 0.8f) + alaVar3.b;
                    alaVar3.j = (alaVar3.e * 1.2f) + alaVar3.c + alaVar3.f;
                    fla flaVar2 = new fla(jlaVar, (byte) 4);
                    arrayList2.add(flaVar2);
                    flaVar2.b = false;
                    arrayList.add(flaVar2);
                }
                jlaVar.l = new fla(jlaVar, (byte) 5, false);
                if (jlaVar.h.a.n() != 4) {
                    jlaVar.l.c = false;
                }
                fla flaVar3 = jlaVar.l;
                flaVar3.b = false;
                arrayList.add(flaVar3);
                arrayList2.add(jlaVar.l);
                ui9Var.getPainting().k(jlaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = h50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof m21) {
            jla jlaVar = this.f;
            ui9 ui9Var = jlaVar.a;
            ala alaVar = jlaVar.h;
            if (alaVar != null && alaVar.f != ui9Var.getCurrentWeight()) {
                jlaVar.h.f = ui9Var.getCurrentWeight();
                ui9Var.getPainting().k(jlaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof m21) {
            jla jlaVar = this.f;
            if (jlaVar.h != null) {
                jlaVar.a.getPainting().k(jlaVar.h);
            }
        }
    }

    public void setDelegate(ti9 ti9Var) {
        this.a = ti9Var;
    }

    public void setUndoStore(d4f d4fVar) {
        this.b = d4fVar;
    }

    public void g(n21 n21Var) {
    }

    public void setQueue(js3 js3Var) {
    }
}
