package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o5c extends nh3 {
    public boolean b5;
    public int c5;
    public TLRPC.TL_forumTopic d5;
    public em e5;
    public Drawable f5;
    public boolean g5;
    public boolean h5;
    public boolean i5;
    public Boolean j5;
    public float k5;
    public ValueAnimator l5;
    public final r5c m5;

    public o5c(r5c r5cVar, Context context, boolean z) {
        super(context, z);
        byte b;
        this.m5 = r5cVar;
        this.c5 = -1;
        this.y = false;
        if (r5cVar.isInPreviewMode()) {
            b = 11;
        } else {
            b = 50;
        }
        this.J = b;
        this.V = 24.0f;
        this.K = (byte) 64;
        this.L = (byte) 76;
        this.o1 = true;
    }

    @Override
    public final boolean N() {
        return this.i5;
    }

    public final void o0() {
        Drawable drawable = this.f5;
        boolean z = drawable instanceof kr4;
        r5c r5cVar = this.m5;
        if (z) {
            ((kr4) drawable).a(mo2.f(this.k5, r5cVar.getThemedColor(wtb.R9), r5cVar.getThemedColor(wtb.L7)));
        }
        Drawable[] drawableArr = this.i0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof kr4) {
                ((kr4) drawable2).a(mo2.f(this.k5, r5cVar.getThemedColor(wtb.R9), r5cVar.getThemedColor(wtb.L7)));
            }
        }
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g5 = true;
        em emVar = this.e5;
        if (emVar != null) {
            emVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g5 = false;
        em emVar = this.e5;
        if (emVar != null) {
            emVar.o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        q39 q39Var;
        int M;
        za zaVar;
        r5c r5cVar = this.m5;
        if (r5cVar.getMessagesController().B2(-r5cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        if (this.l0 && (zaVar = this.r2) != null) {
            f = zaVar.getProgress() * pl.M(30.0f);
        } else {
            f = 0.0f;
        }
        this.G3 = f;
        canvas.save();
        float f2 = this.G3;
        int i = -pl.M(4.0f);
        this.F3 = i;
        canvas.translate(f2, i);
        canvas.drawColor(r5cVar.getThemedColor(wtb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.x1, 0.0f);
        if (this.b5) {
            if (this.u2) {
                M = 0;
            } else {
                M = pl.M(this.J);
            }
            boolean z = qf6.a0;
            float f3 = this.x1;
            if (z) {
                canvas.drawLine(0.0f - f3, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, wtb.j0);
            } else {
                canvas.drawLine(M - f3, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, wtb.j0);
            }
        }
        if ((!this.h5 || (q39Var = this.f2) == null || q39Var.C != 0.0f) && (this.e5 != null || this.f5 != null)) {
            int M2 = pl.M(10.0f);
            int M3 = pl.M(10.0f);
            int M4 = pl.M(28.0f);
            em emVar = this.e5;
            boolean z2 = qf6.a0;
            if (emVar != null) {
                if (z2) {
                    emVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    emVar.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.e5.draw(canvas);
            } else {
                Drawable drawable = this.f5;
                if (z2) {
                    drawable.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    drawable.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.f5.draw(canvas);
            }
        }
        canvas.restore();
    }

    public final void p0(boolean z) {
        boolean z2;
        if (this.j5 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        ValueAnimator valueAnimator = this.l5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.l5 = null;
        }
        this.j5 = Boolean.valueOf(z);
        float f = 0.0f;
        if (z2) {
            float f2 = this.k5;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.l5 = ofFloat;
            ofFloat.addUpdateListener(new t2c(this, (byte) 3));
            this.l5.setInterpolator(k63.g);
            this.l5.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.k5 = f;
        o0();
    }

    public void setAnimatedEmojiDrawable(em emVar) {
        em emVar2 = this.e5;
        if (emVar2 != emVar) {
            if (emVar2 != null && this.g5) {
                emVar2.o(this);
            }
            if (emVar != null) {
                emVar.setColorFilter(wtb.v3);
            }
            this.e5 = emVar;
            if (emVar != null && this.g5) {
                emVar.b(this);
            }
        }
    }

    public void setForumIcon(Drawable drawable) {
        this.f5 = drawable;
    }

    public void setTopicIcon(TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        this.d5 = tL_forumTopic;
        boolean z4 = false;
        if (tL_forumTopic != null && tL_forumTopic.closed) {
            z = true;
        } else {
            z = false;
        }
        this.i5 = z;
        if (this.l0) {
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z3 = true;
            } else {
                z3 = false;
            }
            p0(z3);
        }
        if (tL_forumTopic != null && tL_forumTopic.id == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.h5 = z2;
        r5c r5cVar = this.m5;
        if (tL_forumTopic != null && this != r5cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.M1 = true;
                this.N1 = wtb.d9;
                this.O1 = wtb.c9;
                this.P1 = "Unhide";
                this.Q1 = 2131743523;
                this.R1 = wtb.y1;
            } else {
                this.M1 = true;
                this.N1 = wtb.c9;
                this.O1 = wtb.d9;
                this.P1 = "Hide";
                this.Q1 = 2131749071;
                this.R1 = wtb.x1;
            }
            invalidate();
        }
        if (this.l0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(lr4.d(getContext(), 1.0f, r5cVar.getThemedColor(wtb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                em emVar = this.e5;
                if (emVar == null || emVar.h() != tL_forumTopic.icon_emoji_id) {
                    if (r5cVar.v0) {
                        i = 13;
                    } else {
                        i = 10;
                    }
                    i2 = ((e) r5cVar).currentAccount;
                    setAnimatedEmojiDrawable(new em(i, i2, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z4 = true;
            }
            p0(z4);
            y();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(lr4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z4 = true;
        }
        p0(z4);
        y();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.j5 != null) {
                o0();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void y() {
        super.y();
        o0();
    }
}
