package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class ti3 extends hf9 {
    public final byte g3;
    public final qk3 h3;

    public ti3(qk3 qk3Var, Context context, byte b) {
        super(context, null);
        this.g3 = b;
        this.h3 = qk3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        switch (this.g3) {
            case 1:
                qk3 qk3Var = this.h3;
                ArrayList arrayList = qk3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    yi3 yi3Var = (yi3) getChildAt(i2);
                    int S = RecyclerView.S(yi3Var);
                    yi3Var.b = S;
                    boolean z2 = true;
                    yi3Var.a = true;
                    if (S == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yi3Var.d = z;
                    if (S != qk3Var.E.size() - 1) {
                        z2 = false;
                    }
                    yi3Var.c = z2;
                    arrayList.add(yi3Var);
                }
                Collections.sort(arrayList, qk3Var.x0);
                while (i < arrayList.size()) {
                    yi3 yi3Var2 = (yi3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(yi3Var2.getX(), yi3Var2.getY());
                    if (yi3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-bm.M(4.0f), -bm.M(4.0f), bm.M(50.0f), bm.M(50.0f), (int) (yi3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(yi3Var2.getScaleX(), yi3Var2.getScaleY(), bm.M(14.0f), yi3Var2.getCy());
                    yi3Var2.draw(canvas2);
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
        switch (this.g3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    qk3 qk3Var = this.h3;
                    if (qk3Var.d0 > 0.2f || qk3Var.getAlpha() == 0.0f) {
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
        switch (this.g3) {
            case 0:
                if (this.h3.Q.contains(view)) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void o0(int i) {
        switch (this.g3) {
            case 1:
                yl5 yl5Var = this.h3.K;
                if (yl5Var != null) {
                    yl5Var.f(true);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.g3) {
            case 0:
                ArrayList arrayList = this.h3.c0;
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
        switch (this.g3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
