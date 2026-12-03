package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class kaa extends zc9 {
    public final PointF a = new PointF();
    public final laa b;

    public kaa(laa laaVar) {
        this.b = laaVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        jsa jsaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        laa laaVar = this.b;
        gaa gaaVar = laaVar.k2;
        faa faaVar = laaVar.Y1;
        mc9 mc9Var = laaVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (zoc.b(faaVar, mc9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + faaVar.getMeasuredHeight());
            f = f3;
            width = faaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (zoc.b(gaaVar, mc9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + gaaVar.getMeasuredHeight() + pl.M(12.0f));
        }
        if (height < f2 && (jsaVar = faaVar.M) != null) {
            float height2 = (f2 - height) / jsaVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            faaVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
