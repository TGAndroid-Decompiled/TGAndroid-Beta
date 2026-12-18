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
public class nq9 extends TextureView {
    public boolean H;
    public mq9 a;
    public zrc b;
    public final sc8 c;
    public lq9 d;
    public final i16 e;
    public final lua f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public v21 y;

    public nq9(Context context, sc8 sc8Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = sc8Var;
        sc8Var.f = this;
        setSurfaceTextureListener(new jq9(this, tn0Var));
        this.e = new i16(this);
        hq9 hq9Var = new hq9(this, (byte) 0);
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
        obj.b = hq9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(cm.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(cm.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(cm.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{cm.M(8.0f), cm.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, 1073741824);
        this.f = obj;
        sc8Var.a = new it8(this, (byte) 7);
    }

    public final void a() {
        hq9 hq9Var = new hq9(this, (byte) 2);
        i16 i16Var = this.e;
        i16Var.g = new jw8(i16Var.a.getPainting().g.a, 0.0d, 1.0d);
        i16Var.l = true;
        i16Var.a(new Object(), false, hq9Var);
    }

    public final void b() {
        nq9 nq9Var;
        lua luaVar = this.f;
        if (luaVar != null && (nq9Var = luaVar.a) != null && nq9Var.getPainting() != null && luaVar.h != null) {
            sc8 painting = nq9Var.getPainting();
            painting.f.f(new pc8(painting, (byte) 0));
            luaVar.m.clear();
            luaVar.n.clear();
            luaVar.h = null;
        }
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof u21) {
            this.f.e();
        }
        lq9 lq9Var = this.d;
        if (lq9Var != null && lq9Var.f) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                lq9Var.postRunnable(new ka7(lq9Var, z, z2, bitmapArr, countDownLatch));
                countDownLatch.await();
            } catch (Exception e) {
                pj4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        cua cuaVar;
        if (this.y instanceof u21) {
            lua luaVar = this.f;
            Paint paint = luaVar.c;
            ArrayList arrayList = luaVar.m;
            nq9 nq9Var = luaVar.a;
            if (nq9Var != null && nq9Var.getPainting() != null) {
                g4b g4bVar = nq9Var.getPainting().g;
                for (int i = 0; i < arrayList.size(); i++) {
                    kua kuaVar = (kua) arrayList.get(i);
                    if (kuaVar.c && !kuaVar.b) {
                        luaVar.b(canvas, g4bVar, kuaVar);
                    }
                }
                cua cuaVar2 = luaVar.h;
                if (cuaVar2 != null && cuaVar2.h != 0.0f) {
                    canvas.save();
                    canvas.rotate((float) (((-cuaVar.h) / 3.141592653589793d) * 180.0d), (luaVar.h.b / g4bVar.a) * canvas.getWidth(), (luaVar.h.c / g4bVar.b) * canvas.getHeight());
                }
                cua cuaVar3 = luaVar.h;
                if (cuaVar3 != null && cuaVar3.a.n() == 4) {
                    canvas2 = canvas;
                    canvas2.drawLine(canvas.getWidth() * (luaVar.h.b / g4bVar.a), canvas.getHeight() * (luaVar.h.c / g4bVar.b), canvas.getWidth() * (luaVar.h.i / g4bVar.a), canvas.getHeight() * (luaVar.h.j / g4bVar.b), paint);
                    canvas2.drawLine(canvas2.getWidth() * (luaVar.h.d / g4bVar.a), canvas2.getHeight() * (luaVar.h.e / g4bVar.b), canvas2.getWidth() * (luaVar.h.i / g4bVar.a), canvas2.getHeight() * (luaVar.h.j / g4bVar.b), paint);
                } else {
                    canvas2 = canvas;
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    kua kuaVar2 = (kua) arrayList.get(i2);
                    if (kuaVar2.c && kuaVar2.b) {
                        luaVar.b(canvas2, g4bVar, kuaVar2);
                    }
                }
                cua cuaVar4 = luaVar.h;
                if (cuaVar4 != null && cuaVar4.h != 0.0f) {
                    canvas2.restore();
                }
            }
        }
    }

    public final void e(android.view.MotionEvent r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nq9.e(android.view.MotionEvent):void");
    }

    public final void f(Runnable runnable) {
        lq9 lq9Var = this.d;
        if (lq9Var == null) {
            return;
        }
        lq9Var.postRunnable(new of9(this, runnable, (byte) 11));
    }

    public v21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public sc8 getPainting() {
        return this.c;
    }

    public zrc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new hq9(this, (byte) 1));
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
        sc8 sc8Var = this.c;
        if (sc8Var != null) {
            f = getWidth() / sc8Var.g.a;
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f2 = f;
        }
        g4b g4bVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f2, -f2);
        matrix.preTranslate((-g4bVar.a) / 2.0f, (-g4bVar.b) / 2.0f);
        if (this.y instanceof u21) {
            lua luaVar = this.f;
            luaVar.getClass();
            Matrix matrix2 = new Matrix();
            luaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            i16 i16Var = this.e;
            i16Var.getClass();
            Matrix matrix3 = new Matrix();
            i16Var.t = matrix3;
            matrix.invert(matrix3);
        }
        lq9 lq9Var = this.d;
        sc8Var.y = r9f.c(r9f.b(lq9Var.n, lq9Var.r), r9f.a(matrix));
    }

    public void setBrush(v21 v21Var) {
        boolean z = this.y instanceof u21;
        lua luaVar = this.f;
        if (z) {
            luaVar.e();
        }
        this.y = v21Var;
        i();
        this.c.q(this.y);
        v21 v21Var2 = this.y;
        if (v21Var2 instanceof u21) {
            int n = ((u21) v21Var2).n();
            ArrayList arrayList = luaVar.n;
            ArrayList arrayList2 = luaVar.m;
            nq9 nq9Var = luaVar.a;
            if (nq9Var != null && nq9Var.getPainting() != null) {
                arrayList2.clear();
                arrayList.clear();
                luaVar.h = new cua(u21.o(n));
                g4b g4bVar = nq9Var.getPainting().g;
                cua cuaVar = luaVar.h;
                float f = g4bVar.a;
                cuaVar.b = f / 2.0f;
                float f2 = g4bVar.b;
                cuaVar.c = f2 / 2.0f;
                float min = Math.min(f, f2) / 5.0f;
                cuaVar.e = min;
                cuaVar.d = min;
                luaVar.h.f = nq9Var.getCurrentWeight();
                luaVar.h.g = cm.M(32.0f);
                luaVar.h.l = jm8.e(ztc.w0).k;
                if (luaVar.h.a.n() == 4) {
                    cua cuaVar2 = luaVar.h;
                    float f3 = g4bVar.a / 2.0f;
                    cuaVar2.d = f3;
                    cuaVar2.b = f3;
                    cuaVar2.i = f3 + 1.0f;
                    float f4 = g4bVar.b;
                    float f5 = f4 / 3.0f;
                    float f6 = 1.0f * f5;
                    cuaVar2.c = f6;
                    float f7 = f4 / 2.0f;
                    cuaVar2.j = f7;
                    cuaVar2.e = f5 * 2.0f;
                    cuaVar2.k = Math.abs(f6 - f7);
                    hua huaVar = new hua(luaVar, (byte) 0);
                    arrayList2.add(huaVar);
                    iua iuaVar = new iua(luaVar, huaVar, (byte) 0);
                    arrayList2.add(iuaVar);
                    arrayList.add(iuaVar);
                    iua iuaVar2 = new iua(luaVar, huaVar, (byte) 1);
                    arrayList2.add(iuaVar2);
                    arrayList.add(iuaVar2);
                }
                if (luaVar.h.a.n() == 0) {
                    arrayList2.add(new hua(luaVar, (byte) 1));
                }
                if (luaVar.h.a.n() == 2) {
                    arrayList2.add(new hua(luaVar, (byte) 2));
                }
                if (luaVar.h.a.n() == 1 || luaVar.h.a.n() == 3) {
                    arrayList2.add(new jua(luaVar, luaVar.h, false, false));
                    arrayList2.add(new jua(luaVar, luaVar.h, true, false));
                    arrayList2.add(new jua(luaVar, luaVar.h, false, true));
                    arrayList2.add(new jua(luaVar, luaVar.h, true, true));
                    arrayList2.add(new hua(luaVar, (byte) 3, false));
                }
                if (luaVar.h.a.n() == 3) {
                    cua cuaVar3 = luaVar.h;
                    cuaVar3.i = (cuaVar3.d * 0.8f) + cuaVar3.b;
                    cuaVar3.j = (cuaVar3.e * 1.2f) + cuaVar3.c + cuaVar3.f;
                    hua huaVar2 = new hua(luaVar, (byte) 4);
                    arrayList2.add(huaVar2);
                    huaVar2.b = false;
                    arrayList.add(huaVar2);
                }
                luaVar.l = new hua(luaVar, (byte) 5, false);
                if (luaVar.h.a.n() != 4) {
                    luaVar.l.c = false;
                }
                hua huaVar3 = luaVar.l;
                huaVar3.b = false;
                arrayList.add(huaVar3);
                arrayList2.add(luaVar.l);
                nq9Var.getPainting().k(luaVar.h);
            }
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = y40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof u21) {
            lua luaVar = this.f;
            nq9 nq9Var = luaVar.a;
            cua cuaVar = luaVar.h;
            if (cuaVar != null && cuaVar.f != nq9Var.getCurrentWeight()) {
                luaVar.h.f = nq9Var.getCurrentWeight();
                nq9Var.getPainting().k(luaVar.h);
            }
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof u21) {
            lua luaVar = this.f;
            if (luaVar.h != null) {
                luaVar.a.getPainting().k(luaVar.h);
            }
        }
    }

    public void setDelegate(mq9 mq9Var) {
        this.a = mq9Var;
    }

    public void setUndoStore(zrc zrcVar) {
        this.b = zrcVar;
    }

    public void g(v21 v21Var) {
    }

    public void setQueue(ju3 ju3Var) {
    }
}
