package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class pj5 extends uo9 {
    public final yl5 i3;

    public pj5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.i3 = yl5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dm5 dm5Var = (dm5) view;
        yl5 yl5Var = this.i3;
        hl5 hl5Var = yl5Var.I1;
        tj5 tj5Var = yl5Var.S3;
        if (tj5Var.r == null && !yl5Var.C4.k()) {
            dm5Var.setAlpha(1.0f);
            dm5Var.setTranslationX(0.0f);
            dm5Var.setTranslationY(0.0f);
        }
        pj5 pj5Var = yl5Var.d4;
        dm5Var.getClass();
        pj5Var.getClass();
        if (RecyclerView.U(dm5Var) == -1 && dm5Var.getRenderer() != null) {
            return true;
        }
        if (dm5Var.getTranslationY() != 0.0f && dm5Var.getRenderer() != null && dm5Var.getRenderer().c != null) {
            float top = hl5Var.getTop() - getTop();
            float measuredHeight = hl5Var.getMeasuredHeight() + top;
            float f = tj5Var.c;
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
