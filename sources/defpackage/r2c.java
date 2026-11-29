package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r2c extends xg3 {
    public boolean b5;
    public int c5;
    public TLRPC.TL_forumTopic d5;
    public wm e5;
    public Drawable f5;
    public boolean g5;
    public boolean h5;
    public boolean i5;
    public Boolean j5;
    public float k5;
    public ValueAnimator l5;
    public final u2c m5;

    public r2c(u2c u2cVar, Context context, boolean z) {
        super(context, z);
        byte b;
        this.m5 = u2cVar;
        this.c5 = -1;
        this.y = false;
        if (u2cVar.isInPreviewMode()) {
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
    public final boolean M() {
        return this.i5;
    }

    public final void o0() {
        Drawable drawable = this.f5;
        boolean z = drawable instanceof tp4;
        u2c u2cVar = this.m5;
        if (z) {
            ((tp4) drawable).a(co2.f(this.k5, u2cVar.getThemedColor(brb.R9), u2cVar.getThemedColor(brb.L7)));
        }
        Drawable[] drawableArr = this.i0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof tp4) {
                ((tp4) drawable2).a(co2.f(this.k5, u2cVar.getThemedColor(brb.R9), u2cVar.getThemedColor(brb.L7)));
            }
        }
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g5 = true;
        wm wmVar = this.e5;
        if (wmVar != null) {
            wmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g5 = false;
        wm wmVar = this.e5;
        if (wmVar != null) {
            wmVar.o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        u09 u09Var;
        int L;
        za zaVar;
        u2c u2cVar = this.m5;
        if (u2cVar.getMessagesController().C2(-u2cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        if (this.l0 && (zaVar = this.r2) != null) {
            f = zaVar.getProgress() * hm.L(30.0f);
        } else {
            f = 0.0f;
        }
        this.G3 = f;
        canvas.save();
        float f2 = this.G3;
        int i = -hm.L(4.0f);
        this.F3 = i;
        canvas.translate(f2, i);
        canvas.drawColor(u2cVar.getThemedColor(brb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.x1, 0.0f);
        if (this.b5) {
            if (this.u2) {
                L = 0;
            } else {
                L = hm.L(this.J);
            }
            boolean z = nd6.a0;
            float f3 = this.x1;
            if (z) {
                canvas.drawLine(0.0f - f3, getMeasuredHeight() - 1, getMeasuredWidth() - L, getMeasuredHeight() - 1, brb.j0);
            } else {
                canvas.drawLine(L - f3, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, brb.j0);
            }
        }
        if ((!this.h5 || (u09Var = this.f2) == null || u09Var.C != 0.0f) && (this.e5 != null || this.f5 != null)) {
            int L2 = hm.L(10.0f);
            int L3 = hm.L(10.0f);
            int L4 = hm.L(28.0f);
            wm wmVar = this.e5;
            boolean z2 = nd6.a0;
            if (wmVar != null) {
                if (z2) {
                    wmVar.setBounds((getWidth() - L2) - L4, L3, getWidth() - L2, L4 + L3);
                } else {
                    wmVar.setBounds(L2, L3, L2 + L4, L4 + L3);
                }
                this.e5.draw(canvas);
            } else {
                Drawable drawable = this.f5;
                if (z2) {
                    drawable.setBounds((getWidth() - L2) - L4, L3, getWidth() - L2, L4 + L3);
                } else {
                    drawable.setBounds(L2, L3, L2 + L4, L4 + L3);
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
            ofFloat.addUpdateListener(new w1c(this, (byte) 1));
            this.l5.setInterpolator(r53.g);
            this.l5.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.k5 = f;
        o0();
    }

    public void setAnimatedEmojiDrawable(wm wmVar) {
        wm wmVar2 = this.e5;
        if (wmVar2 != wmVar) {
            if (wmVar2 != null && this.g5) {
                wmVar2.o(this);
            }
            if (wmVar != null) {
                wmVar.setColorFilter(brb.v3);
            }
            this.e5 = wmVar;
            if (wmVar != null && this.g5) {
                wmVar.b(this);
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
        u2c u2cVar = this.m5;
        if (tL_forumTopic != null && this != u2cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.M1 = true;
                this.N1 = brb.d9;
                this.O1 = brb.c9;
                this.P1 = "Unhide";
                this.Q1 = 2131743507;
                this.R1 = brb.y1;
            } else {
                this.M1 = true;
                this.N1 = brb.c9;
                this.O1 = brb.d9;
                this.P1 = "Hide";
                this.Q1 = 2131749047;
                this.R1 = brb.x1;
            }
            invalidate();
        }
        if (this.l0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(up4.d(getContext(), 1.0f, u2cVar.getThemedColor(brb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                wm wmVar = this.e5;
                if (wmVar == null || wmVar.h() != tL_forumTopic.icon_emoji_id) {
                    if (u2cVar.v0) {
                        i = 13;
                    } else {
                        i = 10;
                    }
                    i2 = ((e) u2cVar).currentAccount;
                    setAnimatedEmojiDrawable(new wm(i, i2, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z4 = true;
            }
            p0(z4);
            z();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(up4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z4 = true;
        }
        p0(z4);
        z();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.j5 != null) {
                o0();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void z() {
        super.z();
        o0();
    }
}
