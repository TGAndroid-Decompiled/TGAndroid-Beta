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
public final class o72 extends ViewGroup {
    public long E;
    public n72 F;
    public m72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final l72 O;
    public int P;
    public final p72 Q;
    public final em1 a;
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

    public o72(p72 p72Var, Context context) {
        super(context);
        this.Q = p72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = ol.M(16.0f);
        this.r = ol.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new l72(this);
        this.P = 0;
        setWillNotDraw(false);
        em1 em1Var = new em1(p72Var.J, context, true);
        this.a = em1Var;
        em1Var.setCustomText(of6.M0(2131753945, null));
        addView(em1Var);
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
            ArrayList arrayList2 = (ArrayList) ((n72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ks6 ks6Var = (ks6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(ks6Var)) {
                        Object obj = hashMap.get(ks6Var);
                        this.f.put(obj, ks6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == ks6Var) {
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
                                        if ((value2 instanceof ks6) && (str = ((ks6) value2).I) != null && ks6Var != null && str.equals(ks6Var.I)) {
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
        p72 p72Var = this.Q;
        m72 m72Var = p72Var.V;
        PointF pointF = this.L;
        if (m72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!p72Var.W) {
            RectF e = m72Var.e(m72Var.c());
            RectF e2 = p72Var.V.e(1.0f);
            pointF.x = ol.S1((e.width() / 2.0f) + e2.left, p72Var.P - ((p72Var.S - 0.5f) * p72Var.T), this.H);
            pointF.y = ol.S1((e.height() / 2.0f) + p72Var.V.a.a + e2.top, (p72Var.Q - ((p72Var.R - 0.5f) * p72Var.U)) + p72Var.b0, this.H);
            return pointF;
        } else {
            RectF e3 = m72Var.e(m72Var.c());
            RectF e4 = p72Var.V.e(1.0f);
            pointF.x = ol.S1((e3.width() / 2.0f) + e4.left, this.I, this.H / this.K);
            pointF.y = ol.S1((e3.height() / 2.0f) + p72Var.V.a.a + e4.top, this.J, this.H / this.K);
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
            ArrayList arrayList2 = ((n72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                m72 m72Var = (m72) arrayList2.get(i2);
                dva dvaVar = m72Var.s;
                if (dvaVar != null) {
                    dvaVar.b(m72Var.O.z);
                    m72Var.s = null;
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
            arrayList3.add((ks6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                n72 n72Var = new n72(this);
                n72Var.b(new j72(this.Q, arrayList3), false);
                arrayList.add(n72Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        p72 p72Var;
        ru ruVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - p72Var.getListTopPadding());
        this.x = (ruVar.getMeasuredHeight() - p72Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((n72) arrayList.get(i)).a() + f;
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
            i = (int) (((n72) arrayList.get(i2)).a() + i);
        }
        em1 em1Var = this.a;
        if (em1Var.getMeasuredHeight() <= 0) {
            em1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, 1073741824), -2147473649);
        }
        return em1Var.getMeasuredHeight() + i;
    }

    public final void f(n72 n72Var, ks6 ks6Var, int i) {
        n72 n72Var2;
        ArrayList arrayList = (ArrayList) n72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), ks6Var);
        if (((ArrayList) n72Var.k.f).size() == 11) {
            ks6 ks6Var2 = (ks6) ((ArrayList) n72Var.k.f).get(10);
            ((ArrayList) n72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(n72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    n72Var2 = null;
                } else {
                    n72Var2 = (n72) arrayList2.get(i2);
                }
                if (n72Var2 == null) {
                    n72 n72Var3 = new n72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ks6Var2);
                    n72Var3.b(new j72(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(n72Var2, ks6Var2, 0);
                }
            }
        }
        n72Var.b(n72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            n72 n72Var = (n72) arrayList.get(i2);
            float a = n72Var.a();
            n72Var.a = f;
            n72Var.b = i;
            f += a;
            i += ((ArrayList) n72Var.k.f).size();
        }
    }

    public final void h() {
        p72 p72Var = this.Q;
        ValueAnimator valueAnimator = p72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        p72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        p72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new k72(this, (byte) 0));
        p72Var.a0.addListener(new z81(this, (byte) 19));
        p72Var.a0.setDuration(200L);
        p72Var.a0.start();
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
        h72 h72Var = chatAttachAlertPhotoLayout.S;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        s62 s62Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.L1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.R0(false);
            chatAttachAlertPhotoLayout.P0();
            int childCount = s62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof cd8) {
                    int S = RecyclerView.S(childAt);
                    boolean z5 = h72Var.f;
                    boolean z6 = h72Var.d;
                    if (z5 && S > chatAttachAlertPhotoLayout.Y0) {
                        S--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                        S--;
                    }
                    cd8 cd8Var = (cd8) childAt;
                    if (w22Var.Z1 != 0 || w22Var.I0) {
                        cd8Var.getCheckBox().setVisibility(8);
                    }
                    ks6 t0 = chatAttachAlertPhotoLayout.t0(S);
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
                        if (S == h72Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        cd8Var.e(t0, z2, z3, z4, w22Var.o1);
                        if ((w22Var.k1 instanceof bw1) && w22Var.X2) {
                            cd8Var.c(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            cd8Var.c(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        w22 w22Var = this.Q.d;
        int d = z00.d(45.0f, w22Var.h0 - w22Var.N0(), e);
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
            n72 n72Var = (n72) arrayList.get(i);
            if (((ArrayList) n72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) n72Var.k.f).size();
                n72 n72Var2 = (n72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) n72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((ks6) ((ArrayList) n72Var2.k.f).remove(0));
                }
                ((ArrayList) n72Var.k.f).addAll(arrayList2);
                n72Var.b(n72Var.k, true);
                n72Var2.b(n72Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ru ruVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float groupHeightUnit;
        float f2;
        m72 m72Var;
        float f3;
        float f4 = this.n;
        p72 p72Var = this.Q;
        int computeVerticalScrollOffset = p72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - p72Var.getListTopPadding());
        this.x = (ruVar.getMeasuredHeight() - p72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            n72 n72Var = (n72) arrayList2.get(i4);
            float a = n72Var.a();
            n72Var.a = f5;
            n72Var.b = i5;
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
                    i5 = ((ArrayList) n72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = n72Var.h;
            int i6 = n72Var.l;
            r77 r77Var = n72Var.x;
            o72 o72Var = n72Var.z;
            arrayList = arrayList2;
            float interpolation = n72Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - n72Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            p72 p72Var2 = o72Var.Q;
            groupHeightUnit = p72Var2.getGroupHeightUnit();
            float previewScale = p72Var2.getPreviewScale() * ol.S1(n72Var.f, n72Var.d, interpolation) * o72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = p72Var2.getPreviewScale() * ol.S1(n72Var.g, n72Var.e, interpolation) * groupHeightUnit;
            if (r77Var != null) {
                f2 = 2.0f;
                n72Var.p = 0.0f;
                float width = o72Var.getWidth();
                float f8 = i6;
                n72Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                n72Var.o = (Math.max(f8, previewScale) + o72Var.getWidth()) / 2.0f;
                n72Var.q = Math.max(i6 << 1, previewScale2);
                n72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                r77Var.setBounds((int) n72Var.n, (int) n72Var.p, (int) n72Var.o, (int) n72Var.q);
                if (n72Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (n72Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                r77Var.setAlpha((int) (f3 * 255.0f));
                r77Var.d(canvas, n72Var.y, null);
                n72Var.p += f8;
                n72Var.n += f8;
                n72Var.q -= f8;
                n72Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            n72Var.r = n72Var.o - n72Var.n;
            n72Var.s = n72Var.q - n72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                m72 m72Var2 = (m72) arrayList3.get(i7);
                if (m72Var2 != null && (((m72Var = p72Var2.V) == null || m72Var.b != m72Var2.b) && m72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = n72Var.w;
            RectF rectF = n72Var.t;
            long j = n72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (n72Var.u == null || n72Var.v != j) {
                    n72Var.v = j;
                    n72Var.u = new mqb(e5b.b1(false, of6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, ol.o());
                }
                float M = ol.M(28.0f) + n72Var.u.c;
                float M2 = ol.M(32.0f);
                float f9 = n72Var.n;
                float f10 = n72Var.r;
                float f11 = f2;
                float z3 = cq1.z(f10, M, f11, f9);
                i = size;
                float f12 = n72Var.p;
                i2 = i4;
                float f13 = n72Var.s;
                i3 = i5;
                rectF.set(z3, cq1.z(f13, M2, f11, f12), ig4.e(f10, M, f11, f9), ig4.e(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                n72Var.u.c(ol.M(14.0f) + (((n72Var.r / f11) + n72Var.n) - (M / f11)), n72Var.p + (n72Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) n72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        em1 em1Var = this.a;
        em1Var.k0(f5, em1Var.getMeasuredHeight());
        if (em1Var.T()) {
            em1Var.J(canvas, true);
            em1Var.M(canvas, true);
        }
        em1Var.draw(canvas);
        canvas.restore();
        if (p72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (p72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        em1 em1Var = this.a;
        em1Var.layout(0, 0, em1Var.getMeasuredWidth(), em1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            w22 w22Var = this.Q.d;
            this.s = z00.d(45.0f, w22Var.h0 - w22Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o72.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
