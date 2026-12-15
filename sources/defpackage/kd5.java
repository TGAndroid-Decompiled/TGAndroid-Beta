package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class kd5 extends ag9 {
    public final sf5 g3;

    public kd5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = sf5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xf5 xf5Var = (xf5) view;
        sf5 sf5Var = this.g3;
        bf5 bf5Var = sf5Var.F1;
        od5 od5Var = sf5Var.P3;
        if (od5Var.r == null && !sf5Var.z4.k()) {
            xf5Var.setAlpha(1.0f);
            xf5Var.setTranslationX(0.0f);
            xf5Var.setTranslationY(0.0f);
        }
        kd5 kd5Var = sf5Var.a4;
        xf5Var.getClass();
        kd5Var.getClass();
        if (RecyclerView.T(xf5Var) == -1 && xf5Var.getRenderer() != null) {
            return true;
        }
        if (xf5Var.getTranslationY() != 0.0f && xf5Var.getRenderer() != null && xf5Var.getRenderer().c != null) {
            float top = bf5Var.getTop() - getTop();
            float measuredHeight = bf5Var.getMeasuredHeight() + top;
            float f = od5Var.c;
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
