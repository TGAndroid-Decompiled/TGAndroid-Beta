package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ttb extends lsb {
    public final jm9 M;
    public final stb N;
    public final el9 O;
    public final ImageReceiver P;
    public final go Q;
    public final hp R;
    public boolean S;

    public ttb(Context context, nsb nsbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, t24 t24Var) {
        super(context, nsbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        stb stbVar = new stb(this);
        this.N = stbVar;
        el9 el9Var = new el9(this);
        this.O = el9Var;
        this.P = new ImageReceiver(this);
        this.Q = new go(this);
        this.R = new hp(false, false, false);
        jm9 d = jm9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.M = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            stbVar.b(true, false);
        }
        stbVar.c(getScaleX());
        el9Var.e(d);
        t24Var.getClass();
        String str = d.f;
        str = str == null ? vh7.V(pn.e(t24Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) t24Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                t24Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.M.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(mfe.w0).r.get(this.M.f)) != null) {
            this.P.c0(oz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        hp hpVar = this.R;
        hpVar.b = 17;
        hpVar.x(an.r1("fonts/rcondensedbold.ttf"));
        this.R.w(an.M(18.0f));
        this.R.N = an.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.N.a();
            this.R.u(-1);
        }
    }

    @Override
    public final void a(Canvas canvas) {
        float f;
        int i;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        stb stbVar = this.N;
        stbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        stbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = stbVar.getBounds().centerX() - measuredWidth2;
        float centerY = stbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = stbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = stbVar.getBounds().centerY() + measuredWidth2;
        float height = (stbVar.getBounds().height() * 0.427f) + stbVar.getBounds().top;
        float f2 = height - measuredWidth2;
        float f3 = height + measuredWidth2;
        if (this.S) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f4 = this.Q.f(false, f);
        Rect rect = an.Q;
        rect.set((int) centerX, (int) an.V1(centerY, f2, f4), (int) centerX2, (int) an.V1(centerY2, f3, f4));
        if (stbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        el9 el9Var = this.O;
        el9Var.d(i);
        el9Var.c(rect);
        el9Var.a(canvas);
        float height2 = (stbVar.getBounds().height() * 0.839f) + stbVar.getBounds().top;
        hp hpVar = this.R;
        hpVar.setBounds(stbVar.getBounds().left, (int) (height2 - an.M(10.0f)), stbVar.getBounds().right, (int) (an.M(10.0f) + height2));
        canvas.save();
        canvas.scale(f4, f4, stbVar.getBounds().centerX(), height2);
        hpVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        go goVar = this.Q;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (mm9.c(storyViews.reactions.get(i).reaction, this.M)) {
                    if (z && this.S) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (storyViews.reactions.get(i).count > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.S = z3;
                    this.R.t(an.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (!z) {
                        if (this.S) {
                            f = 1.0f;
                        }
                        goVar.f(true, f);
                        return;
                    }
                    return;
                }
            }
        }
        this.S = false;
        invalidate();
        if (!z) {
            if (this.S) {
                f = 1.0f;
            }
            goVar.f(true, f);
        }
    }

    public pn getAnimatedEmojiDrawable() {
        return this.O.b;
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
        this.O.b(true);
        this.P.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O.b(false);
        this.P.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.R.w(Math.min(an.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.N.c(f);
            super.setScaleX(f);
        }
    }
}
