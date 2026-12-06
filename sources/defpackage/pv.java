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
public final class pv extends ViewGroup implements stb, vw {
    public CheckBoxBase E;
    public final gn5 a;
    public final vx b;
    public tw c;
    public md9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public nx x;
    public boolean y;

    public pv(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        tw twVar;
        nx nxVar = this.x;
        if (nxVar != null) {
            twVar = nxVar.i;
        } else {
            twVar = null;
        }
        if (twVar == null) {
            return 0;
        }
        gn5 gn5Var = this.a;
        vx vxVar = this.b;
        if (vxVar != null && vxVar.H) {
            int h = er8.h(gn5Var, 15.0f, getMeasuredWidth());
            ox oxVar = this.x.c;
            return (h - oxVar.c) - (ul.M(12.0f) * oxVar.f);
        }
        gn5Var.getClass();
        return to9.y(12.0f, this.x.c.f, (ul.M(15.0f) + this.x.c.c) - ((int) Math.ceil(twVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = ul.M(18.0f);
        if (this.E != null) {
            i = Math.min(Integer.MAX_VALUE, (this.e - ul.M(26.0f)) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        nx nxVar = this.x;
        if (nxVar != null && nxVar.i != null) {
            i = Math.min(i, (this.x.i.m() + a()) - M);
        }
        tw twVar = this.c;
        if (twVar != null) {
            i = Math.min(i, (twVar.m() + twVar.s) - M);
        }
        md9 md9Var = this.d;
        if (md9Var != null) {
            View view = md9Var.a;
            if ((view instanceof vw) && (boundLeft = ((vw) view).getBoundLeft()) != -1) {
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
        int M = ul.M(18.0f);
        nx nxVar = this.x;
        if (nxVar != null && nxVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        tw twVar = this.c;
        if (twVar != null) {
            i = Math.max(i, twVar.n() + twVar.s + M);
        }
        md9 md9Var = this.d;
        if (md9Var != null) {
            View view = md9Var.a;
            if ((view instanceof vw) && (boundRight = ((vw) view).getBoundRight()) != -1) {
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
        tw twVar = this.c;
        if (twVar != null) {
            return er8.C(this.a, 18.0f, twVar.o() + twVar.s);
        }
        md9 md9Var = this.d;
        if (md9Var != null) {
            View view = md9Var.a;
            if ((view instanceof vw) && (lastLineBoundRight = ((vw) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return er8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        md9 md9Var = this.d;
        if (md9Var != null) {
            md9Var.a.invalidate();
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        md9 md9Var = this.d;
        if (md9Var != null) {
            View view = md9Var.a;
            if (view instanceof stb) {
                ((stb) view).j(arrayList);
            }
        }
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        nx nxVar;
        int i;
        int i2;
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            tw twVar = this.x.i;
            gn5 gn5Var = this.a;
            if (twVar != null) {
                canvas.save();
                vx vxVar = this.b;
                if (vxVar != null && vxVar.H) {
                    int h = er8.h(gn5Var, 15.0f, measuredWidth);
                    ox oxVar = this.x.c;
                    float M = (h - oxVar.c) - (ul.M(12.0f) * oxVar.f);
                    int i3 = this.f + this.h;
                    if (this.y) {
                        i2 = ul.M(1.0f);
                    } else {
                        i2 = 0;
                    }
                    canvas.translate(M, i3 - i2);
                } else {
                    gn5Var.getClass();
                    float y = to9.y(12.0f, this.x.c.f, (ul.M(15.0f) + this.x.c.c) - ((int) Math.ceil(nxVar.i.d.getLineWidth(0))));
                    int i4 = this.f + this.h;
                    if (this.y) {
                        i = ul.M(1.0f);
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
                checkBoxBase.e(this.e - ul.M(26.0f), this.f, ul.M(20.0f), ul.M(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(gn5Var, canvas, this, 0);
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
        tw twVar = this.c;
        if (twVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, twVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        md9 md9Var = this.d;
        if (md9Var != null) {
            View view = md9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(nx nxVar) {
        nx nxVar2 = this.x;
        vx vxVar = this.b;
        if (nxVar2 != nxVar) {
            this.x = nxVar;
            md9 md9Var = this.d;
            if (md9Var != null) {
                removeView(md9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && vxVar != null) {
                int I = vx.I(pageBlock);
                this.w = I;
                ef9 x = vxVar.x(this, I);
                this.d = (md9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && vxVar != null) {
            vxVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
