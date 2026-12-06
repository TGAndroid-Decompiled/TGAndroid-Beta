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
public final class j34 extends ce9 {
    public boolean g3;
    public final SparseArray h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public int m3;
    public SparseArray n3;
    private Path o3;
    public final w44 p3;

    public j34(w44 w44Var, Context context) {
        super(context, null);
        this.p3 = w44Var;
        this.h3 = new SparseArray();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = -1;
        n63 n63Var = n63.f;
    }

    public final long G1() {
        w44 w44Var = this.p3;
        return Math.max(400L, Math.min(45, w44Var.u2 - w44Var.t2) * 35) + Math.max(600L, Math.min(55, w44Var.u2 - w44Var.t2) * 40) + 150;
    }

    public final void H1(View view) {
        if (this.n3 != null) {
            int i = 0;
            while (i < this.n3.size()) {
                i34 i34Var = (i34) this.n3.valueAt(i);
                if (i34Var.d == view) {
                    this.n3.removeAt(i);
                    i--;
                    if (i34Var.d.getBackground() instanceof RippleDrawable) {
                        i34Var.d.getBackground().setState(new int[0]);
                    }
                    i34Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    public final void I1() {
        w44 w44Var = this.p3;
        int i = w44Var.c;
        j34 j34Var = w44Var.Q;
        um[] umVarArr = new um[j34Var.getChildCount()];
        for (int i2 = 0; i2 < j34Var.getChildCount(); i2++) {
            View childAt = j34Var.getChildAt(i2);
            if (childAt instanceof f44) {
                umVarArr[i2] = ((f44) childAt).getSpan();
            }
        }
        w44Var.e2 = um.update(i, this, umVarArr, w44Var.e2);
    }

    @Override
    public final void O0(Canvas canvas, RectF rectF, long j) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        int i;
        boolean z2;
        Canvas canvas2 = canvas;
        w44 w44Var = this.p3;
        j34 j34Var = w44Var.Q;
        super.O0(canvas, rectF, j);
        canvas2.save();
        canvas.clipRect(rectF);
        if (this.m3 != getChildCount()) {
            I1();
            this.m3 = getChildCount();
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            sparseArray = this.h3;
            int size = sparseArray.size();
            arrayList = this.k3;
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
        if (w44Var.v2 > 0 && SystemClock.elapsedRealtime() - w44Var.v2 < G1() && w44Var.s2 != null && w44Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        float f = 0.0f;
        if (w44Var.e2 != null && j34Var != null) {
            int i5 = 0;
            while (i5 < j34Var.getChildCount()) {
                View childAt = j34Var.getChildAt(i5);
                if (childAt instanceof f44) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) xg4.l(i4, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((f44) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == w44Var.t2 - i4) {
                    z2 = z;
                    float interpolation = n63.g.getInterpolation(t1f.a(((float) (SystemClock.elapsedRealtime() - w44Var.v2)) / 140.0f, f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f2 = 1.0f - interpolation;
                        i = i5;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f2), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f3 = (f2 * 0.5f) + 0.5f;
                        canvas2.scale(f3, f3, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        w44Var.s2.draw(canvas2);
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
        ArrayList arrayList5 = this.j3;
        arrayList5.clear();
        ArrayList arrayList6 = this.i3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        long currentTimeMillis = System.currentTimeMillis();
        int i6 = 0;
        while (true) {
            int size2 = sparseArray.size();
            h34 h34Var = null;
            arrayList2 = this.l3;
            if (i6 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i6);
            f44 f44Var = (f44) arrayList7.get(i2);
            int i7 = f44Var.a;
            int i8 = i2;
            while (true) {
                if (i8 >= arrayList5.size()) {
                    break;
                } else if (((h34) arrayList5.get(i8)).N == i7) {
                    h34Var = (h34) arrayList5.get(i8);
                    arrayList5.remove(i8);
                    break;
                } else {
                    i8++;
                }
            }
            if (h34Var == null) {
                if (!arrayList2.isEmpty()) {
                    h34Var = (h34) xg4.l(1, arrayList2);
                } else {
                    h34Var = new h34(this);
                }
                h34Var.N = i7;
                h34Var.e();
            }
            arrayList6.add(h34Var);
            h34Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(f44Var.getLeft(), f44Var.getY() + f44Var.getPaddingTop());
            h34Var.O = f44Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (f44Var.getLeft() << 1);
            int measuredHeight = f44Var.getMeasuredHeight() - f44Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0 && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(0.0f, 0.0f, measuredWidth, measuredHeight))) {
                h34Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i6++;
            canvas2 = canvas;
            i2 = 0;
        }
        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((h34) arrayList5.get(i9));
                ((h34) arrayList5.get(i9)).P = null;
                ((h34) arrayList5.get(i9)).k();
            } else {
                ((h34) arrayList5.get(i9)).f();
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
        w44 w44Var = this.p3;
        j34 j34Var = w44Var.Q;
        w44Var.n2.g();
        if (this.m3 != getChildCount()) {
            I1();
            this.m3 = getChildCount();
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            sparseArray = this.h3;
            int size = sparseArray.size();
            arrayList = this.k3;
            if (i2 >= size) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i2);
            arrayList3.clear();
            arrayList.add(arrayList3);
            i2++;
        }
        sparseArray.clear();
        if (w44Var.v2 > 0 && SystemClock.elapsedRealtime() - w44Var.v2 < G1() && w44Var.s2 != null && w44Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (w44Var.e2 != null && j34Var != null) {
            for (int i3 = 0; i3 < j34Var.getChildCount(); i3++) {
                View childAt = j34Var.getChildAt(i3);
                if (childAt instanceof f44) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) xg4.l(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((f44) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == w44Var.t2 - 1) {
                    float interpolation = n63.g.getInterpolation(t1f.a(((float) (SystemClock.elapsedRealtime() - w44Var.v2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        w44Var.s2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        Canvas canvas2 = canvas;
        ArrayList arrayList5 = this.j3;
        arrayList5.clear();
        ArrayList arrayList6 = this.i3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        long currentTimeMillis = System.currentTimeMillis();
        int i4 = 0;
        while (true) {
            int size2 = sparseArray.size();
            h34 h34Var = null;
            arrayList2 = this.l3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            f44 f44Var = (f44) arrayList7.get(i);
            int i5 = f44Var.a;
            int i6 = i;
            while (true) {
                if (i6 >= arrayList5.size()) {
                    break;
                } else if (((h34) arrayList5.get(i6)).N == i5) {
                    h34Var = (h34) arrayList5.get(i6);
                    arrayList5.remove(i6);
                    break;
                } else {
                    i6++;
                }
            }
            if (h34Var == null) {
                if (!arrayList2.isEmpty()) {
                    h34Var = (h34) xg4.l(1, arrayList2);
                } else {
                    h34Var = new h34(this);
                }
                h34Var.N = i5;
                h34Var.e();
            }
            arrayList6.add(h34Var);
            h34Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(f44Var.getLeft(), f44Var.getY() + f44Var.getPaddingTop());
            h34Var.O = f44Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (f44Var.getLeft() << 1);
            int measuredHeight = f44Var.getMeasuredHeight() - f44Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0) {
                h34Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i4++;
            canvas2 = canvas;
            i = 0;
        }
        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((h34) arrayList5.get(i7));
                ((h34) arrayList5.get(i7)).P = null;
                ((h34) arrayList5.get(i7)).k();
            } else {
                ((h34) arrayList5.get(i7)).f();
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
            if (this.n3 == null) {
                this.n3 = new SparseArray();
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
                    this.n3.put(pointerId, obj);
                    G0();
                }
            } else {
                i34 i34Var = (i34) this.n3.get(pointerId);
                this.n3.remove(pointerId);
                if (F != null && i34Var != null) {
                    if (Math.sqrt(Math.pow(y - i34Var.b, 2.0d) + Math.pow(x - i34Var.a, 2.0d)) < ul.e * 3.0f && !z3) {
                        w44 w44Var = this.p3;
                        if (!w44Var.C1.isShowing() || SystemClock.elapsedRealtime() - i34Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = i34Var.d;
                            int S = RecyclerView.S(view);
                            try {
                                if (view instanceof f44) {
                                    w44Var.G((f44) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof m34) {
                                    w44Var.S.E(S, (m34) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (i34Var != null && (i34Var.d.getBackground() instanceof RippleDrawable)) {
                    i34Var.d.getBackground().setState(new int[0]);
                }
                if (i34Var != null) {
                    i34Var.d.setPressed(false);
                }
            }
        }
        if (!super.dispatchTouchEvent(motionEvent) && (z3 || this.n3.size() <= 0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void n0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            w44 w44Var = this.p3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                w44Var.M(true);
            }
            if (!canScrollVertically(1)) {
                w44Var.o(1, ul.M(36.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        I1();
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        um.release(this, this.p3.e2);
        int i = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.i3;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((h34) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.l3;
            if (i < arrayList2.size()) {
                ((h34) arrayList2.get(i)).f();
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
        w44 w44Var = this.p3;
        if (!w44Var.f) {
            boolean h = ty2.e().h(motionEvent, this, w44Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w44 w44Var = this.p3;
        if (w44Var.e0 && w44Var.d0) {
            this.g3 = true;
            w44Var.R.g1(0, 0);
            w44Var.d0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        w44Var.h(true);
        I1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.g3 = true;
        int size = View.MeasureSpec.getSize(i);
        w44 w44Var = this.p3;
        x24 x24Var = w44Var.R;
        int i3 = x24Var.J;
        if (ul.Q1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        x24Var.x1(Math.max(1, size / ul.M(f)));
        this.g3 = false;
        super.onMeasure(i, i2);
        if (i3 != x24Var.J) {
            w44Var.S.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        w44 w44Var = this.p3;
        int[] iArr = w44Var.E1;
        kz3 kz3Var = w44Var.C1;
        if (w44Var.S1 != null && kz3Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = w44Var.V1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > ul.b1(true, 0.2f) || Math.abs(w44Var.W1 - motionEvent.getY()) > ul.b1(false, 0.2f)) {
                            w44Var.V1 = -10000.0f;
                            w44Var.W1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    kz3Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (ul.M(3.0f) + iArr[0]));
                    boolean z = kz3Var.d;
                    jz3 jz3Var = kz3Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (ul.M(4.0f) + kz3Var.e)));
                        if (jz3Var.n[0] != max) {
                            ul.Y3(jz3Var);
                            int[] iArr2 = jz3Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                jz3Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (kz3Var != null && kz3Var.isShowing() && !kz3Var.d) {
                    kz3Var.dismiss();
                    int i = kz3Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) jt2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) w44Var.S1.getTag();
                    if (!w44Var.S1.c) {
                        if (str != null) {
                            yx3.j.put(str2, str);
                            str2 = w44.a(str2, str);
                        } else {
                            yx3.j.remove(str2);
                        }
                        w44Var.S1.a(yx3.f(str2), w44Var.S1.c);
                        w44Var.G(w44Var.S1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        yx3.q();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        f44 f44Var = w44Var.S1;
                        if (str != null) {
                            w44Var.G(f44Var, w44.a(replace, str));
                        } else {
                            w44Var.G(f44Var, replace);
                        }
                    }
                }
                if (kz3Var == null || !kz3Var.d) {
                    w44Var.S1 = null;
                }
                w44Var.V1 = -10000.0f;
                w44Var.W1 = -10000.0f;
            }
            if (kz3Var == null || !kz3Var.d || kz3Var.isShowing()) {
                return true;
            }
        }
        w44Var.T1 = motionEvent.getX();
        w44Var.U1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
