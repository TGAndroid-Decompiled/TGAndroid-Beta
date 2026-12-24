package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class fvc implements vp5 {
    public final ViewGroup c;
    public final fj5 d;
    public final ViewGroup e;
    public boolean h;
    public final RectF a = new RectF();
    public final PointF b = new PointF();
    public final RectF f = new RectF();

    public fvc(ViewGroup viewGroup, ViewGroup viewGroup2, fj5 fj5Var) {
        this.c = viewGroup;
        this.d = fj5Var;
        this.e = viewGroup2;
    }

    @Override
    public final void a(erb erbVar, RectF rectF) {
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!rwc.b(viewGroup, viewGroup2, pointF)) {
            erbVar.b = true;
        } else if ((viewGroup instanceof vp5) && !this.h) {
            erbVar.c(pointF.x);
            erbVar.c(pointF.y);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((vp5) viewGroup).a(erbVar, rectF);
            rectF.set(rectF2);
        } else {
            erbVar.b = true;
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!rwc.b(viewGroup, viewGroup2, pointF)) {
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(pointF.x, pointF.y);
        if ((viewGroup instanceof vp5) && !this.h) {
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((vp5) viewGroup).e(canvas, rectF);
            rectF.set(rectF2);
        } else {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                RectF rectF3 = this.a;
                if (rwc.c(childAt, viewGroup2, rectF3) && rectF3.intersect(rectF)) {
                    fj5 fj5Var = this.d;
                    byte b = fj5Var.a;
                    Object obj = fj5Var.b;
                    switch (b) {
                        case 0:
                            ((bi9) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                        case 1:
                            ProfileActivity profileActivity = (ProfileActivity) obj;
                            RectF rectF4 = ProfileActivity.g7;
                            if (childAt != profileActivity.O) {
                                profileActivity.a.drawChild(canvas, childAt, uptimeMillis);
                                break;
                            } else {
                                continue;
                            }
                        default:
                            ((fcc) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                    }
                }
            }
        }
        canvas.restore();
    }
}
