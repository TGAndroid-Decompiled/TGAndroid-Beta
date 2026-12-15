package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class pd5 extends gg9 {
    public final xf5 g3;

    public pd5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = xf5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cg5 cg5Var = (cg5) view;
        xf5 xf5Var = this.g3;
        gf5 gf5Var = xf5Var.F1;
        td5 td5Var = xf5Var.P3;
        if (td5Var.r == null && !xf5Var.z4.k()) {
            cg5Var.setAlpha(1.0f);
            cg5Var.setTranslationX(0.0f);
            cg5Var.setTranslationY(0.0f);
        }
        pd5 pd5Var = xf5Var.a4;
        cg5Var.getClass();
        pd5Var.getClass();
        if (RecyclerView.T(cg5Var) == -1 && cg5Var.getRenderer() != null) {
            return true;
        }
        if (cg5Var.getTranslationY() != 0.0f && cg5Var.getRenderer() != null && cg5Var.getRenderer().c != null) {
            float top = gf5Var.getTop() - getTop();
            float measuredHeight = gf5Var.getMeasuredHeight() + top;
            float f = td5Var.c;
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
