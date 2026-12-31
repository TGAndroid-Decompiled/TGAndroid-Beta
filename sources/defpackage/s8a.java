package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class s8a extends bc9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public s8a(t8a t8aVar) {
        this.a = (byte) 0;
        this.c = t8aVar;
        this.b = new PointF();
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, oc9 oc9Var) {
        int i;
        switch (this.a) {
            case 1:
                vja vjaVar = (vja) this.b;
                int i2 = 0;
                if (vjaVar.h.getAdapter() == ((tla) this.c).H) {
                    int U = RecyclerView.U(view);
                    rect.left = 0;
                    rect.bottom = 0;
                    wja wjaVar = vjaVar.s;
                    wjaVar.z1();
                    if (U <= wjaVar.U) {
                        rect.top = 0;
                    } else {
                        rect.top = pm.M(2.0f);
                    }
                    if (!vjaVar.s.C1(U)) {
                        i2 = pm.M(2.0f);
                    }
                    rect.right = i2;
                    return;
                } else if (view instanceof wla) {
                    vjaVar.f((wla) view);
                    if (tla.s0(vjaVar)) {
                        i = vjaVar.N.b;
                    } else {
                        i = 0;
                    }
                    rect.set(0, 0, i, i);
                    return;
                } else {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    return;
                }
            default:
                super.d(rect, view, recyclerView, oc9Var);
                return;
        }
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        zpa zpaVar;
        switch (this.a) {
            case 0:
                float height = recyclerView.getHeight();
                float width = recyclerView.getWidth();
                t8a t8aVar = (t8a) this.c;
                p8a p8aVar = t8aVar.n2;
                o8a o8aVar = t8aVar.b2;
                rb9 rb9Var = t8aVar.m1;
                PointF pointF = (PointF) this.b;
                float f2 = 0.0f;
                if (xrf.b(o8aVar, rb9Var, pointF)) {
                    float f3 = pointF.x;
                    height = Math.min(height, pointF.y);
                    f2 = Math.max(0.0f, pointF.y + o8aVar.getMeasuredHeight());
                    f = f3;
                    width = o8aVar.getMeasuredWidth() + f3;
                } else {
                    f = 0.0f;
                }
                if (xrf.b(p8aVar, rb9Var, pointF)) {
                    height = Math.min(height, pointF.y);
                    f2 = Math.max(f2, pointF.y + p8aVar.getMeasuredHeight() + pm.M(12.0f));
                }
                if (height < f2 && (zpaVar = o8aVar.P) != null) {
                    float height2 = (f2 - height) / zpaVar.getHeight();
                    canvas.save();
                    canvas.clipRect(f, height, width, f2);
                    canvas.translate(f, height);
                    canvas.scale(height2, height2);
                    o8aVar.P.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public s8a(tla tlaVar, vja vjaVar) {
        this.a = (byte) 1;
        this.c = tlaVar;
        this.b = vjaVar;
    }
}
