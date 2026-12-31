package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class ci3 extends rb9 {
    public final byte i3;
    public final bk3 j3;

    public ci3(bk3 bk3Var, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.j3 = bk3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        switch (this.i3) {
            case 1:
                bk3 bk3Var = this.j3;
                ArrayList arrayList = bk3Var.T;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    ii3 ii3Var = (ii3) getChildAt(i2);
                    int U = RecyclerView.U(ii3Var);
                    ii3Var.b = U;
                    boolean z2 = true;
                    ii3Var.a = true;
                    if (U == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ii3Var.d = z;
                    if (U != bk3Var.H.size() - 1) {
                        z2 = false;
                    }
                    ii3Var.c = z2;
                    arrayList.add(ii3Var);
                }
                Collections.sort(arrayList, bk3Var.A0);
                while (i < arrayList.size()) {
                    ii3 ii3Var2 = (ii3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(ii3Var2.getX(), ii3Var2.getY());
                    if (ii3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-pm.M(4.0f), -pm.M(4.0f), pm.M(50.0f), pm.M(50.0f), (int) (ii3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(ii3Var2.getScaleX(), ii3Var2.getScaleY(), pm.M(14.0f), ii3Var2.getCy());
                    ii3Var2.draw(canvas2);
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
        switch (this.i3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    bk3 bk3Var = this.j3;
                    if (bk3Var.g0 > 0.2f || bk3Var.getAlpha() == 0.0f) {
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
        switch (this.i3) {
            case 0:
                if (this.j3.T.contains(view)) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 0:
                ArrayList arrayList = this.j3.f0;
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
        switch (this.i3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void q0(int i) {
        switch (this.i3) {
            case 1:
                wj5 wj5Var = this.j3.N;
                if (wj5Var != null) {
                    wj5Var.f(true);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
