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
public final class to9 extends View implements frb {
    public boolean E;
    public v89 F;
    public final int a;
    public atb b;
    public z77 c;
    public TL_iv.RichMessage d;
    public bq9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public grb w;
    public int x;
    public int y;

    public to9(int i, atb atbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = atbVar;
        or7.i(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new gq9((qrb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bq9 bq9Var = this.e;
        if (bq9Var != null) {
            bq9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bq9 bq9Var = this.e;
        if (bq9Var != null) {
            bq9Var.f(this);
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
            bq9 bq9Var = this.e;
            bq9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            TextPaint textPaint = bq9Var.w;
            if (bq9Var.D()) {
                i = etb.Yc;
            } else {
                i = etb.Xc;
            }
            textPaint.linkColor = etb.v0(i, bq9Var.D);
            if (height > 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            bq9Var.h(canvas, null, z2, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = gl.P;
                rectF.set(0.0f, getHeight() - gl.M(24.0f), getWidth(), getHeight());
                this.e.z.s(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            grb grbVar = this.w;
            if (grbVar != null && grbVar.w()) {
                int i2 = this.f;
                int i3 = this.h;
                for (int i4 = 0; i4 < this.e.n.size(); i4++) {
                    qrb qrbVar = (qrb) this.e.n.get(i4);
                    canvas.save();
                    canvas.translate(qrbVar.getX() + i2, qrbVar.getY() + i3);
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
            bq9 bq9Var = this.e;
            if (bq9Var == null || bq9Var.K(richMessage, i3)) {
                bq9 bq9Var2 = this.e;
                if (bq9Var2 != null) {
                    bq9Var2.f(this);
                }
                bq9 bq9Var3 = new bq9(this.c, i3, (bq9) null);
                this.e = bq9Var3;
                bq9Var3.O = this.s;
                bq9Var3.D = this.b;
                bq9Var3.v = true;
                bq9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        } else {
            this.e = null;
        }
        bq9 bq9Var4 = this.e;
        if (bq9Var4 != null) {
            i4 = bq9Var4.t();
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
                v89 v89Var = this.F;
                if (v89Var == null) {
                    v89Var = new v89(this, (byte) 14);
                    this.F = v89Var;
                }
                removeCallbacks(v89Var);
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
        z77 z77Var = this.c;
        if (z77Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            z77 z77Var2 = new z77(this.a, tL_message, false, false);
            this.c = z77Var2;
            z77Var = z77Var2;
        }
        z77Var.k.rich_message = richMessage;
        bq9 bq9Var = this.e;
        if (bq9Var != null) {
            bq9Var.f(this);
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

    public void setResourcesProvider(atb atbVar) {
        this.b = atbVar;
        bq9 bq9Var = this.e;
        if (bq9Var != null) {
            bq9Var.D = atbVar;
        }
    }

    public void setTextSelectionHelper(grb grbVar) {
        this.w = grbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        bq9 bq9Var = this.e;
        if (bq9Var != null) {
            bq9Var.O = z;
        }
        invalidate();
    }
}
