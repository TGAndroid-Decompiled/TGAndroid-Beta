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
public final class jp5 {
    public int A;
    public int B;
    public boolean C;
    public final wf2 a;
    public hp5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final go j;
    public wn6 k;
    public final q8b l;
    public int m;
    public final p71 n;
    public ip5 o;
    public boolean p;
    public eod q;
    public eod r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public jp5(wf2 wf2Var) {
        this.a = wf2Var;
        this.l = q8b.e(wf2Var);
        this.j = new go(wf2Var, 0L, 350L, d93.h);
        this.n = new p71(wf2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((ip5) obj).f.U0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        wf2 wf2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        vh7 vh7Var;
        float f6;
        long[] jArr;
        ipa ipaVar;
        boolean z;
        int a;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z2 = this.i;
            go goVar = this.j;
            float e = goVar.e(z2);
            float e2 = goVar.e(this.i);
            wf2 wf2Var2 = this.a;
            vh7 messageObject = wf2Var2.getMessageObject();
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
                ip5 ip5Var = (ip5) arrayList.get(i);
                ImageReceiver imageReceiver = ip5Var.f;
                RadialProgress2 radialProgress2 = ip5Var.L;
                int i2 = this.d;
                int i3 = ip5Var.a;
                int i4 = this.e;
                int i5 = ip5Var.b;
                float f11 = e;
                float f12 = e2;
                imageReceiver.h0(i2 + i3, i4 + i5, ip5Var.c - i3, ip5Var.d - i5);
                imageReceiver.g(canvas2);
                if (imageReceiver.l() != null) {
                    imageReceiver.l().getClass();
                    if (!ip5Var.H && ip5Var.P != (max = Math.max(0, ip5Var.O))) {
                        ip5Var.P = max;
                        ip5Var.Q = new eod(an.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f12 > 0.0f) {
                    float min = Math.min(this.d + ip5Var.a, f7);
                    float min2 = Math.min(this.e + ip5Var.b, f10);
                    f8 = Math.max(this.d + ip5Var.c, f8);
                    f9 = Math.max(this.e + ip5Var.d, f9);
                    RectF rectF2 = an.P;
                    int i6 = this.d;
                    int i7 = this.e;
                    rectF2.set(ip5Var.a + i6, ip5Var.b + i7, i6 + ip5Var.c, i7 + ip5Var.d);
                    this.u.addRoundRect(rectF2, ip5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.f(ord.We, ord.Xe, ord.Ye, ord.Ze);
                RectF rectF3 = radialProgress2.a;
                float f13 = imageReceiver.O0;
                float f14 = imageReceiver.Q0 / 2.0f;
                float f15 = radialProgress2.x;
                float f16 = f7;
                float f17 = f10;
                float f18 = imageReceiver.P0;
                float f19 = imageReceiver.R0 / 2.0f;
                rectF3.set((f14 - f15) + f13, (f19 - f15) + f18, f14 + f15 + f13, f19 + f15 + f18);
                boolean z4 = messageObject.z4();
                int i8 = messageObject.K1;
                if (z4) {
                    wpa B = wpa.B(i8);
                    long[] t = nz5.z().t(ip5Var.K);
                    int i1 = messageObject.i1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        ipa ipaVar2 = null;
                        while (true) {
                            if (it.hasNext()) {
                                ArrayList arrayList2 = (ArrayList) it.next();
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    vh7Var = messageObject;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < size) {
                                            Object obj = arrayList2.get(i9);
                                            int i10 = i9 + 1;
                                            ipa ipaVar3 = (ipa) obj;
                                            jArr = t;
                                            ArrayList arrayList3 = ipaVar3.z;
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
                                                    if (message != null && message.id == i1) {
                                                        ipaVar2 = ipaVar3;
                                                        break;
                                                    }
                                                    size2 = i12;
                                                }
                                                if (ipaVar2 != null) {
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
                                    if (ipaVar2 != null) {
                                        break;
                                    }
                                    t = jArr;
                                    messageObject = vh7Var;
                                    f8 = f6;
                                }
                            } else {
                                vh7Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                        }
                        ipaVar = ipaVar2;
                    } else {
                        vh7Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        ipaVar = null;
                    }
                    if (ipaVar != null && i >= 0 && i < ipaVar.z.size()) {
                        i1 = ((TLRPC.Message) ipaVar.z.get(i)).id;
                    }
                    if (B.c.indexOfKey(i1) < 0 && B.d.indexOfKey(i1) < 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (jArr == null && z) {
                        radialProgress2.n(true, 1.0f);
                        if (ip5Var.y) {
                            a = 6;
                        } else {
                            a = ip5Var.a();
                        }
                        ip5Var.b(a);
                    }
                } else {
                    vh7Var = messageObject;
                    f6 = f8;
                    if (hk4.I(i8).V(ip5Var.x)) {
                        ip5Var.b(3);
                    } else {
                        ip5Var.b(ip5Var.a());
                    }
                }
                canvas2.saveLayerAlpha(rectF3, (int) ((1.0f - f12) * 255.0f), 31);
                radialProgress2.draw(canvas2);
                canvas2.restore();
                i++;
                f10 = f17;
                e2 = f12;
                e = f11;
                f7 = f16;
                messageObject = vh7Var;
                f8 = f6;
            }
            float f20 = e;
            float f21 = e2;
            if (f21 > 0.0f) {
                canvas2.save();
                canvas2.clipPath(this.u);
                canvas2.translate(f7, f10);
                int i13 = (int) (f8 - f7);
                int i14 = (int) (f9 - f10);
                canvas2.saveLayerAlpha(0.0f, 0.0f, i13, i14, (int) (f21 * 255.0f), 31);
                this.l.c(canvas, wf2Var2, i13, i14, 1.0f, wf2Var2.rd);
                canvas2 = canvas;
                wf2Var = wf2Var2;
                canvas2.restore();
                canvas2.restore();
                wf2Var.invalidate();
            } else {
                wf2Var = wf2Var2;
            }
            int i15 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i15 >= size3) {
                    break;
                }
                ip5 ip5Var2 = (ip5) arrayList.get(i15);
                if (ip5Var2.Q != null) {
                    float M = an.M(11.4f) + ip5Var2.Q.c;
                    float M2 = an.M(17.0f);
                    float M3 = an.M(5.0f);
                    float f22 = this.d + ip5Var2.a + M3;
                    float f23 = this.e + ip5Var2.b + M3;
                    rectF.set(f22, f23, M + f22, f23 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (an.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f24 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f24, f24, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f21;
                        d(canvas2, f5);
                        canvas2.drawColor(ord.q1(1.0f, 1073741824));
                        ip5Var2.Q.c(this.d + ip5Var2.a + M3 + an.M(5.66f), f24 + this.e + ip5Var2.b + M3, 1.0f, -1, canvas2);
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
                float M4 = an.M(28.0f) + this.q.c;
                float M5 = an.M(32.0f);
                float f25 = this.d;
                float f26 = this.g;
                float x = xr1.x(f26, M4, 2.0f, f25);
                f = 5.66f;
                float f27 = this.e;
                f2 = 11.32f;
                float f28 = this.h;
                f3 = 5.0f;
                rectF.set(x, xr1.x(f28, M5, 2.0f, f27), kl4.x(f26, M4, 2.0f, f25), kl4.x(f28, M5, 2.0f, f27));
                this.t.rewind();
                float f29 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a2, a2, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f20;
                d(canvas2, f4);
                canvas2.drawColor(ord.q1(f4, 1342177280));
                this.q.c(an.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (wf2Var.getDelegate() != null && wf2Var.getDelegate().k1(wf2Var, 5)) {
                    wn6 wn6Var = this.k;
                    if (wn6Var == null) {
                        wn6 wn6Var2 = new wn6();
                        this.k = wn6Var2;
                        wn6Var2.setCallback(wf2Var);
                        this.k.h(ord.q1(0.1f, -1), ord.q1(0.3f, -1), ord.q1(0.35f, -1), ord.q1(0.8f, -1));
                        wn6 wn6Var3 = this.k;
                        wn6Var3.D = true;
                        wn6Var3.x.setStrokeWidth(an.O(1.25f));
                    } else if (wn6Var.c() || this.k.d()) {
                        wn6 wn6Var4 = this.k;
                        wn6Var4.b = -1L;
                        wn6Var4.c = -1L;
                    }
                } else {
                    wn6 wn6Var5 = this.k;
                    if (wn6Var5 != null && !wn6Var5.d() && !this.k.c()) {
                        this.k.a();
                    }
                }
                wn6 wn6Var6 = this.k;
                if (wn6Var6 != null) {
                    wn6Var6.f(rectF);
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
                float timeAlpha = wf2Var.getTimeAlpha() * (1.0f - f4);
                float M6 = an.M(f2) + this.r.c;
                float M7 = an.M(17.0f);
                float M8 = an.M(f3);
                float f30 = this.d + this.g;
                float f31 = this.e + M8;
                rectF.set((f30 - M6) - M8, f31, f30 - M8, f31 + M7);
                this.t.rewind();
                float f32 = M7 / 2.0f;
                this.t.addRoundRect(rectF, f32, f32, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.t);
                canvas2.drawColor(ord.q1(timeAlpha, 1073741824));
                this.r.c(an.M(f) + (((this.d + this.g) - M6) - M8), f32 + this.e + M8, timeAlpha, -1, canvas2);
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
            wf2 wf2Var = this.a;
            if (wf2Var.getMessageObject() != null) {
                i = wf2Var.getMessageObject().i1();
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
                ip5 ip5Var = (ip5) arrayList.get(i8);
                if (ip5Var.f.C() && ip5Var.f.m() != null) {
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
                    ip5 ip5Var2 = (ip5) arrayList.get(i10);
                    ip5Var2.f.h0(ip5Var2.a, ip5Var2.b, ip5Var2.c - i2, ip5Var2.d - i3);
                    ip5Var2.f.g(canvas2);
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

    public final ip5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                if (((ip5) arrayList.get(i)).f.G(f, f2)) {
                    return (ip5) arrayList.get(i);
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
            q8b q8bVar = this.l;
            if (q8bVar != null) {
                q8bVar.a(this.a);
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.c;
                if (i < arrayList.size()) {
                    ip5 ip5Var = (ip5) arrayList.get(i);
                    if (ip5Var.R) {
                        ip5Var.R = false;
                        ip5Var.f.J();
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
        ip5 ip5Var;
        wf2 wf2Var;
        boolean z2;
        boolean z3;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            ip5 e = e(x, y);
            this.o = e;
            if (e != null) {
                RadialProgress2 radialProgress2 = e.L;
                if (radialProgress2.i.q != 4 && radialProgress2.a.contains(x, y)) {
                    z3 = true;
                    this.p = z3;
                }
            }
            z3 = false;
            this.p = z3;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ip5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.L;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    ip5Var = this.o;
                    if (ip5Var != null && ip5Var == e2) {
                        wf2Var = this.a;
                        if (wf2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            vh7 messageObject = wf2Var.getMessageObject();
                            if (!this.p && z && e2.L.i.q == 3 && messageObject != null) {
                                if (messageObject.z4()) {
                                    wpa.B(messageObject.K1).f(messageObject);
                                }
                            } else {
                                pf2 delegate = wf2Var.getDelegate();
                                ip5 ip5Var2 = this.o;
                                ImageReceiver imageReceiver = ip5Var2.f;
                                TLRPC.MessageExtendedMedia messageExtendedMedia = ip5Var2.J;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.V(wf2Var, messageExtendedMedia);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            ip5Var = this.o;
            if (ip5Var != null) {
                wf2Var = this.a;
                if (wf2Var.getDelegate() != null) {
                    vh7 messageObject2 = wf2Var.getMessageObject();
                    if (!this.p) {
                    }
                    pf2 delegate2 = wf2Var.getDelegate();
                    ip5 ip5Var22 = this.o;
                    ImageReceiver imageReceiver2 = ip5Var22.f;
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = ip5Var22.J;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.V(wf2Var, messageExtendedMedia2);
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

    public final void h(defpackage.vh7 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp5.h(vh7):void");
    }

    public final void i(vh7 vh7Var) {
        boolean z;
        boolean z2;
        int i;
        int compactAvatarColumnWidth;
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
        wf2 wf2Var = this.a;
        boolean z6 = false;
        if (wf2Var.tb <= 0 && (!wf2Var.z1 || TextUtils.isEmpty(vh7Var.z))) {
            z = false;
        } else {
            z = true;
        }
        if ((wf2Var.z1 || TextUtils.isEmpty(vh7Var.z)) && wf2Var.R.p && !wf2Var.F7) {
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
            if (an.S1()) {
                this.f = an.S0() - an.M(122.0f);
            } else {
                int min = Math.min(wf2Var.getParentWidth(), an.q.y);
                if (wf2Var.R(vh7Var)) {
                    i = 10;
                } else {
                    i = 0;
                }
                this.f = min - an.M(i + 64);
            }
            boolean o3 = wf2Var.o3();
            int i10 = this.f;
            if (o3) {
                compactAvatarColumnWidth = i10 - an.M(52.0f);
                this.f = compactAvatarColumnWidth;
            } else {
                compactAvatarColumnWidth = i10 - wf2Var.getCompactAvatarColumnWidth();
                this.f = compactAvatarColumnWidth;
            }
            i9 = compactAvatarColumnWidth;
            f = 1.0f;
        }
        hp5 hp5Var = this.b;
        this.g = (int) ((hp5Var.d / 1000.0f) * f * i9);
        this.h = (int) (hp5Var.g * hp5Var.i);
        this.i = false;
        int M = an.M(1.0f);
        int M2 = an.M(4.0f);
        char c = 2;
        if (pxa.U0 > 2) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        int M3 = an.M(i2 - i3);
        int min2 = Math.min(an.M(3.0f), M3);
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            nh7 nh7Var = null;
            if (i11 >= arrayList.size()) {
                break;
            }
            ip5 ip5Var = (ip5) arrayList.get(i11);
            hp5 hp5Var2 = this.b;
            char c2 = c;
            TLRPC.MessageExtendedMedia messageExtendedMedia = ip5Var.J;
            boolean z7 = z6;
            ImageReceiver imageReceiver = ip5Var.f;
            if (messageExtendedMedia == null) {
                hp5Var2.getClass();
            } else {
                nh7Var = (nh7) hp5Var2.c.get(messageExtendedMedia);
            }
            if (nh7Var == null) {
                z3 = z;
                z4 = z2;
                i4 = M;
            } else {
                float f4 = this.f;
                int i12 = (int) ((nh7Var.o / f3) * f * f4);
                z3 = z;
                float f5 = nh7Var.n;
                float f6 = this.b.i;
                int i13 = (int) (f5 * f6);
                int i14 = (int) (nh7Var.f * f6);
                int i15 = (int) ((nh7Var.e / f3) * f * f4);
                int i16 = nh7Var.l;
                if ((i16 & 1) == 0) {
                    i12 += M;
                    i15 -= M;
                }
                if ((i16 & 4) == 0) {
                    i13 += M;
                    i14 -= M;
                }
                int i17 = i13;
                int i18 = i14;
                if ((i16 & 2) == 0) {
                    i15 -= M;
                }
                int i19 = i15;
                if ((i16 & 8) == 0) {
                    i18 -= M;
                }
                z4 = z2;
                int i20 = i18;
                ip5Var.a = i12;
                ip5Var.b = i17;
                i4 = M;
                ip5Var.c = i12 + i19;
                ip5Var.d = i17 + i20;
                imageReceiver.h0(i12, i17, i19, i20);
                int i21 = nh7Var.l;
                int i22 = i21 & 4;
                if (i22 != 0 && (i21 & 1) != 0 && !z3) {
                    i5 = M3;
                } else {
                    i5 = M2;
                }
                if (i22 != 0 && (i21 & 2) != 0 && !z3) {
                    i6 = M3;
                } else {
                    i6 = M2;
                }
                int i23 = i21 & 8;
                if (i23 != 0 && (i21 & 1) != 0 && !z4) {
                    i7 = M3;
                } else {
                    i7 = M2;
                }
                if (i23 != 0 && (i21 & 2) != 0 && !z4) {
                    i8 = M3;
                } else {
                    i8 = M2;
                }
                if (!z4) {
                    if (vh7Var.a4()) {
                        i8 = M2;
                    } else {
                        i7 = M2;
                    }
                }
                if (!z3 && wf2Var.H) {
                    if (vh7Var.a4()) {
                        i6 = min2;
                    } else {
                        i5 = min2;
                    }
                }
                imageReceiver.q0(i5, i6, i8, i7);
                float[] fArr = ip5Var.s;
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
                if (vh7Var.z4()) {
                    ip5Var.b(3);
                }
                if (!this.i && !ip5Var.h) {
                    z5 = z7 ? 1 : 0;
                } else {
                    z5 = true;
                }
                this.i = z5;
            }
            i11++;
            f2 = f3;
            c = c2;
            z6 = z7 ? 1 : 0;
            z = z3;
            M = i4;
            z2 = z4;
        }
        boolean z8 = z6;
        if (this.i && (tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) vh7Var.k.media) != null) {
            eod eodVar = new eod(wib.j1(z8, qo6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, an.o());
            this.q = eodVar;
            if (eodVar.c > this.g - an.M(30.0f)) {
                this.q = new eod(wib.j1(false, qo6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, an.o());
            }
        }
    }
}
