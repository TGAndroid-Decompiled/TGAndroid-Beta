package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class uda extends lg9 {
    public final PointF a = new PointF();
    public final vda b;

    public uda(vda vdaVar) {
        this.b = vdaVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        gwa gwaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        vda vdaVar = this.b;
        qda qdaVar = vdaVar.k2;
        pda pdaVar = vdaVar.Y1;
        ag9 ag9Var = vdaVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (ysc.b(pdaVar, ag9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + pdaVar.getMeasuredHeight());
            f = f3;
            width = pdaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (ysc.b(qdaVar, ag9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + qdaVar.getMeasuredHeight() + bm.M(12.0f));
        }
        if (height < f2 && (gwaVar = pdaVar.M) != null) {
            float height2 = (f2 - height) / gwaVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            pdaVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
