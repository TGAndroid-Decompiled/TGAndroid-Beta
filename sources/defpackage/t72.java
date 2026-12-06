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
public final class t72 extends ViewGroup {
    public long E;
    public s72 F;
    public r72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final q72 O;
    public int P;
    public final u72 Q;
    public final km1 a;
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

    public t72(u72 u72Var, Context context) {
        super(context);
        this.Q = u72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = ul.M(16.0f);
        this.r = ul.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new q72(this);
        this.P = 0;
        setWillNotDraw(false);
        km1 km1Var = new km1(u72Var.J, context, true);
        this.a = km1Var;
        km1Var.setCustomText(fg6.M0(2131753945, null));
        addView(km1Var);
    }

    public final void a() {
        String str;
        this.d = this.Q.e0.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((s72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ct6 ct6Var = (ct6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(ct6Var)) {
                        Object obj = hashMap.get(ct6Var);
                        this.f.put(obj, ct6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == ct6Var) {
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
                                        if ((value2 instanceof ct6) && (str = ((ct6) value2).I) != null && ct6Var != null && str.equals(ct6Var.I)) {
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
        u72 u72Var = this.Q;
        r72 r72Var = u72Var.V;
        PointF pointF = this.L;
        if (r72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!u72Var.W) {
            RectF e = r72Var.e(r72Var.c());
            RectF e2 = u72Var.V.e(1.0f);
            pointF.x = ul.T1((e.width() / 2.0f) + e2.left, u72Var.P - ((u72Var.S - 0.5f) * u72Var.T), this.H);
            pointF.y = ul.T1((e.height() / 2.0f) + u72Var.V.a.a + e2.top, (u72Var.Q - ((u72Var.R - 0.5f) * u72Var.U)) + u72Var.b0, this.H);
            return pointF;
        } else {
            RectF e3 = r72Var.e(r72Var.c());
            RectF e4 = u72Var.V.e(1.0f);
            pointF.x = ul.T1((e3.width() / 2.0f) + e4.left, this.I, this.H / this.K);
            pointF.y = ul.T1((e3.height() / 2.0f) + u72Var.V.a.a + e4.top, this.J, this.H / this.K);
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
            ArrayList arrayList2 = ((s72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                r72 r72Var = (r72) arrayList2.get(i2);
                zwa zwaVar = r72Var.s;
                if (zwaVar != null) {
                    zwaVar.b(r72Var.O.z);
                    r72Var.s = null;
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
            arrayList3.add((ct6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                s72 s72Var = new s72(this);
                s72Var.b(new o72(this.Q, arrayList3), false);
                arrayList.add(s72Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        u72 u72Var;
        xu xuVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - u72Var.getListTopPadding());
        this.x = (xuVar.getMeasuredHeight() - u72Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((s72) arrayList.get(i)).a() + f;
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
            i = (int) (((s72) arrayList.get(i2)).a() + i);
        }
        km1 km1Var = this.a;
        if (km1Var.getMeasuredHeight() <= 0) {
            km1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, 1073741824), -2147473649);
        }
        return km1Var.getMeasuredHeight() + i;
    }

    public final void f(s72 s72Var, ct6 ct6Var, int i) {
        s72 s72Var2;
        ArrayList arrayList = (ArrayList) s72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), ct6Var);
        if (((ArrayList) s72Var.k.f).size() == 11) {
            ct6 ct6Var2 = (ct6) ((ArrayList) s72Var.k.f).get(10);
            ((ArrayList) s72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(s72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    s72Var2 = null;
                } else {
                    s72Var2 = (s72) arrayList2.get(i2);
                }
                if (s72Var2 == null) {
                    s72 s72Var3 = new s72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ct6Var2);
                    s72Var3.b(new o72(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(s72Var2, ct6Var2, 0);
                }
            }
        }
        s72Var.b(s72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            s72 s72Var = (s72) arrayList.get(i2);
            float a = s72Var.a();
            s72Var.a = f;
            s72Var.b = i;
            f += a;
            i += ((ArrayList) s72Var.k.f).size();
        }
    }

    public final void h() {
        u72 u72Var = this.Q;
        ValueAnimator valueAnimator = u72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        u72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        u72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new p72(this, (byte) 0));
        u72Var.a0.addListener(new f91(this, (byte) 19));
        u72Var.a0.setDuration(200L);
        u72Var.a0.start();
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
        m72 m72Var = chatAttachAlertPhotoLayout.S;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        x62 x62Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.L1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.R0(false);
            chatAttachAlertPhotoLayout.P0();
            int childCount = x62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = x62Var.getChildAt(i);
                if (childAt instanceof se8) {
                    int S = RecyclerView.S(childAt);
                    boolean z5 = m72Var.f;
                    boolean z6 = m72Var.d;
                    if (z5 && S > chatAttachAlertPhotoLayout.Y0) {
                        S--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                        S--;
                    }
                    se8 se8Var = (se8) childAt;
                    if (b32Var.Z1 != 0 || b32Var.I0) {
                        se8Var.getCheckBox().setVisibility(8);
                    }
                    ct6 t0 = chatAttachAlertPhotoLayout.t0(S);
                    if (t0 != null) {
                        int i2 = t0.C;
                        if (hashMap2.size() > 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z6 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (S == m72Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        se8Var.e(t0, z2, z3, z4, b32Var.o1);
                        if ((b32Var.k1 instanceof gw1) && b32Var.X2) {
                            se8Var.c(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            se8Var.c(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.Q.d.m1(1);
        }
    }

    @Override
    public final void invalidate() {
        int e = e();
        b32 b32Var = this.Q.d;
        int d = f10.d(45.0f, b32Var.h0 - b32Var.N0(), e);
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
            s72 s72Var = (s72) arrayList.get(i);
            if (((ArrayList) s72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) s72Var.k.f).size();
                s72 s72Var2 = (s72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) s72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((ct6) ((ArrayList) s72Var2.k.f).remove(0));
                }
                ((ArrayList) s72Var.k.f).addAll(arrayList2);
                s72Var.b(s72Var.k, true);
                s72Var2.b(s72Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xu xuVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float groupHeightUnit;
        float f2;
        r72 r72Var;
        float f3;
        float f4 = this.n;
        u72 u72Var = this.Q;
        int computeVerticalScrollOffset = u72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - u72Var.getListTopPadding());
        this.x = (xuVar.getMeasuredHeight() - u72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            s72 s72Var = (s72) arrayList2.get(i4);
            float a = s72Var.a();
            s72Var.a = f5;
            s72Var.b = i5;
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
                    i5 = ((ArrayList) s72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = s72Var.h;
            int i6 = s72Var.l;
            j87 j87Var = s72Var.x;
            t72 t72Var = s72Var.z;
            arrayList = arrayList2;
            float interpolation = s72Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - s72Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            u72 u72Var2 = t72Var.Q;
            groupHeightUnit = u72Var2.getGroupHeightUnit();
            float previewScale = u72Var2.getPreviewScale() * ul.T1(s72Var.f, s72Var.d, interpolation) * t72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = u72Var2.getPreviewScale() * ul.T1(s72Var.g, s72Var.e, interpolation) * groupHeightUnit;
            if (j87Var != null) {
                f2 = 2.0f;
                s72Var.p = 0.0f;
                float width = t72Var.getWidth();
                float f8 = i6;
                s72Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                s72Var.o = (Math.max(f8, previewScale) + t72Var.getWidth()) / 2.0f;
                s72Var.q = Math.max(i6 << 1, previewScale2);
                s72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                j87Var.setBounds((int) s72Var.n, (int) s72Var.p, (int) s72Var.o, (int) s72Var.q);
                if (s72Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (s72Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                j87Var.setAlpha((int) (f3 * 255.0f));
                j87Var.d(canvas, s72Var.y, null);
                s72Var.p += f8;
                s72Var.n += f8;
                s72Var.q -= f8;
                s72Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            s72Var.r = s72Var.o - s72Var.n;
            s72Var.s = s72Var.q - s72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                r72 r72Var2 = (r72) arrayList3.get(i7);
                if (r72Var2 != null && (((r72Var = u72Var2.V) == null || r72Var.b != r72Var2.b) && r72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = s72Var.w;
            RectF rectF = s72Var.t;
            long j = s72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (s72Var.u == null || s72Var.v != j) {
                    s72Var.v = j;
                    s72Var.u = new hsb(c7b.b1(false, fg6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, ul.o());
                }
                float M = ul.M(28.0f) + s72Var.u.c;
                float M2 = ul.M(32.0f);
                float f9 = s72Var.n;
                float f10 = s72Var.r;
                float f11 = f2;
                float y = iq1.y(f10, M, f11, f9);
                i = size;
                float f12 = s72Var.p;
                i2 = i4;
                float f13 = s72Var.s;
                i3 = i5;
                rectF.set(y, iq1.y(f13, M2, f11, f12), xg4.e(f10, M, f11, f9), xg4.e(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                s72Var.u.c(ul.M(14.0f) + (((s72Var.r / f11) + s72Var.n) - (M / f11)), s72Var.p + (s72Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) s72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        km1 km1Var = this.a;
        km1Var.j0(f5, km1Var.getMeasuredHeight());
        if (km1Var.S()) {
            km1Var.H(canvas, true);
            km1Var.L(canvas, true);
        }
        km1Var.draw(canvas);
        canvas.restore();
        if (u72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (u72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        km1 km1Var = this.a;
        km1Var.layout(0, 0, km1Var.getMeasuredWidth(), km1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            b32 b32Var = this.Q.d;
            this.s = f10.d(45.0f, b32Var.h0 - b32Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t72.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
