package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class mma extends fo9 {
    public final PointF a = new PointF();
    public final nma b;

    public mma(nma nmaVar) {
        this.b = nmaVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        g5b g5bVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        nma nmaVar = this.b;
        ima imaVar = nmaVar.n2;
        hma hmaVar = nmaVar.b2;
        un9 un9Var = nmaVar.m1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (r4d.b(hmaVar, un9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + hmaVar.getMeasuredHeight());
            f = f3;
            width = hmaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (r4d.b(imaVar, un9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + imaVar.getMeasuredHeight() + cn.M(12.0f));
        }
        if (height < f2 && (g5bVar = hmaVar.P) != null) {
            float height2 = (f2 - height) / g5bVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            hmaVar.P.draw(canvas);
            canvas.restore();
        }
    }
}
