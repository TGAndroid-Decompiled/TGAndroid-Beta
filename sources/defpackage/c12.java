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
public final class c12 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public hs1 F;
    public nd4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final wj1 f;
    public xd4 h;
    public final wd4 n;
    public kw1 r;
    public pa7 s;
    public long w;
    public boolean x;
    public String y;

    public c12(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new wj1(this, (byte) 22);
        this.n = new Object();
        this.a = bna.b1;
    }

    public final void a(pa7 pa7Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        pd4 pd4Var;
        pa7 pa7Var2 = pa7Var;
        if (pa7Var2 != null && pa7.B0(pa7Var2.k) == this.w) {
            jArr = g(pa7Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = pa7Var2.k.grouped_id;
        boolean z2 = true;
        wn6 wn6Var = this.r.P6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < wn6Var.m(); i2++) {
            ka7 ka7Var = (ka7) wn6Var.n(i2);
            if (!ka7Var.d.isEmpty() && ((pa7) ka7Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(ka7Var));
            }
        }
        TLRPC.Chat M0 = xi7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        c01 c01Var = this.r.Hb;
        if (c01Var != null) {
            pd4Var = c01Var.a(i, j);
        } else {
            pd4Var = null;
        }
        rd4 rd4Var = new rd4(j3, j2, i, str, str2, str4, pd4Var, od4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            rd4Var.k = this.w;
            rd4Var.l = pa7Var2.f1();
        }
        if (!z) {
            pa7Var2 = null;
        }
        this.s = pa7Var2;
        xd4 xd4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        xd4Var.a(rd4Var, equals, z2);
        od4.c(this.r.getCurrentAccount(), rd4Var, str3);
        h(100L);
    }

    public final void b(final pa7 pa7Var, String str) {
        boolean z;
        if (str != null && v11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = lue.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            wd4 wd4Var = this.n;
            if (str != null && str.equals(wd4Var.a) && uptimeMillis - wd4Var.b < 1000) {
                return;
            }
            wd4Var.a = str;
            wd4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = v11.C(Uri.parse(str)).toString();
                jj2 jj2Var = od4.g;
                Runnable runnable = new Runnable(this) {
                    public final c12 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(pa7Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(pa7Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                jj2Var.b = str;
                jj2Var.c = runnable;
            } else if ("external".equals(b)) {
                jj2 jj2Var2 = od4.g;
                Runnable runnable2 = new Runnable(this) {
                    public final c12 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(pa7Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(pa7Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                jj2Var2.b = str;
                jj2Var2.c = runnable2;
            } else {
                a(pa7Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(kw1 kw1Var, long j, ViewGroup viewGroup, hs1 hs1Var) {
        String str;
        this.r = kw1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = hs1Var;
        this.h = new xd4(new hu3((byte) 23), new id4(od4.i(kw1Var.getCurrentAccount()), (byte) 0));
        boolean V = we2.V(kw1Var.e);
        this.x = V;
        boolean z = kw1Var.v4;
        boolean v = bkc.v(kw1Var.i());
        if (j == njc.h(kw1Var.getCurrentAccount()).e()) {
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
            this.G = new nd4(kw1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(ka7 ka7Var) {
        ArrayList arrayList = ka7Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((pa7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        pd4 pd4Var;
        float f;
        vd2 vd2Var;
        pa7 pa7Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long f1;
        ka7 ka7Var;
        vd2 vd2Var2;
        ka7 ka7Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        ka7 ka7Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        vd2 vd2Var3;
        long f12;
        if (this.E != null && this.F != null && this.G != null) {
            kw1 kw1Var = this.r;
            vd2 vd2Var4 = null;
            if (kw1Var.Hb != null) {
                int currentAccount = kw1Var.getCurrentAccount();
                kw1 kw1Var2 = this.r;
                c01 c01Var = kw1Var2.Hb;
                if (od4.a.a.get(Integer.valueOf(currentAccount)) != kw1Var2 || od4.c > c01Var.b) {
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
                if (childAt instanceof vd2) {
                    vd2Var = (vd2) childAt;
                } else {
                    vd2Var = vd2Var4;
                }
                if (vd2Var != null) {
                    pa7Var = vd2Var.getMessageObject();
                } else {
                    pa7Var = vd2Var4;
                }
                if (pa7Var != null && pa7.B0(pa7Var.k) == this.w) {
                    jArr = g(pa7Var);
                } else {
                    jArr = vd2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.E;
                    RectF rectF = this.d;
                    if (prc.c(childAt, viewGroup, rectF)) {
                        long j = pa7Var.k.grouped_id;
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
                            f1 = pa7Var.f1();
                        }
                        b12 b12Var = (b12) longSparseArray2.get(f1);
                        if (b12Var == null) {
                            if (i9 != 0) {
                                f12 = j;
                            } else {
                                f12 = pa7Var.f1();
                            }
                            b12 b12Var2 = new b12();
                            longSparseArray2.put(f12, b12Var2);
                            b12Var2.a.set(rectF);
                            b12Var2.c = j;
                            b12Var2.d = jArr[c];
                            b12Var2.e = pa7Var.f1();
                            b12Var = b12Var2;
                        }
                        HashMap hashMap = b12Var.j;
                        b12Var.a.union(rectF);
                        b12Var.f = (int) Math.min(b12Var.f, jArr[b]);
                        ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
                        ha7 currentPosition = vd2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (b12Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                wn6 wn6Var = this.r.P6;
                                int i10 = 0;
                                while (i10 < wn6Var.m()) {
                                    ka7 ka7Var4 = (ka7) wn6Var.n(i10);
                                    if (!arrayList.contains(ka7Var4) && !ka7Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        vd2Var3 = vd2Var;
                                        if (((pa7) ka7Var4.d.get(0)).k.grouped_id == b12Var.c) {
                                            arrayList.add(ka7Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        vd2Var3 = vd2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    vd2Var = vd2Var3;
                                }
                                i = childCount;
                                vd2Var2 = vd2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                b12Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new s01(this, b));
                                    b12Var.f = Math.min(b12Var.f, d((ka7) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((ka7) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((ha7) obj2).s;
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
                                        ka7 ka7Var5 = (ka7) obj3;
                                        int length = b12Var.i.length;
                                        hashMap.put(ka7Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = ka7Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            ka7Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(b12Var.i, length + 1);
                                            b12Var.i = copyOf;
                                            pa7 pa7Var2 = (pa7) ka7Var5.d.get(0);
                                            if (!pa7Var2.V2() && !pa7Var2.J3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize x = hf4.x(pa7Var2.p0, bm.a1(false), false, null, false);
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
                                            ka7Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((ha7) obj4).d + length;
                                            float[] fArr2 = b12Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                b12Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                            }
                                            size4 = i17;
                                        }
                                        int size5 = arrayList3.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj5 = arrayList3.get(i18);
                                            i18++;
                                            ha7 ha7Var = (ha7) obj5;
                                            int i19 = ha7Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= ha7Var.d) {
                                                    float[] fArr3 = b12Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = ha7Var.f;
                                                    float f10 = ha7Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - ha7Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = ka7Var3;
                                        i8 = i4;
                                    }
                                }
                                ka7Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                ka7Var = currentMessagesGroup;
                                i2 = i8;
                                vd2Var2 = vd2Var;
                            }
                            if (ka7Var != null) {
                                ka7Var2 = ka7Var;
                            } else {
                                int f13 = pa7Var.f1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        ka7 ka7Var6 = (ka7) it.next();
                                        ArrayList arrayList4 = ka7Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((pa7) obj6).f1() == f13) {
                                                ka7Var2 = ka7Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        ka7Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (ka7Var2 != null) {
                                num = (Integer) hashMap.get(ka7Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || ka7Var2.e.isEmpty())) {
                                ImageReceiver photoImage = vd2Var2.getPhotoImage();
                                if (!ka7Var2.i && !pa7Var.V2() && !pa7Var.J3() && photoImage.O0 > f2 && photoImage.M0 >= f2 && photoImage.x() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.M0;
                                }
                                RectF rectF2 = b12Var.b;
                                float f14 = rectF.left;
                                float f15 = rectF.right;
                                if (z) {
                                    f3 = photoImage.O0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f14, f11, f15, f3);
                                int i24 = b12Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                b12Var.g = Math.min(i24, intValue + b2);
                                int i25 = b12Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                b12Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            vd2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                vd2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                b12 b12Var3 = (b12) longSparseArray2.valueAt(i26);
                int i27 = b12Var3.h;
                RectF rectF3 = b12Var3.a;
                if (i27 >= 0) {
                    float f16 = rectF3.top;
                    float f17 = rectF3.bottom;
                    RectF rectF4 = b12Var3.b;
                    float f18 = rectF4.top;
                    float f19 = rectF4.bottom;
                    float[] fArr4 = b12Var3.i;
                    int i28 = b12Var3.g;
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
                long j2 = b12Var3.d;
                int i30 = b12Var3.f;
                long j3 = b12Var3.c;
                float f23 = rectF3.top;
                float f24 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f25 = rectF5.top;
                float f26 = rectF5.bottom;
                c01 c01Var2 = this.r.Hb;
                if (c01Var2 != null) {
                    pd4Var = c01Var2.a(i30, j3);
                } else {
                    pd4Var = null;
                }
                qd4 a = lue.a(j2, i30, j3, f23, f24, f25, f26, pd4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = b12Var3.e;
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
        nd4 nd4Var = this.G;
        if (nd4Var != null) {
            nd4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.pa7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c12.g(pa7):long[]");
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        bm.g3(this.f, j);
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
        nd4 nd4Var = this.G;
        if (nd4Var != null) {
            nd4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, nwb.Gm);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((b12) longSparseArray.valueAt(i)).a, nwb.Hm);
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
