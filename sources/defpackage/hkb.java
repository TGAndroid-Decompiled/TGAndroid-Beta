package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class hkb extends yib {
    public final ae9 J;
    public final gkb K;
    public final uc9 L;
    public final ImageReceiver M;
    public final gn N;
    public final io O;
    public boolean P;

    public hkb(Context context, ajb ajbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, vy3 vy3Var) {
        super(context, ajbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        gkb gkbVar = new gkb(this);
        this.K = gkbVar;
        uc9 uc9Var = new uc9(this);
        this.L = uc9Var;
        this.M = new ImageReceiver(this);
        this.N = new gn(this);
        this.O = new io(false, false, false);
        ae9 d = ae9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            gkbVar.b(true, false);
        }
        gkbVar.c(getScaleX());
        uc9Var.e(d);
        vy3Var.getClass();
        String str = d.f;
        str = str == null ? db7.U(qm.e(vy3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) vy3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                vy3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(ilc.t0).r.get(this.J.f)) != null) {
            this.M.d0(vt5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        io ioVar = this.O;
        ioVar.b = 17;
        ioVar.x(bm.q1("fonts/rcondensedbold.ttf"));
        this.O.w(bm.M(18.0f));
        this.O.N = bm.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.K.a();
            this.O.u(-1);
        }
    }

    @Override
    public final void a(Canvas canvas) {
        float f;
        int i;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        gkb gkbVar = this.K;
        gkbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        gkbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = gkbVar.getBounds().centerX() - measuredWidth2;
        float centerY = gkbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = gkbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = gkbVar.getBounds().centerY() + measuredWidth2;
        float height = (gkbVar.getBounds().height() * 0.427f) + gkbVar.getBounds().top;
        float f2 = height - measuredWidth2;
        float f3 = height + measuredWidth2;
        if (this.P) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.N.e(false, f);
        Rect rect = bm.Q;
        rect.set((int) centerX, (int) bm.U1(centerY, f2, e), (int) centerX2, (int) bm.U1(centerY2, f3, e));
        if (gkbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        uc9 uc9Var = this.L;
        uc9Var.d(i);
        uc9Var.c(rect);
        uc9Var.a(canvas);
        float height2 = (gkbVar.getBounds().height() * 0.839f) + gkbVar.getBounds().top;
        io ioVar = this.O;
        ioVar.setBounds(gkbVar.getBounds().left, (int) (height2 - bm.M(10.0f)), gkbVar.getBounds().right, (int) (bm.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, gkbVar.getBounds().centerX(), height2);
        ioVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        gn gnVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (de9.c(storyViews.reactions.get(i).reaction, this.J)) {
                    if (z && this.P) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (storyViews.reactions.get(i).count > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.P = z3;
                    this.O.t(bm.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (!z) {
                        if (this.P) {
                            f = 1.0f;
                        }
                        gnVar.e(true, f);
                        return;
                    }
                    return;
                }
            }
        }
        this.P = false;
        invalidate();
        if (!z) {
            if (this.P) {
                f = 1.0f;
            }
            gnVar.e(true, f);
        }
    }

    public qm getAnimatedEmojiDrawable() {
        return this.L.b;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L.b(true);
        this.M.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.b(false);
        this.M.K();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.O.w(Math.min(bm.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
