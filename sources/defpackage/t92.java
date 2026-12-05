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
public class t92 extends FrameLayout implements sa4, nt7, evb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final e0c G;
    public final bw1 H;
    public final j9b[] I;
    public final pc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public j9b O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final dn0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final tpa d0;
    public final p92 e;
    public final hvb e0;
    public final boolean f;
    public boolean f0;
    public final cm g0;
    public final ot1 h;
    public final cm h0;
    public final u51 i0;
    public final l92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final ot1 r;
    public String r0;
    public final vn s;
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

    public t92(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.hvb r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t92.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, hvb):void");
    }

    private void setTypingAnimation(boolean z) {
        bw1 bw1Var = this.H;
        ot1 ot1Var = this.r;
        if (ot1Var != null) {
            int i = 0;
            j9b[] j9bVarArr = this.I;
            if (z) {
                try {
                    int intValue = kh7.s1(this.K).D1(bw1Var.a(), bw1Var.s4).intValue();
                    j9b j9bVar = j9bVarArr[intValue];
                    if (j9bVar != null) {
                        hvb hvbVar = this.e0;
                        if (intValue == 5) {
                            ot1Var.g(j9bVar, "**oo**");
                            j9bVarArr[intValue].b(lvb.v0(lvb.pa, hvbVar));
                            ot1Var.setLeftDrawable((Drawable) null);
                        } else {
                            ot1Var.g(null, null);
                            j9bVarArr[intValue].b(lvb.v0(lvb.pa, hvbVar));
                            ot1Var.setLeftDrawable(j9bVarArr[intValue]);
                        }
                        this.O = j9bVarArr[intValue];
                        while (i < j9bVarArr.length) {
                            j9b j9bVar2 = j9bVarArr[i];
                            if (j9bVar2 != null) {
                                if (i == intValue) {
                                    j9bVar2.d();
                                } else {
                                    j9bVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            }
            this.O = null;
            ot1Var.setLeftDrawable((Drawable) null);
            ot1Var.g(null, null);
            while (i < j9bVarArr.length) {
                j9b j9bVar3 = j9bVarArr[i];
                if (j9bVar3 != null) {
                    j9bVar3.e();
                }
                i++;
            }
        }
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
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
        int M;
        float f;
        int i;
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            TLRPC.User h = bw1Var.h();
            TLRPC.Chat chat = bw1Var.e;
            if (bw1Var.g4 == 3) {
                long e7 = bw1Var.e7();
                if (e7 >= 0) {
                    user = bw1Var.getMessagesController().X1(Long.valueOf(e7));
                    chat = null;
                } else {
                    chat = bw1Var.getMessagesController().M0(Long.valueOf(-e7));
                    user = null;
                }
            } else {
                user = h;
            }
            pc0 pc0Var = this.J;
            p92 p92Var = this.e;
            if (user != null) {
                pc0Var.q(user);
                if (bjc.B(user)) {
                    pc0Var.p = 0.8f;
                    pc0Var.f(12);
                    if (p92Var != null) {
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.n(null, null, pc0Var, user);
                    }
                } else if (bjc.u(user)) {
                    pc0Var.p = 0.8f;
                    pc0Var.f(21);
                    if (p92Var != null) {
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.n(null, null, pc0Var, user);
                    }
                } else if (bjc.D(user) && bw1Var.g4 == 3) {
                    pc0Var.p = 0.8f;
                    pc0Var.f(22);
                    if (p92Var != null) {
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.n(null, null, pc0Var, user);
                    }
                } else if (bjc.D(user)) {
                    pc0Var.p = 0.8f;
                    pc0Var.f(1);
                    if (p92Var != null) {
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.n(null, null, pc0Var, user);
                    }
                } else {
                    pc0Var.p = 1.0f;
                    if (p92Var != null) {
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.a.V(user, pc0Var, null, true, 3, false);
                    }
                }
            } else if (ne2.p0(chat)) {
                long c = bw1Var.c();
                int i2 = this.K;
                if (ne2.A(i2, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User X1 = bw1Var.getMessagesController().X1(Long.valueOf(c));
                        pc0Var.q(X1);
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.g(X1, pc0Var);
                    } else {
                        TLRPC.Chat M0 = bw1Var.getMessagesController().M0(Long.valueOf(-c));
                        pc0Var.p(M0);
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.g(M0, pc0Var);
                    }
                } else {
                    p92Var.setAnimatedEmojiDrawable(null);
                    tr4.o(i2, chat, pc0Var, p92Var);
                }
                p92Var.setRoundRadius(pl.M(21.0f));
            } else if (chat != null) {
                pc0Var.p = 1.0f;
                pc0Var.p(chat);
                if (p92Var != null) {
                    p92Var.setAnimatedEmojiDrawable(null);
                    p92Var.g(chat, pc0Var);
                    if (chat.forum) {
                        if (kh7.s1(nic.t0).O1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = pl.M(f);
                    } else {
                        M = pl.M(21.0f);
                    }
                    p92Var.setRoundRadius(M);
                }
            }
        }
    }

    public final cm c(long j) {
        if (j == 0) {
            return null;
        }
        cm cmVar = this.h0;
        cmVar.j(j, false);
        cmVar.k(Integer.valueOf(lvb.v0(lvb.qi, this.e0)));
        int M = pl.M(1.0f);
        cmVar.J = 0;
        cmVar.K = M;
        return cmVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == rt7.n4) {
            ot1 ot1Var = this.h;
            if (ot1Var != null) {
                ot1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == rt7.j3) {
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
                RectF rectF = pl.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-pl.M(3.0f), -pl.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - pl.O(0.33f), imageView.getScaleX() * pl.O(12.0f), lvb.Gm);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * pl.O(7.66f), lvb.Gm);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t92.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        e0c e0cVar = this.G;
        if (e0cVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            dn0 dn0Var = this.a;
            if (!z2) {
                dn0Var.a(true, z);
                e0cVar.b(i);
                return;
            }
            dn0Var.a(false, z);
        }
    }

    public bf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public tpa getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        ot1 ot1Var = this.r;
        if (ot1Var != null) {
            return ot1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        ot1 ot1Var = this.r;
        if (ot1Var != null) {
            return ot1Var;
        }
        vn vnVar = this.s;
        if (vnVar != null) {
            return vnVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public gta getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        ot1 ot1Var = this.h;
        if (ot1Var != null) {
            f = Math.max(0.0f, ot1Var.getExactWidthIncludeDrawables());
        }
        ot1 ot1Var2 = this.r;
        if (ot1Var2 != null) {
            f = Math.max(f, ot1Var2.getExactWidthIncludeDrawables());
        }
        p92 p92Var = this.e;
        if (p92Var != null && p92Var.getVisibility() == 0) {
            M = pl.M(70.0f);
        } else {
            M = pl.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = ux3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232823).mutate();
                this.t0 = mutate;
                int i4 = lvb.qi;
                hvb hvbVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                jwb.x(this, mutate, i4, hvbVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232824).mutate();
                this.u0 = mutate2;
                jwb.x(this, mutate2, lvb.ri, this.e0, mode);
                this.h.j(new qo2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = ag6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof p0a) {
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
            if (!(this.h.getRightDrawable2() instanceof p0a) || ((p0a) this.h.getRightDrawable2()).f != i) {
                p0a p0aVar = new p0a(i);
                if (i == 2) {
                    i2 = lvb.p7;
                } else {
                    i2 = lvb.B8;
                }
                p0aVar.b(lvb.v0(i2, this.e0));
                this.h.j(p0aVar);
                if (i == 2) {
                    i3 = 2131744944;
                } else {
                    i3 = 2131745534;
                }
                this.r0 = ag6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && uh3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof dm) && (((dm) this.h.getRightDrawable()).a instanceof em)) {
                ((em) ((dm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (uh3.f(emojiStatus) != 0) {
                this.g0.j(uh3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232315).mutate();
                this.s0 = mutate3;
                jwb.x(this, mutate3, lvb.qi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(lvb.v0(lvb.qi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = ag6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        ot1 ot1Var = this.h;
        jwb.q(ot1Var);
        ot1 ot1Var2 = this.r;
        jwb.q(ot1Var2);
        ot1Var.setTextColor(i);
        ot1Var2.setTextColor(i2);
        ot1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ot1 ot1Var = this.h;
        ot1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = ag6.M0(2131747575, null);
            } else {
                this.r0 = null;
            }
            ot1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        pc0 pc0Var = this.J;
        pc0Var.q(user);
        boolean B = bjc.B(user);
        p92 p92Var = this.e;
        if (B) {
            pc0Var.f(12);
            pc0Var.p = 0.8f;
            if (p92Var != null) {
                p92Var.n(null, null, pc0Var, user);
            }
        } else if (bjc.u(user)) {
            pc0Var.f(21);
            pc0Var.p = 0.8f;
            if (p92Var != null) {
                p92Var.n(null, null, pc0Var, user);
            }
        } else if (bjc.D(user) && !z) {
            pc0Var.f(1);
            pc0Var.p = 0.8f;
            if (p92Var != null) {
                p92Var.n(null, null, pc0Var, user);
            }
        } else {
            pc0Var.p = 1.0f;
            if (p92Var != null) {
                p92Var.g(user, pc0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = ag6.M0(2131742805, null);
        } else if (i == 1) {
            str = ag6.M0(2131751766, null);
        } else if (i == 5) {
            str = ag6.M0(2131743406, null);
        } else if (i == 4) {
            str = ag6.M0(2131751764, null);
        } else {
            str = null;
        }
        hvb hvbVar = this.e0;
        vn vnVar = this.s;
        ot1 ot1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (ot1Var != null) {
                    ot1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        ot1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            jwb.W(ot1Var, i2, hvbVar);
                            ot1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (vnVar != null) {
                    vnVar.c(charSequence, !ag6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        vnVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            jwb.U(vnVar, i3, hvbVar);
                            vnVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (ot1Var != null) {
            if (this.a0 == null) {
                this.a0 = ot1Var.getText();
            }
            ot1Var.k(str);
            Integer num3 = this.c0;
            if (num3 != null) {
                ot1Var.setTextColor(num3.intValue());
            } else {
                int i4 = lvb.B8;
                jwb.W(ot1Var, i4, hvbVar);
                ot1Var.setTag(Integer.valueOf(i4));
            }
        } else if (vnVar != null) {
            if (this.a0 == null) {
                this.a0 = vnVar.getText();
            }
            vnVar.c(str, !ag6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                vnVar.setTextColor(num4.intValue());
            } else {
                int i5 = lvb.B8;
                jwb.U(vnVar, i5, hvbVar);
                vnVar.setTag(Integer.valueOf(i5));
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
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = bw1Var.s8;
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
                    TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == nic.h(i).e()) && X1.status.expires > 10000)) {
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
        hvb hvbVar = this.e0;
        boolean[] zArr2 = this.S;
        vn vnVar = this.s;
        ot1 ot1Var = this.r;
        ot1 ot1Var2 = this.h;
        int i10 = this.K;
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            if (bw1Var.g4 == 6) {
                String str = bw1Var.e4.link;
                q51[] q51VarArr = q51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User h = bw1Var.h();
            TLRPC.Chat chat = bw1Var.e;
            if (bjc.D(h) && bw1Var.g4 == 0 && bw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || kh7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((bjc.D(h) && !z2) || bjc.B(h) || ((h != null && h.id == 489000) || ((i = bw1Var.g4) != 0 && i != 8))) && bw1Var.g4 != 3) {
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
                    kh7.e1().edit().putInt("savedmsgschatshint", kh7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = kh7.s1(i10).C1(bw1Var.a(), bw1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (C1 != null && C1.length() != 0 && (!ne2.T(chat) || chat.megagroup)) {
                if (bw1Var.j8() && ot1Var2.getTag() != null) {
                    ot1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ot1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.R.addListener(new s92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        ot1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = kh7.s1(i10).D1(bw1Var.a(), bw1Var.s4);
                if (D1 != null && D1.intValue() == 5) {
                    charSequence = ux3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = C1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (bw1Var.j8() && !bw1Var.x4) {
                if (ot1Var2.getTag() == null) {
                    ot1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.R;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.R = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(ot1Var2, property2, pl.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new s92(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    ot1Var2.setTranslationY(pl.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i11 = bw1Var.g4;
                if (i11 == 8) {
                    if (bw1Var.i4) {
                        charSequence = ag6.M0(2131752176, null);
                        z4 = false;
                    } else {
                        if (bw1Var.c() == 0) {
                            e6c e6cVar = bw1Var.getMessagesController().j4;
                            long j = -bw1Var.a();
                            if (e6cVar.e(j) && (l = e6cVar.l(j)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = ag6.H(',', "Chats", i7);
                            } else {
                                G = ag6.M0(2131752176, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = kh7.s1(i10).j4.f(chat.id, bw1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = ag6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = ag6.a0(null, null, 2131743608, tr4.j(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i11 == 3) {
                        e0a F1 = bw1Var.getMessagesController().F1();
                        long e7 = bw1Var.e7();
                        ArrayList arrayList = F1.j;
                        int i12 = 0;
                        while (true) {
                            if (i12 < arrayList.size()) {
                                d0a d0aVar = (d0a) arrayList.get(i12);
                                if (d0aVar.a == e7) {
                                    i5 = d0aVar.e;
                                    break;
                                }
                                i12++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = ag6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (bw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = kh7.s1(i10).j4.f(chat.id, bw1Var.c());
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
                                G = ag6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = ag6.a0(null, null, 2131743608, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = bw1Var.s8;
                            int i13 = this.V;
                            if (ne2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i13 > 1) {
                                            G = wx6.o(ag6.G(i2, "Members", new Object[0]), ", ", ag6.G(Math.min(i13, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = ag6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean C12 = pl.C1();
                                        int i14 = chatFull.participants_count;
                                        if (C12) {
                                            iArr[0] = i14;
                                            S = String.valueOf(i14);
                                        } else {
                                            S = ag6.S(iArr, i14);
                                        }
                                        if (chat.megagroup) {
                                            G = ag6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = ag6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = ag6.M0(2131748522, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = ag6.M0(2131748385, null).toLowerCase();
                                    } else if (ne2.t0(chat)) {
                                        G = ag6.M0(2131748381, null).toLowerCase();
                                    } else {
                                        G = ag6.M0(2131748384, null).toLowerCase();
                                    }
                                } else if (ne2.t0(chat)) {
                                    G = ag6.M0(2131752280, null).toLowerCase();
                                } else {
                                    G = ag6.M0(2131752291, null).toLowerCase();
                                }
                            } else if (ne2.k0(chat)) {
                                G = ag6.M0(2131742328, null);
                            } else if (ne2.l0(chat)) {
                                G = ag6.M0(2131742334, null);
                            } else {
                                int i15 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i15 = chatParticipants.participants.size();
                                }
                                if (i13 > 1 && i15 != 0) {
                                    G = wx6.o(ag6.G(i15, "Members", new Object[0]), ", ", ag6.G(i13, "OnlineCount", new Object[0]));
                                } else {
                                    G = ag6.G(i15, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (h != null) {
                                TLRPC.User X1 = kh7.s1(i10).X1(Long.valueOf(h.id));
                                if (X1 != null) {
                                    h = X1;
                                }
                                if (!bjc.B(h)) {
                                    long j2 = h.id;
                                    if (j2 != 489000) {
                                        if (j2 == nic.h(i10).e()) {
                                            charSequence = z5 ? pl.F2(ag6.M0(2131745564, null), false) : ag6.M0(2131752146, null);
                                        } else {
                                            long j3 = h.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (kh7.K2(h)) {
                                                    charSequence = ag6.M0(2131743919, null);
                                                } else if (h.bot) {
                                                    int i16 = h.bot_active_users;
                                                    charSequence = i16 != 0 ? ag6.H(',', "BotUsers", i16) : bjc.e(h);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = ag6.d0(i10, h, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = ag6.M0(2131745233, null);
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
                i8 = lvb.pa;
            } else {
                i8 = lvb.B8;
            }
            this.b0 = i8;
            if (this.a0 == null) {
                if (ot1Var != null) {
                    ot1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        jwb.W(ot1Var, this.b0, hvbVar);
                        ot1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        ot1Var.setTextColor(num.intValue());
                    }
                } else {
                    vnVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        jwb.U(vnVar, this.b0, hvbVar);
                        vnVar.setTag(Integer.valueOf(this.b0));
                    } else {
                        vnVar.setTextColor(num2.intValue());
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
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            int i = this.K;
            rt7.f(i).b(this, rt7.V1);
            rt7.e().b(this, rt7.n4);
            if (bw1Var.g4 == 3) {
                rt7.f(i).b(this, rt7.j3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        cm cmVar = this.g0;
        if (cmVar != null) {
            cmVar.a();
        }
        cm cmVar2 = this.h0;
        if (cmVar2 != null) {
            cmVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            int i = this.K;
            rt7.f(i).n(this, rt7.V1);
            rt7.e().n(this, rt7.n4);
            if (bw1Var.g4 == 3) {
                rt7.f(i).n(this, rt7.j3);
            }
        }
        cm cmVar = this.g0;
        if (cmVar != null) {
            cmVar.b();
        }
        cm cmVar2 = this.h0;
        if (cmVar2 != null) {
            cmVar2.b();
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
        ot1 ot1Var = this.r;
        if (ot1Var != null) {
            sb.append(ot1Var.getText());
        } else {
            vn vnVar = this.s;
            if (vnVar != null) {
                sb.append(vnVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ag6.M0(2131747460, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        p92 p92Var = this.e;
        int measuredHeight = ((currentActionBarHeight - p92Var.getMeasuredHeight()) - 2) / 2;
        if (this.L) {
            i5 = pl.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.m0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = pl.M(f) + i6;
        int i7 = this.M + 1;
        int i8 = i6 + 1;
        p92Var.layout(i7, i8, p92Var.getMeasuredWidth() + i7, p92Var.getMeasuredHeight() + i8);
        int i9 = this.M;
        int visibility = p92Var.getVisibility();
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
        int M2 = i9 + pl.M(f2) + this.N;
        gta gtaVar = (gta) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ot1 ot1Var = this.h;
        if (visibility2 != 8) {
            ot1Var.layout(M2, (pl.M(1.66f) + i6) - ot1Var.getPaddingTop(), ot1Var.getMeasuredWidth() + M2, ot1Var.getPaddingBottom() + ((pl.M(1.66f) + (ot1Var.getTextHeight() + i6)) - ot1Var.getPaddingTop()));
            if (gtaVar != null) {
                gtaVar.layout(M2, pl.M(1.66f) + i6, gtaVar.getMeasuredWidth() + M2, pl.M(1.66f) + gtaVar.getTextHeight() + i6);
            }
        } else {
            ot1Var.layout(M2, (pl.M(11.0f) + i6) - ot1Var.getPaddingTop(), ot1Var.getMeasuredWidth() + M2, ot1Var.getPaddingBottom() + ((pl.M(11.0f) + (ot1Var.getTextHeight() + i6)) - ot1Var.getPaddingTop()));
            if (gtaVar != null) {
                gtaVar.layout(M2, pl.M(10.0f) + i6, gtaVar.getMeasuredWidth() + M2, pl.M(10.0f) + gtaVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(pl.M(29.0f) + this.M, pl.M(27.33f) + i6, imageView.getMeasuredWidth() + pl.M(29.0f) + this.M, imageView.getMeasuredHeight() + pl.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(pl.M(19.333f) + this.M, i6 - pl.M(8.0f), imageView2.getMeasuredWidth() + pl.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (i6 - pl.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(pl.M(28.0f) + this.M, pl.M(24.0f) + i6, imageView3.getMeasuredWidth() + pl.M(28.0f) + this.M, imageView3.getMeasuredHeight() + pl.M(24.0f) + i6);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(pl.M(28.0f) + this.M, pl.M(24.0f) + i6, imageView4.getMeasuredWidth() + pl.M(28.0f) + this.M, imageView4.getMeasuredHeight() + pl.M(24.0f) + i6);
        }
        ot1 ot1Var2 = this.r;
        if (ot1Var2 != null) {
            ot1Var2.layout(M2, M, ot1Var2.getMeasuredWidth() + M2, ot1Var2.getTextHeight() + M);
        } else {
            vn vnVar = this.s;
            if (vnVar != null) {
                vnVar.layout(M2, M, vnVar.getMeasuredWidth() + M2, vnVar.getTextHeight() + M);
            }
        }
        gta gtaVar2 = (gta) this.w.get();
        if (gtaVar2 != null) {
            gtaVar2.layout(M2, M, gtaVar2.getMeasuredWidth() + M2, gtaVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        p92 p92Var = this.e;
        int i4 = 0;
        if (p92Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - pl.M(i3 + 16);
        float f3 = this.d;
        p92Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), Integer.MIN_VALUE);
        ot1 ot1Var = this.h;
        ot1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        vn vnVar = this.s;
        ot1 ot1Var2 = this.r;
        if (ot1Var2 != null) {
            ot1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), Integer.MIN_VALUE));
        } else if (vnVar != null) {
            vnVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(pl.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(pl.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.P;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.Q = i5;
            View view = (gta) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            gta gtaVar = new gta(getContext());
            atomicReference.set(gtaVar);
            int i6 = lvb.A8;
            hvb hvbVar = this.e0;
            jwb.W(gtaVar, i6, hvbVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            gtaVar.setTextSizePx(pl.M(f));
            gtaVar.setGravity(3);
            gtaVar.setTypeface(pl.o());
            gtaVar.setLeftDrawableTopPadding(-pl.M(1.3f));
            gtaVar.i(ot1Var.getRightDrawable());
            gtaVar.j(ot1Var.getRightDrawable2());
            gtaVar.setRightDrawableOutside(ot1Var.getRightDrawableOutside());
            gtaVar.setLeftDrawable(ot1Var.getLeftDrawable());
            gtaVar.l(ot1Var.getText(), false);
            ViewPropertyAnimator duration = gtaVar.animate().alpha(0.0f).setDuration(350L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).withEndAction(new l92(this, (byte) 0)).start();
            addView(gtaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (gta) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            gta gtaVar2 = new gta(getContext());
            atomicReference2.set(gtaVar2);
            int i7 = lvb.B8;
            jwb.W(gtaVar2, i7, hvbVar);
            gtaVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            gtaVar2.setTextSizePx(pl.M(f2));
            gtaVar2.setGravity(3);
            if (ot1Var2 != null) {
                gtaVar2.l(ot1Var2.getText(), false);
            } else if (vnVar != null) {
                gtaVar2.l(vnVar.getText(), false);
            }
            gtaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).withEndAction(new l92(this, (byte) 1)).start();
            addView(gtaVar2);
            setClipChildren(false);
        }
        gta gtaVar3 = (gta) atomicReference.get();
        if (gtaVar3 != null) {
            int i8 = this.Q;
            if (p92Var.getVisibility() == 0) {
                i4 = 54;
            }
            gtaVar3.measure(xq8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), Integer.MIN_VALUE));
        }
        this.P = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        u51 u51Var = this.i0;
        l92 l92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            u51Var.c(true);
            pl.r(l92Var);
            pl.f3(l92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            u51Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            pl.r(l92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        pc0 pc0Var = this.J;
        pc0Var.p(chat);
        p92 p92Var = this.e;
        if (p92Var != null) {
            p92Var.g(chat, pc0Var);
            if (ne2.c0(chat)) {
                if (chat != null && kh7.s1(nic.t0).O1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            p92Var.setRoundRadius(pl.M(f));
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
            ot1 ot1Var = this.r;
            if (ot1Var != null) {
                ot1Var.k(charSequence);
            } else {
                vn vnVar = this.s;
                if (vnVar != null) {
                    vnVar.setText(charSequence);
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
        j9b j9bVar = this.O;
        hvb hvbVar = this.e0;
        if (j9bVar != null) {
            j9bVar.b(lvb.v0(lvb.pa, hvbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = lvb.v0(lvb.qi, hvbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || v0 != this.y0) {
                this.y0 = v0;
                porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        cm cmVar = this.h0;
        if (cmVar != null) {
            cmVar.k(Integer.valueOf(lvb.v0(lvb.qi, hvbVar)));
        }
        cm cmVar2 = this.g0;
        if (cmVar2 != null) {
            cmVar2.k(Integer.valueOf(lvb.v0(lvb.qi, hvbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = lvb.v0(lvb.qi, hvbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = lvb.v0(lvb.ri, hvbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || v03 != this.z0) {
                this.z0 = v03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        ot1 ot1Var = this.h;
        if (ot1Var != null) {
            try {
                if (ot1Var.getRightDrawable2() instanceof p0a) {
                    p0a p0aVar = (p0a) ot1Var.getRightDrawable2();
                    if (p0aVar.f == 2) {
                        i = lvb.p7;
                    } else {
                        i = lvb.B8;
                    }
                    p0aVar.b(lvb.v0(i, hvbVar));
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void f() {
    }

    @Override
    public final void J(float f, int i) {
    }
}
