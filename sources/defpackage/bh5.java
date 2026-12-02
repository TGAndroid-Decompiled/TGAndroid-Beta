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
public final class bh5 {
    public int A;
    public int B;
    public boolean C;
    public final ld2 a;
    public zg5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final tm j;
    public ve6 k;
    public final eva l;
    public int m;
    public final t51 n;
    public ah5 o;
    public boolean p;
    public nqb q;
    public nqb r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public bh5(ld2 ld2Var) {
        this.a = ld2Var;
        this.l = eva.e(ld2Var);
        this.j = new tm(ld2Var, 0L, 350L, j63.h);
        this.n = new t51(ld2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((ah5) obj).f.R0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        ld2 ld2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        t87 t87Var;
        float f6;
        long[] jArr;
        pca pcaVar;
        boolean z;
        int a;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z2 = this.i;
            tm tmVar = this.j;
            float d = tmVar.d(z2);
            float d2 = tmVar.d(this.i);
            ld2 ld2Var2 = this.a;
            t87 messageObject = ld2Var2.getMessageObject();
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
                ah5 ah5Var = (ah5) arrayList.get(i);
                ImageReceiver imageReceiver = ah5Var.f;
                RadialProgress2 radialProgress2 = ah5Var.I;
                int i2 = this.d;
                int i3 = ah5Var.a;
                int i4 = this.e;
                int i5 = ah5Var.b;
                float f11 = d;
                float f12 = d2;
                imageReceiver.i0(i2 + i3, i4 + i5, ah5Var.c - i3, ah5Var.d - i5);
                imageReceiver.h(canvas2, null);
                if (imageReceiver.m() != null) {
                    imageReceiver.m().getClass();
                    if (!ah5Var.E && ah5Var.M != (max = Math.max(0, ah5Var.L))) {
                        ah5Var.M = max;
                        ah5Var.N = new nqb(ol.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f12 > 0.0f) {
                    float min = Math.min(this.d + ah5Var.a, f7);
                    float min2 = Math.min(this.e + ah5Var.b, f10);
                    f8 = Math.max(this.d + ah5Var.c, f8);
                    f9 = Math.max(this.e + ah5Var.d, f9);
                    RectF rectF2 = ol.P;
                    int i6 = this.d;
                    int i7 = this.e;
                    rectF2.set(ah5Var.a + i6, ah5Var.b + i7, i6 + ah5Var.c, i7 + ah5Var.d);
                    this.u.addRoundRect(rectF2, ah5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.g(xtb.cf, xtb.df, xtb.ef, xtb.ff);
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
                    dda B = dda.B(i8);
                    long[] t = cr5.z().t(ah5Var.H);
                    int e1 = messageObject.e1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        pca pcaVar2 = null;
                        while (true) {
                            if (it.hasNext()) {
                                ArrayList arrayList2 = (ArrayList) it.next();
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    t87Var = messageObject;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < size) {
                                            Object obj = arrayList2.get(i9);
                                            int i10 = i9 + 1;
                                            pca pcaVar3 = (pca) obj;
                                            jArr = t;
                                            ArrayList arrayList3 = pcaVar3.z;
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
                                                        pcaVar2 = pcaVar3;
                                                        break;
                                                    }
                                                    size2 = i12;
                                                }
                                                if (pcaVar2 != null) {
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
                                    if (pcaVar2 != null) {
                                        break;
                                    }
                                    t = jArr;
                                    messageObject = t87Var;
                                    f8 = f6;
                                }
                            } else {
                                t87Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                        }
                        pcaVar = pcaVar2;
                    } else {
                        t87Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        pcaVar = null;
                    }
                    if (pcaVar != null && i >= 0 && i < pcaVar.z.size()) {
                        e1 = ((TLRPC.Message) pcaVar.z.get(i)).id;
                    }
                    if (B.c.indexOfKey(e1) < 0 && B.d.indexOfKey(e1) < 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (jArr == null && z) {
                        radialProgress2.o(true, 1.0f);
                        if (ah5Var.y) {
                            a = 6;
                        } else {
                            a = ah5Var.a();
                        }
                        ah5Var.b(a);
                    }
                } else {
                    t87Var = messageObject;
                    f6 = f8;
                    if (qe4.H(i8).U(ah5Var.x)) {
                        ah5Var.b(3);
                    } else {
                        ah5Var.b(ah5Var.a());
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
                messageObject = t87Var;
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
                this.l.c(canvas, ld2Var2, i13, i14, 1.0f, ld2Var2.Xc);
                canvas2 = canvas;
                ld2Var = ld2Var2;
                canvas2.restore();
                canvas2.restore();
                ld2Var.invalidate();
            } else {
                ld2Var = ld2Var2;
            }
            int i15 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i15 >= size3) {
                    break;
                }
                ah5 ah5Var2 = (ah5) arrayList.get(i15);
                if (ah5Var2.N != null) {
                    float M = ol.M(11.4f) + ah5Var2.N.c;
                    float M2 = ol.M(17.0f);
                    float M3 = ol.M(5.0f);
                    float f22 = this.d + ah5Var2.a + M3;
                    float f23 = this.e + ah5Var2.b + M3;
                    rectF.set(f22, f23, M + f22, f23 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (ol.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f24 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f24, f24, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f21;
                        d(canvas2, f5);
                        canvas2.drawColor(xtb.p1(1.0f, 1073741824));
                        ah5Var2.N.c(this.d + ah5Var2.a + M3 + ol.M(5.66f), f24 + this.e + ah5Var2.b + M3, 1.0f, -1, canvas2);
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
                float M4 = ol.M(28.0f) + this.q.c;
                float M5 = ol.M(32.0f);
                float f25 = this.d;
                float f26 = this.g;
                float z3 = cq1.z(f26, M4, 2.0f, f25);
                f = 5.66f;
                float f27 = this.e;
                f2 = 11.32f;
                float f28 = this.h;
                f3 = 5.0f;
                rectF.set(z3, cq1.z(f28, M5, 2.0f, f27), jg4.e(f26, M4, 2.0f, f25), jg4.e(f28, M5, 2.0f, f27));
                this.t.rewind();
                float f29 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a2, a2, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f20;
                d(canvas2, f4);
                canvas2.drawColor(xtb.p1(f4, 1342177280));
                this.q.c(ol.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (ld2Var.getDelegate() != null && ld2Var.getDelegate().k1(ld2Var, 5)) {
                    ve6 ve6Var = this.k;
                    if (ve6Var == null) {
                        ve6 ve6Var2 = new ve6();
                        this.k = ve6Var2;
                        ve6Var2.setCallback(ld2Var);
                        this.k.g(xtb.p1(0.1f, -1), xtb.p1(0.3f, -1), xtb.p1(0.35f, -1), xtb.p1(0.8f, -1));
                        ve6 ve6Var3 = this.k;
                        ve6Var3.D = true;
                        ve6Var3.x.setStrokeWidth(ol.O(1.25f));
                    } else if (ve6Var.c() || this.k.d()) {
                        ve6 ve6Var4 = this.k;
                        ve6Var4.b = -1L;
                        ve6Var4.c = -1L;
                    }
                } else {
                    ve6 ve6Var5 = this.k;
                    if (ve6Var5 != null && !ve6Var5.d() && !this.k.c()) {
                        this.k.a();
                    }
                }
                ve6 ve6Var6 = this.k;
                if (ve6Var6 != null) {
                    ve6Var6.e(rectF);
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
                float timeAlpha = ld2Var.getTimeAlpha() * (1.0f - f4);
                float M6 = ol.M(f2) + this.r.c;
                float M7 = ol.M(17.0f);
                float M8 = ol.M(f3);
                float f30 = this.d + this.g;
                float f31 = this.e + M8;
                rectF.set((f30 - M6) - M8, f31, f30 - M8, f31 + M7);
                this.t.rewind();
                float f32 = M7 / 2.0f;
                this.t.addRoundRect(rectF, f32, f32, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.t);
                canvas2.drawColor(xtb.p1(timeAlpha, 1073741824));
                this.r.c(ol.M(f) + (((this.d + this.g) - M6) - M8), f32 + this.e + M8, timeAlpha, -1, canvas2);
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
            ld2 ld2Var = this.a;
            if (ld2Var.getMessageObject() != null) {
                i = ld2Var.getMessageObject().e1();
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
                ah5 ah5Var = (ah5) arrayList.get(i8);
                if (ah5Var.f.D() && ah5Var.f.n() != null) {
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
                    ah5 ah5Var2 = (ah5) arrayList.get(i10);
                    ah5Var2.f.i0(ah5Var2.a, ah5Var2.b, ah5Var2.c - i2, ah5Var2.d - i3);
                    ah5Var2.f.h(canvas2, null);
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

    public final ah5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                if (((ah5) arrayList.get(i)).f.H(f, f2)) {
                    return (ah5) arrayList.get(i);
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
            eva evaVar = this.l;
            if (evaVar != null) {
                evaVar.a(this.a);
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.c;
                if (i < arrayList.size()) {
                    ah5 ah5Var = (ah5) arrayList.get(i);
                    if (ah5Var.O) {
                        ah5Var.O = false;
                        ah5Var.f.K();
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
        ah5 ah5Var;
        ld2 ld2Var;
        boolean z2;
        boolean z3;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            ah5 e = e(x, y);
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
            ah5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.I;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    ah5Var = this.o;
                    if (ah5Var != null && ah5Var == e2) {
                        ld2Var = this.a;
                        if (ld2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            t87 messageObject = ld2Var.getMessageObject();
                            if (!this.p && z && e2.I.i.q == 3 && messageObject != null) {
                                if (messageObject.n4()) {
                                    dda.B(messageObject.K1).f(messageObject);
                                }
                            } else {
                                fd2 delegate = ld2Var.getDelegate();
                                ah5 ah5Var2 = this.o;
                                ImageReceiver imageReceiver = ah5Var2.f;
                                TLRPC.MessageExtendedMedia messageExtendedMedia = ah5Var2.G;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.U(ld2Var, messageExtendedMedia);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            ah5Var = this.o;
            if (ah5Var != null) {
                ld2Var = this.a;
                if (ld2Var.getDelegate() != null) {
                    t87 messageObject2 = ld2Var.getMessageObject();
                    if (!this.p) {
                    }
                    fd2 delegate2 = ld2Var.getDelegate();
                    ah5 ah5Var22 = this.o;
                    ImageReceiver imageReceiver2 = ah5Var22.f;
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = ah5Var22.G;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.U(ld2Var, messageExtendedMedia2);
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

    public final void h(defpackage.t87 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh5.h(t87):void");
    }

    public final void i(t87 t87Var) {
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
        ld2 ld2Var = this.a;
        boolean z6 = false;
        if (ld2Var.kb <= 0 && (!ld2Var.w1 || TextUtils.isEmpty(t87Var.z))) {
            z = false;
        } else {
            z = true;
        }
        if ((ld2Var.w1 || TextUtils.isEmpty(t87Var.z)) && ld2Var.O.p && !ld2Var.A7) {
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
            if (ol.P1()) {
                this.f = ol.Q0() - ol.M(122.0f);
            } else {
                int min = Math.min(ld2Var.getParentWidth(), ol.q.y);
                if (ld2Var.X(t87Var)) {
                    i = 10;
                } else {
                    i = 0;
                }
                this.f = min - ol.M(i + 64);
            }
            if (ld2Var.b3()) {
                this.f -= ol.M(52.0f);
            }
            f = 1.0f;
        }
        zg5 zg5Var = this.b;
        this.g = (int) ((zg5Var.d / 1000.0f) * f * this.f);
        this.h = (int) (zg5Var.g * zg5Var.i);
        this.i = false;
        int M = ol.M(1.0f);
        int M2 = ol.M(4.0f);
        char c = 2;
        if (mka.T0 > 2) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        int M3 = ol.M(i2 - i3);
        int min2 = Math.min(ol.M(3.0f), M3);
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            l87 l87Var = null;
            if (i10 >= arrayList.size()) {
                break;
            }
            ah5 ah5Var = (ah5) arrayList.get(i10);
            zg5 zg5Var2 = this.b;
            char c2 = c;
            TLRPC.MessageExtendedMedia messageExtendedMedia = ah5Var.G;
            boolean z7 = z6;
            ImageReceiver imageReceiver = ah5Var.f;
            if (messageExtendedMedia == null) {
                zg5Var2.getClass();
            } else {
                l87Var = (l87) zg5Var2.c.get(messageExtendedMedia);
            }
            if (l87Var == null) {
                z3 = z;
                z4 = z2;
                i4 = M;
            } else {
                float f4 = this.f;
                int i11 = (int) ((l87Var.o / f3) * f * f4);
                z3 = z;
                float f5 = l87Var.n;
                float f6 = this.b.i;
                int i12 = (int) (f5 * f6);
                int i13 = (int) (l87Var.f * f6);
                int i14 = (int) ((l87Var.e / f3) * f * f4);
                int i15 = l87Var.l;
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
                ah5Var.a = i11;
                ah5Var.b = i16;
                i4 = M;
                ah5Var.c = i11 + i18;
                ah5Var.d = i16 + i19;
                imageReceiver.i0(i11, i16, i18, i19);
                int i20 = l87Var.l;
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
                    if (t87Var.O3()) {
                        i8 = M2;
                    } else {
                        i7 = M2;
                    }
                }
                if (!z3 && ld2Var.F) {
                    if (t87Var.O3()) {
                        i6 = min2;
                    } else {
                        i5 = min2;
                    }
                }
                imageReceiver.r0(i5, i6, i8, i7);
                float[] fArr = ah5Var.s;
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
                if (t87Var != null && t87Var.n4()) {
                    ah5Var.b(3);
                }
                if (!this.i && !ah5Var.h) {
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
            if (t87Var == null) {
                tL_messageMediaPaidMedia = null;
            } else {
                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) t87Var.k.media;
            }
            if (tL_messageMediaPaidMedia != null) {
                nqb nqbVar = new nqb(f5b.b1(z8, pf6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, ol.o());
                this.q = nqbVar;
                if (nqbVar.c > this.g - ol.M(30.0f)) {
                    this.q = new nqb(f5b.b1(false, pf6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, ol.o());
                }
            }
        }
    }
}
