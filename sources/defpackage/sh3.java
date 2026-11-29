package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class sh3 extends u99 {
    public final byte f3;
    public final pj3 g3;

    public sh3(pj3 pj3Var, Context context, byte b) {
        super(context, null);
        this.f3 = b;
        this.g3 = pj3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        switch (this.f3) {
            case 1:
                pj3 pj3Var = this.g3;
                ArrayList arrayList = pj3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    xh3 xh3Var = (xh3) getChildAt(i2);
                    int S = RecyclerView.S(xh3Var);
                    xh3Var.b = S;
                    boolean z2 = true;
                    xh3Var.a = true;
                    if (S == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xh3Var.d = z;
                    if (S != pj3Var.E.size() - 1) {
                        z2 = false;
                    }
                    xh3Var.c = z2;
                    arrayList.add(xh3Var);
                }
                Collections.sort(arrayList, pj3Var.x0);
                while (i < arrayList.size()) {
                    xh3 xh3Var2 = (xh3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(xh3Var2.getX(), xh3Var2.getY());
                    if (xh3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-hm.L(4.0f), -hm.L(4.0f), hm.L(50.0f), hm.L(50.0f), (int) (xh3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(xh3Var2.getScaleX(), xh3Var2.getScaleY(), hm.L(14.0f), xh3Var2.getCy());
                    xh3Var2.draw(canvas2);
                    canvas2.restoreToCount(save);
                    i++;
                    canvas = canvas2;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    pj3 pj3Var = this.g3;
                    if (pj3Var.d0 > 0.2f || pj3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.f3) {
            case 0:
                if (this.g3.Q.contains(view)) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void n0(int i) {
        switch (this.f3) {
            case 1:
                ei5 ei5Var = this.g3.K;
                if (ei5Var != null) {
                    ei5Var.f(true);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.f3) {
            case 0:
                ArrayList arrayList = this.g3.c0;
                super.onLayout(z, i, i2, i3, i4);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((Runnable) arrayList.get(i5)).run();
                }
                arrayList.clear();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
