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
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
public final class a44 extends bi9 {
    public boolean f3;
    public SparseArray g3;
    public final OvershootInterpolator h3;
    private Path i3;
    public final n54 j3;

    public a44(n54 n54Var, Context context) {
        super(context, null);
        this.j3 = n54Var;
        this.h3 = new OvershootInterpolator(3.0f);
        a73 a73Var = a73.f;
    }

    public final long H1() {
        n54 n54Var = this.j3;
        return Math.max(400L, Math.min(45, n54Var.t2 - n54Var.s2) * 35) + Math.max(600L, Math.min(55, n54Var.t2 - n54Var.s2) * 40) + 150;
    }

    public final void I1(View view) {
        if (this.g3 != null) {
            int i = 0;
            while (i < this.g3.size()) {
                z34 z34Var = (z34) this.g3.valueAt(i);
                if (z34Var.d == view) {
                    this.g3.removeAt(i);
                    i--;
                    if (z34Var.d.getBackground() instanceof RippleDrawable) {
                        z34Var.d.getBackground().setState(new int[0]);
                    }
                    z34Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    @Override
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        Canvas canvas2;
        super.Q0(canvas, rectF, j);
        canvas.save();
        canvas.clipRect(rectF);
        n54 n54Var = this.j3;
        if (n54Var.u2 > 0 && SystemClock.elapsedRealtime() - n54Var.u2 < H1() && n54Var.r2 != null && n54Var.s2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                View childAt = getChildAt(i);
                if (RecyclerView.U(childAt) == n54Var.s2 - 1) {
                    float interpolation = a73.g.getInterpolation(u7f.a(((float) (SystemClock.elapsedRealtime() - n54Var.u2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        n54Var.r2.draw(canvas2);
                        canvas2.restore();
                        i++;
                        canvas = canvas2;
                    }
                }
                canvas2 = canvas;
                i++;
                canvas = canvas2;
            }
        }
        canvas.restore();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        View childAt;
        super.dispatchDraw(canvas);
        n54 n54Var = this.j3;
        n54Var.m2.g();
        if (n54Var.u2 > 0 && SystemClock.elapsedRealtime() - n54Var.u2 < H1()) {
            z = true;
        } else {
            z = false;
        }
        if (z && n54Var.r2 != null && n54Var.s2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == n54Var.s2 - 1) {
                    float interpolation = a73.g.getInterpolation(u7f.a(((float) (SystemClock.elapsedRealtime() - n54Var.u2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        n54Var.r2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt2 = getChildAt(i2);
                if (childAt2 instanceof w44) {
                    childAt2.invalidate();
                }
            }
            invalidate();
        }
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
            if (this.g3 == null) {
                this.g3 = new SparseArray();
            }
            float x = motionEvent.getX(actionIndex);
            float y = motionEvent.getY(actionIndex);
            View H = H(x, y);
            if (z) {
                if (H != null) {
                    ?? obj = new Object();
                    obj.a = x;
                    obj.b = y;
                    obj.c = SystemClock.elapsedRealtime();
                    obj.d = H;
                    if (H.getBackground() instanceof RippleDrawable) {
                        H.getBackground().setState(new int[]{16842919, 16842910});
                    }
                    obj.d.setPressed(true);
                    this.g3.put(pointerId, obj);
                    I0();
                }
            } else {
                z34 z34Var = (z34) this.g3.get(pointerId);
                this.g3.remove(pointerId);
                if (H != null && z34Var != null) {
                    if (Math.sqrt(Math.pow(y - z34Var.b, 2.0d) + Math.pow(x - z34Var.a, 2.0d)) < bm.e * 3.0f && !z3) {
                        n54 n54Var = this.j3;
                        if (!n54Var.C1.isShowing() || SystemClock.elapsedRealtime() - z34Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = z34Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof w44) {
                                    n54Var.G((w44) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof d44) {
                                    n54Var.S.E(U, (d44) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (z34Var != null && (z34Var.d.getBackground() instanceof RippleDrawable)) {
                    z34Var.d.getBackground().setState(new int[0]);
                }
                if (z34Var != null) {
                    z34Var.d.setPressed(false);
                }
            }
        }
        if (!super.dispatchTouchEvent(motionEvent) && (z3 || this.g3.size() <= 0)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n54 n54Var = this.j3;
        if (!n54Var.f) {
            boolean h = fz2.e().h(motionEvent, this, n54Var.g2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n54 n54Var = this.j3;
        if (n54Var.e0 && n54Var.d0) {
            this.f3 = true;
            n54Var.R.g1(0, 0);
            n54Var.d0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        n54Var.h(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.f3 = true;
        int size = View.MeasureSpec.getSize(i);
        n54 n54Var = this.j3;
        p34 p34Var = n54Var.R;
        int i3 = p34Var.J;
        if (bm.S1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        p34Var.x1(Math.max(1, size / bm.M(f)));
        this.f3 = false;
        super.onMeasure(i, i2);
        if (i3 != p34Var.J) {
            n54Var.S.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        n54 n54Var = this.j3;
        int[] iArr = n54Var.E1;
        d04 d04Var = n54Var.C1;
        if (n54Var.S1 != null && d04Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = n54Var.V1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > bm.d1(true, 0.2f) || Math.abs(n54Var.W1 - motionEvent.getY()) > bm.d1(false, 0.2f)) {
                            n54Var.V1 = -10000.0f;
                            n54Var.W1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    d04Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (bm.M(3.0f) + iArr[0]));
                    boolean z = d04Var.d;
                    c04 c04Var = d04Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (bm.M(4.0f) + d04Var.e)));
                        if (c04Var.n[0] != max) {
                            bm.b4(c04Var);
                            int[] iArr2 = c04Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                c04Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (d04Var != null && d04Var.isShowing() && !d04Var.d) {
                    d04Var.dismiss();
                    int i = d04Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) xt2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) n54Var.S1.getTag();
                    if (!n54Var.S1.b) {
                        if (str != null) {
                            sy3.j.put(str2, str);
                            str2 = n54.a(str2, str);
                        } else {
                            sy3.j.remove(str2);
                        }
                        n54Var.S1.a(sy3.f(str2), n54Var.S1.b);
                        n54Var.G(n54Var.S1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        sy3.r();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        w44 w44Var = n54Var.S1;
                        if (str != null) {
                            n54Var.G(w44Var, n54.a(replace, str));
                        } else {
                            n54Var.G(w44Var, replace);
                        }
                    }
                }
                if (d04Var == null || !d04Var.d) {
                    n54Var.S1 = null;
                }
                n54Var.V1 = -10000.0f;
                n54Var.W1 = -10000.0f;
            }
            if (d04Var == null || !d04Var.d || d04Var.isShowing()) {
                return true;
            }
        }
        n54Var.T1 = motionEvent.getX();
        n54Var.U1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            n54 n54Var = this.j3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                n54Var.L(true);
            }
            if (!canScrollVertically(1)) {
                n54Var.o(1, bm.M(36.0f));
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
