package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class hf2 implements qv7 {
    public int E;
    public int F;
    public final ImageReceiver G;
    public TLRPC.Chat H;
    public TLRPC.TL_forumTopic I;
    public long J;
    public AnimatorSet K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public float P;
    public long Q;
    public float R;
    public boolean S;
    public float T;
    public final View U;
    public long V;
    public boolean W;
    public boolean X;
    public final boolean Y;
    public hp1 Z;
    public int a;
    public long a0;
    public int b;
    public es1 b0;
    public int c;
    public boolean c0;
    public float d;
    public final u03 d0;
    public final Paint e;
    public final int[] e0;
    public final TextPaint f;
    public final int f0;
    public final int g0;
    public final TextPaint h;
    public final int h0;
    public final long i0;
    public final long j0;
    public final cyb k0;
    public final aia l0;
    public qm m0;
    public final Paint n;
    public os4 n0;
    public int o0;
    public int p0;
    public float q0;
    Path r;
    public StaticLayout s;
    public StaticLayout w;
    public StaticLayout x;
    public int y;

    public hf2(int i, View view, long j, int i2, int i3, long j2, cyb cybVar) {
        Paint paint = new Paint(1);
        this.e = paint;
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.h = textPaint2;
        Paint paint2 = new Paint(1);
        this.n = paint2;
        this.r = new Path();
        this.J = 0L;
        this.c0 = true;
        u03 u03Var = new u03(null, null, true);
        this.d0 = u03Var;
        this.e0 = new int[3];
        this.q0 = 1.0f;
        this.U = view;
        this.f0 = i;
        this.j0 = j;
        this.g0 = i2;
        this.h0 = i3;
        this.i0 = j2;
        this.Y = oj7.s1(i).v2(j);
        this.k0 = cybVar;
        this.l0 = new aia(cybVar);
        this.G = new ImageReceiver(view);
        paint.setStrokeWidth(bm.O(2.8f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        u03Var.y = 3;
        u03Var.G = (byte) 1;
        u03Var.e = textPaint;
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setTypeface(bm.o());
        textPaint2.setTextSize(bm.M(14.0f));
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static TLRPC.Dialog c(long j, int i, int i2, boolean z, int[] iArr) {
        ArrayList W0;
        TLRPC.Dialog c;
        TLRPC.Dialog c2;
        oj7 s1 = oj7.s1(k5.a(ilc.t0).a);
        SparseArray sparseArray = s1.w;
        iArr[0] = 0;
        iArr[1] = i;
        iArr[2] = i2;
        if (i2 != 0) {
            ti7 ti7Var = (ti7) s1.L0.get(i2);
            if (ti7Var != null) {
                W0 = ti7Var.k;
            } else {
                return null;
            }
        } else {
            W0 = s1.W0(i);
        }
        for (int i3 = 0; i3 < W0.size(); i3++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i3);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(-dialog.id));
            if (M0 != null && dialog.id != j && dialog.unread_count > 0 && si3.x(dialog) && !M0.megagroup && !s1.G2(dialog.id, false) && s1.E1(M0.restriction_reason) == null) {
                return dialog;
            }
        }
        if (z) {
            if (i2 != 0) {
                for (int i4 = 0; i4 < s1.I0.size(); i4++) {
                    int i5 = ((ti7) s1.I0.get(i4)).a;
                    if (i2 != i5 && (c2 = c(j, i, i5, false, iArr)) != null) {
                        iArr[0] = 1;
                        return c2;
                    }
                }
            }
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                int keyAt = sparseArray.keyAt(i6);
                if (i != keyAt && (c = c(j, keyAt, 0, false, iArr)) != null) {
                    iArr[0] = 1;
                    return c;
                }
            }
            return null;
        }
        return null;
    }

    public final void a(android.graphics.Canvas r39, defpackage.es1 r40, float r41, float r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf2.a(android.graphics.Canvas, es1, float, float):void");
    }

    public final void b(Canvas canvas, int i, int i2) {
        Paint paint;
        int i3 = gyb.Gl;
        cyb cybVar = this.k0;
        int u0 = gyb.u0(i3, cybVar);
        TextPaint textPaint = this.h;
        textPaint.setColor(u0);
        if (cybVar != null) {
            paint = cybVar.c("paintChatComposeBackground");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = gyb.U0("paintChatComposeBackground");
        }
        int alpha = paint.getAlpha();
        int alpha2 = textPaint.getAlpha();
        paint.setAlpha((int) (alpha * this.T));
        if (this.w != null) {
            float f = this.L;
            if (f < 1.0f) {
                textPaint.setAlpha((int) ((1.0f - f) * alpha2 * this.T));
                float height = ((((i2 - i) - this.w.getHeight()) / 2.0f) + i) - (bm.M(10.0f) * this.L);
                canvas.save();
                canvas.translate((this.c - this.E) / 2.0f, height);
                this.w.draw(canvas);
                canvas.restore();
            }
        }
        if (this.x != null) {
            float f2 = this.L;
            if (f2 > 0.0f) {
                textPaint.setAlpha((int) (alpha2 * f2 * this.T));
                float M = ((1.0f - this.L) * bm.M(10.0f)) + (((i2 - i) - this.x.getHeight()) / 2.0f) + i;
                canvas.save();
                canvas.translate((this.c - this.F) / 2.0f, M);
                this.x.draw(canvas);
                canvas.restore();
            }
        }
        textPaint.setAlpha(alpha2);
        paint.setAlpha(alpha);
    }

    public final void d(boolean z, final es1 es1Var) {
        AnimatorSet animatorSet = this.K;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.K.cancel();
        }
        float f = this.L;
        if (z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final hf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    es1 es1Var2 = es1Var;
                    hf2 hf2Var = this.b;
                    switch (b) {
                        case 0:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            hf2Var.U.invalidate();
                            return;
                        case 1:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        case 2:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        case 3:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        default:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            hf2Var.U.invalidate();
                            es1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat.setInterpolator(f73.h);
            ofFloat.setDuration(250L);
            this.M = 0.0f;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final hf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    es1 es1Var2 = es1Var;
                    hf2 hf2Var = this.b;
                    switch (b) {
                        case 0:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            hf2Var.U.invalidate();
                            return;
                        case 1:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        case 2:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        case 3:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        default:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            hf2Var.U.invalidate();
                            es1Var2.invalidate();
                            return;
                    }
                }
            });
            f73 f73Var = f73.j;
            ofFloat2.setInterpolator(f73Var);
            ofFloat2.setDuration(180L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, -0.5f);
            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final hf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    es1 es1Var2 = es1Var;
                    hf2 hf2Var = this.b;
                    switch (b) {
                        case 0:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            hf2Var.U.invalidate();
                            return;
                        case 1:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        case 2:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        case 3:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        default:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            hf2Var.U.invalidate();
                            es1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat3.setInterpolator(f73Var);
            ofFloat3.setDuration(120L);
            ValueAnimator ofFloat4 = ValueAnimator.ofFloat(-0.5f, 0.0f);
            ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final hf2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b = r3;
                    es1 es1Var2 = es1Var;
                    hf2 hf2Var = this.b;
                    switch (b) {
                        case 0:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            hf2Var.U.invalidate();
                            return;
                        case 1:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        case 2:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        case 3:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            return;
                        default:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            hf2Var.U.invalidate();
                            es1Var2.invalidate();
                            return;
                    }
                }
            });
            ofFloat4.setInterpolator(f73Var);
            ofFloat4.setDuration(100L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.K = animatorSet2;
            animatorSet2.addListener(new v5(this, es1Var, (byte) 17));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(ofFloat2, ofFloat3, ofFloat4);
            this.K.playTogether(ofFloat, animatorSet3);
            this.K.start();
            return;
        }
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final hf2 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                es1 es1Var2 = es1Var;
                hf2 hf2Var = this.b;
                switch (b) {
                    case 0:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        hf2Var.U.invalidate();
                        return;
                    case 1:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        return;
                    case 2:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        return;
                    case 3:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        return;
                    default:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        hf2Var.U.invalidate();
                        es1Var2.invalidate();
                        return;
                }
            }
        });
        ofFloat5.setInterpolator(f73.f);
        ofFloat5.setDuration(220L);
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.K = animatorSet4;
        animatorSet4.playTogether(ofFloat5);
        this.K.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.Dialog dialog;
        if (this.a0 != 0 && (dialog = (TLRPC.Dialog) oj7.s1(this.f0).T.f(this.a0)) != null) {
            int i3 = dialog.unread_count;
            boolean z = true;
            this.d0.c(i3, true);
            if (i3 <= 0) {
                z = false;
            }
            this.c0 = z;
            es1 es1Var = this.b0;
            if (es1Var != null) {
                es1Var.invalidate();
            }
        }
    }

    public final void e() {
        boolean z;
        boolean z2 = false;
        this.W = false;
        this.I = null;
        long j = this.j0;
        int i = this.g0;
        int i2 = this.h0;
        int[] iArr = this.e0;
        TLRPC.Dialog c = c(j, i, i2, true, iArr);
        if (c != null) {
            this.a0 = c.id;
            if (iArr[0] == 1) {
                z = true;
            } else {
                z = false;
            }
            this.X = z;
            this.a = iArr[1];
            this.b = iArr[2];
            this.S = false;
            int i3 = this.f0;
            TLRPC.Chat M0 = oj7.s1(i3).M0(Long.valueOf(-c.id));
            this.H = M0;
            if (M0 == null) {
                this.H = oj7.s1(i3).M0(Long.valueOf(c.id));
            }
            ad0 ad0Var = new ad0((cyb) null);
            ad0Var.p(this.H);
            this.G.d0(vt5.a(1, this.H), "50_50", ad0Var, null, ilc.h(0).f(), 0);
            oj7.s1(i3).r0(c.id, 0, null);
            int i4 = c.unread_count;
            this.d0.c(i4, false);
            if (i4 > 0) {
                z2 = true;
            }
            this.c0 = z2;
            return;
        }
        this.H = null;
        this.X = false;
        this.S = true;
    }

    public final void f(TLRPC.Chat chat) {
        boolean z;
        int i;
        if (chat == null) {
            e();
            return;
        }
        this.a0 = -chat.id;
        int[] iArr = this.e0;
        boolean z2 = false;
        if (iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        this.X = z;
        this.a = iArr[1];
        this.b = iArr[2];
        this.S = false;
        this.H = chat;
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.p(this.H);
        this.G.d0(vt5.a(1, this.H), "50_50", ad0Var, null, ilc.h(0).f(), 0);
        int i2 = this.f0;
        oj7.s1(i2).r0(-chat.id, 0, null);
        TLRPC.Dialog S0 = oj7.s1(i2).S0(-chat.id);
        if (S0 == null) {
            i = 0;
        } else {
            i = S0.unread_count;
        }
        this.d0.c(i, false);
        if (i > 0) {
            z2 = true;
        }
        this.c0 = z2;
        this.W = true;
        this.I = null;
    }

    public final void g() {
        TLRPC.TL_forumTopic tL_forumTopic;
        qm qmVar;
        es1 es1Var;
        es1 es1Var2;
        qm qmVar2;
        TLRPC.Message message;
        TLRPC.Message message2;
        boolean z = false;
        this.W = false;
        this.X = false;
        os4 os4Var = null;
        this.H = null;
        this.a0 = 0L;
        ImageReceiver imageReceiver = this.G;
        imageReceiver.f();
        int i = this.f0;
        ArrayList l = oj7.s1(i).j4.l(-this.j0);
        if (l != null && l.size() > 1) {
            tL_forumTopic = null;
            for (int i2 = 0; i2 < l.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) l.get(i2);
                if (tL_forumTopic2.id != this.i0 && !tL_forumTopic2.hidden && tL_forumTopic2.unread_count > 0 && (tL_forumTopic == null || ((message = tL_forumTopic2.topMessage) != null && (message2 = tL_forumTopic.topMessage) != null && message.date > message2.date))) {
                    tL_forumTopic = tL_forumTopic2;
                }
            }
        } else {
            tL_forumTopic = null;
        }
        if (tL_forumTopic != null) {
            this.S = false;
            this.I = tL_forumTopic;
            int i3 = tL_forumTopic.id;
            cyb cybVar = this.k0;
            if (i3 == 1) {
                es1 es1Var3 = this.b0;
                if (es1Var3 != null && (qmVar2 = this.m0) != null) {
                    qmVar2.o(es1Var3);
                }
                this.m0 = null;
                Context context = this.U.getContext();
                int i4 = gyb.ld;
                os4 c = ps4.c(context, 1.0f, gyb.u0(i4, cybVar), true);
                if (c != null) {
                    os4Var = c;
                }
                this.n0 = os4Var;
                this.o0 = gyb.u0(i4, cybVar);
                imageReceiver.g0(c);
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                qm qmVar3 = this.m0;
                if (qmVar3 == null || qmVar3.h() != tL_forumTopic.icon_emoji_id) {
                    qm qmVar4 = this.m0;
                    if (qmVar4 != null && (es1Var = this.b0) != null) {
                        qmVar4.o(es1Var);
                    }
                    qm qmVar5 = new qm(22, i, tL_forumTopic.icon_emoji_id);
                    this.m0 = qmVar5;
                    int u0 = gyb.u0(gyb.Tc, cybVar);
                    this.p0 = u0;
                    qmVar5.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                qm qmVar6 = this.m0;
                if (qmVar6 != null && (es1Var2 = this.b0) != null) {
                    qmVar6.b(es1Var2);
                }
                imageReceiver.g0(null);
            } else {
                es1 es1Var4 = this.b0;
                if (es1Var4 != null && (qmVar = this.m0) != null) {
                    qmVar.o(es1Var4);
                }
                this.m0 = null;
                imageReceiver.g0(ps4.e(tL_forumTopic));
            }
            int i5 = tL_forumTopic.unread_count;
            this.d0.c(i5, false);
            if (i5 > 0) {
                z = true;
            }
            this.c0 = z;
            return;
        }
        this.I = null;
        this.S = true;
    }
}
