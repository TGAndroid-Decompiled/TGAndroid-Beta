package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class u85 extends u99 {
    public final db5 f3;

    public u85(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.f3 = db5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ib5 ib5Var = (ib5) view;
        db5 db5Var = this.f3;
        la5 la5Var = db5Var.J1;
        y85 y85Var = db5Var.T3;
        if (y85Var.r == null && !db5Var.D4.k()) {
            ib5Var.setAlpha(1.0f);
            ib5Var.setTranslationX(0.0f);
            ib5Var.setTranslationY(0.0f);
        }
        u85 u85Var = db5Var.e4;
        ib5Var.getClass();
        u85Var.getClass();
        if (RecyclerView.S(ib5Var) == -1 && ib5Var.getRenderer() != null) {
            return true;
        }
        if (ib5Var.getTranslationY() != 0.0f && ib5Var.getRenderer() != null && ib5Var.getRenderer().c != null) {
            float top = la5Var.getTop() - getTop();
            float measuredHeight = la5Var.getMeasuredHeight() + top;
            float f = y85Var.c;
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
