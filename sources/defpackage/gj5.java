package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class gj5 extends oo9 {
    public final pl5 i3;

    public gj5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.i3 = pl5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ul5 ul5Var = (ul5) view;
        pl5 pl5Var = this.i3;
        yk5 yk5Var = pl5Var.I1;
        kj5 kj5Var = pl5Var.S3;
        if (kj5Var.r == null && !pl5Var.C4.k()) {
            ul5Var.setAlpha(1.0f);
            ul5Var.setTranslationX(0.0f);
            ul5Var.setTranslationY(0.0f);
        }
        gj5 gj5Var = pl5Var.d4;
        ul5Var.getClass();
        gj5Var.getClass();
        if (RecyclerView.U(ul5Var) == -1 && ul5Var.getRenderer() != null) {
            return true;
        }
        if (ul5Var.getTranslationY() != 0.0f && ul5Var.getRenderer() != null && ul5Var.getRenderer().c != null) {
            float top = yk5Var.getTop() - getTop();
            float measuredHeight = yk5Var.getMeasuredHeight() + top;
            float f = kj5Var.c;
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
