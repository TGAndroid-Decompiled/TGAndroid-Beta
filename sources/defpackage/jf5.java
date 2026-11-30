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
public final class jf5 {
    public int A;
    public int B;
    public boolean C;
    public final fc2 a;
    public hf5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final mm j;
    public dd6 k;
    public final gta l;
    public int m;
    public final w41 n;
    public if5 o;
    public boolean p;
    public mob q;
    public mob r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public jf5(fc2 fc2Var) {
        this.a = fc2Var;
        this.l = gta.e(fc2Var);
        this.j = new mm(fc2Var, 0L, 350L, v43.h);
        this.n = new w41(fc2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((if5) obj).f.R0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        fc2 fc2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        a77 a77Var;
        float f6;
        long[] jArr;
        vaa vaaVar;
        boolean z;
        int a;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z2 = this.i;
            mm mmVar = this.j;
            float d = mmVar.d(z2);
            float d2 = mmVar.d(this.i);
            fc2 fc2Var2 = this.a;
            a77 messageObject = fc2Var2.getMessageObject();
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
                if5 if5Var = (if5) arrayList.get(i);
                ImageReceiver imageReceiver = if5Var.f;
                RadialProgress2 radialProgress2 = if5Var.I;
                int i2 = this.d;
                int i3 = if5Var.a;
                int i4 = this.e;
                int i5 = if5Var.b;
                float f11 = d;
                float f12 = d2;
                imageReceiver.i0(i2 + i3, i4 + i5, if5Var.c - i3, if5Var.d - i5);
                imageReceiver.h(canvas2, null);
                if (imageReceiver.m() != null) {
                    imageReceiver.m().getClass();
                    if (!if5Var.E && if5Var.M != (max = Math.max(0, if5Var.L))) {
                        if5Var.M = max;
                        if5Var.N = new mob(hl.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f12 > 0.0f) {
                    float min = Math.min(this.d + if5Var.a, f7);
                    float min2 = Math.min(this.e + if5Var.b, f10);
                    f8 = Math.max(this.d + if5Var.c, f8);
                    f9 = Math.max(this.e + if5Var.d, f9);
                    RectF rectF2 = hl.P;
                    int i6 = this.d;
                    int i7 = this.e;
                    rectF2.set(if5Var.a + i6, if5Var.b + i7, i6 + if5Var.c, i7 + if5Var.d);
                    this.u.addRoundRect(rectF2, if5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.g(xrb.cf, xrb.df, xrb.ef, xrb.ff);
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
                    kba B = kba.B(i8);
                    long[] t = lp5.z().t(if5Var.H);
                    int e1 = messageObject.e1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        vaa vaaVar2 = null;
                        while (true) {
                            if (it.hasNext()) {
                                ArrayList arrayList2 = (ArrayList) it.next();
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    a77Var = messageObject;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < size) {
                                            Object obj = arrayList2.get(i9);
                                            int i10 = i9 + 1;
                                            vaa vaaVar3 = (vaa) obj;
                                            jArr = t;
                                            ArrayList arrayList3 = vaaVar3.z;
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
                                                        vaaVar2 = vaaVar3;
                                                        break;
                                                    }
                                                    size2 = i12;
                                                }
                                                if (vaaVar2 != null) {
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
                                    if (vaaVar2 != null) {
                                        break;
                                    }
                                    t = jArr;
                                    messageObject = a77Var;
                                    f8 = f6;
                                }
                            } else {
                                a77Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                        }
                        vaaVar = vaaVar2;
                    } else {
                        a77Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        vaaVar = null;
                    }
                    if (vaaVar != null && i >= 0 && i < vaaVar.z.size()) {
                        e1 = ((TLRPC.Message) vaaVar.z.get(i)).id;
                    }
                    if (B.c.indexOfKey(e1) < 0 && B.d.indexOfKey(e1) < 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (jArr == null && z) {
                        radialProgress2.o(true, 1.0f);
                        if (if5Var.y) {
                            a = 6;
                        } else {
                            a = if5Var.a();
                        }
                        if5Var.b(a);
                    }
                } else {
                    a77Var = messageObject;
                    f6 = f8;
                    if (zc4.H(i8).T(if5Var.x)) {
                        if5Var.b(3);
                    } else {
                        if5Var.b(if5Var.a());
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
                messageObject = a77Var;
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
                this.l.c(canvas, fc2Var2, i13, i14, 1.0f, fc2Var2.Uc);
                canvas2 = canvas;
                fc2Var = fc2Var2;
                canvas2.restore();
                canvas2.restore();
                fc2Var.invalidate();
            } else {
                fc2Var = fc2Var2;
            }
            int i15 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i15 >= size3) {
                    break;
                }
                if5 if5Var2 = (if5) arrayList.get(i15);
                if (if5Var2.N != null) {
                    float M = hl.M(11.4f) + if5Var2.N.c;
                    float M2 = hl.M(17.0f);
                    float M3 = hl.M(5.0f);
                    float f22 = this.d + if5Var2.a + M3;
                    float f23 = this.e + if5Var2.b + M3;
                    rectF.set(f22, f23, M + f22, f23 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (hl.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f24 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f24, f24, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f21;
                        d(canvas2, f5);
                        canvas2.drawColor(xrb.p1(1.0f, 1073741824));
                        if5Var2.N.c(this.d + if5Var2.a + M3 + hl.M(5.66f), f24 + this.e + if5Var2.b + M3, 1.0f, -1, canvas2);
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
                float M4 = hl.M(28.0f) + this.q.c;
                float M5 = hl.M(32.0f);
                float f25 = this.d;
                float f26 = this.g;
                float z3 = dp1.z(f26, M4, 2.0f, f25);
                f = 5.66f;
                float f27 = this.e;
                f2 = 11.32f;
                float f28 = this.h;
                f3 = 5.0f;
                rectF.set(z3, dp1.z(f28, M5, 2.0f, f27), se4.e(f26, M4, 2.0f, f25), se4.e(f28, M5, 2.0f, f27));
                this.t.rewind();
                float f29 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a2, a2, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f20;
                d(canvas2, f4);
                canvas2.drawColor(xrb.p1(f4, 1342177280));
                this.q.c(hl.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (fc2Var.getDelegate() != null && fc2Var.getDelegate().k1(fc2Var, 5)) {
                    dd6 dd6Var = this.k;
                    if (dd6Var == null) {
                        dd6 dd6Var2 = new dd6();
                        this.k = dd6Var2;
                        dd6Var2.setCallback(fc2Var);
                        this.k.g(xrb.p1(0.1f, -1), xrb.p1(0.3f, -1), xrb.p1(0.35f, -1), xrb.p1(0.8f, -1));
                        dd6 dd6Var3 = this.k;
                        dd6Var3.D = true;
                        dd6Var3.x.setStrokeWidth(hl.O(1.25f));
                    } else if (dd6Var.c() || this.k.d()) {
                        dd6 dd6Var4 = this.k;
                        dd6Var4.b = -1L;
                        dd6Var4.c = -1L;
                    }
                } else {
                    dd6 dd6Var5 = this.k;
                    if (dd6Var5 != null && !dd6Var5.d() && !this.k.c()) {
                        this.k.a();
                    }
                }
                dd6 dd6Var6 = this.k;
                if (dd6Var6 != null) {
                    dd6Var6.e(rectF);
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
                float timeAlpha = fc2Var.getTimeAlpha() * (1.0f - f4);
                float M6 = hl.M(f2) + this.r.c;
                float M7 = hl.M(17.0f);
                float M8 = hl.M(f3);
                float f30 = this.d + this.g;
                float f31 = this.e + M8;
                rectF.set((f30 - M6) - M8, f31, f30 - M8, f31 + M7);
                this.t.rewind();
                float f32 = M7 / 2.0f;
                this.t.addRoundRect(rectF, f32, f32, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.t);
                canvas2.drawColor(xrb.p1(timeAlpha, 1073741824));
                this.r.c(hl.M(f) + (((this.d + this.g) - M6) - M8), f32 + this.e + M8, timeAlpha, -1, canvas2);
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
            fc2 fc2Var = this.a;
            if (fc2Var.getMessageObject() != null) {
                i = fc2Var.getMessageObject().e1();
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
                if5 if5Var = (if5) arrayList.get(i8);
                if (if5Var.f.D() && if5Var.f.n() != null) {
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
                    if5 if5Var2 = (if5) arrayList.get(i10);
                    if5Var2.f.i0(if5Var2.a, if5Var2.b, if5Var2.c - i2, if5Var2.d - i3);
                    if5Var2.f.h(canvas2, null);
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

    public final if5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                if (((if5) arrayList.get(i)).f.H(f, f2)) {
                    return (if5) arrayList.get(i);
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
            gta gtaVar = this.l;
            if (gtaVar != null) {
                gtaVar.a(this.a);
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.c;
                if (i < arrayList.size()) {
                    if5 if5Var = (if5) arrayList.get(i);
                    if (if5Var.O) {
                        if5Var.O = false;
                        if5Var.f.K();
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
        if5 if5Var;
        fc2 fc2Var;
        boolean z2;
        boolean z3;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            if5 e = e(x, y);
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
            if5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.I;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    if5Var = this.o;
                    if (if5Var != null && if5Var == e2) {
                        fc2Var = this.a;
                        if (fc2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            a77 messageObject = fc2Var.getMessageObject();
                            if (!this.p && z && e2.I.i.q == 3 && messageObject != null) {
                                if (messageObject.n4()) {
                                    kba.B(messageObject.K1).f(messageObject);
                                }
                            } else {
                                zb2 delegate = fc2Var.getDelegate();
                                if5 if5Var2 = this.o;
                                ImageReceiver imageReceiver = if5Var2.f;
                                TLRPC.MessageExtendedMedia messageExtendedMedia = if5Var2.G;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.U(fc2Var, messageExtendedMedia);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            if5Var = this.o;
            if (if5Var != null) {
                fc2Var = this.a;
                if (fc2Var.getDelegate() != null) {
                    a77 messageObject2 = fc2Var.getMessageObject();
                    if (!this.p) {
                    }
                    zb2 delegate2 = fc2Var.getDelegate();
                    if5 if5Var22 = this.o;
                    ImageReceiver imageReceiver2 = if5Var22.f;
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = if5Var22.G;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.U(fc2Var, messageExtendedMedia2);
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

    public final void h(defpackage.a77 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf5.h(a77):void");
    }

    public final void i(a77 a77Var) {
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
        fc2 fc2Var = this.a;
        boolean z6 = false;
        if (fc2Var.hb <= 0 && (!fc2Var.w1 || TextUtils.isEmpty(a77Var.z))) {
            z = false;
        } else {
            z = true;
        }
        if ((fc2Var.w1 || TextUtils.isEmpty(a77Var.z)) && fc2Var.O.p && !fc2Var.x7) {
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
            if (hl.P1()) {
                this.f = hl.Q0() - hl.M(122.0f);
            } else {
                int min = Math.min(fc2Var.getParentWidth(), hl.q.y);
                if (fc2Var.W(a77Var)) {
                    i = 10;
                } else {
                    i = 0;
                }
                this.f = min - hl.M(i + 64);
            }
            if (fc2Var.b3()) {
                this.f -= hl.M(52.0f);
            }
            f = 1.0f;
        }
        hf5 hf5Var = this.b;
        this.g = (int) ((hf5Var.d / 1000.0f) * f * this.f);
        this.h = (int) (hf5Var.g * hf5Var.i);
        this.i = false;
        int M = hl.M(1.0f);
        int M2 = hl.M(4.0f);
        char c = 2;
        if (qia.U0 > 2) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        int M3 = hl.M(i2 - i3);
        int min2 = Math.min(hl.M(3.0f), M3);
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            s67 s67Var = null;
            if (i10 >= arrayList.size()) {
                break;
            }
            if5 if5Var = (if5) arrayList.get(i10);
            hf5 hf5Var2 = this.b;
            char c2 = c;
            TLRPC.MessageExtendedMedia messageExtendedMedia = if5Var.G;
            boolean z7 = z6;
            ImageReceiver imageReceiver = if5Var.f;
            if (messageExtendedMedia == null) {
                hf5Var2.getClass();
            } else {
                s67Var = (s67) hf5Var2.c.get(messageExtendedMedia);
            }
            if (s67Var == null) {
                z3 = z;
                z4 = z2;
                i4 = M;
            } else {
                float f4 = this.f;
                int i11 = (int) ((s67Var.o / f3) * f * f4);
                z3 = z;
                float f5 = s67Var.n;
                float f6 = this.b.i;
                int i12 = (int) (f5 * f6);
                int i13 = (int) (s67Var.f * f6);
                int i14 = (int) ((s67Var.e / f3) * f * f4);
                int i15 = s67Var.l;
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
                if5Var.a = i11;
                if5Var.b = i16;
                i4 = M;
                if5Var.c = i11 + i18;
                if5Var.d = i16 + i19;
                imageReceiver.i0(i11, i16, i18, i19);
                int i20 = s67Var.l;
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
                    if (a77Var.O3()) {
                        i8 = M2;
                    } else {
                        i7 = M2;
                    }
                }
                if (!z3 && fc2Var.F) {
                    if (a77Var.O3()) {
                        i6 = min2;
                    } else {
                        i5 = min2;
                    }
                }
                imageReceiver.r0(i5, i6, i8, i7);
                float[] fArr = if5Var.s;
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
                if (a77Var != null && a77Var.n4()) {
                    if5Var.b(3);
                }
                if (!this.i && !if5Var.h) {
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
            if (a77Var == null) {
                tL_messageMediaPaidMedia = null;
            } else {
                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) a77Var.k.media;
            }
            if (tL_messageMediaPaidMedia != null) {
                mob mobVar = new mob(h3b.a1(z8, xd6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, hl.o());
                this.q = mobVar;
                if (mobVar.c > this.g - hl.M(30.0f)) {
                    this.q = new mob(h3b.a1(false, xd6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, hl.o());
                }
            }
        }
    }
}
