package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class nnc implements um5 {
    public final ViewGroup c;
    public final dg5 d;
    public final ViewGroup e;
    public boolean h;
    public final RectF a = new RectF();
    public final PointF b = new PointF();
    public final RectF f = new RectF();

    public nnc(ViewGroup viewGroup, ViewGroup viewGroup2, dg5 dg5Var) {
        this.c = viewGroup;
        this.d = dg5Var;
        this.e = viewGroup2;
    }

    @Override
    public final void a(nkb nkbVar, RectF rectF) {
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!zoc.b(viewGroup, viewGroup2, pointF)) {
            nkbVar.b = true;
        } else if ((viewGroup instanceof um5) && !this.h) {
            nkbVar.c(pointF.x);
            nkbVar.c(pointF.y);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((um5) viewGroup).a(nkbVar, rectF);
            rectF.set(rectF2);
        } else {
            nkbVar.b = true;
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!zoc.b(viewGroup, viewGroup2, pointF)) {
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(pointF.x, pointF.y);
        if ((viewGroup instanceof um5) && !this.h) {
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((um5) viewGroup).e(canvas, rectF);
            rectF.set(rectF2);
        } else {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                RectF rectF3 = this.a;
                if (zoc.c(childAt, viewGroup2, rectF3) && rectF3.intersect(rectF)) {
                    dg5 dg5Var = this.d;
                    byte b = dg5Var.a;
                    Object obj = dg5Var.b;
                    switch (b) {
                        case 0:
                            ((mc9) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                        case 1:
                            ProfileActivity profileActivity = (ProfileActivity) obj;
                            RectF rectF4 = ProfileActivity.a7;
                            if (childAt != profileActivity.O) {
                                profileActivity.a.drawChild(canvas, childAt, uptimeMillis);
                                break;
                            } else {
                                continue;
                            }
                        default:
                            ((d5c) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                    }
                }
            }
        }
        canvas.restore();
    }
}
