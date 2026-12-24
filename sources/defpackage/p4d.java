package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class p4d implements jv5 {
    public final ViewGroup c;
    public final uo5 d;
    public final ViewGroup e;
    public boolean h;
    public final RectF a = new RectF();
    public final PointF b = new PointF();
    public final RectF f = new RectF();

    public p4d(ViewGroup viewGroup, ViewGroup viewGroup2, uo5 uo5Var) {
        this.c = viewGroup;
        this.d = uo5Var;
        this.e = viewGroup2;
    }

    @Override
    public final void a(zyb zybVar, RectF rectF) {
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!c6d.b(viewGroup, viewGroup2, pointF)) {
            zybVar.b = true;
        } else if ((viewGroup instanceof jv5) && !this.h) {
            zybVar.c(pointF.x);
            zybVar.c(pointF.y);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((jv5) viewGroup).a(zybVar, rectF);
            rectF.set(rectF2);
        } else {
            zybVar.b = true;
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!c6d.b(viewGroup, viewGroup2, pointF)) {
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(pointF.x, pointF.y);
        if ((viewGroup instanceof jv5) && !this.h) {
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((jv5) viewGroup).e(canvas, rectF);
            rectF.set(rectF2);
        } else {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                RectF rectF3 = this.a;
                if (c6d.c(childAt, viewGroup2, rectF3) && rectF3.intersect(rectF)) {
                    uo5 uo5Var = this.d;
                    byte b = uo5Var.a;
                    Object obj = uo5Var.b;
                    switch (b) {
                        case 0:
                            ((uo9) obj).drawChild(canvas, childAt, uptimeMillis);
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
                            ((dkc) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                    }
                }
            }
        }
        canvas.restore();
    }
}
