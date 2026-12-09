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
public class ca2 extends FrameLayout implements ab4, zu7, fwb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final f1c G;
    public final kw1 H;
    public final oab[] I;
    public final zc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public oab O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final nn0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final cra d0;
    public final y92 e;
    public final iwb e0;
    public final boolean f;
    public boolean f0;
    public final om g0;
    public final xt1 h;
    public final om h0;
    public final e61 i0;
    public final u92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final xt1 r;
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

    public ca2(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.iwb r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca2.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, iwb):void");
    }

    private void setTypingAnimation(boolean z) {
        kw1 kw1Var = this.H;
        xt1 xt1Var = this.r;
        if (xt1Var != null) {
            int i = 0;
            oab[] oabVarArr = this.I;
            if (z) {
                try {
                    int intValue = xi7.s1(this.K).D1(kw1Var.a(), kw1Var.s4).intValue();
                    oab oabVar = oabVarArr[intValue];
                    if (oabVar != null) {
                        iwb iwbVar = this.e0;
                        if (intValue == 5) {
                            xt1Var.g(oabVar, "**oo**");
                            oabVarArr[intValue].b(nwb.w0(nwb.pa, iwbVar));
                            xt1Var.setLeftDrawable((Drawable) null);
                        } else {
                            xt1Var.g(null, null);
                            oabVarArr[intValue].b(nwb.w0(nwb.pa, iwbVar));
                            xt1Var.setLeftDrawable(oabVarArr[intValue]);
                        }
                        this.O = oabVarArr[intValue];
                        while (i < oabVarArr.length) {
                            oab oabVar2 = oabVarArr[i];
                            if (oabVar2 != null) {
                                if (i == intValue) {
                                    oabVar2.d();
                                } else {
                                    oabVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            }
            this.O = null;
            xt1Var.setLeftDrawable((Drawable) null);
            xt1Var.g(null, null);
            while (i < oabVarArr.length) {
                oab oabVar3 = oabVarArr[i];
                if (oabVar3 != null) {
                    oabVar3.e();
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
        kw1 kw1Var = this.H;
        if (kw1Var != null) {
            TLRPC.User i2 = kw1Var.i();
            TLRPC.Chat chat = kw1Var.e;
            if (kw1Var.g4 == 3) {
                long e7 = kw1Var.e7();
                if (e7 >= 0) {
                    user = kw1Var.getMessagesController().X1(Long.valueOf(e7));
                    chat = null;
                } else {
                    chat = kw1Var.getMessagesController().M0(Long.valueOf(-e7));
                    user = null;
                }
            } else {
                user = i2;
            }
            zc0 zc0Var = this.J;
            y92 y92Var = this.e;
            if (user != null) {
                zc0Var.q(user);
                if (bkc.B(user)) {
                    zc0Var.p = 0.8f;
                    zc0Var.f(12);
                    if (y92Var != null) {
                        y92Var.setAnimatedEmojiDrawable(null);
                        y92Var.n(null, null, zc0Var, user);
                    }
                } else if (bkc.u(user)) {
                    zc0Var.p = 0.8f;
                    zc0Var.f(21);
                    if (y92Var != null) {
                        y92Var.setAnimatedEmojiDrawable(null);
                        y92Var.n(null, null, zc0Var, user);
                    }
                } else if (bkc.D(user) && kw1Var.g4 == 3) {
                    zc0Var.p = 0.8f;
                    zc0Var.f(22);
                    if (y92Var != null) {
                        y92Var.setAnimatedEmojiDrawable(null);
                        y92Var.n(null, null, zc0Var, user);
                    }
                } else if (bkc.D(user)) {
                    zc0Var.p = 0.8f;
                    zc0Var.f(1);
                    if (y92Var != null) {
                        y92Var.setAnimatedEmojiDrawable(null);
                        y92Var.n(null, null, zc0Var, user);
                    }
                } else {
                    zc0Var.p = 1.0f;
                    if (y92Var != null) {
                        y92Var.setAnimatedEmojiDrawable(null);
                        y92Var.a.V(user, zc0Var, null, true, 3, false);
                    }
                }
            } else if (we2.p0(chat)) {
                long c = kw1Var.c();
                int i3 = this.K;
                if (we2.A(i3, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User X1 = kw1Var.getMessagesController().X1(Long.valueOf(c));
                        zc0Var.q(X1);
                        y92Var.setAnimatedEmojiDrawable(null);
                        y92Var.g(X1, zc0Var);
                    } else {
                        TLRPC.Chat M0 = kw1Var.getMessagesController().M0(Long.valueOf(-c));
                        zc0Var.p(M0);
                        y92Var.setAnimatedEmojiDrawable(null);
                        y92Var.g(M0, zc0Var);
                    }
                } else {
                    y92Var.setAnimatedEmojiDrawable(null);
                    bs4.o(i3, chat, zc0Var, y92Var);
                }
                y92Var.setRoundRadius(bm.M(21.0f));
            } else if (chat != null) {
                zc0Var.p = 1.0f;
                zc0Var.p(chat);
                if (y92Var != null) {
                    y92Var.setAnimatedEmojiDrawable(null);
                    y92Var.g(chat, zc0Var);
                    if (chat.forum) {
                        if (xi7.s1(njc.t0).O1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = bm.M(f);
                    } else {
                        M = bm.M(21.0f);
                    }
                    y92Var.setRoundRadius(M);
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
        omVar.k(Integer.valueOf(nwb.w0(nwb.oi, this.e0)));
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
        if (i == dv7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == dv7.n4) {
            xt1 xt1Var = this.h;
            if (xt1Var != null) {
                xt1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == dv7.j3) {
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
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - bm.O(0.33f), imageView.getScaleX() * bm.O(12.0f), nwb.Em);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * bm.O(7.66f), nwb.Em);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca2.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        f1c f1cVar = this.G;
        if (f1cVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            nn0 nn0Var = this.a;
            if (!z2) {
                nn0Var.a(true, z);
                f1cVar.b(i);
                return;
            }
            nn0Var.a(false, z);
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

    public cra getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        xt1 xt1Var = this.r;
        if (xt1Var != null) {
            return xt1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        xt1 xt1Var = this.r;
        if (xt1Var != null) {
            return xt1Var;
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

    public qua getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        xt1 xt1Var = this.h;
        if (xt1Var != null) {
            f = Math.max(0.0f, xt1Var.getExactWidthIncludeDrawables());
        }
        xt1 xt1Var2 = this.r;
        if (xt1Var2 != null) {
            f = Math.max(f, xt1Var2.getExactWidthIncludeDrawables());
        }
        y92 y92Var = this.e;
        if (y92Var != null && y92Var.getVisibility() == 0) {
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
            charSequence = dy3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232826).mutate();
                this.t0 = mutate;
                int i4 = nwb.oi;
                iwb iwbVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                lxb.x(this, mutate, i4, iwbVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232827).mutate();
                this.u0 = mutate2;
                lxb.x(this, mutate2, nwb.pi, this.e0, mode);
                this.h.j(new zo2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = kh6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof v1a) {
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
            if (!(this.h.getRightDrawable2() instanceof v1a) || ((v1a) this.h.getRightDrawable2()).f != i) {
                v1a v1aVar = new v1a(i);
                if (i == 2) {
                    i2 = nwb.p7;
                } else {
                    i2 = nwb.B8;
                }
                v1aVar.b(nwb.w0(i2, this.e0));
                this.h.j(v1aVar);
                if (i == 2) {
                    i3 = 2131744936;
                } else {
                    i3 = 2131745526;
                }
                this.r0 = kh6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && gi3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof pm) && (((pm) this.h.getRightDrawable()).a instanceof qm)) {
                ((qm) ((pm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (gi3.f(emojiStatus) != 0) {
                this.g0.j(gi3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232317).mutate();
                this.s0 = mutate3;
                lxb.x(this, mutate3, nwb.oi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(nwb.w0(nwb.oi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = kh6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        xt1 xt1Var = this.h;
        lxb.q(xt1Var);
        xt1 xt1Var2 = this.r;
        lxb.q(xt1Var2);
        xt1Var.setTextColor(i);
        xt1Var2.setTextColor(i2);
        xt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        xt1 xt1Var = this.h;
        xt1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = kh6.M0(2131747567, null);
            } else {
                this.r0 = null;
            }
            xt1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        zc0 zc0Var = this.J;
        zc0Var.q(user);
        boolean B = bkc.B(user);
        y92 y92Var = this.e;
        if (B) {
            zc0Var.f(12);
            zc0Var.p = 0.8f;
            if (y92Var != null) {
                y92Var.n(null, null, zc0Var, user);
            }
        } else if (bkc.u(user)) {
            zc0Var.f(21);
            zc0Var.p = 0.8f;
            if (y92Var != null) {
                y92Var.n(null, null, zc0Var, user);
            }
        } else if (bkc.D(user) && !z) {
            zc0Var.f(1);
            zc0Var.p = 0.8f;
            if (y92Var != null) {
                y92Var.n(null, null, zc0Var, user);
            }
        } else {
            zc0Var.p = 1.0f;
            if (y92Var != null) {
                y92Var.g(user, zc0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = kh6.M0(2131742797, null);
        } else if (i == 1) {
            str = kh6.M0(2131751767, null);
        } else if (i == 5) {
            str = kh6.M0(2131743398, null);
        } else if (i == 4) {
            str = kh6.M0(2131751765, null);
        } else {
            str = null;
        }
        iwb iwbVar = this.e0;
        io ioVar = this.s;
        xt1 xt1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (xt1Var != null) {
                    xt1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        xt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            lxb.W(xt1Var, i2, iwbVar);
                            xt1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (ioVar != null) {
                    ioVar.c(charSequence, !kh6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        ioVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            lxb.U(ioVar, i3, iwbVar);
                            ioVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (xt1Var != null) {
            if (this.a0 == null) {
                this.a0 = xt1Var.getText();
            }
            xt1Var.k(str);
            Integer num3 = this.c0;
            if (num3 != null) {
                xt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = nwb.B8;
                lxb.W(xt1Var, i4, iwbVar);
                xt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (ioVar != null) {
            if (this.a0 == null) {
                this.a0 = ioVar.getText();
            }
            ioVar.c(str, !kh6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                ioVar.setTextColor(num4.intValue());
            } else {
                int i5 = nwb.B8;
                lxb.U(ioVar, i5, iwbVar);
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
        kw1 kw1Var = this.H;
        if (kw1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = kw1Var.s8;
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
                    TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == njc.h(i).e()) && X1.status.expires > 10000)) {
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
        iwb iwbVar = this.e0;
        boolean[] zArr2 = this.S;
        io ioVar = this.s;
        xt1 xt1Var = this.r;
        xt1 xt1Var2 = this.h;
        int i10 = this.K;
        kw1 kw1Var = this.H;
        if (kw1Var != null) {
            if (kw1Var.g4 == 6) {
                String str = kw1Var.e4.link;
                a61[] a61VarArr = a61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i11 = kw1Var.i();
            TLRPC.Chat chat = kw1Var.e;
            if (bkc.D(i11) && kw1Var.g4 == 0 && kw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || xi7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((bkc.D(i11) && !z2) || bkc.B(i11) || ((i11 != null && i11.id == 489000) || ((i = kw1Var.g4) != 0 && i != 8))) && kw1Var.g4 != 3) {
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
                    xi7.e1().edit().putInt("savedmsgschatshint", xi7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = xi7.s1(i10).C1(kw1Var.a(), kw1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (C1 != null && C1.length() != 0 && (!we2.T(chat) || chat.megagroup)) {
                if (kw1Var.j8() && xt1Var2.getTag() != null) {
                    xt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xt1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.R.addListener(new ba2(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        xt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = xi7.s1(i10).D1(kw1Var.a(), kw1Var.s4);
                if (D1 != null && D1.intValue() == 5) {
                    charSequence = dy3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = C1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (kw1Var.j8() && !kw1Var.x4) {
                if (xt1Var2.getTag() == null) {
                    xt1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.R;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.R = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(xt1Var2, property2, bm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new ba2(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    xt1Var2.setTranslationY(bm.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i12 = kw1Var.g4;
                if (i12 == 8) {
                    if (kw1Var.i4) {
                        charSequence = kh6.M0(2131752177, null);
                        z4 = false;
                    } else {
                        if (kw1Var.c() == 0) {
                            f7c f7cVar = kw1Var.getMessagesController().j4;
                            long j = -kw1Var.a();
                            if (f7cVar.e(j) && (l = f7cVar.l(j)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = kh6.H(',', "Chats", i7);
                            } else {
                                G = kh6.M0(2131752177, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = xi7.s1(i10).j4.f(chat.id, kw1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = kh6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = kh6.a0(null, null, 2131743600, bs4.j(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i12 == 3) {
                        k1a F1 = kw1Var.getMessagesController().F1();
                        long e7 = kw1Var.e7();
                        ArrayList arrayList = F1.j;
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList.size()) {
                                j1a j1aVar = (j1a) arrayList.get(i13);
                                if (j1aVar.a == e7) {
                                    i5 = j1aVar.e;
                                    break;
                                }
                                i13++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = kh6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (kw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = xi7.s1(i10).j4.f(chat.id, kw1Var.c());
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
                                G = kh6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = kh6.a0(null, null, 2131743600, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = kw1Var.s8;
                            int i14 = this.V;
                            if (we2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i14 > 1) {
                                            G = bh4.y(kh6.G(i2, "Members", new Object[0]), ", ", kh6.G(Math.min(i14, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = kh6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean D12 = bm.D1();
                                        int i15 = chatFull.participants_count;
                                        if (D12) {
                                            iArr[0] = i15;
                                            S = String.valueOf(i15);
                                        } else {
                                            S = kh6.S(iArr, i15);
                                        }
                                        if (chat.megagroup) {
                                            G = kh6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = kh6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = kh6.M0(2131748514, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = kh6.M0(2131748377, null).toLowerCase();
                                    } else if (we2.t0(chat)) {
                                        G = kh6.M0(2131748373, null).toLowerCase();
                                    } else {
                                        G = kh6.M0(2131748376, null).toLowerCase();
                                    }
                                } else if (we2.t0(chat)) {
                                    G = kh6.M0(2131752281, null).toLowerCase();
                                } else {
                                    G = kh6.M0(2131752292, null).toLowerCase();
                                }
                            } else if (we2.k0(chat)) {
                                G = kh6.M0(2131742320, null);
                            } else if (we2.l0(chat)) {
                                G = kh6.M0(2131742326, null);
                            } else {
                                int i16 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i16 = chatParticipants.participants.size();
                                }
                                if (i14 > 1 && i16 != 0) {
                                    G = bh4.y(kh6.G(i16, "Members", new Object[0]), ", ", kh6.G(i14, "OnlineCount", new Object[0]));
                                } else {
                                    G = kh6.G(i16, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (i11 != null) {
                                TLRPC.User X1 = xi7.s1(i10).X1(Long.valueOf(i11.id));
                                if (X1 != null) {
                                    i11 = X1;
                                }
                                if (!bkc.B(i11)) {
                                    long j2 = i11.id;
                                    if (j2 != 489000) {
                                        if (j2 == njc.h(i10).e()) {
                                            charSequence = z5 ? bm.G2(kh6.M0(2131745556, null), false) : kh6.M0(2131752147, null);
                                        } else {
                                            long j3 = i11.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (xi7.K2(i11)) {
                                                    charSequence = kh6.M0(2131743911, null);
                                                } else if (i11.bot) {
                                                    int i17 = i11.bot_active_users;
                                                    charSequence = i17 != 0 ? kh6.H(',', "BotUsers", i17) : bkc.e(i11);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = kh6.d0(i10, i11, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = kh6.M0(2131745225, null);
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
                i8 = nwb.pa;
            } else {
                i8 = nwb.B8;
            }
            this.b0 = i8;
            if (this.a0 == null) {
                if (xt1Var != null) {
                    xt1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        lxb.W(xt1Var, this.b0, iwbVar);
                        xt1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        xt1Var.setTextColor(num.intValue());
                    }
                } else {
                    ioVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        lxb.U(ioVar, this.b0, iwbVar);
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
        kw1 kw1Var = this.H;
        if (kw1Var != null) {
            int i = this.K;
            dv7.f(i).b(this, dv7.V1);
            dv7.e().b(this, dv7.n4);
            if (kw1Var.g4 == 3) {
                dv7.f(i).b(this, dv7.j3);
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
        kw1 kw1Var = this.H;
        if (kw1Var != null) {
            int i = this.K;
            dv7.f(i).n(this, dv7.V1);
            dv7.e().n(this, dv7.n4);
            if (kw1Var.g4 == 3) {
                dv7.f(i).n(this, dv7.j3);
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
        xt1 xt1Var = this.r;
        if (xt1Var != null) {
            sb.append(xt1Var.getText());
        } else {
            io ioVar = this.s;
            if (ioVar != null) {
                sb.append(ioVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, kh6.M0(2131747452, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        y92 y92Var = this.e;
        int measuredHeight = ((currentActionBarHeight - y92Var.getMeasuredHeight()) - 2) / 2;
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
        y92Var.layout(i7, i8, y92Var.getMeasuredWidth() + i7, y92Var.getMeasuredHeight() + i8);
        int i9 = this.M;
        int visibility = y92Var.getVisibility();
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
        qua quaVar = (qua) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        xt1 xt1Var = this.h;
        if (visibility2 != 8) {
            xt1Var.layout(M2, (bm.M(1.66f) + i6) - xt1Var.getPaddingTop(), xt1Var.getMeasuredWidth() + M2, xt1Var.getPaddingBottom() + ((bm.M(1.66f) + (xt1Var.getTextHeight() + i6)) - xt1Var.getPaddingTop()));
            if (quaVar != null) {
                quaVar.layout(M2, bm.M(1.66f) + i6, quaVar.getMeasuredWidth() + M2, bm.M(1.66f) + quaVar.getTextHeight() + i6);
            }
        } else {
            xt1Var.layout(M2, (bm.M(11.0f) + i6) - xt1Var.getPaddingTop(), xt1Var.getMeasuredWidth() + M2, xt1Var.getPaddingBottom() + ((bm.M(11.0f) + (xt1Var.getTextHeight() + i6)) - xt1Var.getPaddingTop()));
            if (quaVar != null) {
                quaVar.layout(M2, bm.M(10.0f) + i6, quaVar.getMeasuredWidth() + M2, bm.M(10.0f) + quaVar.getTextHeight() + i6);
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
        xt1 xt1Var2 = this.r;
        if (xt1Var2 != null) {
            xt1Var2.layout(M2, M, xt1Var2.getMeasuredWidth() + M2, xt1Var2.getTextHeight() + M);
        } else {
            io ioVar = this.s;
            if (ioVar != null) {
                ioVar.layout(M2, M, ioVar.getMeasuredWidth() + M2, ioVar.getTextHeight() + M);
            }
        }
        qua quaVar2 = (qua) this.w.get();
        if (quaVar2 != null) {
            quaVar2.layout(M2, M, quaVar2.getMeasuredWidth() + M2, quaVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        y92 y92Var = this.e;
        int i4 = 0;
        if (y92Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - bm.M(i3 + 16);
        float f3 = this.d;
        y92Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), Integer.MIN_VALUE);
        xt1 xt1Var = this.h;
        xt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        io ioVar = this.s;
        xt1 xt1Var2 = this.r;
        if (xt1Var2 != null) {
            xt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), Integer.MIN_VALUE));
        } else if (ioVar != null) {
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), Integer.MIN_VALUE));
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
            View view = (qua) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            qua quaVar = new qua(getContext());
            atomicReference.set(quaVar);
            int i6 = nwb.A8;
            iwb iwbVar = this.e0;
            lxb.W(quaVar, i6, iwbVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            quaVar.setTextSizePx(bm.M(f));
            quaVar.setGravity(3);
            quaVar.setTypeface(bm.o());
            quaVar.setLeftDrawableTopPadding(-bm.M(1.3f));
            quaVar.i(xt1Var.getRightDrawable());
            quaVar.j(xt1Var.getRightDrawable2());
            quaVar.setRightDrawableOutside(xt1Var.getRightDrawableOutside());
            quaVar.setLeftDrawable(xt1Var.getLeftDrawable());
            quaVar.l(xt1Var.getText(), false);
            ViewPropertyAnimator duration = quaVar.animate().alpha(0.0f).setDuration(350L);
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).withEndAction(new u92(this, (byte) 0)).start();
            addView(quaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (qua) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            qua quaVar2 = new qua(getContext());
            atomicReference2.set(quaVar2);
            int i7 = nwb.B8;
            lxb.W(quaVar2, i7, iwbVar);
            quaVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            quaVar2.setTextSizePx(bm.M(f2));
            quaVar2.setGravity(3);
            if (xt1Var2 != null) {
                quaVar2.l(xt1Var2.getText(), false);
            } else if (ioVar != null) {
                quaVar2.l(ioVar.getText(), false);
            }
            quaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).withEndAction(new u92(this, (byte) 1)).start();
            addView(quaVar2);
            setClipChildren(false);
        }
        qua quaVar3 = (qua) atomicReference.get();
        if (quaVar3 != null) {
            int i8 = this.Q;
            if (y92Var.getVisibility() == 0) {
                i4 = 54;
            }
            quaVar3.measure(js8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), Integer.MIN_VALUE));
        }
        this.P = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        e61 e61Var = this.i0;
        u92 u92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            e61Var.c(true);
            bm.r(u92Var);
            bm.g3(u92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            e61Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            bm.r(u92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        zc0 zc0Var = this.J;
        zc0Var.p(chat);
        y92 y92Var = this.e;
        if (y92Var != null) {
            y92Var.g(chat, zc0Var);
            if (we2.c0(chat)) {
                if (chat != null && xi7.s1(njc.t0).O1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            y92Var.setRoundRadius(bm.M(f));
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
            xt1 xt1Var = this.r;
            if (xt1Var != null) {
                xt1Var.k(charSequence);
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
    public final void t(int i, float f, float f2, bb4 bb4Var) {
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
        oab oabVar = this.O;
        iwb iwbVar = this.e0;
        if (oabVar != null) {
            oabVar.b(nwb.w0(nwb.pa, iwbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int w0 = nwb.w0(nwb.oi, iwbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || w0 != this.y0) {
                this.y0 = w0;
                porterDuffColorFilter = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        om omVar = this.h0;
        if (omVar != null) {
            omVar.k(Integer.valueOf(nwb.w0(nwb.oi, iwbVar)));
        }
        om omVar2 = this.g0;
        if (omVar2 != null) {
            omVar2.k(Integer.valueOf(nwb.w0(nwb.oi, iwbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int w02 = nwb.w0(nwb.oi, iwbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || w02 != this.y0) {
                this.y0 = w02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int w03 = nwb.w0(nwb.pi, iwbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || w03 != this.z0) {
                this.z0 = w03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(w03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        xt1 xt1Var = this.h;
        if (xt1Var != null) {
            try {
                if (xt1Var.getRightDrawable2() instanceof v1a) {
                    v1a v1aVar = (v1a) xt1Var.getRightDrawable2();
                    if (v1aVar.f == 2) {
                        i = nwb.p7;
                    } else {
                        i = nwb.B8;
                    }
                    v1aVar.b(nwb.w0(i, iwbVar));
                }
            } catch (Exception e) {
                mf4.g(e, true);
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
    public final void D(float f, int i) {
    }
}
