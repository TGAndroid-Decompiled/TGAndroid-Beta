package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class qca extends jf9 {
    public final PointF a = new PointF();
    public final rca b;

    public qca(rca rcaVar) {
        this.b = rcaVar;
    }

    @Override
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        float f;
        yua yuaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        rca rcaVar = this.b;
        mca mcaVar = rcaVar.k2;
        lca lcaVar = rcaVar.Y1;
        ye9 ye9Var = rcaVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (frc.b(lcaVar, ye9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + lcaVar.getMeasuredHeight());
            f = f3;
            width = lcaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (frc.b(mcaVar, ye9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + mcaVar.getMeasuredHeight() + am.M(12.0f));
        }
        if (height < f2 && (yuaVar = lcaVar.M) != null) {
            float height2 = (f2 - height) / yuaVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            lcaVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
