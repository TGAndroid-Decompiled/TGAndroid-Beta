package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class shb extends kgb {
    public final wb9 J;
    public final rhb K;
    public final qa9 L;
    public final ImageReceiver M;
    public final zm N;
    public final zn O;
    public boolean P;

    public shb(Context context, mgb mgbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, cy3 cy3Var) {
        super(context, mgbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        rhb rhbVar = new rhb(this);
        this.K = rhbVar;
        qa9 qa9Var = new qa9(this);
        this.L = qa9Var;
        this.M = new ImageReceiver(this);
        this.N = new zm(this);
        this.O = new zn(false, false, false);
        wb9 d = wb9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            rhbVar.b(true, false);
        }
        rhbVar.c(getScaleX());
        qa9Var.e(d);
        cy3Var.getClass();
        String str = d.f;
        str = str == null ? k97.U(jm.e(cy3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) cy3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                cy3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(uic.t0).r.get(this.J.f)) != null) {
            this.M.d0(sr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        zn znVar = this.O;
        znVar.b = 17;
        znVar.x(ul.p1("fonts/rcondensedbold.ttf"));
        this.O.w(ul.M(18.0f));
        this.O.N = ul.q.x;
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
        rhb rhbVar = this.K;
        rhbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        rhbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = rhbVar.getBounds().centerX() - measuredWidth2;
        float centerY = rhbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = rhbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = rhbVar.getBounds().centerY() + measuredWidth2;
        float height = (rhbVar.getBounds().height() * 0.427f) + rhbVar.getBounds().top;
        float f2 = height - measuredWidth2;
        float f3 = height + measuredWidth2;
        if (this.P) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.N.e(false, f);
        Rect rect = ul.Q;
        rect.set((int) centerX, (int) ul.T1(centerY, f2, e), (int) centerX2, (int) ul.T1(centerY2, f3, e));
        if (rhbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        qa9 qa9Var = this.L;
        qa9Var.d(i);
        qa9Var.c(rect);
        qa9Var.a(canvas);
        float height2 = (rhbVar.getBounds().height() * 0.839f) + rhbVar.getBounds().top;
        zn znVar = this.O;
        znVar.setBounds(rhbVar.getBounds().left, (int) (height2 - ul.M(10.0f)), rhbVar.getBounds().right, (int) (ul.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, rhbVar.getBounds().centerX(), height2);
        znVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        zm zmVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (zb9.c(storyViews.reactions.get(i).reaction, this.J)) {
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
                    this.O.t(ul.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (!z) {
                        if (this.P) {
                            f = 1.0f;
                        }
                        zmVar.e(true, f);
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
            zmVar.e(true, f);
        }
    }

    public jm getAnimatedEmojiDrawable() {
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
        this.O.w(Math.min(ul.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
