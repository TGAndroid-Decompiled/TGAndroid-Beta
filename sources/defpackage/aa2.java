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
public class aa2 extends FrameLayout implements nb4, kv7, oxb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final r2c G;
    public final gw1 H;
    public final wbb[] I;
    public final ad0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public wbb O;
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
    public final fsa d0;
    public final w92 e;
    public final rxb e0;
    public final boolean f;
    public boolean f0;
    public final om g0;
    public final ut1 h;
    public final om h0;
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

    public aa2(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.rxb r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa2.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, rxb):void");
    }

    private void setTypingAnimation(boolean z) {
        gw1 gw1Var = this.H;
        ut1 ut1Var = this.r;
        if (ut1Var != null) {
            int i = 0;
            wbb[] wbbVarArr = this.I;
            if (z) {
                try {
                    int intValue = ij7.s1(this.K).D1(gw1Var.a(), gw1Var.s4).intValue();
                    wbb wbbVar = wbbVarArr[intValue];
                    if (wbbVar != null) {
                        rxb rxbVar = this.e0;
                        if (intValue == 5) {
                            ut1Var.g(wbbVar, "**oo**");
                            wbbVarArr[intValue].b(vxb.u0(vxb.ja, rxbVar));
                            ut1Var.setLeftDrawable((Drawable) null);
                        } else {
                            ut1Var.g(null, null);
                            wbbVarArr[intValue].b(vxb.u0(vxb.ja, rxbVar));
                            ut1Var.setLeftDrawable(wbbVarArr[intValue]);
                        }
                        this.O = wbbVarArr[intValue];
                        while (i < wbbVarArr.length) {
                            wbb wbbVar2 = wbbVarArr[i];
                            if (wbbVar2 != null) {
                                if (i == intValue) {
                                    wbbVar2.d();
                                } else {
                                    wbbVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            }
            this.O = null;
            ut1Var.setLeftDrawable((Drawable) null);
            ut1Var.g(null, null);
            while (i < wbbVarArr.length) {
                wbb wbbVar3 = wbbVarArr[i];
                if (wbbVar3 != null) {
                    wbbVar3.e();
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
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            TLRPC.User h = gw1Var.h();
            TLRPC.Chat chat = gw1Var.e;
            if (gw1Var.g4 == 3) {
                long d7 = gw1Var.d7();
                if (d7 >= 0) {
                    user = gw1Var.getMessagesController().X1(Long.valueOf(d7));
                    chat = null;
                } else {
                    chat = gw1Var.getMessagesController().M0(Long.valueOf(-d7));
                    user = null;
                }
            } else {
                user = h;
            }
            ad0 ad0Var = this.J;
            w92 w92Var = this.e;
            if (user != null) {
                ad0Var.q(user);
                if (klc.B(user)) {
                    ad0Var.p = 0.8f;
                    ad0Var.f(12);
                    if (w92Var != null) {
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.n(null, null, ad0Var, user);
                    }
                } else if (klc.u(user)) {
                    ad0Var.p = 0.8f;
                    ad0Var.f(21);
                    if (w92Var != null) {
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.n(null, null, ad0Var, user);
                    }
                } else if (klc.D(user) && gw1Var.g4 == 3) {
                    ad0Var.p = 0.8f;
                    ad0Var.f(22);
                    if (w92Var != null) {
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.n(null, null, ad0Var, user);
                    }
                } else if (klc.D(user)) {
                    ad0Var.p = 0.8f;
                    ad0Var.f(1);
                    if (w92Var != null) {
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.n(null, null, ad0Var, user);
                    }
                } else {
                    ad0Var.p = 1.0f;
                    if (w92Var != null) {
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.a.V(user, ad0Var, null, true, 3, false);
                    }
                }
            } else if (bf2.p0(chat)) {
                long c = gw1Var.c();
                int i2 = this.K;
                if (bf2.A(i2, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User X1 = gw1Var.getMessagesController().X1(Long.valueOf(c));
                        ad0Var.q(X1);
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.g(X1, ad0Var);
                    } else {
                        TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-c));
                        ad0Var.p(M0);
                        w92Var.setAnimatedEmojiDrawable(null);
                        w92Var.g(M0, ad0Var);
                    }
                } else {
                    w92Var.setAnimatedEmojiDrawable(null);
                    ms4.n(i2, chat, ad0Var, w92Var);
                }
                w92Var.setRoundRadius(bm.M(21.0f));
            } else if (chat != null) {
                ad0Var.p = 1.0f;
                ad0Var.p(chat);
                if (w92Var != null) {
                    w92Var.setAnimatedEmojiDrawable(null);
                    w92Var.g(chat, ad0Var);
                    if (chat.forum) {
                        if (ij7.s1(wkc.t0).O1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = bm.M(f);
                    } else {
                        M = bm.M(21.0f);
                    }
                    w92Var.setRoundRadius(M);
                }
            }
        }
    }

    public final om c(long j) {
        if (j == 0) {
            return null;
        }
        om omVar = this.h0;
        omVar.j(j, false);
        omVar.k(Integer.valueOf(vxb.u0(vxb.ii, this.e0)));
        int M = bm.M(1.0f);
        omVar.J = 0;
        omVar.K = M;
        return omVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == ov7.n4) {
            ut1 ut1Var = this.h;
            if (ut1Var != null) {
                ut1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == ov7.j3) {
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
                RectF rectF = bm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-bm.M(3.0f), -bm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - bm.O(0.33f), imageView.getScaleX() * bm.O(12.0f), vxb.ym);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * bm.O(7.66f), vxb.ym);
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
        r2c r2cVar = this.G;
        if (r2cVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            on0 on0Var = this.a;
            if (!z2) {
                on0Var.a(true, z);
                r2cVar.b(i);
                return;
            }
            on0Var.a(false, z);
        }
    }

    public mf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public fsa getSharedMediaPreloader() {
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
        jo joVar = this.s;
        if (joVar != null) {
            return joVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public sva getTitleTextView() {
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
            M = bm.M(70.0f);
        } else {
            M = bm.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = oy3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232826).mutate();
                this.t0 = mutate;
                int i4 = vxb.ii;
                rxb rxbVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                xyb.x(this, mutate, i4, rxbVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232827).mutate();
                this.u0 = mutate2;
                xyb.x(this, mutate2, vxb.ji, this.e0, mode);
                this.h.j(new lp2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = fi6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof s2a) {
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
            if (!(this.h.getRightDrawable2() instanceof s2a) || ((s2a) this.h.getRightDrawable2()).f != i) {
                s2a s2aVar = new s2a(i);
                if (i == 2) {
                    i2 = vxb.j7;
                } else {
                    i2 = vxb.v8;
                }
                s2aVar.b(vxb.u0(i2, this.e0));
                this.h.j(s2aVar);
                if (i == 2) {
                    i3 = 2131744906;
                } else {
                    i3 = 2131745502;
                }
                this.r0 = fi6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && ri3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof pm) && (((pm) this.h.getRightDrawable()).a instanceof qm)) {
                ((qm) ((pm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (ri3.f(emojiStatus) != 0) {
                this.g0.j(ri3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232317).mutate();
                this.s0 = mutate3;
                xyb.x(this, mutate3, vxb.ii, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(vxb.u0(vxb.ii, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = fi6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        ut1 ut1Var = this.h;
        xyb.q(ut1Var);
        ut1 ut1Var2 = this.r;
        xyb.q(ut1Var2);
        ut1Var.setTextColor(i);
        ut1Var2.setTextColor(i2);
        ut1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ut1 ut1Var = this.h;
        ut1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = fi6.M0(2131747543, null);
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
        ad0 ad0Var = this.J;
        ad0Var.q(user);
        boolean B = klc.B(user);
        w92 w92Var = this.e;
        if (B) {
            ad0Var.f(12);
            ad0Var.p = 0.8f;
            if (w92Var != null) {
                w92Var.n(null, null, ad0Var, user);
            }
        } else if (klc.u(user)) {
            ad0Var.f(21);
            ad0Var.p = 0.8f;
            if (w92Var != null) {
                w92Var.n(null, null, ad0Var, user);
            }
        } else if (klc.D(user) && !z) {
            ad0Var.f(1);
            ad0Var.p = 0.8f;
            if (w92Var != null) {
                w92Var.n(null, null, ad0Var, user);
            }
        } else {
            ad0Var.p = 1.0f;
            if (w92Var != null) {
                w92Var.g(user, ad0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = fi6.M0(2131742766, null);
        } else if (i == 1) {
            str = fi6.M0(2131751768, null);
        } else if (i == 5) {
            str = fi6.M0(2131743368, null);
        } else if (i == 4) {
            str = fi6.M0(2131751766, null);
        } else {
            str = null;
        }
        rxb rxbVar = this.e0;
        jo joVar = this.s;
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
                            xyb.W(ut1Var, i2, rxbVar);
                            ut1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (joVar != null) {
                    joVar.c(charSequence, !fi6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        joVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            xyb.U(joVar, i3, rxbVar);
                            joVar.setTag(Integer.valueOf(this.b0));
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
                int i4 = vxb.v8;
                xyb.W(ut1Var, i4, rxbVar);
                ut1Var.setTag(Integer.valueOf(i4));
            }
        } else if (joVar != null) {
            if (this.a0 == null) {
                this.a0 = joVar.getText();
            }
            joVar.c(str, !fi6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                joVar.setTextColor(num4.intValue());
            } else {
                int i5 = vxb.v8;
                xyb.U(joVar, i5, rxbVar);
                joVar.setTag(Integer.valueOf(i5));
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
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = gw1Var.s8;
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
                    TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == wkc.h(i).e()) && X1.status.expires > 10000)) {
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
        rxb rxbVar = this.e0;
        boolean[] zArr2 = this.S;
        jo joVar = this.s;
        ut1 ut1Var = this.r;
        ut1 ut1Var2 = this.h;
        int i10 = this.K;
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            if (gw1Var.g4 == 6) {
                String str = gw1Var.e4.link;
                a61[] a61VarArr = a61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User h = gw1Var.h();
            TLRPC.Chat chat = gw1Var.e;
            if (klc.D(h) && gw1Var.g4 == 0 && gw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || ij7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((klc.D(h) && !z2) || klc.B(h) || ((h != null && h.id == 489000) || ((i = gw1Var.g4) != 0 && i != 8))) && gw1Var.g4 != 3) {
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
                    ij7.e1().edit().putInt("savedmsgschatshint", ij7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = ij7.s1(i10).C1(gw1Var.a(), gw1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (C1 != null && C1.length() != 0 && (!bf2.T(chat) || chat.megagroup)) {
                if (gw1Var.g8() && ut1Var2.getTag() != null) {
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
                Integer D1 = ij7.s1(i10).D1(gw1Var.a(), gw1Var.s4);
                if (D1 != null && D1.intValue() == 5) {
                    charSequence = oy3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = C1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (gw1Var.g8() && !gw1Var.x4) {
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
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(ut1Var2, property2, bm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new z92(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    ut1Var2.setTranslationY(bm.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i11 = gw1Var.g4;
                if (i11 == 8) {
                    if (gw1Var.i4) {
                        charSequence = fi6.M0(2131752178, null);
                        z4 = false;
                    } else {
                        if (gw1Var.c() == 0) {
                            s8c s8cVar = gw1Var.getMessagesController().j4;
                            long j = -gw1Var.a();
                            if (s8cVar.e(j) && (l = s8cVar.l(j)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = fi6.H(',', "Chats", i7);
                            } else {
                                G = fi6.M0(2131752178, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = ij7.s1(i10).j4.f(chat.id, gw1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = fi6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = fi6.a0(null, null, 2131743570, ms4.i(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i11 == 3) {
                        h2a F1 = gw1Var.getMessagesController().F1();
                        long d7 = gw1Var.d7();
                        ArrayList arrayList = F1.j;
                        int i12 = 0;
                        while (true) {
                            if (i12 < arrayList.size()) {
                                g2a g2aVar = (g2a) arrayList.get(i12);
                                if (g2aVar.a == d7) {
                                    i5 = g2aVar.e;
                                    break;
                                }
                                i12++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = fi6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (gw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = ij7.s1(i10).j4.f(chat.id, gw1Var.c());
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
                                G = fi6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = fi6.a0(null, null, 2131743570, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = gw1Var.s8;
                            int i13 = this.V;
                            if (bf2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i13 > 1) {
                                            G = go4.x(fi6.G(i2, "Members", new Object[0]), ", ", fi6.G(Math.min(i13, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = fi6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean D12 = bm.D1();
                                        int i14 = chatFull.participants_count;
                                        if (D12) {
                                            iArr[0] = i14;
                                            S = String.valueOf(i14);
                                        } else {
                                            S = fi6.S(iArr, i14);
                                        }
                                        if (chat.megagroup) {
                                            G = fi6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = fi6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = fi6.M0(2131748497, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = fi6.M0(2131748360, null).toLowerCase();
                                    } else if (bf2.t0(chat)) {
                                        G = fi6.M0(2131748356, null).toLowerCase();
                                    } else {
                                        G = fi6.M0(2131748359, null).toLowerCase();
                                    }
                                } else if (bf2.t0(chat)) {
                                    G = fi6.M0(2131752282, null).toLowerCase();
                                } else {
                                    G = fi6.M0(2131752293, null).toLowerCase();
                                }
                            } else if (bf2.k0(chat)) {
                                G = fi6.M0(2131742286, null);
                            } else if (bf2.l0(chat)) {
                                G = fi6.M0(2131742292, null);
                            } else {
                                int i15 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i15 = chatParticipants.participants.size();
                                }
                                if (i13 > 1 && i15 != 0) {
                                    G = go4.x(fi6.G(i15, "Members", new Object[0]), ", ", fi6.G(i13, "OnlineCount", new Object[0]));
                                } else {
                                    G = fi6.G(i15, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (h != null) {
                                TLRPC.User X1 = ij7.s1(i10).X1(Long.valueOf(h.id));
                                if (X1 != null) {
                                    h = X1;
                                }
                                if (!klc.B(h)) {
                                    long j2 = h.id;
                                    if (j2 != 489000) {
                                        if (j2 == wkc.h(i10).e()) {
                                            charSequence = z5 ? bm.G2(fi6.M0(2131745532, null), false) : fi6.M0(2131752148, null);
                                        } else {
                                            long j3 = h.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (ij7.K2(h)) {
                                                    charSequence = fi6.M0(2131743881, null);
                                                } else if (h.bot) {
                                                    int i16 = h.bot_active_users;
                                                    charSequence = i16 != 0 ? fi6.H(',', "BotUsers", i16) : klc.e(h);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = fi6.d0(i10, h, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = fi6.M0(2131745195, null);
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
                i8 = vxb.ja;
            } else {
                i8 = vxb.v8;
            }
            this.b0 = i8;
            if (this.a0 == null) {
                if (ut1Var != null) {
                    ut1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        xyb.W(ut1Var, this.b0, rxbVar);
                        ut1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        ut1Var.setTextColor(num.intValue());
                    }
                } else {
                    joVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        xyb.U(joVar, this.b0, rxbVar);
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
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            int i = this.K;
            ov7.f(i).b(this, ov7.V1);
            ov7.e().b(this, ov7.n4);
            if (gw1Var.g4 == 3) {
                ov7.f(i).b(this, ov7.j3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        om omVar = this.g0;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = this.h0;
        if (omVar2 != null) {
            omVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            int i = this.K;
            ov7.f(i).n(this, ov7.V1);
            ov7.e().n(this, ov7.n4);
            if (gw1Var.g4 == 3) {
                ov7.f(i).n(this, ov7.j3);
            }
        }
        om omVar = this.g0;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = this.h0;
        if (omVar2 != null) {
            omVar2.b();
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
            jo joVar = this.s;
            if (joVar != null) {
                sb.append(joVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fi6.M0(2131747428, null)));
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
            i5 = bm.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.m0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = bm.M(f) + i6;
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
        int M2 = i9 + bm.M(f2) + this.N;
        sva svaVar = (sva) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ut1 ut1Var = this.h;
        if (visibility2 != 8) {
            ut1Var.layout(M2, (bm.M(1.66f) + i6) - ut1Var.getPaddingTop(), ut1Var.getMeasuredWidth() + M2, ut1Var.getPaddingBottom() + ((bm.M(1.66f) + (ut1Var.getTextHeight() + i6)) - ut1Var.getPaddingTop()));
            if (svaVar != null) {
                svaVar.layout(M2, bm.M(1.66f) + i6, svaVar.getMeasuredWidth() + M2, bm.M(1.66f) + svaVar.getTextHeight() + i6);
            }
        } else {
            ut1Var.layout(M2, (bm.M(11.0f) + i6) - ut1Var.getPaddingTop(), ut1Var.getMeasuredWidth() + M2, ut1Var.getPaddingBottom() + ((bm.M(11.0f) + (ut1Var.getTextHeight() + i6)) - ut1Var.getPaddingTop()));
            if (svaVar != null) {
                svaVar.layout(M2, bm.M(10.0f) + i6, svaVar.getMeasuredWidth() + M2, bm.M(10.0f) + svaVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(bm.M(29.0f) + this.M, bm.M(27.33f) + i6, imageView.getMeasuredWidth() + bm.M(29.0f) + this.M, imageView.getMeasuredHeight() + bm.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(bm.M(19.333f) + this.M, i6 - bm.M(8.0f), imageView2.getMeasuredWidth() + bm.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (i6 - bm.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(bm.M(28.0f) + this.M, bm.M(24.0f) + i6, imageView3.getMeasuredWidth() + bm.M(28.0f) + this.M, imageView3.getMeasuredHeight() + bm.M(24.0f) + i6);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(bm.M(28.0f) + this.M, bm.M(24.0f) + i6, imageView4.getMeasuredWidth() + bm.M(28.0f) + this.M, imageView4.getMeasuredHeight() + bm.M(24.0f) + i6);
        }
        ut1 ut1Var2 = this.r;
        if (ut1Var2 != null) {
            ut1Var2.layout(M2, M, ut1Var2.getMeasuredWidth() + M2, ut1Var2.getTextHeight() + M);
        } else {
            jo joVar = this.s;
            if (joVar != null) {
                joVar.layout(M2, M, joVar.getMeasuredWidth() + M2, joVar.getTextHeight() + M);
            }
        }
        sva svaVar2 = (sva) this.w.get();
        if (svaVar2 != null) {
            svaVar2.layout(M2, M, svaVar2.getMeasuredWidth() + M2, svaVar2.getTextHeight() + M);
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
        int M = size - bm.M(i3 + 16);
        float f3 = this.d;
        w92Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), Integer.MIN_VALUE);
        ut1 ut1Var = this.h;
        ut1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        jo joVar = this.s;
        ut1 ut1Var2 = this.r;
        if (ut1Var2 != null) {
            ut1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), Integer.MIN_VALUE));
        } else if (joVar != null) {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.P;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.Q = i5;
            View view = (sva) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            sva svaVar = new sva(getContext());
            atomicReference.set(svaVar);
            int i6 = vxb.u8;
            rxb rxbVar = this.e0;
            xyb.W(svaVar, i6, rxbVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            svaVar.setTextSizePx(bm.M(f));
            svaVar.setGravity(3);
            svaVar.setTypeface(bm.o());
            svaVar.setLeftDrawableTopPadding(-bm.M(1.3f));
            svaVar.i(ut1Var.getRightDrawable());
            svaVar.j(ut1Var.getRightDrawable2());
            svaVar.setRightDrawableOutside(ut1Var.getRightDrawableOutside());
            svaVar.setLeftDrawable(ut1Var.getLeftDrawable());
            svaVar.l(ut1Var.getText(), false);
            ViewPropertyAnimator duration = svaVar.animate().alpha(0.0f).setDuration(350L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).withEndAction(new s92(this, (byte) 0)).start();
            addView(svaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (sva) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            sva svaVar2 = new sva(getContext());
            atomicReference2.set(svaVar2);
            int i7 = vxb.v8;
            xyb.W(svaVar2, i7, rxbVar);
            svaVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            svaVar2.setTextSizePx(bm.M(f2));
            svaVar2.setGravity(3);
            if (ut1Var2 != null) {
                svaVar2.l(ut1Var2.getText(), false);
            } else if (joVar != null) {
                svaVar2.l(joVar.getText(), false);
            }
            svaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).withEndAction(new s92(this, (byte) 1)).start();
            addView(svaVar2);
            setClipChildren(false);
        }
        sva svaVar3 = (sva) atomicReference.get();
        if (svaVar3 != null) {
            int i8 = this.Q;
            if (w92Var.getVisibility() == 0) {
                i4 = 54;
            }
            svaVar3.measure(zs8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), Integer.MIN_VALUE));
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
            bm.r(s92Var);
            bm.g3(s92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            e61Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            bm.r(s92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        ad0 ad0Var = this.J;
        ad0Var.p(chat);
        w92 w92Var = this.e;
        if (w92Var != null) {
            w92Var.g(chat, ad0Var);
            if (bf2.c0(chat)) {
                if (chat != null && ij7.s1(wkc.t0).O1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            w92Var.setRoundRadius(bm.M(f));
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
        wbb wbbVar = this.O;
        rxb rxbVar = this.e0;
        if (wbbVar != null) {
            wbbVar.b(vxb.u0(vxb.ja, rxbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int u0 = vxb.u0(vxb.ii, rxbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || u0 != this.y0) {
                this.y0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        om omVar = this.h0;
        if (omVar != null) {
            omVar.k(Integer.valueOf(vxb.u0(vxb.ii, rxbVar)));
        }
        om omVar2 = this.g0;
        if (omVar2 != null) {
            omVar2.k(Integer.valueOf(vxb.u0(vxb.ii, rxbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int u02 = vxb.u0(vxb.ii, rxbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || u02 != this.y0) {
                this.y0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int u03 = vxb.u0(vxb.ji, rxbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || u03 != this.z0) {
                this.z0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        ut1 ut1Var = this.h;
        if (ut1Var != null) {
            try {
                if (ut1Var.getRightDrawable2() instanceof s2a) {
                    s2a s2aVar = (s2a) ut1Var.getRightDrawable2();
                    if (s2aVar.f == 2) {
                        i = vxb.j7;
                    } else {
                        i = vxb.v8;
                    }
                    s2aVar.b(vxb.u0(i, rxbVar));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        invalidate();
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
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
    public final void addColorKeys(HashSet hashSet) {
    }

    public void f() {
    }

    @Override
    public final void F(float f, int i) {
    }
}
