package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r3e extends vl3 {
    public boolean e5;
    public int f5;
    public TLRPC.TL_forumTopic g5;
    public pn h5;
    public Drawable i5;
    public boolean j5;
    public boolean k5;
    public boolean l5;
    public Boolean m5;
    public float n5;
    public ValueAnimator o5;
    public final u3e p5;

    public r3e(u3e u3eVar, Context context, boolean z) {
        super(context, z);
        byte b;
        this.p5 = u3eVar;
        this.f5 = -1;
        this.x = false;
        if (u3eVar.isInPreviewMode()) {
            b = 11;
        } else {
            b = 50;
        }
        this.L = b;
        this.a0 = 24.0f;
        this.M = (byte) 64;
        this.N = (byte) 76;
        this.q1 = true;
    }

    @Override
    public final boolean G() {
        return this.l5;
    }

    public final void n0() {
        Drawable drawable = this.i5;
        boolean z = drawable instanceof ix4;
        u3e u3eVar = this.p5;
        if (z) {
            ((ix4) drawable).a(gr2.f(this.n5, u3eVar.getThemedColor(ord.L9), u3eVar.getThemedColor(ord.F7)));
        }
        Drawable[] drawableArr = this.k0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof ix4) {
                ((ix4) drawable2).a(gr2.f(this.n5, u3eVar.getThemedColor(ord.L9), u3eVar.getThemedColor(ord.F7)));
            }
        }
        invalidate();
    }

    public final void o0(boolean z) {
        boolean z2;
        if (this.m5 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        ValueAnimator valueAnimator = this.o5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o5 = null;
        }
        this.m5 = Boolean.valueOf(z);
        float f = 0.0f;
        if (z2) {
            float f2 = this.n5;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.o5 = ofFloat;
            ofFloat.addUpdateListener(new yrb(this, (byte) 14));
            this.o5.setInterpolator(d93.g);
            this.o5.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.n5 = f;
        n0();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j5 = true;
        pn pnVar = this.h5;
        if (pnVar != null) {
            pnVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j5 = false;
        pn pnVar = this.h5;
        if (pnVar != null) {
            pnVar.o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        uf9 uf9Var;
        int M;
        cb cbVar;
        u3e u3eVar = this.p5;
        if (u3eVar.getMessagesController().F2(-u3eVar.a)) {
            super.onDraw(canvas);
            return;
        }
        if (this.n0 && (cbVar = this.u2) != null) {
            f = cbVar.getProgress() * an.M(30.0f);
        } else {
            f = 0.0f;
        }
        this.J3 = f;
        canvas.save();
        float f2 = this.J3;
        int i = -an.M(4.0f);
        this.I3 = i;
        canvas.translate(f2, i);
        canvas.drawColor(u3eVar.getThemedColor(ord.X5));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.z1, 0.0f);
        if (this.e5) {
            if (this.x2) {
                M = 0;
            } else {
                M = an.M(this.L);
            }
            boolean z = qo6.a0;
            float f3 = this.z1;
            if (z) {
                canvas.drawLine(0.0f - f3, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, ord.h0);
            } else {
                canvas.drawLine(M - f3, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ord.h0);
            }
        }
        if ((!this.k5 || (uf9Var = this.i2) == null || uf9Var.C != 0.0f) && (this.h5 != null || this.i5 != null)) {
            int M2 = an.M(10.0f);
            int M3 = an.M(10.0f);
            int M4 = an.M(28.0f);
            pn pnVar = this.h5;
            boolean z2 = qo6.a0;
            if (pnVar != null) {
                if (z2) {
                    pnVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    pnVar.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.h5.draw(canvas);
            } else {
                Drawable drawable = this.i5;
                if (z2) {
                    drawable.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    drawable.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.i5.draw(canvas);
            }
        }
        canvas.restore();
    }

    public void setAnimatedEmojiDrawable(pn pnVar) {
        pn pnVar2 = this.h5;
        if (pnVar2 != pnVar) {
            if (pnVar2 != null && this.j5) {
                pnVar2.o(this);
            }
            if (pnVar != null) {
                pnVar.setColorFilter(ord.p3);
            }
            this.h5 = pnVar;
            if (pnVar != null && this.j5) {
                pnVar.b(this);
            }
        }
    }

    public void setForumIcon(Drawable drawable) {
        this.i5 = drawable;
    }

    public void setTopicIcon(TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        this.g5 = tL_forumTopic;
        boolean z4 = false;
        if (tL_forumTopic != null && tL_forumTopic.closed) {
            z = true;
        } else {
            z = false;
        }
        this.l5 = z;
        if (this.n0) {
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z3 = true;
            } else {
                z3 = false;
            }
            o0(z3);
        }
        if (tL_forumTopic != null && tL_forumTopic.id == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.k5 = z2;
        u3e u3eVar = this.p5;
        if (tL_forumTopic != null && this != u3eVar.g1) {
            if (tL_forumTopic.hidden) {
                this.O1 = true;
                this.P1 = ord.X8;
                this.Q1 = ord.W8;
                this.R1 = "Unhide";
                this.S1 = 2131743333;
                this.T1 = ord.w1;
            } else {
                this.O1 = true;
                this.P1 = ord.W8;
                this.Q1 = ord.X8;
                this.R1 = "Hide";
                this.S1 = 2131748967;
                this.T1 = ord.v1;
            }
            invalidate();
        }
        if (this.n0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(jx4.c(getContext(), 1.0f, u3eVar.getThemedColor(ord.ld), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                pn pnVar = this.h5;
                if (pnVar == null || pnVar.h() != tL_forumTopic.icon_emoji_id) {
                    if (u3eVar.y0) {
                        i = 13;
                    } else {
                        i = 10;
                    }
                    i2 = ((e) u3eVar).currentAccount;
                    setAnimatedEmojiDrawable(new pn(i, i2, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z4 = true;
            }
            o0(z4);
            t();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(jx4.e(tL_forumTopic));
        if (tL_forumTopic != null) {
            z4 = true;
        }
        o0(z4);
        t();
    }

    @Override
    public final void t() {
        super.t();
        n0();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.m5 != null) {
                n0();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
