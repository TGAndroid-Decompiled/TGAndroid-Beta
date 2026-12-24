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
public class ec2 extends FrameLayout implements hg4, f38, e8c {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final rdc J;
    public final yx1 K;
    public final slb[] L;
    public final le0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public slb R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final fp0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final ac2 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final s1b g0;
    public final kv1 h;
    public final h8c h0;
    public boolean i0;
    public final pn j0;
    public final pn k0;
    public final v71 l0;
    public final wb2 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final kv1 r;
    public boolean r0;
    public final kp s;
    public boolean s0;
    public String t0;
    public String u0;
    public Drawable v0;
    public final AtomicReference w;
    public Drawable w0;
    public final ImageView x;
    public Drawable x0;
    public final ImageView y;
    public boolean y0;
    public PorterDuffColorFilter z0;

    public ec2(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.h8c r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, h8c):void");
    }

    private void setTypingAnimation(boolean z) {
        yx1 yx1Var = this.K;
        kv1 kv1Var = this.r;
        if (kv1Var != null) {
            int i = 0;
            slb[] slbVarArr = this.L;
            if (z) {
                try {
                    int intValue = pq7.v1(this.N).G1(yx1Var.a(), yx1Var.w4).intValue();
                    slb slbVar = slbVarArr[intValue];
                    if (slbVar != null) {
                        h8c h8cVar = this.h0;
                        if (intValue == 5) {
                            kv1Var.g(slbVar, "**oo**");
                            slbVarArr[intValue].b(l8c.u0(l8c.ja, h8cVar));
                            kv1Var.setLeftDrawable((Drawable) null);
                        } else {
                            kv1Var.g(null, null);
                            slbVarArr[intValue].b(l8c.u0(l8c.ja, h8cVar));
                            kv1Var.setLeftDrawable(slbVarArr[intValue]);
                        }
                        this.R = slbVarArr[intValue];
                        while (i < slbVarArr.length) {
                            slb slbVar2 = slbVarArr[i];
                            if (slbVar2 != null) {
                                if (i == intValue) {
                                    slbVar2.d();
                                } else {
                                    slbVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            }
            this.R = null;
            kv1Var.setLeftDrawable((Drawable) null);
            kv1Var.g(null, null);
            while (i < slbVarArr.length) {
                slb slbVar3 = slbVarArr[i];
                if (slbVar3 != null) {
                    slbVar3.e();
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
        yx1 yx1Var = this.K;
        if (yx1Var != null) {
            TLRPC.User j = yx1Var.j();
            TLRPC.Chat chat = yx1Var.e;
            if (yx1Var.k4 == 3) {
                long l7 = yx1Var.l7();
                if (l7 >= 0) {
                    user = yx1Var.getMessagesController().a2(Long.valueOf(l7));
                    chat = null;
                } else {
                    chat = yx1Var.getMessagesController().N0(Long.valueOf(-l7));
                    user = null;
                }
            } else {
                user = j;
            }
            le0 le0Var = this.M;
            ac2 ac2Var = this.e;
            if (user != null) {
                le0Var.q(user);
                if (uwc.B(user)) {
                    le0Var.p = 0.8f;
                    le0Var.f(12);
                    if (ac2Var != null) {
                        ac2Var.setAnimatedEmojiDrawable(null);
                        ac2Var.m(null, null, le0Var, user);
                    }
                } else if (uwc.u(user)) {
                    le0Var.p = 0.8f;
                    le0Var.f(21);
                    if (ac2Var != null) {
                        ac2Var.setAnimatedEmojiDrawable(null);
                        ac2Var.m(null, null, le0Var, user);
                    }
                } else if (uwc.D(user) && yx1Var.k4 == 3) {
                    le0Var.p = 0.8f;
                    le0Var.f(22);
                    if (ac2Var != null) {
                        ac2Var.setAnimatedEmojiDrawable(null);
                        ac2Var.m(null, null, le0Var, user);
                    }
                } else if (uwc.D(user)) {
                    le0Var.p = 0.8f;
                    le0Var.f(1);
                    if (ac2Var != null) {
                        ac2Var.setAnimatedEmojiDrawable(null);
                        ac2Var.m(null, null, le0Var, user);
                    }
                } else {
                    le0Var.p = 1.0f;
                    if (ac2Var != null) {
                        ac2Var.setAnimatedEmojiDrawable(null);
                        ac2Var.a.U(user, le0Var, null, true, 3, false);
                    }
                }
            } else if (hh2.p0(chat)) {
                long c = yx1Var.c();
                int i2 = this.N;
                if (hh2.A(i2, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User a2 = yx1Var.getMessagesController().a2(Long.valueOf(c));
                        le0Var.q(a2);
                        ac2Var.setAnimatedEmojiDrawable(null);
                        ac2Var.g(a2, le0Var);
                    } else {
                        TLRPC.Chat N0 = yx1Var.getMessagesController().N0(Long.valueOf(-c));
                        le0Var.p(N0);
                        ac2Var.setAnimatedEmojiDrawable(null);
                        ac2Var.g(N0, le0Var);
                    }
                } else {
                    ac2Var.setAnimatedEmojiDrawable(null);
                    px4.n(i2, chat, le0Var, ac2Var);
                }
                ac2Var.setRoundRadius(cn.M(21.0f));
            } else if (chat != null) {
                le0Var.p = 1.0f;
                le0Var.p(chat);
                if (ac2Var != null) {
                    ac2Var.setAnimatedEmojiDrawable(null);
                    ac2Var.g(chat, le0Var);
                    if (chat.forum) {
                        if (pq7.v1(hwc.w0).R1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = cn.M(f);
                    } else {
                        M = cn.M(21.0f);
                    }
                    ac2Var.setRoundRadius(M);
                }
            }
        }
    }

    public final pn c(long j) {
        if (j == 0) {
            return null;
        }
        pn pnVar = this.k0;
        pnVar.j(j, false);
        pnVar.k(Integer.valueOf(l8c.u0(l8c.ii, this.h0)));
        int M = cn.M(1.0f);
        pnVar.M = 0;
        pnVar.N = M;
        return pnVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
            }
        } else if (i == j38.r4) {
            kv1 kv1Var = this.h;
            if (kv1Var != null) {
                kv1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == j38.m3) {
            n(true);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        float a = this.l0.a(0.02f);
        canvas.scale(a, a, getPivotX(), getHeight() - (a.getCurrentActionBarHeight() / 2.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.o0) {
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
                RectF rectF = cn.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-cn.M(3.0f), -cn.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - cn.O(0.33f), imageView.getScaleX() * cn.O(12.0f), l8c.ym);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * cn.O(7.66f), l8c.ym);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        rdc rdcVar = this.J;
        if (rdcVar != null) {
            boolean z2 = this.q0;
            if (i == 0 && !this.a0) {
                return;
            }
            fp0 fp0Var = this.a;
            if (!z2) {
                fp0Var.a(true, z);
                rdcVar.b(i);
                return;
            }
            fp0Var.a(false, z);
        }
    }

    public yg0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public s1b getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        kv1 kv1Var = this.r;
        if (kv1Var != null) {
            return kv1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        kv1 kv1Var = this.r;
        if (kv1Var != null) {
            return kv1Var;
        }
        kp kpVar = this.s;
        if (kpVar != null) {
            return kpVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public p5b getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        kv1 kv1Var = this.h;
        if (kv1Var != null) {
            f = Math.max(0.0f, kv1Var.getExactWidthIncludeDrawables());
        }
        kv1 kv1Var2 = this.r;
        if (kv1Var2 != null) {
            f = Math.max(f, kv1Var2.getExactWidthIncludeDrawables());
        }
        ac2 ac2Var = this.e;
        if (ac2Var != null && ac2Var.getVisibility() == 0) {
            M = cn.M(70.0f);
        } else {
            M = cn.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = u24.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232831).mutate();
                this.w0 = mutate;
                int i4 = l8c.ii;
                h8c h8cVar = this.h0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                n9c.x(this, mutate, i4, h8cVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232832).mutate();
                this.x0 = mutate2;
                n9c.x(this, mutate2, l8c.ji, this.h0, mode);
                this.h.j(new sr2(this.w0, this.x0));
                this.r0 = true;
                this.u0 = xo6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof cca) {
                this.h.j(null);
                this.r0 = false;
                this.u0 = null;
            }
        } else {
            this.s0 = true;
            if (z) {
                i = 0;
            } else if (z2) {
                i = 1;
            } else {
                i = 2;
            }
            if (!(this.h.getRightDrawable2() instanceof cca) || ((cca) this.h.getRightDrawable2()).f != i) {
                cca ccaVar = new cca(i);
                if (i == 2) {
                    i2 = l8c.j7;
                } else {
                    i2 = l8c.v8;
                }
                ccaVar.b(l8c.u0(i2, this.h0));
                this.h.j(ccaVar);
                if (i == 2) {
                    i3 = 2131744796;
                } else {
                    i3 = 2131745421;
                }
                this.u0 = xo6.M0(i3, null);
                this.r0 = true;
            }
        }
        if (!z5 && km3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.t0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof qn) && (((qn) this.h.getRightDrawable()).a instanceof rn)) {
                ((rn) ((qn) this.h.getRightDrawable()).a).o(this.h);
            }
            if (km3.f(emojiStatus) != 0) {
                this.j0.j(km3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232322).mutate();
                this.v0 = mutate3;
                n9c.x(this, mutate3, l8c.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(l8c.u0(l8c.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = xo6.M0(2131754797, null);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.p(z6);
        }
    }

    public final void i(int i, int i2) {
        kv1 kv1Var = this.h;
        n9c.q(kv1Var);
        kv1 kv1Var2 = this.r;
        n9c.q(kv1Var2);
        kv1Var.setTextColor(i);
        kv1Var2.setTextColor(i2);
        kv1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        kv1 kv1Var = this.h;
        kv1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = xo6.M0(2131747463, null);
            } else {
                this.u0 = null;
            }
            kv1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.p(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        le0 le0Var = this.M;
        le0Var.q(user);
        boolean B = uwc.B(user);
        ac2 ac2Var = this.e;
        if (B) {
            le0Var.f(12);
            le0Var.p = 0.8f;
            if (ac2Var != null) {
                ac2Var.m(null, null, le0Var, user);
            }
        } else if (uwc.u(user)) {
            le0Var.f(21);
            le0Var.p = 0.8f;
            if (ac2Var != null) {
                ac2Var.m(null, null, le0Var, user);
            }
        } else if (uwc.D(user) && !z) {
            le0Var.f(1);
            le0Var.p = 0.8f;
            if (ac2Var != null) {
                ac2Var.m(null, null, le0Var, user);
            }
        } else {
            le0Var.p = 1.0f;
            if (ac2Var != null) {
                ac2Var.g(user, le0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.c0;
        if (i == 2) {
            str = xo6.M0(2131742654, null);
        } else if (i == 1) {
            str = xo6.M0(2131751732, null);
        } else if (i == 5) {
            str = xo6.M0(2131743256, null);
        } else if (i == 4) {
            str = xo6.M0(2131751730, null);
        } else {
            str = null;
        }
        h8c h8cVar = this.h0;
        kp kpVar = this.s;
        kv1 kv1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (kv1Var != null) {
                    kv1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        kv1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            n9c.W(kv1Var, i2, h8cVar);
                            kv1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (kpVar != null) {
                    kpVar.c(charSequence, !xo6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        kpVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            n9c.U(kpVar, i3, h8cVar);
                            kpVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (kv1Var != null) {
            if (this.d0 == null) {
                this.d0 = kv1Var.getText();
            }
            kv1Var.k(str);
            Integer num3 = this.f0;
            if (num3 != null) {
                kv1Var.setTextColor(num3.intValue());
            } else {
                int i4 = l8c.v8;
                n9c.W(kv1Var, i4, h8cVar);
                kv1Var.setTag(Integer.valueOf(i4));
            }
        } else if (kpVar != null) {
            if (this.d0 == null) {
                this.d0 = kpVar.getText();
            }
            kpVar.c(str, !xo6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                kpVar.setTextColor(num4.intValue());
            } else {
                int i5 = l8c.v8;
                n9c.U(kpVar, i5, h8cVar);
                kpVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.p(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        yx1 yx1Var = this.K;
        if (yx1Var != null) {
            this.b0 = 0;
            TLRPC.ChatFull chatFull = yx1Var.x8;
            if (chatFull != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
                    if (z && chatFull.participants_count > 200) {
                        this.b0 = chatFull.online_count;
                        return;
                    }
                    return;
                }
                for (int i2 = 0; i2 < chatFull.participants.participants.size(); i2++) {
                    TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (a2 != null && (userStatus = a2.status) != null && ((userStatus.expires > currentTime || a2.id == hwc.h(i).e()) && a2.status.expires > 10000)) {
                        this.b0++;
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
        ArrayList m;
        int i8;
        int i9;
        h8c h8cVar = this.h0;
        boolean[] zArr2 = this.V;
        kp kpVar = this.s;
        kv1 kv1Var = this.r;
        kv1 kv1Var2 = this.h;
        int i10 = this.N;
        yx1 yx1Var = this.K;
        if (yx1Var != null) {
            if (yx1Var.k4 == 6) {
                String str = yx1Var.i4.link;
                r71[] r71VarArr = r71.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User j = yx1Var.j();
            TLRPC.Chat chat = yx1Var.e;
            if (uwc.D(j) && yx1Var.k4 == 0 && yx1Var.getMessagesController().I1().c() >= 3 && (this.y0 || pq7.f1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((uwc.D(j) && !z2) || uwc.B(j) || ((j != null && j.id == 489000) || ((i = yx1Var.k4) != 0 && i != 8))) && yx1Var.k4 != 3) {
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
                if (!this.y0) {
                    pq7.f1().edit().putInt("savedmsgschatshint", pq7.f1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence F1 = pq7.v1(i10).F1(yx1Var.a(), yx1Var.w4, false);
            CharSequence charSequence = "";
            if (F1 != null) {
                F1 = TextUtils.replace(F1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (F1 != null && F1.length() != 0 && (!hh2.T(chat) || chat.megagroup)) {
                if (yx1Var.q8() && kv1Var2.getTag() != null) {
                    kv1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kv1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.U.addListener(new dc2(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        kv1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer G1 = pq7.v1(i10).G1(yx1Var.a(), yx1Var.w4);
                if (G1 != null && G1.intValue() == 5) {
                    charSequence = u24.m(F1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = F1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (yx1Var.q8() && !yx1Var.B4) {
                if (kv1Var2.getTag() == null) {
                    kv1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.U;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.U = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(kv1Var2, property2, cn.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.U.addListener(new dc2(this, (byte) 0));
                        this.U.setDuration(180L);
                        this.U.start();
                        return;
                    }
                    kv1Var2.setTranslationY(cn.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i11 = yx1Var.k4;
                if (i11 == 8) {
                    if (yx1Var.m4) {
                        charSequence = xo6.M0(2131752143, null);
                        z4 = false;
                    } else {
                        if (yx1Var.c() == 0) {
                            qjc qjcVar = yx1Var.getMessagesController().m4;
                            long j2 = -yx1Var.a();
                            if (qjcVar.f(j2) && (m = qjcVar.m(j2)) != null) {
                                i7 = m.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = xo6.H(',', "Chats", i7);
                            } else {
                                G = xo6.M0(2131752143, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic g = pq7.v1(i10).m4.g(chat.id, yx1Var.c());
                            if (g != null) {
                                i6 = g.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = xo6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = xo6.a0(null, null, 2131743458, px4.i(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i11 == 3) {
                        qba I1 = yx1Var.getMessagesController().I1();
                        long l7 = yx1Var.l7();
                        ArrayList arrayList = I1.j;
                        int i12 = 0;
                        while (true) {
                            if (i12 < arrayList.size()) {
                                pba pbaVar = (pba) arrayList.get(i12);
                                if (pbaVar.a == l7) {
                                    i5 = pbaVar.e;
                                    break;
                                }
                                i12++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = xo6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (yx1Var.B4 && chat != null) {
                            TLRPC.TL_forumTopic g2 = pq7.v1(i10).m4.g(chat.id, yx1Var.c());
                            if (g2 != null) {
                                i3 = 1;
                                i4 = g2.totalMessagesCount - 1;
                            } else {
                                i3 = 1;
                                i4 = 0;
                            }
                            if (i4 > 0) {
                                Object[] objArr = new Object[i3];
                                objArr[0] = Integer.valueOf(i4);
                                G = xo6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = xo6.a0(null, null, 2131743458, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = yx1Var.x8;
                            int i13 = this.b0;
                            if (hh2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i13 > 1) {
                                            G = yz6.m(xo6.G(i2, "Members", new Object[0]), ", ", xo6.G(Math.min(i13, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = xo6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean E1 = cn.E1();
                                        int i14 = chatFull.participants_count;
                                        if (E1) {
                                            iArr[0] = i14;
                                            S = String.valueOf(i14);
                                        } else {
                                            S = xo6.S(iArr, i14);
                                        }
                                        if (chat.megagroup) {
                                            G = xo6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = xo6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = xo6.M0(2131748415, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = xo6.M0(2131748278, null).toLowerCase();
                                    } else if (hh2.t0(chat)) {
                                        G = xo6.M0(2131748274, null).toLowerCase();
                                    } else {
                                        G = xo6.M0(2131748277, null).toLowerCase();
                                    }
                                } else if (hh2.t0(chat)) {
                                    G = xo6.M0(2131752247, null).toLowerCase();
                                } else {
                                    G = xo6.M0(2131752258, null).toLowerCase();
                                }
                            } else if (hh2.k0(chat)) {
                                G = xo6.M0(2131742172, null);
                            } else if (hh2.l0(chat)) {
                                G = xo6.M0(2131742178, null);
                            } else {
                                int i15 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i15 = chatParticipants.participants.size();
                                }
                                if (i13 > 1 && i15 != 0) {
                                    G = yz6.m(xo6.G(i15, "Members", new Object[0]), ", ", xo6.G(i13, "OnlineCount", new Object[0]));
                                } else {
                                    G = xo6.G(i15, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (j != null) {
                                TLRPC.User a2 = pq7.v1(i10).a2(Long.valueOf(j.id));
                                if (a2 != null) {
                                    j = a2;
                                }
                                if (!uwc.B(j)) {
                                    long j3 = j.id;
                                    if (j3 != 489000) {
                                        if (j3 == hwc.h(i10).e()) {
                                            charSequence = z5 ? cn.H2(xo6.M0(2131745451, null), false) : xo6.M0(2131752112, null);
                                        } else {
                                            long j4 = j.id;
                                            if (j4 != 333000 && j4 != 777000 && j4 != 42777) {
                                                if (pq7.N2(j)) {
                                                    charSequence = xo6.M0(2131743771, null);
                                                } else if (j.bot) {
                                                    int i16 = j.bot_active_users;
                                                    charSequence = i16 != 0 ? xo6.H(',', "BotUsers", i16) : uwc.e(j);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.i0) {
                                                        zArr = this.W;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = xo6.d0(i10, j, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = xo6.M0(2131745114, null);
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
                i8 = l8c.ja;
            } else {
                i8 = l8c.v8;
            }
            this.e0 = i8;
            if (this.d0 == null) {
                if (kv1Var != null) {
                    kv1Var.k(charSequence);
                    Integer num = this.f0;
                    if (num == null) {
                        n9c.W(kv1Var, this.e0, h8cVar);
                        kv1Var.setTag(Integer.valueOf(this.e0));
                    } else {
                        kv1Var.setTextColor(num.intValue());
                    }
                } else {
                    kpVar.c(charSequence, z, true);
                    Integer num2 = this.f0;
                    if (num2 == null) {
                        n9c.U(kpVar, this.e0, h8cVar);
                        kpVar.setTag(Integer.valueOf(this.e0));
                    } else {
                        kpVar.setTextColor(num2.intValue());
                    }
                }
            } else {
                this.d0 = charSequence;
            }
            a aVar = this.D0;
            if (aVar != null) {
                aVar.p(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx1 yx1Var = this.K;
        if (yx1Var != null) {
            int i = this.N;
            j38.f(i).b(this, j38.V1);
            j38.e().b(this, j38.r4);
            if (yx1Var.k4 == 3) {
                j38.f(i).b(this, j38.m3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        pn pnVar = this.j0;
        if (pnVar != null) {
            pnVar.a();
        }
        pn pnVar2 = this.k0;
        if (pnVar2 != null) {
            pnVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx1 yx1Var = this.K;
        if (yx1Var != null) {
            int i = this.N;
            j38.f(i).n(this, j38.V1);
            j38.e().n(this, j38.r4);
            if (yx1Var.k4 == 3) {
                j38.f(i).n(this, j38.m3);
            }
        }
        pn pnVar = this.j0;
        if (pnVar != null) {
            pnVar.b();
        }
        pn pnVar2 = this.k0;
        if (pnVar2 != null) {
            pnVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.getText());
        if (this.t0 != null) {
            sb.append(", ");
            sb.append(this.t0);
        }
        if (this.u0 != null) {
            sb.append(", ");
            sb.append(this.u0);
        }
        sb.append("\n");
        kv1 kv1Var = this.r;
        if (kv1Var != null) {
            sb.append(kv1Var.getText());
        } else {
            kp kpVar = this.s;
            if (kpVar != null) {
                sb.append(kpVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xo6.M0(2131747348, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        ac2 ac2Var = this.e;
        int measuredHeight = ((currentActionBarHeight - ac2Var.getMeasuredHeight()) - 2) / 2;
        if (this.O) {
            i5 = cn.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.p0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = cn.M(f) + i6;
        int i7 = this.P + 1;
        int i8 = i6 + 1;
        ac2Var.layout(i7, i8, ac2Var.getMeasuredWidth() + i7, ac2Var.getMeasuredHeight() + i8);
        int i9 = this.P;
        int visibility = ac2Var.getVisibility();
        boolean z2 = this.p0;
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
        int M2 = i9 + cn.M(f2) + this.Q;
        p5b p5bVar = (p5b) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        kv1 kv1Var = this.h;
        if (visibility2 != 8) {
            kv1Var.layout(M2, (cn.M(1.66f) + i6) - kv1Var.getPaddingTop(), kv1Var.getMeasuredWidth() + M2, kv1Var.getPaddingBottom() + ((cn.M(1.66f) + (kv1Var.getTextHeight() + i6)) - kv1Var.getPaddingTop()));
            if (p5bVar != null) {
                p5bVar.layout(M2, cn.M(1.66f) + i6, p5bVar.getMeasuredWidth() + M2, cn.M(1.66f) + p5bVar.getTextHeight() + i6);
            }
        } else {
            kv1Var.layout(M2, (cn.M(11.0f) + i6) - kv1Var.getPaddingTop(), kv1Var.getMeasuredWidth() + M2, kv1Var.getPaddingBottom() + ((cn.M(11.0f) + (kv1Var.getTextHeight() + i6)) - kv1Var.getPaddingTop()));
            if (p5bVar != null) {
                p5bVar.layout(M2, cn.M(10.0f) + i6, p5bVar.getMeasuredWidth() + M2, cn.M(10.0f) + p5bVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(cn.M(29.0f) + this.P, cn.M(27.33f) + i6, imageView.getMeasuredWidth() + cn.M(29.0f) + this.P, imageView.getMeasuredHeight() + cn.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(cn.M(19.333f) + this.P, i6 - cn.M(8.0f), imageView2.getMeasuredWidth() + cn.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (i6 - cn.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(cn.M(28.0f) + this.P, cn.M(24.0f) + i6, imageView3.getMeasuredWidth() + cn.M(28.0f) + this.P, imageView3.getMeasuredHeight() + cn.M(24.0f) + i6);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(cn.M(28.0f) + this.P, cn.M(24.0f) + i6, imageView4.getMeasuredWidth() + cn.M(28.0f) + this.P, imageView4.getMeasuredHeight() + cn.M(24.0f) + i6);
        }
        kv1 kv1Var2 = this.r;
        if (kv1Var2 != null) {
            kv1Var2.layout(M2, M, kv1Var2.getMeasuredWidth() + M2, kv1Var2.getTextHeight() + M);
        } else {
            kp kpVar = this.s;
            if (kpVar != null) {
                kpVar.layout(M2, M, kpVar.getMeasuredWidth() + M2, kpVar.getTextHeight() + M);
            }
        }
        p5b p5bVar2 = (p5b) this.w.get();
        if (p5bVar2 != null) {
            p5bVar2.layout(M2, M, p5bVar2.getMeasuredWidth() + M2, p5bVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        ac2 ac2Var = this.e;
        int i4 = 0;
        if (ac2Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - cn.M(i3 + 16);
        float f3 = this.d;
        ac2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), Integer.MIN_VALUE);
        kv1 kv1Var = this.h;
        kv1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        kp kpVar = this.s;
        kv1 kv1Var2 = this.r;
        if (kv1Var2 != null) {
            kv1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), Integer.MIN_VALUE));
        } else if (kpVar != null) {
            kpVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(cn.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(cn.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.S;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.T = i5;
            View view = (p5b) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            p5b p5bVar = new p5b(getContext());
            atomicReference.set(p5bVar);
            int i6 = l8c.u8;
            h8c h8cVar = this.h0;
            n9c.W(p5bVar, i6, h8cVar);
            if (this.p0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            p5bVar.setTextSizePx(cn.M(f));
            p5bVar.setGravity(3);
            p5bVar.setTypeface(cn.o());
            p5bVar.setLeftDrawableTopPadding(-cn.M(1.3f));
            p5bVar.i(kv1Var.getRightDrawable());
            p5bVar.j(kv1Var.getRightDrawable2());
            p5bVar.setRightDrawableOutside(kv1Var.getRightDrawableOutside());
            p5bVar.setLeftDrawable(kv1Var.getLeftDrawable());
            p5bVar.l(kv1Var.getText(), false);
            ViewPropertyAnimator duration = p5bVar.animate().alpha(0.0f).setDuration(350L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).withEndAction(new wb2(this, (byte) 0)).start();
            addView(p5bVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (p5b) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            p5b p5bVar2 = new p5b(getContext());
            atomicReference2.set(p5bVar2);
            int i7 = l8c.v8;
            n9c.W(p5bVar2, i7, h8cVar);
            p5bVar2.setTag(Integer.valueOf(i7));
            if (this.p0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            p5bVar2.setTextSizePx(cn.M(f2));
            p5bVar2.setGravity(3);
            if (kv1Var2 != null) {
                p5bVar2.l(kv1Var2.getText(), false);
            } else if (kpVar != null) {
                p5bVar2.l(kpVar.getText(), false);
            }
            p5bVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).withEndAction(new wb2(this, (byte) 1)).start();
            addView(p5bVar2);
            setClipChildren(false);
        }
        p5b p5bVar3 = (p5b) atomicReference.get();
        if (p5bVar3 != null) {
            int i8 = this.T;
            if (ac2Var.getVisibility() == 0) {
                i4 = 54;
            }
            p5bVar3.measure(j19.g(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), Integer.MIN_VALUE));
        }
        this.S = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        v71 v71Var = this.l0;
        wb2 wb2Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            v71Var.c(true);
            cn.r(wb2Var);
            cn.h3(wb2Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            v71Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            cn.r(wb2Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        le0 le0Var = this.M;
        le0Var.p(chat);
        ac2 ac2Var = this.e;
        if (ac2Var != null) {
            ac2Var.g(chat, le0Var);
            if (hh2.c0(chat)) {
                if (chat != null && pq7.v1(hwc.w0).R1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            ac2Var.setRoundRadius(cn.M(f));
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
        this.P = i;
    }

    public void setOccupyStatusBar(boolean z) {
        this.O = z;
    }

    public void setOverrideSubtitleColor(Integer num) {
        this.f0 = num;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.l0.c(z);
    }

    public void setRightAvatarPadding(int i) {
        this.Q = i;
    }

    public void setStoriesForceState(Integer num) {
        this.c = num;
    }

    public void setSubtitle(CharSequence charSequence) {
        if (this.d0 == null) {
            kv1 kv1Var = this.r;
            if (kv1Var != null) {
                kv1Var.k(charSequence);
            } else {
                kp kpVar = this.s;
                if (kpVar != null) {
                    kpVar.setText(charSequence);
                }
            }
        } else {
            this.d0 = charSequence;
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.p(true);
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
        slb slbVar = this.R;
        h8c h8cVar = this.h0;
        if (slbVar != null) {
            slbVar.b(l8c.u0(l8c.ja, h8cVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = l8c.u0(l8c.ii, h8cVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        pn pnVar = this.k0;
        if (pnVar != null) {
            pnVar.k(Integer.valueOf(l8c.u0(l8c.ii, h8cVar)));
        }
        pn pnVar2 = this.j0;
        if (pnVar2 != null) {
            pnVar2.k(Integer.valueOf(l8c.u0(l8c.ii, h8cVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = l8c.u0(l8c.ii, h8cVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = l8c.u0(l8c.ji, h8cVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        kv1 kv1Var = this.h;
        if (kv1Var != null) {
            try {
                if (kv1Var.getRightDrawable2() instanceof cca) {
                    cca ccaVar = (cca) kv1Var.getRightDrawable2();
                    if (ccaVar.f == 2) {
                        i = l8c.j7;
                    } else {
                        i = l8c.v8;
                    }
                    ccaVar.b(l8c.u0(i, h8cVar));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        invalidate();
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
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
    public final void v0(float f, int i) {
    }
}
