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
public final class n24 extends rb9 {
    public boolean i3;
    public SparseArray j3;
    public final OvershootInterpolator k3;
    private Path l3;
    public final w34 m3;

    public n24(w34 w34Var, Context context) {
        super(context, null);
        this.m3 = w34Var;
        this.k3 = new OvershootInterpolator(3.0f);
        t43 t43Var = t43.f;
    }

    public final long I1() {
        w34 w34Var = this.m3;
        return Math.max(400L, Math.min(45, w34Var.w2 - w34Var.v2) * 35) + Math.max(600L, Math.min(55, w34Var.w2 - w34Var.v2) * 40) + 150;
    }

    public final void J1(View view) {
        if (this.j3 != null) {
            int i = 0;
            while (i < this.j3.size()) {
                m24 m24Var = (m24) this.j3.valueAt(i);
                if (m24Var.d == view) {
                    this.j3.removeAt(i);
                    i--;
                    if (m24Var.d.getBackground() instanceof RippleDrawable) {
                        m24Var.d.getBackground().setState(new int[0]);
                    }
                    m24Var.d.setPressed(false);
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
        w34 w34Var = this.m3;
        if (w34Var.x2 > 0 && SystemClock.elapsedRealtime() - w34Var.x2 < I1() && w34Var.u2 != null && w34Var.v2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                View childAt = getChildAt(i);
                if (RecyclerView.U(childAt) == w34Var.v2 - 1) {
                    float interpolation = t43.g.getInterpolation(o3i.a(((float) (SystemClock.elapsedRealtime() - w34Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        w34Var.u2.draw(canvas2);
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
        w34 w34Var = this.m3;
        w34Var.p2.g();
        if (w34Var.x2 > 0 && SystemClock.elapsedRealtime() - w34Var.x2 < I1()) {
            z = true;
        } else {
            z = false;
        }
        if (z && w34Var.u2 != null && w34Var.v2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == w34Var.v2 - 1) {
                    float interpolation = t43.g.getInterpolation(o3i.a(((float) (SystemClock.elapsedRealtime() - w34Var.x2)) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        w34Var.u2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt2 = getChildAt(i2);
                if (childAt2 instanceof h34) {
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
                m24 m24Var = (m24) this.j3.get(pointerId);
                this.j3.remove(pointerId);
                if (H != null && m24Var != null) {
                    if (Math.sqrt(Math.pow(y - m24Var.b, 2.0d) + Math.pow(x - m24Var.a, 2.0d)) < pm.e * 3.0f && !z3) {
                        w34 w34Var = this.m3;
                        if (!w34Var.F1.isShowing() || SystemClock.elapsedRealtime() - m24Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = m24Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof h34) {
                                    w34Var.F((h34) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof q24) {
                                    w34Var.V.E(U, (q24) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (m24Var != null && (m24Var.d.getBackground() instanceof RippleDrawable)) {
                    m24Var.d.getBackground().setState(new int[0]);
                }
                if (m24Var != null) {
                    m24Var.d.setPressed(false);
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
        w34 w34Var = this.m3;
        if (!w34Var.f) {
            boolean h = zw2.e().h(motionEvent, this, w34Var.j2, this.r2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w34 w34Var = this.m3;
        if (w34Var.h0 && w34Var.g0) {
            this.i3 = true;
            w34Var.U.g1(0, 0);
            w34Var.g0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        w34Var.h(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        this.i3 = true;
        int size = View.MeasureSpec.getSize(i);
        w34 w34Var = this.m3;
        t14 t14Var = w34Var.U;
        int i3 = t14Var.J;
        if (pm.S1()) {
            f = 60.0f;
        } else {
            f = 45.0f;
        }
        t14Var.x1(Math.max(1, size / pm.M(f)));
        this.i3 = false;
        super.onMeasure(i, i2);
        if (i3 != t14Var.J) {
            w34Var.V.F(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        w34 w34Var = this.m3;
        int[] iArr = w34Var.H1;
        hz3 hz3Var = w34Var.F1;
        if (w34Var.V1 != null && hz3Var != null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    float f = w34Var.Y1;
                    if (f != -10000.0f) {
                        if (Math.abs(f - motionEvent.getX()) > pm.d1(true, 0.2f) || Math.abs(w34Var.Z1 - motionEvent.getY()) > pm.d1(false, 0.2f)) {
                            w34Var.Y1 = -10000.0f;
                            w34Var.Z1 = -10000.0f;
                        }
                    }
                    getLocationOnScreen(iArr);
                    float x = motionEvent.getX() + iArr[0];
                    hz3Var.c.getLocationOnScreen(iArr);
                    int M = (int) (x - (pm.M(3.0f) + iArr[0]));
                    boolean z = hz3Var.d;
                    gz3 gz3Var = hz3Var.c;
                    if (!z) {
                        int max = Math.max(0, Math.min(5, M / (pm.M(4.0f) + hz3Var.e)));
                        if (gz3Var.n[0] != max) {
                            pm.c4(gz3Var);
                            int[] iArr2 = gz3Var.n;
                            if (iArr2[0] != max) {
                                iArr2[0] = max;
                                gz3Var.invalidate();
                            }
                        }
                    }
                }
            } else {
                if (hz3Var != null && hz3Var.isShowing() && !hz3Var.d) {
                    hz3Var.dismiss();
                    int i = hz3Var.c.n[0];
                    if (i >= 1 && i <= 5) {
                        str = (String) wr2.a.get(i - 1);
                    } else {
                        str = null;
                    }
                    String str2 = (String) w34Var.V1.getTag();
                    if (!w34Var.V1.b) {
                        if (str != null) {
                            wx3.j.put(str2, str);
                            str2 = w34.a(str2, str);
                        } else {
                            wx3.j.remove(str2);
                        }
                        w34Var.V1.a(wx3.f(str2), w34Var.V1.b);
                        w34Var.F(w34Var.V1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        wx3.r();
                    } else {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        h34 h34Var = w34Var.V1;
                        if (str != null) {
                            w34Var.F(h34Var, w34.a(replace, str));
                        } else {
                            w34Var.F(h34Var, replace);
                        }
                    }
                }
                if (hz3Var == null || !hz3Var.d) {
                    w34Var.V1 = null;
                }
                w34Var.Y1 = -10000.0f;
                w34Var.Z1 = -10000.0f;
            }
            if (hz3Var == null || !hz3Var.d || hz3Var.isShowing()) {
                return true;
            }
        }
        w34Var.W1 = motionEvent.getX();
        w34Var.X1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            w34 w34Var = this.m3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                w34Var.K(true);
            }
            if (!canScrollVertically(1)) {
                w34Var.o(1, pm.M(36.0f));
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
