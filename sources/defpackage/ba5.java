package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class ba5 extends tb9 {
    public final jc5 f3;

    public ba5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.f3 = jc5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pc5 pc5Var = (pc5) view;
        jc5 jc5Var = this.f3;
        sb5 sb5Var = jc5Var.F1;
        fa5 fa5Var = jc5Var.P3;
        if (fa5Var.r == null && !jc5Var.z4.k()) {
            pc5Var.setAlpha(1.0f);
            pc5Var.setTranslationX(0.0f);
            pc5Var.setTranslationY(0.0f);
        }
        ba5 ba5Var = jc5Var.a4;
        pc5Var.getClass();
        ba5Var.getClass();
        if (RecyclerView.S(pc5Var) == -1 && pc5Var.getRenderer() != null) {
            return true;
        }
        if (pc5Var.getTranslationY() != 0.0f && pc5Var.getRenderer() != null && pc5Var.getRenderer().c != null) {
            float top = sb5Var.getTop() - getTop();
            float measuredHeight = sb5Var.getMeasuredHeight() + top;
            float f = fa5Var.c;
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
