package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;
public final class aea extends rg9 {
    public final PointF a = new PointF();
    public final bea b;

    public aea(bea beaVar) {
        this.b = beaVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        mwa mwaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        bea beaVar = this.b;
        wda wdaVar = beaVar.k2;
        vda vdaVar = beaVar.Y1;
        gg9 gg9Var = beaVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (ktc.b(vdaVar, gg9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + vdaVar.getMeasuredHeight());
            f = f3;
            width = vdaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (ktc.b(wdaVar, gg9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + wdaVar.getMeasuredHeight() + bm.M(12.0f));
        }
        if (height < f2 && (mwaVar = vdaVar.M) != null) {
            float height2 = (f2 - height) / mwaVar.getHeight();
            canvas.save();
            canvas.clipRect(f, height, width, f2);
            canvas.translate(f, height);
            canvas.scale(height2, height2);
            vdaVar.M.draw(canvas);
            canvas.restore();
        }
    }
}
