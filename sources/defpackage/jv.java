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
public final class jv extends ViewGroup implements xrb, pw {
    public CheckBoxBase E;
    public final rm5 a;
    public final px b;
    public nw c;
    public vb9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public hx x;
    public boolean y;

    public jv(Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.a = rm5Var;
        this.b = pxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        nw nwVar;
        hx hxVar = this.x;
        if (hxVar != null) {
            nwVar = hxVar.i;
        } else {
            nwVar = null;
        }
        if (nwVar == null) {
            return 0;
        }
        rm5 rm5Var = this.a;
        px pxVar = this.b;
        if (pxVar != null && pxVar.H) {
            int h = np8.h(rm5Var, 15.0f, getMeasuredWidth());
            ix ixVar = this.x.c;
            return (h - ixVar.c) - (ol.M(12.0f) * ixVar.f);
        }
        rm5Var.getClass();
        return cn9.y(12.0f, this.x.c.f, (ol.M(15.0f) + this.x.c.c) - ((int) Math.ceil(nwVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = ol.M(18.0f);
        if (this.E != null) {
            i = Math.min(Integer.MAX_VALUE, (this.e - ol.M(26.0f)) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        hx hxVar = this.x;
        if (hxVar != null && hxVar.i != null) {
            i = Math.min(i, (this.x.i.m() + a()) - M);
        }
        nw nwVar = this.c;
        if (nwVar != null) {
            i = Math.min(i, (nwVar.m() + nwVar.s) - M);
        }
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            View view = vb9Var.a;
            if ((view instanceof pw) && (boundLeft = ((pw) view).getBoundLeft()) != -1) {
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
        int M = ol.M(18.0f);
        hx hxVar = this.x;
        if (hxVar != null && hxVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        nw nwVar = this.c;
        if (nwVar != null) {
            i = Math.max(i, nwVar.n() + nwVar.s + M);
        }
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            View view = vb9Var.a;
            if ((view instanceof pw) && (boundRight = ((pw) view).getBoundRight()) != -1) {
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
        nw nwVar = this.c;
        if (nwVar != null) {
            return np8.C(this.a, 18.0f, nwVar.o() + nwVar.s);
        }
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            View view = vb9Var.a;
            if ((view instanceof pw) && (lastLineBoundRight = ((pw) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return np8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            vb9Var.a.invalidate();
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            View view = vb9Var.a;
            if (view instanceof xrb) {
                ((xrb) view).k(arrayList);
            }
        }
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hx hxVar;
        int i;
        int i2;
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            nw nwVar = this.x.i;
            rm5 rm5Var = this.a;
            if (nwVar != null) {
                canvas.save();
                px pxVar = this.b;
                if (pxVar != null && pxVar.H) {
                    int h = np8.h(rm5Var, 15.0f, measuredWidth);
                    ix ixVar = this.x.c;
                    float M = (h - ixVar.c) - (ol.M(12.0f) * ixVar.f);
                    int i3 = this.f + this.h;
                    if (this.y) {
                        i2 = ol.M(1.0f);
                    } else {
                        i2 = 0;
                    }
                    canvas.translate(M, i3 - i2);
                } else {
                    rm5Var.getClass();
                    float y = cn9.y(12.0f, this.x.c.f, (ol.M(15.0f) + this.x.c.c) - ((int) Math.ceil(hxVar.i.d.getLineWidth(0))));
                    int i4 = this.f + this.h;
                    if (this.y) {
                        i = ol.M(1.0f);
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
                checkBoxBase.e(this.e - ol.M(26.0f), this.f, ol.M(20.0f), ol.M(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(rm5Var, canvas, this, 0);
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
        nw nwVar = this.c;
        if (nwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, nwVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vb9 vb9Var = this.d;
        if (vb9Var != null) {
            View view = vb9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(hx hxVar) {
        hx hxVar2 = this.x;
        px pxVar = this.b;
        if (hxVar2 != hxVar) {
            this.x = hxVar;
            vb9 vb9Var = this.d;
            if (vb9Var != null) {
                removeView(vb9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && pxVar != null) {
                int I = px.I(pageBlock);
                this.w = I;
                od9 x = pxVar.x(this, I);
                this.d = (vb9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && pxVar != null) {
            pxVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
