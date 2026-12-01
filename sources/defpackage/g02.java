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
public final class g02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public jr1 F;
    public ac4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final no1 f;
    public kc4 h;
    public final jc4 n;
    public ov1 r;
    public z77 s;
    public long w;
    public boolean x;
    public String y;

    public g02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new no1(this, (byte) 20);
        this.n = new Object();
        this.a = sja.c1;
    }

    public final void a(z77 z77Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        cc4 cc4Var;
        z77 z77Var2 = z77Var;
        if (z77Var2 != null && z77.B0(z77Var2.k) == this.w) {
            jArr = g(z77Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = z77Var2.k.grouped_id;
        boolean z2 = true;
        fl6 fl6Var = this.r.P6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < fl6Var.m(); i2++) {
            u77 u77Var = (u77) fl6Var.n(i2);
            if (!u77Var.d.isEmpty() && ((z77) u77Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(u77Var));
            }
        }
        TLRPC.Chat M0 = fg7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        fz0 fz0Var = this.r.Cb;
        if (fz0Var != null) {
            cc4Var = fz0Var.a(i, j);
        } else {
            cc4Var = null;
        }
        ec4 ec4Var = new ec4(j3, j2, i, str, str2, str4, cc4Var, bc4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            ec4Var.k = this.w;
            ec4Var.l = z77Var2.e1();
        }
        if (!z) {
            z77Var2 = null;
        }
        this.s = z77Var2;
        kc4 kc4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        kc4Var.a(ec4Var, equals, z2);
        bc4.c(this.r.getCurrentAccount(), ec4Var, str3);
        h(100L);
    }

    public final void b(final z77 z77Var, String str) {
        boolean z;
        if (str != null && y01.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = vqe.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            jc4 jc4Var = this.n;
            if (str != null && str.equals(jc4Var.a) && uptimeMillis - jc4Var.b < 1000) {
                return;
            }
            jc4Var.a = str;
            jc4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = y01.C(Uri.parse(str)).toString();
                ni2 ni2Var = bc4.g;
                Runnable runnable = new Runnable(this) {
                    public final g02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(z77Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(z77Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                ni2Var.b = str;
                ni2Var.c = runnable;
            } else if ("external".equals(b)) {
                ni2 ni2Var2 = bc4.g;
                Runnable runnable2 = new Runnable(this) {
                    public final g02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(z77Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(z77Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                ni2Var2.b = str;
                ni2Var2.c = runnable2;
            } else {
                a(z77Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(ov1 ov1Var, long j, ViewGroup viewGroup, jr1 jr1Var) {
        String str;
        this.r = ov1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = jr1Var;
        this.h = new kc4(new dt3((byte) 23), new vb4(bc4.i(ov1Var.getCurrentAccount()), (byte) 0));
        boolean V = ae2.V(ov1Var.e);
        this.x = V;
        boolean z = ov1Var.v4;
        boolean v = lgc.v(ov1Var.i());
        if (j == yfc.h(ov1Var.getCurrentAccount()).e()) {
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
            this.G = new ac4(ov1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(u77 u77Var) {
        ArrayList arrayList = u77Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((z77) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        cc4 cc4Var;
        float f;
        yc2 yc2Var;
        z77 z77Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long e1;
        u77 u77Var;
        yc2 yc2Var2;
        u77 u77Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        u77 u77Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        yc2 yc2Var3;
        long e12;
        if (this.E != null && this.F != null && this.G != null) {
            ov1 ov1Var = this.r;
            yc2 yc2Var4 = null;
            if (ov1Var.Cb != null) {
                int currentAccount = ov1Var.getCurrentAccount();
                ov1 ov1Var2 = this.r;
                fz0 fz0Var = ov1Var2.Cb;
                if (((HashMap) bc4.a.b).get(Integer.valueOf(currentAccount)) != ov1Var2 || bc4.c > fz0Var.b) {
                    this.r.Cb = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.F.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.F.getChildAt(i8);
                if (childAt instanceof yc2) {
                    yc2Var = (yc2) childAt;
                } else {
                    yc2Var = yc2Var4;
                }
                if (yc2Var != null) {
                    z77Var = yc2Var.getMessageObject();
                } else {
                    z77Var = yc2Var4;
                }
                if (z77Var != null && z77.B0(z77Var.k) == this.w) {
                    jArr = g(z77Var);
                } else {
                    jArr = yc2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.E;
                    RectF rectF = this.d;
                    if (xnc.c(childAt, viewGroup, rectF)) {
                        long j = z77Var.k.grouped_id;
                        int i9 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i9 != 0) {
                            view = childAt;
                            e1 = j;
                            f2 = 0.0f;
                            b = 1;
                        } else {
                            f2 = 0.0f;
                            view = childAt;
                            b = 1;
                            e1 = z77Var.e1();
                        }
                        f02 f02Var = (f02) longSparseArray2.get(e1);
                        if (f02Var == null) {
                            if (i9 != 0) {
                                e12 = j;
                            } else {
                                e12 = z77Var.e1();
                            }
                            f02 f02Var2 = new f02();
                            longSparseArray2.put(e12, f02Var2);
                            f02Var2.a.set(rectF);
                            f02Var2.c = j;
                            f02Var2.d = jArr[c];
                            f02Var2.e = z77Var.e1();
                            f02Var = f02Var2;
                        }
                        HashMap hashMap = f02Var.j;
                        f02Var.a.union(rectF);
                        f02Var.f = (int) Math.min(f02Var.f, jArr[b]);
                        u77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
                        r77 currentPosition = yc2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (f02Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                fl6 fl6Var = this.r.P6;
                                int i10 = 0;
                                while (i10 < fl6Var.m()) {
                                    u77 u77Var4 = (u77) fl6Var.n(i10);
                                    if (!arrayList.contains(u77Var4) && !u77Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        yc2Var3 = yc2Var;
                                        if (((z77) u77Var4.d.get(0)).k.grouped_id == f02Var.c) {
                                            arrayList.add(u77Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        yc2Var3 = yc2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    yc2Var = yc2Var3;
                                }
                                i = childCount;
                                yc2Var2 = yc2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                f02Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new vz0(this, b));
                                    f02Var.f = Math.min(f02Var.f, d((u77) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((u77) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((r77) obj2).s;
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
                                        u77 u77Var5 = (u77) obj3;
                                        int length = f02Var.i.length;
                                        hashMap.put(u77Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = u77Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            u77Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(f02Var.i, length + 1);
                                            f02Var.i = copyOf;
                                            z77 z77Var2 = (z77) u77Var5.d.get(0);
                                            if (!z77Var2.U2() && !z77Var2.I3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize x = ud4.x(z77Var2.p0, gl.Z0(false), false, null, false);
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
                                            u77Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((r77) obj4).d + length;
                                            float[] fArr2 = f02Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                f02Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                            }
                                            size4 = i17;
                                        }
                                        int size5 = arrayList3.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj5 = arrayList3.get(i18);
                                            i18++;
                                            r77 r77Var = (r77) obj5;
                                            int i19 = r77Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= r77Var.d) {
                                                    float[] fArr3 = f02Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = r77Var.f;
                                                    float f10 = r77Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - r77Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = u77Var3;
                                        i8 = i4;
                                    }
                                }
                                u77Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                u77Var = currentMessagesGroup;
                                i2 = i8;
                                yc2Var2 = yc2Var;
                            }
                            if (u77Var != null) {
                                u77Var2 = u77Var;
                            } else {
                                int e13 = z77Var.e1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        u77 u77Var6 = (u77) it.next();
                                        ArrayList arrayList4 = u77Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((z77) obj6).e1() == e13) {
                                                u77Var2 = u77Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        u77Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (u77Var2 != null) {
                                num = (Integer) hashMap.get(u77Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || u77Var2.e.isEmpty())) {
                                ImageReceiver photoImage = yc2Var2.getPhotoImage();
                                if (!u77Var2.i && !z77Var.U2() && !z77Var.I3() && photoImage.O0 > f2 && photoImage.M0 >= f2 && photoImage.x() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.M0;
                                }
                                RectF rectF2 = f02Var.b;
                                float f12 = rectF.left;
                                float f13 = rectF.right;
                                if (z) {
                                    f3 = photoImage.O0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f12, f11, f13, f3);
                                int i24 = f02Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                f02Var.g = Math.min(i24, intValue + b2);
                                int i25 = f02Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                f02Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            yc2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                yc2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                f02 f02Var3 = (f02) longSparseArray2.valueAt(i26);
                int i27 = f02Var3.h;
                RectF rectF3 = f02Var3.a;
                if (i27 >= 0) {
                    float f14 = rectF3.top;
                    float f15 = rectF3.bottom;
                    RectF rectF4 = f02Var3.b;
                    float f16 = rectF4.top;
                    float f17 = rectF4.bottom;
                    float[] fArr4 = f02Var3.i;
                    int i28 = f02Var3.g;
                    longSparseArray = longSparseArray2;
                    float f18 = 0.0f;
                    float f19 = 0.0f;
                    float f20 = 0.0f;
                    for (int i29 = 0; i29 < fArr4.length; i29++) {
                        if (i29 < i28) {
                            f19 += fArr4[i29];
                        } else if (i29 > i27) {
                            f20 += fArr4[i29];
                        } else {
                            f18 += fArr4[i29];
                        }
                    }
                    if (f18 > 0.0f) {
                        f = (f17 - f16) / f18;
                    } else {
                        f = 0.0f;
                    }
                    float[] fArr5 = {Math.min(f14, f16 - (f19 * f)), Math.max(f15, (f20 * f) + f17)};
                    rectF3.top = fArr5[0];
                    rectF3.bottom = fArr5[1];
                } else {
                    longSparseArray = longSparseArray2;
                }
                long j2 = f02Var3.d;
                int i30 = f02Var3.f;
                long j3 = f02Var3.c;
                float f21 = rectF3.top;
                float f22 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f23 = rectF5.top;
                float f24 = rectF5.bottom;
                fz0 fz0Var2 = this.r.Cb;
                if (fz0Var2 != null) {
                    cc4Var = fz0Var2.a(i30, j3);
                } else {
                    cc4Var = null;
                }
                dc4 a = vqe.a(j2, i30, j3, f21, f22, f23, f24, cc4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = f02Var3.e;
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
        ac4 ac4Var = this.G;
        if (ac4Var != null) {
            ac4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.z77 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g02.g(z77):long[]");
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        gl.e3(this.f, j);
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
        gl.r(this.f);
        this.I = false;
        ac4 ac4Var = this.G;
        if (ac4Var != null) {
            ac4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, zsb.Im);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((f02) longSparseArray.valueAt(i)).a, zsb.Jm);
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
