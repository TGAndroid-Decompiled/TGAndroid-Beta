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
import org.telegram.ui.l;
public final class gw extends ViewGroup implements xje, mx {
    public CheckBoxBase H;
    public final mp5 a;
    public final my b;
    public kx c;
    public mg9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public ey x;
    public boolean y;

    public gw(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.a = mp5Var;
        this.b = myVar;
        setWillNotDraw(false);
    }

    public final int a() {
        kx kxVar;
        ey eyVar = this.x;
        if (eyVar != null) {
            kxVar = eyVar.i;
        } else {
            kxVar = null;
        }
        if (kxVar == null) {
            return 0;
        }
        mp5 mp5Var = this.a;
        my myVar = this.b;
        if (myVar != null && myVar.K) {
            int i = nu8.i(mp5Var, 15.0f, getMeasuredWidth());
            fy fyVar = this.x.c;
            return (i - fyVar.c) - (nm.M(12.0f) * fyVar.f);
        }
        mp5Var.getClass();
        return y69.x(12.0f, this.x.c.f, (nm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(kxVar.d.getLineWidth(0))));
    }

    @Override
    public int getBoundLeft() {
        int i;
        int boundLeft;
        this.a.getClass();
        int M = nm.M(18.0f);
        if (this.H != null) {
            i = Math.min(Integer.MAX_VALUE, (this.e - nm.M(26.0f)) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        ey eyVar = this.x;
        if (eyVar != null && eyVar.i != null) {
            i = Math.min(i, (this.x.i.m() + a()) - M);
        }
        kx kxVar = this.c;
        if (kxVar != null) {
            i = Math.min(i, (kxVar.m() + kxVar.s) - M);
        }
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            View view = mg9Var.a;
            if ((view instanceof mx) && (boundLeft = ((mx) view).getBoundLeft()) != -1) {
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
        int M = nm.M(18.0f);
        ey eyVar = this.x;
        if (eyVar != null && eyVar.i != null) {
            i = Math.max(Integer.MIN_VALUE, this.x.i.n() + a() + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        kx kxVar = this.c;
        if (kxVar != null) {
            i = Math.max(i, kxVar.n() + kxVar.s + M);
        }
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            View view = mg9Var.a;
            if ((view instanceof mx) && (boundRight = ((mx) view).getBoundRight()) != -1) {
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
        kx kxVar = this.c;
        if (kxVar != null) {
            return nu8.D(this.a, 18.0f, kxVar.o() + kxVar.s);
        }
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            View view = mg9Var.a;
            if ((view instanceof mx) && (lastLineBoundRight = ((mx) view).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public int getMinWidth() {
        return nu8.a(this);
    }

    @Override
    public final void h(ArrayList arrayList) {
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            View view = mg9Var.a;
            if (view instanceof xje) {
                ((xje) view).h(arrayList);
            }
        }
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            mg9Var.a.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ey eyVar;
        int i;
        int i2;
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            kx kxVar = this.x.i;
            mp5 mp5Var = this.a;
            if (kxVar != null) {
                canvas.save();
                my myVar = this.b;
                if (myVar != null && myVar.K) {
                    int i3 = nu8.i(mp5Var, 15.0f, measuredWidth);
                    fy fyVar = this.x.c;
                    float M = (i3 - fyVar.c) - (nm.M(12.0f) * fyVar.f);
                    int i4 = this.f + this.h;
                    if (this.y) {
                        i2 = nm.M(1.0f);
                    } else {
                        i2 = 0;
                    }
                    canvas.translate(M, i4 - i2);
                } else {
                    mp5Var.getClass();
                    float x = y69.x(12.0f, this.x.c.f, (nm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(eyVar.i.d.getLineWidth(0))));
                    int i5 = this.f + this.h;
                    if (this.y) {
                        i = nm.M(1.0f);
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
                checkBoxBase.e(this.e - nm.M(26.0f), this.f, nm.M(20.0f), nm.M(20.0f));
                this.H.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                l.s(mp5Var, canvas, this, 0);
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
        kx kxVar = this.c;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.g(this.a, this.b, kxVar));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mg9 mg9Var = this.d;
        if (mg9Var != null) {
            View view = mg9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (l.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(ey eyVar) {
        ey eyVar2 = this.x;
        my myVar = this.b;
        if (eyVar2 != eyVar) {
            this.x = eyVar;
            mg9 mg9Var = this.d;
            if (mg9Var != null) {
                removeView(mg9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && myVar != null) {
                int I = my.I(pageBlock);
                this.w = I;
                ci9 x = myVar.x(this, I);
                this.d = (mg9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && myVar != null) {
            myVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
