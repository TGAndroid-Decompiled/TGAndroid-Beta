package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class cda extends uf9 {
    public final PointF a = new PointF();
    public final dda b;

    public cda(dda ddaVar) {
        this.b = ddaVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        wua wuaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        dda ddaVar = this.b;
        yca ycaVar = ddaVar.n2;
        xca xcaVar = ddaVar.b2;
        kf9 kf9Var = ddaVar.m1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (wff.b(xcaVar, kf9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + xcaVar.getMeasuredHeight());
            f = f3;
            width = xcaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (wff.b(ycaVar, kf9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + ycaVar.getMeasuredHeight() + nm.M(12.0f));
        }
        if (height < f2 && (wuaVar = xcaVar.P) != null) {
            float height2 = (f2 - height) / wuaVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            xcaVar.P.draw(canvas);
            canvas.restore();
        }
    }
}
