package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class k7a extends x99 {
    public final PointF a = new PointF();
    public final l7a b;

    public k7a(l7a l7aVar) {
        this.b = l7aVar;
    }

    @Override
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        float f;
        vs8 vs8Var;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        l7a l7aVar = this.b;
        g7a g7aVar = l7aVar.o2;
        f7a f7aVar = l7aVar.c2;
        l99 l99Var = l7aVar.n1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (plc.b(f7aVar, l99Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + f7aVar.getMeasuredHeight());
            f = f3;
            width = f7aVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (plc.b(g7aVar, l99Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + g7aVar.getMeasuredHeight() + gl.M(12.0f));
        }
        if (height < f2 && (vs8Var = f7aVar.M) != null) {
            float height2 = (f2 - height) / vs8Var.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            f7aVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
