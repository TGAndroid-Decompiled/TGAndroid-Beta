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
public final class n92 extends ViewGroup {
    public long H;
    public m92 I;
    public l92 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final k92 R;
    public int S;
    public final o92 T;
    public final zn1 a;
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

    public n92(o92 o92Var, Context context) {
        super(context);
        this.T = o92Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = an.M(16.0f);
        this.r = an.M(64.0f);
        this.s = 0;
        this.y = null;
        this.H = 0L;
        this.I = null;
        this.J = null;
        this.K = 0.0f;
        this.O = new PointF();
        this.P = false;
        this.Q = new o1(this, (byte) 18);
        this.R = new k92(this);
        this.S = 0;
        setWillNotDraw(false);
        zn1 zn1Var = new zn1(o92Var.M, context, true);
        this.a = zn1Var;
        zn1Var.setCustomText(qo6.M0(2131753913, null));
        addView(zn1Var);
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
            ArrayList arrayList2 = (ArrayList) ((m92) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    t17 t17Var = (t17) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(t17Var)) {
                        Object obj = hashMap.get(t17Var);
                        this.f.put(obj, t17Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == t17Var) {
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
                                        if ((value2 instanceof t17) && (str = ((t17) value2).I) != null && t17Var != null && str.equals(t17Var.I)) {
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
        o92 o92Var = this.T;
        l92 l92Var = o92Var.b0;
        PointF pointF = this.O;
        if (l92Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!o92Var.c0) {
            RectF e = l92Var.e(l92Var.c());
            RectF e2 = o92Var.b0.e(1.0f);
            pointF.x = an.V1((e.width() / 2.0f) + e2.left, o92Var.S - ((o92Var.V - 0.5f) * o92Var.W), this.K);
            pointF.y = an.V1((e.height() / 2.0f) + o92Var.b0.a.a + e2.top, (o92Var.T - ((o92Var.U - 0.5f) * o92Var.a0)) + o92Var.e0, this.K);
            return pointF;
        } else {
            RectF e3 = l92Var.e(l92Var.c());
            RectF e4 = o92Var.b0.e(1.0f);
            pointF.x = an.V1((e3.width() / 2.0f) + e4.left, this.L, this.K / this.N);
            pointF.y = an.V1((e3.height() / 2.0f) + o92Var.b0.a.a + e4.top, this.M, this.K / this.N);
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
            ArrayList arrayList2 = ((m92) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                l92 l92Var = (l92) arrayList2.get(i2);
                q8b q8bVar = l92Var.s;
                if (q8bVar != null) {
                    q8bVar.b(l92Var.O.z);
                    l92Var.s = null;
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
            arrayList3.add((t17) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                m92 m92Var = new m92(this);
                m92Var.b(new i92(this.T, arrayList3), false);
                arrayList.add(m92Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        o92 o92Var;
        cw cwVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.T.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - o92Var.getListTopPadding());
        this.x = (cwVar.getMeasuredHeight() - o92Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((m92) arrayList.get(i)).a() + f;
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
            i = (int) (((m92) arrayList.get(i2)).a() + i);
        }
        zn1 zn1Var = this.a;
        if (zn1Var.getMeasuredHeight() <= 0) {
            zn1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, 1073741824), -2147473649);
        }
        return zn1Var.getMeasuredHeight() + i;
    }

    public final void f(m92 m92Var, t17 t17Var, int i) {
        m92 m92Var2;
        ArrayList arrayList = (ArrayList) m92Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), t17Var);
        if (((ArrayList) m92Var.k.f).size() == 11) {
            t17 t17Var2 = (t17) ((ArrayList) m92Var.k.f).get(10);
            ((ArrayList) m92Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(m92Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    m92Var2 = null;
                } else {
                    m92Var2 = (m92) arrayList2.get(i2);
                }
                if (m92Var2 == null) {
                    m92 m92Var3 = new m92(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(t17Var2);
                    m92Var3.b(new i92(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(m92Var2, t17Var2, 0);
                }
            }
        }
        m92Var.b(m92Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            m92 m92Var = (m92) arrayList.get(i2);
            float a = m92Var.a();
            m92Var.a = f;
            m92Var.b = i;
            f += a;
            i += ((ArrayList) m92Var.k.f).size();
        }
    }

    public final void h() {
        o92 o92Var = this.T;
        ValueAnimator valueAnimator = o92Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        o92Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        o92Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new j92(this, (byte) 0));
        o92Var.d0.addListener(new k01(this, (byte) 22));
        o92Var.d0.setDuration(200L);
        o92Var.d0.start();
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
        g92 g92Var = chatAttachAlertPhotoLayout.V;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = q82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = q82Var.getChildAt(i);
                if (childAt instanceof uo8) {
                    int U = RecyclerView.U(childAt);
                    boolean z5 = g92Var.f;
                    boolean z6 = g92Var.d;
                    if (z5 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    uo8 uo8Var = (uo8) childAt;
                    if (t42Var.c2 != 0 || t42Var.L0) {
                        uo8Var.getCheckBox().setVisibility(8);
                    }
                    t17 x0 = chatAttachAlertPhotoLayout.x0(U);
                    if (x0 != null) {
                        int i2 = x0.C;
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
                        if (U == g92Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        uo8Var.h(x0, z2, z3, z4, t42Var.r1);
                        if ((t42Var.n1 instanceof rx1) && t42Var.a3) {
                            uo8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            uo8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        t42 t42Var = this.T.d;
        int d = w50.d(45.0f, t42Var.k0 - t42Var.N0(), e);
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
            m92 m92Var = (m92) arrayList.get(i);
            if (((ArrayList) m92Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) m92Var.k.f).size();
                m92 m92Var2 = (m92) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) m92Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((t17) ((ArrayList) m92Var2.k.f).remove(0));
                }
                ((ArrayList) m92Var.k.f).addAll(arrayList2);
                m92Var.b(m92Var.k, true);
                m92Var2.b(m92Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cw cwVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float groupHeightUnit;
        float f2;
        l92 l92Var;
        float f3;
        float f4 = this.n;
        o92 o92Var = this.T;
        int computeVerticalScrollOffset = o92Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - o92Var.getListTopPadding());
        this.x = (cwVar.getMeasuredHeight() - o92Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            m92 m92Var = (m92) arrayList2.get(i4);
            float a = m92Var.a();
            m92Var.a = f5;
            m92Var.b = i5;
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
                    i5 = ((ArrayList) m92Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = m92Var.h;
            int i6 = m92Var.l;
            vg7 vg7Var = m92Var.x;
            n92 n92Var = m92Var.z;
            arrayList = arrayList2;
            float interpolation = m92Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - m92Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            o92 o92Var2 = n92Var.T;
            groupHeightUnit = o92Var2.getGroupHeightUnit();
            float previewScale = o92Var2.getPreviewScale() * an.V1(m92Var.f, m92Var.d, interpolation) * n92Var.getWidth();
            boolean z2 = z;
            float previewScale2 = o92Var2.getPreviewScale() * an.V1(m92Var.g, m92Var.e, interpolation) * groupHeightUnit;
            if (vg7Var != null) {
                f2 = 2.0f;
                m92Var.p = 0.0f;
                float width = n92Var.getWidth();
                float f8 = i6;
                m92Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                m92Var.o = (Math.max(f8, previewScale) + n92Var.getWidth()) / 2.0f;
                m92Var.q = Math.max(i6 << 1, previewScale2);
                m92Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                vg7Var.setBounds((int) m92Var.n, (int) m92Var.p, (int) m92Var.o, (int) m92Var.q);
                if (m92Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (m92Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                vg7Var.setAlpha((int) (f3 * 255.0f));
                vg7Var.d(canvas, m92Var.y, null);
                m92Var.p += f8;
                m92Var.n += f8;
                m92Var.q -= f8;
                m92Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            m92Var.r = m92Var.o - m92Var.n;
            m92Var.s = m92Var.q - m92Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                l92 l92Var2 = (l92) arrayList3.get(i7);
                if (l92Var2 != null && (((l92Var = o92Var2.b0) == null || l92Var.b != l92Var2.b) && l92Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = m92Var.w;
            RectF rectF = m92Var.t;
            long j = m92Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (m92Var.u == null || m92Var.v != j) {
                    m92Var.v = j;
                    m92Var.u = new eod(wib.j1(false, qo6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, an.o());
                }
                float M = an.M(28.0f) + m92Var.u.c;
                float M2 = an.M(32.0f);
                float f9 = m92Var.n;
                float f10 = m92Var.r;
                float f11 = f2;
                float x = xr1.x(f10, M, f11, f9);
                i = size;
                float f12 = m92Var.p;
                i2 = i4;
                float f13 = m92Var.s;
                i3 = i5;
                rectF.set(x, xr1.x(f13, M2, f11, f12), kl4.x(f10, M, f11, f9), kl4.x(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                m92Var.u.c(an.M(14.0f) + (((m92Var.r / f11) + m92Var.n) - (M / f11)), m92Var.p + (m92Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) m92Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        zn1 zn1Var = this.a;
        zn1Var.g0(f5, zn1Var.getMeasuredHeight());
        if (zn1Var.T()) {
            zn1Var.B(canvas, true);
            zn1Var.H(canvas, true);
        }
        zn1Var.draw(canvas);
        canvas.restore();
        if (o92Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (o92Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zn1 zn1Var = this.a;
        zn1Var.layout(0, 0, zn1Var.getMeasuredWidth(), zn1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            t42 t42Var = this.T.d;
            this.s = w50.d(45.0f, t42Var.k0 - t42Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n92.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
