package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
public final class vg3 extends ra9 {
    public final byte f3;
    public final ui3 g3;

    public vg3(ui3 ui3Var, Context context, byte b) {
        super(context, null);
        this.f3 = b;
        this.g3 = ui3Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        switch (this.f3) {
            case 1:
                ui3 ui3Var = this.g3;
                ArrayList arrayList = ui3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    ah3 ah3Var = (ah3) getChildAt(i2);
                    int S = RecyclerView.S(ah3Var);
                    ah3Var.b = S;
                    boolean z2 = true;
                    ah3Var.a = true;
                    if (S == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ah3Var.d = z;
                    if (S != ui3Var.E.size() - 1) {
                        z2 = false;
                    }
                    ah3Var.c = z2;
                    arrayList.add(ah3Var);
                }
                Collections.sort(arrayList, ui3Var.x0);
                while (i < arrayList.size()) {
                    ah3 ah3Var2 = (ah3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(ah3Var2.getX(), ah3Var2.getY());
                    if (ah3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-hl.M(4.0f), -hl.M(4.0f), hl.M(50.0f), hl.M(50.0f), (int) (ah3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(ah3Var2.getScaleX(), ah3Var2.getScaleY(), hl.M(14.0f), ah3Var2.getCy());
                    ah3Var2.draw(canvas2);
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
                    ui3 ui3Var = this.g3;
                    if (ui3Var.d0 > 0.2f || ui3Var.getAlpha() == 0.0f) {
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
                ni5 ni5Var = this.g3.K;
                if (ni5Var != null) {
                    ni5Var.f(true);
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
