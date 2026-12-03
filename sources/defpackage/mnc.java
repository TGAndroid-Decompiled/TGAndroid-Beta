package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class mnc implements sm5 {
    public final ViewGroup c;
    public final bg5 d;
    public final ViewGroup e;
    public boolean h;
    public final RectF a = new RectF();
    public final PointF b = new PointF();
    public final RectF f = new RectF();

    public mnc(ViewGroup viewGroup, ViewGroup viewGroup2, bg5 bg5Var) {
        this.c = viewGroup;
        this.d = bg5Var;
        this.e = viewGroup2;
    }

    @Override
    public final void a(mkb mkbVar, RectF rectF) {
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!yoc.b(viewGroup, viewGroup2, pointF)) {
            mkbVar.b = true;
        } else if ((viewGroup instanceof sm5) && !this.h) {
            mkbVar.c(pointF.x);
            mkbVar.c(pointF.y);
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((sm5) viewGroup).a(mkbVar, rectF);
            rectF.set(rectF2);
        } else {
            mkbVar.b = true;
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!yoc.b(viewGroup, viewGroup2, pointF)) {
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(pointF.x, pointF.y);
        if ((viewGroup instanceof sm5) && !this.h) {
            RectF rectF2 = this.f;
            rectF2.set(rectF);
            rectF.offset(-pointF.x, -pointF.y);
            ((sm5) viewGroup).e(canvas, rectF);
            rectF.set(rectF2);
        } else {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                RectF rectF3 = this.a;
                if (yoc.c(childAt, viewGroup2, rectF3) && rectF3.intersect(rectF)) {
                    bg5 bg5Var = this.d;
                    byte b = bg5Var.a;
                    Object obj = bg5Var.b;
                    switch (b) {
                        case 0:
                            ((lc9) obj).drawChild(canvas, childAt, uptimeMillis);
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
                            ((c5c) obj).drawChild(canvas, childAt, uptimeMillis);
                            continue;
                    }
                }
            }
        }
        canvas.restore();
    }
}
