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
public final class p72 extends ViewGroup {
    public long E;
    public o72 F;
    public n72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final m72 O;
    public int P;
    public final q72 Q;
    public final fm1 a;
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

    public p72(q72 q72Var, Context context) {
        super(context);
        this.Q = q72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = pl.M(16.0f);
        this.r = pl.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new m72(this);
        this.P = 0;
        setWillNotDraw(false);
        fm1 fm1Var = new fm1(q72Var.J, context, true);
        this.a = fm1Var;
        fm1Var.setCustomText(qf6.M0(2131753945, null));
        addView(fm1Var);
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
            ArrayList arrayList2 = (ArrayList) ((o72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ms6 ms6Var = (ms6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(ms6Var)) {
                        Object obj = hashMap.get(ms6Var);
                        this.f.put(obj, ms6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == ms6Var) {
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
                                        if ((value2 instanceof ms6) && (str = ((ms6) value2).I) != null && ms6Var != null && str.equals(ms6Var.I)) {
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
        q72 q72Var = this.Q;
        n72 n72Var = q72Var.V;
        PointF pointF = this.L;
        if (n72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!q72Var.W) {
            RectF e = n72Var.e(n72Var.c());
            RectF e2 = q72Var.V.e(1.0f);
            pointF.x = pl.T1((e.width() / 2.0f) + e2.left, q72Var.P - ((q72Var.S - 0.5f) * q72Var.T), this.H);
            pointF.y = pl.T1((e.height() / 2.0f) + q72Var.V.a.a + e2.top, (q72Var.Q - ((q72Var.R - 0.5f) * q72Var.U)) + q72Var.b0, this.H);
            return pointF;
        } else {
            RectF e3 = n72Var.e(n72Var.c());
            RectF e4 = q72Var.V.e(1.0f);
            pointF.x = pl.T1((e3.width() / 2.0f) + e4.left, this.I, this.H / this.K);
            pointF.y = pl.T1((e3.height() / 2.0f) + q72Var.V.a.a + e4.top, this.J, this.H / this.K);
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
            ArrayList arrayList2 = ((o72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                n72 n72Var = (n72) arrayList2.get(i2);
                eva evaVar = n72Var.s;
                if (evaVar != null) {
                    evaVar.b(n72Var.O.z);
                    n72Var.s = null;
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
            arrayList3.add((ms6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                o72 o72Var = new o72(this);
                o72Var.b(new k72(this.Q, arrayList3), false);
                arrayList.add(o72Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        q72 q72Var;
        su suVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - q72Var.getListTopPadding());
        this.x = (suVar.getMeasuredHeight() - q72Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((o72) arrayList.get(i)).a() + f;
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
            i = (int) (((o72) arrayList.get(i2)).a() + i);
        }
        fm1 fm1Var = this.a;
        if (fm1Var.getMeasuredHeight() <= 0) {
            fm1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, 1073741824), -2147473649);
        }
        return fm1Var.getMeasuredHeight() + i;
    }

    public final void f(o72 o72Var, ms6 ms6Var, int i) {
        o72 o72Var2;
        ArrayList arrayList = (ArrayList) o72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), ms6Var);
        if (((ArrayList) o72Var.k.f).size() == 11) {
            ms6 ms6Var2 = (ms6) ((ArrayList) o72Var.k.f).get(10);
            ((ArrayList) o72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(o72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    o72Var2 = null;
                } else {
                    o72Var2 = (o72) arrayList2.get(i2);
                }
                if (o72Var2 == null) {
                    o72 o72Var3 = new o72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ms6Var2);
                    o72Var3.b(new k72(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(o72Var2, ms6Var2, 0);
                }
            }
        }
        o72Var.b(o72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            o72 o72Var = (o72) arrayList.get(i2);
            float a = o72Var.a();
            o72Var.a = f;
            o72Var.b = i;
            f += a;
            i += ((ArrayList) o72Var.k.f).size();
        }
    }

    public final void h() {
        q72 q72Var = this.Q;
        ValueAnimator valueAnimator = q72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        q72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        q72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new l72(this, (byte) 0));
        q72Var.a0.addListener(new a91(this, (byte) 19));
        q72Var.a0.setDuration(200L);
        q72Var.a0.start();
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
        i72 i72Var = chatAttachAlertPhotoLayout.S;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        t62 t62Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.L1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.R0(false);
            chatAttachAlertPhotoLayout.P0();
            int childCount = t62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = t62Var.getChildAt(i);
                if (childAt instanceof dd8) {
                    int S = RecyclerView.S(childAt);
                    boolean z5 = i72Var.f;
                    boolean z6 = i72Var.d;
                    if (z5 && S > chatAttachAlertPhotoLayout.Y0) {
                        S--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                        S--;
                    }
                    dd8 dd8Var = (dd8) childAt;
                    if (x22Var.Z1 != 0 || x22Var.I0) {
                        dd8Var.getCheckBox().setVisibility(8);
                    }
                    ms6 t0 = chatAttachAlertPhotoLayout.t0(S);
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
                        if (S == i72Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        dd8Var.e(t0, z2, z3, z4, x22Var.o1);
                        if ((x22Var.k1 instanceof cw1) && x22Var.X2) {
                            dd8Var.c(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            dd8Var.c(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        x22 x22Var = this.Q.d;
        int d = a10.d(45.0f, x22Var.h0 - x22Var.N0(), e);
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
            o72 o72Var = (o72) arrayList.get(i);
            if (((ArrayList) o72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) o72Var.k.f).size();
                o72 o72Var2 = (o72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) o72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((ms6) ((ArrayList) o72Var2.k.f).remove(0));
                }
                ((ArrayList) o72Var.k.f).addAll(arrayList2);
                o72Var.b(o72Var.k, true);
                o72Var2.b(o72Var2.k, true);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        su suVar;
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        boolean z;
        float groupHeightUnit;
        float f2;
        n72 n72Var;
        float f3;
        float f4 = this.n;
        q72 q72Var = this.Q;
        int computeVerticalScrollOffset = q72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - q72Var.getListTopPadding());
        this.x = (suVar.getMeasuredHeight() - q72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            o72 o72Var = (o72) arrayList2.get(i4);
            float a = o72Var.a();
            o72Var.a = f5;
            o72Var.b = i5;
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
                    i5 = ((ArrayList) o72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = o72Var.h;
            int i6 = o72Var.l;
            t77 t77Var = o72Var.x;
            p72 p72Var = o72Var.z;
            arrayList = arrayList2;
            float interpolation = o72Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - o72Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            q72 q72Var2 = p72Var.Q;
            groupHeightUnit = q72Var2.getGroupHeightUnit();
            float previewScale = q72Var2.getPreviewScale() * pl.T1(o72Var.f, o72Var.d, interpolation) * p72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = q72Var2.getPreviewScale() * pl.T1(o72Var.g, o72Var.e, interpolation) * groupHeightUnit;
            if (t77Var != null) {
                f2 = 2.0f;
                o72Var.p = 0.0f;
                float width = p72Var.getWidth();
                float f8 = i6;
                o72Var.n = (width - Math.max(f8, previewScale)) / 2.0f;
                o72Var.o = (Math.max(f8, previewScale) + p72Var.getWidth()) / 2.0f;
                o72Var.q = Math.max(i6 << 1, previewScale2);
                o72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                t77Var.setBounds((int) o72Var.n, (int) o72Var.p, (int) o72Var.o, (int) o72Var.q);
                if (o72Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (o72Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                t77Var.setAlpha((int) (f3 * 255.0f));
                t77Var.d(canvas, o72Var.y, null);
                o72Var.p += f8;
                o72Var.n += f8;
                o72Var.q -= f8;
                o72Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            o72Var.r = o72Var.o - o72Var.n;
            o72Var.s = o72Var.q - o72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                n72 n72Var2 = (n72) arrayList3.get(i7);
                if (n72Var2 != null && (((n72Var = q72Var2.V) == null || n72Var.b != n72Var2.b) && n72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = o72Var.w;
            RectF rectF = o72Var.t;
            long j = o72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (o72Var.u == null || o72Var.v != j) {
                    o72Var.v = j;
                    o72Var.u = new nqb(f5b.b1(false, qf6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, pl.o());
                }
                float M = pl.M(28.0f) + o72Var.u.c;
                float M2 = pl.M(32.0f);
                float f9 = o72Var.n;
                float f10 = o72Var.r;
                float f11 = f2;
                float z3 = dq1.z(f10, M, f11, f9);
                i = size;
                float f12 = o72Var.p;
                i2 = i4;
                float f13 = o72Var.s;
                i3 = i5;
                rectF.set(z3, dq1.z(f13, M2, f11, f12), en4.e(f10, M, f11, f9), en4.e(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                o72Var.u.c(pl.M(14.0f) + (((o72Var.r / f11) + o72Var.n) - (M / f11)), o72Var.p + (o72Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) o72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        fm1 fm1Var = this.a;
        fm1Var.k0(f5, fm1Var.getMeasuredHeight());
        if (fm1Var.T()) {
            fm1Var.J(canvas, true);
            fm1Var.M(canvas, true);
        }
        fm1Var.draw(canvas);
        canvas.restore();
        if (q72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (q72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fm1 fm1Var = this.a;
        fm1Var.layout(0, 0, fm1Var.getMeasuredWidth(), fm1Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            x22 x22Var = this.Q.d;
            this.s = a10.d(45.0f, x22Var.h0 - x22Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p72.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
