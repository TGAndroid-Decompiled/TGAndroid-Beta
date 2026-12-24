package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class aub extends rsb {
    public final pm9 M;
    public final ztb N;
    public final kl9 O;
    public final ImageReceiver P;
    public final io Q;
    public final jp R;
    public boolean S;

    public aub(Context context, tsb tsbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, y24 y24Var) {
        super(context, tsbVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        ztb ztbVar = new ztb(this);
        this.N = ztbVar;
        kl9 kl9Var = new kl9(this);
        this.O = kl9Var;
        this.P = new ImageReceiver(this);
        this.Q = new io(this);
        this.R = new jp(false, false, false);
        pm9 d = pm9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.M = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            ztbVar.b(true, false);
        }
        ztbVar.c(getScaleX());
        kl9Var.e(d);
        y24Var.getClass();
        String str = d.f;
        str = str == null ? fi7.V(rn.e(y24Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) y24Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                y24Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.M.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(hwc.w0).r.get(this.M.f)) != null) {
            this.P.c0(xz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        jp jpVar = this.R;
        jpVar.b = 17;
        jpVar.x(cn.r1("fonts/rcondensedbold.ttf"));
        this.R.w(cn.M(18.0f));
        this.R.N = cn.q.x;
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
        ztb ztbVar = this.N;
        ztbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        ztbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = ztbVar.getBounds().centerX() - measuredWidth2;
        float centerY = ztbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = ztbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = ztbVar.getBounds().centerY() + measuredWidth2;
        float height = (ztbVar.getBounds().height() * 0.427f) + ztbVar.getBounds().top;
        float f2 = height - measuredWidth2;
        float f3 = height + measuredWidth2;
        if (this.S) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f4 = this.Q.f(false, f);
        Rect rect = cn.Q;
        rect.set((int) centerX, (int) cn.V1(centerY, f2, f4), (int) centerX2, (int) cn.V1(centerY2, f3, f4));
        if (ztbVar.a == 1) {
            i = -1;
        } else {
            i = -16777216;
        }
        kl9 kl9Var = this.O;
        kl9Var.d(i);
        kl9Var.c(rect);
        kl9Var.a(canvas);
        float height2 = (ztbVar.getBounds().height() * 0.839f) + ztbVar.getBounds().top;
        jp jpVar = this.R;
        jpVar.setBounds(ztbVar.getBounds().left, (int) (height2 - cn.M(10.0f)), ztbVar.getBounds().right, (int) (cn.M(10.0f) + height2));
        canvas.save();
        canvas.scale(f4, f4, ztbVar.getBounds().centerX(), height2);
        jpVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        boolean z2;
        boolean z3;
        float f = 0.0f;
        io ioVar = this.Q;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (sm9.c(storyViews.reactions.get(i).reaction, this.M)) {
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
                    this.R.t(cn.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (!z) {
                        if (this.S) {
                            f = 1.0f;
                        }
                        ioVar.f(true, f);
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
            ioVar.f(true, f);
        }
    }

    public rn getAnimatedEmojiDrawable() {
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
        this.R.w(Math.min(cn.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.N.c(f);
            super.setScaleX(f);
        }
    }
}
