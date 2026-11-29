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
public final class af5 {
    public int A;
    public int B;
    public boolean C;
    public final bd2 a;
    public ye5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final mn j;
    public uc6 k;
    public final hsa l;
    public int m;
    public final v51 n;
    public ze5 o;
    public boolean p;
    public qnb q;
    public qnb r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public af5(bd2 bd2Var) {
        this.a = bd2Var;
        this.l = hsa.e(bd2Var);
        this.j = new mn(bd2Var, 0L, 350L, r53.h);
        this.n = new v51(bd2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((ze5) obj).f.R0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        bd2 bd2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        s67 s67Var;
        float f6;
        long[] jArr;
        v9a v9aVar;
        boolean z;
        int a;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z2 = this.i;
            mn mnVar = this.j;
            float d = mnVar.d(z2);
            float d2 = mnVar.d(this.i);
            bd2 bd2Var2 = this.a;
            s67 messageObject = bd2Var2.getMessageObject();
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
                ze5 ze5Var = (ze5) arrayList.get(i);
                ImageReceiver imageReceiver = ze5Var.f;
                RadialProgress2 radialProgress2 = ze5Var.I;
                int i2 = this.d;
                int i3 = ze5Var.a;
                int i4 = this.e;
                int i5 = ze5Var.b;
                float f11 = d;
                float f12 = d2;
                imageReceiver.i0(i2 + i3, i4 + i5, ze5Var.c - i3, ze5Var.d - i5);
                imageReceiver.h(canvas2, null);
                if (imageReceiver.m() != null) {
                    imageReceiver.m().getClass();
                    if (!ze5Var.E && ze5Var.M != (max = Math.max(0, ze5Var.L))) {
                        ze5Var.M = max;
                        ze5Var.N = new qnb(hm.g0(max, true, false), 12.0f, null);
                    }
                }
                if (f12 > 0.0f) {
                    float min = Math.min(this.d + ze5Var.a, f7);
                    float min2 = Math.min(this.e + ze5Var.b, f10);
                    f8 = Math.max(this.d + ze5Var.c, f8);
                    f9 = Math.max(this.e + ze5Var.d, f9);
                    RectF rectF2 = hm.P;
                    int i6 = this.d;
                    int i7 = this.e;
                    rectF2.set(ze5Var.a + i6, ze5Var.b + i7, i6 + ze5Var.c, i7 + ze5Var.d);
                    this.u.addRoundRect(rectF2, ze5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.g(brb.cf, brb.df, brb.ef, brb.ff);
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
                    jaa B = jaa.B(i8);
                    long[] t = dp5.z().t(ze5Var.H);
                    int e1 = messageObject.e1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        v9a v9aVar2 = null;
                        while (true) {
                            if (it.hasNext()) {
                                ArrayList arrayList2 = (ArrayList) it.next();
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    s67Var = messageObject;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < size) {
                                            Object obj = arrayList2.get(i9);
                                            int i10 = i9 + 1;
                                            v9a v9aVar3 = (v9a) obj;
                                            jArr = t;
                                            ArrayList arrayList3 = v9aVar3.z;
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
                                                        v9aVar2 = v9aVar3;
                                                        break;
                                                    }
                                                    size2 = i12;
                                                }
                                                if (v9aVar2 != null) {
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
                                    if (v9aVar2 != null) {
                                        break;
                                    }
                                    t = jArr;
                                    messageObject = s67Var;
                                    f8 = f6;
                                }
                            } else {
                                s67Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                        }
                        v9aVar = v9aVar2;
                    } else {
                        s67Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        v9aVar = null;
                    }
                    if (v9aVar != null && i >= 0 && i < v9aVar.z.size()) {
                        e1 = ((TLRPC.Message) v9aVar.z.get(i)).id;
                    }
                    if (B.c.indexOfKey(e1) < 0 && B.d.indexOfKey(e1) < 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (jArr == null && z) {
                        radialProgress2.o(true, 1.0f);
                        if (ze5Var.y) {
                            a = 6;
                        } else {
                            a = ze5Var.a();
                        }
                        ze5Var.b(a);
                    }
                } else {
                    s67Var = messageObject;
                    f6 = f8;
                    if (ad4.G(i8).S(ze5Var.x)) {
                        ze5Var.b(3);
                    } else {
                        ze5Var.b(ze5Var.a());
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
                messageObject = s67Var;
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
                this.l.c(canvas, bd2Var2, i13, i14, 1.0f, bd2Var2.Uc);
                canvas2 = canvas;
                bd2Var = bd2Var2;
                canvas2.restore();
                canvas2.restore();
                bd2Var.invalidate();
            } else {
                bd2Var = bd2Var2;
            }
            int i15 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i15 >= size3) {
                    break;
                }
                ze5 ze5Var2 = (ze5) arrayList.get(i15);
                if (ze5Var2.N != null) {
                    float L = hm.L(11.4f) + ze5Var2.N.c;
                    float L2 = hm.L(17.0f);
                    float L3 = hm.L(5.0f);
                    float f22 = this.d + ze5Var2.a + L3;
                    float f23 = this.e + ze5Var2.b + L3;
                    rectF.set(f22, f23, L + f22, f23 + L2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (hm.L(11.32f) + this.r.c)) - L3 || rectF.top > this.e + L3) {
                        this.t.rewind();
                        float f24 = L2 / 2.0f;
                        this.t.addRoundRect(rectF, f24, f24, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f21;
                        d(canvas2, f5);
                        canvas2.drawColor(brb.p1(1.0f, 1073741824));
                        ze5Var2.N.c(this.d + ze5Var2.a + L3 + hm.L(5.66f), f24 + this.e + ze5Var2.b + L3, 1.0f, -1, canvas2);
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
                float L4 = hm.L(28.0f) + this.q.c;
                float L5 = hm.L(32.0f);
                float f25 = this.d;
                float f26 = this.g;
                float z3 = bq1.z(f26, L4, 2.0f, f25);
                f = 5.66f;
                float f27 = this.e;
                f2 = 11.32f;
                float f28 = this.h;
                f3 = 5.0f;
                rectF.set(z3, bq1.z(f28, L5, 2.0f, f27), te4.e(f26, L4, 2.0f, f25), te4.e(f28, L5, 2.0f, f27));
                this.t.rewind();
                float f29 = L5 / 2.0f;
                this.t.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a2, a2, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f20;
                d(canvas2, f4);
                canvas2.drawColor(brb.p1(f4, 1342177280));
                this.q.c(hm.L(14.0f) + (((this.g / 2.0f) + this.d) - (L4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (bd2Var.getDelegate() != null && bd2Var.getDelegate().k1(bd2Var, 5)) {
                    uc6 uc6Var = this.k;
                    if (uc6Var == null) {
                        uc6 uc6Var2 = new uc6();
                        this.k = uc6Var2;
                        uc6Var2.setCallback(bd2Var);
                        this.k.g(brb.p1(0.1f, -1), brb.p1(0.3f, -1), brb.p1(0.35f, -1), brb.p1(0.8f, -1));
                        uc6 uc6Var3 = this.k;
                        uc6Var3.D = true;
                        uc6Var3.x.setStrokeWidth(hm.N(1.25f));
                    } else if (uc6Var.c() || this.k.d()) {
                        uc6 uc6Var4 = this.k;
                        uc6Var4.b = -1L;
                        uc6Var4.c = -1L;
                    }
                } else {
                    uc6 uc6Var5 = this.k;
                    if (uc6Var5 != null && !uc6Var5.d() && !this.k.c()) {
                        this.k.a();
                    }
                }
                uc6 uc6Var6 = this.k;
                if (uc6Var6 != null) {
                    uc6Var6.e(rectF);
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
                float timeAlpha = bd2Var.getTimeAlpha() * (1.0f - f4);
                float L6 = hm.L(f2) + this.r.c;
                float L7 = hm.L(17.0f);
                float L8 = hm.L(f3);
                float f30 = this.d + this.g;
                float f31 = this.e + L8;
                rectF.set((f30 - L6) - L8, f31, f30 - L8, f31 + L7);
                this.t.rewind();
                float f32 = L7 / 2.0f;
                this.t.addRoundRect(rectF, f32, f32, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.t);
                canvas2.drawColor(brb.p1(timeAlpha, 1073741824));
                this.r.c(hm.L(f) + (((this.d + this.g) - L6) - L8), f32 + this.e + L8, timeAlpha, -1, canvas2);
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
            bd2 bd2Var = this.a;
            if (bd2Var.getMessageObject() != null) {
                i = bd2Var.getMessageObject().e1();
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
                ze5 ze5Var = (ze5) arrayList.get(i8);
                if (ze5Var.f.D() && ze5Var.f.n() != null) {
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
                    ze5 ze5Var2 = (ze5) arrayList.get(i10);
                    ze5Var2.f.i0(ze5Var2.a, ze5Var2.b, ze5Var2.c - i2, ze5Var2.d - i3);
                    ze5Var2.f.h(canvas2, null);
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

    public final ze5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                if (((ze5) arrayList.get(i)).f.H(f, f2)) {
                    return (ze5) arrayList.get(i);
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
            hsa hsaVar = this.l;
            if (hsaVar != null) {
                hsaVar.a(this.a);
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.c;
                if (i < arrayList.size()) {
                    ze5 ze5Var = (ze5) arrayList.get(i);
                    if (ze5Var.O) {
                        ze5Var.O = false;
                        ze5Var.f.K();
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
        ze5 ze5Var;
        bd2 bd2Var;
        boolean z2;
        boolean z3;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            ze5 e = e(x, y);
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
            ze5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.I;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    ze5Var = this.o;
                    if (ze5Var != null && ze5Var == e2) {
                        bd2Var = this.a;
                        if (bd2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            s67 messageObject = bd2Var.getMessageObject();
                            if (!this.p && z && e2.I.i.q == 3 && messageObject != null) {
                                if (messageObject.n4()) {
                                    jaa.B(messageObject.K1).f(messageObject);
                                }
                            } else {
                                vc2 delegate = bd2Var.getDelegate();
                                ze5 ze5Var2 = this.o;
                                ImageReceiver imageReceiver = ze5Var2.f;
                                TLRPC.MessageExtendedMedia messageExtendedMedia = ze5Var2.G;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.U(bd2Var, messageExtendedMedia);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            ze5Var = this.o;
            if (ze5Var != null) {
                bd2Var = this.a;
                if (bd2Var.getDelegate() != null) {
                    s67 messageObject2 = bd2Var.getMessageObject();
                    if (!this.p) {
                    }
                    vc2 delegate2 = bd2Var.getDelegate();
                    ze5 ze5Var22 = this.o;
                    ImageReceiver imageReceiver2 = ze5Var22.f;
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = ze5Var22.G;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.U(bd2Var, messageExtendedMedia2);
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

    public final void h(defpackage.s67 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af5.h(s67):void");
    }

    public final void i(s67 s67Var) {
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
        bd2 bd2Var = this.a;
        boolean z6 = false;
        if (bd2Var.hb <= 0 && (!bd2Var.w1 || TextUtils.isEmpty(s67Var.z))) {
            z = false;
        } else {
            z = true;
        }
        if ((bd2Var.w1 || TextUtils.isEmpty(s67Var.z)) && bd2Var.O.p && !bd2Var.x7) {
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
            if (hm.O1()) {
                this.f = hm.P0() - hm.L(122.0f);
            } else {
                int min = Math.min(bd2Var.getParentWidth(), hm.q.y);
                if (bd2Var.W(s67Var)) {
                    i = 10;
                } else {
                    i = 0;
                }
                this.f = min - hm.L(i + 64);
            }
            if (bd2Var.b3()) {
                this.f -= hm.L(52.0f);
            }
            f = 1.0f;
        }
        ye5 ye5Var = this.b;
        this.g = (int) ((ye5Var.d / 1000.0f) * f * this.f);
        this.h = (int) (ye5Var.g * ye5Var.i);
        this.i = false;
        int L = hm.L(1.0f);
        int L2 = hm.L(4.0f);
        char c = 2;
        if (rha.U0 > 2) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        int L3 = hm.L(i2 - i3);
        int min2 = Math.min(hm.L(3.0f), L3);
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            k67 k67Var = null;
            if (i10 >= arrayList.size()) {
                break;
            }
            ze5 ze5Var = (ze5) arrayList.get(i10);
            ye5 ye5Var2 = this.b;
            char c2 = c;
            TLRPC.MessageExtendedMedia messageExtendedMedia = ze5Var.G;
            boolean z7 = z6;
            ImageReceiver imageReceiver = ze5Var.f;
            if (messageExtendedMedia == null) {
                ye5Var2.getClass();
            } else {
                k67Var = (k67) ye5Var2.c.get(messageExtendedMedia);
            }
            if (k67Var == null) {
                z3 = z;
                z4 = z2;
                i4 = L;
            } else {
                float f4 = this.f;
                int i11 = (int) ((k67Var.o / f3) * f * f4);
                z3 = z;
                float f5 = k67Var.n;
                float f6 = this.b.i;
                int i12 = (int) (f5 * f6);
                int i13 = (int) (k67Var.f * f6);
                int i14 = (int) ((k67Var.e / f3) * f * f4);
                int i15 = k67Var.l;
                if ((i15 & 1) == 0) {
                    i11 += L;
                    i14 -= L;
                }
                if ((i15 & 4) == 0) {
                    i12 += L;
                    i13 -= L;
                }
                int i16 = i12;
                int i17 = i13;
                if ((i15 & 2) == 0) {
                    i14 -= L;
                }
                int i18 = i14;
                if ((i15 & 8) == 0) {
                    i17 -= L;
                }
                z4 = z2;
                int i19 = i17;
                ze5Var.a = i11;
                ze5Var.b = i16;
                i4 = L;
                ze5Var.c = i11 + i18;
                ze5Var.d = i16 + i19;
                imageReceiver.i0(i11, i16, i18, i19);
                int i20 = k67Var.l;
                int i21 = i20 & 4;
                if (i21 != 0 && (i20 & 1) != 0 && !z3) {
                    i5 = L3;
                } else {
                    i5 = L2;
                }
                if (i21 != 0 && (i20 & 2) != 0 && !z3) {
                    i6 = L3;
                } else {
                    i6 = L2;
                }
                int i22 = i20 & 8;
                if (i22 != 0 && (i20 & 1) != 0 && !z4) {
                    i7 = L3;
                } else {
                    i7 = L2;
                }
                if (i22 != 0 && (i20 & 2) != 0 && !z4) {
                    i8 = L3;
                } else {
                    i8 = L2;
                }
                if (!z4) {
                    if (s67Var.O3()) {
                        i8 = L2;
                    } else {
                        i7 = L2;
                    }
                }
                if (!z3 && bd2Var.F) {
                    if (s67Var.O3()) {
                        i6 = min2;
                    } else {
                        i5 = min2;
                    }
                }
                imageReceiver.r0(i5, i6, i8, i7);
                float[] fArr = ze5Var.s;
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
                if (s67Var != null && s67Var.n4()) {
                    ze5Var.b(3);
                }
                if (!this.i && !ze5Var.h) {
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
            L = i4;
            z2 = z4;
        }
        boolean z8 = z6;
        if (this.i) {
            if (s67Var == null) {
                tL_messageMediaPaidMedia = null;
            } else {
                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) s67Var.k.media;
            }
            if (tL_messageMediaPaidMedia != null) {
                qnb qnbVar = new qnb(h2b.b1(z8, nd6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, hm.o());
                this.q = qnbVar;
                if (qnbVar.c > this.g - hm.L(30.0f)) {
                    this.q = new qnb(h2b.b1(false, nd6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, hm.o());
                }
            }
        }
    }
}
