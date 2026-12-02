package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class hi3 extends mc9 {
    public final byte f3;
    public final gk3 g3;

    public hi3(gk3 gk3Var, Context context, byte b) {
        super(context, null);
        this.f3 = b;
        this.g3 = gk3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        switch (this.f3) {
            case 1:
                gk3 gk3Var = this.g3;
                ArrayList arrayList = gk3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    mi3 mi3Var = (mi3) getChildAt(i2);
                    int S = RecyclerView.S(mi3Var);
                    mi3Var.b = S;
                    boolean z2 = true;
                    mi3Var.a = true;
                    if (S == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mi3Var.d = z;
                    if (S != gk3Var.E.size() - 1) {
                        z2 = false;
                    }
                    mi3Var.c = z2;
                    arrayList.add(mi3Var);
                }
                Collections.sort(arrayList, gk3Var.x0);
                while (i < arrayList.size()) {
                    mi3 mi3Var2 = (mi3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(mi3Var2.getX(), mi3Var2.getY());
                    if (mi3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-ol.M(4.0f), -ol.M(4.0f), ol.M(50.0f), ol.M(50.0f), (int) (mi3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(mi3Var2.getScaleX(), mi3Var2.getScaleY(), ol.M(14.0f), mi3Var2.getCy());
                    mi3Var2.draw(canvas2);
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
                    gk3 gk3Var = this.g3;
                    if (gk3Var.d0 > 0.2f || gk3Var.getAlpha() == 0.0f) {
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
    public final void o0(int i) {
        switch (this.f3) {
            case 1:
                fk5 fk5Var = this.g3.K;
                if (fk5Var != null) {
                    fk5Var.f(true);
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
