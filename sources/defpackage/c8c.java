package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class c8c extends yh3 {
    public boolean a5;
    public int b5;
    public TLRPC.TL_forumTopic c5;
    public qm d5;
    public Drawable e5;
    public boolean f5;
    public boolean g5;
    public boolean h5;
    public Boolean i5;
    public float j5;
    public ValueAnimator k5;
    public final f8c l5;

    public c8c(f8c f8cVar, Context context, boolean z) {
        super(context, z);
        byte b;
        this.l5 = f8cVar;
        this.b5 = -1;
        this.x = false;
        if (f8cVar.isInPreviewMode()) {
            b = 11;
        } else {
            b = 50;
        }
        this.I = b;
        this.U = 24.0f;
        this.J = (byte) 64;
        this.K = (byte) 76;
        this.n1 = true;
    }

    @Override
    public final boolean J() {
        return this.h5;
    }

    public final void m0() {
        Drawable drawable = this.e5;
        boolean z = drawable instanceof as4;
        f8c f8cVar = this.l5;
        if (z) {
            ((as4) drawable).a(vo2.f(this.j5, f8cVar.getThemedColor(nwb.R9), f8cVar.getThemedColor(nwb.L7)));
        }
        Drawable[] drawableArr = this.h0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof as4) {
                ((as4) drawable2).a(vo2.f(this.j5, f8cVar.getThemedColor(nwb.R9), f8cVar.getThemedColor(nwb.L7)));
            }
        }
        invalidate();
    }

    public final void n0(boolean z) {
        boolean z2;
        if (this.i5 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        ValueAnimator valueAnimator = this.k5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.k5 = null;
        }
        this.i5 = Boolean.valueOf(z);
        float f = 0.0f;
        if (z2) {
            float f2 = this.j5;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.k5 = ofFloat;
            ofFloat.addUpdateListener(new whb(this, (byte) 11));
            this.k5.setInterpolator(t63.g);
            this.k5.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.j5 = f;
        m0();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5 = true;
        qm qmVar = this.d5;
        if (qmVar != null) {
            qmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5 = false;
        qm qmVar = this.d5;
        if (qmVar != null) {
            qmVar.o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        q69 q69Var;
        int M;
        cb cbVar;
        f8c f8cVar = this.l5;
        if (f8cVar.getMessagesController().B2(-f8cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        if (this.k0 && (cbVar = this.q2) != null) {
            f = cbVar.getProgress() * bm.M(30.0f);
        } else {
            f = 0.0f;
        }
        this.F3 = f;
        canvas.save();
        float f2 = this.F3;
        int i = -bm.M(4.0f);
        this.E3 = i;
        canvas.translate(f2, i);
        canvas.drawColor(f8cVar.getThemedColor(nwb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.w1, 0.0f);
        if (this.a5) {
            if (this.t2) {
                M = 0;
            } else {
                M = bm.M(this.I);
            }
            boolean z = kh6.a0;
            float f3 = this.w1;
            if (z) {
                canvas.drawLine(0.0f - f3, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, nwb.j0);
            } else {
                canvas.drawLine(M - f3, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, nwb.j0);
            }
        }
        if ((!this.g5 || (q69Var = this.e2) == null || q69Var.C != 0.0f) && (this.d5 != null || this.e5 != null)) {
            int M2 = bm.M(10.0f);
            int M3 = bm.M(10.0f);
            int M4 = bm.M(28.0f);
            qm qmVar = this.d5;
            boolean z2 = kh6.a0;
            if (qmVar != null) {
                if (z2) {
                    qmVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    qmVar.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.d5.draw(canvas);
            } else {
                Drawable drawable = this.e5;
                if (z2) {
                    drawable.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    drawable.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.e5.draw(canvas);
            }
        }
        canvas.restore();
    }

    public void setAnimatedEmojiDrawable(qm qmVar) {
        qm qmVar2 = this.d5;
        if (qmVar2 != qmVar) {
            if (qmVar2 != null && this.f5) {
                qmVar2.o(this);
            }
            if (qmVar != null) {
                qmVar.setColorFilter(nwb.v3);
            }
            this.d5 = qmVar;
            if (qmVar != null && this.f5) {
                qmVar.b(this);
            }
        }
    }

    public void setForumIcon(Drawable drawable) {
        this.e5 = drawable;
    }

    public void setTopicIcon(TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        this.c5 = tL_forumTopic;
        boolean z4 = false;
        if (tL_forumTopic != null && tL_forumTopic.closed) {
            z = true;
        } else {
            z = false;
        }
        this.h5 = z;
        if (this.k0) {
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z3 = true;
            } else {
                z3 = false;
            }
            n0(z3);
        }
        if (tL_forumTopic != null && tL_forumTopic.id == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.g5 = z2;
        f8c f8cVar = this.l5;
        if (tL_forumTopic != null && this != f8cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.L1 = true;
                this.M1 = nwb.d9;
                this.N1 = nwb.c9;
                this.O1 = "Unhide";
                this.P1 = 2131743472;
                this.Q1 = nwb.y1;
            } else {
                this.L1 = true;
                this.M1 = nwb.c9;
                this.N1 = nwb.d9;
                this.O1 = "Hide";
                this.P1 = 2131749063;
                this.Q1 = nwb.x1;
            }
            invalidate();
        }
        if (this.k0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(bs4.d(getContext(), 1.0f, f8cVar.getThemedColor(nwb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                qm qmVar = this.d5;
                if (qmVar == null || qmVar.h() != tL_forumTopic.icon_emoji_id) {
                    if (f8cVar.v0) {
                        i = 13;
                    } else {
                        i = 10;
                    }
                    i2 = ((e) f8cVar).currentAccount;
                    setAnimatedEmojiDrawable(new qm(i, i2, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z4 = true;
            }
            n0(z4);
            x();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(bs4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z4 = true;
        }
        n0(z4);
        x();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.i5 != null) {
                m0();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void x() {
        super.x();
        m0();
    }
}
