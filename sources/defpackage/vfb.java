package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class vfb extends meb {
    public final ea9 J;
    public final ufb K;
    public final y89 L;
    public final ImageReceiver M;
    public final tm N;
    public final tn O;
    public boolean P;

    public vfb(Context context, oeb oebVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, wx3 wx3Var) {
        super(context, oebVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        ufb ufbVar = new ufb(this);
        this.K = ufbVar;
        y89 y89Var = new y89(this);
        this.L = y89Var;
        this.M = new ImageReceiver(this);
        this.N = new tm(this);
        this.O = new tn(false, false, false);
        ea9 d = ea9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ufbVar.b(true, false);
        }
        ufbVar.c(getScaleX());
        y89Var.e(d);
        wx3Var.getClass();
        String str = d.f;
        str = str == null ? s87.U(dm.e(wx3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) wx3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                wx3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(xgc.t0).r.get(this.J.f)) != null) {
            this.M.d0(cr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        tn tnVar = this.O;
        tnVar.b = 17;
        tnVar.x(ol.o1("fonts/rcondensedbold.ttf"));
        this.O.w(ol.M(18.0f));
        this.O.N = ol.q.x;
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
        ufb ufbVar = this.K;
        ufbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        ufbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = ufbVar.getBounds().centerX() - measuredWidth2;
        float centerY = ufbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = ufbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = ufbVar.getBounds().centerY() + measuredWidth2;
        float height = (ufbVar.getBounds().height() * 0.427f) + ufbVar.getBounds().top;
        float f2 = height - measuredWidth2;
        float f3 = height + measuredWidth2;
        if (this.P) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.N.e(false, f);
        Rect rect = ol.Q;
        rect.set((int) centerX, (int) ol.S1(centerY, f2, e), (int) centerX2, (int) ol.S1(centerY2, f3, e));
        if (ufbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        y89 y89Var = this.L;
        y89Var.d(i);
        y89Var.c(rect);
        y89Var.a(canvas);
        float height2 = (ufbVar.getBounds().height() * 0.839f) + ufbVar.getBounds().top;
        tn tnVar = this.O;
        tnVar.setBounds(ufbVar.getBounds().left, (int) (height2 - ol.M(10.0f)), ufbVar.getBounds().right, (int) (ol.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, ufbVar.getBounds().centerX(), height2);
        tnVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        tm tmVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (ha9.c(storyViews.reactions.get(i).reaction, this.J)) {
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
                    this.O.t(ol.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (!z) {
                        if (this.P) {
                            f = 1.0f;
                        }
                        tmVar.e(true, f);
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
            tmVar.e(true, f);
        }
    }

    public dm getAnimatedEmojiDrawable() {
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
        this.O.w(Math.min(ol.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
