package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class r9a extends ec9 {
    public final PointF a = new PointF();
    public final s9a b;

    public r9a(s9a s9aVar) {
        this.b = s9aVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        ev8 ev8Var;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        s9a s9aVar = this.b;
        n9a n9aVar = s9aVar.k2;
        m9a m9aVar = s9aVar.Y1;
        qb9 qb9Var = s9aVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (xnc.b(m9aVar, qb9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + m9aVar.getMeasuredHeight());
            f = f3;
            width = m9aVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (xnc.b(n9aVar, qb9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + n9aVar.getMeasuredHeight() + gl.M(12.0f));
        }
        if (height < f2 && (ev8Var = m9aVar.M) != null) {
            float height2 = (f2 - height) / ev8Var.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            m9aVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
