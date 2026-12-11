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
public final class u72 extends ViewGroup {
    public long E;
    public t72 F;
    public s72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final r72 O;
    public int P;
    public final v72 Q;
    public final mm1 a;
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

    public u72(v72 v72Var, Context context) {
        super(context);
        this.Q = v72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = am.M(16.0f);
        this.r = am.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new r72(this);
        this.P = 0;
        setWillNotDraw(false);
        mm1 mm1Var = new mm1(v72Var.J, context, true);
        this.a = mm1Var;
        mm1Var.setCustomText(jh6.M0(2131753945, null));
        addView(mm1Var);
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
            ArrayList arrayList2 = (ArrayList) ((t72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    vt6 vt6Var = (vt6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(vt6Var)) {
                        Object obj = hashMap.get(vt6Var);
                        this.f.put(obj, vt6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == vt6Var) {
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
                                        if ((value2 instanceof vt6) && (str = ((vt6) value2).I) != null && vt6Var != null && str.equals(vt6Var.I)) {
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
        v72 v72Var = this.Q;
        s72 s72Var = v72Var.V;
        PointF pointF = this.L;
        if (s72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!v72Var.W) {
            RectF e = s72Var.e(s72Var.c());
            RectF e2 = v72Var.V.e(1.0f);
            pointF.x = am.U1((e.width() / 2.0f) + e2.left, v72Var.P - ((v72Var.S - 0.5f) * v72Var.T), this.H);
            pointF.y = am.U1((e.height() / 2.0f) + v72Var.V.a.a + e2.top, (v72Var.Q - ((v72Var.R - 0.5f) * v72Var.U)) + v72Var.b0, this.H);
            return pointF;
        } else {
            RectF e3 = s72Var.e(s72Var.c());
            RectF e4 = v72Var.V.e(1.0f);
            pointF.x = am.U1((e3.width() / 2.0f) + e4.left, this.I, this.H / this.K);
            pointF.y = am.U1((e3.height() / 2.0f) + v72Var.V.a.a + e4.top, this.J, this.H / this.K);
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
            ArrayList arrayList2 = ((t72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                s72 s72Var = (s72) arrayList2.get(i2);
                pxa pxaVar = s72Var.s;
                if (pxaVar != null) {
                    pxaVar.b(s72Var.O.z);
                    s72Var.s = null;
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
            arrayList3.add((vt6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                t72 t72Var = new t72(this);
                t72Var.b(new p72(this.Q, arrayList3), false);
                arrayList.add(t72Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        v72 v72Var;
        bv bvVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - v72Var.getListTopPadding());
        this.x = (bvVar.getMeasuredHeight() - v72Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((t72) arrayList.get(i)).a() + f;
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
            i = (int) (((t72) arrayList.get(i2)).a() + i);
        }
        mm1 mm1Var = this.a;
        if (mm1Var.getMeasuredHeight() <= 0) {
            mm1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, 1073741824), -2147473649);
        }
        return mm1Var.getMeasuredHeight() + i;
    }

    public final void f(t72 t72Var, vt6 vt6Var, int i) {
        t72 t72Var2;
        ArrayList arrayList = (ArrayList) t72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), vt6Var);
        if (((ArrayList) t72Var.k.f).size() == 11) {
            vt6 vt6Var2 = (vt6) ((ArrayList) t72Var.k.f).get(10);
            ((ArrayList) t72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(t72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    t72Var2 = null;
                } else {
                    t72Var2 = (t72) arrayList2.get(i2);
                }
                if (t72Var2 == null) {
                    t72 t72Var3 = new t72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(vt6Var2);
                    t72Var3.b(new p72(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(t72Var2, vt6Var2, 0);
                }
            }
        }
        t72Var.b(t72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            t72 t72Var = (t72) arrayList.get(i2);
            float a = t72Var.a();
            t72Var.a = f;
            t72Var.b = i;
            f += a;
            i += ((ArrayList) t72Var.k.f).size();
        }
    }

    public final void h() {
        v72 v72Var = this.Q;
        ValueAnimator valueAnimator = v72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        v72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        v72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new q72(this, (byte) 0));
        v72Var.a0.addListener(new l91(this, (byte) 19));
        v72Var.a0.setDuration(200L);
        v72Var.a0.start();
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
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        y62 y62Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.L1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.R0(false);
            chatAttachAlertPhotoLayout.P0();
            int childCount = y62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = y62Var.getChildAt(i);
                if (childAt instanceof of8) {
                    int S = RecyclerView.S(childAt);
                    boolean z5 = n72Var.f;
                    boolean z6 = n72Var.d;
                    if (z5 && S > chatAttachAlertPhotoLayout.Y0) {
                        S--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                        S--;
                    }
                    of8 of8Var = (of8) childAt;
                    if (b32Var.Z1 != 0 || b32Var.I0) {
                        of8Var.getCheckBox().setVisibility(8);
                    }
                    vt6 t0 = chatAttachAlertPhotoLayout.t0(S);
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
                        if (S == n72Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        of8Var.e(t0, z2, z3, z4, b32Var.o1);
                        if ((b32Var.k1 instanceof hw1) && b32Var.X2) {
                            of8Var.c(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            of8Var.c(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        int d = j10.d(45.0f, b32Var.h0 - b32Var.N0(), e);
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
            t72 t72Var = (t72) arrayList.get(i);
            if (((ArrayList) t72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) t72Var.k.f).size();
                t72 t72Var2 = (t72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) t72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((vt6) ((ArrayList) t72Var2.k.f).remove(0));
                }
                ((ArrayList) t72Var.k.f).addAll(arrayList2);
                t72Var.b(t72Var.k, true);
                t72Var2.b(t72Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        bv bvVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float groupHeightUnit;
        float f2;
        s72 s72Var;
        float f3;
        float f4 = this.n;
        v72 v72Var = this.Q;
        int computeVerticalScrollOffset = v72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - v72Var.getListTopPadding());
        this.x = (bvVar.getMeasuredHeight() - v72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            t72 t72Var = (t72) arrayList2.get(i4);
            float a = t72Var.a();
            t72Var.a = f5;
            t72Var.b = i5;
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
                    i5 = ((ArrayList) t72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = t72Var.h;
            int i6 = t72Var.l;
            b97 b97Var = t72Var.x;
            u72 u72Var = t72Var.z;
            arrayList = arrayList2;
            float interpolation = t72Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - t72Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            v72 v72Var2 = u72Var.Q;
            groupHeightUnit = v72Var2.getGroupHeightUnit();
            float previewScale = v72Var2.getPreviewScale() * am.U1(t72Var.f, t72Var.d, interpolation) * u72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = v72Var2.getPreviewScale() * am.U1(t72Var.g, t72Var.e, interpolation) * groupHeightUnit;
            if (b97Var != null) {
                f2 = 2.0f;
                t72Var.p = 0.0f;
                float width = u72Var.getWidth();
                float f8 = i6;
                t72Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                t72Var.o = (Math.max(f8, previewScale) + u72Var.getWidth()) / 2.0f;
                t72Var.q = Math.max(i6 << 1, previewScale2);
                t72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                b97Var.setBounds((int) t72Var.n, (int) t72Var.p, (int) t72Var.o, (int) t72Var.q);
                if (t72Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (t72Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                b97Var.setAlpha((int) (f3 * 255.0f));
                b97Var.d(canvas, t72Var.y, null);
                t72Var.p += f8;
                t72Var.n += f8;
                t72Var.q -= f8;
                t72Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            t72Var.r = t72Var.o - t72Var.n;
            t72Var.s = t72Var.q - t72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                s72 s72Var2 = (s72) arrayList3.get(i7);
                if (s72Var2 != null && (((s72Var = v72Var2.V) == null || s72Var.b != s72Var2.b) && s72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = t72Var.w;
            RectF rectF = t72Var.t;
            long j = t72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (t72Var.u == null || t72Var.v != j) {
                    t72Var.v = j;
                    t72Var.u = new ysb(t7b.c1(false, jh6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, am.o());
                }
                float M = am.M(28.0f) + t72Var.u.c;
                float M2 = am.M(32.0f);
                float f9 = t72Var.n;
                float f10 = t72Var.r;
                float f11 = f2;
                float y = kq1.y(f10, M, f11, f9);
                i = size;
                float f12 = t72Var.p;
                i2 = i4;
                float f13 = t72Var.s;
                i3 = i5;
                rectF.set(y, kq1.y(f13, M2, f11, f12), ah4.e(f10, M, f11, f9), ah4.e(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                t72Var.u.c(am.M(14.0f) + (((t72Var.r / f11) + t72Var.n) - (M / f11)), t72Var.p + (t72Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) t72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        mm1 mm1Var = this.a;
        mm1Var.i0(f5, mm1Var.getMeasuredHeight());
        if (mm1Var.Q()) {
            mm1Var.E(canvas, true);
            mm1Var.H(canvas, true);
        }
        mm1Var.draw(canvas);
        canvas.restore();
        if (v72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (v72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mm1 mm1Var = this.a;
        mm1Var.layout(0, 0, mm1Var.getMeasuredWidth(), mm1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            b32 b32Var = this.Q.d;
            this.s = j10.d(45.0f, b32Var.h0 - b32Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u72.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
