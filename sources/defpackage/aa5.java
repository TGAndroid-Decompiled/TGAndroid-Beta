package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class aa5 extends qb9 {
    public final jc5 f3;

    public aa5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.f3 = jc5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        oc5 oc5Var = (oc5) view;
        jc5 jc5Var = this.f3;
        rb5 rb5Var = jc5Var.F1;
        ea5 ea5Var = jc5Var.P3;
        if (ea5Var.r == null && !jc5Var.z4.k()) {
            oc5Var.setAlpha(1.0f);
            oc5Var.setTranslationX(0.0f);
            oc5Var.setTranslationY(0.0f);
        }
        aa5 aa5Var = jc5Var.a4;
        oc5Var.getClass();
        aa5Var.getClass();
        if (RecyclerView.S(oc5Var) == -1 && oc5Var.getRenderer() != null) {
            return true;
        }
        if (oc5Var.getTranslationY() != 0.0f && oc5Var.getRenderer() != null && oc5Var.getRenderer().c != null) {
            float top = rb5Var.getTop() - getTop();
            float measuredHeight = rb5Var.getMeasuredHeight() + top;
            float f = ea5Var.c;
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
