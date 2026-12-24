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
public abstract class a51 extends FrameLayout implements e8c {
    public static final rt4 IN_OUT_OFFSET_Y = new u41((byte) 0);
    public static final Property<a51, Float> IN_OUT_OFFSET_Y2 = new ro("offsetY", (byte) 5);
    Drawable background;
    private Drawable backgroundBeforeGlass;
    private int backgroundColor;
    private zn0 blurVisibilityDrawable;
    protected w51 bulletin;
    private final List<v41> callbacks;
    private LinearGradient clipGradient;
    private Matrix clipMatrix;
    private Paint clipPaint;
    s41 delegate;
    private Drawable glassBackground;
    private boolean hasCustomBackground;
    public float inOutOffset;
    public View.OnClickListener onClickListener;
    private Runnable onGlassBackgroundRemoved;
    private boolean pillStyle;
    private final h8c resourcesProvider;
    private Drawable themeBackground;
    public boolean top;
    public boolean transitionRunningEnter;
    public boolean transitionRunningExit;
    private int wideScreenGravity;
    private int wideScreenWidth;

    public a51(Context context, h8c h8cVar) {
        super(context);
        this.callbacks = new ArrayList();
        this.wideScreenWidth = -2;
        this.wideScreenGravity = 1;
        this.resourcesProvider = h8cVar;
        setMinimumHeight(cn.M(48.0f));
        setBackground(getThemedColor(l8c.oj));
        this.themeBackground = this.background;
        f();
        setPadding(cn.M(16.0f), cn.M(8.0f), cn.M(16.0f), cn.M(8.0f));
        setWillNotDraw(false);
        anf.b(this, 0.02f, 1.5f);
    }

    public static boolean d() {
        if (!cn.S1()) {
            Point point = cn.q;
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
        w51 w51Var = this.bulletin;
        if (w51Var != null && w51Var.k) {
            invalidate();
        }
    }

    public void addCallback(v41 v41Var) {
        this.callbacks.add(v41Var);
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
        if (!this.hasCustomBackground && this.glassBackground == null && this.backgroundColor == getThemedColor(l8c.oj)) {
            return true;
        }
        return false;
    }

    public z41 createTransition() {
        return new ho2((byte) 15);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        w51 w51Var = this.bulletin;
        if (w51Var != null && w51Var.k) {
            zn0 zn0Var = this.blurVisibilityDrawable;
            if (zn0Var == null) {
                zn0Var = new zn0(new wg0(this, (byte) 21));
                this.blurVisibilityDrawable = zn0Var;
            }
            zn0 zn0Var2 = zn0Var;
            if (zn0Var.c == null) {
                zn0Var2.b(getMeasuredWidth(), getMeasuredHeight(), 6.0f, cn.M(10.0f));
            }
            this.blurVisibilityDrawable.i = qhf.b((int) dg9.v(this.inOutOffset, getMeasuredHeight(), 1.0f, 255.0f), 0, 255);
            this.blurVisibilityDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.blurVisibilityDrawable.draw(canvas);
            return;
        }
        dispatchDrawImpl(canvas, false, 255);
    }

    public void dispatchDrawImpl(Canvas canvas, boolean z, int i) {
        s41 s41Var;
        boolean z2;
        boolean z3;
        float M;
        Canvas canvas2 = canvas;
        if (this.bulletin != null && i != 0) {
            this.background.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredBackgroundHeight() - getPaddingBottom());
            if (isTransitionRunning() && (s41Var = this.delegate) != null) {
                float h = s41Var.h(this.bulletin.a) - getY();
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
                        this.clipGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(8.0f), this.top ? new int[]{-16777216, 0} : new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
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
                        M = measuredHeight - cn.M(8.0f);
                    }
                    matrix2.postTranslate(0.0f, M);
                    this.clipGradient.setLocalMatrix(this.clipMatrix);
                    if (this.top) {
                        canvas2.drawRect(0.0f, h, getWidth(), h + cn.M(8.0f), this.clipPaint);
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                        canvas2.drawRect(0.0f, measuredHeight - cn.M(8.0f), getWidth(), measuredHeight, this.clipPaint);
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
            setLayoutParams(mgf.e(-2, -2, i2 | 1));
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
        setLayoutParams(mgf.e(i, -2, i2));
    }

    public CharSequence getAccessibilityText() {
        return null;
    }

    public float getBottomOffset() {
        int i;
        int e;
        s41 s41Var;
        w51 w51Var;
        g9b g9bVar;
        if (this.bulletin != null && (((s41Var = this.delegate) == null || s41Var.d()) && (g9bVar = (w51Var = this.bulletin).d) != null && g9bVar.f)) {
            e = w51Var.p;
        } else {
            s41 s41Var2 = this.delegate;
            if (s41Var2 != null) {
                w51 w51Var2 = this.bulletin;
                if (w51Var2 != null) {
                    i = w51Var2.a;
                } else {
                    i = 0;
                }
                e = s41Var2.e(i);
            } else {
                return 0.0f;
            }
        }
        return e;
    }

    public w51 getBulletin() {
        return this.bulletin;
    }

    public int getMeasuredBackgroundHeight() {
        return getMeasuredHeight();
    }

    public int getThemedColor(int i) {
        return l8c.u0(i, this.resourcesProvider);
    }

    public float getTopOffset() {
        int i;
        s41 s41Var = this.delegate;
        if (s41Var != null) {
            w51 w51Var = this.bulletin;
            if (w51Var != null) {
                i = w51Var.a;
            } else {
                i = 0;
            }
            return s41Var.h(i);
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

    public void onAttach(w51 w51Var) {
        this.bulletin = w51Var;
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).d(w51Var);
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
        zn0 zn0Var = this.blurVisibilityDrawable;
        if (zn0Var != null) {
            zn0Var.a();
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

    public void removeCallback(v41 v41Var) {
        this.callbacks.remove(v41Var);
    }

    public void setBackground(int i, int i2) {
        if (!this.hasCustomBackground) {
            this.background = l8c.Z(cn.M(i2), i);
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

    @Override
    public void updateColors() {
        try {
            Drawable drawable = this.background;
            if (drawable != null && drawable == this.themeBackground && (drawable instanceof ShapeDrawable)) {
                ((ShapeDrawable) drawable).getPaint().setColor(getThemedColor(l8c.oj));
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public void updatePosition() {
        int i;
        int i2;
        s41 s41Var = this.delegate;
        float f = 0.0f;
        if (s41Var != null) {
            if (this.top) {
                w51 w51Var = this.bulletin;
                if (w51Var != null) {
                    i2 = w51Var.a;
                } else {
                    i2 = 0;
                }
                f = 0.0f - s41Var.h(i2);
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

    @Override
    public void addColorKeys(HashSet hashSet) {
    }
}
