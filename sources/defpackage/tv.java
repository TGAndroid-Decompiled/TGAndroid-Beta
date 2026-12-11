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
public final class tv extends ViewGroup implements kub, zw {
    public CheckBoxBase E;
    public final jo5 a;
    public final zx b;
    public xw c;
    public ie9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public rx x;
    public boolean y;

    public tv(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.a = jo5Var;
        this.b = zxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        xw xwVar;
        rx rxVar = this.x;
        if (rxVar != null) {
            xwVar = rxVar.i;
        } else {
            xwVar = null;
        }
        if (xwVar == null) {
            return 0;
        }
        jo5 jo5Var = this.a;
        zx zxVar = this.b;
        if (zxVar != null && zxVar.H) {
            int h = zr8.h(jo5Var, 15.0f, getMeasuredWidth());
            sx sxVar = this.x.c;
            return (h - sxVar.c) - (am.M(12.0f) * sxVar.f);
        }
        jo5Var.getClass();
        return gp9.y(12.0f, this.x.c.f, (am.M(15.0f) + this.x.c.c) - ((int) Math.ceil(xwVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = am.M(18.0f);
        if (this.E != null) {
            i = Math.min(Integer.MAX_VALUE, (this.e - am.M(26.0f)) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        rx rxVar = this.x;
        if (rxVar != null && rxVar.i != null) {
            i = Math.min(i, (this.x.i.m() + a()) - M);
        }
        xw xwVar = this.c;
        if (xwVar != null) {
            i = Math.min(i, (xwVar.m() + xwVar.s) - M);
        }
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            View view = ie9Var.a;
            if ((view instanceof zw) && (boundLeft = ((zw) view).getBoundLeft()) != -1) {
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
        int M = am.M(18.0f);
        rx rxVar = this.x;
        if (rxVar != null && rxVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        xw xwVar = this.c;
        if (xwVar != null) {
            i = Math.max(i, xwVar.n() + xwVar.s + M);
        }
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            View view = ie9Var.a;
            if ((view instanceof zw) && (boundRight = ((zw) view).getBoundRight()) != -1) {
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
        xw xwVar = this.c;
        if (xwVar != null) {
            return zr8.C(this.a, 18.0f, xwVar.o() + xwVar.s);
        }
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            View view = ie9Var.a;
            if ((view instanceof zw) && (lastLineBoundRight = ((zw) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return zr8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            ie9Var.a.invalidate();
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            View view = ie9Var.a;
            if (view instanceof kub) {
                ((kub) view).j(arrayList);
            }
        }
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rx rxVar;
        int i;
        int i2;
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            xw xwVar = this.x.i;
            jo5 jo5Var = this.a;
            if (xwVar != null) {
                canvas.save();
                zx zxVar = this.b;
                if (zxVar != null && zxVar.H) {
                    int h = zr8.h(jo5Var, 15.0f, measuredWidth);
                    sx sxVar = this.x.c;
                    float M = (h - sxVar.c) - (am.M(12.0f) * sxVar.f);
                    int i3 = this.f + this.h;
                    if (this.y) {
                        i2 = am.M(1.0f);
                    } else {
                        i2 = 0;
                    }
                    canvas.translate(M, i3 - i2);
                } else {
                    jo5Var.getClass();
                    float y = gp9.y(12.0f, this.x.c.f, (am.M(15.0f) + this.x.c.c) - ((int) Math.ceil(rxVar.i.d.getLineWidth(0))));
                    int i4 = this.f + this.h;
                    if (this.y) {
                        i = am.M(1.0f);
                    } else {
                        i = 0;
                    }
                    canvas.translate(y, i4 - i);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - am.M(26.0f), this.f, am.M(20.0f), am.M(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(jo5Var, canvas, this, 0);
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
        xw xwVar = this.c;
        if (xwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, xwVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            View view = ie9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tv.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(rx rxVar) {
        rx rxVar2 = this.x;
        zx zxVar = this.b;
        if (rxVar2 != rxVar) {
            this.x = rxVar;
            ie9 ie9Var = this.d;
            if (ie9Var != null) {
                removeView(ie9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && zxVar != null) {
                int I = zx.I(pageBlock);
                this.w = I;
                zf9 x = zxVar.x(this, I);
                this.d = (ie9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && zxVar != null) {
            zxVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
