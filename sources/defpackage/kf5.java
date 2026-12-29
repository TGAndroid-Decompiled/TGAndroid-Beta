package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class kf5 extends go8 {
    public final byte T;
    public final ax7 U;

    public kf5(ax7 ax7Var, ViewGroup viewGroup, ViewGroup viewGroup2, byte b) {
        super(viewGroup, viewGroup2);
        this.T = b;
        this.U = ax7Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        a aVar;
        a aVar2;
        a aVar3;
        byte b = this.T;
        ax7 ax7Var = this.U;
        switch (b) {
            case 0:
                og5 og5Var = (og5) ax7Var;
                af5 af5Var = og5Var.k1;
                cf5 cf5Var = og5Var.r4;
                if (f > 0.0f) {
                    float x = og5Var.b.getX() + cf5Var.getX();
                    float y = og5Var.b.getY() + cf5Var.getY();
                    RectF rectF = nm.P;
                    rectF.set(x, y, af5Var.getMeasuredWidth() + x, af5Var.getMeasuredHeight() + y);
                    canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                    canvas.translate(x, y);
                    cf5Var.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) ax7Var;
                if (f > 0.0f) {
                    RectF rectF2 = nm.P;
                    rectF2.set(0.0f, 0.0f, profileActivity.r0.getMeasuredWidth(), nm.M(30.0f) + profileActivity.r0.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF2, (int) (255.0f * f), 31);
                    profileActivity.c0.draw(canvas);
                    canvas.save();
                    aVar = ((e) profileActivity).actionBar;
                    float x2 = aVar.getX();
                    aVar2 = ((e) profileActivity).actionBar;
                    canvas.translate(x2, aVar2.getY());
                    aVar3 = ((e) profileActivity).actionBar;
                    aVar3.draw(canvas);
                    canvas.restore();
                    lc9 lc9Var = profileActivity.s;
                    if (lc9Var != null && lc9Var.getVisibility() == 0 && profileActivity.s.getAlpha() > 0.0f) {
                        canvas.save();
                        float f6 = (f * 0.5f) + 0.5f;
                        canvas.scale(f6, f6, (profileActivity.s.getMeasuredWidth() / 2.0f) + profileActivity.s.getX(), (profileActivity.s.getMeasuredHeight() / 2.0f) + profileActivity.s.getY());
                        canvas.translate(profileActivity.s.getX(), profileActivity.s.getY());
                        profileActivity.s.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final void f() {
        byte b = this.T;
        int i = 0;
        ax7 ax7Var = this.U;
        switch (b) {
            case 0:
                af5 af5Var = ((og5) ax7Var).k1;
                super.f();
                while (i < af5Var.getChildCount()) {
                    af5Var.getChildAt(i).invalidate();
                    i++;
                }
                return;
            default:
                super.f();
                ProfileActivity profileActivity = (ProfileActivity) ax7Var;
                profileActivity.fragmentView.invalidate();
                while (i < profileActivity.r0.getChildCount()) {
                    profileActivity.r0.getChildAt(i).invalidate();
                    i++;
                }
                lc9 lc9Var = profileActivity.s;
                if (lc9Var != null) {
                    lc9Var.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean j(ViewGroup viewGroup, ImageReceiver imageReceiver) {
        switch (this.T) {
            case 1:
                if (super.j(viewGroup, imageReceiver) && ((ProfileActivity) this.U).a.getScrollState() != 1) {
                    return true;
                }
                return false;
            default:
                return super.j(viewGroup, imageReceiver);
        }
    }
}
