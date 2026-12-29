package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pt9 extends View implements xje {
    public boolean H;
    public um9 I;
    public final int a;
    public ule b;
    public dc7 c;
    public qoc d;
    public xu9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public yje w;
    public int x;
    public int y;

    public pt9(int i, ule uleVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.H = true;
        this.a = i;
        this.b = uleVar;
        ex7.i(this);
    }

    @Override
    public final void h(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new dv9((ike) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xu9 xu9Var = this.e;
        if (xu9Var != null) {
            xu9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xu9 xu9Var = this.e;
        if (xu9Var != null) {
            xu9Var.f(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int i;
        boolean z2;
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            if (this.e.t() > (getHeight() - this.h) - this.r) {
                z = true;
            } else {
                z = false;
            }
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            }
            canvas.translate(this.f, this.h);
            xu9 xu9Var = this.e;
            xu9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            TextPaint textPaint = xu9Var.w;
            if (xu9Var.D()) {
                i = yle.Sc;
            } else {
                i = yle.Rc;
            }
            textPaint.linkColor = yle.u0(i, xu9Var.D);
            if (height > 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            xu9Var.h(canvas, null, z2, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(0.0f, getHeight() - nm.M(24.0f), getWidth(), getHeight());
                this.e.z.l(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            yje yjeVar = this.w;
            if (yjeVar != null && yjeVar.w()) {
                int i2 = this.f;
                int i3 = this.h;
                for (int i4 = 0; i4 < this.e.n.size(); i4++) {
                    ike ikeVar = (ike) this.e.n.get(i4);
                    canvas.save();
                    canvas.translate(ikeVar.getX() + i2, ikeVar.getY() + i3);
                    this.w.Y(canvas, this, i4);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qoc qocVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = (size - this.f) - this.n;
        int i4 = 0;
        if (i3 > 0 && (qocVar = this.d) != null) {
            xu9 xu9Var = this.e;
            if (xu9Var == null || xu9Var.K(qocVar, i3)) {
                xu9 xu9Var2 = this.e;
                if (xu9Var2 != null) {
                    xu9Var2.f(this);
                }
                xu9 xu9Var3 = new xu9(this.c, i3, (xu9) null);
                this.e = xu9Var3;
                xu9Var3.O = this.s;
                xu9Var3.D = this.b;
                xu9Var3.v = true;
                xu9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        } else {
            this.e = null;
        }
        xu9 xu9Var4 = this.e;
        if (xu9Var4 != null) {
            i4 = xu9Var4.t();
        }
        int i5 = i4 + this.h + this.r;
        int i6 = this.y;
        if (i6 > 0 && i5 > i6) {
            i5 = i6;
        }
        int i7 = this.x;
        if (i7 > 0 && i5 < i7) {
            i5 = i7;
        }
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                i5 = View.MeasureSpec.getSize(i2);
            }
        } else {
            i5 = Math.min(i5, View.MeasureSpec.getSize(i2));
        }
        setMeasuredDimension(size, i5);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        if (!this.H) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.w != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if ((action == 1 || action == 2 || action == 3) && (runnable = this.I) != null) {
                    removeCallbacks(runnable);
                }
            } else {
                this.w.j0(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                um9 um9Var = this.I;
                if (um9Var == null) {
                    um9Var = new um9(this, (byte) 7);
                    this.I = um9Var;
                }
                removeCallbacks(um9Var);
                postDelayed(this.I, ViewConfiguration.getLongPressTimeout());
            }
        }
        if (this.e != null) {
            motionEvent.offsetLocation(-this.f, -this.h);
            boolean L = this.e.L(motionEvent);
            motionEvent.offsetLocation(this.f, this.h);
            if (L) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void set(qoc qocVar) {
        if (this.d == qocVar) {
            return;
        }
        this.d = qocVar;
        dc7 dc7Var = this.c;
        if (dc7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            dc7 dc7Var2 = new dc7(this.a, tL_message, false, false);
            this.c = dc7Var2;
            dc7Var = dc7Var2;
        }
        dc7Var.k.rich_message = qocVar;
        xu9 xu9Var = this.e;
        if (xu9Var != null) {
            xu9Var.f(this);
        }
        this.e = null;
        requestLayout();
        invalidate();
    }

    public void setAllowActions(boolean z) {
        this.H = z;
    }

    public void setMaxHeight(int i) {
        this.y = i;
    }

    public void setMinHeight(int i) {
        this.x = i;
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        if (this.f == i && this.h == i2 && this.n == i3 && this.r == i4) {
            return;
        }
        this.f = i;
        this.h = i2;
        this.n = i3;
        this.r = i4;
        requestLayout();
        invalidate();
    }

    public void setResourcesProvider(ule uleVar) {
        this.b = uleVar;
        xu9 xu9Var = this.e;
        if (xu9Var != null) {
            xu9Var.D = uleVar;
        }
    }

    public void setTextSelectionHelper(yje yjeVar) {
        this.w = yjeVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        xu9 xu9Var = this.e;
        if (xu9Var != null) {
            xu9Var.O = z;
        }
        invalidate();
    }
}
