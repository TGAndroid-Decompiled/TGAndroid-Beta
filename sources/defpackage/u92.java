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
public class u92 extends FrameLayout implements ta4, as7, ptb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final oyb G;
    public final cw1 H;
    public final w7b[] I;
    public final pc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public w7b O;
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
    public final moa d0;
    public final q92 e;
    public final stb e0;
    public final boolean f;
    public boolean f0;
    public final cm g0;
    public final pt1 h;
    public final cm h0;
    public final u51 i0;
    public final m92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final pt1 r;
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

    public u92(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.stb r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u92.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, stb):void");
    }

    private void setTypingAnimation(boolean z) {
        cw1 cw1Var = this.H;
        pt1 pt1Var = this.r;
        if (pt1Var != null) {
            int i = 0;
            w7b[] w7bVarArr = this.I;
            if (z) {
                try {
                    int intValue = ah7.s1(this.K).D1(cw1Var.a(), cw1Var.s4).intValue();
                    w7b w7bVar = w7bVarArr[intValue];
                    if (w7bVar != null) {
                        stb stbVar = this.e0;
                        if (intValue == 5) {
                            pt1Var.g(w7bVar, "**oo**");
                            w7bVarArr[intValue].b(wtb.v0(wtb.pa, stbVar));
                            pt1Var.setLeftDrawable((Drawable) null);
                        } else {
                            pt1Var.g(null, null);
                            w7bVarArr[intValue].b(wtb.v0(wtb.pa, stbVar));
                            pt1Var.setLeftDrawable(w7bVarArr[intValue]);
                        }
                        this.O = w7bVarArr[intValue];
                        while (i < w7bVarArr.length) {
                            w7b w7bVar2 = w7bVarArr[i];
                            if (w7bVar2 != null) {
                                if (i == intValue) {
                                    w7bVar2.d();
                                } else {
                                    w7bVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            }
            this.O = null;
            pt1Var.setLeftDrawable((Drawable) null);
            pt1Var.g(null, null);
            while (i < w7bVarArr.length) {
                w7b w7bVar3 = w7bVarArr[i];
                if (w7bVar3 != null) {
                    w7bVar3.e();
                }
                i++;
            }
        }
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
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
        cw1 cw1Var = this.H;
        if (cw1Var != null) {
            TLRPC.User i2 = cw1Var.i();
            TLRPC.Chat chat = cw1Var.e;
            if (cw1Var.g4 == 3) {
                long e7 = cw1Var.e7();
                if (e7 >= 0) {
                    user = cw1Var.getMessagesController().X1(Long.valueOf(e7));
                    chat = null;
                } else {
                    chat = cw1Var.getMessagesController().M0(Long.valueOf(-e7));
                    user = null;
                }
            } else {
                user = i2;
            }
            pc0 pc0Var = this.J;
            q92 q92Var = this.e;
            if (user != null) {
                pc0Var.q(user);
                if (mhc.B(user)) {
                    pc0Var.p = 0.8f;
                    pc0Var.f(12);
                    if (q92Var != null) {
                        q92Var.setAnimatedEmojiDrawable(null);
                        q92Var.n(null, null, pc0Var, user);
                    }
                } else if (mhc.u(user)) {
                    pc0Var.p = 0.8f;
                    pc0Var.f(21);
                    if (q92Var != null) {
                        q92Var.setAnimatedEmojiDrawable(null);
                        q92Var.n(null, null, pc0Var, user);
                    }
                } else if (mhc.D(user) && cw1Var.g4 == 3) {
                    pc0Var.p = 0.8f;
                    pc0Var.f(22);
                    if (q92Var != null) {
                        q92Var.setAnimatedEmojiDrawable(null);
                        q92Var.n(null, null, pc0Var, user);
                    }
                } else if (mhc.D(user)) {
                    pc0Var.p = 0.8f;
                    pc0Var.f(1);
                    if (q92Var != null) {
                        q92Var.setAnimatedEmojiDrawable(null);
                        q92Var.n(null, null, pc0Var, user);
                    }
                } else {
                    pc0Var.p = 1.0f;
                    if (q92Var != null) {
                        q92Var.setAnimatedEmojiDrawable(null);
                        q92Var.a.V(user, pc0Var, null, true, 3, false);
                    }
                }
            } else if (oe2.p0(chat)) {
                long c = cw1Var.c();
                int i3 = this.K;
                if (oe2.A(i3, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User X1 = cw1Var.getMessagesController().X1(Long.valueOf(c));
                        pc0Var.q(X1);
                        q92Var.setAnimatedEmojiDrawable(null);
                        q92Var.g(X1, pc0Var);
                    } else {
                        TLRPC.Chat M0 = cw1Var.getMessagesController().M0(Long.valueOf(-c));
                        pc0Var.p(M0);
                        q92Var.setAnimatedEmojiDrawable(null);
                        q92Var.g(M0, pc0Var);
                    }
                } else {
                    q92Var.setAnimatedEmojiDrawable(null);
                    lr4.o(i3, chat, pc0Var, q92Var);
                }
                q92Var.setRoundRadius(pl.M(21.0f));
            } else if (chat != null) {
                pc0Var.p = 1.0f;
                pc0Var.p(chat);
                if (q92Var != null) {
                    q92Var.setAnimatedEmojiDrawable(null);
                    q92Var.g(chat, pc0Var);
                    if (chat.forum) {
                        if (ah7.s1(ygc.t0).O1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = pl.M(f);
                    } else {
                        M = pl.M(21.0f);
                    }
                    q92Var.setRoundRadius(M);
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
        cmVar.k(Integer.valueOf(wtb.v0(wtb.qi, this.e0)));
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
        if (i == es7.T1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == es7.l4) {
            pt1 pt1Var = this.h;
            if (pt1Var != null) {
                pt1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == es7.h3) {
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
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - pl.O(0.33f), imageView.getScaleX() * pl.O(12.0f), wtb.Gm);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * pl.O(7.66f), wtb.Gm);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u92.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        oyb oybVar = this.G;
        if (oybVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            dn0 dn0Var = this.a;
            if (!z2) {
                dn0Var.a(true, z);
                oybVar.b(i);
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

    public moa getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        pt1 pt1Var = this.r;
        if (pt1Var != null) {
            return pt1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        pt1 pt1Var = this.r;
        if (pt1Var != null) {
            return pt1Var;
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

    public ura getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        pt1 pt1Var = this.h;
        if (pt1Var != null) {
            f = Math.max(0.0f, pt1Var.getExactWidthIncludeDrawables());
        }
        pt1 pt1Var2 = this.r;
        if (pt1Var2 != null) {
            f = Math.max(f, pt1Var2.getExactWidthIncludeDrawables());
        }
        q92 q92Var = this.e;
        if (q92Var != null && q92Var.getVisibility() == 0) {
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
            charSequence = tx3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232819).mutate();
                this.t0 = mutate;
                int i4 = wtb.qi;
                stb stbVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                uub.x(this, mutate, i4, stbVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232820).mutate();
                this.u0 = mutate2;
                uub.x(this, mutate2, wtb.ri, this.e0, mode);
                this.h.j(new qo2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = qf6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof iz9) {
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
            if (!(this.h.getRightDrawable2() instanceof iz9) || ((iz9) this.h.getRightDrawable2()).f != i) {
                iz9 iz9Var = new iz9(i);
                if (i == 2) {
                    i2 = wtb.p7;
                } else {
                    i2 = wtb.B8;
                }
                iz9Var.b(wtb.v0(i2, this.e0));
                this.h.j(iz9Var);
                if (i == 2) {
                    i3 = 2131744985;
                } else {
                    i3 = 2131745575;
                }
                this.r0 = qf6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && vh3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof dm) && (((dm) this.h.getRightDrawable()).a instanceof em)) {
                ((em) ((dm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (vh3.f(emojiStatus) != 0) {
                this.g0.j(vh3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232315).mutate();
                this.s0 = mutate3;
                uub.x(this, mutate3, wtb.qi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(wtb.v0(wtb.qi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = qf6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        pt1 pt1Var = this.h;
        uub.q(pt1Var);
        pt1 pt1Var2 = this.r;
        uub.q(pt1Var2);
        pt1Var.setTextColor(i);
        pt1Var2.setTextColor(i2);
        pt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        pt1 pt1Var = this.h;
        pt1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = qf6.M0(2131747615, null);
            } else {
                this.r0 = null;
            }
            pt1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        pc0 pc0Var = this.J;
        pc0Var.q(user);
        boolean B = mhc.B(user);
        q92 q92Var = this.e;
        if (B) {
            pc0Var.f(12);
            pc0Var.p = 0.8f;
            if (q92Var != null) {
                q92Var.n(null, null, pc0Var, user);
            }
        } else if (mhc.u(user)) {
            pc0Var.f(21);
            pc0Var.p = 0.8f;
            if (q92Var != null) {
                q92Var.n(null, null, pc0Var, user);
            }
        } else if (mhc.D(user) && !z) {
            pc0Var.f(1);
            pc0Var.p = 0.8f;
            if (q92Var != null) {
                q92Var.n(null, null, pc0Var, user);
            }
        } else {
            pc0Var.p = 1.0f;
            if (q92Var != null) {
                q92Var.g(user, pc0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = qf6.M0(2131742848, null);
        } else if (i == 1) {
            str = qf6.M0(2131751766, null);
        } else if (i == 5) {
            str = qf6.M0(2131743449, null);
        } else if (i == 4) {
            str = qf6.M0(2131751764, null);
        } else {
            str = null;
        }
        stb stbVar = this.e0;
        vn vnVar = this.s;
        pt1 pt1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (pt1Var != null) {
                    pt1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        pt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            uub.W(pt1Var, i2, stbVar);
                            pt1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (vnVar != null) {
                    vnVar.c(charSequence, !qf6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        vnVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            uub.U(vnVar, i3, stbVar);
                            vnVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (pt1Var != null) {
            if (this.a0 == null) {
                this.a0 = pt1Var.getText();
            }
            pt1Var.k(str);
            Integer num3 = this.c0;
            if (num3 != null) {
                pt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = wtb.B8;
                uub.W(pt1Var, i4, stbVar);
                pt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (vnVar != null) {
            if (this.a0 == null) {
                this.a0 = vnVar.getText();
            }
            vnVar.c(str, !qf6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                vnVar.setTextColor(num4.intValue());
            } else {
                int i5 = wtb.B8;
                uub.U(vnVar, i5, stbVar);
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
        cw1 cw1Var = this.H;
        if (cw1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = cw1Var.s8;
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
                    TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == ygc.h(i).e()) && X1.status.expires > 10000)) {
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
        stb stbVar = this.e0;
        boolean[] zArr2 = this.S;
        vn vnVar = this.s;
        pt1 pt1Var = this.r;
        pt1 pt1Var2 = this.h;
        int i10 = this.K;
        cw1 cw1Var = this.H;
        if (cw1Var != null) {
            if (cw1Var.g4 == 6) {
                String str = cw1Var.e4.link;
                q51[] q51VarArr = q51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i11 = cw1Var.i();
            TLRPC.Chat chat = cw1Var.e;
            if (mhc.D(i11) && cw1Var.g4 == 0 && cw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || ah7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((mhc.D(i11) && !z2) || mhc.B(i11) || ((i11 != null && i11.id == 489000) || ((i = cw1Var.g4) != 0 && i != 8))) && cw1Var.g4 != 3) {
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
                    ah7.e1().edit().putInt("savedmsgschatshint", ah7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = ah7.s1(i10).C1(cw1Var.a(), cw1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (C1 != null && C1.length() != 0 && (!oe2.T(chat) || chat.megagroup)) {
                if (cw1Var.j8() && pt1Var2.getTag() != null) {
                    pt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(pt1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.R.addListener(new t92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        pt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = ah7.s1(i10).D1(cw1Var.a(), cw1Var.s4);
                if (D1 != null && D1.intValue() == 5) {
                    charSequence = tx3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = C1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (cw1Var.j8() && !cw1Var.x4) {
                if (pt1Var2.getTag() == null) {
                    pt1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.R;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.R = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(pt1Var2, property2, pl.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new t92(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    pt1Var2.setTranslationY(pl.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i12 = cw1Var.g4;
                if (i12 == 8) {
                    if (cw1Var.i4) {
                        charSequence = qf6.M0(2131752176, null);
                        z4 = false;
                    } else {
                        if (cw1Var.c() == 0) {
                            q4c q4cVar = cw1Var.getMessagesController().j4;
                            long j = -cw1Var.a();
                            if (q4cVar.e(j) && (l = q4cVar.l(j)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = qf6.H(',', "Chats", i7);
                            } else {
                                G = qf6.M0(2131752176, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = ah7.s1(i10).j4.f(chat.id, cw1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = qf6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = qf6.a0(null, null, 2131743651, lr4.j(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i12 == 3) {
                        xy9 F1 = cw1Var.getMessagesController().F1();
                        long e7 = cw1Var.e7();
                        ArrayList arrayList = F1.j;
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList.size()) {
                                wy9 wy9Var = (wy9) arrayList.get(i13);
                                if (wy9Var.a == e7) {
                                    i5 = wy9Var.e;
                                    break;
                                }
                                i13++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = qf6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (cw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = ah7.s1(i10).j4.f(chat.id, cw1Var.c());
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
                                G = qf6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = qf6.a0(null, null, 2131743651, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = cw1Var.s8;
                            int i14 = this.V;
                            if (oe2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i14 > 1) {
                                            G = en4.x(qf6.G(i2, "Members", new Object[0]), ", ", qf6.G(Math.min(i14, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = qf6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean C12 = pl.C1();
                                        int i15 = chatFull.participants_count;
                                        if (C12) {
                                            iArr[0] = i15;
                                            S = String.valueOf(i15);
                                        } else {
                                            S = qf6.S(iArr, i15);
                                        }
                                        if (chat.megagroup) {
                                            G = qf6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = qf6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = qf6.M0(2131748522, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = qf6.M0(2131748385, null).toLowerCase();
                                    } else if (oe2.t0(chat)) {
                                        G = qf6.M0(2131748381, null).toLowerCase();
                                    } else {
                                        G = qf6.M0(2131748384, null).toLowerCase();
                                    }
                                } else if (oe2.t0(chat)) {
                                    G = qf6.M0(2131752280, null).toLowerCase();
                                } else {
                                    G = qf6.M0(2131752291, null).toLowerCase();
                                }
                            } else if (oe2.k0(chat)) {
                                G = qf6.M0(2131742371, null);
                            } else if (oe2.l0(chat)) {
                                G = qf6.M0(2131742377, null);
                            } else {
                                int i16 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i16 = chatParticipants.participants.size();
                                }
                                if (i14 > 1 && i16 != 0) {
                                    G = en4.x(qf6.G(i16, "Members", new Object[0]), ", ", qf6.G(i14, "OnlineCount", new Object[0]));
                                } else {
                                    G = qf6.G(i16, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (i11 != null) {
                                TLRPC.User X1 = ah7.s1(i10).X1(Long.valueOf(i11.id));
                                if (X1 != null) {
                                    i11 = X1;
                                }
                                if (!mhc.B(i11)) {
                                    long j2 = i11.id;
                                    if (j2 != 489000) {
                                        if (j2 == ygc.h(i10).e()) {
                                            charSequence = z5 ? pl.F2(qf6.M0(2131745605, null), false) : qf6.M0(2131752146, null);
                                        } else {
                                            long j3 = i11.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (ah7.K2(i11)) {
                                                    charSequence = qf6.M0(2131743962, null);
                                                } else if (i11.bot) {
                                                    int i17 = i11.bot_active_users;
                                                    charSequence = i17 != 0 ? qf6.H(',', "BotUsers", i17) : mhc.e(i11);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = qf6.d0(i10, i11, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = qf6.M0(2131745274, null);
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
                i8 = wtb.pa;
            } else {
                i8 = wtb.B8;
            }
            this.b0 = i8;
            if (this.a0 == null) {
                if (pt1Var != null) {
                    pt1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        uub.W(pt1Var, this.b0, stbVar);
                        pt1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        pt1Var.setTextColor(num.intValue());
                    }
                } else {
                    vnVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        uub.U(vnVar, this.b0, stbVar);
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
        cw1 cw1Var = this.H;
        if (cw1Var != null) {
            int i = this.K;
            es7.f(i).b(this, es7.T1);
            es7.e().b(this, es7.l4);
            if (cw1Var.g4 == 3) {
                es7.f(i).b(this, es7.h3);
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
        cw1 cw1Var = this.H;
        if (cw1Var != null) {
            int i = this.K;
            es7.f(i).n(this, es7.T1);
            es7.e().n(this, es7.l4);
            if (cw1Var.g4 == 3) {
                es7.f(i).n(this, es7.h3);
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
        pt1 pt1Var = this.r;
        if (pt1Var != null) {
            sb.append(pt1Var.getText());
        } else {
            vn vnVar = this.s;
            if (vnVar != null) {
                sb.append(vnVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qf6.M0(2131747500, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        q92 q92Var = this.e;
        int measuredHeight = ((currentActionBarHeight - q92Var.getMeasuredHeight()) - 2) / 2;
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
        q92Var.layout(i7, i8, q92Var.getMeasuredWidth() + i7, q92Var.getMeasuredHeight() + i8);
        int i9 = this.M;
        int visibility = q92Var.getVisibility();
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
        ura uraVar = (ura) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        pt1 pt1Var = this.h;
        if (visibility2 != 8) {
            pt1Var.layout(M2, (pl.M(1.66f) + i6) - pt1Var.getPaddingTop(), pt1Var.getMeasuredWidth() + M2, pt1Var.getPaddingBottom() + ((pl.M(1.66f) + (pt1Var.getTextHeight() + i6)) - pt1Var.getPaddingTop()));
            if (uraVar != null) {
                uraVar.layout(M2, pl.M(1.66f) + i6, uraVar.getMeasuredWidth() + M2, pl.M(1.66f) + uraVar.getTextHeight() + i6);
            }
        } else {
            pt1Var.layout(M2, (pl.M(11.0f) + i6) - pt1Var.getPaddingTop(), pt1Var.getMeasuredWidth() + M2, pt1Var.getPaddingBottom() + ((pl.M(11.0f) + (pt1Var.getTextHeight() + i6)) - pt1Var.getPaddingTop()));
            if (uraVar != null) {
                uraVar.layout(M2, pl.M(10.0f) + i6, uraVar.getMeasuredWidth() + M2, pl.M(10.0f) + uraVar.getTextHeight() + i6);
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
        pt1 pt1Var2 = this.r;
        if (pt1Var2 != null) {
            pt1Var2.layout(M2, M, pt1Var2.getMeasuredWidth() + M2, pt1Var2.getTextHeight() + M);
        } else {
            vn vnVar = this.s;
            if (vnVar != null) {
                vnVar.layout(M2, M, vnVar.getMeasuredWidth() + M2, vnVar.getTextHeight() + M);
            }
        }
        ura uraVar2 = (ura) this.w.get();
        if (uraVar2 != null) {
            uraVar2.layout(M2, M, uraVar2.getMeasuredWidth() + M2, uraVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        q92 q92Var = this.e;
        int i4 = 0;
        if (q92Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - pl.M(i3 + 16);
        float f3 = this.d;
        q92Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), Integer.MIN_VALUE);
        pt1 pt1Var = this.h;
        pt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        vn vnVar = this.s;
        pt1 pt1Var2 = this.r;
        if (pt1Var2 != null) {
            pt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), Integer.MIN_VALUE));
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
            View view = (ura) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            ura uraVar = new ura(getContext());
            atomicReference.set(uraVar);
            int i6 = wtb.A8;
            stb stbVar = this.e0;
            uub.W(uraVar, i6, stbVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            uraVar.setTextSizePx(pl.M(f));
            uraVar.setGravity(3);
            uraVar.setTypeface(pl.o());
            uraVar.setLeftDrawableTopPadding(-pl.M(1.3f));
            uraVar.i(pt1Var.getRightDrawable());
            uraVar.j(pt1Var.getRightDrawable2());
            uraVar.setRightDrawableOutside(pt1Var.getRightDrawableOutside());
            uraVar.setLeftDrawable(pt1Var.getLeftDrawable());
            uraVar.l(pt1Var.getText(), false);
            ViewPropertyAnimator duration = uraVar.animate().alpha(0.0f).setDuration(350L);
            k63 k63Var = k63.h;
            duration.setInterpolator(k63Var).withEndAction(new m92(this, (byte) 0)).start();
            addView(uraVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (ura) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            ura uraVar2 = new ura(getContext());
            atomicReference2.set(uraVar2);
            int i7 = wtb.B8;
            uub.W(uraVar2, i7, stbVar);
            uraVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            uraVar2.setTextSizePx(pl.M(f2));
            uraVar2.setGravity(3);
            if (pt1Var2 != null) {
                uraVar2.l(pt1Var2.getText(), false);
            } else if (vnVar != null) {
                uraVar2.l(vnVar.getText(), false);
            }
            uraVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(k63Var).withEndAction(new m92(this, (byte) 1)).start();
            addView(uraVar2);
            setClipChildren(false);
        }
        ura uraVar3 = (ura) atomicReference.get();
        if (uraVar3 != null) {
            int i8 = this.Q;
            if (q92Var.getVisibility() == 0) {
                i4 = 54;
            }
            uraVar3.measure(op8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), Integer.MIN_VALUE));
        }
        this.P = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        u51 u51Var = this.i0;
        m92 m92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            u51Var.c(true);
            pl.r(m92Var);
            pl.f3(m92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            u51Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            pl.r(m92Var);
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
        q92 q92Var = this.e;
        if (q92Var != null) {
            q92Var.g(chat, pc0Var);
            if (oe2.c0(chat)) {
                if (chat != null && ah7.s1(ygc.t0).O1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            q92Var.setRoundRadius(pl.M(f));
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
            pt1 pt1Var = this.r;
            if (pt1Var != null) {
                pt1Var.k(charSequence);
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
        w7b w7bVar = this.O;
        stb stbVar = this.e0;
        if (w7bVar != null) {
            w7bVar.b(wtb.v0(wtb.pa, stbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = wtb.v0(wtb.qi, stbVar);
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
            cmVar.k(Integer.valueOf(wtb.v0(wtb.qi, stbVar)));
        }
        cm cmVar2 = this.g0;
        if (cmVar2 != null) {
            cmVar2.k(Integer.valueOf(wtb.v0(wtb.qi, stbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = wtb.v0(wtb.qi, stbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = wtb.v0(wtb.ri, stbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || v03 != this.z0) {
                this.z0 = v03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        pt1 pt1Var = this.h;
        if (pt1Var != null) {
            try {
                if (pt1Var.getRightDrawable2() instanceof iz9) {
                    iz9 iz9Var = (iz9) pt1Var.getRightDrawable2();
                    if (iz9Var.f == 2) {
                        i = wtb.p7;
                    } else {
                        i = wtb.B8;
                    }
                    iz9Var.b(wtb.v0(i, stbVar));
                }
            } catch (Exception e) {
                ve4.g(e, true);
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
    public final void G(float f, int i) {
    }
}
