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
public final class c84 extends uo9 {
    public boolean i3;
    public SparseArray j3;
    public final OvershootInterpolator k3;
    private Path l3;
    public final p94 m3;

    public c84(p94 p94Var, Context context) {
        super(context, null);
        this.m3 = p94Var;
        this.k3 = new OvershootInterpolator(3.0f);
        m93 m93Var = m93.f;
    }

    public final long H1() {
        p94 p94Var = this.m3;
        return Math.max(400L, Math.min(45, p94Var.w2 - p94Var.v2) * 35) + Math.max(600L, Math.min(55, p94Var.w2 - p94Var.v2) * 40) + 150;
    }

    public final void I1(View view) {
        if (this.j3 != null) {
            int i = 0;
            while (i < this.j3.size()) {
                b84 b84Var = (b84) this.j3.valueAt(i);
                if (b84Var.d == view) {
                    this.j3.removeAt(i);
                    i--;
                    if (b84Var.d.getBackground() instanceof RippleDrawable) {
                        b84Var.d.getBackground().setState(new int[0]);
                    }
                    b84Var.d.setPressed(false);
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
        p94 p94Var = this.m3;
        if (p94Var.x2 > 0 && SystemClock.elapsedRealtime() - p94Var.x2 < H1() && p94Var.u2 != null && p94Var.v2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                View childAt = getChildAt(i);
                if (RecyclerView.U(childAt) == p94Var.v2 - 1) {
                    float interpolation = m93.g.getInterpolation(qhf.a(((float) (SystemClock.elapsedRealtime() - p94Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        p94Var.u2.draw(canvas2);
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
        p94 p94Var = this.m3;
        p94Var.p2.g();
        if (p94Var.x2 > 0 && SystemClock.elapsedRealtime() - p94Var.x2 < H1()) {
            z = true;
        } else {
            z = false;
        }
        if (z && p94Var.u2 != null && p94Var.v2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == p94Var.v2 - 1) {
                    float interpolation = m93.g.getInterpolation(qhf.a(((float) (SystemClock.elapsedRealtime() - p94Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        p94Var.u2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt2 = getChildAt(i2);
                if (childAt2 instanceof y84) {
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
                b84 b84Var = (b84) this.j3.get(pointerId);
                this.j3.remove(pointerId);
                if (H != null && b84Var != null) {
                    if (Math.sqrt(Math.pow(y - b84Var.b, 2.0d) + Math.pow(x - b84Var.a, 2.0d)) < cn.e * 3.0f && !z3) {
                        p94 p94Var = this.m3;
                        if (!p94Var.F1.isShowing() || SystemClock.elapsedRealtime() - b84Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = b84Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof y84) {
                                    p94Var.G((y84) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof f84) {
                                    p94Var.V.E(U, (f84) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (b84Var != null && (b84Var.d.getBackground() instanceof RippleDrawable)) {
                    b84Var.d.getBackground().setState(new int[0]);
                }
                if (b84Var != null) {
                    b84Var.d.setPressed(false);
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
        p94 p94Var = this.m3;
        if (!p94Var.f) {
            boolean h = p13.e().h(motionEvent, this, p94Var.j2, this.r2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p94 p94Var = this.m3;
        if (p94Var.h0 && p94Var.g0) {
            this.i3 = true;
            p94Var.U.g1(0, 0);
            p94Var.g0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        p94Var.h(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.i3 = true;
        int size = View.MeasureSpec.getSize(i);
        p94 p94Var = this.m3;
        r74 r74Var = p94Var.U;
        int i3 = r74Var.J;
        if (cn.S1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        r74Var.x1(Math.max(1, size / cn.M(f)));
        this.i3 = false;
        super.onMeasure(i, i2);
        if (i3 != r74Var.J) {
            p94Var.V.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        p94 p94Var = this.m3;
        int[] iArr = p94Var.H1;
        f44 f44Var = p94Var.F1;
        if (p94Var.V1 != null && f44Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = p94Var.Y1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > cn.d1(true, 0.2f) || Math.abs(p94Var.Z1 - motionEvent.getY()) > cn.d1(false, 0.2f)) {
                            p94Var.Y1 = -10000.0f;
                            p94Var.Z1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    f44Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (cn.M(3.0f) + iArr[0]));
                    boolean z = f44Var.d;
                    e44 e44Var = f44Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (cn.M(4.0f) + f44Var.e)));
                        if (e44Var.n[0] != max) {
                            cn.b4(e44Var);
                            int[] iArr2 = e44Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                e44Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (f44Var != null && f44Var.isShowing() && !f44Var.d) {
                    f44Var.dismiss();
                    int i = f44Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) iw2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) p94Var.V1.getTag();
                    if (!p94Var.V1.b) {
                        if (str != null) {
                            u24.j.put(str2, str);
                            str2 = p94.c(str2, str);
                        } else {
                            u24.j.remove(str2);
                        }
                        p94Var.V1.a(u24.f(str2), p94Var.V1.b);
                        p94Var.G(p94Var.V1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        u24.r();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        y84 y84Var = p94Var.V1;
                        if (str != null) {
                            p94Var.G(y84Var, p94.c(replace, str));
                        } else {
                            p94Var.G(y84Var, replace);
                        }
                    }
                }
                if (f44Var == null || !f44Var.d) {
                    p94Var.V1 = null;
                }
                p94Var.Y1 = -10000.0f;
                p94Var.Z1 = -10000.0f;
            }
            if (f44Var == null || !f44Var.d || f44Var.isShowing()) {
                return true;
            }
        }
        p94Var.W1 = motionEvent.getX();
        p94Var.X1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            p94 p94Var = this.m3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                p94Var.L(true);
            }
            if (!canScrollVertically(1)) {
                p94Var.o(1, cn.M(36.0f));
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
