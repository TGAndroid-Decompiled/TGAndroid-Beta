package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class nd5 extends eg9 {
    public final vf5 g3;

    public nd5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = vf5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ag5 ag5Var = (ag5) view;
        vf5 vf5Var = this.g3;
        ef5 ef5Var = vf5Var.F1;
        rd5 rd5Var = vf5Var.P3;
        if (rd5Var.r == null && !vf5Var.z4.k()) {
            ag5Var.setAlpha(1.0f);
            ag5Var.setTranslationX(0.0f);
            ag5Var.setTranslationY(0.0f);
        }
        nd5 nd5Var = vf5Var.a4;
        ag5Var.getClass();
        nd5Var.getClass();
        if (RecyclerView.T(ag5Var) == -1 && ag5Var.getRenderer() != null) {
            return true;
        }
        if (ag5Var.getTranslationY() != 0.0f && ag5Var.getRenderer() != null && ag5Var.getRenderer().c != null) {
            float top = ef5Var.getTop() - getTop();
            float measuredHeight = ef5Var.getMeasuredHeight() + top;
            float f = rd5Var.c;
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
