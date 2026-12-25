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
public final class k0a extends View implements e5c {
    public boolean H;
    public ov9 I;
    public final int a;
    public z6c b;
    public qh7 c;
    public TL_iv.RichMessage d;
    public s1a e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public f5c w;
    public int x;
    public int y;

    public k0a(int i, z6c z6cVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.H = true;
        this.a = i;
        this.b = z6cVar;
        v28.i(this);
    }

    @Override
    public final void g(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new x1a((p5c) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s1a s1aVar = this.e;
        if (s1aVar != null) {
            s1aVar.b(this);
            this.e.a0(0);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s1a s1aVar = this.e;
        if (s1aVar != null) {
            s1aVar.f(this);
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
            s1a s1aVar = this.e;
            s1aVar.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            TextPaint textPaint = s1aVar.w;
            if (s1aVar.D()) {
                i = d7c.Sc;
            } else {
                i = d7c.Rc;
            }
            textPaint.linkColor = d7c.u0(i, s1aVar.D);
            if (height > 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            s1aVar.h(canvas, null, z2, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = cn.P;
                rectF.set(0.0f, getHeight() - cn.M(24.0f), getWidth(), getHeight());
                this.e.z.l(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            f5c f5cVar = this.w;
            if (f5cVar != null && f5cVar.w()) {
                int i2 = this.f;
                int i3 = this.h;
                for (int i4 = 0; i4 < this.e.n.size(); i4++) {
                    p5c p5cVar = (p5c) this.e.n.get(i4);
                    canvas.save();
                    canvas.translate(p5cVar.getX() + i2, p5cVar.getY() + i3);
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
            s1a s1aVar = this.e;
            if (s1aVar == null || s1aVar.K(richMessage, i3)) {
                s1a s1aVar2 = this.e;
                if (s1aVar2 != null) {
                    s1aVar2.f(this);
                }
                s1a s1aVar3 = new s1a(this.c, i3, (s1a) null);
                this.e = s1aVar3;
                s1aVar3.O = this.s;
                s1aVar3.D = this.b;
                s1aVar3.v = true;
                s1aVar3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        } else {
            this.e = null;
        }
        s1a s1aVar4 = this.e;
        if (s1aVar4 != null) {
            i4 = s1aVar4.t();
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
                ov9 ov9Var = this.I;
                if (ov9Var == null) {
                    ov9Var = new ov9(this, (byte) 4);
                    this.I = ov9Var;
                }
                removeCallbacks(ov9Var);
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

    public void set(TL_iv.RichMessage richMessage) {
        if (this.d == richMessage) {
            return;
        }
        this.d = richMessage;
        qh7 qh7Var = this.c;
        if (qh7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            qh7 qh7Var2 = new qh7(this.a, tL_message, false, false);
            this.c = qh7Var2;
            qh7Var = qh7Var2;
        }
        qh7Var.k.rich_message = richMessage;
        s1a s1aVar = this.e;
        if (s1aVar != null) {
            s1aVar.f(this);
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

    public void setResourcesProvider(z6c z6cVar) {
        this.b = z6cVar;
        s1a s1aVar = this.e;
        if (s1aVar != null) {
            s1aVar.D = z6cVar;
        }
    }

    public void setTextSelectionHelper(f5c f5cVar) {
        this.w = f5cVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        s1a s1aVar = this.e;
        if (s1aVar != null) {
            s1aVar.O = z;
        }
        invalidate();
    }
}
