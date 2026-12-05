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
public final class f34 extends td9 {
    public boolean f3;
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public int l3;
    public SparseArray m3;
    private Path n3;
    public final s44 o3;

    public f34(s44 s44Var, Context context) {
        super(context, null);
        this.o3 = s44Var;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = -1;
        j63 j63Var = j63.f;
    }

    public final long F1() {
        s44 s44Var = this.o3;
        return Math.max(400L, Math.min(45, s44Var.u2 - s44Var.t2) * 35) + Math.max(600L, Math.min(55, s44Var.u2 - s44Var.t2) * 40) + 150;
    }

    public final void G1(View view) {
        if (this.m3 != null) {
            int i = 0;
            while (i < this.m3.size()) {
                e34 e34Var = (e34) this.m3.valueAt(i);
                if (e34Var.d == view) {
                    this.m3.removeAt(i);
                    i--;
                    if (e34Var.d.getBackground() instanceof RippleDrawable) {
                        e34Var.d.getBackground().setState(new int[0]);
                    }
                    e34Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    public final void H1() {
        s44 s44Var = this.o3;
        int i = s44Var.c;
        f34 f34Var = s44Var.Q;
        pm[] pmVarArr = new pm[f34Var.getChildCount()];
        for (int i2 = 0; i2 < f34Var.getChildCount(); i2++) {
            View childAt = f34Var.getChildAt(i2);
            if (childAt instanceof b44) {
                pmVarArr[i2] = ((b44) childAt).getSpan();
            }
        }
        s44Var.e2 = pm.update(i, this, pmVarArr, s44Var.e2);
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
        s44 s44Var = this.o3;
        f34 f34Var = s44Var.Q;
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
        if (s44Var.v2 > 0 && SystemClock.elapsedRealtime() - s44Var.v2 < F1() && s44Var.s2 != null && s44Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        float f = 0.0f;
        if (s44Var.e2 != null && f34Var != null) {
            int i5 = 0;
            while (i5 < f34Var.getChildCount()) {
                View childAt = f34Var.getChildAt(i5);
                if (childAt instanceof b44) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) tg4.m(i4, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((b44) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == s44Var.t2 - i4) {
                    z2 = z;
                    float interpolation = j63.g.getInterpolation(p1f.a(((float) (SystemClock.elapsedRealtime() - s44Var.v2)) / 140.0f, f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f2 = 1.0f - interpolation;
                        i = i5;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f2), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f3 = (f2 * 0.5f) + 0.5f;
                        canvas2.scale(f3, f3, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        s44Var.s2.draw(canvas2);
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
            d34 d34Var = null;
            arrayList2 = this.k3;
            if (i6 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i6);
            b44 b44Var = (b44) arrayList7.get(i2);
            int i7 = b44Var.a;
            int i8 = i2;
            while (true) {
                if (i8 >= arrayList5.size()) {
                    break;
                } else if (((d34) arrayList5.get(i8)).N == i7) {
                    d34Var = (d34) arrayList5.get(i8);
                    arrayList5.remove(i8);
                    break;
                } else {
                    i8++;
                }
            }
            if (d34Var == null) {
                if (!arrayList2.isEmpty()) {
                    d34Var = (d34) tg4.m(1, arrayList2);
                } else {
                    d34Var = new d34(this);
                }
                d34Var.N = i7;
                d34Var.e();
            }
            arrayList6.add(d34Var);
            d34Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(b44Var.getLeft(), b44Var.getY() + b44Var.getPaddingTop());
            d34Var.O = b44Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (b44Var.getLeft() << 1);
            int measuredHeight = b44Var.getMeasuredHeight() - b44Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0 && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(0.0f, 0.0f, measuredWidth, measuredHeight))) {
                d34Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i6++;
            canvas2 = canvas;
            i2 = 0;
        }
        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((d34) arrayList5.get(i9));
                ((d34) arrayList5.get(i9)).P = null;
                ((d34) arrayList5.get(i9)).k();
            } else {
                ((d34) arrayList5.get(i9)).f();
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
        s44 s44Var = this.o3;
        f34 f34Var = s44Var.Q;
        s44Var.n2.g();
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
        if (s44Var.v2 > 0 && SystemClock.elapsedRealtime() - s44Var.v2 < F1() && s44Var.s2 != null && s44Var.t2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (s44Var.e2 != null && f34Var != null) {
            for (int i3 = 0; i3 < f34Var.getChildCount(); i3++) {
                View childAt = f34Var.getChildAt(i3);
                if (childAt instanceof b44) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList4 = (ArrayList) tg4.m(1, arrayList);
                        } else {
                            arrayList4 = new ArrayList();
                        }
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((b44) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == s44Var.t2 - 1) {
                    float interpolation = j63.g.getInterpolation(p1f.a(((float) (SystemClock.elapsedRealtime() - s44Var.v2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        s44Var.s2.draw(canvas);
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
            d34 d34Var = null;
            arrayList2 = this.k3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            b44 b44Var = (b44) arrayList7.get(i);
            int i5 = b44Var.a;
            int i6 = i;
            while (true) {
                if (i6 >= arrayList5.size()) {
                    break;
                } else if (((d34) arrayList5.get(i6)).N == i5) {
                    d34Var = (d34) arrayList5.get(i6);
                    arrayList5.remove(i6);
                    break;
                } else {
                    i6++;
                }
            }
            if (d34Var == null) {
                if (!arrayList2.isEmpty()) {
                    d34Var = (d34) tg4.m(1, arrayList2);
                } else {
                    d34Var = new d34(this);
                }
                d34Var.N = i5;
                d34Var.e();
            }
            arrayList6.add(d34Var);
            d34Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(b44Var.getLeft(), b44Var.getY() + b44Var.getPaddingTop());
            d34Var.O = b44Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (b44Var.getLeft() << 1);
            int measuredHeight = b44Var.getMeasuredHeight() - b44Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0) {
                d34Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i4++;
            canvas2 = canvas;
            i = 0;
        }
        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((d34) arrayList5.get(i7));
                ((d34) arrayList5.get(i7)).P = null;
                ((d34) arrayList5.get(i7)).k();
            } else {
                ((d34) arrayList5.get(i7)).f();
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
                e34 e34Var = (e34) this.m3.get(pointerId);
                this.m3.remove(pointerId);
                if (F != null && e34Var != null) {
                    if (Math.sqrt(Math.pow(y - e34Var.b, 2.0d) + Math.pow(x - e34Var.a, 2.0d)) < pl.e * 3.0f && !z3) {
                        s44 s44Var = this.o3;
                        if (!s44Var.C1.isShowing() || SystemClock.elapsedRealtime() - e34Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = e34Var.d;
                            int S = RecyclerView.S(view);
                            try {
                                if (view instanceof b44) {
                                    s44Var.G((b44) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof i34) {
                                    s44Var.S.E(S, (i34) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (e34Var != null && (e34Var.d.getBackground() instanceof RippleDrawable)) {
                    e34Var.d.getBackground().setState(new int[0]);
                }
                if (e34Var != null) {
                    e34Var.d.setPressed(false);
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
            s44 s44Var = this.o3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                s44Var.M(true);
            }
            if (!canScrollVertically(1)) {
                s44Var.o(1, pl.M(36.0f));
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
        pm.release(this, this.o3.e2);
        int i = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.h3;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((d34) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.k3;
            if (i < arrayList2.size()) {
                ((d34) arrayList2.get(i)).f();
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
        s44 s44Var = this.o3;
        if (!s44Var.f) {
            boolean h = oy2.e().h(motionEvent, this, s44Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        s44 s44Var = this.o3;
        if (s44Var.e0 && s44Var.d0) {
            this.f3 = true;
            s44Var.R.g1(0, 0);
            s44Var.d0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        s44Var.h(true);
        H1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.f3 = true;
        int size = View.MeasureSpec.getSize(i);
        s44 s44Var = this.o3;
        t24 t24Var = s44Var.R;
        int i3 = t24Var.J;
        if (pl.Q1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        t24Var.x1(Math.max(1, size / pl.M(f)));
        this.f3 = false;
        super.onMeasure(i, i2);
        if (i3 != t24Var.J) {
            s44Var.S.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        s44 s44Var = this.o3;
        int[] iArr = s44Var.E1;
        gz3 gz3Var = s44Var.C1;
        if (s44Var.S1 != null && gz3Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = s44Var.V1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > pl.b1(true, 0.2f) || Math.abs(s44Var.W1 - motionEvent.getY()) > pl.b1(false, 0.2f)) {
                            s44Var.V1 = -10000.0f;
                            s44Var.W1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    gz3Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (pl.M(3.0f) + iArr[0]));
                    boolean z = gz3Var.d;
                    fz3 fz3Var = gz3Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (pl.M(4.0f) + gz3Var.e)));
                        if (fz3Var.n[0] != max) {
                            pl.Y3(fz3Var);
                            int[] iArr2 = fz3Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                fz3Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (gz3Var != null && gz3Var.isShowing() && !gz3Var.d) {
                    gz3Var.dismiss();
                    int i = gz3Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) ft2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) s44Var.S1.getTag();
                    if (!s44Var.S1.c) {
                        if (str != null) {
                            ux3.j.put(str2, str);
                            str2 = s44.c(str2, str);
                        } else {
                            ux3.j.remove(str2);
                        }
                        s44Var.S1.a(ux3.f(str2), s44Var.S1.c);
                        s44Var.G(s44Var.S1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        ux3.q();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        b44 b44Var = s44Var.S1;
                        if (str != null) {
                            s44Var.G(b44Var, s44.c(replace, str));
                        } else {
                            s44Var.G(b44Var, replace);
                        }
                    }
                }
                if (gz3Var == null || !gz3Var.d) {
                    s44Var.S1 = null;
                }
                s44Var.V1 = -10000.0f;
                s44Var.W1 = -10000.0f;
            }
            if (gz3Var == null || !gz3Var.d || gz3Var.isShowing()) {
                return true;
            }
        }
        s44Var.T1 = motionEvent.getX();
        s44Var.U1 = motionEvent.getY();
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
