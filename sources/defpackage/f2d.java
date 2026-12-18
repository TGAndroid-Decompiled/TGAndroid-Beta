package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class f2d implements cu5 {
    public final ViewGroup c;
    public final nn5 d;
    public final ViewGroup e;
    public boolean h;
    public final RectF a = new RectF();
    public final PointF b = new PointF();
    public final RectF f = new RectF();

    public f2d(ViewGroup viewGroup, ViewGroup viewGroup2, nn5 nn5Var) {
        this.c = viewGroup;
        this.d = nn5Var;
        this.e = viewGroup2;
    }

    @Override
    public final void a(xwb xwbVar, RectF rectF) {
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!s3d.b(viewGroup, viewGroup2, pointF)) {
            xwbVar.b = true;
        } else if ((viewGroup instanceof cu5) && !this.h) {
            xwbVar.c(pointF.x);
            xwbVar.c(pointF.y);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((cu5) viewGroup).a(xwbVar, rectF);
            rectF.set(rectF2);
        } else {
            xwbVar.b = true;
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!s3d.b(viewGroup, viewGroup2, pointF)) {
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(pointF.x, pointF.y);
        if ((viewGroup instanceof cu5) && !this.h) {
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((cu5) viewGroup).e(canvas, rectF);
            rectF.set(rectF2);
        } else {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                RectF rectF3 = this.a;
                if (s3d.c(childAt, viewGroup2, rectF3) && rectF3.intersect(rectF)) {
                    nn5 nn5Var = this.d;
                    byte b = nn5Var.a;
                    Object obj = nn5Var.b;
                    switch (b) {
                        case 0:
                            ((bn9) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                        case 1:
                            ProfileActivity profileActivity = (ProfileActivity) obj;
                            RectF rectF4 = ProfileActivity.v7;
                            if (childAt != profileActivity.R) {
                                profileActivity.a.drawChild(canvas, childAt, uptimeMillis);
                                break;
                            } else {
                                continue;
                            }
                        default:
                            ((yhc) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                    }
                }
            }
        }
        canvas.restore();
    }
}
