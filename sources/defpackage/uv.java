package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.o;
public final class uv extends ViewGroup implements pyb, ax {
    public CheckBoxBase E;
    public final up5 a;
    public final ay b;
    public yw c;
    public lh9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public sx x;
    public boolean y;

    public uv(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.a = up5Var;
        this.b = ayVar;
        setWillNotDraw(false);
    }

    public final int a() {
        yw ywVar;
        sx sxVar = this.x;
        if (sxVar != null) {
            ywVar = sxVar.i;
        } else {
            ywVar = null;
        }
        if (ywVar == null) {
            return 0;
        }
        up5 up5Var = this.a;
        ay ayVar = this.b;
        if (ayVar != null && ayVar.H) {
            int i = vu8.i(up5Var, 15.0f, getMeasuredWidth());
            tx txVar = this.x.c;
            return (i - txVar.c) - (bm.M(12.0f) * txVar.f);
        }
        up5Var.getClass();
        return nu9.y(12.0f, this.x.c.f, (bm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(ywVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = bm.M(18.0f);
        if (this.E != null) {
            i = Math.min(Integer.MAX_VALUE, (this.e - bm.M(26.0f)) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        sx sxVar = this.x;
        if (sxVar != null && sxVar.i != null) {
            i = Math.min(i, (this.x.i.m() + a()) - M);
        }
        yw ywVar = this.c;
        if (ywVar != null) {
            i = Math.min(i, (ywVar.m() + ywVar.s) - M);
        }
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            View view = lh9Var.a;
            if ((view instanceof ax) && (boundLeft = ((ax) view).getBoundLeft()) != -1) {
                i = Math.min(i, this.n + boundLeft);
            }
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i;
    }

    @Override
    public int getBoundRight() {
        int i;
        int boundRight;
        this.a.getClass();
        int M = bm.M(18.0f);
        sx sxVar = this.x;
        if (sxVar != null && sxVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        yw ywVar = this.c;
        if (ywVar != null) {
            i = Math.max(i, ywVar.n() + ywVar.s + M);
        }
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            View view = lh9Var.a;
            if ((view instanceof ax) && (boundRight = ((ax) view).getBoundRight()) != -1) {
                i = Math.max(i, this.n + boundRight);
            }
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return i;
    }

    @Override
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        yw ywVar = this.c;
        if (ywVar != null) {
            return vu8.D(this.a, 18.0f, ywVar.o() + ywVar.s);
        }
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            View view = lh9Var.a;
            if ((view instanceof ax) && (lastLineBoundRight = ((ax) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return vu8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            lh9Var.a.invalidate();
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            View view = lh9Var.a;
            if (view instanceof pyb) {
                ((pyb) view).j(arrayList);
            }
        }
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        sx sxVar;
        int i;
        int i2;
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            yw ywVar = this.x.i;
            up5 up5Var = this.a;
            if (ywVar != null) {
                canvas.save();
                ay ayVar = this.b;
                if (ayVar != null && ayVar.H) {
                    int i3 = vu8.i(up5Var, 15.0f, measuredWidth);
                    tx txVar = this.x.c;
                    float M = (i3 - txVar.c) - (bm.M(12.0f) * txVar.f);
                    int i4 = this.f + this.h;
                    if (this.y) {
                        i2 = bm.M(1.0f);
                    } else {
                        i2 = 0;
                    }
                    canvas.translate(M, i4 - i2);
                } else {
                    up5Var.getClass();
                    float y = nu9.y(12.0f, this.x.c.f, (bm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(sxVar.i.d.getLineWidth(0))));
                    int i5 = this.f + this.h;
                    if (this.y) {
                        i = bm.M(1.0f);
                    } else {
                        i = 0;
                    }
                    canvas.translate(y, i5 - i);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - bm.M(26.0f), this.f, bm.M(20.0f), bm.M(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(up5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        yw ywVar = this.c;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, ywVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            View view = lh9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(sx sxVar) {
        sx sxVar2 = this.x;
        ay ayVar = this.b;
        if (sxVar2 != sxVar) {
            this.x = sxVar;
            lh9 lh9Var = this.d;
            if (lh9Var != null) {
                removeView(lh9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && ayVar != null) {
                int I = ay.I(pageBlock);
                this.w = I;
                cj9 x = ayVar.x(this, I);
                this.d = (lh9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && ayVar != null) {
            ayVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
