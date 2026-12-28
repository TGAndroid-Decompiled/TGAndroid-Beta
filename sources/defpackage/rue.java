package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rue extends xi3 {
    public boolean e5;
    public int f5;
    public TLRPC.TL_forumTopic g5;
    public cn h5;
    public Drawable i5;
    public boolean j5;
    public boolean k5;
    public boolean l5;
    public Boolean m5;
    public float n5;
    public ValueAnimator o5;
    public final uue p5;

    public rue(uue uueVar, Context context, boolean z) {
        super(context, z);
        byte b;
        this.p5 = uueVar;
        this.f5 = -1;
        this.x = false;
        if (uueVar.isInPreviewMode()) {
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
    public final boolean K() {
        return this.l5;
    }

    public final void o0() {
        Drawable drawable = this.i5;
        boolean z = drawable instanceof jt4;
        uue uueVar = this.p5;
        if (z) {
            ((jt4) drawable).a(ro2.f(this.n5, uueVar.getThemedColor(aje.L9), uueVar.getThemedColor(aje.F7)));
        }
        Drawable[] drawableArr = this.k0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof jt4) {
                ((jt4) drawable2).a(ro2.f(this.n5, uueVar.getThemedColor(aje.L9), uueVar.getThemedColor(aje.F7)));
            }
        }
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j5 = true;
        cn cnVar = this.h5;
        if (cnVar != null) {
            cnVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j5 = false;
        cn cnVar = this.h5;
        if (cnVar != null) {
            cnVar.o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        u69 u69Var;
        int M;
        ab abVar;
        uue uueVar = this.p5;
        if (uueVar.getMessagesController().F2(-uueVar.a)) {
            super.onDraw(canvas);
            return;
        }
        if (this.n0 && (abVar = this.u2) != null) {
            f = abVar.getProgress() * nm.M(30.0f);
        } else {
            f = 0.0f;
        }
        this.J3 = f;
        canvas.save();
        float f2 = this.J3;
        int i = -nm.M(4.0f);
        this.I3 = i;
        canvas.translate(f2, i);
        canvas.drawColor(uueVar.getThemedColor(aje.X5));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.z1, 0.0f);
        if (this.e5) {
            if (this.x2) {
                M = 0;
            } else {
                M = nm.M(this.L);
            }
            boolean z = ki6.a0;
            float f3 = this.z1;
            if (z) {
                canvas.drawLine(0.0f - f3, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, aje.h0);
            } else {
                canvas.drawLine(M - f3, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, aje.h0);
            }
        }
        if ((!this.k5 || (u69Var = this.i2) == null || u69Var.C != 0.0f) && (this.h5 != null || this.i5 != null)) {
            int M2 = nm.M(10.0f);
            int M3 = nm.M(10.0f);
            int M4 = nm.M(28.0f);
            cn cnVar = this.h5;
            boolean z2 = ki6.a0;
            if (cnVar != null) {
                if (z2) {
                    cnVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    cnVar.setBounds(M2, M3, M2 + M4, M4 + M3);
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

    public final void p0(boolean z) {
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
            ofFloat.addUpdateListener(new ogb(this, (byte) 14));
            this.o5.setInterpolator(h63.g);
            this.o5.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.n5 = f;
        o0();
    }

    public void setAnimatedEmojiDrawable(cn cnVar) {
        cn cnVar2 = this.h5;
        if (cnVar2 != cnVar) {
            if (cnVar2 != null && this.j5) {
                cnVar2.o(this);
            }
            if (cnVar != null) {
                cnVar.setColorFilter(aje.p3);
            }
            this.h5 = cnVar;
            if (cnVar != null && this.j5) {
                cnVar.b(this);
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
            p0(z3);
        }
        if (tL_forumTopic != null && tL_forumTopic.id == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.k5 = z2;
        uue uueVar = this.p5;
        if (tL_forumTopic != null && this != uueVar.g1) {
            if (tL_forumTopic.hidden) {
                this.O1 = true;
                this.P1 = aje.X8;
                this.Q1 = aje.W8;
                this.R1 = "Unhide";
                this.S1 = 2131743333;
                this.T1 = aje.w1;
            } else {
                this.O1 = true;
                this.P1 = aje.W8;
                this.Q1 = aje.X8;
                this.R1 = "Hide";
                this.S1 = 2131748967;
                this.T1 = aje.v1;
            }
            invalidate();
        }
        if (this.n0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(kt4.c(getContext(), 1.0f, uueVar.getThemedColor(aje.ld), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                cn cnVar = this.h5;
                if (cnVar == null || cnVar.h() != tL_forumTopic.icon_emoji_id) {
                    if (uueVar.y0) {
                        i = 13;
                    } else {
                        i = 10;
                    }
                    i2 = ((e) uueVar).currentAccount;
                    setAnimatedEmojiDrawable(new cn(i, i2, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z4 = true;
            }
            p0(z4);
            w();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(kt4.e(tL_forumTopic));
        if (tL_forumTopic != null) {
            z4 = true;
        }
        p0(z4);
        w();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.m5 != null) {
                o0();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void w() {
        super.w();
        o0();
    }
}
