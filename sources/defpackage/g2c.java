package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g2c extends xf3 {
    public boolean b5;
    public int c5;
    public TLRPC.TL_forumTopic d5;
    public vl e5;
    public Drawable f5;
    public boolean g5;
    public boolean h5;
    public boolean i5;
    public Boolean j5;
    public float k5;
    public ValueAnimator l5;
    public final k2c m5;

    public g2c(k2c k2cVar, Context context, boolean z) {
        super(context, z);
        byte b;
        this.m5 = k2cVar;
        this.c5 = -1;
        this.y = false;
        if (k2cVar.isInPreviewMode()) {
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
    public final void C() {
        super.C();
        n0();
    }

    @Override
    public final boolean N() {
        return this.i5;
    }

    public final void n0() {
        Drawable drawable = this.f5;
        boolean z = drawable instanceof op4;
        k2c k2cVar = this.m5;
        if (z) {
            ((op4) drawable).a(en2.f(this.k5, k2cVar.getThemedColor(pqb.R9), k2cVar.getThemedColor(pqb.L7)));
        }
        Drawable[] drawableArr = this.i0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof op4) {
                ((op4) drawable2).a(en2.f(this.k5, k2cVar.getThemedColor(pqb.R9), k2cVar.getThemedColor(pqb.L7)));
            }
        }
        invalidate();
    }

    public final void o0(boolean z) {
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
            ofFloat.addUpdateListener(new hoa(this, (byte) 29));
            this.l5.setInterpolator(t43.g);
            this.l5.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.k5 = f;
        n0();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g5 = true;
        vl vlVar = this.e5;
        if (vlVar != null) {
            vlVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g5 = false;
        vl vlVar = this.e5;
        if (vlVar != null) {
            vlVar.o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        m09 m09Var;
        int M;
        ya yaVar;
        k2c k2cVar = this.m5;
        if (k2cVar.getMessagesController().B2(-k2cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        if (this.l0 && (yaVar = this.r2) != null) {
            f = yaVar.getProgress() * gl.M(30.0f);
        } else {
            f = 0.0f;
        }
        this.G3 = f;
        canvas.save();
        float f2 = this.G3;
        int i = -gl.M(4.0f);
        this.F3 = i;
        canvas.translate(f2, i);
        canvas.drawColor(k2cVar.getThemedColor(pqb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.x1, 0.0f);
        if (this.b5) {
            if (this.u2) {
                M = 0;
            } else {
                M = gl.M(this.J);
            }
            boolean z = sc6.a0;
            float f3 = this.x1;
            if (z) {
                canvas.drawLine(0.0f - f3, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, pqb.j0);
            } else {
                canvas.drawLine(M - f3, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, pqb.j0);
            }
        }
        if ((!this.h5 || (m09Var = this.f2) == null || m09Var.C != 0.0f) && (this.e5 != null || this.f5 != null)) {
            int M2 = gl.M(10.0f);
            int M3 = gl.M(10.0f);
            int M4 = gl.M(28.0f);
            vl vlVar = this.e5;
            boolean z2 = sc6.a0;
            if (vlVar != null) {
                if (z2) {
                    vlVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    vlVar.setBounds(M2, M3, M2 + M4, M4 + M3);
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

    public void setAnimatedEmojiDrawable(vl vlVar) {
        vl vlVar2 = this.e5;
        if (vlVar2 != vlVar) {
            if (vlVar2 != null && this.g5) {
                vlVar2.o(this);
            }
            if (vlVar != null) {
                vlVar.setColorFilter(pqb.v3);
            }
            this.e5 = vlVar;
            if (vlVar != null && this.g5) {
                vlVar.b(this);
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
            o0(z3);
        }
        if (tL_forumTopic != null && tL_forumTopic.id == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.h5 = z2;
        k2c k2cVar = this.m5;
        if (tL_forumTopic != null && this != k2cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.M1 = true;
                this.N1 = pqb.d9;
                this.O1 = pqb.c9;
                this.P1 = "Unhide";
                this.Q1 = 2131743531;
                this.R1 = pqb.y1;
            } else {
                this.M1 = true;
                this.N1 = pqb.c9;
                this.O1 = pqb.d9;
                this.P1 = "Hide";
                this.Q1 = 2131749071;
                this.R1 = pqb.x1;
            }
            invalidate();
        }
        if (this.l0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(pp4.d(getContext(), 1.0f, k2cVar.getThemedColor(pqb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                vl vlVar = this.e5;
                if (vlVar == null || vlVar.h() != tL_forumTopic.icon_emoji_id) {
                    if (k2cVar.v0) {
                        i = 13;
                    } else {
                        i = 10;
                    }
                    i2 = ((e) k2cVar).currentAccount;
                    setAnimatedEmojiDrawable(new vl(i, i2, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z4 = true;
            }
            o0(z4);
            C();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(pp4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z4 = true;
        }
        o0(z4);
        C();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.j5 != null) {
                n0();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
