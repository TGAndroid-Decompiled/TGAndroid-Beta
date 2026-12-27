package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
public abstract class u41 extends FrameLayout implements hrd {
    public static final kt4 IN_OUT_OFFSET_Y = new o41((byte) 0);
    public static final Property<u41, Float> IN_OUT_OFFSET_Y2 = new po("offsetY", (byte) 5);
    Drawable background;
    private Drawable backgroundBeforeGlass;
    private int backgroundColor;
    private vn0 blurVisibilityDrawable;
    protected q51 bulletin;
    private final List<p41> callbacks;
    private LinearGradient clipGradient;
    private Matrix clipMatrix;
    private Paint clipPaint;
    m41 delegate;
    private Drawable glassBackground;
    private boolean hasCustomBackground;
    public float inOutOffset;
    public View.OnClickListener onClickListener;
    private Runnable onGlassBackgroundRemoved;
    private boolean pillStyle;
    private final krd resourcesProvider;
    private Drawable themeBackground;
    public boolean top;
    public boolean transitionRunningEnter;
    public boolean transitionRunningExit;
    private int wideScreenGravity;
    private int wideScreenWidth;

    public u41(Context context, krd krdVar) {
        super(context);
        this.callbacks = new ArrayList();
        this.wideScreenWidth = -2;
        this.wideScreenGravity = 1;
        this.resourcesProvider = krdVar;
        setMinimumHeight(an.M(48.0f));
        setBackground(getThemedColor(ord.oj));
        this.themeBackground = this.background;
        f();
        setPadding(an.M(16.0f), an.M(8.0f), an.M(16.0f), an.M(8.0f));
        setWillNotDraw(false);
        m6h.b(this, 0.02f, 1.5f);
    }

    public static boolean d() {
        if (!an.S1()) {
            Point point = an.q;
            if (point.x < point.y) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void setInOutOffset(float f) {
        this.inOutOffset = f;
        updatePosition();
        q51 q51Var = this.bulletin;
        if (q51Var != null && q51Var.k) {
            invalidate();
        }
    }

    public void addCallback(p41 p41Var) {
        this.callbacks.add(p41Var);
    }

    public final boolean c(boolean z) {
        if (d() && this.wideScreenWidth != -1) {
            int i = this.wideScreenGravity;
            if (i != 1) {
                if (z) {
                    if (i != 5) {
                        return false;
                    }
                } else if (i == 5) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean canHaveGlassBackground() {
        if (!this.hasCustomBackground && this.glassBackground == null && this.backgroundColor == getThemedColor(ord.oj)) {
            return true;
        }
        return false;
    }

    public t41 createTransition() {
        return new zn2((byte) 15);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        q51 q51Var = this.bulletin;
        if (q51Var != null && q51Var.k) {
            vn0 vn0Var = this.blurVisibilityDrawable;
            if (vn0Var == null) {
                vn0Var = new vn0(new tg0(this, (byte) 21));
                this.blurVisibilityDrawable = vn0Var;
            }
            vn0 vn0Var2 = vn0Var;
            if (vn0Var.c == null) {
                vn0Var2.b(getMeasuredWidth(), getMeasuredHeight(), 6.0f, an.M(10.0f));
            }
            this.blurVisibilityDrawable.i = x0h.b((int) de9.u(this.inOutOffset, getMeasuredHeight(), 1.0f, 255.0f), 0, 255);
            this.blurVisibilityDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.blurVisibilityDrawable.draw(canvas);
            return;
        }
        dispatchDrawImpl(canvas, false, 255);
    }

    public void dispatchDrawImpl(Canvas canvas, boolean z, int i) {
        m41 m41Var;
        boolean z2;
        boolean z3;
        float M;
        Canvas canvas2 = canvas;
        if (this.bulletin != null && i != 0) {
            this.background.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredBackgroundHeight() - getPaddingBottom());
            if (isTransitionRunning() && (m41Var = this.delegate) != null) {
                float h = m41Var.h(this.bulletin.a) - getY();
                float measuredHeight = (((View) getParent()).getMeasuredHeight() - getBottomOffset()) - getY();
                if (!z && this.delegate.f(this.bulletin.a)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                canvas2.save();
                if (!z) {
                    canvas2.clipRect(0.0f, h, getMeasuredWidth(), measuredHeight);
                }
                if (!z2 && i == 255) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), i, 31);
                }
                this.background.draw(canvas2);
                super.dispatchDraw(canvas);
                if (z2) {
                    if (this.clipPaint == null) {
                        Paint paint = new Paint(1);
                        this.clipPaint = paint;
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                        this.clipGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(8.0f), this.top ? new int[]{-16777216, 0} : new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        Matrix matrix = new Matrix();
                        this.clipMatrix = matrix;
                        this.clipGradient.setLocalMatrix(matrix);
                        this.clipPaint.setShader(this.clipGradient);
                    }
                    canvas2.save();
                    this.clipMatrix.reset();
                    Matrix matrix2 = this.clipMatrix;
                    if (this.top) {
                        M = h;
                    } else {
                        M = measuredHeight - an.M(8.0f);
                    }
                    matrix2.postTranslate(0.0f, M);
                    this.clipGradient.setLocalMatrix(this.clipMatrix);
                    if (this.top) {
                        canvas2.drawRect(0.0f, h, getWidth(), h + an.M(8.0f), this.clipPaint);
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                        canvas2.drawRect(0.0f, measuredHeight - an.M(8.0f), getWidth(), measuredHeight, this.clipPaint);
                    }
                    canvas2.restore();
                }
                if (z3) {
                    canvas2.restore();
                }
                canvas2.restore();
                invalidate();
                return;
            }
            this.background.draw(canvas2);
            super.dispatchDraw(canvas);
        }
    }

    public void dispatchDrawImplBlur(Canvas canvas, int i) {
        dispatchDrawImpl(canvas, true, i);
    }

    public final void e(int i, int i2) {
        boolean z;
        boolean z2 = true;
        if (this.wideScreenWidth != i) {
            this.wideScreenWidth = i;
            z = true;
        } else {
            z = false;
        }
        if (this.wideScreenGravity != i2) {
            this.wideScreenGravity = i2;
        } else {
            z2 = z;
        }
        if (d() && z2) {
            f();
        }
    }

    public final void f() {
        int i;
        int i2 = 80;
        if (this.pillStyle) {
            if (this.top) {
                i2 = 48;
            }
            setLayoutParams(tzg.e(-2, -2, i2 | 1));
            return;
        }
        boolean d = d();
        if (d) {
            i = this.wideScreenWidth;
        } else {
            i = -1;
        }
        boolean z = this.top;
        if (d) {
            if (z) {
                i2 = 48;
            }
            i2 |= this.wideScreenGravity;
        } else if (z) {
            i2 = 48;
        }
        setLayoutParams(tzg.e(i, -2, i2));
    }

    public CharSequence getAccessibilityText() {
        return null;
    }

    public float getBottomOffset() {
        int i;
        int e;
        m41 m41Var;
        q51 q51Var;
        z8b z8bVar;
        if (this.bulletin != null && (((m41Var = this.delegate) == null || m41Var.d()) && (z8bVar = (q51Var = this.bulletin).d) != null && z8bVar.f)) {
            e = q51Var.p;
        } else {
            m41 m41Var2 = this.delegate;
            if (m41Var2 != null) {
                q51 q51Var2 = this.bulletin;
                if (q51Var2 != null) {
                    i = q51Var2.a;
                } else {
                    i = 0;
                }
                e = m41Var2.e(i);
            } else {
                return 0.0f;
            }
        }
        return e;
    }

    public q51 getBulletin() {
        return this.bulletin;
    }

    public int getMeasuredBackgroundHeight() {
        return getMeasuredHeight();
    }

    public int getThemedColor(int i) {
        return ord.u0(i, this.resourcesProvider);
    }

    public float getTopOffset() {
        int i;
        m41 m41Var = this.delegate;
        if (m41Var != null) {
            q51 q51Var = this.bulletin;
            if (q51Var != null) {
                i = q51Var.a;
            } else {
                i = 0;
            }
            return m41Var.h(i);
        }
        return 0.0f;
    }

    public boolean isAttachedToBulletin() {
        if (this.bulletin != null) {
            return true;
        }
        return false;
    }

    public boolean isTransitionRunning() {
        if (!this.transitionRunningEnter && !this.transitionRunningExit) {
            return false;
        }
        return true;
    }

    public void onAttach(q51 q51Var) {
        this.bulletin = q51Var;
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).d(q51Var);
        }
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f();
    }

    public void onDetach() {
        this.bulletin = null;
        if (this.glassBackground != null) {
            this.background = this.backgroundBeforeGlass;
            this.backgroundBeforeGlass = null;
            this.glassBackground = null;
            Runnable runnable = this.onGlassBackgroundRemoved;
            this.onGlassBackgroundRemoved = null;
            if (runnable != null) {
                runnable.run();
            }
        }
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).c();
        }
        vn0 vn0Var = this.blurVisibilityDrawable;
        if (vn0Var != null) {
            vn0Var.a();
        }
    }

    public void onEnterTransitionEnd() {
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).getClass();
        }
    }

    public void onEnterTransitionStart() {
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).getClass();
        }
    }

    public void onExitTransitionEnd() {
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).getClass();
        }
    }

    public void onExitTransitionStart() {
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).getClass();
        }
    }

    public void onHide() {
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).b();
        }
    }

    public void onShow() {
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).a();
        }
    }

    public void removeCallback(p41 p41Var) {
        this.callbacks.remove(p41Var);
    }

    public void setBackground(int i, int i2) {
        if (!this.hasCustomBackground) {
            this.background = ord.Z(an.M(i2), i);
            this.backgroundColor = i;
        }
    }

    public void setCustomBackground(Drawable drawable) {
        this.background = drawable;
        this.hasCustomBackground = true;
    }

    public void setGlassBackground(Drawable drawable, Runnable runnable) {
        this.backgroundBeforeGlass = this.background;
        this.background = drawable;
        this.glassBackground = drawable;
        this.onGlassBackgroundRemoved = runnable;
        invalidate();
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setTop(boolean z) {
        if (this.top != z) {
            this.top = z;
            f();
        }
    }

    public void updateColors() {
        try {
            Drawable drawable = this.background;
            if (drawable != null && drawable == this.themeBackground && (drawable instanceof ShapeDrawable)) {
                ((ShapeDrawable) drawable).getPaint().setColor(getThemedColor(ord.oj));
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public void updatePosition() {
        int i;
        int i2;
        m41 m41Var = this.delegate;
        float f = 0.0f;
        if (m41Var != null) {
            if (this.top) {
                q51 q51Var = this.bulletin;
                if (q51Var != null) {
                    i2 = q51Var.a;
                } else {
                    i2 = 0;
                }
                f = 0.0f - m41Var.h(i2);
            } else {
                f = 0.0f + getBottomOffset();
            }
        }
        float f2 = -f;
        float f3 = this.inOutOffset;
        if (this.top) {
            i = -1;
        } else {
            i = 1;
        }
        setTranslationY((f3 * i) + f2);
    }

    @Override
    public boolean verifyDrawable(Drawable drawable) {
        if (this.background != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void setBackground(int i) {
        setBackground(i, 16);
    }

    public void addColorKeys(HashSet hashSet) {
    }
}
