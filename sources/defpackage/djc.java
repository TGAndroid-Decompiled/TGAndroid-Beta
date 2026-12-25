package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class djc extends am3 {
    public boolean d5;
    public int e5;
    public TLRPC.TL_forumTopic f5;
    public rn g5;
    public Drawable h5;
    public boolean i5;
    public boolean j5;
    public boolean k5;
    public Boolean l5;
    public float m5;
    public ValueAnimator n5;
    public final gjc o5;

    public djc(gjc gjcVar, Context context, boolean z) {
        super(context, z);
        byte b;
        this.o5 = gjcVar;
        this.e5 = -1;
        this.x = false;
        if (gjcVar.isInPreviewMode()) {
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
    public final boolean I() {
        return this.k5;
    }

    public final void l0() {
        Drawable drawable = this.h5;
        boolean z = drawable instanceof mx4;
        gjc gjcVar = this.o5;
        if (z) {
            ((mx4) drawable).a(mr2.f(this.m5, gjcVar.getThemedColor(d7c.L9), gjcVar.getThemedColor(d7c.F7)));
        }
        Drawable[] drawableArr = this.k0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof mx4) {
                ((mx4) drawable2).a(mr2.f(this.m5, gjcVar.getThemedColor(d7c.L9), gjcVar.getThemedColor(d7c.F7)));
            }
        }
        invalidate();
    }

    public final void m0(boolean z) {
        boolean z2;
        if (this.l5 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        ValueAnimator valueAnimator = this.n5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n5 = null;
        }
        this.l5 = Boolean.valueOf(z);
        float f = 0.0f;
        if (z2) {
            float f2 = this.m5;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.n5 = ofFloat;
            ofFloat.addUpdateListener(new grb(this, (byte) 14));
            this.n5.setInterpolator(k93.g);
            this.n5.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.m5 = f;
        l0();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i5 = true;
        rn rnVar = this.g5;
        if (rnVar != null) {
            rnVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i5 = false;
        rn rnVar = this.g5;
        if (rnVar != null) {
            rnVar.o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        ye9 ye9Var;
        int M;
        cb cbVar;
        gjc gjcVar = this.o5;
        if (gjcVar.getMessagesController().F2(-gjcVar.a)) {
            super.onDraw(canvas);
            return;
        }
        if (this.n0 && (cbVar = this.t2) != null) {
            f = cbVar.getProgress() * cn.M(30.0f);
        } else {
            f = 0.0f;
        }
        this.I3 = f;
        canvas.save();
        float f2 = this.I3;
        int i = -cn.M(4.0f);
        this.H3 = i;
        canvas.translate(f2, i);
        canvas.drawColor(gjcVar.getThemedColor(d7c.X5));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.z1, 0.0f);
        if (this.d5) {
            if (this.w2) {
                M = 0;
            } else {
                M = cn.M(this.L);
            }
            boolean z = uo6.a0;
            float f3 = this.z1;
            if (z) {
                canvas.drawLine(0.0f - f3, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, d7c.h0);
            } else {
                canvas.drawLine(M - f3, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d7c.h0);
            }
        }
        if ((!this.j5 || (ye9Var = this.h2) == null || ye9Var.C != 0.0f) && (this.g5 != null || this.h5 != null)) {
            int M2 = cn.M(10.0f);
            int M3 = cn.M(10.0f);
            int M4 = cn.M(28.0f);
            rn rnVar = this.g5;
            boolean z2 = uo6.a0;
            if (rnVar != null) {
                if (z2) {
                    rnVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    rnVar.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.g5.draw(canvas);
            } else {
                Drawable drawable = this.h5;
                if (z2) {
                    drawable.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    drawable.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.h5.draw(canvas);
            }
        }
        canvas.restore();
    }

    public void setAnimatedEmojiDrawable(rn rnVar) {
        rn rnVar2 = this.g5;
        if (rnVar2 != rnVar) {
            if (rnVar2 != null && this.i5) {
                rnVar2.o(this);
            }
            if (rnVar != null) {
                rnVar.setColorFilter(d7c.p3);
            }
            this.g5 = rnVar;
            if (rnVar != null && this.i5) {
                rnVar.b(this);
            }
        }
    }

    public void setForumIcon(Drawable drawable) {
        this.h5 = drawable;
    }

    public void setTopicIcon(TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        this.f5 = tL_forumTopic;
        boolean z4 = false;
        if (tL_forumTopic != null && tL_forumTopic.closed) {
            z = true;
        } else {
            z = false;
        }
        this.k5 = z;
        if (this.n0) {
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z3 = true;
            } else {
                z3 = false;
            }
            m0(z3);
        }
        if (tL_forumTopic != null && tL_forumTopic.id == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j5 = z2;
        gjc gjcVar = this.o5;
        if (tL_forumTopic != null && this != gjcVar.g1) {
            if (tL_forumTopic.hidden) {
                this.O1 = true;
                this.P1 = d7c.X8;
                this.Q1 = d7c.W8;
                this.R1 = "Unhide";
                this.S1 = 2131743333;
                this.T1 = d7c.w1;
            } else {
                this.O1 = true;
                this.P1 = d7c.W8;
                this.Q1 = d7c.X8;
                this.R1 = "Hide";
                this.S1 = 2131748967;
                this.T1 = d7c.v1;
            }
            invalidate();
        }
        if (this.n0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(nx4.c(getContext(), 1.0f, gjcVar.getThemedColor(d7c.ld), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                rn rnVar = this.g5;
                if (rnVar == null || rnVar.h() != tL_forumTopic.icon_emoji_id) {
                    if (gjcVar.y0) {
                        i = 13;
                    } else {
                        i = 10;
                    }
                    i2 = ((e) gjcVar).currentAccount;
                    setAnimatedEmojiDrawable(new rn(i, i2, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z4 = true;
            }
            m0(z4);
            v();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(nx4.e(tL_forumTopic));
        if (tL_forumTopic != null) {
            z4 = true;
        }
        m0(z4);
        v();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.l5 != null) {
                l0();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void v() {
        super.v();
        l0();
    }
}
