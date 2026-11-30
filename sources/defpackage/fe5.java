package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class fe5 {
    public int A;
    public int B;
    public boolean C;
    public final ec2 a;
    public de5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final lm j;
    public zb6 k;
    public final yra l;
    public int m;
    public final w41 n;
    public ee5 o;
    public boolean p;
    public enb q;
    public enb r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public fe5(ec2 ec2Var) {
        this.a = ec2Var;
        this.l = yra.e(ec2Var);
        this.j = new lm(ec2Var, 0L, 350L, t43.h);
        this.n = new w41(ec2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((ee5) obj).f.R0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        ec2 ec2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        y57 y57Var;
        float f6;
        long[] jArr;
        p9a p9aVar;
        boolean z;
        int a;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z2 = this.i;
            lm lmVar = this.j;
            float d = lmVar.d(z2);
            float d2 = lmVar.d(this.i);
            ec2 ec2Var2 = this.a;
            y57 messageObject = ec2Var2.getMessageObject();
            this.u.rewind();
            float f7 = Float.MAX_VALUE;
            float f8 = Float.MIN_VALUE;
            float f9 = Float.MIN_VALUE;
            int i = 0;
            float f10 = Float.MAX_VALUE;
            while (true) {
                arrayList = this.c;
                if (i >= arrayList.size()) {
                    break;
                }
                ee5 ee5Var = (ee5) arrayList.get(i);
                ImageReceiver imageReceiver = ee5Var.f;
                RadialProgress2 radialProgress2 = ee5Var.I;
                int i2 = this.d;
                int i3 = ee5Var.a;
                int i4 = this.e;
                int i5 = ee5Var.b;
                float f11 = d;
                float f12 = d2;
                imageReceiver.i0(i2 + i3, i4 + i5, ee5Var.c - i3, ee5Var.d - i5);
                imageReceiver.h(canvas2, null);
                if (imageReceiver.m() != null) {
                    imageReceiver.m().getClass();
                    if (!ee5Var.E && ee5Var.M != (max = Math.max(0, ee5Var.L))) {
                        ee5Var.M = max;
                        ee5Var.N = new enb(gl.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f12 > 0.0f) {
                    float min = Math.min(this.d + ee5Var.a, f7);
                    float min2 = Math.min(this.e + ee5Var.b, f10);
                    f8 = Math.max(this.d + ee5Var.c, f8);
                    f9 = Math.max(this.e + ee5Var.d, f9);
                    RectF rectF2 = gl.P;
                    int i6 = this.d;
                    int i7 = this.e;
                    rectF2.set(ee5Var.a + i6, ee5Var.b + i7, i6 + ee5Var.c, i7 + ee5Var.d);
                    this.u.addRoundRect(rectF2, ee5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.g(pqb.cf, pqb.df, pqb.ef, pqb.ff);
                RectF rectF3 = radialProgress2.a;
                float f13 = imageReceiver.L0;
                float f14 = imageReceiver.N0 / 2.0f;
                float f15 = radialProgress2.x;
                float f16 = f7;
                float f17 = f10;
                float f18 = imageReceiver.M0;
                float f19 = imageReceiver.O0 / 2.0f;
                rectF3.set((f14 - f15) + f13, (f19 - f15) + f18, f14 + f15 + f13, f19 + f15 + f18);
                boolean n4 = messageObject.n4();
                int i8 = messageObject.K1;
                if (n4) {
                    eaa B = eaa.B(i8);
                    long[] t = ho5.z().t(ee5Var.H);
                    int e1 = messageObject.e1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        p9a p9aVar2 = null;
                        while (true) {
                            if (it.hasNext()) {
                                ArrayList arrayList2 = (ArrayList) it.next();
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    y57Var = messageObject;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < size) {
                                            Object obj = arrayList2.get(i9);
                                            int i10 = i9 + 1;
                                            p9a p9aVar3 = (p9a) obj;
                                            jArr = t;
                                            ArrayList arrayList3 = p9aVar3.z;
                                            if (arrayList3 == null) {
                                                t = jArr;
                                                i9 = i10;
                                            } else {
                                                int size2 = arrayList3.size();
                                                f6 = f8;
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= size2) {
                                                        break;
                                                    }
                                                    Object obj2 = arrayList3.get(i11);
                                                    i11++;
                                                    int i12 = size2;
                                                    TLRPC.Message message = (TLRPC.Message) obj2;
                                                    if (message != null && message.id == e1) {
                                                        p9aVar2 = p9aVar3;
                                                        break;
                                                    }
                                                    size2 = i12;
                                                }
                                                if (p9aVar2 != null) {
                                                    break;
                                                }
                                                t = jArr;
                                                i9 = i10;
                                                f8 = f6;
                                            }
                                        } else {
                                            jArr = t;
                                            f6 = f8;
                                            break;
                                        }
                                    }
                                    if (p9aVar2 != null) {
                                        break;
                                    }
                                    t = jArr;
                                    messageObject = y57Var;
                                    f8 = f6;
                                }
                            } else {
                                y57Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                        }
                        p9aVar = p9aVar2;
                    } else {
                        y57Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        p9aVar = null;
                    }
                    if (p9aVar != null && i >= 0 && i < p9aVar.z.size()) {
                        e1 = ((TLRPC.Message) p9aVar.z.get(i)).id;
                    }
                    if (B.c.indexOfKey(e1) < 0 && B.d.indexOfKey(e1) < 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (jArr == null && z) {
                        radialProgress2.o(true, 1.0f);
                        if (ee5Var.y) {
                            a = 6;
                        } else {
                            a = ee5Var.a();
                        }
                        ee5Var.b(a);
                    }
                } else {
                    y57Var = messageObject;
                    f6 = f8;
                    if (tc4.H(i8).T(ee5Var.x)) {
                        ee5Var.b(3);
                    } else {
                        ee5Var.b(ee5Var.a());
                    }
                }
                canvas2.saveLayerAlpha(rectF3, (int) ((1.0f - f12) * 255.0f), 31);
                radialProgress2.draw(canvas2);
                canvas2.restore();
                i++;
                f10 = f17;
                d2 = f12;
                d = f11;
                f7 = f16;
                messageObject = y57Var;
                f8 = f6;
            }
            float f20 = d;
            float f21 = d2;
            if (f21 > 0.0f) {
                canvas2.save();
                canvas2.clipPath(this.u);
                canvas2.translate(f7, f10);
                int i13 = (int) (f8 - f7);
                int i14 = (int) (f9 - f10);
                canvas2.saveLayerAlpha(0.0f, 0.0f, i13, i14, (int) (f21 * 255.0f), 31);
                this.l.c(canvas, ec2Var2, i13, i14, 1.0f, ec2Var2.Uc);
                canvas2 = canvas;
                ec2Var = ec2Var2;
                canvas2.restore();
                canvas2.restore();
                ec2Var.invalidate();
            } else {
                ec2Var = ec2Var2;
            }
            int i15 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i15 >= size3) {
                    break;
                }
                ee5 ee5Var2 = (ee5) arrayList.get(i15);
                if (ee5Var2.N != null) {
                    float M = gl.M(11.4f) + ee5Var2.N.c;
                    float M2 = gl.M(17.0f);
                    float M3 = gl.M(5.0f);
                    float f22 = this.d + ee5Var2.a + M3;
                    float f23 = this.e + ee5Var2.b + M3;
                    rectF.set(f22, f23, M + f22, f23 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (gl.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f24 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f24, f24, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f21;
                        d(canvas2, f5);
                        canvas2.drawColor(pqb.p1(1.0f, 1073741824));
                        ee5Var2.N.c(this.d + ee5Var2.a + M3 + gl.M(5.66f), f24 + this.e + ee5Var2.b + M3, 1.0f, -1, canvas2);
                        canvas2.restore();
                        i15++;
                        f21 = f5;
                    }
                }
                f5 = f21;
                i15++;
                f21 = f5;
            }
            if (this.q != null && f20 > 0.0f) {
                float a2 = this.n.a(0.05f);
                float M4 = gl.M(28.0f) + this.q.c;
                float M5 = gl.M(32.0f);
                float f25 = this.d;
                float f26 = this.g;
                float z3 = dp1.z(f26, M4, 2.0f, f25);
                f = 5.66f;
                float f27 = this.e;
                f2 = 11.32f;
                float f28 = this.h;
                f3 = 5.0f;
                rectF.set(z3, dp1.z(f28, M5, 2.0f, f27), me4.e(f26, M4, 2.0f, f25), me4.e(f28, M5, 2.0f, f27));
                this.t.rewind();
                float f29 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a2, a2, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f20;
                d(canvas2, f4);
                canvas2.drawColor(pqb.p1(f4, 1342177280));
                this.q.c(gl.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (ec2Var.getDelegate() != null && ec2Var.getDelegate().k1(ec2Var, 5)) {
                    zb6 zb6Var = this.k;
                    if (zb6Var == null) {
                        zb6 zb6Var2 = new zb6();
                        this.k = zb6Var2;
                        zb6Var2.setCallback(ec2Var);
                        this.k.g(pqb.p1(0.1f, -1), pqb.p1(0.3f, -1), pqb.p1(0.35f, -1), pqb.p1(0.8f, -1));
                        zb6 zb6Var3 = this.k;
                        zb6Var3.D = true;
                        zb6Var3.x.setStrokeWidth(gl.O(1.25f));
                    } else if (zb6Var.c() || this.k.d()) {
                        zb6 zb6Var4 = this.k;
                        zb6Var4.b = -1L;
                        zb6Var4.c = -1L;
                    }
                } else {
                    zb6 zb6Var5 = this.k;
                    if (zb6Var5 != null && !zb6Var5.d() && !this.k.c()) {
                        this.k.a();
                    }
                }
                zb6 zb6Var6 = this.k;
                if (zb6Var6 != null) {
                    zb6Var6.e(rectF);
                    this.k.j(f29);
                    this.k.setAlpha((int) (f4 * 255.0f));
                    this.k.draw(canvas2);
                }
                canvas2.restore();
            } else {
                f = 5.66f;
                f2 = 11.32f;
                f3 = 5.0f;
                f4 = f20;
            }
            if (this.r != null && f4 < 1.0f && a()) {
                float timeAlpha = ec2Var.getTimeAlpha() * (1.0f - f4);
                float M6 = gl.M(f2) + this.r.c;
                float M7 = gl.M(17.0f);
                float M8 = gl.M(f3);
                float f30 = this.d + this.g;
                float f31 = this.e + M8;
                rectF.set((f30 - M6) - M8, f31, f30 - M8, f31 + M7);
                this.t.rewind();
                float f32 = M7 / 2.0f;
                this.t.addRoundRect(rectF, f32, f32, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.t);
                canvas2.drawColor(pqb.p1(timeAlpha, 1073741824));
                this.r.c(gl.M(f) + (((this.d + this.g) - M6) - M8), f32 + this.e + M8, timeAlpha, -1, canvas2);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f) {
        canvas.save();
        this.t.rewind();
        this.t.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t);
        canvas.drawColor(1073741824);
        canvas.restore();
    }

    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        ArrayList arrayList;
        int i2;
        int i3;
        if (this.b != null) {
            ec2 ec2Var = this.a;
            if (ec2Var.getMessageObject() != null) {
                i = ec2Var.getMessageObject().e1();
            } else {
                i = 0;
            }
            int i4 = this.g;
            int i5 = this.h;
            float f3 = 100.0f;
            if (i4 > i5) {
                f2 = 100.0f;
            } else {
                f2 = (i4 / i5) * 100.0f;
            }
            int max = (int) Math.max(1.0f, f2);
            int i6 = this.h;
            int i7 = this.g;
            if (i6 <= i7) {
                f3 = 100.0f * (i6 / i7);
            }
            int max2 = (int) Math.max(1.0f, f3);
            int i8 = 0;
            int i9 = 0;
            while (true) {
                arrayList = this.c;
                if (i8 >= arrayList.size()) {
                    break;
                }
                ee5 ee5Var = (ee5) arrayList.get(i8);
                if (ee5Var.f.D() && ee5Var.f.n() != null) {
                    i9 |= 1 << i8;
                }
                i8++;
            }
            Bitmap bitmap = this.w;
            if (bitmap == null || this.z != i || this.y != i9 || this.A != max || this.B != max2) {
                this.y = i9;
                this.z = i;
                this.A = max;
                this.B = max2;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.w = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(this.w);
                float f4 = max / this.g;
                canvas2.scale(f4, f4);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    ee5 ee5Var2 = (ee5) arrayList.get(i10);
                    ee5Var2.f.i0(ee5Var2.a, ee5Var2.b, ee5Var2.c - i2, ee5Var2.d - i3);
                    ee5Var2.f.h(canvas2, null);
                }
                Utilities.stackBlurBitmap(this.w, 12);
                if (this.x == null) {
                    this.x = new Paint(3);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.5f);
                    this.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            if (this.w != null) {
                canvas.save();
                canvas.translate(this.d, this.e);
                canvas.scale(this.g / this.w.getWidth(), this.g / this.w.getWidth());
                this.x.setAlpha((int) (f * 255.0f));
                canvas.drawBitmap(this.w, 0.0f, 0.0f, this.x);
                canvas.restore();
            }
        }
    }

    public final ee5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                if (((ee5) arrayList.get(i)).f.H(f, f2)) {
                    return (ee5) arrayList.get(i);
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void f() {
        if (this.C) {
            this.C = false;
            yra yraVar = this.l;
            if (yraVar != null) {
                yraVar.a(this.a);
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.c;
                if (i < arrayList.size()) {
                    ee5 ee5Var = (ee5) arrayList.get(i);
                    if (ee5Var.O) {
                        ee5Var.O = false;
                        ee5Var.f.K();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean g(MotionEvent motionEvent) {
        boolean z;
        ee5 ee5Var;
        ec2 ec2Var;
        boolean z2;
        boolean z3;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            ee5 e = e(x, y);
            this.o = e;
            if (e != null) {
                RadialProgress2 radialProgress2 = e.I;
                if (radialProgress2.i.q != 4 && radialProgress2.a.contains(x, y)) {
                    z3 = true;
                    this.p = z3;
                }
            }
            z3 = false;
            this.p = z3;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ee5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.I;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    ee5Var = this.o;
                    if (ee5Var != null && ee5Var == e2) {
                        ec2Var = this.a;
                        if (ec2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            y57 messageObject = ec2Var.getMessageObject();
                            if (!this.p && z && e2.I.i.q == 3 && messageObject != null) {
                                if (messageObject.n4()) {
                                    eaa.B(messageObject.K1).f(messageObject);
                                }
                            } else {
                                yb2 delegate = ec2Var.getDelegate();
                                ee5 ee5Var2 = this.o;
                                ImageReceiver imageReceiver = ee5Var2.f;
                                TLRPC.MessageExtendedMedia messageExtendedMedia = ee5Var2.G;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.U(ec2Var, messageExtendedMedia);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            ee5Var = this.o;
            if (ee5Var != null) {
                ec2Var = this.a;
                if (ec2Var.getDelegate() != null) {
                    y57 messageObject2 = ec2Var.getMessageObject();
                    if (!this.p) {
                    }
                    yb2 delegate2 = ec2Var.getDelegate();
                    ee5 ee5Var22 = this.o;
                    ImageReceiver imageReceiver2 = ee5Var22.f;
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = ee5Var22.G;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.U(ec2Var, messageExtendedMedia2);
                }
            }
            this.p = false;
            this.o = null;
        }
        if (this.o != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.n.c(z2);
        if (this.o == null) {
            return false;
        }
        return true;
    }

    public final void h(defpackage.y57 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe5.h(y57):void");
    }

    public final void i(y57 y57Var) {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        int i3;
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z5;
        ec2 ec2Var = this.a;
        boolean z6 = false;
        if (ec2Var.hb <= 0 && (!ec2Var.w1 || TextUtils.isEmpty(y57Var.z))) {
            z = false;
        } else {
            z = true;
        }
        if ((ec2Var.w1 || TextUtils.isEmpty(y57Var.z)) && ec2Var.O.p && !ec2Var.x7) {
            z2 = false;
        } else {
            z2 = true;
        }
        int i9 = this.m;
        float f2 = 1000.0f;
        if (i9 > 0) {
            f = 1000.0f / this.b.d;
            this.f = i9;
        } else {
            if (gl.P1()) {
                this.f = gl.Q0() - gl.M(122.0f);
            } else {
                int min = Math.min(ec2Var.getParentWidth(), gl.q.y);
                if (ec2Var.W(y57Var)) {
                    i = 10;
                } else {
                    i = 0;
                }
                this.f = min - gl.M(i + 64);
            }
            if (ec2Var.b3()) {
                this.f -= gl.M(52.0f);
            }
            f = 1.0f;
        }
        de5 de5Var = this.b;
        this.g = (int) ((de5Var.d / 1000.0f) * f * this.f);
        this.h = (int) (de5Var.g * de5Var.i);
        this.i = false;
        int M = gl.M(1.0f);
        int M2 = gl.M(4.0f);
        char c = 2;
        if (kha.U0 > 2) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        int M3 = gl.M(i2 - i3);
        int min2 = Math.min(gl.M(3.0f), M3);
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            q57 q57Var = null;
            if (i10 >= arrayList.size()) {
                break;
            }
            ee5 ee5Var = (ee5) arrayList.get(i10);
            de5 de5Var2 = this.b;
            char c2 = c;
            TLRPC.MessageExtendedMedia messageExtendedMedia = ee5Var.G;
            boolean z7 = z6;
            ImageReceiver imageReceiver = ee5Var.f;
            if (messageExtendedMedia == null) {
                de5Var2.getClass();
            } else {
                q57Var = (q57) de5Var2.c.get(messageExtendedMedia);
            }
            if (q57Var == null) {
                z3 = z;
                z4 = z2;
                i4 = M;
            } else {
                float f4 = this.f;
                int i11 = (int) ((q57Var.o / f3) * f * f4);
                z3 = z;
                float f5 = q57Var.n;
                float f6 = this.b.i;
                int i12 = (int) (f5 * f6);
                int i13 = (int) (q57Var.f * f6);
                int i14 = (int) ((q57Var.e / f3) * f * f4);
                int i15 = q57Var.l;
                if ((i15 & 1) == 0) {
                    i11 += M;
                    i14 -= M;
                }
                if ((i15 & 4) == 0) {
                    i12 += M;
                    i13 -= M;
                }
                int i16 = i12;
                int i17 = i13;
                if ((i15 & 2) == 0) {
                    i14 -= M;
                }
                int i18 = i14;
                if ((i15 & 8) == 0) {
                    i17 -= M;
                }
                z4 = z2;
                int i19 = i17;
                ee5Var.a = i11;
                ee5Var.b = i16;
                i4 = M;
                ee5Var.c = i11 + i18;
                ee5Var.d = i16 + i19;
                imageReceiver.i0(i11, i16, i18, i19);
                int i20 = q57Var.l;
                int i21 = i20 & 4;
                if (i21 != 0 && (i20 & 1) != 0 && !z3) {
                    i5 = M3;
                } else {
                    i5 = M2;
                }
                if (i21 != 0 && (i20 & 2) != 0 && !z3) {
                    i6 = M3;
                } else {
                    i6 = M2;
                }
                int i22 = i20 & 8;
                if (i22 != 0 && (i20 & 1) != 0 && !z4) {
                    i7 = M3;
                } else {
                    i7 = M2;
                }
                if (i22 != 0 && (i20 & 2) != 0 && !z4) {
                    i8 = M3;
                } else {
                    i8 = M2;
                }
                if (!z4) {
                    if (y57Var.O3()) {
                        i8 = M2;
                    } else {
                        i7 = M2;
                    }
                }
                if (!z3 && ec2Var.F) {
                    if (y57Var.O3()) {
                        i6 = min2;
                    } else {
                        i5 = min2;
                    }
                }
                imageReceiver.r0(i5, i6, i8, i7);
                float[] fArr = ee5Var.s;
                float f7 = i5;
                fArr[1] = f7;
                fArr[z7 ? 1 : 0] = f7;
                float f8 = i6;
                fArr[3] = f8;
                fArr[c2] = f8;
                float f9 = i8;
                fArr[5] = f9;
                fArr[4] = f9;
                float f10 = i7;
                fArr[7] = f10;
                fArr[6] = f10;
                if (y57Var != null && y57Var.n4()) {
                    ee5Var.b(3);
                }
                if (!this.i && !ee5Var.h) {
                    z5 = z7 ? 1 : 0;
                } else {
                    z5 = true;
                }
                this.i = z5;
            }
            i10++;
            f2 = f3;
            c = c2;
            z6 = z7 ? 1 : 0;
            z = z3;
            M = i4;
            z2 = z4;
        }
        boolean z8 = z6;
        if (this.i) {
            if (y57Var == null) {
                tL_messageMediaPaidMedia = null;
            } else {
                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) y57Var.k.media;
            }
            if (tL_messageMediaPaidMedia != null) {
                enb enbVar = new enb(b2b.a1(z8, sc6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, gl.o());
                this.q = enbVar;
                if (enbVar.c > this.g - gl.M(30.0f)) {
                    this.q = new enb(b2b.a1(false, sc6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, gl.o());
                }
            }
        }
    }
}
