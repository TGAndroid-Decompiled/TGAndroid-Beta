package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class cfb extends tdb {
    public final m99 J;
    public final bfb K;
    public final g89 L;
    public final ImageReceiver M;
    public final lm N;
    public final gn O;
    public boolean P;

    public cfb(Context context, vdb vdbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, dx3 dx3Var) {
        super(context, vdbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        bfb bfbVar = new bfb(this);
        this.K = bfbVar;
        g89 g89Var = new g89(this);
        this.L = g89Var;
        this.M = new ImageReceiver(this);
        this.N = new lm(this);
        this.O = new gn(false, false, false);
        m99 d = m99.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            bfbVar.b(true, false);
        }
        bfbVar.c(getScaleX());
        g89Var.e(d);
        dx3Var.getClass();
        String str = d.f;
        str = str == null ? a87.U(vl.e(dx3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) dx3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                dx3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(bgc.t0).r.get(this.J.f)) != null) {
            this.M.d0(jq5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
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
        bfb bfbVar = this.K;
        bfbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        bfbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = bfbVar.getBounds().centerX() - measuredWidth2;
        float centerY = bfbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = bfbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = bfbVar.getBounds().centerY() + measuredWidth2;
        float height = (bfbVar.getBounds().height() * 0.427f) + bfbVar.getBounds().top;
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
        if (bfbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        g89 g89Var = this.L;
        g89Var.d(i);
        g89Var.c(rect);
        g89Var.a(canvas);
        float height2 = (bfbVar.getBounds().height() * 0.839f) + bfbVar.getBounds().top;
        gn gnVar = this.O;
        gnVar.setBounds(bfbVar.getBounds().left, (int) (height2 - gl.M(10.0f)), bfbVar.getBounds().right, (int) (gl.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, bfbVar.getBounds().centerX(), height2);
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
                if (p99.c(storyViews.reactions.get(i).reaction, this.J)) {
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
