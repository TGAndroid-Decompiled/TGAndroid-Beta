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
public class aa2 extends FrameLayout implements za4, nu7, bwb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final a1c G;
    public final hw1 H;
    public final jab[] I;
    public final zc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public jab O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final on0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final wqa d0;
    public final w92 e;
    public final ewb e0;
    public final boolean f;
    public boolean f0;
    public final nm g0;
    public final ut1 h;
    public final nm h0;
    public final e61 i0;
    public final s92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final ut1 r;
    public String r0;
    public final io s;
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

    public aa2(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.ewb r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa2.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, ewb):void");
    }

    private void setTypingAnimation(boolean z) {
        hw1 hw1Var = this.H;
        ut1 ut1Var = this.r;
        if (ut1Var != null) {
            int i = 0;
            jab[] jabVarArr = this.I;
            if (z) {
                try {
                    int intValue = li7.s1(this.K).D1(hw1Var.a(), hw1Var.s4).intValue();
                    jab jabVar = jabVarArr[intValue];
                    if (jabVar != null) {
                        ewb ewbVar = this.e0;
                        if (intValue == 5) {
                            ut1Var.g(jabVar, "**oo**");
                            jabVarArr[intValue].b(jwb.w0(jwb.pa, ewbVar));
                            ut1Var.setLeftDrawable((Drawable) null);
                        } else {
                            ut1Var.g(null, null);
                            jabVarArr[intValue].b(jwb.w0(jwb.pa, ewbVar));
                            ut1Var.setLeftDrawable(jabVarArr[intValue]);
                        }
                        this.O = jabVarArr[intValue];
                        while (i < jabVarArr.length) {
                            jab jabVar2 = jabVarArr[i];
                            if (jabVar2 != null) {
                                if (i == intValue) {
                                    jabVar2.d();
                                } else {
                                    jabVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            }
            this.O = null;
            ut1Var.setLeftDrawable((Drawable) null);
            ut1Var.g(null, null);
            while (i < jabVarArr.length) {
                jab jabVar3 = jabVarArr[i];
                if (jabVar3 != null) {
                    jabVar3.e();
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
        hw1 hw1Var = this.H;
        if (hw1Var != null) {
            TLRPC.User i2 = hw1Var.i();
            TLRPC.Chat chat = hw1Var.e;
            if (hw1Var.g4 == 3) {
                long f7 = hw1Var.f7();
                if (f7 >= 0) {
                    user = hw1Var.getMessagesController().X1(Long.valueOf(f7));
                    chat = null;
                } else {
                    chat = hw1Var.getMessagesController().M0(Long.valueOf(-f7));
                    user = null;
                }
            } else {
                user = i2;
            }
            zc0 zc0Var = this.J;
            w92 w92Var = this.e;
            if (user != null) {
                zc0Var.q(user);
                if (rjc.B(user)) {
                    zc0Var.p = 0.8f;
                    zc0Var.f(12);
                    if (w92Var != null) {
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.n(null, null, zc0Var, user);
                    }
                } else if (rjc.u(user)) {
                    zc0Var.p = 0.8f;
                    zc0Var.f(21);
                    if (w92Var != null) {
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.n(null, null, zc0Var, user);
                    }
                } else if (rjc.D(user) && hw1Var.g4 == 3) {
                    zc0Var.p = 0.8f;
                    zc0Var.f(22);
                    if (w92Var != null) {
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.n(null, null, zc0Var, user);
                    }
                } else if (rjc.D(user)) {
                    zc0Var.p = 0.8f;
                    zc0Var.f(1);
                    if (w92Var != null) {
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.n(null, null, zc0Var, user);
                    }
                } else {
                    zc0Var.p = 1.0f;
                    if (w92Var != null) {
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.a.V(user, zc0Var, null, true, 3, false);
                    }
                }
            } else if (ve2.p0(chat)) {
                long c = hw1Var.c();
                int i3 = this.K;
                if (ve2.A(i3, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User X1 = hw1Var.getMessagesController().X1(Long.valueOf(c));
                        zc0Var.q(X1);
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.g(X1, zc0Var);
                    } else {
                        TLRPC.Chat M0 = hw1Var.getMessagesController().M0(Long.valueOf(-c));
                        zc0Var.p(M0);
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.g(M0, zc0Var);
                    }
                } else {
                    w92Var.setAnimatedEmojiDrawable(null);
                    zr4.o(i3, chat, zc0Var, w92Var);
                }
                w92Var.setRoundRadius(am.M(21.0f));
            } else if (chat != null) {
                zc0Var.p = 1.0f;
                zc0Var.p(chat);
                if (w92Var != null) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.g(chat, zc0Var);
                    if (chat.forum) {
                        if (li7.s1(djc.t0).O1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = am.M(f);
                    } else {
                        M = am.M(21.0f);
                    }
                    w92Var.setRoundRadius(M);
                }
            }
        }
    }

    public final nm c(long j) {
        if (j == 0) {
            return null;
        }
        nm nmVar = this.h0;
        nmVar.j(j, false);
        nmVar.k(Integer.valueOf(jwb.w0(jwb.oi, this.e0)));
        int M = am.M(1.0f);
        nmVar.J = 0;
        nmVar.K = M;
        return nmVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == ru7.n4) {
            ut1 ut1Var = this.h;
            if (ut1Var != null) {
                ut1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == ru7.j3) {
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
                RectF rectF = am.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-am.M(3.0f), -am.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - am.O(0.33f), imageView.getScaleX() * am.O(12.0f), jwb.Em);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * am.O(7.66f), jwb.Em);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa2.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        a1c a1cVar = this.G;
        if (a1cVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            on0 on0Var = this.a;
            if (!z2) {
                on0Var.a(true, z);
                a1cVar.b(i);
                return;
            }
            on0Var.a(false, z);
        }
    }

    public lf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public wqa getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        ut1 ut1Var = this.r;
        if (ut1Var != null) {
            return ut1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        ut1 ut1Var = this.r;
        if (ut1Var != null) {
            return ut1Var;
        }
        io ioVar = this.s;
        if (ioVar != null) {
            return ioVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public kua getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        ut1 ut1Var = this.h;
        if (ut1Var != null) {
            f = Math.max(0.0f, ut1Var.getExactWidthIncludeDrawables());
        }
        ut1 ut1Var2 = this.r;
        if (ut1Var2 != null) {
            f = Math.max(f, ut1Var2.getExactWidthIncludeDrawables());
        }
        w92 w92Var = this.e;
        if (w92Var != null && w92Var.getVisibility() == 0) {
            M = am.M(70.0f);
        } else {
            M = am.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = ay3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232826).mutate();
                this.t0 = mutate;
                int i4 = jwb.oi;
                ewb ewbVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                hxb.x(this, mutate, i4, ewbVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232827).mutate();
                this.u0 = mutate2;
                hxb.x(this, mutate2, jwb.pi, this.e0, mode);
                this.h.j(new zo2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = jh6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof m1a) {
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
            if (!(this.h.getRightDrawable2() instanceof m1a) || ((m1a) this.h.getRightDrawable2()).f != i) {
                m1a m1aVar = new m1a(i);
                if (i == 2) {
                    i2 = jwb.p7;
                } else {
                    i2 = jwb.B8;
                }
                m1aVar.b(jwb.w0(i2, this.e0));
                this.h.j(m1aVar);
                if (i == 2) {
                    i3 = 2131744922;
                } else {
                    i3 = 2131745518;
                }
                this.r0 = jh6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && fi3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof om) && (((om) this.h.getRightDrawable()).a instanceof pm)) {
                ((pm) ((om) this.h.getRightDrawable()).a).o(this.h);
            }
            if (fi3.f(emojiStatus) != 0) {
                this.g0.j(fi3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232317).mutate();
                this.s0 = mutate3;
                hxb.x(this, mutate3, jwb.oi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(jwb.w0(jwb.oi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = jh6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        ut1 ut1Var = this.h;
        hxb.q(ut1Var);
        ut1 ut1Var2 = this.r;
        hxb.q(ut1Var2);
        ut1Var.setTextColor(i);
        ut1Var2.setTextColor(i2);
        ut1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ut1 ut1Var = this.h;
        ut1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = jh6.M0(2131747559, null);
            } else {
                this.r0 = null;
            }
            ut1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        zc0 zc0Var = this.J;
        zc0Var.q(user);
        boolean B = rjc.B(user);
        w92 w92Var = this.e;
        if (B) {
            zc0Var.f(12);
            zc0Var.p = 0.8f;
            if (w92Var != null) {
                w92Var.n(null, null, zc0Var, user);
            }
        } else if (rjc.u(user)) {
            zc0Var.f(21);
            zc0Var.p = 0.8f;
            if (w92Var != null) {
                w92Var.n(null, null, zc0Var, user);
            }
        } else if (rjc.D(user) && !z) {
            zc0Var.f(1);
            zc0Var.p = 0.8f;
            if (w92Var != null) {
                w92Var.n(null, null, zc0Var, user);
            }
        } else {
            zc0Var.p = 1.0f;
            if (w92Var != null) {
                w92Var.g(user, zc0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = jh6.M0(2131742783, null);
        } else if (i == 1) {
            str = jh6.M0(2131751768, null);
        } else if (i == 5) {
            str = jh6.M0(2131743384, null);
        } else if (i == 4) {
            str = jh6.M0(2131751766, null);
        } else {
            str = null;
        }
        ewb ewbVar = this.e0;
        io ioVar = this.s;
        ut1 ut1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (ut1Var != null) {
                    ut1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        ut1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            hxb.W(ut1Var, i2, ewbVar);
                            ut1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (ioVar != null) {
                    ioVar.c(charSequence, !jh6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        ioVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            hxb.U(ioVar, i3, ewbVar);
                            ioVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (ut1Var != null) {
            if (this.a0 == null) {
                this.a0 = ut1Var.getText();
            }
            ut1Var.k(str);
            Integer num3 = this.c0;
            if (num3 != null) {
                ut1Var.setTextColor(num3.intValue());
            } else {
                int i4 = jwb.B8;
                hxb.W(ut1Var, i4, ewbVar);
                ut1Var.setTag(Integer.valueOf(i4));
            }
        } else if (ioVar != null) {
            if (this.a0 == null) {
                this.a0 = ioVar.getText();
            }
            ioVar.c(str, !jh6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                ioVar.setTextColor(num4.intValue());
            } else {
                int i5 = jwb.B8;
                hxb.U(ioVar, i5, ewbVar);
                ioVar.setTag(Integer.valueOf(i5));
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
        hw1 hw1Var = this.H;
        if (hw1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = hw1Var.s8;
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
                    TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == djc.h(i).e()) && X1.status.expires > 10000)) {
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
        ewb ewbVar = this.e0;
        boolean[] zArr2 = this.S;
        io ioVar = this.s;
        ut1 ut1Var = this.r;
        ut1 ut1Var2 = this.h;
        int i10 = this.K;
        hw1 hw1Var = this.H;
        if (hw1Var != null) {
            if (hw1Var.g4 == 6) {
                String str = hw1Var.e4.link;
                a61[] a61VarArr = a61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i11 = hw1Var.i();
            TLRPC.Chat chat = hw1Var.e;
            if (rjc.D(i11) && hw1Var.g4 == 0 && hw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || li7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((rjc.D(i11) && !z2) || rjc.B(i11) || ((i11 != null && i11.id == 489000) || ((i = hw1Var.g4) != 0 && i != 8))) && hw1Var.g4 != 3) {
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
                    li7.e1().edit().putInt("savedmsgschatshint", li7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = li7.s1(i10).C1(hw1Var.a(), hw1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (C1 != null && C1.length() != 0 && (!ve2.T(chat) || chat.megagroup)) {
                if (hw1Var.k8() && ut1Var2.getTag() != null) {
                    ut1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ut1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.R.addListener(new z92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        ut1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = li7.s1(i10).D1(hw1Var.a(), hw1Var.s4);
                if (D1 != null && D1.intValue() == 5) {
                    charSequence = ay3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = C1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (hw1Var.k8() && !hw1Var.x4) {
                if (ut1Var2.getTag() == null) {
                    ut1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.R;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.R = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(ut1Var2, property2, am.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new z92(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    ut1Var2.setTranslationY(am.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i12 = hw1Var.g4;
                if (i12 == 8) {
                    if (hw1Var.i4) {
                        charSequence = jh6.M0(2131752178, null);
                        z4 = false;
                    } else {
                        if (hw1Var.c() == 0) {
                            z6c z6cVar = hw1Var.getMessagesController().j4;
                            long j = -hw1Var.a();
                            if (z6cVar.e(j) && (l = z6cVar.l(j)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = jh6.H(',', "Chats", i7);
                            } else {
                                G = jh6.M0(2131752178, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = li7.s1(i10).j4.f(chat.id, hw1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = jh6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = jh6.a0(null, null, 2131743586, zr4.j(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i12 == 3) {
                        b1a F1 = hw1Var.getMessagesController().F1();
                        long f7 = hw1Var.f7();
                        ArrayList arrayList = F1.j;
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList.size()) {
                                a1a a1aVar = (a1a) arrayList.get(i13);
                                if (a1aVar.a == f7) {
                                    i5 = a1aVar.e;
                                    break;
                                }
                                i13++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = jh6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (hw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = li7.s1(i10).j4.f(chat.id, hw1Var.c());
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
                                G = jh6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = jh6.a0(null, null, 2131743586, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = hw1Var.s8;
                            int i14 = this.V;
                            if (ve2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i14 > 1) {
                                            G = ah4.y(jh6.G(i2, "Members", new Object[0]), ", ", jh6.G(Math.min(i14, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = jh6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean D12 = am.D1();
                                        int i15 = chatFull.participants_count;
                                        if (D12) {
                                            iArr[0] = i15;
                                            S = String.valueOf(i15);
                                        } else {
                                            S = jh6.S(iArr, i15);
                                        }
                                        if (chat.megagroup) {
                                            G = jh6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = jh6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = jh6.M0(2131748506, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = jh6.M0(2131748369, null).toLowerCase();
                                    } else if (ve2.t0(chat)) {
                                        G = jh6.M0(2131748365, null).toLowerCase();
                                    } else {
                                        G = jh6.M0(2131748368, null).toLowerCase();
                                    }
                                } else if (ve2.t0(chat)) {
                                    G = jh6.M0(2131752282, null).toLowerCase();
                                } else {
                                    G = jh6.M0(2131752293, null).toLowerCase();
                                }
                            } else if (ve2.k0(chat)) {
                                G = jh6.M0(2131742306, null);
                            } else if (ve2.l0(chat)) {
                                G = jh6.M0(2131742312, null);
                            } else {
                                int i16 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i16 = chatParticipants.participants.size();
                                }
                                if (i14 > 1 && i16 != 0) {
                                    G = ah4.y(jh6.G(i16, "Members", new Object[0]), ", ", jh6.G(i14, "OnlineCount", new Object[0]));
                                } else {
                                    G = jh6.G(i16, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (i11 != null) {
                                TLRPC.User X1 = li7.s1(i10).X1(Long.valueOf(i11.id));
                                if (X1 != null) {
                                    i11 = X1;
                                }
                                if (!rjc.B(i11)) {
                                    long j2 = i11.id;
                                    if (j2 != 489000) {
                                        if (j2 == djc.h(i10).e()) {
                                            charSequence = z5 ? am.G2(jh6.M0(2131745548, null), false) : jh6.M0(2131752148, null);
                                        } else {
                                            long j3 = i11.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (li7.K2(i11)) {
                                                    charSequence = jh6.M0(2131743897, null);
                                                } else if (i11.bot) {
                                                    int i17 = i11.bot_active_users;
                                                    charSequence = i17 != 0 ? jh6.H(',', "BotUsers", i17) : rjc.e(i11);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = jh6.d0(i10, i11, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = jh6.M0(2131745211, null);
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
                i8 = jwb.pa;
            } else {
                i8 = jwb.B8;
            }
            this.b0 = i8;
            if (this.a0 == null) {
                if (ut1Var != null) {
                    ut1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        hxb.W(ut1Var, this.b0, ewbVar);
                        ut1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        ut1Var.setTextColor(num.intValue());
                    }
                } else {
                    ioVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        hxb.U(ioVar, this.b0, ewbVar);
                        ioVar.setTag(Integer.valueOf(this.b0));
                    } else {
                        ioVar.setTextColor(num2.intValue());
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
        hw1 hw1Var = this.H;
        if (hw1Var != null) {
            int i = this.K;
            ru7.f(i).b(this, ru7.V1);
            ru7.e().b(this, ru7.n4);
            if (hw1Var.g4 == 3) {
                ru7.f(i).b(this, ru7.j3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        nm nmVar = this.g0;
        if (nmVar != null) {
            nmVar.a();
        }
        nm nmVar2 = this.h0;
        if (nmVar2 != null) {
            nmVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hw1 hw1Var = this.H;
        if (hw1Var != null) {
            int i = this.K;
            ru7.f(i).n(this, ru7.V1);
            ru7.e().n(this, ru7.n4);
            if (hw1Var.g4 == 3) {
                ru7.f(i).n(this, ru7.j3);
            }
        }
        nm nmVar = this.g0;
        if (nmVar != null) {
            nmVar.b();
        }
        nm nmVar2 = this.h0;
        if (nmVar2 != null) {
            nmVar2.b();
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
        ut1 ut1Var = this.r;
        if (ut1Var != null) {
            sb.append(ut1Var.getText());
        } else {
            io ioVar = this.s;
            if (ioVar != null) {
                sb.append(ioVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, jh6.M0(2131747444, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        w92 w92Var = this.e;
        int measuredHeight = ((currentActionBarHeight - w92Var.getMeasuredHeight()) - 2) / 2;
        if (this.L) {
            i5 = am.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.m0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = am.M(f) + i6;
        int i7 = this.M + 1;
        int i8 = i6 + 1;
        w92Var.layout(i7, i8, w92Var.getMeasuredWidth() + i7, w92Var.getMeasuredHeight() + i8);
        int i9 = this.M;
        int visibility = w92Var.getVisibility();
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
        int M2 = i9 + am.M(f2) + this.N;
        kua kuaVar = (kua) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ut1 ut1Var = this.h;
        if (visibility2 != 8) {
            ut1Var.layout(M2, (am.M(1.66f) + i6) - ut1Var.getPaddingTop(), ut1Var.getMeasuredWidth() + M2, ut1Var.getPaddingBottom() + ((am.M(1.66f) + (ut1Var.getTextHeight() + i6)) - ut1Var.getPaddingTop()));
            if (kuaVar != null) {
                kuaVar.layout(M2, am.M(1.66f) + i6, kuaVar.getMeasuredWidth() + M2, am.M(1.66f) + kuaVar.getTextHeight() + i6);
            }
        } else {
            ut1Var.layout(M2, (am.M(11.0f) + i6) - ut1Var.getPaddingTop(), ut1Var.getMeasuredWidth() + M2, ut1Var.getPaddingBottom() + ((am.M(11.0f) + (ut1Var.getTextHeight() + i6)) - ut1Var.getPaddingTop()));
            if (kuaVar != null) {
                kuaVar.layout(M2, am.M(10.0f) + i6, kuaVar.getMeasuredWidth() + M2, am.M(10.0f) + kuaVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(am.M(29.0f) + this.M, am.M(27.33f) + i6, imageView.getMeasuredWidth() + am.M(29.0f) + this.M, imageView.getMeasuredHeight() + am.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(am.M(19.333f) + this.M, i6 - am.M(8.0f), imageView2.getMeasuredWidth() + am.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (i6 - am.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(am.M(28.0f) + this.M, am.M(24.0f) + i6, imageView3.getMeasuredWidth() + am.M(28.0f) + this.M, imageView3.getMeasuredHeight() + am.M(24.0f) + i6);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(am.M(28.0f) + this.M, am.M(24.0f) + i6, imageView4.getMeasuredWidth() + am.M(28.0f) + this.M, imageView4.getMeasuredHeight() + am.M(24.0f) + i6);
        }
        ut1 ut1Var2 = this.r;
        if (ut1Var2 != null) {
            ut1Var2.layout(M2, M, ut1Var2.getMeasuredWidth() + M2, ut1Var2.getTextHeight() + M);
        } else {
            io ioVar = this.s;
            if (ioVar != null) {
                ioVar.layout(M2, M, ioVar.getMeasuredWidth() + M2, ioVar.getTextHeight() + M);
            }
        }
        kua kuaVar2 = (kua) this.w.get();
        if (kuaVar2 != null) {
            kuaVar2.layout(M2, M, kuaVar2.getMeasuredWidth() + M2, kuaVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        w92 w92Var = this.e;
        int i4 = 0;
        if (w92Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - am.M(i3 + 16);
        float f3 = this.d;
        w92Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(am.M(32.0f), Integer.MIN_VALUE);
        ut1 ut1Var = this.h;
        ut1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        io ioVar = this.s;
        ut1 ut1Var2 = this.r;
        if (ut1Var2 != null) {
            ut1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), Integer.MIN_VALUE));
        } else if (ioVar != null) {
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(am.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(am.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.P;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.Q = i5;
            View view = (kua) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            kua kuaVar = new kua(getContext());
            atomicReference.set(kuaVar);
            int i6 = jwb.A8;
            ewb ewbVar = this.e0;
            hxb.W(kuaVar, i6, ewbVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            kuaVar.setTextSizePx(am.M(f));
            kuaVar.setGravity(3);
            kuaVar.setTypeface(am.o());
            kuaVar.setLeftDrawableTopPadding(-am.M(1.3f));
            kuaVar.i(ut1Var.getRightDrawable());
            kuaVar.j(ut1Var.getRightDrawable2());
            kuaVar.setRightDrawableOutside(ut1Var.getRightDrawableOutside());
            kuaVar.setLeftDrawable(ut1Var.getLeftDrawable());
            kuaVar.l(ut1Var.getText(), false);
            ViewPropertyAnimator duration = kuaVar.animate().alpha(0.0f).setDuration(350L);
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).withEndAction(new s92(this, (byte) 0)).start();
            addView(kuaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (kua) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            kua kuaVar2 = new kua(getContext());
            atomicReference2.set(kuaVar2);
            int i7 = jwb.B8;
            hxb.W(kuaVar2, i7, ewbVar);
            kuaVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            kuaVar2.setTextSizePx(am.M(f2));
            kuaVar2.setGravity(3);
            if (ut1Var2 != null) {
                kuaVar2.l(ut1Var2.getText(), false);
            } else if (ioVar != null) {
                kuaVar2.l(ioVar.getText(), false);
            }
            kuaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).withEndAction(new s92(this, (byte) 1)).start();
            addView(kuaVar2);
            setClipChildren(false);
        }
        kua kuaVar3 = (kua) atomicReference.get();
        if (kuaVar3 != null) {
            int i8 = this.Q;
            if (w92Var.getVisibility() == 0) {
                i4 = 54;
            }
            kuaVar3.measure(zr8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(24.0f), Integer.MIN_VALUE));
        }
        this.P = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        e61 e61Var = this.i0;
        s92 s92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            e61Var.c(true);
            am.r(s92Var);
            am.g3(s92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            e61Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            am.r(s92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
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

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        zc0 zc0Var = this.J;
        zc0Var.p(chat);
        w92 w92Var = this.e;
        if (w92Var != null) {
            w92Var.g(chat, zc0Var);
            if (ve2.c0(chat)) {
                if (chat != null && li7.s1(djc.t0).O1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            w92Var.setRoundRadius(am.M(f));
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
            ut1 ut1Var = this.r;
            if (ut1Var != null) {
                ut1Var.k(charSequence);
            } else {
                io ioVar = this.s;
                if (ioVar != null) {
                    ioVar.setText(charSequence);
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
        jab jabVar = this.O;
        ewb ewbVar = this.e0;
        if (jabVar != null) {
            jabVar.b(jwb.w0(jwb.pa, ewbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int w0 = jwb.w0(jwb.oi, ewbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || w0 != this.y0) {
                this.y0 = w0;
                porterDuffColorFilter = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        nm nmVar = this.h0;
        if (nmVar != null) {
            nmVar.k(Integer.valueOf(jwb.w0(jwb.oi, ewbVar)));
        }
        nm nmVar2 = this.g0;
        if (nmVar2 != null) {
            nmVar2.k(Integer.valueOf(jwb.w0(jwb.oi, ewbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int w02 = jwb.w0(jwb.oi, ewbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || w02 != this.y0) {
                this.y0 = w02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int w03 = jwb.w0(jwb.pi, ewbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || w03 != this.z0) {
                this.z0 = w03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(w03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        ut1 ut1Var = this.h;
        if (ut1Var != null) {
            try {
                if (ut1Var.getRightDrawable2() instanceof m1a) {
                    m1a m1aVar = (m1a) ut1Var.getRightDrawable2();
                    if (m1aVar.f == 2) {
                        i = jwb.p7;
                    } else {
                        i = jwb.B8;
                    }
                    m1aVar.b(jwb.w0(i, ewbVar));
                }
            } catch (Exception e) {
                lf4.g(e, true);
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
    public final void I(float f, int i) {
    }
}
