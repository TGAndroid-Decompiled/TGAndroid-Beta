package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class va5 extends mc9 {
    public final ed5 f3;

    public va5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.f3 = ed5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jd5 jd5Var = (jd5) view;
        ed5 ed5Var = this.f3;
        mc5 mc5Var = ed5Var.F1;
        za5 za5Var = ed5Var.P3;
        if (za5Var.r == null && !ed5Var.z4.k()) {
            jd5Var.setAlpha(1.0f);
            jd5Var.setTranslationX(0.0f);
            jd5Var.setTranslationY(0.0f);
        }
        va5 va5Var = ed5Var.a4;
        jd5Var.getClass();
        va5Var.getClass();
        if (RecyclerView.S(jd5Var) == -1 && jd5Var.getRenderer() != null) {
            return true;
        }
        if (jd5Var.getTranslationY() != 0.0f && jd5Var.getRenderer() != null && jd5Var.getRenderer().c != null) {
            float top = mc5Var.getTop() - getTop();
            float measuredHeight = mc5Var.getMeasuredHeight() + top;
            float f = za5Var.c;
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
