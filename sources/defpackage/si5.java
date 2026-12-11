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
public final class si5 {
    public int A;
    public int B;
    public boolean C;
    public final td2 a;
    public qi5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final fn j;
    public pg6 k;
    public final pxa l;
    public int m;
    public final e61 n;
    public ri5 o;
    public boolean p;
    public ysb q;
    public ysb r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public si5(td2 td2Var) {
        this.a = td2Var;
        this.l = pxa.e(td2Var);
        this.j = new fn(td2Var, 0L, 350L, r63.h);
        this.n = new e61(td2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((ri5) obj).f.R0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        td2 td2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        ca7 ca7Var;
        float f6;
        long[] jArr;
        uea ueaVar;
        boolean z;
        int a;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z2 = this.i;
            fn fnVar = this.j;
            float d = fnVar.d(z2);
            float d2 = fnVar.d(this.i);
            td2 td2Var2 = this.a;
            ca7 messageObject = td2Var2.getMessageObject();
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
                ri5 ri5Var = (ri5) arrayList.get(i);
                ImageReceiver imageReceiver = ri5Var.f;
                RadialProgress2 radialProgress2 = ri5Var.I;
                int i2 = this.d;
                int i3 = ri5Var.a;
                int i4 = this.e;
                int i5 = ri5Var.b;
                float f11 = d;
                float f12 = d2;
                imageReceiver.i0(i2 + i3, i4 + i5, ri5Var.c - i3, ri5Var.d - i5);
                imageReceiver.h(canvas2, null);
                if (imageReceiver.m() != null) {
                    imageReceiver.m().getClass();
                    if (!ri5Var.E && ri5Var.M != (max = Math.max(0, ri5Var.L))) {
                        ri5Var.M = max;
                        ri5Var.N = new ysb(am.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f12 > 0.0f) {
                    float min = Math.min(this.d + ri5Var.a, f7);
                    float min2 = Math.min(this.e + ri5Var.b, f10);
                    f8 = Math.max(this.d + ri5Var.c, f8);
                    f9 = Math.max(this.e + ri5Var.d, f9);
                    RectF rectF2 = am.P;
                    int i6 = this.d;
                    int i7 = this.e;
                    rectF2.set(ri5Var.a + i6, ri5Var.b + i7, i6 + ri5Var.c, i7 + ri5Var.d);
                    this.u.addRoundRect(rectF2, ri5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.g(jwb.cf, jwb.df, jwb.ef, jwb.ff);
                RectF rectF3 = radialProgress2.a;
                float f13 = imageReceiver.L0;
                float f14 = imageReceiver.N0 / 2.0f;
                float f15 = radialProgress2.x;
                float f16 = f7;
                float f17 = f10;
                float f18 = imageReceiver.M0;
                float f19 = imageReceiver.O0 / 2.0f;
                rectF3.set((f14 - f15) + f13, (f19 - f15) + f18, f14 + f15 + f13, f19 + f15 + f18);
                boolean o4 = messageObject.o4();
                int i8 = messageObject.K1;
                if (o4) {
                    ifa B = ifa.B(i8);
                    long[] t = us5.z().t(ri5Var.H);
                    int f1 = messageObject.f1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        uea ueaVar2 = null;
                        while (true) {
                            if (it.hasNext()) {
                                ArrayList arrayList2 = (ArrayList) it.next();
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    ca7Var = messageObject;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < size) {
                                            Object obj = arrayList2.get(i9);
                                            int i10 = i9 + 1;
                                            uea ueaVar3 = (uea) obj;
                                            jArr = t;
                                            ArrayList arrayList3 = ueaVar3.z;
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
                                                        ueaVar2 = ueaVar3;
                                                        break;
                                                    }
                                                    size2 = i12;
                                                }
                                                if (ueaVar2 != null) {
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
                                    if (ueaVar2 != null) {
                                        break;
                                    }
                                    t = jArr;
                                    messageObject = ca7Var;
                                    f8 = f6;
                                }
                            } else {
                                ca7Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                        }
                        ueaVar = ueaVar2;
                    } else {
                        ca7Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        ueaVar = null;
                    }
                    if (ueaVar != null && i >= 0 && i < ueaVar.z.size()) {
                        f1 = ((TLRPC.Message) ueaVar.z.get(i)).id;
                    }
                    if (B.c.indexOfKey(f1) < 0 && B.d.indexOfKey(f1) < 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (jArr == null && z) {
                        radialProgress2.o(true, 1.0f);
                        if (ri5Var.y) {
                            a = 6;
                        } else {
                            a = ri5Var.a();
                        }
                        ri5Var.b(a);
                    }
                } else {
                    ca7Var = messageObject;
                    f6 = f8;
                    if (gf4.H(i8).U(ri5Var.x)) {
                        ri5Var.b(3);
                    } else {
                        ri5Var.b(ri5Var.a());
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
                messageObject = ca7Var;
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
                this.l.c(canvas, td2Var2, i13, i14, 1.0f, td2Var2.Yc);
                canvas2 = canvas;
                td2Var = td2Var2;
                canvas2.restore();
                canvas2.restore();
                td2Var.invalidate();
            } else {
                td2Var = td2Var2;
            }
            int i15 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i15 >= size3) {
                    break;
                }
                ri5 ri5Var2 = (ri5) arrayList.get(i15);
                if (ri5Var2.N != null) {
                    float M = am.M(11.4f) + ri5Var2.N.c;
                    float M2 = am.M(17.0f);
                    float M3 = am.M(5.0f);
                    float f22 = this.d + ri5Var2.a + M3;
                    float f23 = this.e + ri5Var2.b + M3;
                    rectF.set(f22, f23, M + f22, f23 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (am.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f24 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f24, f24, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f21;
                        d(canvas2, f5);
                        canvas2.drawColor(jwb.r1(1.0f, 1073741824));
                        ri5Var2.N.c(this.d + ri5Var2.a + M3 + am.M(5.66f), f24 + this.e + ri5Var2.b + M3, 1.0f, -1, canvas2);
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
                float M4 = am.M(28.0f) + this.q.c;
                float M5 = am.M(32.0f);
                float f25 = this.d;
                float f26 = this.g;
                float y = kq1.y(f26, M4, 2.0f, f25);
                f = 5.66f;
                float f27 = this.e;
                f2 = 11.32f;
                float f28 = this.h;
                f3 = 5.0f;
                rectF.set(y, kq1.y(f28, M5, 2.0f, f27), ah4.e(f26, M4, 2.0f, f25), ah4.e(f28, M5, 2.0f, f27));
                this.t.rewind();
                float f29 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a2, a2, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f20;
                d(canvas2, f4);
                canvas2.drawColor(jwb.r1(f4, 1342177280));
                this.q.c(am.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (td2Var.getDelegate() != null && td2Var.getDelegate().o1(td2Var, 5)) {
                    pg6 pg6Var = this.k;
                    if (pg6Var == null) {
                        pg6 pg6Var2 = new pg6();
                        this.k = pg6Var2;
                        pg6Var2.setCallback(td2Var);
                        this.k.g(jwb.r1(0.1f, -1), jwb.r1(0.3f, -1), jwb.r1(0.35f, -1), jwb.r1(0.8f, -1));
                        pg6 pg6Var3 = this.k;
                        pg6Var3.D = true;
                        pg6Var3.x.setStrokeWidth(am.O(1.25f));
                    } else if (pg6Var.c() || this.k.d()) {
                        pg6 pg6Var4 = this.k;
                        pg6Var4.b = -1L;
                        pg6Var4.c = -1L;
                    }
                } else {
                    pg6 pg6Var5 = this.k;
                    if (pg6Var5 != null && !pg6Var5.d() && !this.k.c()) {
                        this.k.a();
                    }
                }
                pg6 pg6Var6 = this.k;
                if (pg6Var6 != null) {
                    pg6Var6.e(rectF);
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
                float timeAlpha = td2Var.getTimeAlpha() * (1.0f - f4);
                float M6 = am.M(f2) + this.r.c;
                float M7 = am.M(17.0f);
                float M8 = am.M(f3);
                float f30 = this.d + this.g;
                float f31 = this.e + M8;
                rectF.set((f30 - M6) - M8, f31, f30 - M8, f31 + M7);
                this.t.rewind();
                float f32 = M7 / 2.0f;
                this.t.addRoundRect(rectF, f32, f32, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.t);
                canvas2.drawColor(jwb.r1(timeAlpha, 1073741824));
                this.r.c(am.M(f) + (((this.d + this.g) - M6) - M8), f32 + this.e + M8, timeAlpha, -1, canvas2);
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
            td2 td2Var = this.a;
            if (td2Var.getMessageObject() != null) {
                i = td2Var.getMessageObject().f1();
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
                ri5 ri5Var = (ri5) arrayList.get(i8);
                if (ri5Var.f.D() && ri5Var.f.n() != null) {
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
                    ri5 ri5Var2 = (ri5) arrayList.get(i10);
                    ri5Var2.f.i0(ri5Var2.a, ri5Var2.b, ri5Var2.c - i2, ri5Var2.d - i3);
                    ri5Var2.f.h(canvas2, null);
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

    public final ri5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                if (((ri5) arrayList.get(i)).f.H(f, f2)) {
                    return (ri5) arrayList.get(i);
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
            pxa pxaVar = this.l;
            if (pxaVar != null) {
                pxaVar.a(this.a);
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.c;
                if (i < arrayList.size()) {
                    ri5 ri5Var = (ri5) arrayList.get(i);
                    if (ri5Var.O) {
                        ri5Var.O = false;
                        ri5Var.f.K();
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
        ri5 ri5Var;
        td2 td2Var;
        boolean z2;
        boolean z3;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            ri5 e = e(x, y);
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
            ri5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.I;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    ri5Var = this.o;
                    if (ri5Var != null && ri5Var == e2) {
                        td2Var = this.a;
                        if (td2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            ca7 messageObject = td2Var.getMessageObject();
                            if (!this.p && z && e2.I.i.q == 3 && messageObject != null) {
                                if (messageObject.o4()) {
                                    ifa.B(messageObject.K1).f(messageObject);
                                }
                            } else {
                                nd2 delegate = td2Var.getDelegate();
                                ri5 ri5Var2 = this.o;
                                ImageReceiver imageReceiver = ri5Var2.f;
                                TLRPC.MessageExtendedMedia messageExtendedMedia = ri5Var2.G;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.T(td2Var, messageExtendedMedia);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            ri5Var = this.o;
            if (ri5Var != null) {
                td2Var = this.a;
                if (td2Var.getDelegate() != null) {
                    ca7 messageObject2 = td2Var.getMessageObject();
                    if (!this.p) {
                    }
                    nd2 delegate2 = td2Var.getDelegate();
                    ri5 ri5Var22 = this.o;
                    ImageReceiver imageReceiver2 = ri5Var22.f;
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = ri5Var22.G;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.T(td2Var, messageExtendedMedia2);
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

    public final void h(defpackage.ca7 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si5.h(ca7):void");
    }

    public final void i(ca7 ca7Var) {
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
        td2 td2Var = this.a;
        boolean z6 = false;
        if (td2Var.jb <= 0 && (!td2Var.v1 || TextUtils.isEmpty(ca7Var.z))) {
            z = false;
        } else {
            z = true;
        }
        if ((td2Var.v1 || TextUtils.isEmpty(ca7Var.z)) && td2Var.N.p && !td2Var.z7) {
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
            if (am.R1()) {
                this.f = am.R0() - am.M(122.0f);
            } else {
                int min = Math.min(td2Var.getParentWidth(), am.q.y);
                if (td2Var.V(ca7Var)) {
                    i = 10;
                } else {
                    i = 0;
                }
                this.f = min - am.M(i + 64);
            }
            if (td2Var.d3()) {
                this.f -= am.M(52.0f);
            }
            f = 1.0f;
        }
        qi5 qi5Var = this.b;
        this.g = (int) ((qi5Var.d / 1000.0f) * f * this.f);
        this.h = (int) (qi5Var.g * qi5Var.i);
        this.i = false;
        int M = am.M(1.0f);
        int M2 = am.M(4.0f);
        char c = 2;
        if (uma.T0 > 2) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        int M3 = am.M(i2 - i3);
        int min2 = Math.min(am.M(3.0f), M3);
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            u97 u97Var = null;
            if (i10 >= arrayList.size()) {
                break;
            }
            ri5 ri5Var = (ri5) arrayList.get(i10);
            qi5 qi5Var2 = this.b;
            char c2 = c;
            TLRPC.MessageExtendedMedia messageExtendedMedia = ri5Var.G;
            boolean z7 = z6;
            ImageReceiver imageReceiver = ri5Var.f;
            if (messageExtendedMedia == null) {
                qi5Var2.getClass();
            } else {
                u97Var = (u97) qi5Var2.c.get(messageExtendedMedia);
            }
            if (u97Var == null) {
                z3 = z;
                z4 = z2;
                i4 = M;
            } else {
                float f4 = this.f;
                int i11 = (int) ((u97Var.o / f3) * f * f4);
                z3 = z;
                float f5 = u97Var.n;
                float f6 = this.b.i;
                int i12 = (int) (f5 * f6);
                int i13 = (int) (u97Var.f * f6);
                int i14 = (int) ((u97Var.e / f3) * f * f4);
                int i15 = u97Var.l;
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
                ri5Var.a = i11;
                ri5Var.b = i16;
                i4 = M;
                ri5Var.c = i11 + i18;
                ri5Var.d = i16 + i19;
                imageReceiver.i0(i11, i16, i18, i19);
                int i20 = u97Var.l;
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
                    if (ca7Var.P3()) {
                        i8 = M2;
                    } else {
                        i7 = M2;
                    }
                }
                if (!z3 && td2Var.E) {
                    if (ca7Var.P3()) {
                        i6 = min2;
                    } else {
                        i5 = min2;
                    }
                }
                imageReceiver.r0(i5, i6, i8, i7);
                float[] fArr = ri5Var.s;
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
                if (ca7Var != null && ca7Var.o4()) {
                    ri5Var.b(3);
                }
                if (!this.i && !ri5Var.h) {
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
            if (ca7Var == null) {
                tL_messageMediaPaidMedia = null;
            } else {
                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) ca7Var.k.media;
            }
            if (tL_messageMediaPaidMedia != null) {
                ysb ysbVar = new ysb(t7b.c1(z8, jh6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, am.o());
                this.q = ysbVar;
                if (ysbVar.c > this.g - am.M(30.0f)) {
                    this.q = new ysb(t7b.c1(false, jh6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, am.o());
                }
            }
        }
    }
}
