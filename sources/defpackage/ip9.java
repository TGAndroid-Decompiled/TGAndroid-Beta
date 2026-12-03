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
public final class ip9 extends View implements xrb {
    public boolean E;
    public ta9 F;
    public final int a;
    public rtb b;
    public s87 c;
    public TL_iv.RichMessage d;
    public qq9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public yrb w;
    public int x;
    public int y;

    public ip9(int i, rtb rtbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = rtbVar;
        ds7.i(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new vq9((isb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qq9 qq9Var = this.e;
        if (qq9Var != null) {
            qq9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qq9 qq9Var = this.e;
        if (qq9Var != null) {
            qq9Var.f(this);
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
            qq9 qq9Var = this.e;
            qq9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            TextPaint textPaint = qq9Var.w;
            if (qq9Var.D()) {
                i = wtb.Yc;
            } else {
                i = wtb.Xc;
            }
            textPaint.linkColor = wtb.v0(i, qq9Var.D);
            if (height > 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            qq9Var.h(canvas, null, z2, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = ol.P;
                rectF.set(0.0f, getHeight() - ol.M(24.0f), getWidth(), getHeight());
                this.e.z.r(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            yrb yrbVar = this.w;
            if (yrbVar != null && yrbVar.w()) {
                int i2 = this.f;
                int i3 = this.h;
                for (int i4 = 0; i4 < this.e.n.size(); i4++) {
                    isb isbVar = (isb) this.e.n.get(i4);
                    canvas.save();
                    canvas.translate(isbVar.getX() + i2, isbVar.getY() + i3);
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
            qq9 qq9Var = this.e;
            if (qq9Var == null || qq9Var.K(richMessage, i3)) {
                qq9 qq9Var2 = this.e;
                if (qq9Var2 != null) {
                    qq9Var2.f(this);
                }
                qq9 qq9Var3 = new qq9(this.c, i3, (qq9) null);
                this.e = qq9Var3;
                qq9Var3.O = this.s;
                qq9Var3.D = this.b;
                qq9Var3.v = true;
                qq9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        } else {
            this.e = null;
        }
        qq9 qq9Var4 = this.e;
        if (qq9Var4 != null) {
            i4 = qq9Var4.t();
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
                ta9 ta9Var = this.F;
                if (ta9Var == null) {
                    ta9Var = new ta9(this, (byte) 13);
                    this.F = ta9Var;
                }
                removeCallbacks(ta9Var);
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
        s87 s87Var = this.c;
        if (s87Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            s87 s87Var2 = new s87(this.a, tL_message, false, false);
            this.c = s87Var2;
            s87Var = s87Var2;
        }
        s87Var.k.rich_message = richMessage;
        qq9 qq9Var = this.e;
        if (qq9Var != null) {
            qq9Var.f(this);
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

    public void setResourcesProvider(rtb rtbVar) {
        this.b = rtbVar;
        qq9 qq9Var = this.e;
        if (qq9Var != null) {
            qq9Var.D = rtbVar;
        }
    }

    public void setTextSelectionHelper(yrb yrbVar) {
        this.w = yrbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        qq9 qq9Var = this.e;
        if (qq9Var != null) {
            qq9Var.O = z;
        }
        invalidate();
    }
}
