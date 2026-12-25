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
public final class a84 extends un9 {
    public boolean i3;
    public SparseArray j3;
    public final OvershootInterpolator k3;
    private Path l3;
    public final n94 m3;

    public a84(n94 n94Var, Context context) {
        super(context, null);
        this.m3 = n94Var;
        this.k3 = new OvershootInterpolator(3.0f);
        k93 k93Var = k93.f;
    }

    public final long I1() {
        n94 n94Var = this.m3;
        return Math.max(400L, Math.min(45, n94Var.w2 - n94Var.v2) * 35) + Math.max(600L, Math.min(55, n94Var.w2 - n94Var.v2) * 40) + 150;
    }

    public final void J1(View view) {
        if (this.j3 != null) {
            int i = 0;
            while (i < this.j3.size()) {
                z74 z74Var = (z74) this.j3.valueAt(i);
                if (z74Var.d == view) {
                    this.j3.removeAt(i);
                    i--;
                    if (z74Var.d.getBackground() instanceof RippleDrawable) {
                        z74Var.d.getBackground().setState(new int[0]);
                    }
                    z74Var.d.setPressed(false);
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
        n94 n94Var = this.m3;
        if (n94Var.x2 > 0 && SystemClock.elapsedRealtime() - n94Var.x2 < I1() && n94Var.u2 != null && n94Var.v2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                View childAt = getChildAt(i);
                if (RecyclerView.U(childAt) == n94Var.v2 - 1) {
                    float interpolation = k93.g.getInterpolation(igf.a(((float) (SystemClock.elapsedRealtime() - n94Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        n94Var.u2.draw(canvas2);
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
        n94 n94Var = this.m3;
        n94Var.p2.g();
        if (n94Var.x2 > 0 && SystemClock.elapsedRealtime() - n94Var.x2 < I1()) {
            z = true;
        } else {
            z = false;
        }
        if (z && n94Var.u2 != null && n94Var.v2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == n94Var.v2 - 1) {
                    float interpolation = k93.g.getInterpolation(igf.a(((float) (SystemClock.elapsedRealtime() - n94Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        n94Var.u2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt2 = getChildAt(i2);
                if (childAt2 instanceof w84) {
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
            if (this.j3 == null) {
                this.j3 = new SparseArray();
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
                    this.j3.put(pointerId, obj);
                    I0();
                }
            } else {
                z74 z74Var = (z74) this.j3.get(pointerId);
                this.j3.remove(pointerId);
                if (H != null && z74Var != null) {
                    if (Math.sqrt(Math.pow(y - z74Var.b, 2.0d) + Math.pow(x - z74Var.a, 2.0d)) < cn.e * 3.0f && !z3) {
                        n94 n94Var = this.m3;
                        if (!n94Var.F1.isShowing() || SystemClock.elapsedRealtime() - z74Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = z74Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof w84) {
                                    n94Var.G((w84) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof d84) {
                                    n94Var.V.E(U, (d84) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (z74Var != null && (z74Var.d.getBackground() instanceof RippleDrawable)) {
                    z74Var.d.getBackground().setState(new int[0]);
                }
                if (z74Var != null) {
                    z74Var.d.setPressed(false);
                }
            }
        }
        if (!super.dispatchTouchEvent(motionEvent) && (z3 || this.j3.size() <= 0)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n94 n94Var = this.m3;
        if (!n94Var.f) {
            boolean h = n13.e().h(motionEvent, this, n94Var.j2, this.r2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n94 n94Var = this.m3;
        if (n94Var.h0 && n94Var.g0) {
            this.i3 = true;
            n94Var.U.g1(0, 0);
            n94Var.g0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        n94Var.h(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.i3 = true;
        int size = View.MeasureSpec.getSize(i);
        n94 n94Var = this.m3;
        p74 p74Var = n94Var.U;
        int i3 = p74Var.J;
        if (cn.S1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        p74Var.x1(Math.max(1, size / cn.M(f)));
        this.i3 = false;
        super.onMeasure(i, i2);
        if (i3 != p74Var.J) {
            n94Var.V.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        n94 n94Var = this.m3;
        int[] iArr = n94Var.H1;
        d44 d44Var = n94Var.F1;
        if (n94Var.V1 != null && d44Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = n94Var.Y1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > cn.d1(true, 0.2f) || Math.abs(n94Var.Z1 - motionEvent.getY()) > cn.d1(false, 0.2f)) {
                            n94Var.Y1 = -10000.0f;
                            n94Var.Z1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    d44Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (cn.M(3.0f) + iArr[0]));
                    boolean z = d44Var.d;
                    c44 c44Var = d44Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (cn.M(4.0f) + d44Var.e)));
                        if (c44Var.n[0] != max) {
                            cn.b4(c44Var);
                            int[] iArr2 = c44Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                c44Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (d44Var != null && d44Var.isShowing() && !d44Var.d) {
                    d44Var.dismiss();
                    int i = d44Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) gw2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) n94Var.V1.getTag();
                    if (!n94Var.V1.b) {
                        if (str != null) {
                            s24.j.put(str2, str);
                            str2 = n94.c(str2, str);
                        } else {
                            s24.j.remove(str2);
                        }
                        n94Var.V1.a(s24.f(str2), n94Var.V1.b);
                        n94Var.G(n94Var.V1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        s24.r();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        w84 w84Var = n94Var.V1;
                        if (str != null) {
                            n94Var.G(w84Var, n94.c(replace, str));
                        } else {
                            n94Var.G(w84Var, replace);
                        }
                    }
                }
                if (d44Var == null || !d44Var.d) {
                    n94Var.V1 = null;
                }
                n94Var.Y1 = -10000.0f;
                n94Var.Z1 = -10000.0f;
            }
            if (d44Var == null || !d44Var.d || d44Var.isShowing()) {
                return true;
            }
        }
        n94Var.W1 = motionEvent.getX();
        n94Var.X1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            n94 n94Var = this.m3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                n94Var.L(true);
            }
            if (!canScrollVertically(1)) {
                n94Var.o(1, cn.M(36.0f));
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
