package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class vta extends FrameLayout {
    public int H;
    public final Paint I;
    public final Paint J;
    public final Paint K;
    public boolean L;
    public boolean M;
    public boolean N;
    public float O;
    public boolean P;
    public long Q;
    public Runnable R;
    public d8f S;
    public boolean T;
    public long U;
    public float V;
    public float W;
    public float a;
    public float a0;
    public tr8 b;
    public float b0;
    public final q19 c;
    public boolean c0;
    public s87 d;
    public final cp d0;
    public r7 e;
    public final RectF e0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final RectF f0;
    public final RectF g0;
    public in0 h;
    public final RectF h0;
    public final RectF i0;
    public final float[] j0;
    private final Path k0;
    private final Path l0;
    public final ArrayList m0;
    public s87 n;
    public float n0;
    public float o0;
    public float p0;
    public int q0;
    public final WeakHashMap r;
    public int r0;
    public boolean s;
    public final int[] s0;
    public final float[] t0;
    public final RectF u0;
    public boolean w;
    public boolean x;
    public int y;

    public vta(Context context) {
        super(context);
        this.a = 1.0f;
        this.c = new q19(this, (byte) 14);
        this.r = new WeakHashMap();
        this.I = new Paint(1);
        this.J = new Paint(1);
        Paint paint = new Paint();
        this.K = paint;
        this.d0 = new cp((int[]) null);
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new float[8];
        this.k0 = new Path();
        this.l0 = new Path();
        this.m0 = new ArrayList();
        this.s0 = new int[2];
        this.t0 = new float[2];
        this.u0 = new RectF();
        setWillNotDraw(false);
        setClipChildren(false);
        setVisibility(8);
        paint.setColor(-16777216);
    }

    private float getAnimatorDurationScale() {
        if (Build.VERSION.SDK_INT >= 33) {
            return ValueAnimator.getDurationScale();
        }
        try {
            return Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
            return 1.0f;
        }
    }

    private int getRawContentBottom() {
        int i;
        int i2 = (int) this.e0.bottom;
        if (this.d.d()) {
            i = nm.M(6.0f);
        } else {
            i = 0;
        }
        return this.d.getMenuExtraBelow() + i2 + i;
    }

    private int getRawContentTop() {
        int menuShiftY = this.d.getMenuShiftY() + ((int) this.e0.top);
        return Math.max(Math.min(menuShiftY, 0), menuShiftY - this.d.getMenuRise());
    }

    public static void i(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f5 >= 1.0f) {
            canvas.save();
        } else {
            canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
        }
    }

    public static float j(float f, float f2, float f3) {
        float l = Utilities.l((f3 - f) / (f2 - f));
        return emb.B(l, 2.0f, 3.0f, l * l);
    }

    public static double k(double d, double d2, double d3) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        double d4 = 6.283185307179586d / d3;
        double d5 = 1.0d - (d2 * d2);
        double sqrt = Math.sqrt(d5) * d4;
        double d6 = sqrt * d;
        return 1.0d - (((Math.sin(d6) * (d2 / Math.sqrt(d5))) + Math.cos(d6)) * Math.exp(((-d2) * d4) * d));
    }

    private void setAnimating(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        cp cpVar = this.d0;
        if (z) {
            cpVar.d();
        } else {
            cpVar.e();
        }
    }

    public final void a(boolean z) {
        if (!this.L) {
            if (!this.c0) {
                return;
            }
        } else {
            this.L = false;
            if (z && isAttachedToWindow() && isLaidOut()) {
                l();
                return;
            }
        }
        e();
    }

    public final void b(View view) {
        RectF rectF = this.u0;
        boolean c = wff.c(view, this, rectF);
        float[] fArr = this.t0;
        if (c) {
            fArr[0] = rectF.left;
            fArr[1] = rectF.top;
            return;
        }
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
    }

    public final void c(int i) {
        View rootView = getRootView();
        WeakHashMap weakHashMap = fef.a;
        g0g a = ydf.a(this);
        if (rootView != null && a != null) {
            d0g d0gVar = a.a;
            int[] iArr = this.s0;
            getLocationInWindow(iArr);
            int i2 = d0gVar.f(1).b;
            int i3 = d0gVar.f(10).d;
            this.q0 = nm.M(8.0f) + Math.max(0, i2 - iArr[1]);
            this.r0 = Math.min(i, (rootView.getHeight() - i3) - iArr[1]) - nm.M(16.0f);
            return;
        }
        this.q0 = nm.M(8.0f);
        this.r0 = (i - nm.M(16.0f)) - nm.n;
    }

    public final void d() {
        boolean z;
        s87 s87Var = this.d;
        if (s87Var == null) {
            return;
        }
        r7 r7Var = this.e;
        RectF rectF = this.e0;
        boolean c = s87Var.c(r7Var, rectF);
        this.M = c;
        if (c && this.d.l(this.e)) {
            z = true;
        } else {
            z = false;
        }
        this.N = z;
        b(this.d.getMenuHostView());
        float[] fArr = this.t0;
        rectF.offset(fArr[0], fArr[1]);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vta.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.L && keyEvent.getAction() == 1 && keyEvent.getRepeatCount() == 0 && (keyEvent.getKeyCode() == 82 || keyEvent.getKeyCode() == 4)) {
            a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vta.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e() {
        ArrayList arrayList;
        in0 in0Var = this.h;
        if (in0Var != null) {
            in0Var.a.setEmpty();
        }
        setAnimating(false);
        this.L = false;
        this.x = false;
        this.b0 = 0.0f;
        this.a0 = 0.0f;
        this.W = 0.0f;
        clearFocus();
        setVisibility(8);
        int i = 0;
        while (true) {
            arrayList = this.m0;
            if (i >= arrayList.size()) {
                break;
            }
            uta utaVar = (uta) arrayList.get(i);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = utaVar.a;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(utaVar.b);
            Drawable drawable = utaVar.c;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(drawable);
            if (drawable != null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(utaVar.d);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(utaVar.e, utaVar.f, utaVar.g, utaVar.h);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(0);
            i++;
        }
        arrayList.clear();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null && actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack() != null) {
            this.f.getSwipeBack().setForegroundOnGlass(false);
        }
        r7 r7Var = this.e;
        s87 s87Var = this.d;
        this.e = null;
        this.d = null;
        if (s87Var != null) {
            s87Var.b(null, null);
        }
        if (r7Var != null) {
            r7Var.getIconView().setAlpha(1.0f);
            o7 o7Var = r7Var.U;
            if (o7Var != null) {
                o7Var.m();
            }
        }
        if (this.T) {
            this.T = false;
            d8f d8fVar = this.S;
            if (d8fVar != null) {
                d8fVar.a(Boolean.FALSE);
            }
        }
        Runnable runnable = this.R;
        if (runnable != null) {
            this.R = null;
            runnable.run();
        }
    }

    public final boolean f(r7 r7Var) {
        if (this.e == r7Var) {
            if (this.L || this.c0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(s87 s87Var) {
        if (this.d == s87Var && this.e == null) {
            if (this.L || this.c0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public float getGlassAlpha() {
        if (this.h == null) {
            return 1.0f;
        }
        return this.O;
    }

    public r7 getItem() {
        return this.e;
    }

    public final void h(defpackage.s87 r11, defpackage.r7 r12, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vta.h(s87, r7, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    public final void l() {
        this.V = Math.max(this.W, this.a0);
        this.n0 = this.a0;
        this.p0 = 0.0f;
        this.U = 0L;
        setAnimating(true);
        invalidate();
    }

    public final float m(an0 an0Var, boolean z) {
        float f;
        an0 an0Var2;
        if (an0Var == this.c) {
            s87 s87Var = this.d;
            if (s87Var != null) {
                an0Var2 = s87Var.getMenuGlassColorProvider();
            } else {
                an0Var2 = null;
            }
            an0Var = an0Var2;
        }
        if (an0Var instanceof nn0) {
            nn0 nn0Var = (nn0) an0Var;
            if (z) {
                return nn0Var.f;
            }
            return nn0Var.h;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.6666667f;
        }
        return nm.O(f);
    }

    public final void n(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.m0;
            if (i2 < arrayList.size()) {
                if (((uta) arrayList.get(i2)).a == actionBarPopupWindow$ActionBarPopupWindowLayout) {
                    break;
                }
                i2++;
            } else {
                arrayList.add(new uta(actionBarPopupWindow$ActionBarPopupWindowLayout));
                break;
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(null);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(null);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(0, 0, 0, 0);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(i);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.L && !this.c0) {
            return;
        }
        e();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        float f;
        float M;
        float f2;
        if (this.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == this) {
            d();
            int measuredWidth = this.f.getMeasuredWidth();
            int measuredHeight = this.f.getMeasuredHeight();
            boolean z2 = this.s;
            RectF rectF = this.e0;
            if (z2) {
                if (!this.d.d()) {
                    f2 = rectF.centerX() - (measuredWidth / 2.0f);
                } else {
                    if (ki6.a0) {
                        f = rectF.right + nm.M(6.0f);
                        M = measuredWidth;
                    } else {
                        f = rectF.left;
                        M = nm.M(6.0f);
                    }
                    f2 = f - M;
                }
                int max = (int) Math.max(nm.M(8.0f), Math.min(ss6.A(8.0f, getWidth(), measuredWidth), f2));
                int rawContentBottom = getRawContentBottom();
                if (rawContentBottom - measuredHeight < this.q0) {
                    rawContentBottom = Math.min(Math.max(rawContentBottom, this.r0), this.q0 + measuredHeight);
                }
                this.f.layout(max, rawContentBottom - measuredHeight, measuredWidth + max, rawContentBottom);
            } else if (this.w) {
                if (!this.x) {
                    this.x = true;
                    int rawContentTop = getRawContentTop();
                    if (rawContentTop + measuredHeight > this.r0) {
                        rawContentTop = Math.max(Math.min(rawContentTop, this.q0), this.r0 - measuredHeight);
                    }
                    this.H = rawContentTop;
                    this.y = (int) Math.max(nm.M(8.0f), Math.min(ss6.A(8.0f, getWidth(), measuredWidth), rectF.centerX() - (measuredWidth / 2.0f)));
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
                int i5 = this.y;
                int i6 = this.H;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
            } else {
                int menuShiftX = this.d.getMenuShiftX() + ((int) rectF.right);
                int rawContentTop2 = getRawContentTop();
                if (rawContentTop2 + measuredHeight > this.r0) {
                    rawContentTop2 = Math.max(Math.min(rawContentTop2, this.q0), this.r0 - measuredHeight);
                }
                int max2 = Math.max(nm.M(8.0f), menuShiftX - measuredWidth);
                this.f.layout(max2, rawContentTop2, measuredWidth + max2, measuredHeight + rawContentTop2);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int min;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        if (this.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == this) {
            d();
            c(size2);
            boolean z = this.s;
            int i3 = this.r0;
            if (z) {
                min = Math.max(i3, getRawContentBottom()) - this.q0;
            } else {
                min = i3 - Math.min(getRawContentTop(), this.q0);
            }
            int menuMaxHeight = this.d.getMenuMaxHeight();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
            int g = vs8.g(16.0f, size, Integer.MIN_VALUE);
            int M = nm.M(48.0f);
            if (menuMaxHeight > 0) {
                min = Math.min(menuMaxHeight, min);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(g, View.MeasureSpec.makeMeasureSpec(Math.max(M, min), Integer.MIN_VALUE));
        }
    }

    public void setOnClosed(Runnable runnable) {
        this.R = runnable;
    }

    public void setOnShownChanged(d8f d8fVar) {
        this.S = d8fVar;
    }
}
