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
public final class e5b extends FrameLayout {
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
    public kyc S;
    public boolean T;
    public long U;
    public float V;
    public float W;
    public float a;
    public float a0;
    public h09 b;
    public float b0;
    public final zp8 c;
    public boolean c0;
    public zf7 d;
    public final rp d0;
    public t7 e;
    public final RectF e0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final RectF f0;
    public final RectF g0;
    public io0 h;
    public final RectF h0;
    public final RectF i0;
    public final float[] j0;
    private final Path k0;
    public final ArrayList l0;
    public float m0;
    public zf7 n;
    public float n0;
    public float o0;
    public int p0;
    public int q0;
    public final WeakHashMap r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public final RectF t0;
    public boolean w;
    public boolean x;
    public int y;

    public e5b(Context context) {
        super(context);
        this.a = 1.0f;
        this.c = new zp8(this, (byte) 20);
        this.r = new WeakHashMap();
        this.I = new Paint(1);
        this.J = new Paint(1);
        Paint paint = new Paint();
        this.K = paint;
        this.d0 = new rp((int[]) null);
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new float[8];
        this.k0 = new Path();
        this.l0 = new ArrayList();
        this.r0 = new int[2];
        this.s0 = new float[2];
        this.t0 = new RectF();
        setWillNotDraw(false);
        setClipChildren(false);
        setVisibility(8);
        paint.setColor(-16777216);
    }

    public static void g(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f5 >= 1.0f) {
            canvas.save();
        } else {
            canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
        }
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
            i = cn.M(6.0f);
        } else {
            i = 0;
        }
        return this.d.getMenuExtraBelow() + i2 + i;
    }

    private int getRawContentTop() {
        int menuShiftY = this.d.getMenuShiftY() + ((int) this.e0.top);
        return Math.max(Math.min(menuShiftY, 0), menuShiftY - this.d.getMenuRise());
    }

    public static float h(float f, float f2, float f3) {
        float l = Utilities.l((f3 - f) / (f2 - f));
        return xyb.B(l, 2.0f, 3.0f, l * l);
    }

    public static double i(double d, double d2, double d3) {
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
        rp rpVar = this.d0;
        if (z) {
            rpVar.d();
        } else {
            rpVar.e();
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
                j();
                return;
            }
        }
        c();
    }

    public final void b() {
        boolean z;
        zf7 zf7Var = this.d;
        if (zf7Var == null) {
            return;
        }
        t7 t7Var = this.e;
        RectF rectF = this.e0;
        boolean c = zf7Var.c(t7Var, rectF);
        this.M = c;
        if (c && this.d.k(this.e)) {
            z = true;
        } else {
            z = false;
        }
        this.N = z;
        View menuHostView = this.d.getMenuHostView();
        RectF rectF2 = this.t0;
        boolean c2 = c6d.c(menuHostView, this, rectF2);
        float[] fArr = this.s0;
        if (c2) {
            fArr[0] = rectF2.left;
            fArr[1] = rectF2.top;
        } else {
            fArr[1] = 0.0f;
            fArr[0] = 0.0f;
        }
        rectF.offset(fArr[0], fArr[1]);
    }

    public final void c() {
        ArrayList arrayList;
        io0 io0Var = this.h;
        if (io0Var != null) {
            io0Var.a.setEmpty();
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
            arrayList = this.l0;
            if (i >= arrayList.size()) {
                break;
            }
            d5b d5bVar = (d5b) arrayList.get(i);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = d5bVar.a;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(d5bVar.b);
            Drawable drawable = d5bVar.c;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundDrawable(drawable);
            if (drawable != null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(d5bVar.d);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(d5bVar.e, d5bVar.f, d5bVar.g, d5bVar.h);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(0);
            i++;
        }
        arrayList.clear();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null && actionBarPopupWindow$ActionBarPopupWindowLayout2.getSwipeBack() != null) {
            this.f.getSwipeBack().setForegroundOnGlass(false);
        }
        t7 t7Var = this.e;
        zf7 zf7Var = this.d;
        this.e = null;
        this.d = null;
        if (zf7Var != null) {
            zf7Var.b(null, null);
        }
        if (t7Var != null) {
            t7Var.getIconView().setAlpha(1.0f);
            q7 q7Var = t7Var.U;
            if (q7Var != null) {
                q7Var.q();
            }
        }
        if (this.T) {
            this.T = false;
            kyc kycVar = this.S;
            if (kycVar != null) {
                kycVar.a(Boolean.FALSE);
            }
        }
        Runnable runnable = this.R;
        if (runnable != null) {
            this.R = null;
            runnable.run();
        }
    }

    public final boolean d(t7 t7Var) {
        if (this.e == t7Var) {
            if (this.L || this.c0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e5b.dispatchDraw(android.graphics.Canvas):void");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e5b.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean e(zf7 zf7Var) {
        if (this.d == zf7Var && this.e == null) {
            if (this.L || this.c0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(defpackage.zf7 r11, defpackage.t7 r12, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e5b.f(zf7, t7, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    public float getGlassAlpha() {
        if (this.h == null) {
            return 1.0f;
        }
        return this.O;
    }

    public t7 getItem() {
        return this.e;
    }

    public final void j() {
        this.V = Math.max(this.W, this.a0);
        this.m0 = this.a0;
        this.o0 = 0.0f;
        this.U = 0L;
        setAnimating(true);
        invalidate();
    }

    public final float k(ao0 ao0Var, boolean z) {
        float f;
        ao0 ao0Var2;
        if (ao0Var == this.c) {
            zf7 zf7Var = this.d;
            if (zf7Var != null) {
                ao0Var2 = zf7Var.getMenuGlassColorProvider();
            } else {
                ao0Var2 = null;
            }
            ao0Var = ao0Var2;
        }
        if (ao0Var instanceof no0) {
            no0 no0Var = (no0) ao0Var;
            if (z) {
                return no0Var.f;
            }
            return no0Var.h;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.6666667f;
        }
        return cn.O(f);
    }

    public final void l(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.l0;
            if (i2 < arrayList.size()) {
                if (((d5b) arrayList.get(i2)).a == actionBarPopupWindow$ActionBarPopupWindowLayout) {
                    break;
                }
                i2++;
            } else {
                arrayList.add(new d5b(actionBarPopupWindow$ActionBarPopupWindowLayout));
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
        c();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        float f;
        float M;
        float f2;
        if (this.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == this) {
            b();
            int measuredWidth = this.f.getMeasuredWidth();
            int measuredHeight = this.f.getMeasuredHeight();
            boolean z2 = this.s;
            RectF rectF = this.e0;
            if (z2) {
                if (!this.d.d()) {
                    f2 = rectF.centerX() - (measuredWidth / 2.0f);
                } else {
                    if (xo6.a0) {
                        f = rectF.right + cn.M(6.0f);
                        M = measuredWidth;
                    } else {
                        f = rectF.left;
                        M = cn.M(6.0f);
                    }
                    f2 = f - M;
                }
                int max = (int) Math.max(cn.M(8.0f), Math.min(yz6.y(8.0f, getWidth(), measuredWidth), f2));
                int rawContentBottom = getRawContentBottom();
                if (rawContentBottom - measuredHeight < this.p0) {
                    rawContentBottom = Math.min(Math.max(rawContentBottom, this.q0), this.p0 + measuredHeight);
                }
                this.f.layout(max, rawContentBottom - measuredHeight, measuredWidth + max, rawContentBottom);
            } else if (this.w) {
                if (!this.x) {
                    this.x = true;
                    int rawContentTop = getRawContentTop();
                    if (rawContentTop + measuredHeight > this.q0) {
                        rawContentTop = Math.max(Math.min(rawContentTop, this.p0), this.q0 - measuredHeight);
                    }
                    this.H = rawContentTop;
                    this.y = (int) Math.max(cn.M(8.0f), Math.min(yz6.y(8.0f, getWidth(), measuredWidth), rectF.centerX() - (measuredWidth / 2.0f)));
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
                int i5 = this.y;
                int i6 = this.H;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
            } else {
                int menuShiftX = this.d.getMenuShiftX() + ((int) rectF.right);
                int rawContentTop2 = getRawContentTop();
                if (rawContentTop2 + measuredHeight > this.q0) {
                    rawContentTop2 = Math.max(Math.min(rawContentTop2, this.p0), this.q0 - measuredHeight);
                }
                int max2 = Math.max(cn.M(8.0f), menuShiftX - measuredWidth);
                this.f.layout(max2, rawContentTop2, measuredWidth + max2, measuredHeight + rawContentTop2);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int M;
        int min;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        if (this.d != null && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.f) != null && actionBarPopupWindow$ActionBarPopupWindowLayout.getParent() == this) {
            b();
            View rootView = getRootView();
            WeakHashMap weakHashMap = m4d.a;
            rqd a = f4d.a(this);
            if (rootView != null && a != null) {
                oqd oqdVar = a.a;
                int[] iArr = this.r0;
                getLocationInWindow(iArr);
                int i3 = oqdVar.f(1).b;
                int i4 = oqdVar.f(10).d;
                this.p0 = cn.M(8.0f) + Math.max(0, i3 - iArr[1]);
                M = Math.min(size2, (rootView.getHeight() - i4) - iArr[1]) - cn.M(16.0f);
                this.q0 = M;
            } else {
                this.p0 = cn.M(8.0f);
                M = (size2 - cn.M(16.0f)) - cn.n;
                this.q0 = M;
            }
            if (this.s) {
                M = Math.max(M, getRawContentBottom());
                min = this.p0;
            } else {
                min = Math.min(getRawContentTop(), this.p0);
            }
            int i5 = M - min;
            int menuMaxHeight = this.d.getMenuMaxHeight();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.f;
            int g = j19.g(16.0f, size, Integer.MIN_VALUE);
            int M2 = cn.M(48.0f);
            if (menuMaxHeight > 0) {
                i5 = Math.min(menuMaxHeight, i5);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(g, View.MeasureSpec.makeMeasureSpec(Math.max(M2, i5), Integer.MIN_VALUE));
        }
    }

    public void setOnClosed(Runnable runnable) {
        this.R = runnable;
    }

    public void setOnShownChanged(kyc kycVar) {
        this.S = kycVar;
    }
}
