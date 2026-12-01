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
public class g92 extends FrameLayout implements y94, gr7, ssb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final rxb G;
    public final ov1 H;
    public final z6b[] I;
    public final bc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public z6b O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final qm0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final una d0;
    public final c92 e;
    public final vsb e0;
    public final boolean f;
    public boolean f0;
    public final tl g0;
    public final bt1 h;
    public final tl h0;
    public final h51 i0;
    public final y82 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final bt1 r;
    public String r0;
    public final hn s;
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

    public g92(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.vsb r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g92.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, vsb):void");
    }

    private void setTypingAnimation(boolean z) {
        ov1 ov1Var = this.H;
        bt1 bt1Var = this.r;
        if (bt1Var != null) {
            int i = 0;
            z6b[] z6bVarArr = this.I;
            if (z) {
                try {
                    int intValue = fg7.s1(this.K).D1(ov1Var.a(), ov1Var.s4).intValue();
                    z6b z6bVar = z6bVarArr[intValue];
                    if (z6bVar != null) {
                        vsb vsbVar = this.e0;
                        if (intValue == 5) {
                            bt1Var.g(z6bVar, "**oo**");
                            z6bVarArr[intValue].b(zsb.v0(zsb.pa, vsbVar));
                            bt1Var.setLeftDrawable((Drawable) null);
                        } else {
                            bt1Var.g(null, null);
                            z6bVarArr[intValue].b(zsb.v0(zsb.pa, vsbVar));
                            bt1Var.setLeftDrawable(z6bVarArr[intValue]);
                        }
                        this.O = z6bVarArr[intValue];
                        while (i < z6bVarArr.length) {
                            z6b z6bVar2 = z6bVarArr[i];
                            if (z6bVar2 != null) {
                                if (i == intValue) {
                                    z6bVar2.d();
                                } else {
                                    z6bVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            }
            this.O = null;
            bt1Var.setLeftDrawable((Drawable) null);
            bt1Var.g(null, null);
            while (i < z6bVarArr.length) {
                z6b z6bVar3 = z6bVarArr[i];
                if (z6bVar3 != null) {
                    z6bVar3.e();
                }
                i++;
            }
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        float f;
        int i;
        ov1 ov1Var = this.H;
        if (ov1Var != null) {
            TLRPC.User i2 = ov1Var.i();
            TLRPC.Chat chat = ov1Var.e;
            if (ov1Var.g4 == 3) {
                long d7 = ov1Var.d7();
                if (d7 >= 0) {
                    user = ov1Var.getMessagesController().X1(Long.valueOf(d7));
                    chat = null;
                } else {
                    chat = ov1Var.getMessagesController().M0(Long.valueOf(-d7));
                    user = null;
                }
            } else {
                user = i2;
            }
            bc0 bc0Var = this.J;
            c92 c92Var = this.e;
            if (user != null) {
                bc0Var.q(user);
                if (lgc.B(user)) {
                    bc0Var.p = 0.8f;
                    bc0Var.f(12);
                    if (c92Var != null) {
                        c92Var.setAnimatedEmojiDrawable(null);
                        c92Var.n(null, null, bc0Var, user);
                    }
                } else if (lgc.u(user)) {
                    bc0Var.p = 0.8f;
                    bc0Var.f(21);
                    if (c92Var != null) {
                        c92Var.setAnimatedEmojiDrawable(null);
                        c92Var.n(null, null, bc0Var, user);
                    }
                } else if (lgc.D(user) && ov1Var.g4 == 3) {
                    bc0Var.p = 0.8f;
                    bc0Var.f(22);
                    if (c92Var != null) {
                        c92Var.setAnimatedEmojiDrawable(null);
                        c92Var.n(null, null, bc0Var, user);
                    }
                } else if (lgc.D(user)) {
                    bc0Var.p = 0.8f;
                    bc0Var.f(1);
                    if (c92Var != null) {
                        c92Var.setAnimatedEmojiDrawable(null);
                        c92Var.n(null, null, bc0Var, user);
                    }
                } else {
                    bc0Var.p = 1.0f;
                    if (c92Var != null) {
                        c92Var.setAnimatedEmojiDrawable(null);
                        c92Var.a.V(user, bc0Var, null, true, 3, false);
                    }
                }
            } else if (ae2.p0(chat)) {
                long c = ov1Var.c();
                int i3 = this.K;
                if (ae2.A(i3, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User X1 = ov1Var.getMessagesController().X1(Long.valueOf(c));
                        bc0Var.q(X1);
                        c92Var.setAnimatedEmojiDrawable(null);
                        c92Var.g(X1, bc0Var);
                    } else {
                        TLRPC.Chat M0 = ov1Var.getMessagesController().M0(Long.valueOf(-c));
                        bc0Var.p(M0);
                        c92Var.setAnimatedEmojiDrawable(null);
                        c92Var.g(M0, bc0Var);
                    }
                } else {
                    c92Var.setAnimatedEmojiDrawable(null);
                    qq4.o(i3, chat, bc0Var, c92Var);
                }
                c92Var.setRoundRadius(gl.M(21.0f));
            } else if (chat != null) {
                bc0Var.p = 1.0f;
                bc0Var.p(chat);
                if (c92Var != null) {
                    c92Var.setAnimatedEmojiDrawable(null);
                    c92Var.g(chat, bc0Var);
                    if (chat.forum) {
                        if (fg7.s1(yfc.t0).O1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = gl.M(f);
                    } else {
                        M = gl.M(21.0f);
                    }
                    c92Var.setRoundRadius(M);
                }
            }
        }
    }

    public final tl c(long j) {
        if (j == 0) {
            return null;
        }
        tl tlVar = this.h0;
        tlVar.j(j, false);
        tlVar.k(Integer.valueOf(zsb.v0(zsb.qi, this.e0)));
        int M = gl.M(1.0f);
        tlVar.J = 0;
        tlVar.K = M;
        return tlVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.T1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == kr7.l4) {
            bt1 bt1Var = this.h;
            if (bt1Var != null) {
                bt1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == kr7.h3) {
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
                RectF rectF = gl.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-gl.M(3.0f), -gl.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - gl.O(0.33f), imageView.getScaleX() * gl.O(12.0f), zsb.Gm);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * gl.O(7.66f), zsb.Gm);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g92.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        rxb rxbVar = this.G;
        if (rxbVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            qm0 qm0Var = this.a;
            if (!z2) {
                qm0Var.a(true, z);
                rxbVar.b(i);
                return;
            }
            qm0Var.a(false, z);
        }
    }

    public ne0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public una getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        bt1 bt1Var = this.r;
        if (bt1Var != null) {
            return bt1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        bt1 bt1Var = this.r;
        if (bt1Var != null) {
            return bt1Var;
        }
        hn hnVar = this.s;
        if (hnVar != null) {
            return hnVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public ara getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        bt1 bt1Var = this.h;
        if (bt1Var != null) {
            f = Math.max(0.0f, bt1Var.getExactWidthIncludeDrawables());
        }
        bt1 bt1Var2 = this.r;
        if (bt1Var2 != null) {
            f = Math.max(f, bt1Var2.getExactWidthIncludeDrawables());
        }
        c92 c92Var = this.e;
        if (c92Var != null && c92Var.getVisibility() == 0) {
            M = gl.M(70.0f);
        } else {
            M = gl.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = yw3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232818).mutate();
                this.t0 = mutate;
                int i4 = zsb.qi;
                vsb vsbVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                xtb.x(this, mutate, i4, vsbVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232819).mutate();
                this.u0 = mutate2;
                xtb.x(this, mutate2, zsb.ri, this.e0, mode);
                this.h.j(new co2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = ue6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof oy9) {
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
            if (!(this.h.getRightDrawable2() instanceof oy9) || ((oy9) this.h.getRightDrawable2()).f != i) {
                oy9 oy9Var = new oy9(i);
                if (i == 2) {
                    i2 = zsb.p7;
                } else {
                    i2 = zsb.B8;
                }
                oy9Var.b(zsb.v0(i2, this.e0));
                this.h.j(oy9Var);
                if (i == 2) {
                    i3 = 2131744992;
                } else {
                    i3 = 2131745582;
                }
                this.r0 = ue6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && bh3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof ul) && (((ul) this.h.getRightDrawable()).a instanceof vl)) {
                ((vl) ((ul) this.h.getRightDrawable()).a).o(this.h);
            }
            if (bh3.f(emojiStatus) != 0) {
                this.g0.j(bh3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232315).mutate();
                this.s0 = mutate3;
                xtb.x(this, mutate3, zsb.qi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(zsb.v0(zsb.qi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = ue6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        bt1 bt1Var = this.h;
        xtb.q(bt1Var);
        bt1 bt1Var2 = this.r;
        xtb.q(bt1Var2);
        bt1Var.setTextColor(i);
        bt1Var2.setTextColor(i2);
        bt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        bt1 bt1Var = this.h;
        bt1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = ue6.M0(2131747620, null);
            } else {
                this.r0 = null;
            }
            bt1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        bc0 bc0Var = this.J;
        bc0Var.q(user);
        boolean B = lgc.B(user);
        c92 c92Var = this.e;
        if (B) {
            bc0Var.f(12);
            bc0Var.p = 0.8f;
            if (c92Var != null) {
                c92Var.n(null, null, bc0Var, user);
            }
        } else if (lgc.u(user)) {
            bc0Var.f(21);
            bc0Var.p = 0.8f;
            if (c92Var != null) {
                c92Var.n(null, null, bc0Var, user);
            }
        } else if (lgc.D(user) && !z) {
            bc0Var.f(1);
            bc0Var.p = 0.8f;
            if (c92Var != null) {
                c92Var.n(null, null, bc0Var, user);
            }
        } else {
            bc0Var.p = 1.0f;
            if (c92Var != null) {
                c92Var.g(user, bc0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = ue6.M0(2131742856, null);
        } else if (i == 1) {
            str = ue6.M0(2131751766, null);
        } else if (i == 5) {
            str = ue6.M0(2131743457, null);
        } else if (i == 4) {
            str = ue6.M0(2131751764, null);
        } else {
            str = null;
        }
        vsb vsbVar = this.e0;
        hn hnVar = this.s;
        bt1 bt1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (bt1Var != null) {
                    bt1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        bt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            xtb.W(bt1Var, i2, vsbVar);
                            bt1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (hnVar != null) {
                    hnVar.c(charSequence, !ue6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        hnVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            xtb.U(hnVar, i3, vsbVar);
                            hnVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (bt1Var != null) {
            if (this.a0 == null) {
                this.a0 = bt1Var.getText();
            }
            bt1Var.k(str);
            Integer num3 = this.c0;
            if (num3 != null) {
                bt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = zsb.B8;
                xtb.W(bt1Var, i4, vsbVar);
                bt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (hnVar != null) {
            if (this.a0 == null) {
                this.a0 = hnVar.getText();
            }
            hnVar.c(str, !ue6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                hnVar.setTextColor(num4.intValue());
            } else {
                int i5 = zsb.B8;
                xtb.U(hnVar, i5, vsbVar);
                hnVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        ov1 ov1Var = this.H;
        if (ov1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = ov1Var.s8;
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
                    TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == yfc.h(i).e()) && X1.status.expires > 10000)) {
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
        vsb vsbVar = this.e0;
        boolean[] zArr2 = this.S;
        hn hnVar = this.s;
        bt1 bt1Var = this.r;
        bt1 bt1Var2 = this.h;
        int i10 = this.K;
        ov1 ov1Var = this.H;
        if (ov1Var != null) {
            if (ov1Var.g4 == 6) {
                String str = ov1Var.e4.link;
                d51[] d51VarArr = d51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i11 = ov1Var.i();
            TLRPC.Chat chat = ov1Var.e;
            if (lgc.D(i11) && ov1Var.g4 == 0 && ov1Var.getMessagesController().F1().c() >= 3 && (this.v0 || fg7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((lgc.D(i11) && !z2) || lgc.B(i11) || ((i11 != null && i11.id == 489000) || ((i = ov1Var.g4) != 0 && i != 8))) && ov1Var.g4 != 3) {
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
                    fg7.e1().edit().putInt("savedmsgschatshint", fg7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = fg7.s1(i10).C1(ov1Var.a(), ov1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (C1 != null && C1.length() != 0 && (!ae2.T(chat) || chat.megagroup)) {
                if (ov1Var.i8() && bt1Var2.getTag() != null) {
                    bt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(bt1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.R.addListener(new f92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        bt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = fg7.s1(i10).D1(ov1Var.a(), ov1Var.s4);
                if (D1 != null && D1.intValue() == 5) {
                    charSequence = yw3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = C1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (ov1Var.i8() && !ov1Var.x4) {
                if (bt1Var2.getTag() == null) {
                    bt1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.R;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.R = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(bt1Var2, property2, gl.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new f92(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    bt1Var2.setTranslationY(gl.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i12 = ov1Var.g4;
                if (i12 == 8) {
                    if (ov1Var.i4) {
                        charSequence = ue6.M0(2131752176, null);
                        z4 = false;
                    } else {
                        if (ov1Var.c() == 0) {
                            s3c s3cVar = ov1Var.getMessagesController().h4;
                            long j = -ov1Var.a();
                            if (s3cVar.e(j) && (l = s3cVar.l(j)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = ue6.H(',', "Chats", i7);
                            } else {
                                G = ue6.M0(2131752176, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = fg7.s1(i10).h4.f(chat.id, ov1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = ue6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = ue6.a0(null, null, 2131743659, qq4.j(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i12 == 3) {
                        dy9 F1 = ov1Var.getMessagesController().F1();
                        long d7 = ov1Var.d7();
                        ArrayList arrayList = F1.j;
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList.size()) {
                                cy9 cy9Var = (cy9) arrayList.get(i13);
                                if (cy9Var.a == d7) {
                                    i5 = cy9Var.e;
                                    break;
                                }
                                i13++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = ue6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (ov1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = fg7.s1(i10).h4.f(chat.id, ov1Var.c());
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
                                G = ue6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = ue6.a0(null, null, 2131743659, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = ov1Var.s8;
                            int i14 = this.V;
                            if (ae2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i14 > 1) {
                                            G = rw6.o(ue6.G(i2, "Members", new Object[0]), ", ", ue6.G(Math.min(i14, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = ue6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean B1 = gl.B1();
                                        int i15 = chatFull.participants_count;
                                        if (B1) {
                                            iArr[0] = i15;
                                            S = String.valueOf(i15);
                                        } else {
                                            S = ue6.S(iArr, i15);
                                        }
                                        if (chat.megagroup) {
                                            G = ue6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = ue6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = ue6.M0(2131748525, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = ue6.M0(2131748388, null).toLowerCase();
                                    } else if (ae2.t0(chat)) {
                                        G = ue6.M0(2131748384, null).toLowerCase();
                                    } else {
                                        G = ue6.M0(2131748387, null).toLowerCase();
                                    }
                                } else if (ae2.t0(chat)) {
                                    G = ue6.M0(2131752280, null).toLowerCase();
                                } else {
                                    G = ue6.M0(2131752291, null).toLowerCase();
                                }
                            } else if (ae2.k0(chat)) {
                                G = ue6.M0(2131742379, null);
                            } else if (ae2.l0(chat)) {
                                G = ue6.M0(2131742385, null);
                            } else {
                                int i16 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i16 = chatParticipants.participants.size();
                                }
                                if (i14 > 1 && i16 != 0) {
                                    G = rw6.o(ue6.G(i16, "Members", new Object[0]), ", ", ue6.G(i14, "OnlineCount", new Object[0]));
                                } else {
                                    G = ue6.G(i16, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (i11 != null) {
                                TLRPC.User X1 = fg7.s1(i10).X1(Long.valueOf(i11.id));
                                if (X1 != null) {
                                    i11 = X1;
                                }
                                if (!lgc.B(i11)) {
                                    long j2 = i11.id;
                                    if (j2 != 489000) {
                                        if (j2 == yfc.h(i10).e()) {
                                            charSequence = z5 ? gl.E2(ue6.M0(2131745612, null), false) : ue6.M0(2131752146, null);
                                        } else {
                                            long j3 = i11.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (fg7.K2(i11)) {
                                                    charSequence = ue6.M0(2131743970, null);
                                                } else if (i11.bot) {
                                                    int i17 = i11.bot_active_users;
                                                    charSequence = i17 != 0 ? ue6.H(',', "BotUsers", i17) : lgc.e(i11);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = ue6.d0(i10, i11, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = ue6.M0(2131745281, null);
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
                i8 = zsb.pa;
            } else {
                i8 = zsb.B8;
            }
            this.b0 = i8;
            if (this.a0 == null) {
                if (bt1Var != null) {
                    bt1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        xtb.W(bt1Var, this.b0, vsbVar);
                        bt1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        bt1Var.setTextColor(num.intValue());
                    }
                } else {
                    hnVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        xtb.U(hnVar, this.b0, vsbVar);
                        hnVar.setTag(Integer.valueOf(this.b0));
                    } else {
                        hnVar.setTextColor(num2.intValue());
                    }
                }
            } else {
                this.a0 = charSequence;
            }
            a aVar = this.A0;
            if (aVar != null) {
                aVar.o(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov1 ov1Var = this.H;
        if (ov1Var != null) {
            int i = this.K;
            kr7.f(i).b(this, kr7.T1);
            kr7.e().b(this, kr7.l4);
            if (ov1Var.g4 == 3) {
                kr7.f(i).b(this, kr7.h3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        tl tlVar = this.g0;
        if (tlVar != null) {
            tlVar.a();
        }
        tl tlVar2 = this.h0;
        if (tlVar2 != null) {
            tlVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov1 ov1Var = this.H;
        if (ov1Var != null) {
            int i = this.K;
            kr7.f(i).n(this, kr7.T1);
            kr7.e().n(this, kr7.l4);
            if (ov1Var.g4 == 3) {
                kr7.f(i).n(this, kr7.h3);
            }
        }
        tl tlVar = this.g0;
        if (tlVar != null) {
            tlVar.b();
        }
        tl tlVar2 = this.h0;
        if (tlVar2 != null) {
            tlVar2.b();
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
        bt1 bt1Var = this.r;
        if (bt1Var != null) {
            sb.append(bt1Var.getText());
        } else {
            hn hnVar = this.s;
            if (hnVar != null) {
                sb.append(hnVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ue6.M0(2131747505, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        c92 c92Var = this.e;
        int measuredHeight = ((currentActionBarHeight - c92Var.getMeasuredHeight()) - 2) / 2;
        if (this.L) {
            i5 = gl.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.m0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = gl.M(f) + i6;
        int i7 = this.M + 1;
        int i8 = i6 + 1;
        c92Var.layout(i7, i8, c92Var.getMeasuredWidth() + i7, c92Var.getMeasuredHeight() + i8);
        int i9 = this.M;
        int visibility = c92Var.getVisibility();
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
        int M2 = i9 + gl.M(f2) + this.N;
        ara araVar = (ara) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        bt1 bt1Var = this.h;
        if (visibility2 != 8) {
            bt1Var.layout(M2, (gl.M(1.66f) + i6) - bt1Var.getPaddingTop(), bt1Var.getMeasuredWidth() + M2, bt1Var.getPaddingBottom() + ((gl.M(1.66f) + (bt1Var.getTextHeight() + i6)) - bt1Var.getPaddingTop()));
            if (araVar != null) {
                araVar.layout(M2, gl.M(1.66f) + i6, araVar.getMeasuredWidth() + M2, gl.M(1.66f) + araVar.getTextHeight() + i6);
            }
        } else {
            bt1Var.layout(M2, (gl.M(11.0f) + i6) - bt1Var.getPaddingTop(), bt1Var.getMeasuredWidth() + M2, bt1Var.getPaddingBottom() + ((gl.M(11.0f) + (bt1Var.getTextHeight() + i6)) - bt1Var.getPaddingTop()));
            if (araVar != null) {
                araVar.layout(M2, gl.M(10.0f) + i6, araVar.getMeasuredWidth() + M2, gl.M(10.0f) + araVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(gl.M(29.0f) + this.M, gl.M(27.33f) + i6, imageView.getMeasuredWidth() + gl.M(29.0f) + this.M, imageView.getMeasuredHeight() + gl.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(gl.M(19.333f) + this.M, i6 - gl.M(8.0f), imageView2.getMeasuredWidth() + gl.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (i6 - gl.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(gl.M(28.0f) + this.M, gl.M(24.0f) + i6, imageView3.getMeasuredWidth() + gl.M(28.0f) + this.M, imageView3.getMeasuredHeight() + gl.M(24.0f) + i6);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(gl.M(28.0f) + this.M, gl.M(24.0f) + i6, imageView4.getMeasuredWidth() + gl.M(28.0f) + this.M, imageView4.getMeasuredHeight() + gl.M(24.0f) + i6);
        }
        bt1 bt1Var2 = this.r;
        if (bt1Var2 != null) {
            bt1Var2.layout(M2, M, bt1Var2.getMeasuredWidth() + M2, bt1Var2.getTextHeight() + M);
        } else {
            hn hnVar = this.s;
            if (hnVar != null) {
                hnVar.layout(M2, M, hnVar.getMeasuredWidth() + M2, hnVar.getTextHeight() + M);
            }
        }
        ara araVar2 = (ara) this.w.get();
        if (araVar2 != null) {
            araVar2.layout(M2, M, araVar2.getMeasuredWidth() + M2, araVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        c92 c92Var = this.e;
        int i4 = 0;
        if (c92Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - gl.M(i3 + 16);
        float f3 = this.d;
        c92Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), Integer.MIN_VALUE);
        bt1 bt1Var = this.h;
        bt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        hn hnVar = this.s;
        bt1 bt1Var2 = this.r;
        if (bt1Var2 != null) {
            bt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), Integer.MIN_VALUE));
        } else if (hnVar != null) {
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(gl.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(gl.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.P;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.Q = i5;
            View view = (ara) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            ara araVar = new ara(getContext());
            atomicReference.set(araVar);
            int i6 = zsb.A8;
            vsb vsbVar = this.e0;
            xtb.W(araVar, i6, vsbVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            araVar.setTextSizePx(gl.M(f));
            araVar.setGravity(3);
            araVar.setTypeface(gl.o());
            araVar.setLeftDrawableTopPadding(-gl.M(1.3f));
            araVar.i(bt1Var.getRightDrawable());
            araVar.j(bt1Var.getRightDrawable2());
            araVar.setRightDrawableOutside(bt1Var.getRightDrawableOutside());
            araVar.setLeftDrawable(bt1Var.getLeftDrawable());
            araVar.l(bt1Var.getText(), false);
            ViewPropertyAnimator duration = araVar.animate().alpha(0.0f).setDuration(350L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).withEndAction(new y82(this, (byte) 0)).start();
            addView(araVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (ara) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            ara araVar2 = new ara(getContext());
            atomicReference2.set(araVar2);
            int i7 = zsb.B8;
            xtb.W(araVar2, i7, vsbVar);
            araVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            araVar2.setTextSizePx(gl.M(f2));
            araVar2.setGravity(3);
            if (bt1Var2 != null) {
                araVar2.l(bt1Var2.getText(), false);
            } else if (hnVar != null) {
                araVar2.l(hnVar.getText(), false);
            }
            araVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).withEndAction(new y82(this, (byte) 1)).start();
            addView(araVar2);
            setClipChildren(false);
        }
        ara araVar3 = (ara) atomicReference.get();
        if (araVar3 != null) {
            int i8 = this.Q;
            if (c92Var.getVisibility() == 0) {
                i4 = 54;
            }
            araVar3.measure(vo8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), Integer.MIN_VALUE));
        }
        this.P = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        h51 h51Var = this.i0;
        y82 y82Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            h51Var.c(true);
            gl.r(y82Var);
            gl.e3(y82Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            h51Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            gl.r(y82Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        bc0 bc0Var = this.J;
        bc0Var.p(chat);
        c92 c92Var = this.e;
        if (c92Var != null) {
            c92Var.g(chat, bc0Var);
            if (ae2.c0(chat)) {
                if (chat != null && fg7.s1(yfc.t0).O1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            c92Var.setRoundRadius(gl.M(f));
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
            bt1 bt1Var = this.r;
            if (bt1Var != null) {
                bt1Var.k(charSequence);
            } else {
                hn hnVar = this.s;
                if (hnVar != null) {
                    hnVar.setText(charSequence);
                }
            }
        } else {
            this.a0 = charSequence;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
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
        z6b z6bVar = this.O;
        vsb vsbVar = this.e0;
        if (z6bVar != null) {
            z6bVar.b(zsb.v0(zsb.pa, vsbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = zsb.v0(zsb.qi, vsbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || v0 != this.y0) {
                this.y0 = v0;
                porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        tl tlVar = this.h0;
        if (tlVar != null) {
            tlVar.k(Integer.valueOf(zsb.v0(zsb.qi, vsbVar)));
        }
        tl tlVar2 = this.g0;
        if (tlVar2 != null) {
            tlVar2.k(Integer.valueOf(zsb.v0(zsb.qi, vsbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = zsb.v0(zsb.qi, vsbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = zsb.v0(zsb.ri, vsbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || v03 != this.z0) {
                this.z0 = v03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        bt1 bt1Var = this.h;
        if (bt1Var != null) {
            try {
                if (bt1Var.getRightDrawable2() instanceof oy9) {
                    oy9 oy9Var = (oy9) bt1Var.getRightDrawable2();
                    if (oy9Var.f == 2) {
                        i = zsb.p7;
                    } else {
                        i = zsb.B8;
                    }
                    oy9Var.b(zsb.v0(i, vsbVar));
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        invalidate();
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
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

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
