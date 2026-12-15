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
public final class nj5 {
    public int A;
    public int B;
    public boolean C;
    public final yd2 a;
    public lj5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final gn j;
    public lh6 k;
    public final yya l;
    public int m;
    public final e61 n;
    public mj5 o;
    public boolean p;
    public mub q;
    public mub r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public nj5(yd2 yd2Var) {
        this.a = yd2Var;
        this.l = yya.e(yd2Var);
        this.j = new gn(yd2Var, 0L, 350L, f73.h);
        this.n = new e61(yd2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((mj5) obj).f.R0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        yd2 yd2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        xa7 xa7Var;
        float f6;
        long[] jArr;
        zfa zfaVar;
        boolean z;
        int a;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z2 = this.i;
            gn gnVar = this.j;
            float d = gnVar.d(z2);
            float d2 = gnVar.d(this.i);
            yd2 yd2Var2 = this.a;
            xa7 messageObject = yd2Var2.getMessageObject();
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
                mj5 mj5Var = (mj5) arrayList.get(i);
                ImageReceiver imageReceiver = mj5Var.f;
                RadialProgress2 radialProgress2 = mj5Var.I;
                int i2 = this.d;
                int i3 = mj5Var.a;
                int i4 = this.e;
                int i5 = mj5Var.b;
                float f11 = d;
                float f12 = d2;
                imageReceiver.i0(i2 + i3, i4 + i5, mj5Var.c - i3, mj5Var.d - i5);
                imageReceiver.h(canvas2, null);
                if (imageReceiver.m() != null) {
                    imageReceiver.m().getClass();
                    if (!mj5Var.E && mj5Var.M != (max = Math.max(0, mj5Var.L))) {
                        mj5Var.M = max;
                        mj5Var.N = new mub(bm.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f12 > 0.0f) {
                    float min = Math.min(this.d + mj5Var.a, f7);
                    float min2 = Math.min(this.e + mj5Var.b, f10);
                    f8 = Math.max(this.d + mj5Var.c, f8);
                    f9 = Math.max(this.e + mj5Var.d, f9);
                    RectF rectF2 = bm.P;
                    int i6 = this.d;
                    int i7 = this.e;
                    rectF2.set(mj5Var.a + i6, mj5Var.b + i7, i6 + mj5Var.c, i7 + mj5Var.d);
                    this.u.addRoundRect(rectF2, mj5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.f(vxb.We, vxb.Xe, vxb.Ye, vxb.Ze);
                RectF rectF3 = radialProgress2.a;
                float f13 = imageReceiver.L0;
                float f14 = imageReceiver.N0 / 2.0f;
                float f15 = radialProgress2.x;
                float f16 = f7;
                float f17 = f10;
                float f18 = imageReceiver.M0;
                float f19 = imageReceiver.O0 / 2.0f;
                rectF3.set((f14 - f15) + f13, (f19 - f15) + f18, f14 + f15 + f13, f19 + f15 + f18);
                boolean p4 = messageObject.p4();
                int i8 = messageObject.K1;
                if (p4) {
                    nga B = nga.B(i8);
                    long[] t = pt5.z().t(mj5Var.H);
                    int f1 = messageObject.f1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        zfa zfaVar2 = null;
                        while (true) {
                            if (it.hasNext()) {
                                ArrayList arrayList2 = (ArrayList) it.next();
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    xa7Var = messageObject;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < size) {
                                            Object obj = arrayList2.get(i9);
                                            int i10 = i9 + 1;
                                            zfa zfaVar3 = (zfa) obj;
                                            jArr = t;
                                            ArrayList arrayList3 = zfaVar3.z;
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
                                                    if (message != null && message.id == f1) {
                                                        zfaVar2 = zfaVar3;
                                                        break;
                                                    }
                                                    size2 = i12;
                                                }
                                                if (zfaVar2 != null) {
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
                                    if (zfaVar2 != null) {
                                        break;
                                    }
                                    t = jArr;
                                    messageObject = xa7Var;
                                    f8 = f6;
                                }
                            } else {
                                xa7Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                        }
                        zfaVar = zfaVar2;
                    } else {
                        xa7Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        zfaVar = null;
                    }
                    if (zfaVar != null && i >= 0 && i < zfaVar.z.size()) {
                        f1 = ((TLRPC.Message) zfaVar.z.get(i)).id;
                    }
                    if (B.c.indexOfKey(f1) < 0 && B.d.indexOfKey(f1) < 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (jArr == null && z) {
                        radialProgress2.n(true, 1.0f);
                        if (mj5Var.y) {
                            a = 6;
                        } else {
                            a = mj5Var.a();
                        }
                        mj5Var.b(a);
                    }
                } else {
                    xa7Var = messageObject;
                    f6 = f8;
                    if (uf4.H(i8).U(mj5Var.x)) {
                        mj5Var.b(3);
                    } else {
                        mj5Var.b(mj5Var.a());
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
                messageObject = xa7Var;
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
                this.l.c(canvas, yd2Var2, i13, i14, 1.0f, yd2Var2.bd);
                canvas2 = canvas;
                yd2Var = yd2Var2;
                canvas2.restore();
                canvas2.restore();
                yd2Var.invalidate();
            } else {
                yd2Var = yd2Var2;
            }
            int i15 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i15 >= size3) {
                    break;
                }
                mj5 mj5Var2 = (mj5) arrayList.get(i15);
                if (mj5Var2.N != null) {
                    float M = bm.M(11.4f) + mj5Var2.N.c;
                    float M2 = bm.M(17.0f);
                    float M3 = bm.M(5.0f);
                    float f22 = this.d + mj5Var2.a + M3;
                    float f23 = this.e + mj5Var2.b + M3;
                    rectF.set(f22, f23, M + f22, f23 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (bm.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f24 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f24, f24, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f21;
                        d(canvas2, f5);
                        canvas2.drawColor(vxb.p1(1.0f, 1073741824));
                        mj5Var2.N.c(this.d + mj5Var2.a + M3 + bm.M(5.66f), f24 + this.e + mj5Var2.b + M3, 1.0f, -1, canvas2);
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
                float M4 = bm.M(28.0f) + this.q.c;
                float M5 = bm.M(32.0f);
                float f25 = this.d;
                float f26 = this.g;
                float y = ds1.y(f26, M4, 2.0f, f25);
                f = 5.66f;
                float f27 = this.e;
                f2 = 11.32f;
                float f28 = this.h;
                f3 = 5.0f;
                rectF.set(y, ds1.y(f28, M5, 2.0f, f27), go4.f(f26, M4, 2.0f, f25), go4.f(f28, M5, 2.0f, f27));
                this.t.rewind();
                float f29 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a2, a2, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f20;
                d(canvas2, f4);
                canvas2.drawColor(vxb.p1(f4, 1342177280));
                this.q.c(bm.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (yd2Var.getDelegate() != null && yd2Var.getDelegate().B1(yd2Var, 5)) {
                    lh6 lh6Var = this.k;
                    if (lh6Var == null) {
                        lh6 lh6Var2 = new lh6();
                        this.k = lh6Var2;
                        lh6Var2.setCallback(yd2Var);
                        this.k.h(vxb.p1(0.1f, -1), vxb.p1(0.3f, -1), vxb.p1(0.35f, -1), vxb.p1(0.8f, -1));
                        lh6 lh6Var3 = this.k;
                        lh6Var3.D = true;
                        lh6Var3.x.setStrokeWidth(bm.O(1.25f));
                    } else if (lh6Var.c() || this.k.d()) {
                        lh6 lh6Var4 = this.k;
                        lh6Var4.b = -1L;
                        lh6Var4.c = -1L;
                    }
                } else {
                    lh6 lh6Var5 = this.k;
                    if (lh6Var5 != null && !lh6Var5.d() && !this.k.c()) {
                        this.k.a();
                    }
                }
                lh6 lh6Var6 = this.k;
                if (lh6Var6 != null) {
                    lh6Var6.f(rectF);
                    this.k.k(f29);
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
                float timeAlpha = yd2Var.getTimeAlpha() * (1.0f - f4);
                float M6 = bm.M(f2) + this.r.c;
                float M7 = bm.M(17.0f);
                float M8 = bm.M(f3);
                float f30 = this.d + this.g;
                float f31 = this.e + M8;
                rectF.set((f30 - M6) - M8, f31, f30 - M8, f31 + M7);
                this.t.rewind();
                float f32 = M7 / 2.0f;
                this.t.addRoundRect(rectF, f32, f32, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.t);
                canvas2.drawColor(vxb.p1(timeAlpha, 1073741824));
                this.r.c(bm.M(f) + (((this.d + this.g) - M6) - M8), f32 + this.e + M8, timeAlpha, -1, canvas2);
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
            yd2 yd2Var = this.a;
            if (yd2Var.getMessageObject() != null) {
                i = yd2Var.getMessageObject().f1();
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
                mj5 mj5Var = (mj5) arrayList.get(i8);
                if (mj5Var.f.D() && mj5Var.f.n() != null) {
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
                    mj5 mj5Var2 = (mj5) arrayList.get(i10);
                    mj5Var2.f.i0(mj5Var2.a, mj5Var2.b, mj5Var2.c - i2, mj5Var2.d - i3);
                    mj5Var2.f.h(canvas2, null);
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

    public final mj5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                if (((mj5) arrayList.get(i)).f.H(f, f2)) {
                    return (mj5) arrayList.get(i);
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
            yya yyaVar = this.l;
            if (yyaVar != null) {
                yyaVar.a(this.a);
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.c;
                if (i < arrayList.size()) {
                    mj5 mj5Var = (mj5) arrayList.get(i);
                    if (mj5Var.O) {
                        mj5Var.O = false;
                        mj5Var.f.K();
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
        mj5 mj5Var;
        yd2 yd2Var;
        boolean z2;
        boolean z3;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            mj5 e = e(x, y);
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
            mj5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.I;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    mj5Var = this.o;
                    if (mj5Var != null && mj5Var == e2) {
                        yd2Var = this.a;
                        if (yd2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            xa7 messageObject = yd2Var.getMessageObject();
                            if (!this.p && z && e2.I.i.q == 3 && messageObject != null) {
                                if (messageObject.p4()) {
                                    nga.B(messageObject.K1).f(messageObject);
                                }
                            } else {
                                sd2 delegate = yd2Var.getDelegate();
                                mj5 mj5Var2 = this.o;
                                ImageReceiver imageReceiver = mj5Var2.f;
                                TLRPC.MessageExtendedMedia messageExtendedMedia = mj5Var2.G;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.c0(yd2Var, messageExtendedMedia);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            mj5Var = this.o;
            if (mj5Var != null) {
                yd2Var = this.a;
                if (yd2Var.getDelegate() != null) {
                    xa7 messageObject2 = yd2Var.getMessageObject();
                    if (!this.p) {
                    }
                    sd2 delegate2 = yd2Var.getDelegate();
                    mj5 mj5Var22 = this.o;
                    ImageReceiver imageReceiver2 = mj5Var22.f;
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = mj5Var22.G;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.c0(yd2Var, messageExtendedMedia2);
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

    public final void h(defpackage.xa7 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nj5.h(xa7):void");
    }

    public final void i(xa7 xa7Var) {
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
        yd2 yd2Var = this.a;
        boolean z6 = false;
        if (yd2Var.mb <= 0 && (!yd2Var.w1 || TextUtils.isEmpty(xa7Var.z))) {
            z = false;
        } else {
            z = true;
        }
        if ((yd2Var.w1 || TextUtils.isEmpty(xa7Var.z)) && yd2Var.O.p && !yd2Var.C7) {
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
            if (bm.R1()) {
                this.f = bm.R0() - bm.M(122.0f);
            } else {
                int min = Math.min(yd2Var.getParentWidth(), bm.q.y);
                if (yd2Var.U(xa7Var)) {
                    i = 10;
                } else {
                    i = 0;
                }
                this.f = min - bm.M(i + 64);
            }
            if (yd2Var.c3()) {
                this.f -= bm.M(52.0f);
            }
            f = 1.0f;
        }
        lj5 lj5Var = this.b;
        this.g = (int) ((lj5Var.d / 1000.0f) * f * this.f);
        this.h = (int) (lj5Var.g * lj5Var.i);
        this.i = false;
        int M = bm.M(1.0f);
        int M2 = bm.M(4.0f);
        char c = 2;
        if (doa.U0 > 2) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        int M3 = bm.M(i2 - i3);
        int min2 = Math.min(bm.M(3.0f), M3);
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            pa7 pa7Var = null;
            if (i10 >= arrayList.size()) {
                break;
            }
            mj5 mj5Var = (mj5) arrayList.get(i10);
            lj5 lj5Var2 = this.b;
            char c2 = c;
            TLRPC.MessageExtendedMedia messageExtendedMedia = mj5Var.G;
            boolean z7 = z6;
            ImageReceiver imageReceiver = mj5Var.f;
            if (messageExtendedMedia == null) {
                lj5Var2.getClass();
            } else {
                pa7Var = (pa7) lj5Var2.c.get(messageExtendedMedia);
            }
            if (pa7Var == null) {
                z3 = z;
                z4 = z2;
                i4 = M;
            } else {
                float f4 = this.f;
                int i11 = (int) ((pa7Var.o / f3) * f * f4);
                z3 = z;
                float f5 = pa7Var.n;
                float f6 = this.b.i;
                int i12 = (int) (f5 * f6);
                int i13 = (int) (pa7Var.f * f6);
                int i14 = (int) ((pa7Var.e / f3) * f * f4);
                int i15 = pa7Var.l;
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
                mj5Var.a = i11;
                mj5Var.b = i16;
                i4 = M;
                mj5Var.c = i11 + i18;
                mj5Var.d = i16 + i19;
                imageReceiver.i0(i11, i16, i18, i19);
                int i20 = pa7Var.l;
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
                    if (xa7Var.Q3()) {
                        i8 = M2;
                    } else {
                        i7 = M2;
                    }
                }
                if (!z3 && yd2Var.E) {
                    if (xa7Var.Q3()) {
                        i6 = min2;
                    } else {
                        i5 = min2;
                    }
                }
                imageReceiver.r0(i5, i6, i8, i7);
                float[] fArr = mj5Var.s;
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
                if (xa7Var != null && xa7Var.p4()) {
                    mj5Var.b(3);
                }
                if (!this.i && !mj5Var.h) {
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
            if (xa7Var == null) {
                tL_messageMediaPaidMedia = null;
            } else {
                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) xa7Var.k.media;
            }
            if (tL_messageMediaPaidMedia != null) {
                mub mubVar = new mub(g9b.c1(z8, fi6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, bm.o());
                this.q = mubVar;
                if (mubVar.c > this.g - bm.M(30.0f)) {
                    this.q = new mub(g9b.c1(false, fi6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, bm.o());
                }
            }
        }
    }
}
