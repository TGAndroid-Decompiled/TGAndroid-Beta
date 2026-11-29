package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class e72 extends ViewGroup {
    public long E;
    public d72 F;
    public c72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final b72 O;
    public int P;
    public final f72 Q;
    public final dm1 a;
    public final ArrayList b;
    public final HashMap c;
    public HashMap d;
    public ArrayList e;
    public HashMap f;
    public ArrayList h;
    public final int n;
    public final int r;
    public int s;
    public float w;
    public float x;
    public boolean[] y;

    public e72(f72 f72Var, Context context) {
        super(context);
        this.Q = f72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = hm.L(16.0f);
        this.r = hm.L(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 16);
        this.O = new b72(this);
        this.P = 0;
        setWillNotDraw(false);
        dm1 dm1Var = new dm1(f72Var.n, context, true);
        this.a = dm1Var;
        dm1Var.setCustomText(nd6.M0(2131753921, null));
        addView(dm1Var);
    }

    public final void a() {
        String str;
        this.d = this.Q.Q.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((d72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    lq6 lq6Var = (lq6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(lq6Var)) {
                        Object obj = hashMap.get(lq6Var);
                        this.f.put(obj, lq6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == lq6Var) {
                                    Object key = entry.getKey();
                                    this.f.put(key, value);
                                    this.h.add(key);
                                    break;
                                }
                                i3++;
                            } else {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < this.e.size()) {
                                        Map.Entry entry2 = (Map.Entry) this.e.get(i4);
                                        Object value2 = entry2.getValue();
                                        if ((value2 instanceof lq6) && (str = ((lq6) value2).I) != null && lq6Var != null && str.equals(lq6Var.I)) {
                                            Object key2 = entry2.getKey();
                                            this.f.put(key2, value2);
                                            this.h.add(key2);
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final PointF b() {
        f72 f72Var = this.Q;
        c72 c72Var = f72Var.K;
        PointF pointF = this.L;
        if (c72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!f72Var.L) {
            RectF e = c72Var.e(c72Var.c());
            RectF e2 = f72Var.K.e(1.0f);
            pointF.x = hm.R1((e.width() / 2.0f) + e2.left, f72Var.E - ((f72Var.H - 0.5f) * f72Var.I), this.H);
            pointF.y = hm.R1((e.height() / 2.0f) + f72Var.K.a.a + e2.top, (f72Var.F - ((f72Var.G - 0.5f) * f72Var.J)) + f72Var.N, this.H);
            return pointF;
        } else {
            RectF e3 = c72Var.e(c72Var.c());
            RectF e4 = f72Var.K.e(1.0f);
            pointF.x = hm.R1((e3.width() / 2.0f) + e4.left, this.I, this.H / this.K);
            pointF.y = hm.R1((e3.height() / 2.0f) + f72Var.K.a.a + e4.top, this.J, this.H / this.K);
            return pointF;
        }
    }

    public final void c() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            ArrayList arrayList2 = ((d72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                c72 c72Var = (c72) arrayList2.get(i2);
                hsa hsaVar = c72Var.s;
                if (hsaVar != null) {
                    hsaVar.b(c72Var.O.z);
                    c72Var.s = null;
                }
            }
            i++;
        }
        arrayList.clear();
        ArrayList arrayList3 = new ArrayList();
        int size = this.h.size();
        int i3 = size - 1;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) this.h.get(i4);
            num.getClass();
            arrayList3.add((lq6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                d72 d72Var = new d72(this);
                d72Var.b(new z62(this.Q, arrayList3), false);
                arrayList.add(d72Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        f72 f72Var;
        fv fvVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.r.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - f72Var.getListTopPadding());
        this.x = (fvVar.getMeasuredHeight() - f72Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((d72) arrayList.get(i)).a() + f;
            float f2 = this.w;
            if ((f >= f2 && f <= this.x) || ((a >= f2 && a <= this.x) || (f <= f2 && a >= this.x))) {
                z = true;
            } else {
                z = false;
            }
            zArr[i] = z;
            i++;
            f = a;
        }
        return zArr;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final int e() {
        int i = this.n + this.r;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            i = (int) (((d72) arrayList.get(i2)).a() + i);
        }
        dm1 dm1Var = this.a;
        if (dm1Var.getMeasuredHeight() <= 0) {
            dm1Var.measure(View.MeasureSpec.makeMeasureSpec(hm.q.x, 1073741824), -2147473649);
        }
        return dm1Var.getMeasuredHeight() + i;
    }

    public final void f(d72 d72Var, lq6 lq6Var, int i) {
        d72 d72Var2;
        ArrayList arrayList = (ArrayList) d72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), lq6Var);
        if (((ArrayList) d72Var.k.f).size() == 11) {
            lq6 lq6Var2 = (lq6) ((ArrayList) d72Var.k.f).get(10);
            ((ArrayList) d72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(d72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    d72Var2 = null;
                } else {
                    d72Var2 = (d72) arrayList2.get(i2);
                }
                if (d72Var2 == null) {
                    d72 d72Var3 = new d72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(lq6Var2);
                    d72Var3.b(new z62(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(d72Var2, lq6Var2, 0);
                }
            }
        }
        d72Var.b(d72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            d72 d72Var = (d72) arrayList.get(i2);
            float a = d72Var.a();
            d72Var.a = f;
            d72Var.b = i;
            f += a;
            i += ((ArrayList) d72Var.k.f).size();
        }
    }

    public final void h() {
        f72 f72Var = this.Q;
        ValueAnimator valueAnimator = f72Var.M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        f72Var.L = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        f72Var.M = ofFloat;
        ofFloat.addUpdateListener(new a72(this, (byte) 0));
        f72Var.M.addListener(new c91(this, (byte) 20));
        f72Var.M.setDuration(200L);
        f72Var.M.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        x62 x62Var = chatAttachAlertPhotoLayout.H;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        j62 j62Var = chatAttachAlertPhotoLayout.F;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.z1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.A1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.C0(false);
            chatAttachAlertPhotoLayout.A0();
            int childCount = j62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = j62Var.getChildAt(i);
                if (childAt instanceof ma8) {
                    int S = RecyclerView.S(childAt);
                    boolean z5 = x62Var.f;
                    boolean z6 = x62Var.d;
                    if (z5 && S > chatAttachAlertPhotoLayout.N0) {
                        S--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                        S--;
                    }
                    ma8 ma8Var = (ma8) childAt;
                    if (o22Var.N2 != 0 || o22Var.B1) {
                        ma8Var.getCheckBox().setVisibility(8);
                    }
                    lq6 e0 = chatAttachAlertPhotoLayout.e0(S);
                    if (e0 != null) {
                        int i2 = e0.C;
                        if (hashMap2.size() > 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z6 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (S == x62Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ma8Var.d(e0, z2, z3, z4, o22Var.c2);
                        if ((o22Var.Z1 instanceof zv1) && o22Var.Q3) {
                            ma8Var.b(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            ma8Var.b(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.Q.b.G1(1);
        }
    }

    @Override
    public final void invalidate() {
        int d = b10.d(45.0f, hm.q.y - a.getCurrentActionBarHeight(), e());
        if (this.s != d) {
            this.s = d;
            requestLayout();
        }
        super.invalidate();
    }

    public final void j() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            d72 d72Var = (d72) arrayList.get(i);
            if (((ArrayList) d72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) d72Var.k.f).size();
                d72 d72Var2 = (d72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) d72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((lq6) ((ArrayList) d72Var2.k.f).remove(0));
                }
                ((ArrayList) d72Var.k.f).addAll(arrayList2);
                d72Var.b(d72Var.k, true);
                d72Var2.b(d72Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fv fvVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float f2;
        c72 c72Var;
        float f3;
        float f4 = this.n;
        f72 f72Var = this.Q;
        int computeVerticalScrollOffset = f72Var.r.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - f72Var.getListTopPadding());
        this.x = (fvVar.getMeasuredHeight() - f72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            d72 d72Var = (d72) arrayList2.get(i4);
            float a = d72Var.a();
            d72Var.a = f5;
            d72Var.b = i5;
            float f6 = this.w;
            if (f5 < f6 || f5 > this.x) {
                float f7 = f5 + a;
                if ((f7 < f6 || f7 > this.x) && (f5 > f6 || f7 < this.x)) {
                    f = a;
                    arrayList = arrayList2;
                    i = size;
                    i2 = i4;
                    i3 = i5;
                    canvas.translate(0.0f, f);
                    f5 += f;
                    i5 = ((ArrayList) d72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = d72Var.h;
            int i6 = d72Var.l;
            s57 s57Var = d72Var.x;
            e72 e72Var = d72Var.z;
            arrayList = arrayList2;
            float interpolation = d72Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - d72Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            Point point = hm.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            float R1 = hm.R1(d72Var.f, d72Var.d, interpolation);
            int width = e72Var.getWidth();
            f72 f72Var2 = e72Var.Q;
            float previewScale = width * R1 * f72Var2.getPreviewScale();
            boolean z2 = z;
            float previewScale2 = f72Var2.getPreviewScale() * hm.R1(d72Var.g, d72Var.e, interpolation) * max;
            if (s57Var != null) {
                f2 = 2.0f;
                d72Var.p = 0.0f;
                float width2 = e72Var.getWidth();
                float f8 = i6;
                d72Var.n = (width2 - Math.max(f8, previewScale)) / 2.0f;
                d72Var.o = (Math.max(f8, previewScale) + e72Var.getWidth()) / 2.0f;
                d72Var.q = Math.max(i6 << 1, previewScale2);
                d72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                s57Var.setBounds((int) d72Var.n, (int) d72Var.p, (int) d72Var.o, (int) d72Var.q);
                if (d72Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (d72Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                s57Var.setAlpha((int) (f3 * 255.0f));
                s57Var.d(canvas, d72Var.y, null);
                d72Var.p += f8;
                d72Var.n += f8;
                d72Var.q -= f8;
                d72Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            d72Var.r = d72Var.o - d72Var.n;
            d72Var.s = d72Var.q - d72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                c72 c72Var2 = (c72) arrayList3.get(i7);
                if (c72Var2 != null && (((c72Var = f72Var2.K) == null || c72Var.b != c72Var2.b) && c72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = d72Var.w;
            RectF rectF = d72Var.t;
            long j = d72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (d72Var.u == null || d72Var.v != j) {
                    d72Var.v = j;
                    d72Var.u = new qnb(h2b.b1(false, nd6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, hm.o());
                }
                float L = hm.L(28.0f) + d72Var.u.c;
                float L2 = hm.L(32.0f);
                float f9 = d72Var.n;
                float f10 = d72Var.r;
                float f11 = f2;
                float z3 = bq1.z(f10, L, f11, f9);
                i = size;
                float f12 = d72Var.p;
                i2 = i4;
                float f13 = d72Var.s;
                i3 = i5;
                rectF.set(z3, bq1.z(f13, L2, f11, f12), te4.e(f10, L, f11, f9), te4.e(f13, L2, f11, f12));
                paint.setColor(1610612736);
                float f14 = L2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                d72Var.u.c(hm.L(14.0f) + (((d72Var.r / f11) + d72Var.n) - (L / f11)), d72Var.p + (d72Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) d72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        dm1 dm1Var = this.a;
        dm1Var.k0(f5, dm1Var.getMeasuredHeight());
        if (dm1Var.S()) {
            dm1Var.I(canvas, true);
            dm1Var.L(canvas, true);
        }
        dm1Var.draw(canvas);
        canvas.restore();
        if (f72Var.K != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (f72Var.K.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        dm1 dm1Var = this.a;
        dm1Var.layout(0, 0, dm1Var.getMeasuredWidth(), dm1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            this.s = b10.d(45.0f, hm.q.y - a.getCurrentActionBarHeight(), e());
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e72.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
