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
public final class i62 extends ViewGroup {
    public long E;
    public h62 F;
    public g62 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final f62 O;
    public int P;
    public final j62 Q;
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

    public i62(j62 j62Var, Context context) {
        super(context);
        this.Q = j62Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = hl.M(16.0f);
        this.r = hl.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 16);
        this.O = new f62(this);
        this.P = 0;
        setWillNotDraw(false);
        fl1 fl1Var = new fl1(j62Var.n, context, true);
        this.a = fl1Var;
        fl1Var.setCustomText(xd6.M0(2131753945, null));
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
            ArrayList arrayList2 = (ArrayList) ((h62) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    uq6 uq6Var = (uq6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(uq6Var)) {
                        Object obj = hashMap.get(uq6Var);
                        this.f.put(obj, uq6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == uq6Var) {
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
                                        if ((value2 instanceof uq6) && (str = ((uq6) value2).I) != null && uq6Var != null && str.equals(uq6Var.I)) {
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
        j62 j62Var = this.Q;
        g62 g62Var = j62Var.K;
        PointF pointF = this.L;
        if (g62Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        } else if (!j62Var.L) {
            RectF e = g62Var.e(g62Var.c());
            RectF e2 = j62Var.K.e(1.0f);
            pointF.x = hl.S1((e.width() / 2.0f) + e2.left, j62Var.E - ((j62Var.H - 0.5f) * j62Var.I), this.H);
            pointF.y = hl.S1((e.height() / 2.0f) + j62Var.K.a.a + e2.top, (j62Var.F - ((j62Var.G - 0.5f) * j62Var.J)) + j62Var.N, this.H);
            return pointF;
        } else {
            RectF e3 = g62Var.e(g62Var.c());
            RectF e4 = j62Var.K.e(1.0f);
            pointF.x = hl.S1((e3.width() / 2.0f) + e4.left, this.I, this.H / this.K);
            pointF.y = hl.S1((e3.height() / 2.0f) + j62Var.K.a.a + e4.top, this.J, this.H / this.K);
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
            ArrayList arrayList2 = ((h62) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                g62 g62Var = (g62) arrayList2.get(i2);
                gta gtaVar = g62Var.s;
                if (gtaVar != null) {
                    gtaVar.b(g62Var.O.z);
                    g62Var.s = null;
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
            arrayList3.add((uq6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                h62 h62Var = new h62(this);
                h62Var.b(new d62(this.Q, arrayList3), false);
                arrayList.add(h62Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        j62 j62Var;
        fu fuVar;
        boolean z;
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.r.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - j62Var.getListTopPadding());
        this.x = (fuVar.getMeasuredHeight() - j62Var.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((h62) arrayList.get(i)).a() + f;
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
            i = (int) (((h62) arrayList.get(i2)).a() + i);
        }
        fl1 fl1Var = this.a;
        if (fl1Var.getMeasuredHeight() <= 0) {
            fl1Var.measure(View.MeasureSpec.makeMeasureSpec(hl.q.x, 1073741824), -2147473649);
        }
        return fl1Var.getMeasuredHeight() + i;
    }

    public final void f(h62 h62Var, uq6 uq6Var, int i) {
        h62 h62Var2;
        ArrayList arrayList = (ArrayList) h62Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), uq6Var);
        if (((ArrayList) h62Var.k.f).size() == 11) {
            uq6 uq6Var2 = (uq6) ((ArrayList) h62Var.k.f).get(10);
            ((ArrayList) h62Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(h62Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                if (i2 == arrayList2.size()) {
                    h62Var2 = null;
                } else {
                    h62Var2 = (h62) arrayList2.get(i2);
                }
                if (h62Var2 == null) {
                    h62 h62Var3 = new h62(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(uq6Var2);
                    h62Var3.b(new d62(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(h62Var2, uq6Var2, 0);
                }
            }
        }
        h62Var.b(h62Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            h62 h62Var = (h62) arrayList.get(i2);
            float a = h62Var.a();
            h62Var.a = f;
            h62Var.b = i;
            f += a;
            i += ((ArrayList) h62Var.k.f).size();
        }
    }

    public final void h() {
        j62 j62Var = this.Q;
        ValueAnimator valueAnimator = j62Var.M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        j62Var.L = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        j62Var.M = ofFloat;
        ofFloat.addUpdateListener(new e62(this, (byte) 0));
        j62Var.M.addListener(new lb1(this, (byte) 18));
        j62Var.M.setDuration(200L);
        j62Var.M.start();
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
        b62 b62Var = chatAttachAlertPhotoLayout.H;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        n52 n52Var = chatAttachAlertPhotoLayout.F;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.z1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.A1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.C0(false);
            chatAttachAlertPhotoLayout.A0();
            int childCount = n52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof ib8) {
                    int S = RecyclerView.S(childAt);
                    boolean z5 = b62Var.f;
                    boolean z6 = b62Var.d;
                    if (z5 && S > chatAttachAlertPhotoLayout.N0) {
                        S--;
                    }
                    if (z6 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                        S--;
                    }
                    ib8 ib8Var = (ib8) childAt;
                    if (s12Var.N2 != 0 || s12Var.B1) {
                        ib8Var.getCheckBox().setVisibility(8);
                    }
                    uq6 e0 = chatAttachAlertPhotoLayout.e0(S);
                    if (e0 != null) {
                        int i2 = e0.C;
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
                        if (S == b62Var.b() - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ib8Var.d(e0, z2, z3, z4, s12Var.c2);
                        if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                            ib8Var.b(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            ib8Var.b(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        int d = b00.d(45.0f, hl.q.y - a.getCurrentActionBarHeight(), e());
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
            h62 h62Var = (h62) arrayList.get(i);
            if (((ArrayList) h62Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) h62Var.k.f).size();
                h62 h62Var2 = (h62) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) h62Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((uq6) ((ArrayList) h62Var2.k.f).remove(0));
                }
                ((ArrayList) h62Var.k.f).addAll(arrayList2);
                h62Var.b(h62Var.k, true);
                h62Var2.b(h62Var2.k, true);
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
        g62 g62Var;
        float f3;
        float f4 = this.n;
        j62 j62Var = this.Q;
        int computeVerticalScrollOffset = j62Var.r.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - j62Var.getListTopPadding());
        this.x = (fuVar.getMeasuredHeight() - j62Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f4);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f5 = f4;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            h62 h62Var = (h62) arrayList2.get(i4);
            float a = h62Var.a();
            h62Var.a = f5;
            h62Var.b = i5;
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
                    i5 = ((ArrayList) h62Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = h62Var.h;
            int i6 = h62Var.l;
            a67 a67Var = h62Var.x;
            i62 i62Var = h62Var.z;
            arrayList = arrayList2;
            float interpolation = h62Var.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - h62Var.c)) / 200.0f));
            if (interpolation < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            Point point = hl.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            float S1 = hl.S1(h62Var.f, h62Var.d, interpolation);
            int width = i62Var.getWidth();
            j62 j62Var2 = i62Var.Q;
            float previewScale = width * S1 * j62Var2.getPreviewScale();
            boolean z2 = z;
            float previewScale2 = j62Var2.getPreviewScale() * hl.S1(h62Var.g, h62Var.e, interpolation) * max;
            if (a67Var != null) {
                f2 = 2.0f;
                h62Var.p = 0.0f;
                float width2 = i62Var.getWidth();
                float f8 = i6;
                h62Var.n = (width2 - Math.max(f8, previewScale)) / 2.0f;
                h62Var.o = (Math.max(f8, previewScale) + i62Var.getWidth()) / 2.0f;
                h62Var.q = Math.max(i6 << 1, previewScale2);
                h62Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                a67Var.setBounds((int) h62Var.n, (int) h62Var.p, (int) h62Var.o, (int) h62Var.q);
                if (h62Var.d <= 0.0f) {
                    f3 = 1.0f - interpolation;
                } else if (h62Var.f <= 0.0f) {
                    f3 = interpolation;
                } else {
                    f3 = 1.0f;
                }
                a67Var.setAlpha((int) (f3 * 255.0f));
                a67Var.d(canvas, h62Var.y, null);
                h62Var.p += f8;
                h62Var.n += f8;
                h62Var.q -= f8;
                h62Var.o -= f8;
            } else {
                f2 = 2.0f;
            }
            h62Var.r = h62Var.o - h62Var.n;
            h62Var.s = h62Var.q - h62Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                g62 g62Var2 = (g62) arrayList3.get(i7);
                if (g62Var2 != null && (((g62Var = j62Var2.K) == null || g62Var.b != g62Var2.b) && g62Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = h62Var.w;
            RectF rectF = h62Var.t;
            long j = h62Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (h62Var.u == null || h62Var.v != j) {
                    h62Var.v = j;
                    h62Var.u = new mob(h3b.a1(false, xd6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, hl.o());
                }
                float M = hl.M(28.0f) + h62Var.u.c;
                float M2 = hl.M(32.0f);
                float f9 = h62Var.n;
                float f10 = h62Var.r;
                float f11 = f2;
                float z3 = dp1.z(f10, M, f11, f9);
                i = size;
                float f12 = h62Var.p;
                i2 = i4;
                float f13 = h62Var.s;
                i3 = i5;
                rectF.set(z3, dp1.z(f13, M2, f11, f12), se4.e(f10, M, f11, f9), se4.e(f13, M2, f11, f12));
                paint.setColor(1610612736);
                float f14 = M2 / f11;
                canvas.drawRoundRect(rectF, f14, f14, paint);
                f = a;
                h62Var.u.c(hl.M(14.0f) + (((h62Var.r / f11) + h62Var.n) - (M / f11)), h62Var.p + (h62Var.s / f11), 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f5 += f;
            i5 = ((ArrayList) h62Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        fl1 fl1Var = this.a;
        fl1Var.k0(f5, fl1Var.getMeasuredHeight());
        if (fl1Var.S()) {
            fl1Var.I(canvas, true);
            fl1Var.L(canvas, true);
        }
        fl1Var.draw(canvas);
        canvas.restore();
        if (j62Var.K != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (j62Var.K.a(canvas, true)) {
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
            this.s = b00.d(45.0f, hl.q.y - a.getCurrentActionBarHeight(), e());
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i62.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
