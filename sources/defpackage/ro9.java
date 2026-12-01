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
public final class ro9 extends View implements drb {
    public boolean E;
    public ba9 F;
    public final int a;
    public ysb b;
    public a87 c;
    public TL_iv.RichMessage d;
    public zp9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public erb w;
    public int x;
    public int y;

    public ro9(int i, ysb ysbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = ysbVar;
        nr7.i(this);
    }

    @Override
    public final void k(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new eq9((orb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zp9 zp9Var = this.e;
        if (zp9Var != null) {
            zp9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zp9 zp9Var = this.e;
        if (zp9Var != null) {
            zp9Var.f(this);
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
            zp9 zp9Var = this.e;
            zp9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            TextPaint textPaint = zp9Var.w;
            if (zp9Var.D()) {
                i = ctb.Yc;
            } else {
                i = ctb.Xc;
            }
            textPaint.linkColor = ctb.v0(i, zp9Var.D);
            if (height > 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            zp9Var.h(canvas, null, z2, 0.0f, height);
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
            erb erbVar = this.w;
            if (erbVar != null && erbVar.w()) {
                int i2 = this.f;
                int i3 = this.h;
                for (int i4 = 0; i4 < this.e.n.size(); i4++) {
                    orb orbVar = (orb) this.e.n.get(i4);
                    canvas.save();
                    canvas.translate(orbVar.getX() + i2, orbVar.getY() + i3);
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
            zp9 zp9Var = this.e;
            if (zp9Var == null || zp9Var.K(richMessage, i3)) {
                zp9 zp9Var2 = this.e;
                if (zp9Var2 != null) {
                    zp9Var2.f(this);
                }
                zp9 zp9Var3 = new zp9(this.c, i3, (zp9) null);
                this.e = zp9Var3;
                zp9Var3.O = this.s;
                zp9Var3.D = this.b;
                zp9Var3.v = true;
                zp9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        } else {
            this.e = null;
        }
        zp9 zp9Var4 = this.e;
        if (zp9Var4 != null) {
            i4 = zp9Var4.t();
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
                ba9 ba9Var = this.F;
                if (ba9Var == null) {
                    ba9Var = new ba9(this, (byte) 12);
                    this.F = ba9Var;
                }
                removeCallbacks(ba9Var);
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
        a87 a87Var = this.c;
        if (a87Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            a87 a87Var2 = new a87(this.a, tL_message, false, false);
            this.c = a87Var2;
            a87Var = a87Var2;
        }
        a87Var.k.rich_message = richMessage;
        zp9 zp9Var = this.e;
        if (zp9Var != null) {
            zp9Var.f(this);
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

    public void setResourcesProvider(ysb ysbVar) {
        this.b = ysbVar;
        zp9 zp9Var = this.e;
        if (zp9Var != null) {
            zp9Var.D = ysbVar;
        }
    }

    public void setTextSelectionHelper(erb erbVar) {
        this.w = erbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        zp9 zp9Var = this.e;
        if (zp9Var != null) {
            zp9Var.O = z;
        }
        invalidate();
    }
}
