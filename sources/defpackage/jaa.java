package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class jaa extends yc9 {
    public final PointF a = new PointF();
    public final kaa b;

    public jaa(kaa kaaVar) {
        this.b = kaaVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        isa isaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        kaa kaaVar = this.b;
        faa faaVar = kaaVar.k2;
        eaa eaaVar = kaaVar.Y1;
        lc9 lc9Var = kaaVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (yoc.b(eaaVar, lc9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + eaaVar.getMeasuredHeight());
            f = f3;
            width = eaaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (yoc.b(faaVar, lc9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + faaVar.getMeasuredHeight() + ol.M(12.0f));
        }
        if (height < f2 && (isaVar = eaaVar.M) != null) {
            float height2 = (f2 - height) / isaVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            eaaVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
