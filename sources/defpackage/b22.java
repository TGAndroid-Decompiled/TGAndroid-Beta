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
public final class b22 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public xs1 I;
    public ph4 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final fq1 f;
    public ai4 h;
    public final yh4 n;
    public zw1 r;
    public ug7 s;
    public long w;
    public boolean x;
    public String y;

    public b22(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new fq1(this, (byte) 19);
        this.n = new Object();
        this.a = hwa.c1;
    }

    public final void a(ug7 ug7Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        rh4 rh4Var;
        ug7 ug7Var2 = ug7Var;
        if (ug7Var2 != null && ug7.B0(ug7Var2.k) == this.w) {
            jArr = g(ug7Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = ug7Var2.k.grouped_id;
        boolean z2 = true;
        cu6 cu6Var = this.r.S6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < cu6Var.m(); i2++) {
            pg7 pg7Var = (pg7) cu6Var.n(i2);
            if (!pg7Var.d.isEmpty() && ((ug7) pg7Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(pg7Var));
            }
        }
        TLRPC.Chat M0 = ep7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        q01 q01Var = this.r.Ob;
        if (q01Var != null) {
            rh4Var = q01Var.a(i, j);
        } else {
            rh4Var = null;
        }
        th4 th4Var = new th4(j3, j2, i, str, str2, str4, rh4Var, qh4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            th4Var.k = this.w;
            th4Var.l = ug7Var2.f1();
        }
        if (!z) {
            ug7Var2 = null;
        }
        this.s = ug7Var2;
        ai4 ai4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.q0().V0())) {
            z2 = false;
        }
        ai4Var.a(th4Var, equals, z2);
        qh4.c(this.r.getCurrentAccount(), th4Var, str3);
        h(100L);
    }

    public final void b(final ug7 ug7Var, String str) {
        boolean z;
        if (str != null && l21.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = a8f.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            yh4 yh4Var = this.n;
            if (str != null && str.equals(yh4Var.a) && uptimeMillis - yh4Var.b < 1000) {
                return;
            }
            yh4Var.a = str;
            yh4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = l21.C(Uri.parse(str)).toString();
                bb4 bb4Var = qh4.g;
                Runnable runnable = new Runnable(this) {
                    public final b22 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(ug7Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(ug7Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                bb4Var.b = str;
                bb4Var.c = runnable;
            } else if ("external".equals(b)) {
                bb4 bb4Var2 = qh4.g;
                Runnable runnable2 = new Runnable(this) {
                    public final b22 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(ug7Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(ug7Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                bb4Var2.b = str;
                bb4Var2.c = runnable2;
            } else {
                a(ug7Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(zw1 zw1Var, long j, ViewGroup viewGroup, xs1 xs1Var) {
        String str;
        this.r = zw1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = xs1Var;
        this.h = new ai4(new au3((byte) 27), new lf3(qh4.i(zw1Var.getCurrentAccount()), (byte) 1));
        boolean V = dg2.V(zw1Var.e);
        this.x = V;
        boolean z = zw1Var.y4;
        boolean v = muc.v(zw1Var.j());
        if (j == ztc.h(zw1Var.getCurrentAccount()).e()) {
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
            this.J = new ph4(zw1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(pg7 pg7Var) {
        ArrayList arrayList = pg7Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((ug7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        rh4 rh4Var;
        float f;
        bf2 bf2Var;
        ug7 ug7Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long f1;
        pg7 pg7Var;
        bf2 bf2Var2;
        pg7 pg7Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        pg7 pg7Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        bf2 bf2Var3;
        long f12;
        if (this.H != null && this.I != null && this.J != null) {
            zw1 zw1Var = this.r;
            bf2 bf2Var4 = null;
            if (zw1Var.Ob != null) {
                int currentAccount = zw1Var.getCurrentAccount();
                zw1 zw1Var2 = this.r;
                q01 q01Var = zw1Var2.Ob;
                if (qh4.a.a.get(Integer.valueOf(currentAccount)) != zw1Var2 || qh4.c > q01Var.b) {
                    this.r.Ob = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.I.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.I.getChildAt(i8);
                if (childAt instanceof bf2) {
                    bf2Var = (bf2) childAt;
                } else {
                    bf2Var = bf2Var4;
                }
                if (bf2Var != null) {
                    ug7Var = bf2Var.getMessageObject();
                } else {
                    ug7Var = bf2Var4;
                }
                if (ug7Var != null && ug7.B0(ug7Var.k) == this.w) {
                    jArr = g(ug7Var);
                } else {
                    jArr = bf2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.H;
                    RectF rectF = this.d;
                    if (s3d.c(childAt, viewGroup, rectF)) {
                        long j = ug7Var.k.grouped_id;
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
                            f1 = ug7Var.f1();
                        }
                        a22 a22Var = (a22) longSparseArray2.get(f1);
                        if (a22Var == null) {
                            if (i9 != 0) {
                                f12 = j;
                            } else {
                                f12 = ug7Var.f1();
                            }
                            a22 a22Var2 = new a22();
                            longSparseArray2.put(f12, a22Var2);
                            a22Var2.a.set(rectF);
                            a22Var2.c = j;
                            a22Var2.d = jArr[c];
                            a22Var2.e = ug7Var.f1();
                            a22Var = a22Var2;
                        }
                        HashMap hashMap = a22Var.j;
                        a22Var.a.union(rectF);
                        a22Var.f = (int) Math.min(a22Var.f, jArr[b]);
                        pg7 currentMessagesGroup = bf2Var.getCurrentMessagesGroup();
                        mg7 currentPosition = bf2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (a22Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                cu6 cu6Var = this.r.S6;
                                int i10 = 0;
                                while (i10 < cu6Var.m()) {
                                    pg7 pg7Var4 = (pg7) cu6Var.n(i10);
                                    if (!arrayList.contains(pg7Var4) && !pg7Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        bf2Var3 = bf2Var;
                                        if (((ug7) pg7Var4.d.get(0)).k.grouped_id == a22Var.c) {
                                            arrayList.add(pg7Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        bf2Var3 = bf2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    bf2Var = bf2Var3;
                                }
                                i = childCount;
                                bf2Var2 = bf2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                a22Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new i11(this, b));
                                    a22Var.f = Math.min(a22Var.f, d((pg7) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((pg7) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((mg7) obj2).s;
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
                                        pg7 pg7Var5 = (pg7) obj3;
                                        int length = a22Var.i.length;
                                        hashMap.put(pg7Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = pg7Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            pg7Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(a22Var.i, length + 1);
                                            a22Var.i = copyOf;
                                            ug7 ug7Var2 = (ug7) pg7Var5.d.get(0);
                                            if (!ug7Var2.Z2() && !ug7Var2.N3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize x = kj4.x(ug7Var2.p0, cm.a1(false), false, null, false);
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
                                            pg7Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((mg7) obj4).d + length;
                                            float[] fArr2 = a22Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                a22Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                            }
                                            size4 = i17;
                                        }
                                        int size5 = arrayList3.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj5 = arrayList3.get(i18);
                                            i18++;
                                            mg7 mg7Var = (mg7) obj5;
                                            int i19 = mg7Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= mg7Var.d) {
                                                    float[] fArr3 = a22Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = mg7Var.f;
                                                    float f10 = mg7Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - mg7Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = pg7Var3;
                                        i8 = i4;
                                    }
                                }
                                pg7Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                pg7Var = currentMessagesGroup;
                                i2 = i8;
                                bf2Var2 = bf2Var;
                            }
                            if (pg7Var != null) {
                                pg7Var2 = pg7Var;
                            } else {
                                int f13 = ug7Var.f1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        pg7 pg7Var6 = (pg7) it.next();
                                        ArrayList arrayList4 = pg7Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((ug7) obj6).f1() == f13) {
                                                pg7Var2 = pg7Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        pg7Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (pg7Var2 != null) {
                                num = (Integer) hashMap.get(pg7Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || pg7Var2.e.isEmpty())) {
                                ImageReceiver photoImage = bf2Var2.getPhotoImage();
                                if (!pg7Var2.i && !ug7Var.Z2() && !ug7Var.N3() && photoImage.R0 > f2 && photoImage.P0 >= f2 && photoImage.w() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.P0;
                                }
                                RectF rectF2 = a22Var.b;
                                float f14 = rectF.left;
                                float f15 = rectF.right;
                                if (z) {
                                    f3 = photoImage.R0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f14, f11, f15, f3);
                                int i24 = a22Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                a22Var.g = Math.min(i24, intValue + b2);
                                int i25 = a22Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                a22Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            bf2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                bf2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                a22 a22Var3 = (a22) longSparseArray2.valueAt(i26);
                int i27 = a22Var3.h;
                RectF rectF3 = a22Var3.a;
                if (i27 >= 0) {
                    float f16 = rectF3.top;
                    float f17 = rectF3.bottom;
                    RectF rectF4 = a22Var3.b;
                    float f18 = rectF4.top;
                    float f19 = rectF4.bottom;
                    float[] fArr4 = a22Var3.i;
                    int i28 = a22Var3.g;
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
                long j2 = a22Var3.d;
                int i30 = a22Var3.f;
                long j3 = a22Var3.c;
                float f23 = rectF3.top;
                float f24 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f25 = rectF5.top;
                float f26 = rectF5.bottom;
                q01 q01Var2 = this.r.Ob;
                if (q01Var2 != null) {
                    rh4Var = q01Var2.a(i30, j3);
                } else {
                    rh4Var = null;
                }
                sh4 a = a8f.a(j2, i30, j3, f23, f24, f25, f26, rh4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = a22Var3.e;
                    }
                    arrayList5.add(a);
                }
                i26++;
                longSparseArray2 = longSparseArray;
            }
            this.J.a.d(arrayList5);
            if (this.a) {
                invalidate();
            }
        }
    }

    public final void f() {
        ph4 ph4Var = this.J;
        if (ph4Var != null) {
            ph4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.ug7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b22.g(ug7):long[]");
    }

    public final void h(long j) {
        if (this.L) {
            return;
        }
        this.L = true;
        cm.g3(this.f, j);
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
        cm.r(this.f);
        this.L = false;
        ph4 ph4Var = this.J;
        if (ph4Var != null) {
            ph4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, j6c.Am);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((a22) longSparseArray.valueAt(i)).a, j6c.Bm);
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
