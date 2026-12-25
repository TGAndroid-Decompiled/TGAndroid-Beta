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
public final class s92 extends ViewGroup {
    public long H;
    public r92 I;
    public q92 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final p92 R;
    public int S;
    public final t92 T;
    public final do1 a;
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

    public s92(t92 t92Var, Context context) {
        super(context);
        this.T = t92Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = cn.M(16.0f);
        this.r = cn.M(64.0f);
        this.s = 0;
        this.y = null;
        this.H = 0L;
        this.I = null;
        this.J = null;
        this.K = 0.0f;
        this.O = new PointF();
        this.P = false;
        this.Q = new o1(this, (byte) 18);
        this.R = new p92(this);
        this.S = 0;
        setWillNotDraw(false);
        do1 do1Var = new do1(t92Var.M, context, true);
        this.a = do1Var;
        do1Var.setCustomText(uo6.M0(2131753913, null));
        addView(do1Var);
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
            ArrayList arrayList2 = (ArrayList) ((r92) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    l17 l17Var = (l17) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(l17Var)) {
                        Object obj = hashMap.get(l17Var);
                        this.f.put(obj, l17Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == l17Var) {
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
                                        if ((value2 instanceof l17) && (str = ((l17) value2).I) != null && l17Var != null && str.equals(l17Var.I)) {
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
        t92 t92Var = this.T;
        q92 q92Var = t92Var.b0;
        PointF pointF = this.O;
        if (q92Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!t92Var.c0) {
            RectF e = q92Var.e(q92Var.c());
            RectF e2 = t92Var.b0.e(1.0f);
            pointF.x = cn.V1((e.width() / 2.0f) + e2.left, t92Var.S - ((t92Var.V - 0.5f) * t92Var.W), this.K);
            pointF.y = cn.V1((e.height() / 2.0f) + t92Var.b0.a.a + e2.top, (t92Var.T - ((t92Var.U - 0.5f) * t92Var.a0)) + t92Var.e0, this.K);
            return pointF;
        } else {
            RectF e3 = q92Var.e(q92Var.c());
            RectF e4 = t92Var.b0.e(1.0f);
            pointF.x = cn.V1((e3.width() / 2.0f) + e4.left, this.L, this.K / this.N);
            pointF.y = cn.V1((e3.height() / 2.0f) + t92Var.b0.a.a + e4.top, this.M, this.K / this.N);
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
            ArrayList arrayList2 = ((r92) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                q92 q92Var = (q92) arrayList2.get(i2);
                y7b y7bVar = q92Var.s;
                if (y7bVar != null) {
                    y7bVar.b(q92Var.O.z);
                    q92Var.s = null;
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
            arrayList3.add((l17) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                r92 r92Var = new r92(this);
                r92Var.b(new n92(this.T, arrayList3), false);
                arrayList.add(r92Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        t92 t92Var;
        ew ewVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.T.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - t92Var.getListTopPadding());
        this.x = (ewVar.getMeasuredHeight() - t92Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((r92) arrayList.get(i)).a() + f;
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
            i = (int) (((r92) arrayList.get(i2)).a() + i);
        }
        do1 do1Var = this.a;
        if (do1Var.getMeasuredHeight() <= 0) {
            do1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, 1073741824), -2147473649);
        }
        return do1Var.getMeasuredHeight() + i;
    }

    public final void f(r92 r92Var, l17 l17Var, int i) {
        r92 r92Var2;
        ArrayList arrayList = (ArrayList) r92Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), l17Var);
        if (((ArrayList) r92Var.k.f).size() == 11) {
            l17 l17Var2 = (l17) ((ArrayList) r92Var.k.f).get(10);
            ((ArrayList) r92Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(r92Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    r92Var2 = null;
                } else {
                    r92Var2 = (r92) arrayList2.get(i2);
                }
                if (r92Var2 == null) {
                    r92 r92Var3 = new r92(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(l17Var2);
                    r92Var3.b(new n92(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(r92Var2, l17Var2, 0);
                }
            }
        }
        r92Var.b(r92Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            r92 r92Var = (r92) arrayList.get(i2);
            float a = r92Var.a();
            r92Var.a = f;
            r92Var.b = i;
            f += a;
            i += ((ArrayList) r92Var.k.f).size();
        }
    }

    public final void h() {
        t92 t92Var = this.T;
        ValueAnimator valueAnimator = t92Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        t92Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        t92Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new o92(this, (byte) 0));
        t92Var.d0.addListener(new p01(this, (byte) 22));
        t92Var.d0.setDuration(200L);
        t92Var.d0.start();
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
        l92 l92Var = chatAttachAlertPhotoLayout.V;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        v82 v82Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = v82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = v82Var.getChildAt(i);
                if (childAt instanceof yn8) {
                    int U = RecyclerView.U(childAt);
                    boolean z5 = l92Var.f;
                    boolean z6 = l92Var.d;
                    if (z5 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    yn8 yn8Var = (yn8) childAt;
                    if (y42Var.c2 != 0 || y42Var.L0) {
                        yn8Var.getCheckBox().setVisibility(8);
                    }
                    l17 x0 = chatAttachAlertPhotoLayout.x0(U);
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
                        if (U == l92Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        yn8Var.h(x0, z2, z3, z4, y42Var.r1);
                        if ((y42Var.n1 instanceof wx1) && y42Var.a3) {
                            yn8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            yn8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        y42 y42Var = this.T.d;
        int d = y50.d(45.0f, y42Var.k0 - y42Var.N0(), e);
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
            r92 r92Var = (r92) arrayList.get(i);
            if (((ArrayList) r92Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) r92Var.k.f).size();
                r92 r92Var2 = (r92) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) r92Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((l17) ((ArrayList) r92Var2.k.f).remove(0));
                }
                ((ArrayList) r92Var.k.f).addAll(arrayList2);
                r92Var.b(r92Var.k, true);
                r92Var2.b(r92Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ew ewVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float groupHeightUnit;
        float f2;
        q92 q92Var;
        float f3;
        float f4 = this.n;
        t92 t92Var = this.T;
        int computeVerticalScrollOffset = t92Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - t92Var.getListTopPadding());
        this.x = (ewVar.getMeasuredHeight() - t92Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            r92 r92Var = (r92) arrayList2.get(i4);
            float a = r92Var.a();
            r92Var.a = f5;
            r92Var.b = i5;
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
                    i5 = ((ArrayList) r92Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = r92Var.h;
            int i6 = r92Var.l;
            qg7 qg7Var = r92Var.x;
            s92 s92Var = r92Var.z;
            arrayList = arrayList2;
            float interpolation = r92Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - r92Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            t92 t92Var2 = s92Var.T;
            groupHeightUnit = t92Var2.getGroupHeightUnit();
            float previewScale = t92Var2.getPreviewScale() * cn.V1(r92Var.f, r92Var.d, interpolation) * s92Var.getWidth();
            boolean z2 = z;
            float previewScale2 = t92Var2.getPreviewScale() * cn.V1(r92Var.g, r92Var.e, interpolation) * groupHeightUnit;
            if (qg7Var != null) {
                f2 = 2.0f;
                r92Var.p = 0.0f;
                float width = s92Var.getWidth();
                float f8 = i6;
                r92Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                r92Var.o = (Math.max(f8, previewScale) + s92Var.getWidth()) / 2.0f;
                r92Var.q = Math.max(i6 << 1, previewScale2);
                r92Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                qg7Var.setBounds((int) r92Var.n, (int) r92Var.p, (int) r92Var.o, (int) r92Var.q);
                if (r92Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (r92Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                qg7Var.setAlpha((int) (f3 * 255.0f));
                qg7Var.d(canvas, r92Var.y, null);
                r92Var.p += f8;
                r92Var.n += f8;
                r92Var.q -= f8;
                r92Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            r92Var.r = r92Var.o - r92Var.n;
            r92Var.s = r92Var.q - r92Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                q92 q92Var2 = (q92) arrayList3.get(i7);
                if (q92Var2 != null && (((q92Var = t92Var2.b0) == null || q92Var.b != q92Var2.b) && q92Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = r92Var.w;
            RectF rectF = r92Var.t;
            long j = r92Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (r92Var.u == null || r92Var.v != j) {
                    r92Var.v = j;
                    r92Var.u = new t3c(eib.j1(false, uo6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, cn.o());
                }
                float M = cn.M(28.0f) + r92Var.u.c;
                float M2 = cn.M(32.0f);
                float f9 = r92Var.n;
                float f10 = r92Var.r;
                float f11 = f2;
                float x = bs1.x(f10, M, f11, f9);
                i = size;
                float f12 = r92Var.p;
                i2 = i4;
                float f13 = r92Var.s;
                i3 = i5;
                rectF.set(x, bs1.x(f13, M2, f11, f12), pl4.x(f10, M, f11, f9), pl4.x(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                r92Var.u.c(cn.M(14.0f) + (((r92Var.r / f11) + r92Var.n) - (M / f11)), r92Var.p + (r92Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) r92Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        do1 do1Var = this.a;
        do1Var.f0(f5, do1Var.getMeasuredHeight());
        if (do1Var.T()) {
            do1Var.D(canvas, true);
            do1Var.J(canvas, true);
        }
        do1Var.draw(canvas);
        canvas.restore();
        if (t92Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (t92Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        do1 do1Var = this.a;
        do1Var.layout(0, 0, do1Var.getMeasuredWidth(), do1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            y42 y42Var = this.T.d;
            this.s = y50.d(45.0f, y42Var.k0 - y42Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s92.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
