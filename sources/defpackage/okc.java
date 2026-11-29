package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class okc implements sk5 {
    public final ViewGroup c;
    public final be5 d;
    public final ViewGroup e;
    public boolean h;
    public final RectF a = new RectF();
    public final PointF b = new PointF();
    public final RectF f = new RectF();

    public okc(ViewGroup viewGroup, ViewGroup viewGroup2, be5 be5Var) {
        this.c = viewGroup;
        this.d = be5Var;
        this.e = viewGroup2;
    }

    @Override
    public final void a(rhb rhbVar, RectF rectF) {
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!amc.b(viewGroup, viewGroup2, pointF)) {
            rhbVar.b = true;
        } else if ((viewGroup instanceof sk5) && !this.h) {
            rhbVar.c(pointF.x);
            rhbVar.c(pointF.y);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((sk5) viewGroup).a(rhbVar, rectF);
            rectF.set(rectF2);
        } else {
            rhbVar.b = true;
        }
    }

    @Override
    public final void g(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!amc.b(viewGroup, viewGroup2, pointF)) {
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(pointF.x, pointF.y);
        if ((viewGroup instanceof sk5) && !this.h) {
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((sk5) viewGroup).g(canvas, rectF);
            rectF.set(rectF2);
        } else {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                RectF rectF3 = this.a;
                if (amc.c(childAt, viewGroup2, rectF3) && rectF3.intersect(rectF)) {
                    be5 be5Var = this.d;
                    byte b = be5Var.a;
                    Object obj = be5Var.b;
                    switch (b) {
                        case 0:
                            ((u99) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                        case 1:
                            ProfileActivity profileActivity = (ProfileActivity) obj;
                            RectF rectF4 = ProfileActivity.e7;
                            if (childAt != profileActivity.O) {
                                profileActivity.a.drawChild(canvas, childAt, uptimeMillis);
                                break;
                            } else {
                                continue;
                            }
                        default:
                            ((g2c) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                    }
                }
            }
        }
        canvas.restore();
    }
}
