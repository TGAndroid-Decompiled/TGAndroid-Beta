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
public final class kv extends ViewGroup implements yrb, qw {
    public CheckBoxBase E;
    public final tm5 a;
    public final qx b;
    public ow c;
    public wb9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public ix x;
    public boolean y;

    public kv(Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.a = tm5Var;
        this.b = qxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        ow owVar;
        ix ixVar = this.x;
        if (ixVar != null) {
            owVar = ixVar.i;
        } else {
            owVar = null;
        }
        if (owVar == null) {
            return 0;
        }
        tm5 tm5Var = this.a;
        qx qxVar = this.b;
        if (qxVar != null && qxVar.H) {
            int h = op8.h(tm5Var, 15.0f, getMeasuredWidth());
            jx jxVar = this.x.c;
            return (h - jxVar.c) - (pl.M(12.0f) * jxVar.f);
        }
        tm5Var.getClass();
        return ep9.x(12.0f, this.x.c.f, (pl.M(15.0f) + this.x.c.c) - ((int) Math.ceil(owVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = pl.M(18.0f);
        if (this.E != null) {
            i = Math.min(Integer.MAX_VALUE, (this.e - pl.M(26.0f)) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        ix ixVar = this.x;
        if (ixVar != null && ixVar.i != null) {
            i = Math.min(i, (this.x.i.m() + a()) - M);
        }
        ow owVar = this.c;
        if (owVar != null) {
            i = Math.min(i, (owVar.m() + owVar.s) - M);
        }
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            View view = wb9Var.a;
            if ((view instanceof qw) && (boundLeft = ((qw) view).getBoundLeft()) != -1) {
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
        int M = pl.M(18.0f);
        ix ixVar = this.x;
        if (ixVar != null && ixVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        ow owVar = this.c;
        if (owVar != null) {
            i = Math.max(i, owVar.n() + owVar.s + M);
        }
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            View view = wb9Var.a;
            if ((view instanceof qw) && (boundRight = ((qw) view).getBoundRight()) != -1) {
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
        ow owVar = this.c;
        if (owVar != null) {
            return op8.C(this.a, 18.0f, owVar.o() + owVar.s);
        }
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            View view = wb9Var.a;
            if ((view instanceof qw) && (lastLineBoundRight = ((qw) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return op8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            wb9Var.a.invalidate();
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            View view = wb9Var.a;
            if (view instanceof yrb) {
                ((yrb) view).k(arrayList);
            }
        }
        ow owVar = this.c;
        if (owVar != null) {
            arrayList.add(owVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ix ixVar;
        int i;
        int i2;
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            ow owVar = this.x.i;
            tm5 tm5Var = this.a;
            if (owVar != null) {
                canvas.save();
                qx qxVar = this.b;
                if (qxVar != null && qxVar.H) {
                    int h = op8.h(tm5Var, 15.0f, measuredWidth);
                    jx jxVar = this.x.c;
                    float M = (h - jxVar.c) - (pl.M(12.0f) * jxVar.f);
                    int i3 = this.f + this.h;
                    if (this.y) {
                        i2 = pl.M(1.0f);
                    } else {
                        i2 = 0;
                    }
                    canvas.translate(M, i3 - i2);
                } else {
                    tm5Var.getClass();
                    float x = ep9.x(12.0f, this.x.c.f, (pl.M(15.0f) + this.x.c.c) - ((int) Math.ceil(ixVar.i.d.getLineWidth(0))));
                    int i4 = this.f + this.h;
                    if (this.y) {
                        i = pl.M(1.0f);
                    } else {
                        i = 0;
                    }
                    canvas.translate(x, i4 - i);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - pl.M(26.0f), this.f, pl.M(20.0f), pl.M(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(tm5Var, canvas, this, 0);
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
        ow owVar = this.c;
        if (owVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, owVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wb9 wb9Var = this.d;
        if (wb9Var != null) {
            View view = wb9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(ix ixVar) {
        ix ixVar2 = this.x;
        qx qxVar = this.b;
        if (ixVar2 != ixVar) {
            this.x = ixVar;
            wb9 wb9Var = this.d;
            if (wb9Var != null) {
                removeView(wb9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && qxVar != null) {
                int I = qx.I(pageBlock);
                this.w = I;
                pd9 x = qxVar.x(this, I);
                this.d = (wb9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && qxVar != null) {
            qxVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
