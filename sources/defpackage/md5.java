package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class md5 extends dg9 {
    public final uf5 g3;

    public md5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = uf5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zf5 zf5Var = (zf5) view;
        uf5 uf5Var = this.g3;
        df5 df5Var = uf5Var.F1;
        qd5 qd5Var = uf5Var.P3;
        if (qd5Var.r == null && !uf5Var.z4.k()) {
            zf5Var.setAlpha(1.0f);
            zf5Var.setTranslationX(0.0f);
            zf5Var.setTranslationY(0.0f);
        }
        md5 md5Var = uf5Var.a4;
        zf5Var.getClass();
        md5Var.getClass();
        if (RecyclerView.T(zf5Var) == -1 && zf5Var.getRenderer() != null) {
            return true;
        }
        if (zf5Var.getTranslationY() != 0.0f && zf5Var.getRenderer() != null && zf5Var.getRenderer().c != null) {
            float top = df5Var.getTop() - getTop();
            float measuredHeight = df5Var.getMeasuredHeight() + top;
            float f = qd5Var.c;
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
