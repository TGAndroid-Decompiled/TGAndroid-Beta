package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public class i92 extends FrameLayout implements v94, kp7, tqb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final tvb G;
    public final zv1 H;
    public final x4b[] I;
    public final rc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public x4b O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final fn0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final rla d0;
    public final e92 e;
    public final wqb e0;
    public final boolean f;
    public boolean f0;
    public final um g0;
    public final nt1 h;
    public final um h0;
    public final v51 i0;
    public final a92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final nt1 r;
    public String r0;
    public final jo s;
    public Drawable s0;
    public Drawable t0;
    public Drawable u0;
    public boolean v0;
    public final AtomicReference w;
    public PorterDuffColorFilter w0;
    public final ImageView x;
    public PorterDuffColorFilter x0;
    public final ImageView y;
    public int y0;
    public int z0;

    public i92(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.wqb r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i92.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, wqb):void");
    }

    private void setTypingAnimation(boolean z) {
        zv1 zv1Var = this.H;
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            int i = 0;
            x4b[] x4bVarArr = this.I;
            if (z) {
                try {
                    int intValue = ye7.t1(this.K).E1(zv1Var.a(), zv1Var.s4).intValue();
                    x4b x4bVar = x4bVarArr[intValue];
                    if (x4bVar != null) {
                        wqb wqbVar = this.e0;
                        if (intValue == 5) {
                            nt1Var.g(x4bVar, "**oo**");
                            x4bVarArr[intValue].b(brb.v0(brb.pa, wqbVar));
                            nt1Var.setLeftDrawable((Drawable) null);
                        } else {
                            nt1Var.g(null, null);
                            x4bVarArr[intValue].b(brb.v0(brb.pa, wqbVar));
                            nt1Var.setLeftDrawable(x4bVarArr[intValue]);
                        }
                        this.O = x4bVarArr[intValue];
                        while (i < x4bVarArr.length) {
                            x4b x4bVar2 = x4bVarArr[i];
                            if (x4bVar2 != null) {
                                if (i == intValue) {
                                    x4bVar2.d();
                                } else {
                                    x4bVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            }
            this.O = null;
            nt1Var.setLeftDrawable((Drawable) null);
            nt1Var.g(null, null);
            while (i < x4bVarArr.length) {
                x4b x4bVar3 = x4bVarArr[i];
                if (x4bVar3 != null) {
                    x4bVar3.e();
                }
                i++;
            }
        }
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        ImageView imageView;
        int i2;
        if (i == 0 && (imageView = this.x) != null) {
            imageView.setAlpha(f);
            float f3 = 0.85f * f;
            imageView.setScaleX(f3);
            imageView.setScaleY(f3);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int L;
        float f;
        int i;
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            TLRPC.User i2 = zv1Var.i();
            TLRPC.Chat chat = zv1Var.e;
            if (zv1Var.g4 == 3) {
                long f7 = zv1Var.f7();
                if (f7 >= 0) {
                    user = zv1Var.getMessagesController().Y1(Long.valueOf(f7));
                    chat = null;
                } else {
                    chat = zv1Var.getMessagesController().N0(Long.valueOf(-f7));
                    user = null;
                }
            } else {
                user = i2;
            }
            rc0 rc0Var = this.J;
            e92 e92Var = this.e;
            if (user != null) {
                rc0Var.q(user);
                if (nec.B(user)) {
                    rc0Var.p = 0.8f;
                    rc0Var.f(12);
                    if (e92Var != null) {
                        e92Var.setAnimatedEmojiDrawable(null);
                        e92Var.n(null, null, rc0Var, user);
                    }
                } else if (nec.u(user)) {
                    rc0Var.p = 0.8f;
                    rc0Var.f(21);
                    if (e92Var != null) {
                        e92Var.setAnimatedEmojiDrawable(null);
                        e92Var.n(null, null, rc0Var, user);
                    }
                } else if (nec.D(user) && zv1Var.g4 == 3) {
                    rc0Var.p = 0.8f;
                    rc0Var.f(22);
                    if (e92Var != null) {
                        e92Var.setAnimatedEmojiDrawable(null);
                        e92Var.n(null, null, rc0Var, user);
                    }
                } else if (nec.D(user)) {
                    rc0Var.p = 0.8f;
                    rc0Var.f(1);
                    if (e92Var != null) {
                        e92Var.setAnimatedEmojiDrawable(null);
                        e92Var.n(null, null, rc0Var, user);
                    }
                } else {
                    rc0Var.p = 1.0f;
                    if (e92Var != null) {
                        e92Var.setAnimatedEmojiDrawable(null);
                        e92Var.a.V(user, rc0Var, null, true, 3, false);
                    }
                }
            } else if (de2.p0(chat)) {
                long c = zv1Var.c();
                int i3 = this.K;
                if (de2.A(i3, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User Y1 = zv1Var.getMessagesController().Y1(Long.valueOf(c));
                        rc0Var.q(Y1);
                        e92Var.setAnimatedEmojiDrawable(null);
                        e92Var.g(Y1, rc0Var);
                    } else {
                        TLRPC.Chat N0 = zv1Var.getMessagesController().N0(Long.valueOf(-c));
                        rc0Var.p(N0);
                        e92Var.setAnimatedEmojiDrawable(null);
                        e92Var.g(N0, rc0Var);
                    }
                } else {
                    e92Var.setAnimatedEmojiDrawable(null);
                    up4.o(i3, chat, rc0Var, e92Var);
                }
                e92Var.setRoundRadius(hm.L(21.0f));
            } else if (chat != null) {
                rc0Var.p = 1.0f;
                rc0Var.p(chat);
                if (e92Var != null) {
                    e92Var.setAnimatedEmojiDrawable(null);
                    e92Var.g(chat, rc0Var);
                    if (chat.forum) {
                        if (ye7.t1(aec.t0).P1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        L = hm.L(f);
                    } else {
                        L = hm.L(21.0f);
                    }
                    e92Var.setRoundRadius(L);
                }
            }
        }
    }

    public final um c(long j) {
        if (j == 0) {
            return null;
        }
        um umVar = this.h0;
        umVar.j(j, false);
        umVar.k(Integer.valueOf(brb.v0(brb.qi, this.e0)));
        int L = hm.L(1.0f);
        umVar.J = 0;
        umVar.K = L;
        return umVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == op7.l4) {
            nt1 nt1Var = this.h;
            if (nt1Var != null) {
                nt1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == op7.h3) {
            n(true);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        float a = this.i0.a(0.02f);
        canvas.scale(a, a, getPivotX(), getHeight() - (a.getCurrentActionBarHeight() / 2.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.l0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (view == this.e) {
            boolean z2 = false;
            ImageView imageView = this.x;
            if (imageView != null && imageView.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView2 = this.y;
            if (imageView2 != null && imageView2.getVisibility() == 0) {
                z2 = true;
            }
            if (z || z2) {
                RectF rectF = hm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-hm.L(3.0f), -hm.L(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - hm.N(0.33f), imageView.getScaleX() * hm.N(12.0f), brb.Gm);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * hm.N(7.66f), brb.Gm);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i92.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        tvb tvbVar = this.G;
        if (tvbVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            fn0 fn0Var = this.a;
            if (!z2) {
                fn0Var.a(true, z);
                tvbVar.b(i);
                return;
            }
            fn0Var.a(false, z);
        }
    }

    public df0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public rla getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            return nt1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            return nt1Var;
        }
        jo joVar = this.s;
        if (joVar != null) {
            return joVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public yoa getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int L;
        float f = 0.0f;
        nt1 nt1Var = this.h;
        if (nt1Var != null) {
            f = Math.max(0.0f, nt1Var.getExactWidthIncludeDrawables());
        }
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            f = Math.max(f, nt1Var2.getExactWidthIncludeDrawables());
        }
        e92 e92Var = this.e;
        if (e92Var != null && e92Var.getVisibility() == 0) {
            L = hm.L(70.0f);
        } else {
            L = hm.L(34.0f);
        }
        return (int) (f + L);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = uw3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232816).mutate();
                this.t0 = mutate;
                int i4 = brb.qi;
                wqb wqbVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                asb.x(this, mutate, i4, wqbVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232817).mutate();
                this.u0 = mutate2;
                asb.x(this, mutate2, brb.ri, this.e0, mode);
                this.h.j(new go2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = nd6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof rw9) {
                this.h.j(null);
                this.o0 = false;
                this.r0 = null;
            }
        } else {
            this.p0 = true;
            if (z) {
                i = 0;
            } else if (z2) {
                i = 1;
            } else {
                i = 2;
            }
            if (!(this.h.getRightDrawable2() instanceof rw9) || ((rw9) this.h.getRightDrawable2()).f != i) {
                rw9 rw9Var = new rw9(i);
                if (i == 2) {
                    i2 = brb.p7;
                } else {
                    i2 = brb.B8;
                }
                rw9Var.b(brb.v0(i2, this.e0));
                this.h.j(rw9Var);
                if (i == 2) {
                    i3 = 2131744968;
                } else {
                    i3 = 2131745558;
                }
                this.r0 = nd6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && fh3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof vm) && (((vm) this.h.getRightDrawable()).a instanceof wm)) {
                ((wm) ((vm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (fh3.f(emojiStatus) != 0) {
                this.g0.j(fh3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232313).mutate();
                this.s0 = mutate3;
                asb.x(this, mutate3, brb.qi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(brb.v0(brb.qi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = nd6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.m(z6);
        }
    }

    public final void i(int i, int i2) {
        nt1 nt1Var = this.h;
        asb.q(nt1Var);
        nt1 nt1Var2 = this.r;
        asb.q(nt1Var2);
        nt1Var.setTextColor(i);
        nt1Var2.setTextColor(i2);
        nt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        nt1 nt1Var = this.h;
        nt1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = nd6.M0(2131747596, null);
            } else {
                this.r0 = null;
            }
            nt1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.m(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        rc0 rc0Var = this.J;
        rc0Var.q(user);
        boolean B = nec.B(user);
        e92 e92Var = this.e;
        if (B) {
            rc0Var.f(12);
            rc0Var.p = 0.8f;
            if (e92Var != null) {
                e92Var.n(null, null, rc0Var, user);
            }
        } else if (nec.u(user)) {
            rc0Var.f(21);
            rc0Var.p = 0.8f;
            if (e92Var != null) {
                e92Var.n(null, null, rc0Var, user);
            }
        } else if (nec.D(user) && !z) {
            rc0Var.f(1);
            rc0Var.p = 0.8f;
            if (e92Var != null) {
                e92Var.n(null, null, rc0Var, user);
            }
        } else {
            rc0Var.p = 1.0f;
            if (e92Var != null) {
                e92Var.g(user, rc0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = nd6.M0(2131742832, null);
        } else if (i == 1) {
            str = nd6.M0(2131751742, null);
        } else if (i == 5) {
            str = nd6.M0(2131743433, null);
        } else if (i == 4) {
            str = nd6.M0(2131751740, null);
        } else {
            str = null;
        }
        wqb wqbVar = this.e0;
        jo joVar = this.s;
        nt1 nt1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (nt1Var != null) {
                    nt1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        nt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            asb.W(nt1Var, i2, wqbVar);
                            nt1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (joVar != null) {
                    joVar.c(charSequence, !nd6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        joVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            asb.U(joVar, i3, wqbVar);
                            joVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (nt1Var != null) {
            if (this.a0 == null) {
                this.a0 = nt1Var.getText();
            }
            nt1Var.k(str);
            Integer num3 = this.c0;
            if (num3 != null) {
                nt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = brb.B8;
                asb.W(nt1Var, i4, wqbVar);
                nt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (joVar != null) {
            if (this.a0 == null) {
                this.a0 = joVar.getText();
            }
            joVar.c(str, !nd6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                joVar.setTextColor(num4.intValue());
            } else {
                int i5 = brb.B8;
                asb.U(joVar, i5, wqbVar);
                joVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.m(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = zv1Var.r8;
            if (chatFull != null) {
                int i = this.K;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
                    if (z && chatFull.participants_count > 200) {
                        this.V = chatFull.online_count;
                        return;
                    }
                    return;
                }
                for (int i2 = 0; i2 < chatFull.participants.participants.size(); i2++) {
                    TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (Y1 != null && (userStatus = Y1.status) != null && ((userStatus.expires > currentTime || Y1.id == aec.h(i).e()) && Y1.status.expires > 10000)) {
                        this.V++;
                    }
                }
            }
        }
    }

    public final void n(boolean z) {
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        boolean[] zArr;
        String G;
        TLRPC.ChatParticipants chatParticipants;
        int i2;
        String S;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ArrayList l;
        int i8;
        int i9;
        wqb wqbVar = this.e0;
        boolean[] zArr2 = this.S;
        jo joVar = this.s;
        nt1 nt1Var = this.r;
        nt1 nt1Var2 = this.h;
        int i10 = this.K;
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            if (zv1Var.g4 == 6) {
                String str = zv1Var.e4.link;
                r51[] r51VarArr = r51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i11 = zv1Var.i();
            TLRPC.Chat chat = zv1Var.e;
            if (nec.D(i11) && zv1Var.g4 == 0 && zv1Var.getMessagesController().G1().c() >= 3 && (this.v0 || ye7.f1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((nec.D(i11) && !z2) || nec.B(i11) || ((i11 != null && i11.id == 489000) || ((i = zv1Var.g4) != 0 && i != 8))) && zv1Var.g4 != 3) {
                if (getSubtitleTextView().getVisibility() != 8) {
                    getSubtitleTextView().setVisibility(8);
                    return;
                }
                return;
            }
            if (z2) {
                if (getSubtitleTextView().getVisibility() != 0) {
                    i9 = 0;
                    getSubtitleTextView().setVisibility(0);
                } else {
                    i9 = 0;
                }
                if (!this.v0) {
                    ye7.f1().edit().putInt("savedmsgschatshint", ye7.f1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence D1 = ye7.t1(i10).D1(zv1Var.a(), zv1Var.s4, false);
            CharSequence charSequence = "";
            if (D1 != null) {
                D1 = TextUtils.replace(D1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (D1 != null && D1.length() != 0 && (!de2.T(chat) || chat.megagroup)) {
                if (zv1Var.k8() && nt1Var2.getTag() != null) {
                    nt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nt1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.R.addListener(new h92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        nt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer E1 = ye7.t1(i10).E1(zv1Var.a(), zv1Var.s4);
                if (E1 != null && E1.intValue() == 5) {
                    charSequence = uw3.m(D1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = D1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (zv1Var.k8() && !zv1Var.x4) {
                if (nt1Var2.getTag() == null) {
                    nt1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.R;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.R = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(nt1Var2, property2, hm.L(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new h92(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    nt1Var2.setTranslationY(hm.L(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i12 = zv1Var.g4;
                if (i12 == 8) {
                    if (zv1Var.i4) {
                        charSequence = nd6.M0(2131752152, null);
                        z4 = false;
                    } else {
                        if (zv1Var.c() == 0) {
                            s1c s1cVar = zv1Var.getMessagesController().h4;
                            long j = -zv1Var.a();
                            if (s1cVar.e(j) && (l = s1cVar.l(j)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = nd6.H(',', "Chats", i7);
                            } else {
                                G = nd6.M0(2131752152, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = ye7.t1(i10).h4.f(chat.id, zv1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = nd6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = nd6.a0(null, null, 2131743635, up4.j(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i12 == 3) {
                        gw9 G1 = zv1Var.getMessagesController().G1();
                        long f7 = zv1Var.f7();
                        ArrayList arrayList = G1.j;
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList.size()) {
                                fw9 fw9Var = (fw9) arrayList.get(i13);
                                if (fw9Var.a == f7) {
                                    i5 = fw9Var.e;
                                    break;
                                }
                                i13++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = nd6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (zv1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = ye7.t1(i10).h4.f(chat.id, zv1Var.c());
                            if (f2 != null) {
                                i3 = 1;
                                i4 = f2.totalMessagesCount - 1;
                            } else {
                                i3 = 1;
                                i4 = 0;
                            }
                            if (i4 > 0) {
                                Object[] objArr = new Object[i3];
                                objArr[0] = Integer.valueOf(i4);
                                G = nd6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = nd6.a0(null, null, 2131743635, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = zv1Var.r8;
                            int i14 = this.V;
                            if (de2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i14 > 1) {
                                            G = te4.y(nd6.G(i2, "Members", new Object[0]), ", ", nd6.G(Math.min(i14, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = nd6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean A1 = hm.A1();
                                        int i15 = chatFull.participants_count;
                                        if (A1) {
                                            iArr[0] = i15;
                                            S = String.valueOf(i15);
                                        } else {
                                            S = nd6.S(iArr, i15);
                                        }
                                        if (chat.megagroup) {
                                            G = nd6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = nd6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = nd6.M0(2131748501, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = nd6.M0(2131748364, null).toLowerCase();
                                    } else if (de2.t0(chat)) {
                                        G = nd6.M0(2131748360, null).toLowerCase();
                                    } else {
                                        G = nd6.M0(2131748363, null).toLowerCase();
                                    }
                                } else if (de2.t0(chat)) {
                                    G = nd6.M0(2131752256, null).toLowerCase();
                                } else {
                                    G = nd6.M0(2131752267, null).toLowerCase();
                                }
                            } else if (de2.k0(chat)) {
                                G = nd6.M0(2131742428, null);
                            } else if (de2.l0(chat)) {
                                G = nd6.M0(2131742434, null);
                            } else {
                                int i16 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i16 = chatParticipants.participants.size();
                                }
                                if (i14 > 1 && i16 != 0) {
                                    G = te4.y(nd6.G(i16, "Members", new Object[0]), ", ", nd6.G(i14, "OnlineCount", new Object[0]));
                                } else {
                                    G = nd6.G(i16, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (i11 != null) {
                                TLRPC.User Y1 = ye7.t1(i10).Y1(Long.valueOf(i11.id));
                                if (Y1 != null) {
                                    i11 = Y1;
                                }
                                if (!nec.B(i11)) {
                                    long j2 = i11.id;
                                    if (j2 != 489000) {
                                        if (j2 == aec.h(i10).e()) {
                                            charSequence = z5 ? hm.D2(nd6.M0(2131745588, null), false) : nd6.M0(2131752122, null);
                                        } else {
                                            long j3 = i11.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (ye7.L2(i11)) {
                                                    charSequence = nd6.M0(2131743946, null);
                                                } else if (i11.bot) {
                                                    int i17 = i11.bot_active_users;
                                                    charSequence = i17 != 0 ? nd6.H(',', "BotUsers", i17) : nec.e(i11);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = nd6.d0(i10, i11, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = nd6.M0(2131745257, null);
                                            }
                                        }
                                    }
                                }
                            } else {
                                z3 = false;
                            }
                            z4 = z3;
                        }
                        charSequence = G;
                    }
                    z4 = false;
                }
            }
            if (z4) {
                i8 = brb.pa;
            } else {
                i8 = brb.B8;
            }
            this.b0 = i8;
            if (this.a0 == null) {
                if (nt1Var != null) {
                    nt1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        asb.W(nt1Var, this.b0, wqbVar);
                        nt1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        nt1Var.setTextColor(num.intValue());
                    }
                } else {
                    joVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        asb.U(joVar, this.b0, wqbVar);
                        joVar.setTag(Integer.valueOf(this.b0));
                    } else {
                        joVar.setTextColor(num2.intValue());
                    }
                }
            } else {
                this.a0 = charSequence;
            }
            a aVar = this.A0;
            if (aVar != null) {
                aVar.m(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            int i = this.K;
            op7.f(i).b(this, op7.T1);
            op7.e().b(this, op7.l4);
            if (zv1Var.g4 == 3) {
                op7.f(i).b(this, op7.h3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        um umVar = this.g0;
        if (umVar != null) {
            umVar.a();
        }
        um umVar2 = this.h0;
        if (umVar2 != null) {
            umVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            int i = this.K;
            op7.f(i).n(this, op7.T1);
            op7.e().n(this, op7.l4);
            if (zv1Var.g4 == 3) {
                op7.f(i).n(this, op7.h3);
            }
        }
        um umVar = this.g0;
        if (umVar != null) {
            umVar.b();
        }
        um umVar2 = this.h0;
        if (umVar2 != null) {
            umVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.getText());
        if (this.q0 != null) {
            sb.append(", ");
            sb.append(this.q0);
        }
        if (this.r0 != null) {
            sb.append(", ");
            sb.append(this.r0);
        }
        sb.append("\n");
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            sb.append(nt1Var.getText());
        } else {
            jo joVar = this.s;
            if (joVar != null) {
                sb.append(joVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, nd6.M0(2131747481, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        e92 e92Var = this.e;
        int measuredHeight = ((currentActionBarHeight - e92Var.getMeasuredHeight()) - 2) / 2;
        if (this.L) {
            i5 = hm.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.m0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int L = hm.L(f) + i6;
        int i7 = this.M + 1;
        int i8 = i6 + 1;
        e92Var.layout(i7, i8, e92Var.getMeasuredWidth() + i7, e92Var.getMeasuredHeight() + i8);
        int i9 = this.M;
        int visibility = e92Var.getVisibility();
        boolean z2 = this.m0;
        if (visibility == 0) {
            if (z2) {
                f2 = 49.66f;
            } else {
                f2 = 55.0f;
            }
        } else if (z2) {
            f2 = 13.0f;
        } else {
            f2 = 1.0f;
        }
        int L2 = i9 + hm.L(f2) + this.N;
        yoa yoaVar = (yoa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        nt1 nt1Var = this.h;
        if (visibility2 != 8) {
            nt1Var.layout(L2, (hm.L(1.66f) + i6) - nt1Var.getPaddingTop(), nt1Var.getMeasuredWidth() + L2, nt1Var.getPaddingBottom() + ((hm.L(1.66f) + (nt1Var.getTextHeight() + i6)) - nt1Var.getPaddingTop()));
            if (yoaVar != null) {
                yoaVar.layout(L2, hm.L(1.66f) + i6, yoaVar.getMeasuredWidth() + L2, hm.L(1.66f) + yoaVar.getTextHeight() + i6);
            }
        } else {
            nt1Var.layout(L2, (hm.L(11.0f) + i6) - nt1Var.getPaddingTop(), nt1Var.getMeasuredWidth() + L2, nt1Var.getPaddingBottom() + ((hm.L(11.0f) + (nt1Var.getTextHeight() + i6)) - nt1Var.getPaddingTop()));
            if (yoaVar != null) {
                yoaVar.layout(L2, hm.L(10.0f) + i6, yoaVar.getMeasuredWidth() + L2, hm.L(10.0f) + yoaVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(hm.L(29.0f) + this.M, hm.L(27.33f) + i6, imageView.getMeasuredWidth() + hm.L(29.0f) + this.M, imageView.getMeasuredHeight() + hm.L(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(hm.L(19.333f) + this.M, i6 - hm.L(8.0f), imageView2.getMeasuredWidth() + hm.L(19.333f) + this.M, imageView2.getMeasuredHeight() + (i6 - hm.L(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(hm.L(28.0f) + this.M, hm.L(24.0f) + i6, imageView3.getMeasuredWidth() + hm.L(28.0f) + this.M, imageView3.getMeasuredHeight() + hm.L(24.0f) + i6);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(hm.L(28.0f) + this.M, hm.L(24.0f) + i6, imageView4.getMeasuredWidth() + hm.L(28.0f) + this.M, imageView4.getMeasuredHeight() + hm.L(24.0f) + i6);
        }
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            nt1Var2.layout(L2, L, nt1Var2.getMeasuredWidth() + L2, nt1Var2.getTextHeight() + L);
        } else {
            jo joVar = this.s;
            if (joVar != null) {
                joVar.layout(L2, L, joVar.getMeasuredWidth() + L2, joVar.getTextHeight() + L);
            }
        }
        yoa yoaVar2 = (yoa) this.w.get();
        if (yoaVar2 != null) {
            yoaVar2.layout(L2, L, yoaVar2.getMeasuredWidth() + L2, yoaVar2.getTextHeight() + L);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        e92 e92Var = this.e;
        int i4 = 0;
        if (e92Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int L = size - hm.L(i3 + 16);
        float f3 = this.d;
        e92Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(L, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), Integer.MIN_VALUE);
        nt1 nt1Var = this.h;
        nt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        jo joVar = this.s;
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            nt1Var2.measure(View.MeasureSpec.makeMeasureSpec(L, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), Integer.MIN_VALUE));
        } else if (joVar != null) {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(L, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(hm.L(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(hm.L(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(34.0f), 1073741824));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.P;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.Q = i5;
            View view = (yoa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            yoa yoaVar = new yoa(getContext());
            atomicReference.set(yoaVar);
            int i6 = brb.A8;
            wqb wqbVar = this.e0;
            asb.W(yoaVar, i6, wqbVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            yoaVar.setTextSizePx(hm.L(f));
            yoaVar.setGravity(3);
            yoaVar.setTypeface(hm.o());
            yoaVar.setLeftDrawableTopPadding(-hm.L(1.3f));
            yoaVar.i(nt1Var.getRightDrawable());
            yoaVar.j(nt1Var.getRightDrawable2());
            yoaVar.setRightDrawableOutside(nt1Var.getRightDrawableOutside());
            yoaVar.setLeftDrawable(nt1Var.getLeftDrawable());
            yoaVar.l(nt1Var.getText(), false);
            ViewPropertyAnimator duration = yoaVar.animate().alpha(0.0f).setDuration(350L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).withEndAction(new a92(this, (byte) 0)).start();
            addView(yoaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (yoa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            yoa yoaVar2 = new yoa(getContext());
            atomicReference2.set(yoaVar2);
            int i7 = brb.B8;
            asb.W(yoaVar2, i7, wqbVar);
            yoaVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            yoaVar2.setTextSizePx(hm.L(f2));
            yoaVar2.setGravity(3);
            if (nt1Var2 != null) {
                yoaVar2.l(nt1Var2.getText(), false);
            } else if (joVar != null) {
                yoaVar2.l(joVar.getText(), false);
            }
            yoaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).withEndAction(new a92(this, (byte) 1)).start();
            addView(yoaVar2);
            setClipChildren(false);
        }
        yoa yoaVar3 = (yoa) atomicReference.get();
        if (yoaVar3 != null) {
            int i8 = this.Q;
            if (e92Var.getVisibility() == 0) {
                i4 = 54;
            }
            yoaVar3.measure(um8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), Integer.MIN_VALUE));
        }
        this.P = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        v51 v51Var = this.i0;
        a92 a92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            v51Var.c(true);
            hm.r(a92Var);
            hm.d3(a92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            v51Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            hm.r(a92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        rc0 rc0Var = this.J;
        rc0Var.p(chat);
        e92 e92Var = this.e;
        if (e92Var != null) {
            e92Var.g(chat, rc0Var);
            if (de2.c0(chat)) {
                if (chat != null && ye7.t1(aec.t0).P1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            e92Var.setRoundRadius(hm.L(f));
        }
    }

    public void setCommunityItemVisible(boolean z) {
        int i;
        ImageView imageView = this.y;
        if (imageView != null) {
            if (z && !this.f) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public void setLeftPadding(int i) {
        this.M = i;
    }

    public void setOccupyStatusBar(boolean z) {
        this.L = z;
    }

    public void setOverrideSubtitleColor(Integer num) {
        this.c0 = num;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.i0.c(z);
    }

    public void setRightAvatarPadding(int i) {
        this.N = i;
    }

    public void setStoriesForceState(Integer num) {
        this.c = num;
    }

    public void setSubtitle(CharSequence charSequence) {
        if (this.a0 == null) {
            nt1 nt1Var = this.r;
            if (nt1Var != null) {
                nt1Var.k(charSequence);
            } else {
                jo joVar = this.s;
                if (joVar != null) {
                    joVar.setText(charSequence);
                }
            }
        } else {
            this.a0 = charSequence;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.m(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(TLRPC.User user) {
        k(user, false);
    }

    @Override
    public final void updateColors() {
        int i;
        x4b x4bVar = this.O;
        wqb wqbVar = this.e0;
        if (x4bVar != null) {
            x4bVar.b(brb.v0(brb.pa, wqbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = brb.v0(brb.qi, wqbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || v0 != this.y0) {
                this.y0 = v0;
                porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        um umVar = this.h0;
        if (umVar != null) {
            umVar.k(Integer.valueOf(brb.v0(brb.qi, wqbVar)));
        }
        um umVar2 = this.g0;
        if (umVar2 != null) {
            umVar2.k(Integer.valueOf(brb.v0(brb.qi, wqbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = brb.v0(brb.qi, wqbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = brb.v0(brb.ri, wqbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || v03 != this.z0) {
                this.z0 = v03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        nt1 nt1Var = this.h;
        if (nt1Var != null) {
            try {
                if (nt1Var.getRightDrawable2() instanceof rw9) {
                    rw9 rw9Var = (rw9) nt1Var.getRightDrawable2();
                    if (rw9Var.f == 2) {
                        i = brb.p7;
                    } else {
                        i = brb.B8;
                    }
                    rw9Var.b(brb.v0(i, wqbVar));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        invalidate();
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
