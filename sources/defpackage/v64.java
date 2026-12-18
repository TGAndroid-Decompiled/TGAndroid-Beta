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
public final class v64 extends bn9 {
    public boolean j3;
    public SparseArray k3;
    public final OvershootInterpolator l3;
    private Path m3;
    public final i84 n3;

    public v64(i84 i84Var, Context context) {
        super(context, null);
        this.n3 = i84Var;
        this.l3 = new OvershootInterpolator(3.0f);
        i83 i83Var = i83.f;
    }

    public final long G1() {
        i84 i84Var = this.n3;
        return Math.max(400L, Math.min(45, i84Var.w2 - i84Var.v2) * 35) + Math.max(600L, Math.min(55, i84Var.w2 - i84Var.v2) * 40) + 150;
    }

    public final void H1(View view) {
        if (this.k3 != null) {
            int i = 0;
            while (i < this.k3.size()) {
                u64 u64Var = (u64) this.k3.valueAt(i);
                if (u64Var.d == view) {
                    this.k3.removeAt(i);
                    i--;
                    if (u64Var.d.getBackground() instanceof RippleDrawable) {
                        u64Var.d.getBackground().setState(new int[0]);
                    }
                    u64Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    @Override
    public final void P0(Canvas canvas, RectF rectF, long j) {
        Canvas canvas2;
        super.P0(canvas, rectF, j);
        canvas.save();
        canvas.clipRect(rectF);
        i84 i84Var = this.n3;
        if (i84Var.x2 > 0 && SystemClock.elapsedRealtime() - i84Var.x2 < G1() && i84Var.u2 != null && i84Var.v2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                View childAt = getChildAt(i);
                if (RecyclerView.U(childAt) == i84Var.v2 - 1) {
                    float interpolation = i83.g.getInterpolation(dff.a(((float) (SystemClock.elapsedRealtime() - i84Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        i84Var.u2.draw(canvas2);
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
        i84 i84Var = this.n3;
        i84Var.p2.g();
        if (i84Var.x2 > 0 && SystemClock.elapsedRealtime() - i84Var.x2 < G1()) {
            z = true;
        } else {
            z = false;
        }
        if (z && i84Var.u2 != null && i84Var.v2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == i84Var.v2 - 1) {
                    float interpolation = i83.g.getInterpolation(dff.a(((float) (SystemClock.elapsedRealtime() - i84Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        i84Var.u2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt2 = getChildAt(i2);
                if (childAt2 instanceof r74) {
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
            if (this.k3 == null) {
                this.k3 = new SparseArray();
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
                    this.k3.put(pointerId, obj);
                    I0();
                }
            } else {
                u64 u64Var = (u64) this.k3.get(pointerId);
                this.k3.remove(pointerId);
                if (H != null && u64Var != null) {
                    if (Math.sqrt(Math.pow(y - u64Var.b, 2.0d) + Math.pow(x - u64Var.a, 2.0d)) < cm.e * 3.0f && !z3) {
                        i84 i84Var = this.n3;
                        if (!i84Var.F1.isShowing() || SystemClock.elapsedRealtime() - u64Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = u64Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof r74) {
                                    i84Var.F((r74) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof y64) {
                                    i84Var.V.E(U, (y64) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (u64Var != null && (u64Var.d.getBackground() instanceof RippleDrawable)) {
                    u64Var.d.getBackground().setState(new int[0]);
                }
                if (u64Var != null) {
                    u64Var.d.setPressed(false);
                }
            }
        }
        if (!super.dispatchTouchEvent(motionEvent) && (z3 || this.k3.size() <= 0)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        i84 i84Var = this.n3;
        if (!i84Var.f) {
            boolean h = n03.e().h(motionEvent, this, i84Var.j2, this.r2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i84 i84Var = this.n3;
        if (i84Var.h0 && i84Var.g0) {
            this.j3 = true;
            i84Var.U.g1(0, 0);
            i84Var.g0 = false;
            this.j3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        i84Var.h(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.j3 = true;
        int size = View.MeasureSpec.getSize(i);
        i84 i84Var = this.n3;
        k64 k64Var = i84Var.U;
        int i3 = k64Var.J;
        if (cm.R1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        k64Var.x1(Math.max(1, size / cm.M(f)));
        this.j3 = false;
        super.onMeasure(i, i2);
        if (i3 != k64Var.J) {
            i84Var.V.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        i84 i84Var = this.n3;
        int[] iArr = i84Var.H1;
        x24 x24Var = i84Var.F1;
        if (i84Var.V1 != null && x24Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = i84Var.Y1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > cm.c1(true, 0.2f) || Math.abs(i84Var.Z1 - motionEvent.getY()) > cm.c1(false, 0.2f)) {
                            i84Var.Y1 = -10000.0f;
                            i84Var.Z1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    x24Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (cm.M(3.0f) + iArr[0]));
                    boolean z = x24Var.d;
                    w24 w24Var = x24Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (cm.M(4.0f) + x24Var.e)));
                        if (w24Var.n[0] != max) {
                            cm.Z3(w24Var);
                            int[] iArr2 = w24Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                w24Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (x24Var != null && x24Var.isShowing() && !x24Var.d) {
                    x24Var.dismiss();
                    int i = x24Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) fv2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) i84Var.V1.getTag();
                    if (!i84Var.V1.b) {
                        if (str != null) {
                            m14.j.put(str2, str);
                            str2 = i84.c(str2, str);
                        } else {
                            m14.j.remove(str2);
                        }
                        i84Var.V1.a(m14.f(str2), i84Var.V1.b);
                        i84Var.F(i84Var.V1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        m14.r();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        r74 r74Var = i84Var.V1;
                        if (str != null) {
                            i84Var.F(r74Var, i84.c(replace, str));
                        } else {
                            i84Var.F(r74Var, replace);
                        }
                    }
                }
                if (x24Var == null || !x24Var.d) {
                    i84Var.V1 = null;
                }
                i84Var.Y1 = -10000.0f;
                i84Var.Z1 = -10000.0f;
            }
            if (x24Var == null || !x24Var.d || x24Var.isShowing()) {
                return true;
            }
        }
        i84Var.W1 = motionEvent.getX();
        i84Var.X1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            i84 i84Var = this.n3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                i84Var.K(true);
            }
            if (!canScrollVertically(1)) {
                i84Var.o(1, cm.M(36.0f));
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.j3) {
            return;
        }
        super.requestLayout();
    }
}
