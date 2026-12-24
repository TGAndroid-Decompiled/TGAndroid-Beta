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
public final class s02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public yr1 F;
    public ae4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final ep1 f;
    public ke4 h;
    public final je4 n;
    public zv1 r;
    public fc7 s;
    public long w;
    public boolean x;
    public String y;

    public s02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new ep1(this, (byte) 20);
        this.n = new Object();
        this.a = hqa.d1;
    }

    public final void a(fc7 fc7Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        ce4 ce4Var;
        fc7 fc7Var2 = fc7Var;
        if (fc7Var2 != null && fc7.E0(fc7Var2.k) == this.w) {
            jArr = g(fc7Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = fc7Var2.k.grouped_id;
        boolean z2 = true;
        kp6 kp6Var = this.r.Q6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < kp6Var.m(); i2++) {
            ac7 ac7Var = (ac7) kp6Var.n(i2);
            if (!ac7Var.d.isEmpty() && ((fc7) ac7Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(ac7Var));
            }
        }
        TLRPC.Chat M0 = pk7.u1(this.r.getCurrentAccount()).M0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        yz0 yz0Var = this.r.Mb;
        if (yz0Var != null) {
            ce4Var = yz0Var.a(i, j);
        } else {
            ce4Var = null;
        }
        ee4 ee4Var = new ee4(j3, j2, i, str, str2, str4, ce4Var, be4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            ee4Var.k = this.w;
            ee4Var.l = fc7Var2.i1();
        }
        if (!z) {
            fc7Var2 = null;
        }
        this.s = fc7Var2;
        ke4 ke4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.s0().W0())) {
            z2 = false;
        }
        ke4Var.a(ee4Var, equals, z2);
        be4.c(this.r.getCurrentAccount(), ee4Var, str3);
        h(100L);
    }

    public final void b(final fc7 fc7Var, String str) {
        boolean z;
        if (str != null && s11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = pze.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            je4 je4Var = this.n;
            if (str != null && str.equals(je4Var.a) && uptimeMillis - je4Var.b < 1000) {
                return;
            }
            je4Var.a = str;
            je4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = s11.C(Uri.parse(str)).toString();
                vj2 vj2Var = be4.h;
                Runnable runnable = new Runnable(this) {
                    public final s02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(fc7Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(fc7Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                vj2Var.b = str;
                vj2Var.c = runnable;
            } else if ("external".equals(b)) {
                vj2 vj2Var2 = be4.h;
                Runnable runnable2 = new Runnable(this) {
                    public final s02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(fc7Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(fc7Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                vj2Var2.b = str;
                vj2Var2.c = runnable2;
            } else {
                a(fc7Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(zv1 zv1Var, long j, ViewGroup viewGroup, yr1 yr1Var) {
        String str;
        this.r = zv1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = yr1Var;
        this.h = new ke4(new xu3((byte) 22), new vd4(be4.i(zv1Var.getCurrentAccount()), (byte) 0));
        boolean V = bf2.V(zv1Var.e);
        this.x = V;
        boolean z = zv1Var.w4;
        boolean v = moc.v(zv1Var.i());
        if (j == znc.h(zv1Var.getCurrentAccount()).e()) {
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
            this.G = new ae4(zv1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(ac7 ac7Var) {
        ArrayList arrayList = ac7Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((fc7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        ce4 ce4Var;
        float f;
        yd2 yd2Var;
        fc7 fc7Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long i1;
        ac7 ac7Var;
        yd2 yd2Var2;
        ac7 ac7Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        ac7 ac7Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        yd2 yd2Var3;
        long i12;
        if (this.E != null && this.F != null && this.G != null) {
            zv1 zv1Var = this.r;
            yd2 yd2Var4 = null;
            if (zv1Var.Mb != null) {
                int currentAccount = zv1Var.getCurrentAccount();
                zv1 zv1Var2 = this.r;
                yz0 yz0Var = zv1Var2.Mb;
                if (((HashMap) be4.a.a).get(Integer.valueOf(currentAccount)) != zv1Var2 || be4.c > yz0Var.b) {
                    this.r.Mb = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.F.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.F.getChildAt(i8);
                if (childAt instanceof yd2) {
                    yd2Var = (yd2) childAt;
                } else {
                    yd2Var = yd2Var4;
                }
                if (yd2Var != null) {
                    fc7Var = yd2Var.getMessageObject();
                } else {
                    fc7Var = yd2Var4;
                }
                if (fc7Var != null && fc7.E0(fc7Var.k) == this.w) {
                    jArr = g(fc7Var);
                } else {
                    jArr = yd2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.E;
                    RectF rectF = this.d;
                    if (rwc.c(childAt, viewGroup, rectF)) {
                        long j = fc7Var.k.grouped_id;
                        int i9 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i9 != 0) {
                            view = childAt;
                            i1 = j;
                            f2 = 0.0f;
                            b = 1;
                        } else {
                            f2 = 0.0f;
                            view = childAt;
                            b = 1;
                            i1 = fc7Var.i1();
                        }
                        r02 r02Var = (r02) longSparseArray2.get(i1);
                        if (r02Var == null) {
                            if (i9 != 0) {
                                i12 = j;
                            } else {
                                i12 = fc7Var.i1();
                            }
                            r02 r02Var2 = new r02();
                            longSparseArray2.put(i12, r02Var2);
                            r02Var2.a.set(rectF);
                            r02Var2.c = j;
                            r02Var2.d = jArr[c];
                            r02Var2.e = fc7Var.i1();
                            r02Var = r02Var2;
                        }
                        HashMap hashMap = r02Var.j;
                        r02Var.a.union(rectF);
                        r02Var.f = (int) Math.min(r02Var.f, jArr[b]);
                        ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                        xb7 currentPosition = yd2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (r02Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                kp6 kp6Var = this.r.Q6;
                                int i10 = 0;
                                while (i10 < kp6Var.m()) {
                                    ac7 ac7Var4 = (ac7) kp6Var.n(i10);
                                    if (!arrayList.contains(ac7Var4) && !ac7Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        yd2Var3 = yd2Var;
                                        if (((fc7) ac7Var4.d.get(0)).k.grouped_id == r02Var.c) {
                                            arrayList.add(ac7Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        yd2Var3 = yd2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    yd2Var = yd2Var3;
                                }
                                i = childCount;
                                yd2Var2 = yd2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                r02Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new p01(this, b));
                                    r02Var.f = Math.min(r02Var.f, d((ac7) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((ac7) obj).e;
                                        int size2 = arrayList2.size();
                                        int i13 = 0;
                                        while (i13 < size2) {
                                            Object obj2 = arrayList2.get(i13);
                                            i13++;
                                            int i14 = size;
                                            float f7 = ((xb7) obj2).s;
                                            if (f7 > f2) {
                                                f6 = f7;
                                            }
                                            size = i14;
                                        }
                                    }
                                    int size3 = arrayList.size();
                                    int i15 = 0;
                                    while (i15 < size3) {
                                        Object obj3 = arrayList.get(i15);
                                        i15++;
                                        ac7 ac7Var5 = (ac7) obj3;
                                        int length = r02Var.i.length;
                                        hashMap.put(ac7Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = ac7Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            ac7Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(r02Var.i, length + 1);
                                            r02Var.i = copyOf;
                                            fc7 fc7Var2 = (fc7) ac7Var5.d.get(0);
                                            if (!fc7Var2.e3() && !fc7Var2.S3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize y = uf4.y(fc7Var2.p0, bm.b1(false), false, null, false);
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
                                            ac7Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i16 = 0;
                                        while (i16 < size4) {
                                            Object obj4 = arrayList3.get(i16);
                                            i16++;
                                            int i17 = ((xb7) obj4).d + length;
                                            float[] fArr2 = r02Var.i;
                                            int i18 = size4;
                                            if (i17 >= fArr2.length) {
                                                r02Var.i = Arrays.copyOf(fArr2, i17 + 1);
                                            }
                                            size4 = i18;
                                        }
                                        int size5 = arrayList3.size();
                                        int i19 = 0;
                                        while (i19 < size5) {
                                            Object obj5 = arrayList3.get(i19);
                                            i19++;
                                            xb7 xb7Var = (xb7) obj5;
                                            int i20 = xb7Var.c;
                                            int i21 = size5;
                                            while (true) {
                                                if (i20 <= xb7Var.d) {
                                                    float[] fArr3 = r02Var.i;
                                                    int i22 = length + i20;
                                                    float f8 = fArr3[i22];
                                                    int i23 = i19;
                                                    float f9 = xb7Var.f;
                                                    float f10 = xb7Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i22] = Math.max(f8, (f10 * f9) / ((b4 - xb7Var.c) + 1));
                                                    i20++;
                                                    i19 = i23;
                                                }
                                            }
                                            size5 = i21;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = ac7Var3;
                                        i8 = i4;
                                    }
                                }
                                ac7Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                ac7Var = currentMessagesGroup;
                                i2 = i8;
                                yd2Var2 = yd2Var;
                            }
                            if (ac7Var != null) {
                                ac7Var2 = ac7Var;
                            } else {
                                int i110 = fc7Var.i1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        ac7 ac7Var6 = (ac7) it.next();
                                        ArrayList arrayList4 = ac7Var6.d;
                                        int size6 = arrayList4.size();
                                        int i24 = 0;
                                        while (i24 < size6) {
                                            Object obj6 = arrayList4.get(i24);
                                            i24++;
                                            if (((fc7) obj6).i1() == i110) {
                                                ac7Var2 = ac7Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        ac7Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (ac7Var2 != null) {
                                num = (Integer) hashMap.get(ac7Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || ac7Var2.e.isEmpty())) {
                                ImageReceiver photoImage = yd2Var2.getPhotoImage();
                                if (!ac7Var2.i && !fc7Var.e3() && !fc7Var.S3() && photoImage.O0 > f2 && photoImage.M0 >= f2 && photoImage.w() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.M0;
                                }
                                RectF rectF2 = r02Var.b;
                                float f12 = rectF.left;
                                float f13 = rectF.right;
                                if (z) {
                                    f3 = photoImage.O0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f12, f11, f13, f3);
                                int i25 = r02Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                r02Var.g = Math.min(i25, intValue + b2);
                                int i26 = r02Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                r02Var.h = Math.max(i26, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            yd2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                yd2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i27 = 0;
            while (i27 < longSparseArray2.size()) {
                r02 r02Var3 = (r02) longSparseArray2.valueAt(i27);
                int i28 = r02Var3.h;
                RectF rectF3 = r02Var3.a;
                if (i28 >= 0) {
                    float f14 = rectF3.top;
                    float f15 = rectF3.bottom;
                    RectF rectF4 = r02Var3.b;
                    float f16 = rectF4.top;
                    float f17 = rectF4.bottom;
                    float[] fArr4 = r02Var3.i;
                    int i29 = r02Var3.g;
                    longSparseArray = longSparseArray2;
                    float f18 = 0.0f;
                    float f19 = 0.0f;
                    float f20 = 0.0f;
                    for (int i30 = 0; i30 < fArr4.length; i30++) {
                        if (i30 < i29) {
                            f19 += fArr4[i30];
                        } else if (i30 > i28) {
                            f20 += fArr4[i30];
                        } else {
                            f18 += fArr4[i30];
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
                long j2 = r02Var3.d;
                int i31 = r02Var3.f;
                long j3 = r02Var3.c;
                float f21 = rectF3.top;
                float f22 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f23 = rectF5.top;
                float f24 = rectF5.bottom;
                yz0 yz0Var2 = this.r.Mb;
                if (yz0Var2 != null) {
                    ce4Var = yz0Var2.a(i31, j3);
                } else {
                    ce4Var = null;
                }
                de4 a = pze.a(j2, i31, j3, f21, f22, f23, f24, ce4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = r02Var3.e;
                    }
                    arrayList5.add(a);
                }
                i27++;
                longSparseArray2 = longSparseArray;
            }
            this.G.a.d(arrayList5);
            if (this.a) {
                invalidate();
            }
        }
    }

    public final void f() {
        ae4 ae4Var = this.G;
        if (ae4Var != null) {
            ae4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.fc7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s02.g(fc7):long[]");
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        bm.h3(this.f, j);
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
        bm.r(this.f);
        this.I = false;
        ae4 ae4Var = this.G;
        if (ae4Var != null) {
            ae4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, p0c.Am);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((r02) longSparseArray.valueAt(i)).a, p0c.Bm);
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
