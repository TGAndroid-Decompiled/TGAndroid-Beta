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
public final class n14 extends ra9 {
    public boolean f3;
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public int l3;
    public SparseArray m3;
    private Path n3;
    public final a34 o3;

    public n14(a34 a34Var, Context context) {
        super(context, null);
        this.o3 = a34Var;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = -1;
        v43 v43Var = v43.f;
    }

    public final long C1() {
        a34 a34Var = this.o3;
        return Math.max(400L, Math.min(45, a34Var.u2 - a34Var.t2) * 35) + Math.max(600L, Math.min(55, a34Var.u2 - a34Var.t2) * 40) + 150;
    }

    public final void D1(View view) {
        if (this.m3 != null) {
            int i = 0;
            while (i < this.m3.size()) {
                m14 m14Var = (m14) this.m3.valueAt(i);
                if (m14Var.d == view) {
                    this.m3.removeAt(i);
                    i--;
                    if (m14Var.d.getBackground() instanceof RippleDrawable) {
                        m14Var.d.getBackground().setState(new int[0]);
                    }
                    m14Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    public final void E1() {
        a34 a34Var = this.o3;
        int i = a34Var.c;
        n14 n14Var = a34Var.Q;
        hm[] hmVarArr = new hm[n14Var.getChildCount()];
        for (int i2 = 0; i2 < n14Var.getChildCount(); i2++) {
            View childAt = n14Var.getChildAt(i2);
            if (childAt instanceof j24) {
                hmVarArr[i2] = ((j24) childAt).getSpan();
            }
        }
        a34Var.e2 = hm.update(i, this, hmVarArr, a34Var.e2);
    }

    @Override
    public final void M0(Canvas canvas, RectF rectF, long j) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        int i;
        boolean z2;
        Canvas canvas2 = canvas;
        a34 a34Var = this.o3;
        n14 n14Var = a34Var.Q;
        super.M0(canvas, rectF, j);
        canvas2.save();
        canvas.clipRect(rectF);
        if (this.l3 != getChildCount()) {
            E1();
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
        if (a34Var.v2 > 0 && SystemClock.elapsedRealtime() - a34Var.v2 < C1() && a34Var.s2 != null && a34Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        float f = 0.0f;
        if (a34Var.e2 != null && n14Var != null) {
            int i5 = 0;
            while (i5 < n14Var.getChildCount()) {
                View childAt = n14Var.getChildAt(i5);
                if (childAt instanceof j24) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) se4.m(i4, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((j24) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == a34Var.t2 - i4) {
                    z2 = z;
                    float interpolation = v43.g.getInterpolation(xxe.a(((float) (SystemClock.elapsedRealtime() - a34Var.v2)) / 140.0f, f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f2 = 1.0f - interpolation;
                        i = i5;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f2), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f3 = (f2 * 0.5f) + 0.5f;
                        canvas2.scale(f3, f3, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        a34Var.s2.draw(canvas2);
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
            l14 l14Var = null;
            arrayList2 = this.k3;
            if (i6 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i6);
            j24 j24Var = (j24) arrayList7.get(i2);
            int i7 = j24Var.a;
            int i8 = i2;
            while (true) {
                if (i8 >= arrayList5.size()) {
                    break;
                } else if (((l14) arrayList5.get(i8)).N == i7) {
                    l14Var = (l14) arrayList5.get(i8);
                    arrayList5.remove(i8);
                    break;
                } else {
                    i8++;
                }
            }
            if (l14Var == null) {
                if (!arrayList2.isEmpty()) {
                    l14Var = (l14) se4.m(1, arrayList2);
                } else {
                    l14Var = new l14(this);
                }
                l14Var.N = i7;
                l14Var.e();
            }
            arrayList6.add(l14Var);
            l14Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(j24Var.getLeft(), j24Var.getY() + j24Var.getPaddingTop());
            l14Var.O = j24Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (j24Var.getLeft() << 1);
            int measuredHeight = j24Var.getMeasuredHeight() - j24Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0 && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(0.0f, 0.0f, measuredWidth, measuredHeight))) {
                l14Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i6++;
            canvas2 = canvas;
            i2 = 0;
        }
        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((l14) arrayList5.get(i9));
                ((l14) arrayList5.get(i9)).P = null;
                ((l14) arrayList5.get(i9)).k();
            } else {
                ((l14) arrayList5.get(i9)).f();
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
        a34 a34Var = this.o3;
        n14 n14Var = a34Var.Q;
        a34Var.n2.g();
        if (this.l3 != getChildCount()) {
            E1();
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
        if (a34Var.v2 > 0 && SystemClock.elapsedRealtime() - a34Var.v2 < C1() && a34Var.s2 != null && a34Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (a34Var.e2 != null && n14Var != null) {
            for (int i3 = 0; i3 < n14Var.getChildCount(); i3++) {
                View childAt = n14Var.getChildAt(i3);
                if (childAt instanceof j24) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) se4.m(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((j24) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == a34Var.t2 - 1) {
                    float interpolation = v43.g.getInterpolation(xxe.a(((float) (SystemClock.elapsedRealtime() - a34Var.v2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        a34Var.s2.draw(canvas);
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
            l14 l14Var = null;
            arrayList2 = this.k3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            j24 j24Var = (j24) arrayList7.get(i);
            int i5 = j24Var.a;
            int i6 = i;
            while (true) {
                if (i6 >= arrayList5.size()) {
                    break;
                } else if (((l14) arrayList5.get(i6)).N == i5) {
                    l14Var = (l14) arrayList5.get(i6);
                    arrayList5.remove(i6);
                    break;
                } else {
                    i6++;
                }
            }
            if (l14Var == null) {
                if (!arrayList2.isEmpty()) {
                    l14Var = (l14) se4.m(1, arrayList2);
                } else {
                    l14Var = new l14(this);
                }
                l14Var.N = i5;
                l14Var.e();
            }
            arrayList6.add(l14Var);
            l14Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(j24Var.getLeft(), j24Var.getY() + j24Var.getPaddingTop());
            l14Var.O = j24Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (j24Var.getLeft() << 1);
            int measuredHeight = j24Var.getMeasuredHeight() - j24Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0) {
                l14Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i4++;
            canvas2 = canvas;
            i = 0;
        }
        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((l14) arrayList5.get(i7));
                ((l14) arrayList5.get(i7)).P = null;
                ((l14) arrayList5.get(i7)).k();
            } else {
                ((l14) arrayList5.get(i7)).f();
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
                    F0();
                }
            } else {
                m14 m14Var = (m14) this.m3.get(pointerId);
                this.m3.remove(pointerId);
                if (F != null && m14Var != null) {
                    if (Math.sqrt(Math.pow(y - m14Var.b, 2.0d) + Math.pow(x - m14Var.a, 2.0d)) < hl.e * 3.0f && !z3) {
                        a34 a34Var = this.o3;
                        if (!a34Var.C1.isShowing() || SystemClock.elapsedRealtime() - m14Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = m14Var.d;
                            int S = RecyclerView.S(view);
                            try {
                                if (view instanceof j24) {
                                    a34Var.G((j24) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof q14) {
                                    a34Var.S.E(S, (q14) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (m14Var != null && (m14Var.d.getBackground() instanceof RippleDrawable)) {
                    m14Var.d.getBackground().setState(new int[0]);
                }
                if (m14Var != null) {
                    m14Var.d.setPressed(false);
                }
            }
        }
        if (!super.dispatchTouchEvent(motionEvent) && (z3 || this.m3.size() <= 0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void n0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            a34 a34Var = this.o3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                a34Var.L(true);
            }
            if (!canScrollVertically(1)) {
                a34Var.o(1, hl.M(36.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        E1();
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        hm.release(this, this.o3.e2);
        int i = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.h3;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((l14) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.k3;
            if (i < arrayList2.size()) {
                ((l14) arrayList2.get(i)).f();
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
        a34 a34Var = this.o3;
        if (!a34Var.f) {
            boolean h = cx2.e().h(motionEvent, this, a34Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a34 a34Var = this.o3;
        if (a34Var.e0 && a34Var.d0) {
            this.f3 = true;
            a34Var.R.g1(0, 0);
            a34Var.d0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        a34Var.h(true);
        E1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.f3 = true;
        int size = View.MeasureSpec.getSize(i);
        a34 a34Var = this.o3;
        b14 b14Var = a34Var.R;
        int i3 = b14Var.J;
        if (hl.P1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        b14Var.x1(Math.max(1, size / hl.M(f)));
        this.f3 = false;
        super.onMeasure(i, i2);
        if (i3 != b14Var.J) {
            a34Var.S.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        a34 a34Var = this.o3;
        int[] iArr = a34Var.E1;
        nx3 nx3Var = a34Var.C1;
        if (a34Var.S1 != null && nx3Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = a34Var.V1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > hl.a1(true, 0.2f) || Math.abs(a34Var.W1 - motionEvent.getY()) > hl.a1(false, 0.2f)) {
                            a34Var.V1 = -10000.0f;
                            a34Var.W1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    nx3Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (hl.M(3.0f) + iArr[0]));
                    boolean z = nx3Var.d;
                    mx3 mx3Var = nx3Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (hl.M(4.0f) + nx3Var.e)));
                        if (mx3Var.n[0] != max) {
                            hl.X3(mx3Var);
                            int[] iArr2 = mx3Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                mx3Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (nx3Var != null && nx3Var.isShowing() && !nx3Var.d) {
                    nx3Var.dismiss();
                    int i = nx3Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) tr2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) a34Var.S1.getTag();
                    if (!a34Var.S1.c) {
                        if (str != null) {
                            bw3.j.put(str2, str);
                            str2 = a34.c(str2, str);
                        } else {
                            bw3.j.remove(str2);
                        }
                        a34Var.S1.a(bw3.f(str2), a34Var.S1.c);
                        a34Var.G(a34Var.S1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        bw3.q();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        j24 j24Var = a34Var.S1;
                        if (str != null) {
                            a34Var.G(j24Var, a34.c(replace, str));
                        } else {
                            a34Var.G(j24Var, replace);
                        }
                    }
                }
                if (nx3Var == null || !nx3Var.d) {
                    a34Var.S1 = null;
                }
                a34Var.V1 = -10000.0f;
                a34Var.W1 = -10000.0f;
            }
            if (nx3Var == null || !nx3Var.d || nx3Var.isShowing()) {
                return true;
            }
        }
        a34Var.T1 = motionEvent.getX();
        a34Var.U1 = motionEvent.getY();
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
