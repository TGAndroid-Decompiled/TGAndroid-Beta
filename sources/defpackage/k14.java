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
public final class k14 extends l99 {
    public boolean f3;
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public int l3;
    public SparseArray m3;
    private Path n3;
    public final x24 o3;

    public k14(x24 x24Var, Context context) {
        super(context, null);
        this.o3 = x24Var;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = -1;
        t43 t43Var = t43.f;
    }

    public final long C1() {
        x24 x24Var = this.o3;
        return Math.max(400L, Math.min(45, x24Var.u2 - x24Var.t2) * 35) + Math.max(600L, Math.min(55, x24Var.u2 - x24Var.t2) * 40) + 150;
    }

    public final void D1(View view) {
        if (this.m3 != null) {
            int i = 0;
            while (i < this.m3.size()) {
                j14 j14Var = (j14) this.m3.valueAt(i);
                if (j14Var.d == view) {
                    this.m3.removeAt(i);
                    i--;
                    if (j14Var.d.getBackground() instanceof RippleDrawable) {
                        j14Var.d.getBackground().setState(new int[0]);
                    }
                    j14Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    public final void E1() {
        x24 x24Var = this.o3;
        int i = x24Var.c;
        k14 k14Var = x24Var.Q;
        gm[] gmVarArr = new gm[k14Var.getChildCount()];
        for (int i2 = 0; i2 < k14Var.getChildCount(); i2++) {
            View childAt = k14Var.getChildAt(i2);
            if (childAt instanceof g24) {
                gmVarArr[i2] = ((g24) childAt).getSpan();
            }
        }
        x24Var.e2 = gm.update(i, this, gmVarArr, x24Var.e2);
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
        x24 x24Var = this.o3;
        k14 k14Var = x24Var.Q;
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
        if (x24Var.v2 > 0 && SystemClock.elapsedRealtime() - x24Var.v2 < C1() && x24Var.s2 != null && x24Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        float f = 0.0f;
        if (x24Var.e2 != null && k14Var != null) {
            int i5 = 0;
            while (i5 < k14Var.getChildCount()) {
                View childAt = k14Var.getChildAt(i5);
                if (childAt instanceof g24) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) me4.l(i4, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((g24) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == x24Var.t2 - i4) {
                    z2 = z;
                    float interpolation = t43.g.getInterpolation(bwe.a(((float) (SystemClock.elapsedRealtime() - x24Var.v2)) / 140.0f, f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f2 = 1.0f - interpolation;
                        i = i5;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f2), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f3 = (f2 * 0.5f) + 0.5f;
                        canvas2.scale(f3, f3, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        x24Var.s2.draw(canvas2);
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
            i14 i14Var = null;
            arrayList2 = this.k3;
            if (i6 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i6);
            g24 g24Var = (g24) arrayList7.get(i2);
            int i7 = g24Var.a;
            int i8 = i2;
            while (true) {
                if (i8 >= arrayList5.size()) {
                    break;
                } else if (((i14) arrayList5.get(i8)).N == i7) {
                    i14Var = (i14) arrayList5.get(i8);
                    arrayList5.remove(i8);
                    break;
                } else {
                    i8++;
                }
            }
            if (i14Var == null) {
                if (!arrayList2.isEmpty()) {
                    i14Var = (i14) me4.l(1, arrayList2);
                } else {
                    i14Var = new i14(this);
                }
                i14Var.N = i7;
                i14Var.e();
            }
            arrayList6.add(i14Var);
            i14Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(g24Var.getLeft(), g24Var.getY() + g24Var.getPaddingTop());
            i14Var.O = g24Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (g24Var.getLeft() << 1);
            int measuredHeight = g24Var.getMeasuredHeight() - g24Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0 && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(0.0f, 0.0f, measuredWidth, measuredHeight))) {
                i14Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i6++;
            canvas2 = canvas;
            i2 = 0;
        }
        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((i14) arrayList5.get(i9));
                ((i14) arrayList5.get(i9)).P = null;
                ((i14) arrayList5.get(i9)).k();
            } else {
                ((i14) arrayList5.get(i9)).f();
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
        x24 x24Var = this.o3;
        k14 k14Var = x24Var.Q;
        x24Var.n2.g();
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
        if (x24Var.v2 > 0 && SystemClock.elapsedRealtime() - x24Var.v2 < C1() && x24Var.s2 != null && x24Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (x24Var.e2 != null && k14Var != null) {
            for (int i3 = 0; i3 < k14Var.getChildCount(); i3++) {
                View childAt = k14Var.getChildAt(i3);
                if (childAt instanceof g24) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) me4.l(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((g24) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == x24Var.t2 - 1) {
                    float interpolation = t43.g.getInterpolation(bwe.a(((float) (SystemClock.elapsedRealtime() - x24Var.v2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        x24Var.s2.draw(canvas);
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
            i14 i14Var = null;
            arrayList2 = this.k3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            g24 g24Var = (g24) arrayList7.get(i);
            int i5 = g24Var.a;
            int i6 = i;
            while (true) {
                if (i6 >= arrayList5.size()) {
                    break;
                } else if (((i14) arrayList5.get(i6)).N == i5) {
                    i14Var = (i14) arrayList5.get(i6);
                    arrayList5.remove(i6);
                    break;
                } else {
                    i6++;
                }
            }
            if (i14Var == null) {
                if (!arrayList2.isEmpty()) {
                    i14Var = (i14) me4.l(1, arrayList2);
                } else {
                    i14Var = new i14(this);
                }
                i14Var.N = i5;
                i14Var.e();
            }
            arrayList6.add(i14Var);
            i14Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(g24Var.getLeft(), g24Var.getY() + g24Var.getPaddingTop());
            i14Var.O = g24Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (g24Var.getLeft() << 1);
            int measuredHeight = g24Var.getMeasuredHeight() - g24Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0) {
                i14Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i4++;
            canvas2 = canvas;
            i = 0;
        }
        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((i14) arrayList5.get(i7));
                ((i14) arrayList5.get(i7)).P = null;
                ((i14) arrayList5.get(i7)).k();
            } else {
                ((i14) arrayList5.get(i7)).f();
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
                j14 j14Var = (j14) this.m3.get(pointerId);
                this.m3.remove(pointerId);
                if (F != null && j14Var != null) {
                    if (Math.sqrt(Math.pow(y - j14Var.b, 2.0d) + Math.pow(x - j14Var.a, 2.0d)) < gl.e * 3.0f && !z3) {
                        x24 x24Var = this.o3;
                        if (!x24Var.C1.isShowing() || SystemClock.elapsedRealtime() - j14Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = j14Var.d;
                            int S = RecyclerView.S(view);
                            try {
                                if (view instanceof g24) {
                                    x24Var.G((g24) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof n14) {
                                    x24Var.S.E(S, (n14) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (j14Var != null && (j14Var.d.getBackground() instanceof RippleDrawable)) {
                    j14Var.d.getBackground().setState(new int[0]);
                }
                if (j14Var != null) {
                    j14Var.d.setPressed(false);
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
            x24 x24Var = this.o3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                x24Var.L(true);
            }
            if (!canScrollVertically(1)) {
                x24Var.o(1, gl.M(36.0f));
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
        gm.release(this, this.o3.e2);
        int i = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.h3;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((i14) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.k3;
            if (i < arrayList2.size()) {
                ((i14) arrayList2.get(i)).f();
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
        x24 x24Var = this.o3;
        if (!x24Var.f) {
            boolean h = ax2.e().h(motionEvent, this, x24Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x24 x24Var = this.o3;
        if (x24Var.e0 && x24Var.d0) {
            this.f3 = true;
            x24Var.R.g1(0, 0);
            x24Var.d0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        x24Var.h(true);
        E1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.f3 = true;
        int size = View.MeasureSpec.getSize(i);
        x24 x24Var = this.o3;
        y04 y04Var = x24Var.R;
        int i3 = y04Var.J;
        if (gl.P1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        y04Var.x1(Math.max(1, size / gl.M(f)));
        this.f3 = false;
        super.onMeasure(i, i2);
        if (i3 != y04Var.J) {
            x24Var.S.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        x24 x24Var = this.o3;
        int[] iArr = x24Var.E1;
        kx3 kx3Var = x24Var.C1;
        if (x24Var.S1 != null && kx3Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = x24Var.V1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > gl.a1(true, 0.2f) || Math.abs(x24Var.W1 - motionEvent.getY()) > gl.a1(false, 0.2f)) {
                            x24Var.V1 = -10000.0f;
                            x24Var.W1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    kx3Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (gl.M(3.0f) + iArr[0]));
                    boolean z = kx3Var.d;
                    jx3 jx3Var = kx3Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (gl.M(4.0f) + kx3Var.e)));
                        if (jx3Var.n[0] != max) {
                            gl.X3(jx3Var);
                            int[] iArr2 = jx3Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                jx3Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (kx3Var != null && kx3Var.isShowing() && !kx3Var.d) {
                    kx3Var.dismiss();
                    int i = kx3Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) sr2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) x24Var.S1.getTag();
                    if (!x24Var.S1.c) {
                        if (str != null) {
                            yv3.j.put(str2, str);
                            str2 = x24.c(str2, str);
                        } else {
                            yv3.j.remove(str2);
                        }
                        x24Var.S1.a(yv3.f(str2), x24Var.S1.c);
                        x24Var.G(x24Var.S1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        yv3.q();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        g24 g24Var = x24Var.S1;
                        if (str != null) {
                            x24Var.G(g24Var, x24.c(replace, str));
                        } else {
                            x24Var.G(g24Var, replace);
                        }
                    }
                }
                if (kx3Var == null || !kx3Var.d) {
                    x24Var.S1 = null;
                }
                x24Var.V1 = -10000.0f;
                x24Var.W1 = -10000.0f;
            }
            if (kx3Var == null || !kx3Var.d || kx3Var.isShowing()) {
                return true;
            }
        }
        x24Var.T1 = motionEvent.getX();
        x24Var.U1 = motionEvent.getY();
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
