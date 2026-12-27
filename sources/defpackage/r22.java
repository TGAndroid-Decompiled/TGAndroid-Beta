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
public final class r22 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public pt1 I;
    public mi4 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final tq1 f;
    public xi4 h;
    public final wi4 n;
    public rx1 r;
    public vh7 s;
    public long w;
    public boolean x;
    public String y;

    public r22(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new tq1(this, (byte) 22);
        this.n = new Object();
        this.a = pxa.c1;
    }

    public final void a(vh7 vh7Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        oi4 oi4Var;
        vh7 vh7Var2 = vh7Var;
        if (vh7Var2 != null && vh7.E0(vh7Var2.k) == this.w) {
            jArr = g(vh7Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = vh7Var2.k.grouped_id;
        boolean z2 = true;
        fv6 fv6Var = this.r.U6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < fv6Var.m(); i2++) {
            qh7 qh7Var = (qh7) fv6Var.n(i2);
            if (!qh7Var.d.isEmpty() && ((vh7) qh7Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(qh7Var));
            }
        }
        TLRPC.Chat O0 = kq7.w1(this.r.getCurrentAccount()).O0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (O0 != null && !O0.min) {
            j2 = O0.access_hash;
        }
        String str4 = this.y;
        k11 k11Var = this.r.Rb;
        if (k11Var != null) {
            oi4Var = k11Var.a(i, j);
        } else {
            oi4Var = null;
        }
        qi4 qi4Var = new qi4(j3, j2, i, str, str2, str4, oi4Var, ni4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            qi4Var.k = this.w;
            qi4Var.l = vh7Var2.i1();
        }
        if (!z) {
            vh7Var2 = null;
        }
        this.s = vh7Var2;
        xi4 xi4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.s0().W0())) {
            z2 = false;
        }
        xi4Var.a(qi4Var, equals, z2);
        ni4.c(this.r.getCurrentAccount(), qi4Var, str3);
        h(100L);
    }

    public final void b(final vh7 vh7Var, String str) {
        boolean z;
        if (str != null && g31.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = wtg.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            wi4 wi4Var = this.n;
            if (str != null && str.equals(wi4Var.a) && uptimeMillis - wi4Var.b < 1000) {
                return;
            }
            wi4Var.a = str;
            wi4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = g31.C(Uri.parse(str)).toString();
                ti4 ti4Var = ni4.h;
                Runnable runnable = new Runnable(this) {
                    public final r22 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(vh7Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(vh7Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                ti4Var.b = str;
                ti4Var.c = runnable;
            } else if ("external".equals(b)) {
                ti4 ti4Var2 = ni4.h;
                Runnable runnable2 = new Runnable(this) {
                    public final r22 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(vh7Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(vh7Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                ti4Var2.b = str;
                ti4Var2.c = runnable2;
            } else {
                a(vh7Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(rx1 rx1Var, long j, ViewGroup viewGroup, pt1 pt1Var) {
        String str;
        this.r = rx1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = pt1Var;
        this.h = new xi4(new bv3((byte) 27), new hg3(ni4.i(rx1Var.getCurrentAccount()), (byte) 1));
        boolean V = yg2.V(rx1Var.e);
        this.x = V;
        boolean z = rx1Var.z4;
        boolean v = zfe.v(rx1Var.j());
        if (j == mfe.h(rx1Var.getCurrentAccount()).e()) {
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
            this.J = new mi4(rx1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(qh7 qh7Var) {
        ArrayList arrayList = qh7Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((vh7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        oi4 oi4Var;
        float f;
        wf2 wf2Var;
        vh7 vh7Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long i1;
        qh7 qh7Var;
        wf2 wf2Var2;
        qh7 qh7Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        qh7 qh7Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        wf2 wf2Var3;
        long i12;
        if (this.H != null && this.I != null && this.J != null) {
            rx1 rx1Var = this.r;
            wf2 wf2Var4 = null;
            if (rx1Var.Rb != null) {
                int currentAccount = rx1Var.getCurrentAccount();
                rx1 rx1Var2 = this.r;
                k11 k11Var = rx1Var2.Rb;
                if (ni4.a.a.get(Integer.valueOf(currentAccount)) != rx1Var2 || ni4.c > k11Var.b) {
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
                if (childAt instanceof wf2) {
                    wf2Var = (wf2) childAt;
                } else {
                    wf2Var = wf2Var4;
                }
                if (wf2Var != null) {
                    vh7Var = wf2Var.getMessageObject();
                } else {
                    vh7Var = wf2Var4;
                }
                if (vh7Var != null && vh7.E0(vh7Var.k) == this.w) {
                    jArr = g(vh7Var);
                } else {
                    jArr = wf2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.H;
                    RectF rectF = this.d;
                    if (ipe.c(childAt, viewGroup, rectF)) {
                        long j = vh7Var.k.grouped_id;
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
                            i1 = vh7Var.i1();
                        }
                        q22 q22Var = (q22) longSparseArray2.get(i1);
                        if (q22Var == null) {
                            if (i9 != 0) {
                                i12 = j;
                            } else {
                                i12 = vh7Var.i1();
                            }
                            q22 q22Var2 = new q22();
                            longSparseArray2.put(i12, q22Var2);
                            q22Var2.a.set(rectF);
                            q22Var2.c = j;
                            q22Var2.d = jArr[c];
                            q22Var2.e = vh7Var.i1();
                            q22Var = q22Var2;
                        }
                        HashMap hashMap = q22Var.j;
                        q22Var.a.union(rectF);
                        q22Var.f = (int) Math.min(q22Var.f, jArr[b]);
                        qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
                        nh7 currentPosition = wf2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (q22Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                fv6 fv6Var = this.r.U6;
                                int i10 = 0;
                                while (i10 < fv6Var.m()) {
                                    qh7 qh7Var4 = (qh7) fv6Var.n(i10);
                                    if (!arrayList.contains(qh7Var4) && !qh7Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        wf2Var3 = wf2Var;
                                        if (((vh7) qh7Var4.d.get(0)).k.grouped_id == q22Var.c) {
                                            arrayList.add(qh7Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        wf2Var3 = wf2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    wf2Var = wf2Var3;
                                }
                                i = childCount;
                                wf2Var2 = wf2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                q22Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new c21(this, b));
                                    q22Var.f = Math.min(q22Var.f, d((qh7) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((qh7) obj).e;
                                        int size2 = arrayList2.size();
                                        int i13 = 0;
                                        while (i13 < size2) {
                                            Object obj2 = arrayList2.get(i13);
                                            i13++;
                                            int i14 = size;
                                            float f7 = ((nh7) obj2).s;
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
                                        qh7 qh7Var5 = (qh7) obj3;
                                        int length = q22Var.i.length;
                                        hashMap.put(qh7Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = qh7Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            qh7Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(q22Var.i, length + 1);
                                            q22Var.i = copyOf;
                                            vh7 vh7Var2 = (vh7) qh7Var5.d.get(0);
                                            if (!vh7Var2.g3() && !vh7Var2.U3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize y = hk4.y(vh7Var2.p0, an.b1(false), false, null, false);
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
                                            qh7Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i16 = 0;
                                        while (i16 < size4) {
                                            Object obj4 = arrayList3.get(i16);
                                            i16++;
                                            int i17 = ((nh7) obj4).d + length;
                                            float[] fArr2 = q22Var.i;
                                            int i18 = size4;
                                            if (i17 >= fArr2.length) {
                                                q22Var.i = Arrays.copyOf(fArr2, i17 + 1);
                                            }
                                            size4 = i18;
                                        }
                                        int size5 = arrayList3.size();
                                        int i19 = 0;
                                        while (i19 < size5) {
                                            Object obj5 = arrayList3.get(i19);
                                            i19++;
                                            nh7 nh7Var = (nh7) obj5;
                                            int i20 = nh7Var.c;
                                            int i21 = size5;
                                            while (true) {
                                                if (i20 <= nh7Var.d) {
                                                    float[] fArr3 = q22Var.i;
                                                    int i22 = length + i20;
                                                    float f8 = fArr3[i22];
                                                    int i23 = i19;
                                                    float f9 = nh7Var.f;
                                                    float f10 = nh7Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i22] = Math.max(f8, (f10 * f9) / ((b4 - nh7Var.c) + 1));
                                                    i20++;
                                                    i19 = i23;
                                                }
                                            }
                                            size5 = i21;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = qh7Var3;
                                        i8 = i4;
                                    }
                                }
                                qh7Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                qh7Var = currentMessagesGroup;
                                i2 = i8;
                                wf2Var2 = wf2Var;
                            }
                            if (qh7Var != null) {
                                qh7Var2 = qh7Var;
                            } else {
                                int i110 = vh7Var.i1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        qh7 qh7Var6 = (qh7) it.next();
                                        ArrayList arrayList4 = qh7Var6.d;
                                        int size6 = arrayList4.size();
                                        int i24 = 0;
                                        while (i24 < size6) {
                                            Object obj6 = arrayList4.get(i24);
                                            i24++;
                                            if (((vh7) obj6).i1() == i110) {
                                                qh7Var2 = qh7Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        qh7Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (qh7Var2 != null) {
                                num = (Integer) hashMap.get(qh7Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || qh7Var2.e.isEmpty())) {
                                ImageReceiver photoImage = wf2Var2.getPhotoImage();
                                if (!qh7Var2.i && !vh7Var.g3() && !vh7Var.U3() && photoImage.R0 > f2 && photoImage.P0 >= f2 && photoImage.w() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.P0;
                                }
                                RectF rectF2 = q22Var.b;
                                float f12 = rectF.left;
                                float f13 = rectF.right;
                                if (z) {
                                    f3 = photoImage.R0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f12, f11, f13, f3);
                                int i25 = q22Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                q22Var.g = Math.min(i25, intValue + b2);
                                int i26 = q22Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                q22Var.h = Math.max(i26, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            wf2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                wf2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i27 = 0;
            while (i27 < longSparseArray2.size()) {
                q22 q22Var3 = (q22) longSparseArray2.valueAt(i27);
                int i28 = q22Var3.h;
                RectF rectF3 = q22Var3.a;
                if (i28 >= 0) {
                    float f14 = rectF3.top;
                    float f15 = rectF3.bottom;
                    RectF rectF4 = q22Var3.b;
                    float f16 = rectF4.top;
                    float f17 = rectF4.bottom;
                    float[] fArr4 = q22Var3.i;
                    int i29 = q22Var3.g;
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
                long j2 = q22Var3.d;
                int i31 = q22Var3.f;
                long j3 = q22Var3.c;
                float f21 = rectF3.top;
                float f22 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f23 = rectF5.top;
                float f24 = rectF5.bottom;
                k11 k11Var2 = this.r.Rb;
                if (k11Var2 != null) {
                    oi4Var = k11Var2.a(i31, j3);
                } else {
                    oi4Var = null;
                }
                pi4 a = wtg.a(j2, i31, j3, f21, f22, f23, f24, oi4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = q22Var3.e;
                    }
                    arrayList5.add(a);
                }
                i27++;
                longSparseArray2 = longSparseArray;
            }
            this.J.a.d(arrayList5);
            if (this.a) {
                invalidate();
            }
        }
    }

    public final void f() {
        mi4 mi4Var = this.J;
        if (mi4Var != null) {
            mi4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.vh7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r22.g(vh7):long[]");
    }

    public final void h(long j) {
        if (this.L) {
            return;
        }
        this.L = true;
        an.i3(this.f, j);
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
        an.r(this.f);
        this.L = false;
        mi4 mi4Var = this.J;
        if (mi4Var != null) {
            mi4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, ord.Am);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((q22) longSparseArray.valueAt(i)).a, ord.Bm);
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
