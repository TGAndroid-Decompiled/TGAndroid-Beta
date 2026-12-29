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
public final class i44 extends ch9 {
    public boolean i3;
    public SparseArray j3;
    public final OvershootInterpolator k3;
    private Path l3;
    public final u54 m3;

    public i44(u54 u54Var, Context context) {
        super(context, null);
        this.m3 = u54Var;
        this.k3 = new OvershootInterpolator(3.0f);
        i63 i63Var = i63.f;
    }

    public final long I1() {
        u54 u54Var = this.m3;
        return Math.max(400L, Math.min(45, u54Var.w2 - u54Var.v2) * 35) + Math.max(600L, Math.min(55, u54Var.w2 - u54Var.v2) * 40) + 150;
    }

    public final void J1(View view) {
        if (this.j3 != null) {
            int i = 0;
            while (i < this.j3.size()) {
                h44 h44Var = (h44) this.j3.valueAt(i);
                if (h44Var.d == view) {
                    this.j3.removeAt(i);
                    i--;
                    if (h44Var.d.getBackground() instanceof RippleDrawable) {
                        h44Var.d.getBackground().setState(new int[0]);
                    }
                    h44Var.d.setPressed(false);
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
        u54 u54Var = this.m3;
        if (u54Var.x2 > 0 && SystemClock.elapsedRealtime() - u54Var.x2 < I1() && u54Var.u2 != null && u54Var.v2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                View childAt = getChildAt(i);
                if (RecyclerView.U(childAt) == u54Var.v2 - 1) {
                    float interpolation = i63.g.getInterpolation(mvh.a(((float) (SystemClock.elapsedRealtime() - u54Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        u54Var.u2.draw(canvas2);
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
        u54 u54Var = this.m3;
        u54Var.p2.g();
        if (u54Var.x2 > 0 && SystemClock.elapsedRealtime() - u54Var.x2 < I1()) {
            z = true;
        } else {
            z = false;
        }
        if (z && u54Var.u2 != null && u54Var.v2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == u54Var.v2 - 1) {
                    float interpolation = i63.g.getInterpolation(mvh.a(((float) (SystemClock.elapsedRealtime() - u54Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        u54Var.u2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt2 = getChildAt(i2);
                if (childAt2 instanceof e54) {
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
                h44 h44Var = (h44) this.j3.get(pointerId);
                this.j3.remove(pointerId);
                if (H != null && h44Var != null) {
                    if (Math.sqrt(Math.pow(y - h44Var.b, 2.0d) + Math.pow(x - h44Var.a, 2.0d)) < nm.e * 3.0f && !z3) {
                        u54 u54Var = this.m3;
                        if (!u54Var.F1.isShowing() || SystemClock.elapsedRealtime() - h44Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = h44Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof e54) {
                                    u54Var.F((e54) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof l44) {
                                    u54Var.V.E(U, (l44) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (h44Var != null && (h44Var.d.getBackground() instanceof RippleDrawable)) {
                    h44Var.d.getBackground().setState(new int[0]);
                }
                if (h44Var != null) {
                    h44Var.d.setPressed(false);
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
        u54 u54Var = this.m3;
        if (!u54Var.f) {
            boolean h = oy2.e().h(motionEvent, this, u54Var.j2, this.r2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        u54 u54Var = this.m3;
        if (u54Var.h0 && u54Var.g0) {
            this.i3 = true;
            u54Var.U.g1(0, 0);
            u54Var.g0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        u54Var.h(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.i3 = true;
        int size = View.MeasureSpec.getSize(i);
        u54 u54Var = this.m3;
        n34 n34Var = u54Var.U;
        int i3 = n34Var.J;
        if (nm.S1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        n34Var.x1(Math.max(1, size / nm.M(f)));
        this.i3 = false;
        super.onMeasure(i, i2);
        if (i3 != n34Var.J) {
            u54Var.V.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        u54 u54Var = this.m3;
        int[] iArr = u54Var.H1;
        y04 y04Var = u54Var.F1;
        if (u54Var.V1 != null && y04Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = u54Var.Y1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > nm.d1(true, 0.2f) || Math.abs(u54Var.Z1 - motionEvent.getY()) > nm.d1(false, 0.2f)) {
                            u54Var.Y1 = -10000.0f;
                            u54Var.Z1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    y04Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (nm.M(3.0f) + iArr[0]));
                    boolean z = y04Var.d;
                    x04 x04Var = y04Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (nm.M(4.0f) + y04Var.e)));
                        if (x04Var.n[0] != max) {
                            nm.c4(x04Var);
                            int[] iArr2 = x04Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                x04Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (y04Var != null && y04Var.isShowing() && !y04Var.d) {
                    y04Var.dismiss();
                    int i = y04Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) mt2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) u54Var.V1.getTag();
                    if (!u54Var.V1.b) {
                        if (str != null) {
                            oz3.j.put(str2, str);
                            str2 = u54.b(str2, str);
                        } else {
                            oz3.j.remove(str2);
                        }
                        u54Var.V1.a(oz3.f(str2), u54Var.V1.b);
                        u54Var.F(u54Var.V1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        oz3.r();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        e54 e54Var = u54Var.V1;
                        if (str != null) {
                            u54Var.F(e54Var, u54.b(replace, str));
                        } else {
                            u54Var.F(e54Var, replace);
                        }
                    }
                }
                if (y04Var == null || !y04Var.d) {
                    u54Var.V1 = null;
                }
                u54Var.Y1 = -10000.0f;
                u54Var.Z1 = -10000.0f;
            }
            if (y04Var == null || !y04Var.d || y04Var.isShowing()) {
                return true;
            }
        }
        u54Var.W1 = motionEvent.getX();
        u54Var.X1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            u54 u54Var = this.m3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                u54Var.L(true);
            }
            if (!canScrollVertically(1)) {
                u54Var.o(1, nm.M(36.0f));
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
