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
public final class e1a extends View implements ppd {
    public boolean H;
    public ay9 I;
    public final int a;
    public krd b;
    public vh7 c;
    public r7c d;
    public m2a e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public qpd w;
    public int x;
    public int y;

    public e1a(int i, krd krdVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.H = true;
        this.a = i;
        this.b = krdVar;
        e38.i(this);
    }

    @Override
    public final void g(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new r2a((aqd) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2a m2aVar = this.e;
        if (m2aVar != null) {
            m2aVar.b(this);
            this.e.a0(0);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2a m2aVar = this.e;
        if (m2aVar != null) {
            m2aVar.f(this);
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
            m2a m2aVar = this.e;
            m2aVar.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            TextPaint textPaint = m2aVar.w;
            if (m2aVar.D()) {
                i = ord.Sc;
            } else {
                i = ord.Rc;
            }
            textPaint.linkColor = ord.u0(i, m2aVar.D);
            if (height > 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            m2aVar.h(canvas, null, z2, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = an.P;
                rectF.set(0.0f, getHeight() - an.M(24.0f), getWidth(), getHeight());
                this.e.z.l(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            qpd qpdVar = this.w;
            if (qpdVar != null && qpdVar.w()) {
                int i2 = this.f;
                int i3 = this.h;
                for (int i4 = 0; i4 < this.e.n.size(); i4++) {
                    aqd aqdVar = (aqd) this.e.n.get(i4);
                    canvas.save();
                    canvas.translate(aqdVar.getX() + i2, aqdVar.getY() + i3);
                    this.w.Y(canvas, this, i4);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        r7c r7cVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = (size - this.f) - this.n;
        int i4 = 0;
        if (i3 > 0 && (r7cVar = this.d) != null) {
            m2a m2aVar = this.e;
            if (m2aVar == null || m2aVar.K(r7cVar, i3)) {
                m2a m2aVar2 = this.e;
                if (m2aVar2 != null) {
                    m2aVar2.f(this);
                }
                m2a m2aVar3 = new m2a(this.c, i3, (m2a) null);
                this.e = m2aVar3;
                m2aVar3.O = this.s;
                m2aVar3.D = this.b;
                m2aVar3.v = true;
                m2aVar3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        } else {
            this.e = null;
        }
        m2a m2aVar4 = this.e;
        if (m2aVar4 != null) {
            i4 = m2aVar4.t();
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
                ay9 ay9Var = this.I;
                if (ay9Var == null) {
                    ay9Var = new ay9(this, (byte) 2);
                    this.I = ay9Var;
                }
                removeCallbacks(ay9Var);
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

    public void set(r7c r7cVar) {
        if (this.d == r7cVar) {
            return;
        }
        this.d = r7cVar;
        vh7 vh7Var = this.c;
        if (vh7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            vh7 vh7Var2 = new vh7(this.a, tL_message, false, false);
            this.c = vh7Var2;
            vh7Var = vh7Var2;
        }
        vh7Var.k.rich_message = r7cVar;
        m2a m2aVar = this.e;
        if (m2aVar != null) {
            m2aVar.f(this);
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

    public void setResourcesProvider(krd krdVar) {
        this.b = krdVar;
        m2a m2aVar = this.e;
        if (m2aVar != null) {
            m2aVar.D = krdVar;
        }
    }

    public void setTextSelectionHelper(qpd qpdVar) {
        this.w = qpdVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        m2a m2aVar = this.e;
        if (m2aVar != null) {
            m2aVar.O = z;
        }
        invalidate();
    }
}
