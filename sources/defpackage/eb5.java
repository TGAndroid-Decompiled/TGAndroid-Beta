package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class eb5 extends td9 {
    public final nd5 f3;

    public eb5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.f3 = nd5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        sd5 sd5Var = (sd5) view;
        nd5 nd5Var = this.f3;
        vc5 vc5Var = nd5Var.F1;
        ib5 ib5Var = nd5Var.P3;
        if (ib5Var.r == null && !nd5Var.z4.k()) {
            sd5Var.setAlpha(1.0f);
            sd5Var.setTranslationX(0.0f);
            sd5Var.setTranslationY(0.0f);
        }
        eb5 eb5Var = nd5Var.a4;
        sd5Var.getClass();
        eb5Var.getClass();
        if (RecyclerView.S(sd5Var) == -1 && sd5Var.getRenderer() != null) {
            return true;
        }
        if (sd5Var.getTranslationY() != 0.0f && sd5Var.getRenderer() != null && sd5Var.getRenderer().c != null) {
            float top = vc5Var.getTop() - getTop();
            float measuredHeight = vc5Var.getMeasuredHeight() + top;
            float f = ib5Var.c;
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
