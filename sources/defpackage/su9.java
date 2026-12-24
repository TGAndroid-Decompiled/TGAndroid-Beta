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
public final class su9 extends View implements pyb {
    public boolean E;
    public j69 F;
    public final int a;
    public k0c b;
    public fc7 c;
    public TL_iv.RichMessage d;
    public aw9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public qyb w;
    public int x;
    public int y;

    public su9(int i, k0c k0cVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = k0cVar;
        xw7.i(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new fw9((azb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw9 aw9Var = this.e;
        if (aw9Var != null) {
            aw9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw9 aw9Var = this.e;
        if (aw9Var != null) {
            aw9Var.f(this);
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
            aw9 aw9Var = this.e;
            aw9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            TextPaint textPaint = aw9Var.w;
            if (aw9Var.D()) {
                i = p0c.Sc;
            } else {
                i = p0c.Rc;
            }
            textPaint.linkColor = p0c.u0(i, aw9Var.D);
            if (height > 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            aw9Var.h(canvas, null, z2, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(0.0f, getHeight() - bm.M(24.0f), getWidth(), getHeight());
                this.e.z.q(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            qyb qybVar = this.w;
            if (qybVar != null && qybVar.w()) {
                int i2 = this.f;
                int i3 = this.h;
                for (int i4 = 0; i4 < this.e.n.size(); i4++) {
                    azb azbVar = (azb) this.e.n.get(i4);
                    canvas.save();
                    canvas.translate(azbVar.getX() + i2, azbVar.getY() + i3);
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
            aw9 aw9Var = this.e;
            if (aw9Var == null || aw9Var.K(richMessage, i3)) {
                aw9 aw9Var2 = this.e;
                if (aw9Var2 != null) {
                    aw9Var2.f(this);
                }
                aw9 aw9Var3 = new aw9(this.c, i3, (aw9) null);
                this.e = aw9Var3;
                aw9Var3.O = this.s;
                aw9Var3.D = this.b;
                aw9Var3.v = true;
                aw9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        } else {
            this.e = null;
        }
        aw9 aw9Var4 = this.e;
        if (aw9Var4 != null) {
            i4 = aw9Var4.t();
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
                j69 j69Var = this.F;
                if (j69Var == null) {
                    j69Var = new j69(this, (byte) 25);
                    this.F = j69Var;
                }
                removeCallbacks(j69Var);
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
        fc7 fc7Var = this.c;
        if (fc7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            fc7 fc7Var2 = new fc7(this.a, tL_message, false, false);
            this.c = fc7Var2;
            fc7Var = fc7Var2;
        }
        fc7Var.k.rich_message = richMessage;
        aw9 aw9Var = this.e;
        if (aw9Var != null) {
            aw9Var.f(this);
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

    public void setResourcesProvider(k0c k0cVar) {
        this.b = k0cVar;
        aw9 aw9Var = this.e;
        if (aw9Var != null) {
            aw9Var.D = k0cVar;
        }
    }

    public void setTextSelectionHelper(qyb qybVar) {
        this.w = qybVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        aw9 aw9Var = this.e;
        if (aw9Var != null) {
            aw9Var.O = z;
        }
        invalidate();
    }
}
