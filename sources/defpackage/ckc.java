package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class ckc implements xj5 {
    public final ViewGroup c;
    public final fd5 d;
    public final ViewGroup e;
    public boolean h;
    public final RectF a = new RectF();
    public final PointF b = new PointF();
    public final RectF f = new RectF();

    public ckc(ViewGroup viewGroup, ViewGroup viewGroup2, fd5 fd5Var) {
        this.c = viewGroup;
        this.d = fd5Var;
        this.e = viewGroup2;
    }

    @Override
    public final void a(hhb hhbVar, RectF rectF) {
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!plc.b(viewGroup, viewGroup2, pointF)) {
            hhbVar.b = true;
        } else if ((viewGroup instanceof xj5) && !this.h) {
            hhbVar.c(pointF.x);
            hhbVar.c(pointF.y);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((xj5) viewGroup).a(hhbVar, rectF);
            rectF.set(rectF2);
        } else {
            hhbVar.b = true;
        }
    }

    @Override
    public final void g(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!plc.b(viewGroup, viewGroup2, pointF)) {
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(pointF.x, pointF.y);
        if ((viewGroup instanceof xj5) && !this.h) {
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((xj5) viewGroup).g(canvas, rectF);
            rectF.set(rectF2);
        } else {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                RectF rectF3 = this.a;
                if (plc.c(childAt, viewGroup2, rectF3) && rectF3.intersect(rectF)) {
                    fd5 fd5Var = this.d;
                    byte b = fd5Var.a;
                    Object obj = fd5Var.b;
                    switch (b) {
                        case 0:
                            ((l99) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                        case 1:
                            ProfileActivity profileActivity = (ProfileActivity) obj;
                            RectF rectF4 = ProfileActivity.Z6;
                            if (childAt != profileActivity.O) {
                                profileActivity.a.drawChild(canvas, childAt, uptimeMillis);
                                break;
                            } else {
                                continue;
                            }
                        default:
                            ((v1c) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                    }
                }
            }
        }
        canvas.restore();
    }
}
