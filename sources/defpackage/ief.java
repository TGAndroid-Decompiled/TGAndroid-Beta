package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class ief implements lp5 {
    public final ViewGroup c;
    public final aj5 d;
    public final ViewGroup e;
    public boolean h;
    public final RectF a = new RectF();
    public final PointF b = new PointF();
    public final RectF f = new RectF();

    public ief(ViewGroup viewGroup, ViewGroup viewGroup2, aj5 aj5Var) {
        this.c = viewGroup;
        this.d = aj5Var;
        this.e = viewGroup2;
    }

    @Override
    public final void a(wmb wmbVar, RectF rectF) {
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!wff.b(viewGroup, viewGroup2, pointF)) {
            wmbVar.b = true;
        } else if ((viewGroup instanceof lp5) && !this.h) {
            wmbVar.c(pointF.x);
            wmbVar.c(pointF.y);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((lp5) viewGroup).a(wmbVar, rectF);
            rectF.set(rectF2);
        } else {
            wmbVar.b = true;
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!wff.b(viewGroup, viewGroup2, pointF)) {
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(pointF.x, pointF.y);
        if ((viewGroup instanceof lp5) && !this.h) {
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((lp5) viewGroup).e(canvas, rectF);
            rectF.set(rectF2);
        } else {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                RectF rectF3 = this.a;
                if (wff.c(childAt, viewGroup2, rectF3) && rectF3.intersect(rectF)) {
                    aj5 aj5Var = this.d;
                    byte b = aj5Var.a;
                    Object obj = aj5Var.b;
                    switch (b) {
                        case 0:
                            ((kf9) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                        case 1:
                            ProfileActivity profileActivity = (ProfileActivity) obj;
                            RectF rectF4 = ProfileActivity.o7;
                            if (childAt != profileActivity.R) {
                                profileActivity.a.drawChild(canvas, childAt, uptimeMillis);
                                break;
                            } else {
                                continue;
                            }
                        default:
                            ((hue) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                    }
                }
            }
        }
        canvas.restore();
    }
}
