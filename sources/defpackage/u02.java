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
public final class u02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public xr1 F;
    public vc4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final cp1 f;
    public gd4 h;
    public final ed4 n;
    public cw1 r;
    public u87 s;
    public long w;
    public boolean x;
    public String y;

    public u02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new cp1(this, (byte) 20);
        this.n = new Object();
        this.a = mka.b1;
    }

    public final void a(u87 u87Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        xc4 xc4Var;
        u87 u87Var2 = u87Var;
        if (u87Var2 != null && u87.B0(u87Var2.k) == this.w) {
            jArr = g(u87Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = u87Var2.k.grouped_id;
        boolean z2 = true;
        bm6 bm6Var = this.r.P6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < bm6Var.m(); i2++) {
            p87 p87Var = (p87) bm6Var.n(i2);
            if (!p87Var.d.isEmpty() && ((u87) p87Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(p87Var));
            }
        }
        TLRPC.Chat M0 = ah7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        sz0 sz0Var = this.r.Cb;
        if (sz0Var != null) {
            xc4Var = sz0Var.a(i, j);
        } else {
            xc4Var = null;
        }
        zc4 zc4Var = new zc4(j3, j2, i, str, str2, str4, xc4Var, wc4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            zc4Var.k = this.w;
            zc4Var.l = u87Var2.f1();
        }
        if (!z) {
            u87Var2 = null;
        }
        this.s = u87Var2;
        gd4 gd4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        gd4Var.a(zc4Var, equals, z2);
        wc4.c(this.r.getCurrentAccount(), zc4Var, str3);
        h(100L);
    }

    public final void b(final u87 u87Var, String str) {
        boolean z;
        if (str != null && l11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = xre.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            ed4 ed4Var = this.n;
            if (str != null && str.equals(ed4Var.a) && uptimeMillis - ed4Var.b < 1000) {
                return;
            }
            ed4Var.a = str;
            ed4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = l11.C(Uri.parse(str)).toString();
                bj2 bj2Var = wc4.g;
                Runnable runnable = new Runnable(this) {
                    public final u02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(u87Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(u87Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                bj2Var.b = str;
                bj2Var.c = runnable;
            } else if ("external".equals(b)) {
                bj2 bj2Var2 = wc4.g;
                Runnable runnable2 = new Runnable(this) {
                    public final u02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(u87Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(u87Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                bj2Var2.b = str;
                bj2Var2.c = runnable2;
            } else {
                a(u87Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(cw1 cw1Var, long j, ViewGroup viewGroup, xr1 xr1Var) {
        String str;
        this.r = cw1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = xr1Var;
        this.h = new gd4(new yt3((byte) 23), new qc4(wc4.i(cw1Var.getCurrentAccount()), (byte) 0));
        boolean V = oe2.V(cw1Var.e);
        this.x = V;
        boolean z = cw1Var.v4;
        boolean v = mhc.v(cw1Var.i());
        if (j == ygc.h(cw1Var.getCurrentAccount()).e()) {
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
            this.G = new vc4(cw1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(p87 p87Var) {
        ArrayList arrayList = p87Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((u87) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        xc4 xc4Var;
        float f;
        md2 md2Var;
        u87 u87Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long f1;
        p87 p87Var;
        md2 md2Var2;
        p87 p87Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        p87 p87Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        md2 md2Var3;
        long f12;
        if (this.E != null && this.F != null && this.G != null) {
            cw1 cw1Var = this.r;
            md2 md2Var4 = null;
            if (cw1Var.Cb != null) {
                int currentAccount = cw1Var.getCurrentAccount();
                cw1 cw1Var2 = this.r;
                sz0 sz0Var = cw1Var2.Cb;
                if (wc4.a.a.get(Integer.valueOf(currentAccount)) != cw1Var2 || wc4.c > sz0Var.b) {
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
                if (childAt instanceof md2) {
                    md2Var = (md2) childAt;
                } else {
                    md2Var = md2Var4;
                }
                if (md2Var != null) {
                    u87Var = md2Var.getMessageObject();
                } else {
                    u87Var = md2Var4;
                }
                if (u87Var != null && u87.B0(u87Var.k) == this.w) {
                    jArr = g(u87Var);
                } else {
                    jArr = md2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.E;
                    RectF rectF = this.d;
                    if (zoc.c(childAt, viewGroup, rectF)) {
                        long j = u87Var.k.grouped_id;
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
                            f1 = u87Var.f1();
                        }
                        t02 t02Var = (t02) longSparseArray2.get(f1);
                        if (t02Var == null) {
                            if (i9 != 0) {
                                f12 = j;
                            } else {
                                f12 = u87Var.f1();
                            }
                            t02 t02Var2 = new t02();
                            longSparseArray2.put(f12, t02Var2);
                            t02Var2.a.set(rectF);
                            t02Var2.c = j;
                            t02Var2.d = jArr[c];
                            t02Var2.e = u87Var.f1();
                            t02Var = t02Var2;
                        }
                        HashMap hashMap = t02Var.j;
                        t02Var.a.union(rectF);
                        t02Var.f = (int) Math.min(t02Var.f, jArr[b]);
                        p87 currentMessagesGroup = md2Var.getCurrentMessagesGroup();
                        m87 currentPosition = md2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (t02Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                bm6 bm6Var = this.r.P6;
                                int i10 = 0;
                                while (i10 < bm6Var.m()) {
                                    p87 p87Var4 = (p87) bm6Var.n(i10);
                                    if (!arrayList.contains(p87Var4) && !p87Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        md2Var3 = md2Var;
                                        if (((u87) p87Var4.d.get(0)).k.grouped_id == t02Var.c) {
                                            arrayList.add(p87Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        md2Var3 = md2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    md2Var = md2Var3;
                                }
                                i = childCount;
                                md2Var2 = md2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                t02Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new i01(this, b));
                                    t02Var.f = Math.min(t02Var.f, d((p87) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((p87) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((m87) obj2).s;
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
                                        p87 p87Var5 = (p87) obj3;
                                        int length = t02Var.i.length;
                                        hashMap.put(p87Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = p87Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            p87Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(t02Var.i, length + 1);
                                            t02Var.i = copyOf;
                                            u87 u87Var2 = (u87) p87Var5.d.get(0);
                                            if (!u87Var2.V2() && !u87Var2.J3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize x = qe4.x(u87Var2.p0, pl.Z0(false), false, null, false);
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
                                            p87Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((m87) obj4).d + length;
                                            float[] fArr2 = t02Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                t02Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                            }
                                            size4 = i17;
                                        }
                                        int size5 = arrayList3.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj5 = arrayList3.get(i18);
                                            i18++;
                                            m87 m87Var = (m87) obj5;
                                            int i19 = m87Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= m87Var.d) {
                                                    float[] fArr3 = t02Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = m87Var.f;
                                                    float f10 = m87Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - m87Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = p87Var3;
                                        i8 = i4;
                                    }
                                }
                                p87Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                p87Var = currentMessagesGroup;
                                i2 = i8;
                                md2Var2 = md2Var;
                            }
                            if (p87Var != null) {
                                p87Var2 = p87Var;
                            } else {
                                int f13 = u87Var.f1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        p87 p87Var6 = (p87) it.next();
                                        ArrayList arrayList4 = p87Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((u87) obj6).f1() == f13) {
                                                p87Var2 = p87Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        p87Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (p87Var2 != null) {
                                num = (Integer) hashMap.get(p87Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || p87Var2.e.isEmpty())) {
                                ImageReceiver photoImage = md2Var2.getPhotoImage();
                                if (!p87Var2.i && !u87Var.V2() && !u87Var.J3() && photoImage.O0 > f2 && photoImage.M0 >= f2 && photoImage.x() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.M0;
                                }
                                RectF rectF2 = t02Var.b;
                                float f14 = rectF.left;
                                float f15 = rectF.right;
                                if (z) {
                                    f3 = photoImage.O0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f14, f11, f15, f3);
                                int i24 = t02Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                t02Var.g = Math.min(i24, intValue + b2);
                                int i25 = t02Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                t02Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            md2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                md2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                t02 t02Var3 = (t02) longSparseArray2.valueAt(i26);
                int i27 = t02Var3.h;
                RectF rectF3 = t02Var3.a;
                if (i27 >= 0) {
                    float f16 = rectF3.top;
                    float f17 = rectF3.bottom;
                    RectF rectF4 = t02Var3.b;
                    float f18 = rectF4.top;
                    float f19 = rectF4.bottom;
                    float[] fArr4 = t02Var3.i;
                    int i28 = t02Var3.g;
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
                long j2 = t02Var3.d;
                int i30 = t02Var3.f;
                long j3 = t02Var3.c;
                float f23 = rectF3.top;
                float f24 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f25 = rectF5.top;
                float f26 = rectF5.bottom;
                sz0 sz0Var2 = this.r.Cb;
                if (sz0Var2 != null) {
                    xc4Var = sz0Var2.a(i30, j3);
                } else {
                    xc4Var = null;
                }
                yc4 a = xre.a(j2, i30, j3, f23, f24, f25, f26, xc4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = t02Var3.e;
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
        vc4 vc4Var = this.G;
        if (vc4Var != null) {
            vc4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.u87 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u02.g(u87):long[]");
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
        vc4 vc4Var = this.G;
        if (vc4Var != null) {
            vc4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, wtb.Im);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((t02) longSparseArray.valueAt(i)).a, wtb.Jm);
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
