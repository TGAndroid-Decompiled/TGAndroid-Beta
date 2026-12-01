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
public final class j24 extends qb9 {
    public boolean f3;
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public int l3;
    public SparseArray m3;
    private Path n3;
    public final w34 o3;

    public j24(w34 w34Var, Context context) {
        super(context, null);
        this.o3 = w34Var;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = -1;
        q53 q53Var = q53.f;
    }

    public final long F1() {
        w34 w34Var = this.o3;
        return Math.max(400L, Math.min(45, w34Var.u2 - w34Var.t2) * 35) + Math.max(600L, Math.min(55, w34Var.u2 - w34Var.t2) * 40) + 150;
    }

    public final void G1(View view) {
        if (this.m3 != null) {
            int i = 0;
            while (i < this.m3.size()) {
                i24 i24Var = (i24) this.m3.valueAt(i);
                if (i24Var.d == view) {
                    this.m3.removeAt(i);
                    i--;
                    if (i24Var.d.getBackground() instanceof RippleDrawable) {
                        i24Var.d.getBackground().setState(new int[0]);
                    }
                    i24Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    public final void H1() {
        w34 w34Var = this.o3;
        int i = w34Var.c;
        j24 j24Var = w34Var.Q;
        gm[] gmVarArr = new gm[j24Var.getChildCount()];
        for (int i2 = 0; i2 < j24Var.getChildCount(); i2++) {
            View childAt = j24Var.getChildAt(i2);
            if (childAt instanceof f34) {
                gmVarArr[i2] = ((f34) childAt).getSpan();
            }
        }
        w34Var.e2 = gm.update(i, this, gmVarArr, w34Var.e2);
    }

    @Override
    public final void N0(Canvas canvas, RectF rectF, long j) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        int i;
        boolean z2;
        Canvas canvas2 = canvas;
        w34 w34Var = this.o3;
        j24 j24Var = w34Var.Q;
        super.N0(canvas, rectF, j);
        canvas2.save();
        canvas.clipRect(rectF);
        if (this.l3 != getChildCount()) {
            H1();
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
        if (w34Var.v2 > 0 && SystemClock.elapsedRealtime() - w34Var.v2 < F1() && w34Var.s2 != null && w34Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        float f = 0.0f;
        if (w34Var.e2 != null && j24Var != null) {
            int i5 = 0;
            while (i5 < j24Var.getChildCount()) {
                View childAt = j24Var.getChildAt(i5);
                if (childAt instanceof f34) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) nf4.m(i4, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((f34) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == w34Var.t2 - i4) {
                    z2 = z;
                    float interpolation = q53.g.getInterpolation(xye.a(((float) (SystemClock.elapsedRealtime() - w34Var.v2)) / 140.0f, f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f2 = 1.0f - interpolation;
                        i = i5;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f2), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f3 = (f2 * 0.5f) + 0.5f;
                        canvas2.scale(f3, f3, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        w34Var.s2.draw(canvas2);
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
            h24 h24Var = null;
            arrayList2 = this.k3;
            if (i6 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i6);
            f34 f34Var = (f34) arrayList7.get(i2);
            int i7 = f34Var.a;
            int i8 = i2;
            while (true) {
                if (i8 >= arrayList5.size()) {
                    break;
                } else if (((h24) arrayList5.get(i8)).N == i7) {
                    h24Var = (h24) arrayList5.get(i8);
                    arrayList5.remove(i8);
                    break;
                } else {
                    i8++;
                }
            }
            if (h24Var == null) {
                if (!arrayList2.isEmpty()) {
                    h24Var = (h24) nf4.m(1, arrayList2);
                } else {
                    h24Var = new h24(this);
                }
                h24Var.N = i7;
                h24Var.e();
            }
            arrayList6.add(h24Var);
            h24Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(f34Var.getLeft(), f34Var.getY() + f34Var.getPaddingTop());
            h24Var.O = f34Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (f34Var.getLeft() << 1);
            int measuredHeight = f34Var.getMeasuredHeight() - f34Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0 && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(0.0f, 0.0f, measuredWidth, measuredHeight))) {
                h24Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i6++;
            canvas2 = canvas;
            i2 = 0;
        }
        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((h24) arrayList5.get(i9));
                ((h24) arrayList5.get(i9)).P = null;
                ((h24) arrayList5.get(i9)).k();
            } else {
                ((h24) arrayList5.get(i9)).f();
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
        w34 w34Var = this.o3;
        j24 j24Var = w34Var.Q;
        w34Var.n2.g();
        if (this.l3 != getChildCount()) {
            H1();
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
        if (w34Var.v2 > 0 && SystemClock.elapsedRealtime() - w34Var.v2 < F1() && w34Var.s2 != null && w34Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (w34Var.e2 != null && j24Var != null) {
            for (int i3 = 0; i3 < j24Var.getChildCount(); i3++) {
                View childAt = j24Var.getChildAt(i3);
                if (childAt instanceof f34) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) nf4.m(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((f34) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == w34Var.t2 - 1) {
                    float interpolation = q53.g.getInterpolation(xye.a(((float) (SystemClock.elapsedRealtime() - w34Var.v2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        w34Var.s2.draw(canvas);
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
            h24 h24Var = null;
            arrayList2 = this.k3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            f34 f34Var = (f34) arrayList7.get(i);
            int i5 = f34Var.a;
            int i6 = i;
            while (true) {
                if (i6 >= arrayList5.size()) {
                    break;
                } else if (((h24) arrayList5.get(i6)).N == i5) {
                    h24Var = (h24) arrayList5.get(i6);
                    arrayList5.remove(i6);
                    break;
                } else {
                    i6++;
                }
            }
            if (h24Var == null) {
                if (!arrayList2.isEmpty()) {
                    h24Var = (h24) nf4.m(1, arrayList2);
                } else {
                    h24Var = new h24(this);
                }
                h24Var.N = i5;
                h24Var.e();
            }
            arrayList6.add(h24Var);
            h24Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(f34Var.getLeft(), f34Var.getY() + f34Var.getPaddingTop());
            h24Var.O = f34Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (f34Var.getLeft() << 1);
            int measuredHeight = f34Var.getMeasuredHeight() - f34Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0) {
                h24Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i4++;
            canvas2 = canvas;
            i = 0;
        }
        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((h24) arrayList5.get(i7));
                ((h24) arrayList5.get(i7)).P = null;
                ((h24) arrayList5.get(i7)).k();
            } else {
                ((h24) arrayList5.get(i7)).f();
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
                    G0();
                }
            } else {
                i24 i24Var = (i24) this.m3.get(pointerId);
                this.m3.remove(pointerId);
                if (F != null && i24Var != null) {
                    if (Math.sqrt(Math.pow(y - i24Var.b, 2.0d) + Math.pow(x - i24Var.a, 2.0d)) < gl.e * 3.0f && !z3) {
                        w34 w34Var = this.o3;
                        if (!w34Var.C1.isShowing() || SystemClock.elapsedRealtime() - i24Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = i24Var.d;
                            int S = RecyclerView.S(view);
                            try {
                                if (view instanceof f34) {
                                    w34Var.H((f34) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof m24) {
                                    w34Var.S.E(S, (m24) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (i24Var != null && (i24Var.d.getBackground() instanceof RippleDrawable)) {
                    i24Var.d.getBackground().setState(new int[0]);
                }
                if (i24Var != null) {
                    i24Var.d.setPressed(false);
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
            w34 w34Var = this.o3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                w34Var.M(true);
            }
            if (!canScrollVertically(1)) {
                w34Var.o(1, gl.M(36.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        H1();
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
            ((h24) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.k3;
            if (i < arrayList2.size()) {
                ((h24) arrayList2.get(i)).f();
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
        w34 w34Var = this.o3;
        if (!w34Var.f) {
            boolean h = vx2.e().h(motionEvent, this, w34Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w34 w34Var = this.o3;
        if (w34Var.e0 && w34Var.d0) {
            this.f3 = true;
            w34Var.R.g1(0, 0);
            w34Var.d0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        w34Var.h(true);
        H1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.f3 = true;
        int size = View.MeasureSpec.getSize(i);
        w34 w34Var = this.o3;
        x14 x14Var = w34Var.R;
        int i3 = x14Var.J;
        if (gl.P1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        x14Var.x1(Math.max(1, size / gl.M(f)));
        this.f3 = false;
        super.onMeasure(i, i2);
        if (i3 != x14Var.J) {
            w34Var.S.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        w34 w34Var = this.o3;
        int[] iArr = w34Var.E1;
        ky3 ky3Var = w34Var.C1;
        if (w34Var.S1 != null && ky3Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = w34Var.V1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > gl.a1(true, 0.2f) || Math.abs(w34Var.W1 - motionEvent.getY()) > gl.a1(false, 0.2f)) {
                            w34Var.V1 = -10000.0f;
                            w34Var.W1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    ky3Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (gl.M(3.0f) + iArr[0]));
                    boolean z = ky3Var.d;
                    jy3 jy3Var = ky3Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (gl.M(4.0f) + ky3Var.e)));
                        if (jy3Var.n[0] != max) {
                            gl.X3(jy3Var);
                            int[] iArr2 = jy3Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                jy3Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (ky3Var != null && ky3Var.isShowing() && !ky3Var.d) {
                    ky3Var.dismiss();
                    int i = ky3Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) ms2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) w34Var.S1.getTag();
                    if (!w34Var.S1.c) {
                        if (str != null) {
                            yw3.j.put(str2, str);
                            str2 = w34.c(str2, str);
                        } else {
                            yw3.j.remove(str2);
                        }
                        w34Var.S1.a(yw3.f(str2), w34Var.S1.c);
                        w34Var.H(w34Var.S1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        yw3.q();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        f34 f34Var = w34Var.S1;
                        if (str != null) {
                            w34Var.H(f34Var, w34.c(replace, str));
                        } else {
                            w34Var.H(f34Var, replace);
                        }
                    }
                }
                if (ky3Var == null || !ky3Var.d) {
                    w34Var.S1 = null;
                }
                w34Var.V1 = -10000.0f;
                w34Var.W1 = -10000.0f;
            }
            if (ky3Var == null || !ky3Var.d || ky3Var.isShowing()) {
                return true;
            }
        }
        w34Var.T1 = motionEvent.getX();
        w34Var.U1 = motionEvent.getY();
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
