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
import org.telegram.tgnet.tl.TL_iv;
public final class jp9 extends View implements yrb {
    public boolean E;
    public n99 F;
    public final int a;
    public stb b;
    public u87 c;
    public TL_iv.RichMessage d;
    public rq9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public zrb w;
    public int x;
    public int y;

    public jp9(int i, stb stbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = stbVar;
        es7.i(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new wq9((jsb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rq9 rq9Var = this.e;
        if (rq9Var != null) {
            rq9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rq9 rq9Var = this.e;
        if (rq9Var != null) {
            rq9Var.f(this);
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
            rq9 rq9Var = this.e;
            rq9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            TextPaint textPaint = rq9Var.w;
            if (rq9Var.D()) {
                i = wtb.Yc;
            } else {
                i = wtb.Xc;
            }
            textPaint.linkColor = wtb.v0(i, rq9Var.D);
            if (height > 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            rq9Var.h(canvas, null, z2, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = pl.P;
                rectF.set(0.0f, getHeight() - pl.M(24.0f), getWidth(), getHeight());
                this.e.z.r(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            zrb zrbVar = this.w;
            if (zrbVar != null && zrbVar.w()) {
                int i2 = this.f;
                int i3 = this.h;
                for (int i4 = 0; i4 < this.e.n.size(); i4++) {
                    jsb jsbVar = (jsb) this.e.n.get(i4);
                    canvas.save();
                    canvas.translate(jsbVar.getX() + i2, jsbVar.getY() + i3);
                    this.w.Y(canvas, this, i4);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TL_iv.RichMessage richMessage;
        int size = View.MeasureSpec.getSize(i);
        int i3 = (size - this.f) - this.n;
        int i4 = 0;
        if (i3 > 0 && (richMessage = this.d) != null) {
            rq9 rq9Var = this.e;
            if (rq9Var == null || rq9Var.K(richMessage, i3)) {
                rq9 rq9Var2 = this.e;
                if (rq9Var2 != null) {
                    rq9Var2.f(this);
                }
                rq9 rq9Var3 = new rq9(this.c, i3, (rq9) null);
                this.e = rq9Var3;
                rq9Var3.O = this.s;
                rq9Var3.D = this.b;
                rq9Var3.v = true;
                rq9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        } else {
            this.e = null;
        }
        rq9 rq9Var4 = this.e;
        if (rq9Var4 != null) {
            i4 = rq9Var4.t();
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
        if (!this.E) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.w != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if ((action == 1 || action == 2 || action == 3) && (runnable = this.F) != null) {
                    removeCallbacks(runnable);
                }
            } else {
                this.w.j0(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                n99 n99Var = this.F;
                if (n99Var == null) {
                    n99Var = new n99(this, (byte) 14);
                    this.F = n99Var;
                }
                removeCallbacks(n99Var);
                postDelayed(this.F, ViewConfiguration.getLongPressTimeout());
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

    public void set(TL_iv.RichMessage richMessage) {
        if (this.d == richMessage) {
            return;
        }
        this.d = richMessage;
        u87 u87Var = this.c;
        if (u87Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            u87 u87Var2 = new u87(this.a, tL_message, false, false);
            this.c = u87Var2;
            u87Var = u87Var2;
        }
        u87Var.k.rich_message = richMessage;
        rq9 rq9Var = this.e;
        if (rq9Var != null) {
            rq9Var.f(this);
        }
        this.e = null;
        requestLayout();
        invalidate();
    }

    public void setAllowActions(boolean z) {
        this.E = z;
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

    public void setResourcesProvider(stb stbVar) {
        this.b = stbVar;
        rq9 rq9Var = this.e;
        if (rq9Var != null) {
            rq9Var.D = stbVar;
        }
    }

    public void setTextSelectionHelper(zrb zrbVar) {
        this.w = zrbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        rq9 rq9Var = this.e;
        if (rq9Var != null) {
            rq9Var.O = z;
        }
        invalidate();
    }
}
