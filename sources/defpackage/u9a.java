package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class u9a extends hc9 {
    public final PointF a = new PointF();
    public final v9a b;

    public u9a(v9a v9aVar) {
        this.b = v9aVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        hv8 hv8Var;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        v9a v9aVar = this.b;
        q9a q9aVar = v9aVar.k2;
        p9a p9aVar = v9aVar.Y1;
        tb9 tb9Var = v9aVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (aoc.b(p9aVar, tb9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + p9aVar.getMeasuredHeight());
            f = f3;
            width = p9aVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (aoc.b(q9aVar, tb9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + q9aVar.getMeasuredHeight() + gl.M(12.0f));
        }
        if (height < f2 && (hv8Var = p9aVar.M) != null) {
            float height2 = (f2 - height) / hv8Var.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            p9aVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
