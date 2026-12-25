package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class lj5 extends un9 {
    public final ul5 i3;

    public lj5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.i3 = ul5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zl5 zl5Var = (zl5) view;
        ul5 ul5Var = this.i3;
        dl5 dl5Var = ul5Var.I1;
        pj5 pj5Var = ul5Var.S3;
        if (pj5Var.r == null && !ul5Var.C4.k()) {
            zl5Var.setAlpha(1.0f);
            zl5Var.setTranslationX(0.0f);
            zl5Var.setTranslationY(0.0f);
        }
        lj5 lj5Var = ul5Var.d4;
        zl5Var.getClass();
        lj5Var.getClass();
        if (RecyclerView.U(zl5Var) == -1 && zl5Var.getRenderer() != null) {
            return true;
        }
        if (zl5Var.getTranslationY() != 0.0f && zl5Var.getRenderer() != null && zl5Var.getRenderer().c != null) {
            float top = dl5Var.getTop() - getTop();
            float measuredHeight = dl5Var.getMeasuredHeight() + top;
            float f = pj5Var.c;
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
