package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class ua5 extends lc9 {
    public final dd5 f3;

    public ua5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.f3 = dd5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        id5 id5Var = (id5) view;
        dd5 dd5Var = this.f3;
        lc5 lc5Var = dd5Var.F1;
        ya5 ya5Var = dd5Var.P3;
        if (ya5Var.r == null && !dd5Var.z4.k()) {
            id5Var.setAlpha(1.0f);
            id5Var.setTranslationX(0.0f);
            id5Var.setTranslationY(0.0f);
        }
        ua5 ua5Var = dd5Var.a4;
        id5Var.getClass();
        ua5Var.getClass();
        if (RecyclerView.S(id5Var) == -1 && id5Var.getRenderer() != null) {
            return true;
        }
        if (id5Var.getTranslationY() != 0.0f && id5Var.getRenderer() != null && id5Var.getRenderer().c != null) {
            float top = lc5Var.getTop() - getTop();
            float measuredHeight = lc5Var.getMeasuredHeight() + top;
            float f = ya5Var.c;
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
