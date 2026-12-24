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
public final class u92 extends ViewGroup {
    public long H;
    public t92 I;
    public s92 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final r92 R;
    public int S;
    public final v92 T;
    public final fo1 a;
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

    public u92(v92 v92Var, Context context) {
        super(context);
        this.T = v92Var;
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
        this.R = new r92(this);
        this.S = 0;
        setWillNotDraw(false);
        fo1 fo1Var = new fo1(v92Var.M, context, true);
        this.a = fo1Var;
        fo1Var.setCustomText(xo6.M0(2131753913, null));
        addView(fo1Var);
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
            ArrayList arrayList2 = (ArrayList) ((t92) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    a27 a27Var = (a27) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(a27Var)) {
                        Object obj = hashMap.get(a27Var);
                        this.f.put(obj, a27Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == a27Var) {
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
                                        if ((value2 instanceof a27) && (str = ((a27) value2).I) != null && a27Var != null && str.equals(a27Var.I)) {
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
        v92 v92Var = this.T;
        s92 s92Var = v92Var.b0;
        PointF pointF = this.O;
        if (s92Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!v92Var.c0) {
            RectF e = s92Var.e(s92Var.c());
            RectF e2 = v92Var.b0.e(1.0f);
            pointF.x = cn.V1((e.width() / 2.0f) + e2.left, v92Var.S - ((v92Var.V - 0.5f) * v92Var.W), this.K);
            pointF.y = cn.V1((e.height() / 2.0f) + v92Var.b0.a.a + e2.top, (v92Var.T - ((v92Var.U - 0.5f) * v92Var.a0)) + v92Var.e0, this.K);
            return pointF;
        } else {
            RectF e3 = s92Var.e(s92Var.c());
            RectF e4 = v92Var.b0.e(1.0f);
            pointF.x = cn.V1((e3.width() / 2.0f) + e4.left, this.L, this.K / this.N);
            pointF.y = cn.V1((e3.height() / 2.0f) + v92Var.b0.a.a + e4.top, this.M, this.K / this.N);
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
            ArrayList arrayList2 = ((t92) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                s92 s92Var = (s92) arrayList2.get(i2);
                x8b x8bVar = s92Var.s;
                if (x8bVar != null) {
                    x8bVar.b(s92Var.O.z);
                    s92Var.s = null;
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
            arrayList3.add((a27) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                t92 t92Var = new t92(this);
                t92Var.b(new p92(this.T, arrayList3), false);
                arrayList.add(t92Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        v92 v92Var;
        ew ewVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.T.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - v92Var.getListTopPadding());
        this.x = (ewVar.getMeasuredHeight() - v92Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((t92) arrayList.get(i)).a() + f;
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
            i = (int) (((t92) arrayList.get(i2)).a() + i);
        }
        fo1 fo1Var = this.a;
        if (fo1Var.getMeasuredHeight() <= 0) {
            fo1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, 1073741824), -2147473649);
        }
        return fo1Var.getMeasuredHeight() + i;
    }

    public final void f(t92 t92Var, a27 a27Var, int i) {
        t92 t92Var2;
        ArrayList arrayList = (ArrayList) t92Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), a27Var);
        if (((ArrayList) t92Var.k.f).size() == 11) {
            a27 a27Var2 = (a27) ((ArrayList) t92Var.k.f).get(10);
            ((ArrayList) t92Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(t92Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    t92Var2 = null;
                } else {
                    t92Var2 = (t92) arrayList2.get(i2);
                }
                if (t92Var2 == null) {
                    t92 t92Var3 = new t92(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(a27Var2);
                    t92Var3.b(new p92(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(t92Var2, a27Var2, 0);
                }
            }
        }
        t92Var.b(t92Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            t92 t92Var = (t92) arrayList.get(i2);
            float a = t92Var.a();
            t92Var.a = f;
            t92Var.b = i;
            f += a;
            i += ((ArrayList) t92Var.k.f).size();
        }
    }

    public final void h() {
        v92 v92Var = this.T;
        ValueAnimator valueAnimator = v92Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        v92Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        v92Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new q92(this, (byte) 0));
        v92Var.d0.addListener(new q01(this, (byte) 22));
        v92Var.d0.setDuration(200L);
        v92Var.d0.start();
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
        n92 n92Var = chatAttachAlertPhotoLayout.V;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        x82 x82Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = x82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = x82Var.getChildAt(i);
                if (childAt instanceof yo8) {
                    int U = RecyclerView.U(childAt);
                    boolean z5 = n92Var.f;
                    boolean z6 = n92Var.d;
                    if (z5 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    yo8 yo8Var = (yo8) childAt;
                    if (a52Var.c2 != 0 || a52Var.L0) {
                        yo8Var.getCheckBox().setVisibility(8);
                    }
                    a27 x0 = chatAttachAlertPhotoLayout.x0(U);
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
                        if (U == n92Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        yo8Var.h(x0, z2, z3, z4, a52Var.r1);
                        if ((a52Var.n1 instanceof yx1) && a52Var.a3) {
                            yo8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            yo8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        a52 a52Var = this.T.d;
        int d = y50.d(45.0f, a52Var.k0 - a52Var.N0(), e);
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
            t92 t92Var = (t92) arrayList.get(i);
            if (((ArrayList) t92Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) t92Var.k.f).size();
                t92 t92Var2 = (t92) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) t92Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((a27) ((ArrayList) t92Var2.k.f).remove(0));
                }
                ((ArrayList) t92Var.k.f).addAll(arrayList2);
                t92Var.b(t92Var.k, true);
                t92Var2.b(t92Var2.k, true);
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
        s92 s92Var;
        float f3;
        float f4 = this.n;
        v92 v92Var = this.T;
        int computeVerticalScrollOffset = v92Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - v92Var.getListTopPadding());
        this.x = (ewVar.getMeasuredHeight() - v92Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            t92 t92Var = (t92) arrayList2.get(i4);
            float a = t92Var.a();
            t92Var.a = f5;
            t92Var.b = i5;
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
                    i5 = ((ArrayList) t92Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = t92Var.h;
            int i6 = t92Var.l;
            fh7 fh7Var = t92Var.x;
            u92 u92Var = t92Var.z;
            arrayList = arrayList2;
            float interpolation = t92Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - t92Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            v92 v92Var2 = u92Var.T;
            groupHeightUnit = v92Var2.getGroupHeightUnit();
            float previewScale = v92Var2.getPreviewScale() * cn.V1(t92Var.f, t92Var.d, interpolation) * u92Var.getWidth();
            boolean z2 = z;
            float previewScale2 = v92Var2.getPreviewScale() * cn.V1(t92Var.g, t92Var.e, interpolation) * groupHeightUnit;
            if (fh7Var != null) {
                f2 = 2.0f;
                t92Var.p = 0.0f;
                float width = u92Var.getWidth();
                float f8 = i6;
                t92Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                t92Var.o = (Math.max(f8, previewScale) + u92Var.getWidth()) / 2.0f;
                t92Var.q = Math.max(i6 << 1, previewScale2);
                t92Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                fh7Var.setBounds((int) t92Var.n, (int) t92Var.p, (int) t92Var.o, (int) t92Var.q);
                if (t92Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (t92Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                fh7Var.setAlpha((int) (f3 * 255.0f));
                fh7Var.d(canvas, t92Var.y, null);
                t92Var.p += f8;
                t92Var.n += f8;
                t92Var.q -= f8;
                t92Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            t92Var.r = t92Var.o - t92Var.n;
            t92Var.s = t92Var.q - t92Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                s92 s92Var2 = (s92) arrayList3.get(i7);
                if (s92Var2 != null && (((s92Var = v92Var2.b0) == null || s92Var.b != s92Var2.b) && s92Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = t92Var.w;
            RectF rectF = t92Var.t;
            long j = t92Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (t92Var.u == null || t92Var.v != j) {
                    t92Var.v = j;
                    t92Var.u = new z4c(djb.j1(false, xo6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, cn.o());
                }
                float M = cn.M(28.0f) + t92Var.u.c;
                float M2 = cn.M(32.0f);
                float f9 = t92Var.n;
                float f10 = t92Var.r;
                float f11 = f2;
                float x = ds1.x(f10, M, f11, f9);
                i = size;
                float f12 = t92Var.p;
                i2 = i4;
                float f13 = t92Var.s;
                i3 = i5;
                rectF.set(x, ds1.x(f13, M2, f11, f12), rl4.x(f10, M, f11, f9), rl4.x(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                t92Var.u.c(cn.M(14.0f) + (((t92Var.r / f11) + t92Var.n) - (M / f11)), t92Var.p + (t92Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) t92Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        fo1 fo1Var = this.a;
        fo1Var.f0(f5, fo1Var.getMeasuredHeight());
        if (fo1Var.T()) {
            fo1Var.D(canvas, true);
            fo1Var.J(canvas, true);
        }
        fo1Var.draw(canvas);
        canvas.restore();
        if (v92Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (v92Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fo1 fo1Var = this.a;
        fo1Var.layout(0, 0, fo1Var.getMeasuredWidth(), fo1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            a52 a52Var = this.T.d;
            this.s = y50.d(45.0f, a52Var.k0 - a52Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u92.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
