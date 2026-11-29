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
public final class r02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public wr1 F;
    public gb4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final zo1 f;
    public qb4 h;
    public final pb4 n;
    public zv1 r;
    public s67 s;
    public long w;
    public boolean x;
    public String y;

    public r02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new zo1(this, (byte) 20);
        this.n = new Object();
        this.a = rha.c1;
    }

    public final void a(s67 s67Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        ib4 ib4Var;
        s67 s67Var2 = s67Var;
        if (s67Var2 != null && s67.B0(s67Var2.k) == this.w) {
            jArr = g(s67Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = s67Var2.k.grouped_id;
        boolean z2 = true;
        zj6 zj6Var = this.r.P6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < zj6Var.m(); i2++) {
            n67 n67Var = (n67) zj6Var.n(i2);
            if (!n67Var.d.isEmpty() && ((s67) n67Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(n67Var));
            }
        }
        TLRPC.Chat N0 = ye7.t1(this.r.getCurrentAccount()).N0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (N0 != null && !N0.min) {
            j2 = N0.access_hash;
        }
        String str4 = this.y;
        tz0 tz0Var = this.r.zb;
        if (tz0Var != null) {
            ib4Var = tz0Var.a(i, j);
        } else {
            ib4Var = null;
        }
        kb4 kb4Var = new kb4(j3, j2, i, str, str2, str4, ib4Var, hb4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            kb4Var.k = this.w;
            kb4Var.l = s67Var2.e1();
        }
        if (!z) {
            s67Var2 = null;
        }
        this.s = s67Var2;
        qb4 qb4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        qb4Var.a(kb4Var, equals, z2);
        hb4.c(this.r.getCurrentAccount(), kb4Var, str3);
        h(100L);
    }

    public final void b(final s67 s67Var, String str) {
        boolean z;
        if (str != null && m11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = ioe.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            pb4 pb4Var = this.n;
            if (str != null && str.equals(pb4Var.a) && uptimeMillis - pb4Var.b < 1000) {
                return;
            }
            pb4Var.a = str;
            pb4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = m11.C(Uri.parse(str)).toString();
                si2 si2Var = hb4.g;
                Runnable runnable = new Runnable(this) {
                    public final r02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(s67Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(s67Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                si2Var.b = str;
                si2Var.c = runnable;
            } else if ("external".equals(b)) {
                si2 si2Var2 = hb4.g;
                Runnable runnable2 = new Runnable(this) {
                    public final r02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(s67Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(s67Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                si2Var2.b = str;
                si2Var2.c = runnable2;
            } else {
                a(s67Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(zv1 zv1Var, long j, ViewGroup viewGroup, wr1 wr1Var) {
        String str;
        this.r = zv1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = wr1Var;
        this.h = new qb4(new et3((byte) 23), new bb4(hb4.i(zv1Var.getCurrentAccount()), (byte) 0));
        boolean V = de2.V(zv1Var.e);
        this.x = V;
        boolean z = zv1Var.v4;
        boolean v = nec.v(zv1Var.i());
        if (j == aec.h(zv1Var.getCurrentAccount()).e()) {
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
            this.G = new gb4(zv1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(n67 n67Var) {
        ArrayList arrayList = n67Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((s67) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        ib4 ib4Var;
        float f;
        bd2 bd2Var;
        s67 s67Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long e1;
        n67 n67Var;
        bd2 bd2Var2;
        n67 n67Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        n67 n67Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        bd2 bd2Var3;
        long e12;
        if (this.E != null && this.F != null && this.G != null) {
            zv1 zv1Var = this.r;
            bd2 bd2Var4 = null;
            if (zv1Var.zb != null) {
                int currentAccount = zv1Var.getCurrentAccount();
                zv1 zv1Var2 = this.r;
                tz0 tz0Var = zv1Var2.zb;
                if (((HashMap) hb4.a.a).get(Integer.valueOf(currentAccount)) != zv1Var2 || hb4.c > tz0Var.b) {
                    this.r.zb = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.F.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.F.getChildAt(i8);
                if (childAt instanceof bd2) {
                    bd2Var = (bd2) childAt;
                } else {
                    bd2Var = bd2Var4;
                }
                if (bd2Var != null) {
                    s67Var = bd2Var.getMessageObject();
                } else {
                    s67Var = bd2Var4;
                }
                if (s67Var != null && s67.B0(s67Var.k) == this.w) {
                    jArr = g(s67Var);
                } else {
                    jArr = bd2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.E;
                    RectF rectF = this.d;
                    if (amc.c(childAt, viewGroup, rectF)) {
                        long j = s67Var.k.grouped_id;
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
                            e1 = s67Var.e1();
                        }
                        q02 q02Var = (q02) longSparseArray2.get(e1);
                        if (q02Var == null) {
                            if (i9 != 0) {
                                e12 = j;
                            } else {
                                e12 = s67Var.e1();
                            }
                            q02 q02Var2 = new q02();
                            longSparseArray2.put(e12, q02Var2);
                            q02Var2.a.set(rectF);
                            q02Var2.c = j;
                            q02Var2.d = jArr[c];
                            q02Var2.e = s67Var.e1();
                            q02Var = q02Var2;
                        }
                        HashMap hashMap = q02Var.j;
                        q02Var.a.union(rectF);
                        q02Var.f = (int) Math.min(q02Var.f, jArr[b]);
                        n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
                        k67 currentPosition = bd2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (q02Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                zj6 zj6Var = this.r.P6;
                                int i10 = 0;
                                while (i10 < zj6Var.m()) {
                                    n67 n67Var4 = (n67) zj6Var.n(i10);
                                    if (!arrayList.contains(n67Var4) && !n67Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        bd2Var3 = bd2Var;
                                        if (((s67) n67Var4.d.get(0)).k.grouped_id == q02Var.c) {
                                            arrayList.add(n67Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        bd2Var3 = bd2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    bd2Var = bd2Var3;
                                }
                                i = childCount;
                                bd2Var2 = bd2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                q02Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new j01(this, b));
                                    q02Var.f = Math.min(q02Var.f, d((n67) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((n67) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((k67) obj2).s;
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
                                        n67 n67Var5 = (n67) obj3;
                                        int length = q02Var.i.length;
                                        hashMap.put(n67Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = n67Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            n67Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(q02Var.i, length + 1);
                                            q02Var.i = copyOf;
                                            s67 s67Var2 = (s67) n67Var5.d.get(0);
                                            if (!s67Var2.U2() && !s67Var2.I3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize w = ad4.w(s67Var2.p0, hm.Y0(false), false, null, false);
                                                if (w != null && (i5 = w.w) > 0 && (i6 = w.h) > 0) {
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
                                            n67Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((k67) obj4).d + length;
                                            float[] fArr2 = q02Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                q02Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                            }
                                            size4 = i17;
                                        }
                                        int size5 = arrayList3.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj5 = arrayList3.get(i18);
                                            i18++;
                                            k67 k67Var = (k67) obj5;
                                            int i19 = k67Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= k67Var.d) {
                                                    float[] fArr3 = q02Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = k67Var.f;
                                                    float f10 = k67Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - k67Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = n67Var3;
                                        i8 = i4;
                                    }
                                }
                                n67Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                n67Var = currentMessagesGroup;
                                i2 = i8;
                                bd2Var2 = bd2Var;
                            }
                            if (n67Var != null) {
                                n67Var2 = n67Var;
                            } else {
                                int e13 = s67Var.e1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        n67 n67Var6 = (n67) it.next();
                                        ArrayList arrayList4 = n67Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((s67) obj6).e1() == e13) {
                                                n67Var2 = n67Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        n67Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (n67Var2 != null) {
                                num = (Integer) hashMap.get(n67Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || n67Var2.e.isEmpty())) {
                                ImageReceiver photoImage = bd2Var2.getPhotoImage();
                                if (!n67Var2.i && !s67Var.U2() && !s67Var.I3() && photoImage.O0 > f2 && photoImage.M0 >= f2 && photoImage.x() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.M0;
                                }
                                RectF rectF2 = q02Var.b;
                                float f12 = rectF.left;
                                float f13 = rectF.right;
                                if (z) {
                                    f3 = photoImage.O0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f12, f11, f13, f3);
                                int i24 = q02Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                q02Var.g = Math.min(i24, intValue + b2);
                                int i25 = q02Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                q02Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            bd2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                bd2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                q02 q02Var3 = (q02) longSparseArray2.valueAt(i26);
                int i27 = q02Var3.h;
                RectF rectF3 = q02Var3.a;
                if (i27 >= 0) {
                    float f14 = rectF3.top;
                    float f15 = rectF3.bottom;
                    RectF rectF4 = q02Var3.b;
                    float f16 = rectF4.top;
                    float f17 = rectF4.bottom;
                    float[] fArr4 = q02Var3.i;
                    int i28 = q02Var3.g;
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
                long j2 = q02Var3.d;
                int i30 = q02Var3.f;
                long j3 = q02Var3.c;
                float f21 = rectF3.top;
                float f22 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f23 = rectF5.top;
                float f24 = rectF5.bottom;
                tz0 tz0Var2 = this.r.zb;
                if (tz0Var2 != null) {
                    ib4Var = tz0Var2.a(i30, j3);
                } else {
                    ib4Var = null;
                }
                jb4 a = ioe.a(j2, i30, j3, f21, f22, f23, f24, ib4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = q02Var3.e;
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
        gb4 gb4Var = this.G;
        if (gb4Var != null) {
            gb4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.s67 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r02.g(s67):long[]");
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        hm.d3(this.f, j);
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
        hm.r(this.f);
        this.I = false;
        gb4 gb4Var = this.G;
        if (gb4Var != null) {
            gb4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, brb.Im);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((q02) longSparseArray.valueAt(i)).a, brb.Jm);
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
