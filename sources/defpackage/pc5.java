package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class pc5 extends hf9 {
    public final xe5 g3;

    public pc5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = xe5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cf5 cf5Var = (cf5) view;
        xe5 xe5Var = this.g3;
        ge5 ge5Var = xe5Var.F1;
        tc5 tc5Var = xe5Var.P3;
        if (tc5Var.r == null && !xe5Var.z4.k()) {
            cf5Var.setAlpha(1.0f);
            cf5Var.setTranslationX(0.0f);
            cf5Var.setTranslationY(0.0f);
        }
        pc5 pc5Var = xe5Var.a4;
        cf5Var.getClass();
        pc5Var.getClass();
        if (RecyclerView.S(cf5Var) == -1 && cf5Var.getRenderer() != null) {
            return true;
        }
        if (cf5Var.getTranslationY() != 0.0f && cf5Var.getRenderer() != null && cf5Var.getRenderer().c != null) {
            float top = ge5Var.getTop() - getTop();
            float measuredHeight = ge5Var.getMeasuredHeight() + top;
            float f = tc5Var.c;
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
