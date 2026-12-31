package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.l;
public final class fw extends ViewGroup implements zse, ix {
    public CheckBoxBase H;
    public final gm5 a;
    public final iy b;
    public gx c;
    public bb9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public zx x;
    public boolean y;

    public fw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.a = gm5Var;
        this.b = iyVar;
        setWillNotDraw(false);
    }

    public final int a() {
        gx gxVar;
        zx zxVar = this.x;
        if (zxVar != null) {
            gxVar = zxVar.i;
        } else {
            gxVar = null;
        }
        if (gxVar == null) {
            return 0;
        }
        gm5 gm5Var = this.a;
        iy iyVar = this.b;
        if (iyVar != null && iyVar.K) {
            int i = qp8.i(gm5Var, 15.0f, getMeasuredWidth());
            ay ayVar = this.x.c;
            return (i - ayVar.c) - (pm.M(12.0f) * ayVar.f);
        }
        gm5Var.getClass();
        return dd8.x(12.0f, this.x.c.f, (pm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(gxVar.d.getLineWidth(0))));
    }

    @Override
    public final void f(ArrayList arrayList) {
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            View view = bb9Var.a;
            if (view instanceof zse) {
                ((zse) view).f(arrayList);
            }
        }
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = pm.M(18.0f);
        if (this.H != null) {
            i = Math.min(Integer.MAX_VALUE, (this.e - pm.M(26.0f)) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        zx zxVar = this.x;
        if (zxVar != null && zxVar.i != null) {
            i = Math.min(i, (this.x.i.m() + a()) - M);
        }
        gx gxVar = this.c;
        if (gxVar != null) {
            i = Math.min(i, (gxVar.m() + gxVar.s) - M);
        }
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            View view = bb9Var.a;
            if ((view instanceof ix) && (boundLeft = ((ix) view).getBoundLeft()) != -1) {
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
        int M = pm.M(18.0f);
        zx zxVar = this.x;
        if (zxVar != null && zxVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        gx gxVar = this.c;
        if (gxVar != null) {
            i = Math.max(i, gxVar.n() + gxVar.s + M);
        }
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            View view = bb9Var.a;
            if ((view instanceof ix) && (boundRight = ((ix) view).getBoundRight()) != -1) {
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
        gx gxVar = this.c;
        if (gxVar != null) {
            return qp8.D(this.a, 18.0f, gxVar.o() + gxVar.s);
        }
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            View view = bb9Var.a;
            if ((view instanceof ix) && (lastLineBoundRight = ((ix) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return qp8.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            bb9Var.a.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zx zxVar;
        int i;
        int i2;
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            gx gxVar = this.x.i;
            gm5 gm5Var = this.a;
            if (gxVar != null) {
                canvas.save();
                iy iyVar = this.b;
                if (iyVar != null && iyVar.K) {
                    int i3 = qp8.i(gm5Var, 15.0f, measuredWidth);
                    ay ayVar = this.x.c;
                    float M = (i3 - ayVar.c) - (pm.M(12.0f) * ayVar.f);
                    int i4 = this.f + this.h;
                    if (this.y) {
                        i2 = pm.M(1.0f);
                    } else {
                        i2 = 0;
                    }
                    canvas.translate(M, i4 - i2);
                } else {
                    gm5Var.getClass();
                    float x = dd8.x(12.0f, this.x.c.f, (pm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(zxVar.i.d.getLineWidth(0))));
                    int i5 = this.f + this.h;
                    if (this.y) {
                        i = pm.M(1.0f);
                    } else {
                        i = 0;
                    }
                    canvas.translate(x, i5 - i);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.H;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - pm.M(26.0f), this.f, pm.M(20.0f), pm.M(20.0f));
                this.H.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                l.s(gm5Var, canvas, this, 0);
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
        gx gxVar = this.c;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.g(this.a, this.b, gxVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        bb9 bb9Var = this.d;
        if (bb9Var != null) {
            View view = bb9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (l.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(zx zxVar) {
        zx zxVar2 = this.x;
        iy iyVar = this.b;
        if (zxVar2 != zxVar) {
            this.x = zxVar;
            bb9 bb9Var = this.d;
            if (bb9Var != null) {
                removeView(bb9Var.a);
                this.d = null;
            }
            wjc wjcVar = this.x.d;
            if (wjcVar != null && iyVar != null) {
                int I = iy.I(wjcVar);
                this.w = I;
                rc9 x = iyVar.x(this, I);
                this.d = (bb9) x;
                addView(x.a);
            }
        }
        wjc wjcVar2 = this.x.d;
        if (wjcVar2 != null && iyVar != null) {
            iyVar.H(this.w, this.d, wjcVar2, 0, 0, false);
        }
        requestLayout();
    }
}
