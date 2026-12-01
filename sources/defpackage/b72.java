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
public final class b72 extends ViewGroup {
    public long E;
    public a72 F;
    public z62 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final y62 O;
    public int P;
    public final c72 Q;
    public final rl1 a;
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

    public b72(c72 c72Var, Context context) {
        super(context);
        this.Q = c72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = gl.M(16.0f);
        this.r = gl.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new y62(this);
        this.P = 0;
        setWillNotDraw(false);
        rl1 rl1Var = new rl1(c72Var.J, context, true);
        this.a = rl1Var;
        rl1Var.setCustomText(ue6.M0(2131753945, null));
        addView(rl1Var);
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
            ArrayList arrayList2 = (ArrayList) ((a72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    rr6 rr6Var = (rr6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(rr6Var)) {
                        Object obj = hashMap.get(rr6Var);
                        this.f.put(obj, rr6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == rr6Var) {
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
                                        if ((value2 instanceof rr6) && (str = ((rr6) value2).I) != null && rr6Var != null && str.equals(rr6Var.I)) {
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
        c72 c72Var = this.Q;
        z62 z62Var = c72Var.V;
        PointF pointF = this.L;
        if (z62Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!c72Var.W) {
            RectF e = z62Var.e(z62Var.c());
            RectF e2 = c72Var.V.e(1.0f);
            pointF.x = gl.S1((e.width() / 2.0f) + e2.left, c72Var.P - ((c72Var.S - 0.5f) * c72Var.T), this.H);
            pointF.y = gl.S1((e.height() / 2.0f) + c72Var.V.a.a + e2.top, (c72Var.Q - ((c72Var.R - 0.5f) * c72Var.U)) + c72Var.b0, this.H);
            return pointF;
        } else {
            RectF e3 = z62Var.e(z62Var.c());
            RectF e4 = c72Var.V.e(1.0f);
            pointF.x = gl.S1((e3.width() / 2.0f) + e4.left, this.I, this.H / this.K);
            pointF.y = gl.S1((e3.height() / 2.0f) + c72Var.V.a.a + e4.top, this.J, this.H / this.K);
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
            ArrayList arrayList2 = ((a72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                z62 z62Var = (z62) arrayList2.get(i2);
                hua huaVar = z62Var.s;
                if (huaVar != null) {
                    huaVar.b(z62Var.O.z);
                    z62Var.s = null;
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
            arrayList3.add((rr6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                a72 a72Var = new a72(this);
                a72Var.b(new w62(this.Q, arrayList3), false);
                arrayList.add(a72Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        c72 c72Var;
        eu euVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - c72Var.getListTopPadding());
        this.x = (euVar.getMeasuredHeight() - c72Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((a72) arrayList.get(i)).a() + f;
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
            i = (int) (((a72) arrayList.get(i2)).a() + i);
        }
        rl1 rl1Var = this.a;
        if (rl1Var.getMeasuredHeight() <= 0) {
            rl1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, 1073741824), -2147473649);
        }
        return rl1Var.getMeasuredHeight() + i;
    }

    public final void f(a72 a72Var, rr6 rr6Var, int i) {
        a72 a72Var2;
        ArrayList arrayList = (ArrayList) a72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), rr6Var);
        if (((ArrayList) a72Var.k.f).size() == 11) {
            rr6 rr6Var2 = (rr6) ((ArrayList) a72Var.k.f).get(10);
            ((ArrayList) a72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(a72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    a72Var2 = null;
                } else {
                    a72Var2 = (a72) arrayList2.get(i2);
                }
                if (a72Var2 == null) {
                    a72 a72Var3 = new a72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(rr6Var2);
                    a72Var3.b(new w62(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(a72Var2, rr6Var2, 0);
                }
            }
        }
        a72Var.b(a72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            a72 a72Var = (a72) arrayList.get(i2);
            float a = a72Var.a();
            a72Var.a = f;
            a72Var.b = i;
            f += a;
            i += ((ArrayList) a72Var.k.f).size();
        }
    }

    public final void h() {
        c72 c72Var = this.Q;
        ValueAnimator valueAnimator = c72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        c72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        c72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new x62(this, (byte) 0));
        c72Var.a0.addListener(new n81(this, (byte) 19));
        c72Var.a0.setDuration(200L);
        c72Var.a0.start();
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
        u62 u62Var = chatAttachAlertPhotoLayout.S;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        f62 f62Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.L1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.R0(false);
            chatAttachAlertPhotoLayout.P0();
            int childCount = f62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = f62Var.getChildAt(i);
                if (childAt instanceof jc8) {
                    int S = RecyclerView.S(childAt);
                    boolean z5 = u62Var.f;
                    boolean z6 = u62Var.d;
                    if (z5 && S > chatAttachAlertPhotoLayout.Y0) {
                        S--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                        S--;
                    }
                    jc8 jc8Var = (jc8) childAt;
                    if (j22Var.Z1 != 0 || j22Var.I0) {
                        jc8Var.getCheckBox().setVisibility(8);
                    }
                    rr6 t0 = chatAttachAlertPhotoLayout.t0(S);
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
                        if (S == u62Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        jc8Var.e(t0, z2, z3, z4, j22Var.o1);
                        if ((j22Var.k1 instanceof ov1) && j22Var.X2) {
                            jc8Var.c(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            jc8Var.c(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        j22 j22Var = this.Q.d;
        int d = m00.d(45.0f, j22Var.h0 - j22Var.N0(), e);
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
            a72 a72Var = (a72) arrayList.get(i);
            if (((ArrayList) a72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) a72Var.k.f).size();
                a72 a72Var2 = (a72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) a72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((rr6) ((ArrayList) a72Var2.k.f).remove(0));
                }
                ((ArrayList) a72Var.k.f).addAll(arrayList2);
                a72Var.b(a72Var.k, true);
                a72Var2.b(a72Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        eu euVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float groupHeightUnit;
        float f2;
        z62 z62Var;
        float f3;
        float f4 = this.n;
        c72 c72Var = this.Q;
        int computeVerticalScrollOffset = c72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - c72Var.getListTopPadding());
        this.x = (euVar.getMeasuredHeight() - c72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            a72 a72Var = (a72) arrayList2.get(i4);
            float a = a72Var.a();
            a72Var.a = f5;
            a72Var.b = i5;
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
                    i5 = ((ArrayList) a72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = a72Var.h;
            int i6 = a72Var.l;
            y67 y67Var = a72Var.x;
            b72 b72Var = a72Var.z;
            arrayList = arrayList2;
            float interpolation = a72Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - a72Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            c72 c72Var2 = b72Var.Q;
            groupHeightUnit = c72Var2.getGroupHeightUnit();
            float previewScale = c72Var2.getPreviewScale() * gl.S1(a72Var.f, a72Var.d, interpolation) * b72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = c72Var2.getPreviewScale() * gl.S1(a72Var.g, a72Var.e, interpolation) * groupHeightUnit;
            if (y67Var != null) {
                f2 = 2.0f;
                a72Var.p = 0.0f;
                float width = b72Var.getWidth();
                float f8 = i6;
                a72Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                a72Var.o = (Math.max(f8, previewScale) + b72Var.getWidth()) / 2.0f;
                a72Var.q = Math.max(i6 << 1, previewScale2);
                a72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                y67Var.setBounds((int) a72Var.n, (int) a72Var.p, (int) a72Var.o, (int) a72Var.q);
                if (a72Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (a72Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                y67Var.setAlpha((int) (f3 * 255.0f));
                y67Var.d(canvas, a72Var.y, null);
                a72Var.p += f8;
                a72Var.n += f8;
                a72Var.q -= f8;
                a72Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            a72Var.r = a72Var.o - a72Var.n;
            a72Var.s = a72Var.q - a72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                z62 z62Var2 = (z62) arrayList3.get(i7);
                if (z62Var2 != null && (((z62Var = c72Var2.V) == null || z62Var.b != z62Var2.b) && z62Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = a72Var.w;
            RectF rectF = a72Var.t;
            long j = a72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (a72Var.u == null || a72Var.v != j) {
                    a72Var.v = j;
                    a72Var.u = new ppb(i4b.a1(false, ue6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, gl.o());
                }
                float M = gl.M(28.0f) + a72Var.u.c;
                float M2 = gl.M(32.0f);
                float f9 = a72Var.n;
                float f10 = a72Var.r;
                float f11 = f2;
                float z3 = pp1.z(f10, M, f11, f9);
                i = size;
                float f12 = a72Var.p;
                i2 = i4;
                float f13 = a72Var.s;
                i3 = i5;
                rectF.set(z3, pp1.z(f13, M2, f11, f12), nf4.e(f10, M, f11, f9), nf4.e(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                a72Var.u.c(gl.M(14.0f) + (((a72Var.r / f11) + a72Var.n) - (M / f11)), a72Var.p + (a72Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) a72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        rl1 rl1Var = this.a;
        rl1Var.j0(f5, rl1Var.getMeasuredHeight());
        if (rl1Var.R()) {
            rl1Var.G(canvas, true);
            rl1Var.J(canvas, true);
        }
        rl1Var.draw(canvas);
        canvas.restore();
        if (c72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (c72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        rl1 rl1Var = this.a;
        rl1Var.layout(0, 0, rl1Var.getMeasuredWidth(), rl1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            j22 j22Var = this.Q.d;
            this.s = m00.d(45.0f, j22Var.h0 - j22Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b72.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
