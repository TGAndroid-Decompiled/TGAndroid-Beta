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
public final class uw extends ViewGroup implements ppd, ay {
    public CheckBoxBase H;
    public final zu5 a;
    public final bz b;
    public yx c;
    public yn9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public ty x;
    public boolean y;

    public uw(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.a = zu5Var;
        this.b = bzVar;
        setWillNotDraw(false);
    }

    public final int a() {
        yx yxVar;
        ty tyVar = this.x;
        if (tyVar != null) {
            yxVar = tyVar.i;
        } else {
            yxVar = null;
        }
        if (yxVar == null) {
            return 0;
        }
        zu5 zu5Var = this.a;
        bz bzVar = this.b;
        if (bzVar != null && bzVar.K) {
            int i = g19.i(zu5Var, 15.0f, getMeasuredWidth());
            uy uyVar = this.x.c;
            return (i - uyVar.c) - (an.M(12.0f) * uyVar.f);
        }
        zu5Var.getClass();
        return de9.x(12.0f, this.x.c.f, (an.M(15.0f) + this.x.c.c) - ((int) Math.ceil(yxVar.d.getLineWidth(0))));
    }

    @Override
    public final void g(ArrayList arrayList) {
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            View view = yn9Var.a;
            if (view instanceof ppd) {
                ((ppd) view).g(arrayList);
            }
        }
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = an.M(18.0f);
        if (this.H != null) {
            i = Math.min(Integer.MAX_VALUE, (this.e - an.M(26.0f)) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        ty tyVar = this.x;
        if (tyVar != null && tyVar.i != null) {
            i = Math.min(i, (this.x.i.m() + a()) - M);
        }
        yx yxVar = this.c;
        if (yxVar != null) {
            i = Math.min(i, (yxVar.m() + yxVar.s) - M);
        }
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            View view = yn9Var.a;
            if ((view instanceof ay) && (boundLeft = ((ay) view).getBoundLeft()) != -1) {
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
        int M = an.M(18.0f);
        ty tyVar = this.x;
        if (tyVar != null && tyVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        yx yxVar = this.c;
        if (yxVar != null) {
            i = Math.max(i, yxVar.n() + yxVar.s + M);
        }
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            View view = yn9Var.a;
            if ((view instanceof ay) && (boundRight = ((ay) view).getBoundRight()) != -1) {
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
        yx yxVar = this.c;
        if (yxVar != null) {
            return g19.D(this.a, 18.0f, yxVar.o() + yxVar.s);
        }
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            View view = yn9Var.a;
            if ((view instanceof ay) && (lastLineBoundRight = ((ay) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return g19.a(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            yn9Var.a.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ty tyVar;
        int i;
        int i2;
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            yx yxVar = this.x.i;
            zu5 zu5Var = this.a;
            if (yxVar != null) {
                canvas.save();
                bz bzVar = this.b;
                if (bzVar != null && bzVar.K) {
                    int i3 = g19.i(zu5Var, 15.0f, measuredWidth);
                    uy uyVar = this.x.c;
                    float M = (i3 - uyVar.c) - (an.M(12.0f) * uyVar.f);
                    int i4 = this.f + this.h;
                    if (this.y) {
                        i2 = an.M(1.0f);
                    } else {
                        i2 = 0;
                    }
                    canvas.translate(M, i4 - i2);
                } else {
                    zu5Var.getClass();
                    float x = de9.x(12.0f, this.x.c.f, (an.M(15.0f) + this.x.c.c) - ((int) Math.ceil(tyVar.i.d.getLineWidth(0))));
                    int i5 = this.f + this.h;
                    if (this.y) {
                        i = an.M(1.0f);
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
                checkBoxBase.e(this.e - an.M(26.0f), this.f, an.M(20.0f), an.M(20.0f));
                this.H.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(zu5Var, canvas, this, 0);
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
        yx yxVar = this.c;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, yxVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            View view = yn9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(ty tyVar) {
        ty tyVar2 = this.x;
        bz bzVar = this.b;
        if (tyVar2 != tyVar) {
            this.x = tyVar;
            yn9 yn9Var = this.d;
            if (yn9Var != null) {
                removeView(yn9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && bzVar != null) {
                int I = bz.I(pageBlock);
                this.w = I;
                pp9 x = bzVar.x(this, I);
                this.d = (yn9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && bzVar != null) {
            bzVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
