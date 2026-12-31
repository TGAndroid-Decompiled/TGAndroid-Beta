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
public final class tz1 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public jr1 I;
    public mo6 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final ro1 f;
    public cd4 h;
    public final bd4 n;
    public wu1 r;
    public z77 s;
    public long w;
    public boolean x;
    public String y;

    public tz1(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new ro1(this, (byte) 22);
        this.n = new Object();
        this.a = oia.c1;
    }

    public final void a(z77 z77Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        tc4 tc4Var;
        z77 z77Var2 = z77Var;
        if (z77Var2 != null && z77.E0(z77Var2.k) == this.w) {
            jArr = g(z77Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = z77Var2.k.grouped_id;
        boolean z2 = true;
        bm6 bm6Var = this.r.U6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < bm6Var.m(); i2++) {
            u77 u77Var = (u77) bm6Var.n(i2);
            if (!u77Var.d.isEmpty() && ((z77) u77Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(u77Var));
            }
        }
        iqb O0 = gg7.w1(this.r.getCurrentAccount()).O0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (O0 != null && !O0.min) {
            j2 = O0.access_hash;
        }
        String str4 = this.y;
        yz0 yz0Var = this.r.Rb;
        if (yz0Var != null) {
            tc4Var = yz0Var.a(i, j);
        } else {
            tc4Var = null;
        }
        vc4 vc4Var = new vc4(j3, j2, i, str, str2, str4, tc4Var, sc4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            vc4Var.k = this.w;
            vc4Var.l = z77Var2.j1();
        }
        if (!z) {
            z77Var2 = null;
        }
        this.s = z77Var2;
        cd4 cd4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.B0() || !PhotoViewer.q0().W0())) {
            z2 = false;
        }
        cd4Var.a(vc4Var, equals, z2);
        sc4.c(this.r.getCurrentAccount(), vc4Var, str3);
        h(100L);
    }

    public final void b(final z77 z77Var, String str) {
        boolean z;
        if (str != null && j4h.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = twh.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            bd4 bd4Var = this.n;
            if (str != null && str.equals(bd4Var.a) && uptimeMillis - bd4Var.b < 1000) {
                return;
            }
            bd4Var.a = str;
            bd4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = j4h.C(Uri.parse(str)).toString();
                oj3 oj3Var = sc4.h;
                Runnable runnable = new Runnable(this) {
                    public final tz1 b;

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
                oj3Var.b = str;
                oj3Var.c = runnable;
            } else if ("external".equals(b)) {
                oj3 oj3Var2 = sc4.h;
                Runnable runnable2 = new Runnable(this) {
                    public final tz1 b;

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
                oj3Var2.b = str;
                oj3Var2.c = runnable2;
            } else {
                a(z77Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(wu1 wu1Var, long j, ViewGroup viewGroup, jr1 jr1Var) {
        String str;
        this.r = wu1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = jr1Var;
        this.h = new cd4(new lq3((byte) 27), new wb3(sc4.i(wu1Var.getCurrentAccount()), (byte) 1));
        boolean V = gd2.V(wu1Var.e);
        this.x = V;
        boolean z = wu1Var.z4;
        boolean v = iif.v(wu1Var.h());
        if (j == zhf.h(wu1Var.getCurrentAccount()).e()) {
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
            this.J = new mo6(wu1Var.getCurrentAccount(), this.y);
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
        tc4 tc4Var;
        float f;
        hc2 hc2Var;
        z77 z77Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long j1;
        u77 u77Var;
        hc2 hc2Var2;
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
        hc2 hc2Var3;
        long j12;
        if (this.H != null && this.I != null && this.J != null) {
            wu1 wu1Var = this.r;
            hc2 hc2Var4 = null;
            if (wu1Var.Rb != null) {
                int currentAccount = wu1Var.getCurrentAccount();
                wu1 wu1Var2 = this.r;
                yz0 yz0Var = wu1Var2.Rb;
                if (sc4.a.a.get(Integer.valueOf(currentAccount)) != wu1Var2 || sc4.c > yz0Var.b) {
                    this.r.Rb = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.I.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.I.getChildAt(i8);
                if (childAt instanceof hc2) {
                    hc2Var = (hc2) childAt;
                } else {
                    hc2Var = hc2Var4;
                }
                if (hc2Var != null) {
                    z77Var = hc2Var.getMessageObject();
                } else {
                    z77Var = hc2Var4;
                }
                if (z77Var != null && z77.E0(z77Var.k) == this.w) {
                    jArr = g(z77Var);
                } else {
                    jArr = hc2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.H;
                    RectF rectF = this.d;
                    if (xrf.c(childAt, viewGroup, rectF)) {
                        long j = z77Var.k.grouped_id;
                        int i9 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i9 != 0) {
                            view = childAt;
                            j1 = j;
                            f2 = 0.0f;
                            b = 1;
                        } else {
                            f2 = 0.0f;
                            view = childAt;
                            b = 1;
                            j1 = z77Var.j1();
                        }
                        sz1 sz1Var = (sz1) longSparseArray2.get(j1);
                        if (sz1Var == null) {
                            if (i9 != 0) {
                                j12 = j;
                            } else {
                                j12 = z77Var.j1();
                            }
                            sz1 sz1Var2 = new sz1();
                            longSparseArray2.put(j12, sz1Var2);
                            sz1Var2.a.set(rectF);
                            sz1Var2.c = j;
                            sz1Var2.d = jArr[c];
                            sz1Var2.e = z77Var.j1();
                            sz1Var = sz1Var2;
                        }
                        HashMap hashMap = sz1Var.j;
                        sz1Var.a.union(rectF);
                        sz1Var.f = (int) Math.min(sz1Var.f, jArr[b]);
                        u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
                        r77 currentPosition = hc2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (sz1Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                bm6 bm6Var = this.r.U6;
                                int i10 = 0;
                                while (i10 < bm6Var.m()) {
                                    u77 u77Var4 = (u77) bm6Var.n(i10);
                                    if (!arrayList.contains(u77Var4) && !u77Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        hc2Var3 = hc2Var;
                                        if (((z77) u77Var4.d.get(0)).k.grouped_id == sz1Var.c) {
                                            arrayList.add(u77Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        hc2Var3 = hc2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    hc2Var = hc2Var3;
                                }
                                i = childCount;
                                hc2Var2 = hc2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                sz1Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new q01(this, b));
                                    sz1Var.f = Math.min(sz1Var.f, d((u77) arrayList.get(0)));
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
                                        int length = sz1Var.i.length;
                                        hashMap.put(u77Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = u77Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            u77Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(sz1Var.i, length + 1);
                                            sz1Var.i = copyOf;
                                            z77 z77Var2 = (z77) u77Var5.d.get(0);
                                            if (!z77Var2.i3() && !z77Var2.W3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize y = le4.y(z77Var2.p0, pm.b1(false), false, null, false);
                                                if (y != null && (i5 = y.w) > 0 && (i6 = y.h) > 0) {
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
                                            float[] fArr2 = sz1Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                sz1Var.i = Arrays.copyOf(fArr2, i16 + 1);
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
                                                    float[] fArr3 = sz1Var.i;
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
                                hc2Var2 = hc2Var;
                            }
                            if (u77Var != null) {
                                u77Var2 = u77Var;
                            } else {
                                int j13 = z77Var.j1();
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
                                            if (((z77) obj6).j1() == j13) {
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
                                ImageReceiver photoImage = hc2Var2.getPhotoImage();
                                if (!u77Var2.i && !z77Var.i3() && !z77Var.W3() && photoImage.R0 > f2 && photoImage.P0 >= f2 && photoImage.w() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.P0;
                                }
                                RectF rectF2 = sz1Var.b;
                                float f12 = rectF.left;
                                float f13 = rectF.right;
                                if (z) {
                                    f3 = photoImage.R0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f12, f11, f13, f3);
                                int i24 = sz1Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                sz1Var.g = Math.min(i24, intValue + b2);
                                int i25 = sz1Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                sz1Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            hc2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                hc2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                sz1 sz1Var3 = (sz1) longSparseArray2.valueAt(i26);
                int i27 = sz1Var3.h;
                RectF rectF3 = sz1Var3.a;
                if (i27 >= 0) {
                    float f14 = rectF3.top;
                    float f15 = rectF3.bottom;
                    RectF rectF4 = sz1Var3.b;
                    float f16 = rectF4.top;
                    float f17 = rectF4.bottom;
                    float[] fArr4 = sz1Var3.i;
                    int i28 = sz1Var3.g;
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
                long j2 = sz1Var3.d;
                int i30 = sz1Var3.f;
                long j3 = sz1Var3.c;
                float f21 = rectF3.top;
                float f22 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f23 = rectF5.top;
                float f24 = rectF5.bottom;
                yz0 yz0Var2 = this.r.Rb;
                if (yz0Var2 != null) {
                    tc4Var = yz0Var2.a(i30, j3);
                } else {
                    tc4Var = null;
                }
                uc4 a = twh.a(j2, i30, j3, f21, f22, f23, f24, tc4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = sz1Var3.e;
                    }
                    arrayList5.add(a);
                }
                i26++;
                longSparseArray2 = longSparseArray;
            }
            ((ad4) this.J.c).d(arrayList5);
            if (this.a) {
                invalidate();
            }
        }
    }

    public final void f() {
        mo6 mo6Var = this.J;
        if (mo6Var != null) {
            ((ad4) mo6Var.c).e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.z77 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz1.g(z77):long[]");
    }

    public final void h(long j) {
        if (this.L) {
            return;
        }
        this.L = true;
        pm.i3(this.f, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.M = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
        this.M.addOnGlobalLayoutListener(this);
        this.M.addOnScrollChangedListener(this);
        h(100L);
    }

    @Override
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.M;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.M.removeOnPreDrawListener(this);
            this.M.removeOnGlobalLayoutListener(this);
            this.M.removeOnScrollChangedListener(this);
        }
        this.M = null;
        pm.r(this.f);
        this.L = false;
        mo6 mo6Var = this.J;
        if (mo6Var != null) {
            ((ad4) mo6Var.c).b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, ave.Am);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((sz1) longSparseArray.valueAt(i)).a, ave.Bm);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void onGlobalLayout() {
        this.K = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.b;
        this.c.set(rectF.left, rectF.top, getMeasuredWidth() - rectF.right, getMeasuredHeight() - rectF.bottom);
    }

    @Override
    public final boolean onPreDraw() {
        if (this.K) {
            e();
            this.K = false;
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
        this.K = true;
    }
}
