package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class g24 extends u99 {
    public boolean f3;
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public int l3;
    public SparseArray m3;
    private Path n3;
    public final t34 o3;

    public g24(t34 t34Var, Context context) {
        super(context, null);
        this.o3 = t34Var;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = -1;
        r53 r53Var = r53.f;
    }

    public final long B1() {
        t34 t34Var = this.o3;
        return Math.max(400L, Math.min(45, t34Var.u2 - t34Var.t2) * 35) + Math.max(600L, Math.min(55, t34Var.u2 - t34Var.t2) * 40) + 150;
    }

    public final void C1(View view) {
        if (this.m3 != null) {
            int i = 0;
            while (i < this.m3.size()) {
                f24 f24Var = (f24) this.m3.valueAt(i);
                if (f24Var.d == view) {
                    this.m3.removeAt(i);
                    i--;
                    if (f24Var.d.getBackground() instanceof RippleDrawable) {
                        f24Var.d.getBackground().setState(new int[0]);
                    }
                    f24Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    public final void D1() {
        t34 t34Var = this.o3;
        int i = t34Var.c;
        g24 g24Var = t34Var.Q;
        hn[] hnVarArr = new hn[g24Var.getChildCount()];
        for (int i2 = 0; i2 < g24Var.getChildCount(); i2++) {
            View childAt = g24Var.getChildAt(i2);
            if (childAt instanceof c34) {
                hnVarArr[i2] = ((c34) childAt).getSpan();
            }
        }
        t34Var.e2 = hn.update(i, this, hnVarArr, t34Var.e2);
    }

    @Override
    public final void L0(Canvas canvas, RectF rectF, long j) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        int i;
        boolean z2;
        Canvas canvas2 = canvas;
        t34 t34Var = this.o3;
        g24 g24Var = t34Var.Q;
        super.L0(canvas, rectF, j);
        canvas2.save();
        canvas.clipRect(rectF);
        if (this.l3 != getChildCount()) {
            D1();
            this.l3 = getChildCount();
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            sparseArray = this.g3;
            int size = sparseArray.size();
            arrayList = this.j3;
            if (i3 >= size) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i3);
            arrayList3.clear();
            arrayList.add(arrayList3);
            i3++;
        }
        sparseArray.clear();
        int i4 = 1;
        if (t34Var.v2 > 0 && SystemClock.elapsedRealtime() - t34Var.v2 < B1() && t34Var.s2 != null && t34Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        float f = 0.0f;
        if (t34Var.e2 != null && g24Var != null) {
            int i5 = 0;
            while (i5 < g24Var.getChildCount()) {
                View childAt = g24Var.getChildAt(i5);
                if (childAt instanceof c34) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) te4.l(i4, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((c34) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == t34Var.t2 - i4) {
                    z2 = z;
                    float interpolation = r53.g.getInterpolation(owe.a(((float) (SystemClock.elapsedRealtime() - t34Var.v2)) / 140.0f, f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f2 = 1.0f - interpolation;
                        i = i5;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f2), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f3 = (f2 * 0.5f) + 0.5f;
                        canvas2.scale(f3, f3, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        t34Var.s2.draw(canvas2);
                        canvas2.restore();
                    } else {
                        i = i5;
                    }
                } else {
                    i = i5;
                    z2 = z;
                }
                i5 = i + 1;
                z = z2;
                f = 0.0f;
                i4 = 1;
            }
        }
        ArrayList arrayList5 = this.i3;
        arrayList5.clear();
        ArrayList arrayList6 = this.h3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        long currentTimeMillis = System.currentTimeMillis();
        int i6 = 0;
        while (true) {
            int size2 = sparseArray.size();
            e24 e24Var = null;
            arrayList2 = this.k3;
            if (i6 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i6);
            c34 c34Var = (c34) arrayList7.get(i2);
            int i7 = c34Var.a;
            int i8 = i2;
            while (true) {
                if (i8 >= arrayList5.size()) {
                    break;
                } else if (((e24) arrayList5.get(i8)).N == i7) {
                    e24Var = (e24) arrayList5.get(i8);
                    arrayList5.remove(i8);
                    break;
                } else {
                    i8++;
                }
            }
            if (e24Var == null) {
                if (!arrayList2.isEmpty()) {
                    e24Var = (e24) te4.l(1, arrayList2);
                } else {
                    e24Var = new e24(this);
                }
                e24Var.N = i7;
                e24Var.e();
            }
            arrayList6.add(e24Var);
            e24Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(c34Var.getLeft(), c34Var.getY() + c34Var.getPaddingTop());
            e24Var.O = c34Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (c34Var.getLeft() << 1);
            int measuredHeight = c34Var.getMeasuredHeight() - c34Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0 && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(0.0f, 0.0f, measuredWidth, measuredHeight))) {
                e24Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i6++;
            canvas2 = canvas;
            i2 = 0;
        }
        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((e24) arrayList5.get(i9));
                ((e24) arrayList5.get(i9)).P = null;
                ((e24) arrayList5.get(i9)).k();
            } else {
                ((e24) arrayList5.get(i9)).f();
            }
        }
        arrayList5.clear();
        canvas.restore();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        super.dispatchDraw(canvas);
        t34 t34Var = this.o3;
        g24 g24Var = t34Var.Q;
        t34Var.n2.g();
        if (this.l3 != getChildCount()) {
            D1();
            this.l3 = getChildCount();
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            sparseArray = this.g3;
            int size = sparseArray.size();
            arrayList = this.j3;
            if (i2 >= size) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i2);
            arrayList3.clear();
            arrayList.add(arrayList3);
            i2++;
        }
        sparseArray.clear();
        if (t34Var.v2 > 0 && SystemClock.elapsedRealtime() - t34Var.v2 < B1() && t34Var.s2 != null && t34Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (t34Var.e2 != null && g24Var != null) {
            for (int i3 = 0; i3 < g24Var.getChildCount(); i3++) {
                View childAt = g24Var.getChildAt(i3);
                if (childAt instanceof c34) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) te4.l(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((c34) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == t34Var.t2 - 1) {
                    float interpolation = r53.g.getInterpolation(owe.a(((float) (SystemClock.elapsedRealtime() - t34Var.v2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        t34Var.s2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        Canvas canvas2 = canvas;
        ArrayList arrayList5 = this.i3;
        arrayList5.clear();
        ArrayList arrayList6 = this.h3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        long currentTimeMillis = System.currentTimeMillis();
        int i4 = 0;
        while (true) {
            int size2 = sparseArray.size();
            e24 e24Var = null;
            arrayList2 = this.k3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            c34 c34Var = (c34) arrayList7.get(i);
            int i5 = c34Var.a;
            int i6 = i;
            while (true) {
                if (i6 >= arrayList5.size()) {
                    break;
                } else if (((e24) arrayList5.get(i6)).N == i5) {
                    e24Var = (e24) arrayList5.get(i6);
                    arrayList5.remove(i6);
                    break;
                } else {
                    i6++;
                }
            }
            if (e24Var == null) {
                if (!arrayList2.isEmpty()) {
                    e24Var = (e24) te4.l(1, arrayList2);
                } else {
                    e24Var = new e24(this);
                }
                e24Var.N = i5;
                e24Var.e();
            }
            arrayList6.add(e24Var);
            e24Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(c34Var.getLeft(), c34Var.getY() + c34Var.getPaddingTop());
            e24Var.O = c34Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (c34Var.getLeft() << 1);
            int measuredHeight = c34Var.getMeasuredHeight() - c34Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0) {
                e24Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i4++;
            canvas2 = canvas;
            i = 0;
        }
        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((e24) arrayList5.get(i7));
                ((e24) arrayList5.get(i7)).P = null;
                ((e24) arrayList5.get(i7)).k();
            } else {
                ((e24) arrayList5.get(i7)).f();
            }
        }
        arrayList5.clear();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        if (motionEvent.getActionMasked() != 5 && motionEvent.getActionMasked() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (motionEvent.getActionMasked() != 6 && motionEvent.getActionMasked() != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (motionEvent.getActionMasked() == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z || z2 || z3) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (this.m3 == null) {
                this.m3 = new SparseArray();
            }
            float x = motionEvent.getX(actionIndex);
            float y = motionEvent.getY(actionIndex);
            View F = F(x, y);
            if (z) {
                if (F != null) {
                    ?? obj = new Object();
                    obj.a = x;
                    obj.b = y;
                    obj.c = SystemClock.elapsedRealtime();
                    obj.d = F;
                    if (F.getBackground() instanceof RippleDrawable) {
                        F.getBackground().setState(new int[]{16842919, 16842910});
                    }
                    obj.d.setPressed(true);
                    this.m3.put(pointerId, obj);
                    E0();
                }
            } else {
                f24 f24Var = (f24) this.m3.get(pointerId);
                this.m3.remove(pointerId);
                if (F != null && f24Var != null) {
                    if (Math.sqrt(Math.pow(y - f24Var.b, 2.0d) + Math.pow(x - f24Var.a, 2.0d)) < hm.e * 3.0f && !z3) {
                        t34 t34Var = this.o3;
                        if (!t34Var.C1.isShowing() || SystemClock.elapsedRealtime() - f24Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = f24Var.d;
                            int S = RecyclerView.S(view);
                            try {
                                if (view instanceof c34) {
                                    t34Var.G((c34) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof j24) {
                                    t34Var.S.E(S, (j24) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (f24Var != null && (f24Var.d.getBackground() instanceof RippleDrawable)) {
                    f24Var.d.getBackground().setState(new int[0]);
                }
                if (f24Var != null) {
                    f24Var.d.setPressed(false);
                }
            }
        }
        if (!super.dispatchTouchEvent(motionEvent) && (z3 || this.m3.size() <= 0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void m0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            t34 t34Var = this.o3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                t34Var.L(true);
            }
            if (!canScrollVertically(1)) {
                t34Var.o(1, hm.L(36.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D1();
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        hn.release(this, this.o3.e2);
        int i = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.h3;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((e24) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.k3;
            if (i < arrayList2.size()) {
                ((e24) arrayList2.get(i)).f();
                i++;
            } else {
                arrayList2.addAll(arrayList);
                arrayList.clear();
                return;
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t34 t34Var = this.o3;
        if (!t34Var.f) {
            boolean h = xx2.e().h(motionEvent, this, t34Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        t34 t34Var = this.o3;
        if (t34Var.e0 && t34Var.d0) {
            this.f3 = true;
            t34Var.R.g1(0, 0);
            t34Var.d0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        t34Var.h(true);
        D1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.f3 = true;
        int size = View.MeasureSpec.getSize(i);
        t34 t34Var = this.o3;
        u14 u14Var = t34Var.R;
        int i3 = u14Var.J;
        if (hm.O1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        u14Var.x1(Math.max(1, size / hm.L(f)));
        this.f3 = false;
        super.onMeasure(i, i2);
        if (i3 != u14Var.J) {
            t34Var.S.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        t34 t34Var = this.o3;
        int[] iArr = t34Var.E1;
        hy3 hy3Var = t34Var.C1;
        if (t34Var.S1 != null && hy3Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = t34Var.V1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > hm.Z0(true, 0.2f) || Math.abs(t34Var.W1 - motionEvent.getY()) > hm.Z0(false, 0.2f)) {
                            t34Var.V1 = -10000.0f;
                            t34Var.W1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    hy3Var.c.getLocationOnScreen(iArr);
                    int L = (int) (x - (hm.L(3.0f) + iArr[0]));
                    boolean z = hy3Var.d;
                    gy3 gy3Var = hy3Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, L / (hm.L(4.0f) + hy3Var.e)));
                        if (gy3Var.n[0] != max) {
                            hm.W3(gy3Var);
                            int[] iArr2 = gy3Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                gy3Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (hy3Var != null && hy3Var.isShowing() && !hy3Var.d) {
                    hy3Var.dismiss();
                    int i = hy3Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) ps2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) t34Var.S1.getTag();
                    if (!t34Var.S1.c) {
                        if (str != null) {
                            uw3.j.put(str2, str);
                            str2 = t34.c(str2, str);
                        } else {
                            uw3.j.remove(str2);
                        }
                        t34Var.S1.a(uw3.f(str2), t34Var.S1.c);
                        t34Var.G(t34Var.S1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        uw3.q();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        c34 c34Var = t34Var.S1;
                        if (str != null) {
                            t34Var.G(c34Var, t34.c(replace, str));
                        } else {
                            t34Var.G(c34Var, replace);
                        }
                    }
                }
                if (hy3Var == null || !hy3Var.d) {
                    t34Var.S1 = null;
                }
                t34Var.V1 = -10000.0f;
                t34Var.W1 = -10000.0f;
            }
            if (hy3Var == null || !hy3Var.d || hy3Var.isShowing()) {
                return true;
            }
        }
        t34Var.T1 = motionEvent.getX();
        t34Var.U1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
