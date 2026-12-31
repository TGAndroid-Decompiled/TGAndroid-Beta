package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class j62 extends ViewGroup {
    public long H;
    public i62 I;
    public h62 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final g62 R;
    public int S;
    public final k62 T;
    public final wl1 a;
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

    public j62(k62 k62Var, Context context) {
        super(context);
        this.T = k62Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = pm.M(16.0f);
        this.r = pm.M(64.0f);
        this.s = 0;
        this.y = null;
        this.H = 0L;
        this.I = null;
        this.J = null;
        this.K = 0.0f;
        this.O = new PointF();
        this.P = false;
        this.Q = new o1(this, (byte) 19);
        this.R = new g62(this);
        this.S = 0;
        setWillNotDraw(false);
        wl1 wl1Var = new wl1(k62Var.M, context, true);
        this.a = wl1Var;
        wl1Var.setCustomText(rf6.M0(2131753913, null));
        addView(wl1Var);
    }

    public final void a() {
        String str;
        this.d = this.T.h0.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((i62) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ds6 ds6Var = (ds6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(ds6Var)) {
                        Object obj = hashMap.get(ds6Var);
                        this.f.put(obj, ds6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == ds6Var) {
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
                                        if ((value2 instanceof ds6) && (str = ((ds6) value2).I) != null && ds6Var != null && str.equals(ds6Var.I)) {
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
        k62 k62Var = this.T;
        h62 h62Var = k62Var.b0;
        PointF pointF = this.O;
        if (h62Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!k62Var.c0) {
            RectF e = h62Var.e(h62Var.c());
            RectF e2 = k62Var.b0.e(1.0f);
            pointF.x = pm.V1((e.width() / 2.0f) + e2.left, k62Var.S - ((k62Var.V - 0.5f) * k62Var.W), this.K);
            pointF.y = pm.V1((e.height() / 2.0f) + k62Var.b0.a.a + e2.top, (k62Var.T - ((k62Var.U - 0.5f) * k62Var.a0)) + k62Var.e0, this.K);
            return pointF;
        } else {
            RectF e3 = h62Var.e(h62Var.c());
            RectF e4 = k62Var.b0.e(1.0f);
            pointF.x = pm.V1((e3.width() / 2.0f) + e4.left, this.L, this.K / this.N);
            pointF.y = pm.V1((e3.height() / 2.0f) + k62Var.b0.a.a + e4.top, this.M, this.K / this.N);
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
            ArrayList arrayList2 = ((i62) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                h62 h62Var = (h62) arrayList2.get(i2);
                rsa rsaVar = h62Var.s;
                if (rsaVar != null) {
                    rsaVar.b(h62Var.O.z);
                    h62Var.s = null;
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
            arrayList3.add((ds6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                i62 i62Var = new i62(this);
                i62Var.b(new e62(this.T, arrayList3), false);
                arrayList.add(i62Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        k62 k62Var;
        pv pvVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.T.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - k62Var.getListTopPadding());
        this.x = (pvVar.getMeasuredHeight() - k62Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((i62) arrayList.get(i)).a() + f;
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
            i = (int) (((i62) arrayList.get(i2)).a() + i);
        }
        wl1 wl1Var = this.a;
        if (wl1Var.getMeasuredHeight() <= 0) {
            wl1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, 1073741824), -2147473649);
        }
        return wl1Var.getMeasuredHeight() + i;
    }

    public final void f(i62 i62Var, ds6 ds6Var, int i) {
        i62 i62Var2;
        ArrayList arrayList = (ArrayList) i62Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), ds6Var);
        if (((ArrayList) i62Var.k.f).size() == 11) {
            ds6 ds6Var2 = (ds6) ((ArrayList) i62Var.k.f).get(10);
            ((ArrayList) i62Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(i62Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    i62Var2 = null;
                } else {
                    i62Var2 = (i62) arrayList2.get(i2);
                }
                if (i62Var2 == null) {
                    i62 i62Var3 = new i62(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ds6Var2);
                    i62Var3.b(new e62(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(i62Var2, ds6Var2, 0);
                }
            }
        }
        i62Var.b(i62Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i62 i62Var = (i62) arrayList.get(i2);
            float a = i62Var.a();
            i62Var.a = f;
            i62Var.b = i;
            f += a;
            i += ((ArrayList) i62Var.k.f).size();
        }
    }

    public final void h() {
        k62 k62Var = this.T;
        ValueAnimator valueAnimator = k62Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        k62Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        k62Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new f62(this, (byte) 0));
        k62Var.d0.addListener(new hz0(this, (byte) 21));
        k62Var.d0.setDuration(200L);
        k62Var.d0.start();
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
        c62 c62Var = chatAttachAlertPhotoLayout.V;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = n52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof id8) {
                    int U = RecyclerView.U(childAt);
                    boolean z5 = c62Var.f;
                    boolean z6 = c62Var.d;
                    if (z5 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    id8 id8Var = (id8) childAt;
                    if (s12Var.c2 != 0 || s12Var.L0) {
                        id8Var.getCheckBox().setVisibility(8);
                    }
                    ds6 w0 = chatAttachAlertPhotoLayout.w0(U);
                    if (w0 != null) {
                        int i2 = w0.C;
                        if (hashMap2.size() > 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z6 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (U == c62Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        id8Var.h(w0, z2, z3, z4, s12Var.r1);
                        if ((s12Var.n1 instanceof wu1) && s12Var.a3) {
                            id8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            id8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.T.d.m1(1);
        }
    }

    @Override
    public final void invalidate() {
        int e = e();
        s12 s12Var = this.T.d;
        int d = c50.d(45.0f, s12Var.k0 - s12Var.N0(), e);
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
            i62 i62Var = (i62) arrayList.get(i);
            if (((ArrayList) i62Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) i62Var.k.f).size();
                i62 i62Var2 = (i62) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) i62Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((ds6) ((ArrayList) i62Var2.k.f).remove(0));
                }
                ((ArrayList) i62Var.k.f).addAll(arrayList2);
                i62Var.b(i62Var.k, true);
                i62Var2.b(i62Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        pv pvVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float groupHeightUnit;
        float f2;
        h62 h62Var;
        float f3;
        float f4 = this.n;
        k62 k62Var = this.T;
        int computeVerticalScrollOffset = k62Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - k62Var.getListTopPadding());
        this.x = (pvVar.getMeasuredHeight() - k62Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            i62 i62Var = (i62) arrayList2.get(i4);
            float a = i62Var.a();
            i62Var.a = f5;
            i62Var.b = i5;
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
                    i5 = ((ArrayList) i62Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = i62Var.h;
            int i6 = i62Var.l;
            c77 c77Var = i62Var.x;
            j62 j62Var = i62Var.z;
            arrayList = arrayList2;
            float interpolation = i62Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - i62Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            k62 k62Var2 = j62Var.T;
            groupHeightUnit = k62Var2.getGroupHeightUnit();
            float previewScale = k62Var2.getPreviewScale() * pm.V1(i62Var.f, i62Var.d, interpolation) * j62Var.getWidth();
            boolean z2 = z;
            float previewScale2 = k62Var2.getPreviewScale() * pm.V1(i62Var.g, i62Var.e, interpolation) * groupHeightUnit;
            if (c77Var != null) {
                f2 = 2.0f;
                i62Var.p = 0.0f;
                float width = j62Var.getWidth();
                float f8 = i6;
                i62Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                i62Var.o = (Math.max(f8, previewScale) + j62Var.getWidth()) / 2.0f;
                i62Var.q = Math.max(i6 << 1, previewScale2);
                i62Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                c77Var.setBounds((int) i62Var.n, (int) i62Var.p, (int) i62Var.o, (int) i62Var.q);
                if (i62Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (i62Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                c77Var.setAlpha((int) (f3 * 255.0f));
                c77Var.d(canvas, i62Var.y, null);
                i62Var.p += f8;
                i62Var.n += f8;
                i62Var.q -= f8;
                i62Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            i62Var.r = i62Var.o - i62Var.n;
            i62Var.s = i62Var.q - i62Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                h62 h62Var2 = (h62) arrayList3.get(i7);
                if (h62Var2 != null && (((h62Var = k62Var2.b0) == null || h62Var.b != h62Var2.b) && h62Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = i62Var.w;
            RectF rectF = i62Var.t;
            long j = i62Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (i62Var.u == null || i62Var.v != j) {
                    i62Var.v = j;
                    i62Var.u = new ore(n2b.j1(false, rf6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, pm.o());
                }
                float M = pm.M(28.0f) + i62Var.u.c;
                float M2 = pm.M(32.0f);
                float f9 = i62Var.n;
                float f10 = i62Var.r;
                float f11 = f2;
                float x = vp1.x(f10, M, f11, f9);
                i = size;
                float f12 = i62Var.p;
                i2 = i4;
                float f13 = i62Var.s;
                i3 = i5;
                rectF.set(x, vp1.x(f13, M2, f11, f12), of4.y(f10, M, f11, f9), of4.y(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                i62Var.u.c(pm.M(14.0f) + (((i62Var.r / f11) + i62Var.n) - (M / f11)), i62Var.p + (i62Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) i62Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        wl1 wl1Var = this.a;
        wl1Var.f0(f5, wl1Var.getMeasuredHeight());
        if (wl1Var.U()) {
            wl1Var.B(canvas, true);
            wl1Var.H(canvas, true);
        }
        wl1Var.draw(canvas);
        canvas.restore();
        if (k62Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (k62Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wl1 wl1Var = this.a;
        wl1Var.layout(0, 0, wl1Var.getMeasuredWidth(), wl1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            s12 s12Var = this.T.d;
            this.s = c50.d(45.0f, s12Var.k0 - s12Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j62.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
