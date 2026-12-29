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
    public long H;
    public n72 I;
    public m72 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final l72 R;
    public int S;
    public final p72 T;
    public final pm1 a;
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
        this.T = p72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = nm.M(16.0f);
        this.r = nm.M(64.0f);
        this.s = 0;
        this.y = null;
        this.H = 0L;
        this.I = null;
        this.J = null;
        this.K = 0.0f;
        this.O = new PointF();
        this.P = false;
        this.Q = new o1(this, (byte) 19);
        this.R = new l72(this);
        this.S = 0;
        setWillNotDraw(false);
        pm1 pm1Var = new pm1(p72Var.M, context, true);
        this.a = pm1Var;
        pm1Var.setCustomText(fj6.M0(2131753913, null));
        addView(pm1Var);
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
            ArrayList arrayList2 = (ArrayList) ((n72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    bw6 bw6Var = (bw6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(bw6Var)) {
                        Object obj = hashMap.get(bw6Var);
                        this.f.put(obj, bw6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == bw6Var) {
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
                                        if ((value2 instanceof bw6) && (str = ((bw6) value2).I) != null && bw6Var != null && str.equals(bw6Var.I)) {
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
        p72 p72Var = this.T;
        m72 m72Var = p72Var.b0;
        PointF pointF = this.O;
        if (m72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!p72Var.c0) {
            RectF e = m72Var.e(m72Var.c());
            RectF e2 = p72Var.b0.e(1.0f);
            pointF.x = nm.V1((e.width() / 2.0f) + e2.left, p72Var.S - ((p72Var.V - 0.5f) * p72Var.W), this.K);
            pointF.y = nm.V1((e.height() / 2.0f) + p72Var.b0.a.a + e2.top, (p72Var.T - ((p72Var.U - 0.5f) * p72Var.a0)) + p72Var.e0, this.K);
            return pointF;
        } else {
            RectF e3 = m72Var.e(m72Var.c());
            RectF e4 = p72Var.b0.e(1.0f);
            pointF.x = nm.V1((e3.width() / 2.0f) + e4.left, this.L, this.K / this.N);
            pointF.y = nm.V1((e3.height() / 2.0f) + p72Var.b0.a.a + e4.top, this.M, this.K / this.N);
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
                jza jzaVar = m72Var.s;
                if (jzaVar != null) {
                    jzaVar.b(m72Var.O.z);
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
            arrayList3.add((bw6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                n72 n72Var = new n72(this);
                n72Var.b(new j72(this.T, arrayList3), false);
                arrayList.add(n72Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        p72 p72Var;
        ov ovVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.T.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - p72Var.getListTopPadding());
        this.x = (ovVar.getMeasuredHeight() - p72Var.getListTopPadding()) + computeVerticalScrollOffset;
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
        pm1 pm1Var = this.a;
        if (pm1Var.getMeasuredHeight() <= 0) {
            pm1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, 1073741824), -2147473649);
        }
        return pm1Var.getMeasuredHeight() + i;
    }

    public final void f(n72 n72Var, bw6 bw6Var, int i) {
        n72 n72Var2;
        ArrayList arrayList = (ArrayList) n72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), bw6Var);
        if (((ArrayList) n72Var.k.f).size() == 11) {
            bw6 bw6Var2 = (bw6) ((ArrayList) n72Var.k.f).get(10);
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
                    arrayList3.add(bw6Var2);
                    n72Var3.b(new j72(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(n72Var2, bw6Var2, 0);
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
        p72 p72Var = this.T;
        ValueAnimator valueAnimator = p72Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        p72Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        p72Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new k72(this, (byte) 0));
        p72Var.d0.addListener(new sz0(this, (byte) 21));
        p72Var.d0.setDuration(200L);
        p72Var.d0.start();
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
        h72 h72Var = chatAttachAlertPhotoLayout.V;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        r62 r62Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = r62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = r62Var.getChildAt(i);
                if (childAt instanceof ei8) {
                    int U = RecyclerView.U(childAt);
                    boolean z5 = h72Var.f;
                    boolean z6 = h72Var.d;
                    if (z5 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    ei8 ei8Var = (ei8) childAt;
                    if (w22Var.c2 != 0 || w22Var.L0) {
                        ei8Var.getCheckBox().setVisibility(8);
                    }
                    bw6 x0 = chatAttachAlertPhotoLayout.x0(U);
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
                        if (U == h72Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ei8Var.h(x0, z2, z3, z4, w22Var.r1);
                        if ((w22Var.n1 instanceof yv1) && w22Var.a3) {
                            ei8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            ei8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        w22 w22Var = this.T.d;
        int d = h50.d(45.0f, w22Var.k0 - w22Var.N0(), e);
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
                    arrayList2.add((bw6) ((ArrayList) n72Var2.k.f).remove(0));
                }
                ((ArrayList) n72Var.k.f).addAll(arrayList2);
                n72Var.b(n72Var.k, true);
                n72Var2.b(n72Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ov ovVar;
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
        p72 p72Var = this.T;
        int computeVerticalScrollOffset = p72Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - p72Var.getListTopPadding());
        this.x = (ovVar.getMeasuredHeight() - p72Var.getListTopPadding()) + computeVerticalScrollOffset;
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
            db7 db7Var = n72Var.x;
            o72 o72Var = n72Var.z;
            arrayList = arrayList2;
            float interpolation = n72Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - n72Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            p72 p72Var2 = o72Var.T;
            groupHeightUnit = p72Var2.getGroupHeightUnit();
            float previewScale = p72Var2.getPreviewScale() * nm.V1(n72Var.f, n72Var.d, interpolation) * o72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = p72Var2.getPreviewScale() * nm.V1(n72Var.g, n72Var.e, interpolation) * groupHeightUnit;
            if (db7Var != null) {
                f2 = 2.0f;
                n72Var.p = 0.0f;
                float width = o72Var.getWidth();
                float f8 = i6;
                n72Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                n72Var.o = (Math.max(f8, previewScale) + o72Var.getWidth()) / 2.0f;
                n72Var.q = Math.max(i6 << 1, previewScale2);
                n72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                db7Var.setBounds((int) n72Var.n, (int) n72Var.p, (int) n72Var.o, (int) n72Var.q);
                if (n72Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (n72Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                db7Var.setAlpha((int) (f3 * 255.0f));
                db7Var.d(canvas, n72Var.y, null);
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
                if (m72Var2 != null && (((m72Var = p72Var2.b0) == null || m72Var.b != m72Var2.b) && m72Var2.a(canvas, false))) {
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
                    n72Var.u = new mie(l9b.j1(false, fj6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, nm.o());
                }
                float M = nm.M(28.0f) + n72Var.u.c;
                float M2 = nm.M(32.0f);
                float f9 = n72Var.n;
                float f10 = n72Var.r;
                float f11 = f2;
                float x = oq1.x(f10, M, f11, f9);
                i = size;
                float f12 = n72Var.p;
                i2 = i4;
                float f13 = n72Var.s;
                i3 = i5;
                rectF.set(x, oq1.x(f13, M2, f11, f12), sh4.x(f10, M, f11, f9), sh4.x(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                n72Var.u.c(nm.M(14.0f) + (((n72Var.r / f11) + n72Var.n) - (M / f11)), n72Var.p + (n72Var.s / f11), 1.0f, -1, canvas);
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
        pm1 pm1Var = this.a;
        pm1Var.h0(f5, pm1Var.getMeasuredHeight());
        if (pm1Var.W()) {
            pm1Var.D(canvas, true);
            pm1Var.L(canvas, true);
        }
        pm1Var.draw(canvas);
        canvas.restore();
        if (p72Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (p72Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pm1 pm1Var = this.a;
        pm1Var.layout(0, 0, pm1Var.getMeasuredWidth(), pm1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            w22 w22Var = this.T.d;
            this.s = h50.d(45.0f, w22Var.k0 - w22Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o72.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
