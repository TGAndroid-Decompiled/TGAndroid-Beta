package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class kb5 extends ce9 {
    public final td5 g3;

    public kb5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = td5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd5 yd5Var = (yd5) view;
        td5 td5Var = this.g3;
        bd5 bd5Var = td5Var.F1;
        ob5 ob5Var = td5Var.P3;
        if (ob5Var.r == null && !td5Var.z4.k()) {
            yd5Var.setAlpha(1.0f);
            yd5Var.setTranslationX(0.0f);
            yd5Var.setTranslationY(0.0f);
        }
        kb5 kb5Var = td5Var.a4;
        yd5Var.getClass();
        kb5Var.getClass();
        if (RecyclerView.S(yd5Var) == -1 && yd5Var.getRenderer() != null) {
            return true;
        }
        if (yd5Var.getTranslationY() != 0.0f && yd5Var.getRenderer() != null && yd5Var.getRenderer().c != null) {
            float top = bd5Var.getTop() - getTop();
            float measuredHeight = bd5Var.getMeasuredHeight() + top;
            float f = ob5Var.c;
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
