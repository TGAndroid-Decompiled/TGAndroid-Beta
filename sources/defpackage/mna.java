package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class mna extends fp9 {
    public final PointF a = new PointF();
    public final nna b;

    public mna(nna nnaVar) {
        this.b = nnaVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        f6b f6bVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        nna nnaVar = this.b;
        ina inaVar = nnaVar.n2;
        hna hnaVar = nnaVar.b2;
        uo9 uo9Var = nnaVar.m1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (c6d.b(hnaVar, uo9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + hnaVar.getMeasuredHeight());
            f = f3;
            width = hnaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (c6d.b(inaVar, uo9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + inaVar.getMeasuredHeight() + cn.M(12.0f));
        }
        if (height < f2 && (f6bVar = hnaVar.P) != null) {
            float height2 = (f2 - height) / f6bVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            hnaVar.P.draw(canvas);
            canvas.restore();
        }
    }
}
