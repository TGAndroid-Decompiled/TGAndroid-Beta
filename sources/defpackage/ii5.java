package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class ii5 extends bn9 {
    public final rk5 j3;

    public ii5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.j3 = rk5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wk5 wk5Var = (wk5) view;
        rk5 rk5Var = this.j3;
        zj5 zj5Var = rk5Var.I1;
        mi5 mi5Var = rk5Var.S3;
        if (mi5Var.r == null && !rk5Var.C4.k()) {
            wk5Var.setAlpha(1.0f);
            wk5Var.setTranslationX(0.0f);
            wk5Var.setTranslationY(0.0f);
        }
        ii5 ii5Var = rk5Var.d4;
        wk5Var.getClass();
        ii5Var.getClass();
        if (RecyclerView.U(wk5Var) == -1 && wk5Var.getRenderer() != null) {
            return true;
        }
        if (wk5Var.getTranslationY() != 0.0f && wk5Var.getRenderer() != null && wk5Var.getRenderer().c != null) {
            float top = zj5Var.getTop() - getTop();
            float measuredHeight = zj5Var.getMeasuredHeight() + top;
            float f = mi5Var.c;
            canvas.save();
            float f2 = 1.0f - f;
            canvas.clipRect(0.0f, top * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
