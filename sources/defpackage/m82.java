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
public class m82 extends FrameLayout implements d94, hq7, qrb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final owb G;
    public final cv1 H;
    public final x5b[] I;
    public final rb0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public x5b O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final fm0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final qma d0;
    public final i82 e;
    public final trb e0;
    public final boolean f;
    public boolean f0;
    public final ul g0;
    public final ps1 h;
    public final ul h0;
    public final w41 i0;
    public final e82 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final ps1 r;
    public String r0;
    public final in s;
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

    public m82(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.trb r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m82.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, trb):void");
    }

    private void setTypingAnimation(boolean z) {
        cv1 cv1Var = this.H;
        ps1 ps1Var = this.r;
        if (ps1Var != null) {
            int i = 0;
            x5b[] x5bVarArr = this.I;
            if (z) {
                try {
                    int intValue = ef7.s1(this.K).D1(cv1Var.a(), cv1Var.s4).intValue();
                    x5b x5bVar = x5bVarArr[intValue];
                    if (x5bVar != null) {
                        trb trbVar = this.e0;
                        if (intValue == 5) {
                            ps1Var.g(x5bVar, "**oo**");
                            x5bVarArr[intValue].b(xrb.v0(xrb.pa, trbVar));
                            ps1Var.setLeftDrawable((Drawable) null);
                        } else {
                            ps1Var.g(null, null);
                            x5bVarArr[intValue].b(xrb.v0(xrb.pa, trbVar));
                            ps1Var.setLeftDrawable(x5bVarArr[intValue]);
                        }
                        this.O = x5bVarArr[intValue];
                        while (i < x5bVarArr.length) {
                            x5b x5bVar2 = x5bVarArr[i];
                            if (x5bVar2 != null) {
                                if (i == intValue) {
                                    x5bVar2.d();
                                } else {
                                    x5bVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            }
            this.O = null;
            ps1Var.setLeftDrawable((Drawable) null);
            ps1Var.g(null, null);
            while (i < x5bVarArr.length) {
                x5b x5bVar3 = x5bVarArr[i];
                if (x5bVar3 != null) {
                    x5bVar3.e();
                }
                i++;
            }
        }
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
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
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            TLRPC.User i2 = cv1Var.i();
            TLRPC.Chat chat = cv1Var.e;
            if (cv1Var.g4 == 3) {
                long d7 = cv1Var.d7();
                if (d7 >= 0) {
                    user = cv1Var.getMessagesController().X1(Long.valueOf(d7));
                    chat = null;
                } else {
                    chat = cv1Var.getMessagesController().M0(Long.valueOf(-d7));
                    user = null;
                }
            } else {
                user = i2;
            }
            rb0 rb0Var = this.J;
            i82 i82Var = this.e;
            if (user != null) {
                rb0Var.q(user);
                if (jfc.B(user)) {
                    rb0Var.p = 0.8f;
                    rb0Var.f(12);
                    if (i82Var != null) {
                        i82Var.setAnimatedEmojiDrawable(null);
                        i82Var.n(null, null, rb0Var, user);
                    }
                } else if (jfc.u(user)) {
                    rb0Var.p = 0.8f;
                    rb0Var.f(21);
                    if (i82Var != null) {
                        i82Var.setAnimatedEmojiDrawable(null);
                        i82Var.n(null, null, rb0Var, user);
                    }
                } else if (jfc.D(user) && cv1Var.g4 == 3) {
                    rb0Var.p = 0.8f;
                    rb0Var.f(22);
                    if (i82Var != null) {
                        i82Var.setAnimatedEmojiDrawable(null);
                        i82Var.n(null, null, rb0Var, user);
                    }
                } else if (jfc.D(user)) {
                    rb0Var.p = 0.8f;
                    rb0Var.f(1);
                    if (i82Var != null) {
                        i82Var.setAnimatedEmojiDrawable(null);
                        i82Var.n(null, null, rb0Var, user);
                    }
                } else {
                    rb0Var.p = 1.0f;
                    if (i82Var != null) {
                        i82Var.setAnimatedEmojiDrawable(null);
                        i82Var.a.V(user, rb0Var, null, true, 3, false);
                    }
                }
            } else if (gd2.p0(chat)) {
                long c = cv1Var.c();
                int i3 = this.K;
                if (gd2.A(i3, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User X1 = cv1Var.getMessagesController().X1(Long.valueOf(c));
                        rb0Var.q(X1);
                        i82Var.setAnimatedEmojiDrawable(null);
                        i82Var.g(X1, rb0Var);
                    } else {
                        TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-c));
                        rb0Var.p(M0);
                        i82Var.setAnimatedEmojiDrawable(null);
                        i82Var.g(M0, rb0Var);
                    }
                } else {
                    i82Var.setAnimatedEmojiDrawable(null);
                    up4.o(i3, chat, rb0Var, i82Var);
                }
                i82Var.setRoundRadius(hl.M(21.0f));
            } else if (chat != null) {
                rb0Var.p = 1.0f;
                rb0Var.p(chat);
                if (i82Var != null) {
                    i82Var.setAnimatedEmojiDrawable(null);
                    i82Var.g(chat, rb0Var);
                    if (chat.forum) {
                        if (ef7.s1(wec.t0).O1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = hl.M(f);
                    } else {
                        M = hl.M(21.0f);
                    }
                    i82Var.setRoundRadius(M);
                }
            }
        }
    }

    public final ul c(long j) {
        if (j == 0) {
            return null;
        }
        ul ulVar = this.h0;
        ulVar.j(j, false);
        ulVar.k(Integer.valueOf(xrb.v0(xrb.qi, this.e0)));
        int M = hl.M(1.0f);
        ulVar.J = 0;
        ulVar.K = M;
        return ulVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.T1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == lq7.l4) {
            ps1 ps1Var = this.h;
            if (ps1Var != null) {
                ps1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == lq7.h3) {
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
                RectF rectF = hl.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-hl.M(3.0f), -hl.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - hl.O(0.33f), imageView.getScaleX() * hl.O(12.0f), xrb.Gm);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * hl.O(7.66f), xrb.Gm);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m82.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        owb owbVar = this.G;
        if (owbVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            fm0 fm0Var = this.a;
            if (!z2) {
                fm0Var.a(true, z);
                owbVar.b(i);
                return;
            }
            fm0Var.a(false, z);
        }
    }

    public de0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public qma getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        ps1 ps1Var = this.r;
        if (ps1Var != null) {
            return ps1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        ps1 ps1Var = this.r;
        if (ps1Var != null) {
            return ps1Var;
        }
        in inVar = this.s;
        if (inVar != null) {
            return inVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public xpa getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        ps1 ps1Var = this.h;
        if (ps1Var != null) {
            f = Math.max(0.0f, ps1Var.getExactWidthIncludeDrawables());
        }
        ps1 ps1Var2 = this.r;
        if (ps1Var2 != null) {
            f = Math.max(f, ps1Var2.getExactWidthIncludeDrawables());
        }
        i82 i82Var = this.e;
        if (i82Var != null && i82Var.getVisibility() == 0) {
            M = hl.M(70.0f);
        } else {
            M = hl.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = bw3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232818).mutate();
                this.t0 = mutate;
                int i4 = xrb.qi;
                trb trbVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                vsb.x(this, mutate, i4, trbVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232819).mutate();
                this.u0 = mutate2;
                vsb.x(this, mutate2, xrb.ri, this.e0, mode);
                this.h.j(new jn2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = xd6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof px9) {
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
            if (!(this.h.getRightDrawable2() instanceof px9) || ((px9) this.h.getRightDrawable2()).f != i) {
                px9 px9Var = new px9(i);
                if (i == 2) {
                    i2 = xrb.p7;
                } else {
                    i2 = xrb.B8;
                }
                px9Var.b(xrb.v0(i2, this.e0));
                this.h.j(px9Var);
                if (i == 2) {
                    i3 = 2131744992;
                } else {
                    i3 = 2131745582;
                }
                this.r0 = xd6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && ig3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof vl) && (((vl) this.h.getRightDrawable()).a instanceof wl)) {
                ((wl) ((vl) this.h.getRightDrawable()).a).o(this.h);
            }
            if (ig3.f(emojiStatus) != 0) {
                this.g0.j(ig3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232315).mutate();
                this.s0 = mutate3;
                vsb.x(this, mutate3, xrb.qi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(xrb.v0(xrb.qi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = xd6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.l(z6);
        }
    }

    public final void i(int i, int i2) {
        ps1 ps1Var = this.h;
        vsb.q(ps1Var);
        ps1 ps1Var2 = this.r;
        vsb.q(ps1Var2);
        ps1Var.setTextColor(i);
        ps1Var2.setTextColor(i2);
        ps1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ps1 ps1Var = this.h;
        ps1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = xd6.M0(2131747620, null);
            } else {
                this.r0 = null;
            }
            ps1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.l(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        rb0 rb0Var = this.J;
        rb0Var.q(user);
        boolean B = jfc.B(user);
        i82 i82Var = this.e;
        if (B) {
            rb0Var.f(12);
            rb0Var.p = 0.8f;
            if (i82Var != null) {
                i82Var.n(null, null, rb0Var, user);
            }
        } else if (jfc.u(user)) {
            rb0Var.f(21);
            rb0Var.p = 0.8f;
            if (i82Var != null) {
                i82Var.n(null, null, rb0Var, user);
            }
        } else if (jfc.D(user) && !z) {
            rb0Var.f(1);
            rb0Var.p = 0.8f;
            if (i82Var != null) {
                i82Var.n(null, null, rb0Var, user);
            }
        } else {
            rb0Var.p = 1.0f;
            if (i82Var != null) {
                i82Var.g(user, rb0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = xd6.M0(2131742856, null);
        } else if (i == 1) {
            str = xd6.M0(2131751766, null);
        } else if (i == 5) {
            str = xd6.M0(2131743457, null);
        } else if (i == 4) {
            str = xd6.M0(2131751764, null);
        } else {
            str = null;
        }
        trb trbVar = this.e0;
        in inVar = this.s;
        ps1 ps1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (ps1Var != null) {
                    ps1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        ps1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            vsb.W(ps1Var, i2, trbVar);
                            ps1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (inVar != null) {
                    inVar.c(charSequence, !xd6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        inVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            vsb.U(inVar, i3, trbVar);
                            inVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (ps1Var != null) {
            if (this.a0 == null) {
                this.a0 = ps1Var.getText();
            }
            ps1Var.k(str);
            Integer num3 = this.c0;
            if (num3 != null) {
                ps1Var.setTextColor(num3.intValue());
            } else {
                int i4 = xrb.B8;
                vsb.W(ps1Var, i4, trbVar);
                ps1Var.setTag(Integer.valueOf(i4));
            }
        } else if (inVar != null) {
            if (this.a0 == null) {
                this.a0 = inVar.getText();
            }
            inVar.c(str, !xd6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                inVar.setTextColor(num4.intValue());
            } else {
                int i5 = xrb.B8;
                vsb.U(inVar, i5, trbVar);
                inVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.l(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = cv1Var.s8;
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
                    TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == wec.h(i).e()) && X1.status.expires > 10000)) {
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
        trb trbVar = this.e0;
        boolean[] zArr2 = this.S;
        in inVar = this.s;
        ps1 ps1Var = this.r;
        ps1 ps1Var2 = this.h;
        int i10 = this.K;
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            if (cv1Var.g4 == 6) {
                String str = cv1Var.e4.link;
                s41[] s41VarArr = s41.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i11 = cv1Var.i();
            TLRPC.Chat chat = cv1Var.e;
            if (jfc.D(i11) && cv1Var.g4 == 0 && cv1Var.getMessagesController().F1().c() >= 3 && (this.v0 || ef7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((jfc.D(i11) && !z2) || jfc.B(i11) || ((i11 != null && i11.id == 489000) || ((i = cv1Var.g4) != 0 && i != 8))) && cv1Var.g4 != 3) {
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
                    ef7.e1().edit().putInt("savedmsgschatshint", ef7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = ef7.s1(i10).C1(cv1Var.a(), cv1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (C1 != null && C1.length() != 0 && (!gd2.T(chat) || chat.megagroup)) {
                if (cv1Var.i8() && ps1Var2.getTag() != null) {
                    ps1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ps1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.R.addListener(new l82(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        ps1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = ef7.s1(i10).D1(cv1Var.a(), cv1Var.s4);
                if (D1 != null && D1.intValue() == 5) {
                    charSequence = bw3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = C1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (cv1Var.i8() && !cv1Var.x4) {
                if (ps1Var2.getTag() == null) {
                    ps1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.R;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.R = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(ps1Var2, property2, hl.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new l82(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    ps1Var2.setTranslationY(hl.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i12 = cv1Var.g4;
                if (i12 == 8) {
                    if (cv1Var.i4) {
                        charSequence = xd6.M0(2131752176, null);
                        z4 = false;
                    } else {
                        if (cv1Var.c() == 0) {
                            p2c p2cVar = cv1Var.getMessagesController().h4;
                            long j = -cv1Var.a();
                            if (p2cVar.e(j) && (l = p2cVar.l(j)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = xd6.H(',', "Chats", i7);
                            } else {
                                G = xd6.M0(2131752176, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = ef7.s1(i10).h4.f(chat.id, cv1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = xd6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = xd6.a0(null, null, 2131743659, up4.j(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i12 == 3) {
                        ex9 F1 = cv1Var.getMessagesController().F1();
                        long d7 = cv1Var.d7();
                        ArrayList arrayList = F1.j;
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList.size()) {
                                dx9 dx9Var = (dx9) arrayList.get(i13);
                                if (dx9Var.a == d7) {
                                    i5 = dx9Var.e;
                                    break;
                                }
                                i13++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = xd6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (cv1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = ef7.s1(i10).h4.f(chat.id, cv1Var.c());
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
                                G = xd6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = xd6.a0(null, null, 2131743659, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = cv1Var.s8;
                            int i14 = this.V;
                            if (gd2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i14 > 1) {
                                            G = uv6.o(xd6.G(i2, "Members", new Object[0]), ", ", xd6.G(Math.min(i14, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = xd6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean B1 = hl.B1();
                                        int i15 = chatFull.participants_count;
                                        if (B1) {
                                            iArr[0] = i15;
                                            S = String.valueOf(i15);
                                        } else {
                                            S = xd6.S(iArr, i15);
                                        }
                                        if (chat.megagroup) {
                                            G = xd6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = xd6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = xd6.M0(2131748525, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = xd6.M0(2131748388, null).toLowerCase();
                                    } else if (gd2.t0(chat)) {
                                        G = xd6.M0(2131748384, null).toLowerCase();
                                    } else {
                                        G = xd6.M0(2131748387, null).toLowerCase();
                                    }
                                } else if (gd2.t0(chat)) {
                                    G = xd6.M0(2131752280, null).toLowerCase();
                                } else {
                                    G = xd6.M0(2131752291, null).toLowerCase();
                                }
                            } else if (gd2.k0(chat)) {
                                G = xd6.M0(2131742379, null);
                            } else if (gd2.l0(chat)) {
                                G = xd6.M0(2131742385, null);
                            } else {
                                int i16 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i16 = chatParticipants.participants.size();
                                }
                                if (i14 > 1 && i16 != 0) {
                                    G = uv6.o(xd6.G(i16, "Members", new Object[0]), ", ", xd6.G(i14, "OnlineCount", new Object[0]));
                                } else {
                                    G = xd6.G(i16, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (i11 != null) {
                                TLRPC.User X1 = ef7.s1(i10).X1(Long.valueOf(i11.id));
                                if (X1 != null) {
                                    i11 = X1;
                                }
                                if (!jfc.B(i11)) {
                                    long j2 = i11.id;
                                    if (j2 != 489000) {
                                        if (j2 == wec.h(i10).e()) {
                                            charSequence = z5 ? hl.E2(xd6.M0(2131745612, null), false) : xd6.M0(2131752146, null);
                                        } else {
                                            long j3 = i11.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (ef7.K2(i11)) {
                                                    charSequence = xd6.M0(2131743970, null);
                                                } else if (i11.bot) {
                                                    int i17 = i11.bot_active_users;
                                                    charSequence = i17 != 0 ? xd6.H(',', "BotUsers", i17) : jfc.e(i11);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = xd6.d0(i10, i11, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = xd6.M0(2131745281, null);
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
                i8 = xrb.pa;
            } else {
                i8 = xrb.B8;
            }
            this.b0 = i8;
            if (this.a0 == null) {
                if (ps1Var != null) {
                    ps1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        vsb.W(ps1Var, this.b0, trbVar);
                        ps1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        ps1Var.setTextColor(num.intValue());
                    }
                } else {
                    inVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        vsb.U(inVar, this.b0, trbVar);
                        inVar.setTag(Integer.valueOf(this.b0));
                    } else {
                        inVar.setTextColor(num2.intValue());
                    }
                }
            } else {
                this.a0 = charSequence;
            }
            a aVar = this.A0;
            if (aVar != null) {
                aVar.l(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            int i = this.K;
            lq7.f(i).b(this, lq7.T1);
            lq7.e().b(this, lq7.l4);
            if (cv1Var.g4 == 3) {
                lq7.f(i).b(this, lq7.h3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        ul ulVar = this.g0;
        if (ulVar != null) {
            ulVar.a();
        }
        ul ulVar2 = this.h0;
        if (ulVar2 != null) {
            ulVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            int i = this.K;
            lq7.f(i).n(this, lq7.T1);
            lq7.e().n(this, lq7.l4);
            if (cv1Var.g4 == 3) {
                lq7.f(i).n(this, lq7.h3);
            }
        }
        ul ulVar = this.g0;
        if (ulVar != null) {
            ulVar.b();
        }
        ul ulVar2 = this.h0;
        if (ulVar2 != null) {
            ulVar2.b();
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
        ps1 ps1Var = this.r;
        if (ps1Var != null) {
            sb.append(ps1Var.getText());
        } else {
            in inVar = this.s;
            if (inVar != null) {
                sb.append(inVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xd6.M0(2131747505, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        i82 i82Var = this.e;
        int measuredHeight = ((currentActionBarHeight - i82Var.getMeasuredHeight()) - 2) / 2;
        if (this.L) {
            i5 = hl.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.m0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = hl.M(f) + i6;
        int i7 = this.M + 1;
        int i8 = i6 + 1;
        i82Var.layout(i7, i8, i82Var.getMeasuredWidth() + i7, i82Var.getMeasuredHeight() + i8);
        int i9 = this.M;
        int visibility = i82Var.getVisibility();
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
        int M2 = i9 + hl.M(f2) + this.N;
        xpa xpaVar = (xpa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ps1 ps1Var = this.h;
        if (visibility2 != 8) {
            ps1Var.layout(M2, (hl.M(1.66f) + i6) - ps1Var.getPaddingTop(), ps1Var.getMeasuredWidth() + M2, ps1Var.getPaddingBottom() + ((hl.M(1.66f) + (ps1Var.getTextHeight() + i6)) - ps1Var.getPaddingTop()));
            if (xpaVar != null) {
                xpaVar.layout(M2, hl.M(1.66f) + i6, xpaVar.getMeasuredWidth() + M2, hl.M(1.66f) + xpaVar.getTextHeight() + i6);
            }
        } else {
            ps1Var.layout(M2, (hl.M(11.0f) + i6) - ps1Var.getPaddingTop(), ps1Var.getMeasuredWidth() + M2, ps1Var.getPaddingBottom() + ((hl.M(11.0f) + (ps1Var.getTextHeight() + i6)) - ps1Var.getPaddingTop()));
            if (xpaVar != null) {
                xpaVar.layout(M2, hl.M(10.0f) + i6, xpaVar.getMeasuredWidth() + M2, hl.M(10.0f) + xpaVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(hl.M(29.0f) + this.M, hl.M(27.33f) + i6, imageView.getMeasuredWidth() + hl.M(29.0f) + this.M, imageView.getMeasuredHeight() + hl.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(hl.M(19.333f) + this.M, i6 - hl.M(8.0f), imageView2.getMeasuredWidth() + hl.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (i6 - hl.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(hl.M(28.0f) + this.M, hl.M(24.0f) + i6, imageView3.getMeasuredWidth() + hl.M(28.0f) + this.M, imageView3.getMeasuredHeight() + hl.M(24.0f) + i6);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(hl.M(28.0f) + this.M, hl.M(24.0f) + i6, imageView4.getMeasuredWidth() + hl.M(28.0f) + this.M, imageView4.getMeasuredHeight() + hl.M(24.0f) + i6);
        }
        ps1 ps1Var2 = this.r;
        if (ps1Var2 != null) {
            ps1Var2.layout(M2, M, ps1Var2.getMeasuredWidth() + M2, ps1Var2.getTextHeight() + M);
        } else {
            in inVar = this.s;
            if (inVar != null) {
                inVar.layout(M2, M, inVar.getMeasuredWidth() + M2, inVar.getTextHeight() + M);
            }
        }
        xpa xpaVar2 = (xpa) this.w.get();
        if (xpaVar2 != null) {
            xpaVar2.layout(M2, M, xpaVar2.getMeasuredWidth() + M2, xpaVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        i82 i82Var = this.e;
        int i4 = 0;
        if (i82Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - hl.M(i3 + 16);
        float f3 = this.d;
        i82Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hl.M(32.0f), Integer.MIN_VALUE);
        ps1 ps1Var = this.h;
        ps1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        in inVar = this.s;
        ps1 ps1Var2 = this.r;
        if (ps1Var2 != null) {
            ps1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), Integer.MIN_VALUE));
        } else if (inVar != null) {
            inVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(hl.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(hl.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.P;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.Q = i5;
            View view = (xpa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            xpa xpaVar = new xpa(getContext());
            atomicReference.set(xpaVar);
            int i6 = xrb.A8;
            trb trbVar = this.e0;
            vsb.W(xpaVar, i6, trbVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            xpaVar.setTextSizePx(hl.M(f));
            xpaVar.setGravity(3);
            xpaVar.setTypeface(hl.o());
            xpaVar.setLeftDrawableTopPadding(-hl.M(1.3f));
            xpaVar.i(ps1Var.getRightDrawable());
            xpaVar.j(ps1Var.getRightDrawable2());
            xpaVar.setRightDrawableOutside(ps1Var.getRightDrawableOutside());
            xpaVar.setLeftDrawable(ps1Var.getLeftDrawable());
            xpaVar.l(ps1Var.getText(), false);
            ViewPropertyAnimator duration = xpaVar.animate().alpha(0.0f).setDuration(350L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).withEndAction(new e82(this, (byte) 0)).start();
            addView(xpaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (xpa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            xpa xpaVar2 = new xpa(getContext());
            atomicReference2.set(xpaVar2);
            int i7 = xrb.B8;
            vsb.W(xpaVar2, i7, trbVar);
            xpaVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            xpaVar2.setTextSizePx(hl.M(f2));
            xpaVar2.setGravity(3);
            if (ps1Var2 != null) {
                xpaVar2.l(ps1Var2.getText(), false);
            } else if (inVar != null) {
                xpaVar2.l(inVar.getText(), false);
            }
            xpaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).withEndAction(new e82(this, (byte) 1)).start();
            addView(xpaVar2);
            setClipChildren(false);
        }
        xpa xpaVar3 = (xpa) atomicReference.get();
        if (xpaVar3 != null) {
            int i8 = this.Q;
            if (i82Var.getVisibility() == 0) {
                i4 = 54;
            }
            xpaVar3.measure(tn8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), Integer.MIN_VALUE));
        }
        this.P = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        w41 w41Var = this.i0;
        e82 e82Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            w41Var.c(true);
            hl.r(e82Var);
            hl.e3(e82Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            w41Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            hl.r(e82Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        rb0 rb0Var = this.J;
        rb0Var.p(chat);
        i82 i82Var = this.e;
        if (i82Var != null) {
            i82Var.g(chat, rb0Var);
            if (gd2.c0(chat)) {
                if (chat != null && ef7.s1(wec.t0).O1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            i82Var.setRoundRadius(hl.M(f));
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
            ps1 ps1Var = this.r;
            if (ps1Var != null) {
                ps1Var.k(charSequence);
            } else {
                in inVar = this.s;
                if (inVar != null) {
                    inVar.setText(charSequence);
                }
            }
        } else {
            this.a0 = charSequence;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.l(true);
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
        x5b x5bVar = this.O;
        trb trbVar = this.e0;
        if (x5bVar != null) {
            x5bVar.b(xrb.v0(xrb.pa, trbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = xrb.v0(xrb.qi, trbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || v0 != this.y0) {
                this.y0 = v0;
                porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        ul ulVar = this.h0;
        if (ulVar != null) {
            ulVar.k(Integer.valueOf(xrb.v0(xrb.qi, trbVar)));
        }
        ul ulVar2 = this.g0;
        if (ulVar2 != null) {
            ulVar2.k(Integer.valueOf(xrb.v0(xrb.qi, trbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = xrb.v0(xrb.qi, trbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = xrb.v0(xrb.ri, trbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || v03 != this.z0) {
                this.z0 = v03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        ps1 ps1Var = this.h;
        if (ps1Var != null) {
            try {
                if (ps1Var.getRightDrawable2() instanceof px9) {
                    px9 px9Var = (px9) ps1Var.getRightDrawable2();
                    if (px9Var.f == 2) {
                        i = xrb.p7;
                    } else {
                        i = xrb.B8;
                    }
                    px9Var.b(xrb.v0(i, trbVar));
                }
            } catch (Exception e) {
                ed4.g(e, true);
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
    public final void X(float f, int i) {
    }
}
