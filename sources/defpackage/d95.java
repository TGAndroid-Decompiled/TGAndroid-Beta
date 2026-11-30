package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class d95 extends ra9 {
    public final lb5 f3;

    public d95(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.f3 = lb5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qb5 qb5Var = (qb5) view;
        lb5 lb5Var = this.f3;
        ua5 ua5Var = lb5Var.J1;
        h95 h95Var = lb5Var.T3;
        if (h95Var.r == null && !lb5Var.D4.k()) {
            qb5Var.setAlpha(1.0f);
            qb5Var.setTranslationX(0.0f);
            qb5Var.setTranslationY(0.0f);
        }
        d95 d95Var = lb5Var.e4;
        qb5Var.getClass();
        d95Var.getClass();
        if (RecyclerView.S(qb5Var) == -1 && qb5Var.getRenderer() != null) {
            return true;
        }
        if (qb5Var.getTranslationY() != 0.0f && qb5Var.getRenderer() != null && qb5Var.getRenderer().c != null) {
            float top = ua5Var.getTop() - getTop();
            float measuredHeight = ua5Var.getMeasuredHeight() + top;
            float f = h95Var.c;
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
