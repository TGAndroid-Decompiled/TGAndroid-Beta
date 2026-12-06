package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class dca extends oe9 {
    public final PointF a = new PointF();
    public final eca b;

    public dca(eca ecaVar) {
        this.b = ecaVar;
    }

    @Override
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        float f;
        hua huaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        eca ecaVar = this.b;
        zba zbaVar = ecaVar.k2;
        yba ybaVar = ecaVar.Y1;
        ce9 ce9Var = ecaVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (wqc.b(ybaVar, ce9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + ybaVar.getMeasuredHeight());
            f = f3;
            width = ybaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (wqc.b(zbaVar, ce9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + zbaVar.getMeasuredHeight() + ul.M(12.0f));
        }
        if (height < f2 && (huaVar = ybaVar.M) != null) {
            float height2 = (f2 - height) / huaVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            ybaVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
