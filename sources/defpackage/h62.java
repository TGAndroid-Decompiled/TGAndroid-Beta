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
public final class h62 extends ViewGroup {
    public long E;
    public g62 F;
    public f62 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final e62 O;
    public int P;
    public final i62 Q;
    public final fl1 a;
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

    public h62(i62 i62Var, Context context) {
        super(context);
        this.Q = i62Var;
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
        this.N = new p1(this, (byte) 16);
        this.O = new e62(this);
        this.P = 0;
        setWillNotDraw(false);
        fl1 fl1Var = new fl1(i62Var.n, context, true);
        this.a = fl1Var;
        fl1Var.setCustomText(sc6.M0(2131753945, null));
        addView(fl1Var);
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
            ArrayList arrayList2 = (ArrayList) ((g62) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    rp6 rp6Var = (rp6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(rp6Var)) {
                        Object obj = hashMap.get(rp6Var);
                        this.f.put(obj, rp6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == rp6Var) {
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
                                        if ((value2 instanceof rp6) && (str = ((rp6) value2).I) != null && rp6Var != null && str.equals(rp6Var.I)) {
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
        i62 i62Var = this.Q;
        f62 f62Var = i62Var.K;
        PointF pointF = this.L;
        if (f62Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!i62Var.L) {
            RectF e = f62Var.e(f62Var.c());
            RectF e2 = i62Var.K.e(1.0f);
            pointF.x = gl.S1((e.width() / 2.0f) + e2.left, i62Var.E - ((i62Var.H - 0.5f) * i62Var.I), this.H);
            pointF.y = gl.S1((e.height() / 2.0f) + i62Var.K.a.a + e2.top, (i62Var.F - ((i62Var.G - 0.5f) * i62Var.J)) + i62Var.N, this.H);
            return pointF;
        } else {
            RectF e3 = f62Var.e(f62Var.c());
            RectF e4 = i62Var.K.e(1.0f);
            pointF.x = gl.S1((e3.width() / 2.0f) + e4.left, this.I, this.H / this.K);
            pointF.y = gl.S1((e3.height() / 2.0f) + i62Var.K.a.a + e4.top, this.J, this.H / this.K);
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
            ArrayList arrayList2 = ((g62) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                f62 f62Var = (f62) arrayList2.get(i2);
                yra yraVar = f62Var.s;
                if (yraVar != null) {
                    yraVar.b(f62Var.O.z);
                    f62Var.s = null;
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
            arrayList3.add((rp6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                g62 g62Var = new g62(this);
                g62Var.b(new c62(this.Q, arrayList3), false);
                arrayList.add(g62Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        i62 i62Var;
        fu fuVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.r.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - i62Var.getListTopPadding());
        this.x = (fuVar.getMeasuredHeight() - i62Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((g62) arrayList.get(i)).a() + f;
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
            i = (int) (((g62) arrayList.get(i2)).a() + i);
        }
        fl1 fl1Var = this.a;
        if (fl1Var.getMeasuredHeight() <= 0) {
            fl1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824), -2147473649);
        }
        return fl1Var.getMeasuredHeight() + i;
    }

    public final void f(g62 g62Var, rp6 rp6Var, int i) {
        g62 g62Var2;
        ArrayList arrayList = (ArrayList) g62Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), rp6Var);
        if (((ArrayList) g62Var.k.f).size() == 11) {
            rp6 rp6Var2 = (rp6) ((ArrayList) g62Var.k.f).get(10);
            ((ArrayList) g62Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(g62Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    g62Var2 = null;
                } else {
                    g62Var2 = (g62) arrayList2.get(i2);
                }
                if (g62Var2 == null) {
                    g62 g62Var3 = new g62(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(rp6Var2);
                    g62Var3.b(new c62(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(g62Var2, rp6Var2, 0);
                }
            }
        }
        g62Var.b(g62Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            g62 g62Var = (g62) arrayList.get(i2);
            float a = g62Var.a();
            g62Var.a = f;
            g62Var.b = i;
            f += a;
            i += ((ArrayList) g62Var.k.f).size();
        }
    }

    public final void h() {
        i62 i62Var = this.Q;
        ValueAnimator valueAnimator = i62Var.M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        i62Var.L = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        i62Var.M = ofFloat;
        ofFloat.addUpdateListener(new d62(this, (byte) 0));
        i62Var.M.addListener(new lb1(this, (byte) 18));
        i62Var.M.setDuration(200L);
        i62Var.M.start();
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
        a62 a62Var = chatAttachAlertPhotoLayout.H;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        o52 o52Var = chatAttachAlertPhotoLayout.F;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.v1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.w1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.B0(false);
            chatAttachAlertPhotoLayout.z0();
            int childCount = o52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = o52Var.getChildAt(i);
                if (childAt instanceof ba8) {
                    int S = RecyclerView.S(childAt);
                    boolean z5 = a62Var.f;
                    boolean z6 = a62Var.d;
                    if (z5 && S > chatAttachAlertPhotoLayout.N0) {
                        S--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                        S--;
                    }
                    ba8 ba8Var = (ba8) childAt;
                    if (s12Var.N2 != 0 || s12Var.B1) {
                        ba8Var.getCheckBox().setVisibility(8);
                    }
                    rp6 c0 = chatAttachAlertPhotoLayout.c0(S);
                    if (c0 != null) {
                        int i2 = c0.C;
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
                        if (S == a62Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ba8Var.d(c0, z2, z3, z4, s12Var.c2);
                        if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                            ba8Var.b(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            ba8Var.b(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        int d = b00.d(45.0f, gl.q.y - a.getCurrentActionBarHeight(), e());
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
            g62 g62Var = (g62) arrayList.get(i);
            if (((ArrayList) g62Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) g62Var.k.f).size();
                g62 g62Var2 = (g62) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) g62Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((rp6) ((ArrayList) g62Var2.k.f).remove(0));
                }
                ((ArrayList) g62Var.k.f).addAll(arrayList2);
                g62Var.b(g62Var.k, true);
                g62Var2.b(g62Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fu fuVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float f2;
        f62 f62Var;
        float f3;
        float f4 = this.n;
        i62 i62Var = this.Q;
        int computeVerticalScrollOffset = i62Var.r.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - i62Var.getListTopPadding());
        this.x = (fuVar.getMeasuredHeight() - i62Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            g62 g62Var = (g62) arrayList2.get(i4);
            float a = g62Var.a();
            g62Var.a = f5;
            g62Var.b = i5;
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
                    i5 = ((ArrayList) g62Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = g62Var.h;
            int i6 = g62Var.l;
            y47 y47Var = g62Var.x;
            h62 h62Var = g62Var.z;
            arrayList = arrayList2;
            float interpolation = g62Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - g62Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            Point point = gl.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            float S1 = gl.S1(g62Var.f, g62Var.d, interpolation);
            int width = h62Var.getWidth();
            i62 i62Var2 = h62Var.Q;
            float previewScale = width * S1 * i62Var2.getPreviewScale();
            boolean z2 = z;
            float previewScale2 = i62Var2.getPreviewScale() * gl.S1(g62Var.g, g62Var.e, interpolation) * max;
            if (y47Var != null) {
                f2 = 2.0f;
                g62Var.p = 0.0f;
                float width2 = h62Var.getWidth();
                float f8 = i6;
                g62Var.n = (width2 - Math.max(f8, previewScale)) / 2.0f;
                g62Var.o = (Math.max(f8, previewScale) + h62Var.getWidth()) / 2.0f;
                g62Var.q = Math.max(i6 << 1, previewScale2);
                g62Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                y47Var.setBounds((int) g62Var.n, (int) g62Var.p, (int) g62Var.o, (int) g62Var.q);
                if (g62Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (g62Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                y47Var.setAlpha((int) (f3 * 255.0f));
                y47Var.d(canvas, g62Var.y, null);
                g62Var.p += f8;
                g62Var.n += f8;
                g62Var.q -= f8;
                g62Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            g62Var.r = g62Var.o - g62Var.n;
            g62Var.s = g62Var.q - g62Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                f62 f62Var2 = (f62) arrayList3.get(i7);
                if (f62Var2 != null && (((f62Var = i62Var2.K) == null || f62Var.b != f62Var2.b) && f62Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = g62Var.w;
            RectF rectF = g62Var.t;
            long j = g62Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (g62Var.u == null || g62Var.v != j) {
                    g62Var.v = j;
                    g62Var.u = new enb(b2b.a1(false, sc6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, gl.o());
                }
                float M = gl.M(28.0f) + g62Var.u.c;
                float M2 = gl.M(32.0f);
                float f9 = g62Var.n;
                float f10 = g62Var.r;
                float f11 = f2;
                float z3 = dp1.z(f10, M, f11, f9);
                i = size;
                float f12 = g62Var.p;
                i2 = i4;
                float f13 = g62Var.s;
                i3 = i5;
                rectF.set(z3, dp1.z(f13, M2, f11, f12), me4.e(f10, M, f11, f9), me4.e(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                g62Var.u.c(gl.M(14.0f) + (((g62Var.r / f11) + g62Var.n) - (M / f11)), g62Var.p + (g62Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) g62Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        fl1 fl1Var = this.a;
        fl1Var.j0(f5, fl1Var.getMeasuredHeight());
        if (fl1Var.S()) {
            fl1Var.I(canvas, true);
            fl1Var.L(canvas, true);
        }
        fl1Var.draw(canvas);
        canvas.restore();
        if (i62Var.K != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (i62Var.K.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fl1 fl1Var = this.a;
        fl1Var.layout(0, 0, fl1Var.getMeasuredWidth(), fl1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            this.s = b00.d(45.0f, gl.q.y - a.getCurrentActionBarHeight(), e());
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h62.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
