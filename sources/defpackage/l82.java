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
public class l82 extends FrameLayout implements b94, ap7, hqb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final hvb G;
    public final cv1 H;
    public final r4b[] I;
    public final rb0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public r4b O;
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
    public final kla d0;
    public final h82 e;
    public final kqb e0;
    public final boolean f;
    public boolean f0;
    public final tl g0;
    public final ps1 h;
    public final tl h0;
    public final w41 i0;
    public final d82 j0;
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

    public l82(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.kqb r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l82.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, kqb):void");
    }

    private void setTypingAnimation(boolean z) {
        cv1 cv1Var = this.H;
        ps1 ps1Var = this.r;
        if (ps1Var != null) {
            int i = 0;
            r4b[] r4bVarArr = this.I;
            if (z) {
                try {
                    int intValue = ce7.s1(this.K).D1(cv1Var.a(), cv1Var.s4).intValue();
                    r4b r4bVar = r4bVarArr[intValue];
                    if (r4bVar != null) {
                        kqb kqbVar = this.e0;
                        if (intValue == 5) {
                            ps1Var.g(r4bVar, "**oo**");
                            r4bVarArr[intValue].b(pqb.v0(pqb.pa, kqbVar));
                            ps1Var.setLeftDrawable((Drawable) null);
                        } else {
                            ps1Var.g(null, null);
                            r4bVarArr[intValue].b(pqb.v0(pqb.pa, kqbVar));
                            ps1Var.setLeftDrawable(r4bVarArr[intValue]);
                        }
                        this.O = r4bVarArr[intValue];
                        while (i < r4bVarArr.length) {
                            r4b r4bVar2 = r4bVarArr[i];
                            if (r4bVar2 != null) {
                                if (i == intValue) {
                                    r4bVar2.d();
                                } else {
                                    r4bVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            }
            this.O = null;
            ps1Var.setLeftDrawable((Drawable) null);
            ps1Var.g(null, null);
            while (i < r4bVarArr.length) {
                r4b r4bVar3 = r4bVarArr[i];
                if (r4bVar3 != null) {
                    r4bVar3.e();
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
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            TLRPC.User h = cv1Var.h();
            TLRPC.Chat chat = cv1Var.e;
            if (cv1Var.g4 == 3) {
                long e7 = cv1Var.e7();
                if (e7 >= 0) {
                    user = cv1Var.getMessagesController().X1(Long.valueOf(e7));
                    chat = null;
                } else {
                    chat = cv1Var.getMessagesController().M0(Long.valueOf(-e7));
                    user = null;
                }
            } else {
                user = h;
            }
            rb0 rb0Var = this.J;
            h82 h82Var = this.e;
            if (user != null) {
                rb0Var.q(user);
                if (cec.B(user)) {
                    rb0Var.p = 0.8f;
                    rb0Var.f(12);
                    if (h82Var != null) {
                        h82Var.setAnimatedEmojiDrawable(null);
                        h82Var.n(null, null, rb0Var, user);
                    }
                } else if (cec.u(user)) {
                    rb0Var.p = 0.8f;
                    rb0Var.f(21);
                    if (h82Var != null) {
                        h82Var.setAnimatedEmojiDrawable(null);
                        h82Var.n(null, null, rb0Var, user);
                    }
                } else if (cec.D(user) && cv1Var.g4 == 3) {
                    rb0Var.p = 0.8f;
                    rb0Var.f(22);
                    if (h82Var != null) {
                        h82Var.setAnimatedEmojiDrawable(null);
                        h82Var.n(null, null, rb0Var, user);
                    }
                } else if (cec.D(user)) {
                    rb0Var.p = 0.8f;
                    rb0Var.f(1);
                    if (h82Var != null) {
                        h82Var.setAnimatedEmojiDrawable(null);
                        h82Var.n(null, null, rb0Var, user);
                    }
                } else {
                    rb0Var.p = 1.0f;
                    if (h82Var != null) {
                        h82Var.setAnimatedEmojiDrawable(null);
                        h82Var.a.V(user, rb0Var, null, true, 3, false);
                    }
                }
            } else if (fd2.p0(chat)) {
                long c = cv1Var.c();
                int i2 = this.K;
                if (fd2.A(i2, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User X1 = cv1Var.getMessagesController().X1(Long.valueOf(c));
                        rb0Var.q(X1);
                        h82Var.setAnimatedEmojiDrawable(null);
                        h82Var.g(X1, rb0Var);
                    } else {
                        TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-c));
                        rb0Var.p(M0);
                        h82Var.setAnimatedEmojiDrawable(null);
                        h82Var.g(M0, rb0Var);
                    }
                } else {
                    h82Var.setAnimatedEmojiDrawable(null);
                    pp4.o(i2, chat, rb0Var, h82Var);
                }
                h82Var.setRoundRadius(gl.M(21.0f));
            } else if (chat != null) {
                rb0Var.p = 1.0f;
                rb0Var.p(chat);
                if (h82Var != null) {
                    h82Var.setAnimatedEmojiDrawable(null);
                    h82Var.g(chat, rb0Var);
                    if (chat.forum) {
                        if (ce7.s1(pdc.t0).O1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = gl.M(f);
                    } else {
                        M = gl.M(21.0f);
                    }
                    h82Var.setRoundRadius(M);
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
        tlVar.k(Integer.valueOf(pqb.v0(pqb.qi, this.e0)));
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
        if (i == ep7.T1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == ep7.l4) {
            ps1 ps1Var = this.h;
            if (ps1Var != null) {
                ps1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == ep7.i3) {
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
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - gl.O(0.33f), imageView.getScaleX() * gl.O(12.0f), pqb.Gm);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * gl.O(7.66f), pqb.Gm);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l82.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        hvb hvbVar = this.G;
        if (hvbVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            fm0 fm0Var = this.a;
            if (!z2) {
                fm0Var.a(true, z);
                hvbVar.b(i);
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

    public kla getSharedMediaPreloader() {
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
        hn hnVar = this.s;
        if (hnVar != null) {
            return hnVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public qoa getTitleTextView() {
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
        h82 h82Var = this.e;
        if (h82Var != null && h82Var.getVisibility() == 0) {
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
            charSequence = yv3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232818).mutate();
                this.t0 = mutate;
                int i4 = pqb.qi;
                kqb kqbVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                nrb.x(this, mutate, i4, kqbVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232819).mutate();
                this.u0 = mutate2;
                nrb.x(this, mutate2, pqb.ri, this.e0, mode);
                this.h.j(new in2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = sc6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof hw9) {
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
            if (!(this.h.getRightDrawable2() instanceof hw9) || ((hw9) this.h.getRightDrawable2()).f != i) {
                hw9 hw9Var = new hw9(i);
                if (i == 2) {
                    i2 = pqb.p7;
                } else {
                    i2 = pqb.B8;
                }
                hw9Var.b(pqb.v0(i2, this.e0));
                this.h.j(hw9Var);
                if (i == 2) {
                    i3 = 2131744992;
                } else {
                    i3 = 2131745582;
                }
                this.r0 = sc6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && fg3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof ul) && (((ul) this.h.getRightDrawable()).a instanceof vl)) {
                ((vl) ((ul) this.h.getRightDrawable()).a).o(this.h);
            }
            if (fg3.f(emojiStatus) != 0) {
                this.g0.j(fg3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232315).mutate();
                this.s0 = mutate3;
                nrb.x(this, mutate3, pqb.qi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(pqb.v0(pqb.qi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = sc6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.l(z6);
        }
    }

    public final void i(int i, int i2) {
        ps1 ps1Var = this.h;
        nrb.q(ps1Var);
        ps1 ps1Var2 = this.r;
        nrb.q(ps1Var2);
        ps1Var.setTextColor(i);
        ps1Var2.setTextColor(i2);
        ps1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ps1 ps1Var = this.h;
        ps1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = sc6.M0(2131747620, null);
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
        boolean B = cec.B(user);
        h82 h82Var = this.e;
        if (B) {
            rb0Var.f(12);
            rb0Var.p = 0.8f;
            if (h82Var != null) {
                h82Var.n(null, null, rb0Var, user);
            }
        } else if (cec.u(user)) {
            rb0Var.f(21);
            rb0Var.p = 0.8f;
            if (h82Var != null) {
                h82Var.n(null, null, rb0Var, user);
            }
        } else if (cec.D(user) && !z) {
            rb0Var.f(1);
            rb0Var.p = 0.8f;
            if (h82Var != null) {
                h82Var.n(null, null, rb0Var, user);
            }
        } else {
            rb0Var.p = 1.0f;
            if (h82Var != null) {
                h82Var.g(user, rb0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = sc6.M0(2131742856, null);
        } else if (i == 1) {
            str = sc6.M0(2131751766, null);
        } else if (i == 5) {
            str = sc6.M0(2131743457, null);
        } else if (i == 4) {
            str = sc6.M0(2131751764, null);
        } else {
            str = null;
        }
        kqb kqbVar = this.e0;
        hn hnVar = this.s;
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
                            nrb.W(ps1Var, i2, kqbVar);
                            ps1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (hnVar != null) {
                    hnVar.c(charSequence, !sc6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        hnVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            nrb.U(hnVar, i3, kqbVar);
                            hnVar.setTag(Integer.valueOf(this.b0));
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
                int i4 = pqb.B8;
                nrb.W(ps1Var, i4, kqbVar);
                ps1Var.setTag(Integer.valueOf(i4));
            }
        } else if (hnVar != null) {
            if (this.a0 == null) {
                this.a0 = hnVar.getText();
            }
            hnVar.c(str, !sc6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                hnVar.setTextColor(num4.intValue());
            } else {
                int i5 = pqb.B8;
                nrb.U(hnVar, i5, kqbVar);
                hnVar.setTag(Integer.valueOf(i5));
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
            TLRPC.ChatFull chatFull = cv1Var.r8;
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
                    TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == pdc.h(i).e()) && X1.status.expires > 10000)) {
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
        kqb kqbVar = this.e0;
        boolean[] zArr2 = this.S;
        hn hnVar = this.s;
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
            TLRPC.User h = cv1Var.h();
            TLRPC.Chat chat = cv1Var.e;
            if (cec.D(h) && cv1Var.g4 == 0 && cv1Var.getMessagesController().F1().c() >= 3 && (this.v0 || ce7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((cec.D(h) && !z2) || cec.B(h) || ((h != null && h.id == 489000) || ((i = cv1Var.g4) != 0 && i != 8))) && cv1Var.g4 != 3) {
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
                    ce7.e1().edit().putInt("savedmsgschatshint", ce7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = ce7.s1(i10).C1(cv1Var.a(), cv1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (C1 != null && C1.length() != 0 && (!fd2.T(chat) || chat.megagroup)) {
                if (cv1Var.j8() && ps1Var2.getTag() != null) {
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
                        this.R.addListener(new k82(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        ps1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = ce7.s1(i10).D1(cv1Var.a(), cv1Var.s4);
                if (D1 != null && D1.intValue() == 5) {
                    charSequence = yv3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = C1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (cv1Var.j8() && !cv1Var.x4) {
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
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(ps1Var2, property2, gl.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new k82(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    ps1Var2.setTranslationY(gl.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i11 = cv1Var.g4;
                if (i11 == 8) {
                    if (cv1Var.i4) {
                        charSequence = sc6.M0(2131752176, null);
                        z4 = false;
                    } else {
                        if (cv1Var.c() == 0) {
                            h1c h1cVar = cv1Var.getMessagesController().h4;
                            long j = -cv1Var.a();
                            if (h1cVar.e(j) && (l = h1cVar.l(j)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = sc6.H(',', "Chats", i7);
                            } else {
                                G = sc6.M0(2131752176, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = ce7.s1(i10).h4.f(chat.id, cv1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = sc6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = sc6.a0(null, null, 2131743659, pp4.j(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i11 == 3) {
                        wv9 F1 = cv1Var.getMessagesController().F1();
                        long e7 = cv1Var.e7();
                        ArrayList arrayList = F1.j;
                        int i12 = 0;
                        while (true) {
                            if (i12 < arrayList.size()) {
                                vv9 vv9Var = (vv9) arrayList.get(i12);
                                if (vv9Var.a == e7) {
                                    i5 = vv9Var.e;
                                    break;
                                }
                                i12++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = sc6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (cv1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = ce7.s1(i10).h4.f(chat.id, cv1Var.c());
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
                                G = sc6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = sc6.a0(null, null, 2131743659, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = cv1Var.r8;
                            int i13 = this.V;
                            if (fd2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i13 > 1) {
                                            G = me4.y(sc6.G(i2, "Members", new Object[0]), ", ", sc6.G(Math.min(i13, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = sc6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean B1 = gl.B1();
                                        int i14 = chatFull.participants_count;
                                        if (B1) {
                                            iArr[0] = i14;
                                            S = String.valueOf(i14);
                                        } else {
                                            S = sc6.S(iArr, i14);
                                        }
                                        if (chat.megagroup) {
                                            G = sc6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = sc6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = sc6.M0(2131748525, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = sc6.M0(2131748388, null).toLowerCase();
                                    } else if (fd2.t0(chat)) {
                                        G = sc6.M0(2131748384, null).toLowerCase();
                                    } else {
                                        G = sc6.M0(2131748387, null).toLowerCase();
                                    }
                                } else if (fd2.t0(chat)) {
                                    G = sc6.M0(2131752280, null).toLowerCase();
                                } else {
                                    G = sc6.M0(2131752291, null).toLowerCase();
                                }
                            } else if (fd2.k0(chat)) {
                                G = sc6.M0(2131742452, null);
                            } else if (fd2.l0(chat)) {
                                G = sc6.M0(2131742458, null);
                            } else {
                                int i15 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i15 = chatParticipants.participants.size();
                                }
                                if (i13 > 1 && i15 != 0) {
                                    G = me4.y(sc6.G(i15, "Members", new Object[0]), ", ", sc6.G(i13, "OnlineCount", new Object[0]));
                                } else {
                                    G = sc6.G(i15, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (h != null) {
                                TLRPC.User X1 = ce7.s1(i10).X1(Long.valueOf(h.id));
                                if (X1 != null) {
                                    h = X1;
                                }
                                if (!cec.B(h)) {
                                    long j2 = h.id;
                                    if (j2 != 489000) {
                                        if (j2 == pdc.h(i10).e()) {
                                            charSequence = z5 ? gl.E2(sc6.M0(2131745612, null), false) : sc6.M0(2131752146, null);
                                        } else {
                                            long j3 = h.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (ce7.K2(h)) {
                                                    charSequence = sc6.M0(2131743970, null);
                                                } else if (h.bot) {
                                                    int i16 = h.bot_active_users;
                                                    charSequence = i16 != 0 ? sc6.H(',', "BotUsers", i16) : cec.e(h);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = sc6.d0(i10, h, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = sc6.M0(2131745281, null);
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
                i8 = pqb.pa;
            } else {
                i8 = pqb.B8;
            }
            this.b0 = i8;
            if (this.a0 == null) {
                if (ps1Var != null) {
                    ps1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        nrb.W(ps1Var, this.b0, kqbVar);
                        ps1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        ps1Var.setTextColor(num.intValue());
                    }
                } else {
                    hnVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        nrb.U(hnVar, this.b0, kqbVar);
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
            ep7.f(i).b(this, ep7.T1);
            ep7.e().b(this, ep7.l4);
            if (cv1Var.g4 == 3) {
                ep7.f(i).b(this, ep7.i3);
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
        cv1 cv1Var = this.H;
        if (cv1Var != null) {
            int i = this.K;
            ep7.f(i).n(this, ep7.T1);
            ep7.e().n(this, ep7.l4);
            if (cv1Var.g4 == 3) {
                ep7.f(i).n(this, ep7.i3);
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
        ps1 ps1Var = this.r;
        if (ps1Var != null) {
            sb.append(ps1Var.getText());
        } else {
            hn hnVar = this.s;
            if (hnVar != null) {
                sb.append(hnVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, sc6.M0(2131747505, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        h82 h82Var = this.e;
        int measuredHeight = ((currentActionBarHeight - h82Var.getMeasuredHeight()) - 2) / 2;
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
        h82Var.layout(i7, i8, h82Var.getMeasuredWidth() + i7, h82Var.getMeasuredHeight() + i8);
        int i9 = this.M;
        int visibility = h82Var.getVisibility();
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
        qoa qoaVar = (qoa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ps1 ps1Var = this.h;
        if (visibility2 != 8) {
            ps1Var.layout(M2, (gl.M(1.66f) + i6) - ps1Var.getPaddingTop(), ps1Var.getMeasuredWidth() + M2, ps1Var.getPaddingBottom() + ((gl.M(1.66f) + (ps1Var.getTextHeight() + i6)) - ps1Var.getPaddingTop()));
            if (qoaVar != null) {
                qoaVar.layout(M2, gl.M(1.66f) + i6, qoaVar.getMeasuredWidth() + M2, gl.M(1.66f) + qoaVar.getTextHeight() + i6);
            }
        } else {
            ps1Var.layout(M2, (gl.M(11.0f) + i6) - ps1Var.getPaddingTop(), ps1Var.getMeasuredWidth() + M2, ps1Var.getPaddingBottom() + ((gl.M(11.0f) + (ps1Var.getTextHeight() + i6)) - ps1Var.getPaddingTop()));
            if (qoaVar != null) {
                qoaVar.layout(M2, gl.M(10.0f) + i6, qoaVar.getMeasuredWidth() + M2, gl.M(10.0f) + qoaVar.getTextHeight() + i6);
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
        ps1 ps1Var2 = this.r;
        if (ps1Var2 != null) {
            ps1Var2.layout(M2, M, ps1Var2.getMeasuredWidth() + M2, ps1Var2.getTextHeight() + M);
        } else {
            hn hnVar = this.s;
            if (hnVar != null) {
                hnVar.layout(M2, M, hnVar.getMeasuredWidth() + M2, hnVar.getTextHeight() + M);
            }
        }
        qoa qoaVar2 = (qoa) this.w.get();
        if (qoaVar2 != null) {
            qoaVar2.layout(M2, M, qoaVar2.getMeasuredWidth() + M2, qoaVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        h82 h82Var = this.e;
        int i4 = 0;
        if (h82Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - gl.M(i3 + 16);
        float f3 = this.d;
        h82Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), Integer.MIN_VALUE);
        ps1 ps1Var = this.h;
        ps1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        hn hnVar = this.s;
        ps1 ps1Var2 = this.r;
        if (ps1Var2 != null) {
            ps1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), Integer.MIN_VALUE));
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
            View view = (qoa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            qoa qoaVar = new qoa(getContext());
            atomicReference.set(qoaVar);
            int i6 = pqb.A8;
            kqb kqbVar = this.e0;
            nrb.W(qoaVar, i6, kqbVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            qoaVar.setTextSizePx(gl.M(f));
            qoaVar.setGravity(3);
            qoaVar.setTypeface(gl.o());
            qoaVar.setLeftDrawableTopPadding(-gl.M(1.3f));
            qoaVar.i(ps1Var.getRightDrawable());
            qoaVar.j(ps1Var.getRightDrawable2());
            qoaVar.setRightDrawableOutside(ps1Var.getRightDrawableOutside());
            qoaVar.setLeftDrawable(ps1Var.getLeftDrawable());
            qoaVar.l(ps1Var.getText(), false);
            ViewPropertyAnimator duration = qoaVar.animate().alpha(0.0f).setDuration(350L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new d82(this, (byte) 0)).start();
            addView(qoaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (qoa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            qoa qoaVar2 = new qoa(getContext());
            atomicReference2.set(qoaVar2);
            int i7 = pqb.B8;
            nrb.W(qoaVar2, i7, kqbVar);
            qoaVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            qoaVar2.setTextSizePx(gl.M(f2));
            qoaVar2.setGravity(3);
            if (ps1Var2 != null) {
                qoaVar2.l(ps1Var2.getText(), false);
            } else if (hnVar != null) {
                qoaVar2.l(hnVar.getText(), false);
            }
            qoaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).withEndAction(new d82(this, (byte) 1)).start();
            addView(qoaVar2);
            setClipChildren(false);
        }
        qoa qoaVar3 = (qoa) atomicReference.get();
        if (qoaVar3 != null) {
            int i8 = this.Q;
            if (h82Var.getVisibility() == 0) {
                i4 = 54;
            }
            qoaVar3.measure(km8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), Integer.MIN_VALUE));
        }
        this.P = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        w41 w41Var = this.i0;
        d82 d82Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            w41Var.c(true);
            gl.r(d82Var);
            gl.e3(d82Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            w41Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            gl.r(d82Var);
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
        h82 h82Var = this.e;
        if (h82Var != null) {
            h82Var.g(chat, rb0Var);
            if (fd2.c0(chat)) {
                if (chat != null && ce7.s1(pdc.t0).O1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            h82Var.setRoundRadius(gl.M(f));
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
    public final void t(int i, float f, float f2, c94 c94Var) {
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

    @Override
    public final void updateColors() {
        int i;
        r4b r4bVar = this.O;
        kqb kqbVar = this.e0;
        if (r4bVar != null) {
            r4bVar.b(pqb.v0(pqb.pa, kqbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = pqb.v0(pqb.qi, kqbVar);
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
            tlVar.k(Integer.valueOf(pqb.v0(pqb.qi, kqbVar)));
        }
        tl tlVar2 = this.g0;
        if (tlVar2 != null) {
            tlVar2.k(Integer.valueOf(pqb.v0(pqb.qi, kqbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = pqb.v0(pqb.qi, kqbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = pqb.v0(pqb.ri, kqbVar);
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
                if (ps1Var.getRightDrawable2() instanceof hw9) {
                    hw9 hw9Var = (hw9) ps1Var.getRightDrawable2();
                    if (hw9Var.f == 2) {
                        i = pqb.p7;
                    } else {
                        i = pqb.B8;
                    }
                    hw9Var.b(pqb.v0(i, kqbVar));
                }
            } catch (Exception e) {
                yc4.g(e, true);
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
    public final void v0(float f, int i) {
    }
}
