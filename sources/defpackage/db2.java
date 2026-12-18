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
public class db2 extends FrameLayout implements df4, r18, c6c {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final mbc J;
    public final zw1 K;
    public final ujb[] L;
    public final ld0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public ujb R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final fo0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final za2 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final e0b g0;
    public final mu1 h;
    public final f6c h0;
    public boolean i0;
    public final pm j0;
    public final pm k0;
    public final v61 l0;
    public final va2 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final mu1 r;
    public boolean r0;
    public final ko s;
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

    public db2(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.f6c r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db2.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, f6c):void");
    }

    private void setTypingAnimation(boolean z) {
        zw1 zw1Var = this.K;
        mu1 mu1Var = this.r;
        if (mu1Var != null) {
            int i = 0;
            ujb[] ujbVarArr = this.L;
            if (z) {
                try {
                    int intValue = ep7.s1(this.N).D1(zw1Var.a(), zw1Var.v4).intValue();
                    ujb ujbVar = ujbVarArr[intValue];
                    if (ujbVar != null) {
                        f6c f6cVar = this.h0;
                        if (intValue == 5) {
                            mu1Var.g(ujbVar, "**oo**");
                            ujbVarArr[intValue].b(j6c.u0(j6c.ja, f6cVar));
                            mu1Var.setLeftDrawable((Drawable) null);
                        } else {
                            mu1Var.g(null, null);
                            ujbVarArr[intValue].b(j6c.u0(j6c.ja, f6cVar));
                            mu1Var.setLeftDrawable(ujbVarArr[intValue]);
                        }
                        this.R = ujbVarArr[intValue];
                        while (i < ujbVarArr.length) {
                            ujb ujbVar2 = ujbVarArr[i];
                            if (ujbVar2 != null) {
                                if (i == intValue) {
                                    ujbVar2.d();
                                } else {
                                    ujbVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            }
            this.R = null;
            mu1Var.setLeftDrawable((Drawable) null);
            mu1Var.g(null, null);
            while (i < ujbVarArr.length) {
                ujb ujbVar3 = ujbVarArr[i];
                if (ujbVar3 != null) {
                    ujbVar3.e();
                }
                i++;
            }
        }
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
        zw1 zw1Var = this.K;
        if (zw1Var != null) {
            TLRPC.User j = zw1Var.j();
            TLRPC.Chat chat = zw1Var.e;
            if (zw1Var.j4 == 3) {
                long k7 = zw1Var.k7();
                if (k7 >= 0) {
                    user = zw1Var.getMessagesController().X1(Long.valueOf(k7));
                    chat = null;
                } else {
                    chat = zw1Var.getMessagesController().M0(Long.valueOf(-k7));
                    user = null;
                }
            } else {
                user = j;
            }
            ld0 ld0Var = this.M;
            za2 za2Var = this.e;
            if (user != null) {
                ld0Var.q(user);
                if (muc.B(user)) {
                    ld0Var.p = 0.8f;
                    ld0Var.f(12);
                    if (za2Var != null) {
                        za2Var.setAnimatedEmojiDrawable(null);
                        za2Var.m(null, null, ld0Var, user);
                    }
                } else if (muc.u(user)) {
                    ld0Var.p = 0.8f;
                    ld0Var.f(21);
                    if (za2Var != null) {
                        za2Var.setAnimatedEmojiDrawable(null);
                        za2Var.m(null, null, ld0Var, user);
                    }
                } else if (muc.D(user) && zw1Var.j4 == 3) {
                    ld0Var.p = 0.8f;
                    ld0Var.f(22);
                    if (za2Var != null) {
                        za2Var.setAnimatedEmojiDrawable(null);
                        za2Var.m(null, null, ld0Var, user);
                    }
                } else if (muc.D(user)) {
                    ld0Var.p = 0.8f;
                    ld0Var.f(1);
                    if (za2Var != null) {
                        za2Var.setAnimatedEmojiDrawable(null);
                        za2Var.m(null, null, ld0Var, user);
                    }
                } else {
                    ld0Var.p = 1.0f;
                    if (za2Var != null) {
                        za2Var.setAnimatedEmojiDrawable(null);
                        za2Var.a.U(user, ld0Var, null, true, 3, false);
                    }
                }
            } else if (dg2.p0(chat)) {
                long c = zw1Var.c();
                int i2 = this.N;
                if (dg2.A(i2, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User X1 = zw1Var.getMessagesController().X1(Long.valueOf(c));
                        ld0Var.q(X1);
                        za2Var.setAnimatedEmojiDrawable(null);
                        za2Var.g(X1, ld0Var);
                    } else {
                        TLRPC.Chat M0 = zw1Var.getMessagesController().M0(Long.valueOf(-c));
                        ld0Var.p(M0);
                        za2Var.setAnimatedEmojiDrawable(null);
                        za2Var.g(M0, ld0Var);
                    }
                } else {
                    za2Var.setAnimatedEmojiDrawable(null);
                    lw4.n(i2, chat, ld0Var, za2Var);
                }
                za2Var.setRoundRadius(cm.M(21.0f));
            } else if (chat != null) {
                ld0Var.p = 1.0f;
                ld0Var.p(chat);
                if (za2Var != null) {
                    za2Var.setAnimatedEmojiDrawable(null);
                    za2Var.g(chat, ld0Var);
                    if (chat.forum) {
                        if (ep7.s1(ztc.w0).O1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = cm.M(f);
                    } else {
                        M = cm.M(21.0f);
                    }
                    za2Var.setRoundRadius(M);
                }
            }
        }
    }

    public final pm c(long j) {
        if (j == 0) {
            return null;
        }
        pm pmVar = this.k0;
        pmVar.j(j, false);
        pmVar.k(Integer.valueOf(j6c.u0(j6c.ii, this.h0)));
        int M = cm.M(1.0f);
        pmVar.M = 0;
        pmVar.N = M;
        return pmVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
            }
        } else if (i == v18.n4) {
            mu1 mu1Var = this.h;
            if (mu1Var != null) {
                mu1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == v18.j3) {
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
                RectF rectF = cm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-cm.M(3.0f), -cm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - cm.O(0.33f), imageView.getScaleX() * cm.O(12.0f), j6c.ym);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * cm.O(7.66f), j6c.ym);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db2.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        mbc mbcVar = this.J;
        if (mbcVar != null) {
            boolean z2 = this.q0;
            if (i == 0 && !this.a0) {
                return;
            }
            fo0 fo0Var = this.a;
            if (!z2) {
                fo0Var.a(true, z);
                mbcVar.b(i);
                return;
            }
            fo0Var.a(false, z);
        }
    }

    public xf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public e0b getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        mu1 mu1Var = this.r;
        if (mu1Var != null) {
            return mu1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        mu1 mu1Var = this.r;
        if (mu1Var != null) {
            return mu1Var;
        }
        ko koVar = this.s;
        if (koVar != null) {
            return koVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public t3b getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        mu1 mu1Var = this.h;
        if (mu1Var != null) {
            f = Math.max(0.0f, mu1Var.getExactWidthIncludeDrawables());
        }
        mu1 mu1Var2 = this.r;
        if (mu1Var2 != null) {
            f = Math.max(f, mu1Var2.getExactWidthIncludeDrawables());
        }
        za2 za2Var = this.e;
        if (za2Var != null && za2Var.getVisibility() == 0) {
            M = cm.M(70.0f);
        } else {
            M = cm.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = m14.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232830).mutate();
                this.w0 = mutate;
                int i4 = j6c.ii;
                f6c f6cVar = this.h0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                m7c.x(this, mutate, i4, f6cVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232831).mutate();
                this.x0 = mutate2;
                m7c.x(this, mutate2, j6c.ji, this.h0, mode);
                this.h.j(new pq2(this.w0, this.x0));
                this.r0 = true;
                this.u0 = on6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof oaa) {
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
            if (!(this.h.getRightDrawable2() instanceof oaa) || ((oaa) this.h.getRightDrawable2()).f != i) {
                oaa oaaVar = new oaa(i);
                if (i == 2) {
                    i2 = j6c.j7;
                } else {
                    i2 = j6c.v8;
                }
                oaaVar.b(j6c.u0(i2, this.h0));
                this.h.j(oaaVar);
                if (i == 2) {
                    i3 = 2131744870;
                } else {
                    i3 = 2131745466;
                }
                this.u0 = on6.M0(i3, null);
                this.r0 = true;
            }
        }
        if (!z5 && gl3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.t0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof qm) && (((qm) this.h.getRightDrawable()).a instanceof rm)) {
                ((rm) ((qm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (gl3.f(emojiStatus) != 0) {
                this.j0.j(gl3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232321).mutate();
                this.v0 = mutate3;
                m7c.x(this, mutate3, j6c.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(j6c.u0(j6c.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = on6.M0(2131754797, null);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        mu1 mu1Var = this.h;
        m7c.q(mu1Var);
        mu1 mu1Var2 = this.r;
        m7c.q(mu1Var2);
        mu1Var.setTextColor(i);
        mu1Var2.setTextColor(i2);
        mu1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        mu1 mu1Var = this.h;
        mu1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = on6.M0(2131747507, null);
            } else {
                this.u0 = null;
            }
            mu1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        ld0 ld0Var = this.M;
        ld0Var.q(user);
        boolean B = muc.B(user);
        za2 za2Var = this.e;
        if (B) {
            ld0Var.f(12);
            ld0Var.p = 0.8f;
            if (za2Var != null) {
                za2Var.m(null, null, ld0Var, user);
            }
        } else if (muc.u(user)) {
            ld0Var.f(21);
            ld0Var.p = 0.8f;
            if (za2Var != null) {
                za2Var.m(null, null, ld0Var, user);
            }
        } else if (muc.D(user) && !z) {
            ld0Var.f(1);
            ld0Var.p = 0.8f;
            if (za2Var != null) {
                za2Var.m(null, null, ld0Var, user);
            }
        } else {
            ld0Var.p = 1.0f;
            if (za2Var != null) {
                za2Var.g(user, ld0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.c0;
        if (i == 2) {
            str = on6.M0(2131742730, null);
        } else if (i == 1) {
            str = on6.M0(2131751768, null);
        } else if (i == 5) {
            str = on6.M0(2131743332, null);
        } else if (i == 4) {
            str = on6.M0(2131751766, null);
        } else {
            str = null;
        }
        f6c f6cVar = this.h0;
        ko koVar = this.s;
        mu1 mu1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (mu1Var != null) {
                    mu1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        mu1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            m7c.W(mu1Var, i2, f6cVar);
                            mu1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (koVar != null) {
                    koVar.c(charSequence, !on6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        koVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            m7c.U(koVar, i3, f6cVar);
                            koVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (mu1Var != null) {
            if (this.d0 == null) {
                this.d0 = mu1Var.getText();
            }
            mu1Var.k(str);
            Integer num3 = this.f0;
            if (num3 != null) {
                mu1Var.setTextColor(num3.intValue());
            } else {
                int i4 = j6c.v8;
                m7c.W(mu1Var, i4, f6cVar);
                mu1Var.setTag(Integer.valueOf(i4));
            }
        } else if (koVar != null) {
            if (this.d0 == null) {
                this.d0 = koVar.getText();
            }
            koVar.c(str, !on6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                koVar.setTextColor(num4.intValue());
            } else {
                int i5 = j6c.v8;
                m7c.U(koVar, i5, f6cVar);
                koVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        zw1 zw1Var = this.K;
        if (zw1Var != null) {
            this.b0 = 0;
            TLRPC.ChatFull chatFull = zw1Var.v8;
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
                    TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == ztc.h(i).e()) && X1.status.expires > 10000)) {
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
        ArrayList l;
        int i8;
        int i9;
        f6c f6cVar = this.h0;
        boolean[] zArr2 = this.V;
        ko koVar = this.s;
        mu1 mu1Var = this.r;
        mu1 mu1Var2 = this.h;
        int i10 = this.N;
        zw1 zw1Var = this.K;
        if (zw1Var != null) {
            if (zw1Var.j4 == 6) {
                String str = zw1Var.h4.link;
                r61[] r61VarArr = r61.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User j = zw1Var.j();
            TLRPC.Chat chat = zw1Var.e;
            if (muc.D(j) && zw1Var.j4 == 0 && zw1Var.getMessagesController().F1().c() >= 3 && (this.y0 || ep7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((muc.D(j) && !z2) || muc.B(j) || ((j != null && j.id == 489000) || ((i = zw1Var.j4) != 0 && i != 8))) && zw1Var.j4 != 3) {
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
                    ep7.e1().edit().putInt("savedmsgschatshint", ep7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence C1 = ep7.s1(i10).C1(zw1Var.a(), zw1Var.v4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (C1 != null && C1.length() != 0 && (!dg2.T(chat) || chat.megagroup)) {
                if (zw1Var.n8() && mu1Var2.getTag() != null) {
                    mu1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(mu1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.U.addListener(new cb2(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        mu1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = ep7.s1(i10).D1(zw1Var.a(), zw1Var.v4);
                if (D1 != null && D1.intValue() == 5) {
                    charSequence = m14.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = C1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (zw1Var.n8() && !zw1Var.A4) {
                if (mu1Var2.getTag() == null) {
                    mu1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.U;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.U = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(mu1Var2, property2, cm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.U.addListener(new cb2(this, (byte) 0));
                        this.U.setDuration(180L);
                        this.U.start();
                        return;
                    }
                    mu1Var2.setTranslationY(cm.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i11 = zw1Var.j4;
                if (i11 == 8) {
                    if (zw1Var.l4) {
                        charSequence = on6.M0(2131752178, null);
                        z4 = false;
                    } else {
                        if (zw1Var.c() == 0) {
                            khc khcVar = zw1Var.getMessagesController().m4;
                            long j2 = -zw1Var.a();
                            if (khcVar.e(j2) && (l = khcVar.l(j2)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = on6.H(',', "Chats", i7);
                            } else {
                                G = on6.M0(2131752178, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = ep7.s1(i10).m4.f(chat.id, zw1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = on6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = on6.a0(null, null, 2131743534, lw4.i(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i11 == 3) {
                        caa F1 = zw1Var.getMessagesController().F1();
                        long k7 = zw1Var.k7();
                        ArrayList arrayList = F1.j;
                        int i12 = 0;
                        while (true) {
                            if (i12 < arrayList.size()) {
                                baa baaVar = (baa) arrayList.get(i12);
                                if (baaVar.a == k7) {
                                    i5 = baaVar.e;
                                    break;
                                }
                                i12++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = on6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (zw1Var.A4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = ep7.s1(i10).m4.f(chat.id, zw1Var.c());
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
                                G = on6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = on6.a0(null, null, 2131743534, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = zw1Var.v8;
                            int i13 = this.b0;
                            if (dg2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i13 > 1) {
                                            G = ny6.m(on6.G(i2, "Members", new Object[0]), ", ", on6.G(Math.min(i13, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = on6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean D12 = cm.D1();
                                        int i14 = chatFull.participants_count;
                                        if (D12) {
                                            iArr[0] = i14;
                                            S = String.valueOf(i14);
                                        } else {
                                            S = on6.S(iArr, i14);
                                        }
                                        if (chat.megagroup) {
                                            G = on6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = on6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = on6.M0(2131748461, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = on6.M0(2131748324, null).toLowerCase();
                                    } else if (dg2.t0(chat)) {
                                        G = on6.M0(2131748320, null).toLowerCase();
                                    } else {
                                        G = on6.M0(2131748323, null).toLowerCase();
                                    }
                                } else if (dg2.t0(chat)) {
                                    G = on6.M0(2131752282, null).toLowerCase();
                                } else {
                                    G = on6.M0(2131752293, null).toLowerCase();
                                }
                            } else if (dg2.k0(chat)) {
                                G = on6.M0(2131742248, null);
                            } else if (dg2.l0(chat)) {
                                G = on6.M0(2131742254, null);
                            } else {
                                int i15 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i15 = chatParticipants.participants.size();
                                }
                                if (i13 > 1 && i15 != 0) {
                                    G = ny6.m(on6.G(i15, "Members", new Object[0]), ", ", on6.G(i13, "OnlineCount", new Object[0]));
                                } else {
                                    G = on6.G(i15, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (j != null) {
                                TLRPC.User X1 = ep7.s1(i10).X1(Long.valueOf(j.id));
                                if (X1 != null) {
                                    j = X1;
                                }
                                if (!muc.B(j)) {
                                    long j3 = j.id;
                                    if (j3 != 489000) {
                                        if (j3 == ztc.h(i10).e()) {
                                            charSequence = z5 ? cm.G2(on6.M0(2131745496, null), false) : on6.M0(2131752148, null);
                                        } else {
                                            long j4 = j.id;
                                            if (j4 != 333000 && j4 != 777000 && j4 != 42777) {
                                                if (ep7.K2(j)) {
                                                    charSequence = on6.M0(2131743845, null);
                                                } else if (j.bot) {
                                                    int i16 = j.bot_active_users;
                                                    charSequence = i16 != 0 ? on6.H(',', "BotUsers", i16) : muc.e(j);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.i0) {
                                                        zArr = this.W;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = on6.d0(i10, j, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = on6.M0(2131745159, null);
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
                i8 = j6c.ja;
            } else {
                i8 = j6c.v8;
            }
            this.e0 = i8;
            if (this.d0 == null) {
                if (mu1Var != null) {
                    mu1Var.k(charSequence);
                    Integer num = this.f0;
                    if (num == null) {
                        m7c.W(mu1Var, this.e0, f6cVar);
                        mu1Var.setTag(Integer.valueOf(this.e0));
                    } else {
                        mu1Var.setTextColor(num.intValue());
                    }
                } else {
                    koVar.c(charSequence, z, true);
                    Integer num2 = this.f0;
                    if (num2 == null) {
                        m7c.U(koVar, this.e0, f6cVar);
                        koVar.setTag(Integer.valueOf(this.e0));
                    } else {
                        koVar.setTextColor(num2.intValue());
                    }
                }
            } else {
                this.d0 = charSequence;
            }
            a aVar = this.D0;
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
        zw1 zw1Var = this.K;
        if (zw1Var != null) {
            int i = this.N;
            v18.f(i).b(this, v18.V1);
            v18.e().b(this, v18.n4);
            if (zw1Var.j4 == 3) {
                v18.f(i).b(this, v18.j3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        pm pmVar = this.j0;
        if (pmVar != null) {
            pmVar.a();
        }
        pm pmVar2 = this.k0;
        if (pmVar2 != null) {
            pmVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zw1 zw1Var = this.K;
        if (zw1Var != null) {
            int i = this.N;
            v18.f(i).n(this, v18.V1);
            v18.e().n(this, v18.n4);
            if (zw1Var.j4 == 3) {
                v18.f(i).n(this, v18.j3);
            }
        }
        pm pmVar = this.j0;
        if (pmVar != null) {
            pmVar.b();
        }
        pm pmVar2 = this.k0;
        if (pmVar2 != null) {
            pmVar2.b();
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
        mu1 mu1Var = this.r;
        if (mu1Var != null) {
            sb.append(mu1Var.getText());
        } else {
            ko koVar = this.s;
            if (koVar != null) {
                sb.append(koVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, on6.M0(2131747392, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        za2 za2Var = this.e;
        int measuredHeight = ((currentActionBarHeight - za2Var.getMeasuredHeight()) - 2) / 2;
        if (this.O) {
            i5 = cm.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.p0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = cm.M(f) + i6;
        int i7 = this.P + 1;
        int i8 = i6 + 1;
        za2Var.layout(i7, i8, za2Var.getMeasuredWidth() + i7, za2Var.getMeasuredHeight() + i8);
        int i9 = this.P;
        int visibility = za2Var.getVisibility();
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
        int M2 = i9 + cm.M(f2) + this.Q;
        t3b t3bVar = (t3b) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        mu1 mu1Var = this.h;
        if (visibility2 != 8) {
            mu1Var.layout(M2, (cm.M(1.66f) + i6) - mu1Var.getPaddingTop(), mu1Var.getMeasuredWidth() + M2, mu1Var.getPaddingBottom() + ((cm.M(1.66f) + (mu1Var.getTextHeight() + i6)) - mu1Var.getPaddingTop()));
            if (t3bVar != null) {
                t3bVar.layout(M2, cm.M(1.66f) + i6, t3bVar.getMeasuredWidth() + M2, cm.M(1.66f) + t3bVar.getTextHeight() + i6);
            }
        } else {
            mu1Var.layout(M2, (cm.M(11.0f) + i6) - mu1Var.getPaddingTop(), mu1Var.getMeasuredWidth() + M2, mu1Var.getPaddingBottom() + ((cm.M(11.0f) + (mu1Var.getTextHeight() + i6)) - mu1Var.getPaddingTop()));
            if (t3bVar != null) {
                t3bVar.layout(M2, cm.M(10.0f) + i6, t3bVar.getMeasuredWidth() + M2, cm.M(10.0f) + t3bVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(cm.M(29.0f) + this.P, cm.M(27.33f) + i6, imageView.getMeasuredWidth() + cm.M(29.0f) + this.P, imageView.getMeasuredHeight() + cm.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(cm.M(19.333f) + this.P, i6 - cm.M(8.0f), imageView2.getMeasuredWidth() + cm.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (i6 - cm.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(cm.M(28.0f) + this.P, cm.M(24.0f) + i6, imageView3.getMeasuredWidth() + cm.M(28.0f) + this.P, imageView3.getMeasuredHeight() + cm.M(24.0f) + i6);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(cm.M(28.0f) + this.P, cm.M(24.0f) + i6, imageView4.getMeasuredWidth() + cm.M(28.0f) + this.P, imageView4.getMeasuredHeight() + cm.M(24.0f) + i6);
        }
        mu1 mu1Var2 = this.r;
        if (mu1Var2 != null) {
            mu1Var2.layout(M2, M, mu1Var2.getMeasuredWidth() + M2, mu1Var2.getTextHeight() + M);
        } else {
            ko koVar = this.s;
            if (koVar != null) {
                koVar.layout(M2, M, koVar.getMeasuredWidth() + M2, koVar.getTextHeight() + M);
            }
        }
        t3b t3bVar2 = (t3b) this.w.get();
        if (t3bVar2 != null) {
            t3bVar2.layout(M2, M, t3bVar2.getMeasuredWidth() + M2, t3bVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        za2 za2Var = this.e;
        int i4 = 0;
        if (za2Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - cm.M(i3 + 16);
        float f3 = this.d;
        za2Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), Integer.MIN_VALUE);
        mu1 mu1Var = this.h;
        mu1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        ko koVar = this.s;
        mu1 mu1Var2 = this.r;
        if (mu1Var2 != null) {
            mu1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), Integer.MIN_VALUE));
        } else if (koVar != null) {
            koVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(cm.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(cm.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.S;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.T = i5;
            View view = (t3b) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            t3b t3bVar = new t3b(getContext());
            atomicReference.set(t3bVar);
            int i6 = j6c.u8;
            f6c f6cVar = this.h0;
            m7c.W(t3bVar, i6, f6cVar);
            if (this.p0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            t3bVar.setTextSizePx(cm.M(f));
            t3bVar.setGravity(3);
            t3bVar.setTypeface(cm.o());
            t3bVar.setLeftDrawableTopPadding(-cm.M(1.3f));
            t3bVar.i(mu1Var.getRightDrawable());
            t3bVar.j(mu1Var.getRightDrawable2());
            t3bVar.setRightDrawableOutside(mu1Var.getRightDrawableOutside());
            t3bVar.setLeftDrawable(mu1Var.getLeftDrawable());
            t3bVar.l(mu1Var.getText(), false);
            ViewPropertyAnimator duration = t3bVar.animate().alpha(0.0f).setDuration(350L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).withEndAction(new va2(this, (byte) 0)).start();
            addView(t3bVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (t3b) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            t3b t3bVar2 = new t3b(getContext());
            atomicReference2.set(t3bVar2);
            int i7 = j6c.v8;
            m7c.W(t3bVar2, i7, f6cVar);
            t3bVar2.setTag(Integer.valueOf(i7));
            if (this.p0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            t3bVar2.setTextSizePx(cm.M(f2));
            t3bVar2.setGravity(3);
            if (mu1Var2 != null) {
                t3bVar2.l(mu1Var2.getText(), false);
            } else if (koVar != null) {
                t3bVar2.l(koVar.getText(), false);
            }
            t3bVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).withEndAction(new va2(this, (byte) 1)).start();
            addView(t3bVar2);
            setClipChildren(false);
        }
        t3b t3bVar3 = (t3b) atomicReference.get();
        if (t3bVar3 != null) {
            int i8 = this.T;
            if (za2Var.getVisibility() == 0) {
                i4 = 54;
            }
            t3bVar3.measure(wz8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), Integer.MIN_VALUE));
        }
        this.S = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        v61 v61Var = this.l0;
        va2 va2Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            v61Var.c(true);
            cm.r(va2Var);
            cm.g3(va2Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            v61Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            cm.r(va2Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        ld0 ld0Var = this.M;
        ld0Var.p(chat);
        za2 za2Var = this.e;
        if (za2Var != null) {
            za2Var.g(chat, ld0Var);
            if (dg2.c0(chat)) {
                if (chat != null && ep7.s1(ztc.w0).O1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            za2Var.setRoundRadius(cm.M(f));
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
            mu1 mu1Var = this.r;
            if (mu1Var != null) {
                mu1Var.k(charSequence);
            } else {
                ko koVar = this.s;
                if (koVar != null) {
                    koVar.setText(charSequence);
                }
            }
        } else {
            this.d0 = charSequence;
        }
        a aVar = this.D0;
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
        ujb ujbVar = this.R;
        f6c f6cVar = this.h0;
        if (ujbVar != null) {
            ujbVar.b(j6c.u0(j6c.ja, f6cVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = j6c.u0(j6c.ii, f6cVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        pm pmVar = this.k0;
        if (pmVar != null) {
            pmVar.k(Integer.valueOf(j6c.u0(j6c.ii, f6cVar)));
        }
        pm pmVar2 = this.j0;
        if (pmVar2 != null) {
            pmVar2.k(Integer.valueOf(j6c.u0(j6c.ii, f6cVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = j6c.u0(j6c.ii, f6cVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = j6c.u0(j6c.ji, f6cVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        mu1 mu1Var = this.h;
        if (mu1Var != null) {
            try {
                if (mu1Var.getRightDrawable2() instanceof oaa) {
                    oaa oaaVar = (oaa) mu1Var.getRightDrawable2();
                    if (oaaVar.f == 2) {
                        i = j6c.j7;
                    } else {
                        i = j6c.v8;
                    }
                    oaaVar.b(j6c.u0(i, f6cVar));
                }
            } catch (Exception e) {
                pj4.g(e, true);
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
    public final void z0(float f, int i) {
    }
}
