package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class scb extends jbb {
    public final e79 J;
    public final rcb K;
    public final x59 L;
    public final ImageReceiver M;
    public final lm N;
    public final gn O;
    public boolean P;

    public scb(Context context, lbb lbbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, cw3 cw3Var) {
        super(context, lbbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        rcb rcbVar = new rcb(this);
        this.K = rcbVar;
        x59 x59Var = new x59(this);
        this.L = x59Var;
        this.M = new ImageReceiver(this);
        this.N = new lm(this);
        this.O = new gn(false, false, false);
        e79 d = e79.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            rcbVar.b(true, false);
        }
        rcbVar.c(getScaleX());
        x59Var.e(d);
        cw3Var.getClass();
        String str = d.f;
        str = str == null ? y57.U(vl.e(cw3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) cw3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                cw3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(pdc.t0).r.get(this.J.f)) != null) {
            this.M.d0(io5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        gn gnVar = this.O;
        gnVar.b = 17;
        gnVar.x(gl.o1("fonts/rcondensedbold.ttf"));
        this.O.w(gl.M(18.0f));
        this.O.N = gl.q.x;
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
        rcb rcbVar = this.K;
        rcbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        rcbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = rcbVar.getBounds().centerX() - measuredWidth2;
        float centerY = rcbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = rcbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = rcbVar.getBounds().centerY() + measuredWidth2;
        float height = (rcbVar.getBounds().height() * 0.427f) + rcbVar.getBounds().top;
        float f2 = height - measuredWidth2;
        float f3 = height + measuredWidth2;
        if (this.P) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.N.e(false, f);
        Rect rect = gl.Q;
        rect.set((int) centerX, (int) gl.S1(centerY, f2, e), (int) centerX2, (int) gl.S1(centerY2, f3, e));
        if (rcbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        x59 x59Var = this.L;
        x59Var.d(i);
        x59Var.c(rect);
        x59Var.a(canvas);
        float height2 = (rcbVar.getBounds().height() * 0.839f) + rcbVar.getBounds().top;
        gn gnVar = this.O;
        gnVar.setBounds(rcbVar.getBounds().left, (int) (height2 - gl.M(10.0f)), rcbVar.getBounds().right, (int) (gl.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, rcbVar.getBounds().centerX(), height2);
        gnVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        lm lmVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (h79.c(storyViews.reactions.get(i).reaction, this.J)) {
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
                    this.O.t(gl.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (!z) {
                        if (this.P) {
                            f = 1.0f;
                        }
                        lmVar.e(true, f);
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
            lmVar.e(true, f);
        }
    }

    public vl getAnimatedEmojiDrawable() {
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
        this.O.w(Math.min(gl.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
