package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class t02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public wr1 F;
    public fd4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final bp1 f;
    public pd4 h;
    public final od4 n;
    public bw1 r;
    public e97 s;
    public long w;
    public boolean x;
    public String y;

    public t02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new bp1(this, (byte) 20);
        this.n = new Object();
        this.a = tla.b1;
    }

    public final void a(e97 e97Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        hd4 hd4Var;
        e97 e97Var2 = e97Var;
        if (e97Var2 != null && e97.B0(e97Var2.k) == this.w) {
            jArr = g(e97Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = e97Var2.k.grouped_id;
        boolean z2 = true;
        lm6 lm6Var = this.r.P6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < lm6Var.m(); i2++) {
            z87 z87Var = (z87) lm6Var.n(i2);
            if (!z87Var.d.isEmpty() && ((e97) z87Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(z87Var));
            }
        }
        TLRPC.Chat M0 = kh7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        sz0 sz0Var = this.r.Hb;
        if (sz0Var != null) {
            hd4Var = sz0Var.a(i, j);
        } else {
            hd4Var = null;
        }
        jd4 jd4Var = new jd4(j3, j2, i, str, str2, str4, hd4Var, gd4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            jd4Var.k = this.w;
            jd4Var.l = e97Var2.f1();
        }
        if (!z) {
            e97Var2 = null;
        }
        this.s = e97Var2;
        pd4 pd4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        pd4Var.a(jd4Var, equals, z2);
        gd4.c(this.r.getCurrentAccount(), jd4Var, str3);
        h(100L);
    }

    public final void b(final e97 e97Var, String str) {
        boolean z;
        if (str != null && l11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = nte.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            od4 od4Var = this.n;
            if (str != null && str.equals(od4Var.a) && uptimeMillis - od4Var.b < 1000) {
                return;
            }
            od4Var.a = str;
            od4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = l11.C(Uri.parse(str)).toString();
                aj2 aj2Var = gd4.g;
                Runnable runnable = new Runnable(this) {
                    public final t02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(e97Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(e97Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                aj2Var.b = str;
                aj2Var.c = runnable;
            } else if ("external".equals(b)) {
                aj2 aj2Var2 = gd4.g;
                Runnable runnable2 = new Runnable(this) {
                    public final t02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(e97Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(e97Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                aj2Var2.b = str;
                aj2Var2.c = runnable2;
            } else {
                a(e97Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(bw1 bw1Var, long j, ViewGroup viewGroup, wr1 wr1Var) {
        String str;
        this.r = bw1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = wr1Var;
        this.h = new pd4(new zt3((byte) 23), new ad4(gd4.i(bw1Var.getCurrentAccount()), (byte) 0));
        boolean V = ne2.V(bw1Var.e);
        this.x = V;
        boolean z = bw1Var.v4;
        boolean v = bjc.v(bw1Var.h());
        if (j == nic.h(bw1Var.getCurrentAccount()).e()) {
            str = "saved";
        } else if (j > 0) {
            if (v) {
                str = "bot";
            } else {
                str = "chat";
            }
        } else if (V) {
            str = "channel";
        } else if (z) {
            str = "discussion";
        } else {
            str = "group";
        }
        this.y = str;
        if (!str.equals("saved")) {
            this.G = new fd4(bw1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(z87 z87Var) {
        ArrayList arrayList = z87Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((e97) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        hd4 hd4Var;
        float f;
        ld2 ld2Var;
        e97 e97Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long f1;
        z87 z87Var;
        ld2 ld2Var2;
        z87 z87Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        z87 z87Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        ld2 ld2Var3;
        long f12;
        if (this.E != null && this.F != null && this.G != null) {
            bw1 bw1Var = this.r;
            ld2 ld2Var4 = null;
            if (bw1Var.Hb != null) {
                int currentAccount = bw1Var.getCurrentAccount();
                bw1 bw1Var2 = this.r;
                sz0 sz0Var = bw1Var2.Hb;
                if (((HashMap) gd4.a.a).get(Integer.valueOf(currentAccount)) != bw1Var2 || gd4.c > sz0Var.b) {
                    this.r.Hb = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.F.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.F.getChildAt(i8);
                if (childAt instanceof ld2) {
                    ld2Var = (ld2) childAt;
                } else {
                    ld2Var = ld2Var4;
                }
                if (ld2Var != null) {
                    e97Var = ld2Var.getMessageObject();
                } else {
                    e97Var = ld2Var4;
                }
                if (e97Var != null && e97.B0(e97Var.k) == this.w) {
                    jArr = g(e97Var);
                } else {
                    jArr = ld2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.E;
                    RectF rectF = this.d;
                    if (pqc.c(childAt, viewGroup, rectF)) {
                        long j = e97Var.k.grouped_id;
                        int i9 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i9 != 0) {
                            view = childAt;
                            f1 = j;
                            f2 = 0.0f;
                            b = 1;
                        } else {
                            f2 = 0.0f;
                            view = childAt;
                            b = 1;
                            f1 = e97Var.f1();
                        }
                        s02 s02Var = (s02) longSparseArray2.get(f1);
                        if (s02Var == null) {
                            if (i9 != 0) {
                                f12 = j;
                            } else {
                                f12 = e97Var.f1();
                            }
                            s02 s02Var2 = new s02();
                            longSparseArray2.put(f12, s02Var2);
                            s02Var2.a.set(rectF);
                            s02Var2.c = j;
                            s02Var2.d = jArr[c];
                            s02Var2.e = e97Var.f1();
                            s02Var = s02Var2;
                        }
                        HashMap hashMap = s02Var.j;
                        s02Var.a.union(rectF);
                        s02Var.f = (int) Math.min(s02Var.f, jArr[b]);
                        z87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
                        w87 currentPosition = ld2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (s02Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                lm6 lm6Var = this.r.P6;
                                int i10 = 0;
                                while (i10 < lm6Var.m()) {
                                    z87 z87Var4 = (z87) lm6Var.n(i10);
                                    if (!arrayList.contains(z87Var4) && !z87Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        ld2Var3 = ld2Var;
                                        if (((e97) z87Var4.d.get(0)).k.grouped_id == s02Var.c) {
                                            arrayList.add(z87Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        ld2Var3 = ld2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    ld2Var = ld2Var3;
                                }
                                i = childCount;
                                ld2Var2 = ld2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                s02Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new i01(this, b));
                                    s02Var.f = Math.min(s02Var.f, d((z87) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((z87) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((w87) obj2).s;
                                            if (f7 > f2) {
                                                f6 = f7;
                                            }
                                            size = i13;
                                        }
                                    }
                                    int size3 = arrayList.size();
                                    int i14 = 0;
                                    while (i14 < size3) {
                                        Object obj3 = arrayList.get(i14);
                                        i14++;
                                        z87 z87Var5 = (z87) obj3;
                                        int length = s02Var.i.length;
                                        hashMap.put(z87Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = z87Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            z87Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(s02Var.i, length + 1);
                                            s02Var.i = copyOf;
                                            e97 e97Var2 = (e97) z87Var5.d.get(0);
                                            if (!e97Var2.V2() && !e97Var2.J3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize x = ze4.x(e97Var2.p0, pl.Z0(false), false, null, false);
                                                if (x != null && (i5 = x.w) > 0 && (i6 = x.h) > 0) {
                                                    f5 = Math.min(1.0f, (i6 * 0.98280096f) / i5);
                                                } else {
                                                    f5 = 1.0f;
                                                }
                                                f4 = f5 * f6;
                                            } else {
                                                fArr = copyOf;
                                                i4 = i8;
                                                f4 = 100.0f;
                                            }
                                            fArr[length] = f4;
                                        } else {
                                            i3 = size3;
                                            z87Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((w87) obj4).d + length;
                                            float[] fArr2 = s02Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                s02Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                            }
                                            size4 = i17;
                                        }
                                        int size5 = arrayList3.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj5 = arrayList3.get(i18);
                                            i18++;
                                            w87 w87Var = (w87) obj5;
                                            int i19 = w87Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= w87Var.d) {
                                                    float[] fArr3 = s02Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = w87Var.f;
                                                    float f10 = w87Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - w87Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = z87Var3;
                                        i8 = i4;
                                    }
                                }
                                z87Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                z87Var = currentMessagesGroup;
                                i2 = i8;
                                ld2Var2 = ld2Var;
                            }
                            if (z87Var != null) {
                                z87Var2 = z87Var;
                            } else {
                                int f13 = e97Var.f1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z87 z87Var6 = (z87) it.next();
                                        ArrayList arrayList4 = z87Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((e97) obj6).f1() == f13) {
                                                z87Var2 = z87Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        z87Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (z87Var2 != null) {
                                num = (Integer) hashMap.get(z87Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || z87Var2.e.isEmpty())) {
                                ImageReceiver photoImage = ld2Var2.getPhotoImage();
                                if (!z87Var2.i && !e97Var.V2() && !e97Var.J3() && photoImage.O0 > f2 && photoImage.M0 >= f2 && photoImage.x() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.M0;
                                }
                                RectF rectF2 = s02Var.b;
                                float f14 = rectF.left;
                                float f15 = rectF.right;
                                if (z) {
                                    f3 = photoImage.O0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f14, f11, f15, f3);
                                int i24 = s02Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                s02Var.g = Math.min(i24, intValue + b2);
                                int i25 = s02Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                s02Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            ld2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                ld2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                s02 s02Var3 = (s02) longSparseArray2.valueAt(i26);
                int i27 = s02Var3.h;
                RectF rectF3 = s02Var3.a;
                if (i27 >= 0) {
                    float f16 = rectF3.top;
                    float f17 = rectF3.bottom;
                    RectF rectF4 = s02Var3.b;
                    float f18 = rectF4.top;
                    float f19 = rectF4.bottom;
                    float[] fArr4 = s02Var3.i;
                    int i28 = s02Var3.g;
                    longSparseArray = longSparseArray2;
                    float f20 = 0.0f;
                    float f21 = 0.0f;
                    float f22 = 0.0f;
                    for (int i29 = 0; i29 < fArr4.length; i29++) {
                        if (i29 < i28) {
                            f21 += fArr4[i29];
                        } else if (i29 > i27) {
                            f22 += fArr4[i29];
                        } else {
                            f20 += fArr4[i29];
                        }
                    }
                    if (f20 > 0.0f) {
                        f = (f19 - f18) / f20;
                    } else {
                        f = 0.0f;
                    }
                    float[] fArr5 = {Math.min(f16, f18 - (f21 * f)), Math.max(f17, (f22 * f) + f19)};
                    rectF3.top = fArr5[0];
                    rectF3.bottom = fArr5[1];
                } else {
                    longSparseArray = longSparseArray2;
                }
                long j2 = s02Var3.d;
                int i30 = s02Var3.f;
                long j3 = s02Var3.c;
                float f23 = rectF3.top;
                float f24 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f25 = rectF5.top;
                float f26 = rectF5.bottom;
                sz0 sz0Var2 = this.r.Hb;
                if (sz0Var2 != null) {
                    hd4Var = sz0Var2.a(i30, j3);
                } else {
                    hd4Var = null;
                }
                id4 a = nte.a(j2, i30, j3, f23, f24, f25, f26, hd4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = s02Var3.e;
                    }
                    arrayList5.add(a);
                }
                i26++;
                longSparseArray2 = longSparseArray;
            }
            this.G.a.d(arrayList5);
            if (this.a) {
                invalidate();
            }
        }
    }

    public final void f() {
        fd4 fd4Var = this.G;
        if (fd4Var != null) {
            fd4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.e97 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t02.g(e97):long[]");
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        pl.f3(this.f, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.J = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
        this.J.addOnGlobalLayoutListener(this);
        this.J.addOnScrollChangedListener(this);
        h(100L);
    }

    @Override
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.J;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.J.removeOnPreDrawListener(this);
            this.J.removeOnGlobalLayoutListener(this);
            this.J.removeOnScrollChangedListener(this);
        }
        this.J = null;
        pl.r(this.f);
        this.I = false;
        fd4 fd4Var = this.G;
        if (fd4Var != null) {
            fd4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, lvb.Im);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((s02) longSparseArray.valueAt(i)).a, lvb.Jm);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void onGlobalLayout() {
        this.H = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.b;
        this.c.set(rectF.left, rectF.top, getMeasuredWidth() - rectF.right, getMeasuredHeight() - rectF.bottom);
    }

    @Override
    public final boolean onPreDraw() {
        if (this.H) {
            e();
            this.H = false;
            if (this.e.size() > 0) {
                h(100L);
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void onScrollChanged() {
        this.H = true;
    }
}
