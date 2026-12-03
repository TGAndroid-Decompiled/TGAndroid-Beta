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
public class t92 extends FrameLayout implements sa4, zr7, otb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final oyb G;
    public final bw1 H;
    public final v7b[] I;
    public final oc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public v7b O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final cn0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final loa d0;
    public final p92 e;
    public final rtb e0;
    public final boolean f;
    public boolean f0;
    public final bm g0;
    public final ot1 h;
    public final bm h0;
    public final t51 i0;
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
    public final un s;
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

    public t92(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.rtb r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t92.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, rtb):void");
    }

    private void setTypingAnimation(boolean z) {
        bw1 bw1Var = this.H;
        ot1 ot1Var = this.r;
        if (ot1Var != null) {
            int i = 0;
            v7b[] v7bVarArr = this.I;
            if (z) {
                try {
                    int intValue = yg7.s1(this.K).D1(bw1Var.a(), bw1Var.s4).intValue();
                    v7b v7bVar = v7bVarArr[intValue];
                    if (v7bVar != null) {
                        rtb rtbVar = this.e0;
                        if (intValue == 5) {
                            ot1Var.g(v7bVar, "**oo**");
                            v7bVarArr[intValue].b(wtb.v0(wtb.pa, rtbVar));
                            ot1Var.setLeftDrawable((Drawable) null);
                        } else {
                            ot1Var.g(null, null);
                            v7bVarArr[intValue].b(wtb.v0(wtb.pa, rtbVar));
                            ot1Var.setLeftDrawable(v7bVarArr[intValue]);
                        }
                        this.O = v7bVarArr[intValue];
                        while (i < v7bVarArr.length) {
                            v7b v7bVar2 = v7bVarArr[i];
                            if (v7bVar2 != null) {
                                if (i == intValue) {
                                    v7bVar2.d();
                                } else {
                                    v7bVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            }
            this.O = null;
            ot1Var.setLeftDrawable((Drawable) null);
            ot1Var.g(null, null);
            while (i < v7bVarArr.length) {
                v7b v7bVar3 = v7bVarArr[i];
                if (v7bVar3 != null) {
                    v7bVar3.e();
                }
                i++;
            }
        }
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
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
            TLRPC.User i2 = bw1Var.i();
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
                user = i2;
            }
            oc0 oc0Var = this.J;
            p92 p92Var = this.e;
            if (user != null) {
                oc0Var.q(user);
                if (lhc.B(user)) {
                    oc0Var.p = 0.8f;
                    oc0Var.f(12);
                    if (p92Var != null) {
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.n(null, null, oc0Var, user);
                    }
                } else if (lhc.u(user)) {
                    oc0Var.p = 0.8f;
                    oc0Var.f(21);
                    if (p92Var != null) {
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.n(null, null, oc0Var, user);
                    }
                } else if (lhc.D(user) && bw1Var.g4 == 3) {
                    oc0Var.p = 0.8f;
                    oc0Var.f(22);
                    if (p92Var != null) {
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.n(null, null, oc0Var, user);
                    }
                } else if (lhc.D(user)) {
                    oc0Var.p = 0.8f;
                    oc0Var.f(1);
                    if (p92Var != null) {
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.n(null, null, oc0Var, user);
                    }
                } else {
                    oc0Var.p = 1.0f;
                    if (p92Var != null) {
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.a.V(user, oc0Var, null, true, 3, false);
                    }
                }
            } else if (ne2.p0(chat)) {
                long c = bw1Var.c();
                int i3 = this.K;
                if (ne2.A(i3, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User X1 = bw1Var.getMessagesController().X1(Long.valueOf(c));
                        oc0Var.q(X1);
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.g(X1, oc0Var);
                    } else {
                        TLRPC.Chat M0 = bw1Var.getMessagesController().M0(Long.valueOf(-c));
                        oc0Var.p(M0);
                        p92Var.setAnimatedEmojiDrawable(null);
                        p92Var.g(M0, oc0Var);
                    }
                } else {
                    p92Var.setAnimatedEmojiDrawable(null);
                    jr4.o(i3, chat, oc0Var, p92Var);
                }
                p92Var.setRoundRadius(ol.M(21.0f));
            } else if (chat != null) {
                oc0Var.p = 1.0f;
                oc0Var.p(chat);
                if (p92Var != null) {
                    p92Var.setAnimatedEmojiDrawable(null);
                    p92Var.g(chat, oc0Var);
                    if (chat.forum) {
                        if (yg7.s1(xgc.t0).O1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = ol.M(f);
                    } else {
                        M = ol.M(21.0f);
                    }
                    p92Var.setRoundRadius(M);
                }
            }
        }
    }

    public final bm c(long j) {
        if (j == 0) {
            return null;
        }
        bm bmVar = this.h0;
        bmVar.j(j, false);
        bmVar.k(Integer.valueOf(wtb.v0(wtb.qi, this.e0)));
        int M = ol.M(1.0f);
        bmVar.J = 0;
        bmVar.K = M;
        return bmVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.T1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == ds7.l4) {
            ot1 ot1Var = this.h;
            if (ot1Var != null) {
                ot1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == ds7.h3) {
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
                RectF rectF = ol.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-ol.M(3.0f), -ol.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - ol.O(0.33f), imageView.getScaleX() * ol.O(12.0f), wtb.Gm);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * ol.O(7.66f), wtb.Gm);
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
        oyb oybVar = this.G;
        if (oybVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            cn0 cn0Var = this.a;
            if (!z2) {
                cn0Var.a(true, z);
                oybVar.b(i);
                return;
            }
            cn0Var.a(false, z);
        }
    }

    public af0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public loa getSharedMediaPreloader() {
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
        un unVar = this.s;
        if (unVar != null) {
            return unVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public tra getTitleTextView() {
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
            M = ol.M(70.0f);
        } else {
            M = ol.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = sx3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232819).mutate();
                this.t0 = mutate;
                int i4 = wtb.qi;
                rtb rtbVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                uub.x(this, mutate, i4, rtbVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232820).mutate();
                this.u0 = mutate2;
                uub.x(this, mutate2, wtb.ri, this.e0, mode);
                this.h.j(new po2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = of6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof hz9) {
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
            if (!(this.h.getRightDrawable2() instanceof hz9) || ((hz9) this.h.getRightDrawable2()).f != i) {
                hz9 hz9Var = new hz9(i);
                if (i == 2) {
                    i2 = wtb.p7;
                } else {
                    i2 = wtb.B8;
                }
                hz9Var.b(wtb.v0(i2, this.e0));
                this.h.j(hz9Var);
                if (i == 2) {
                    i3 = 2131744987;
                } else {
                    i3 = 2131745577;
                }
                this.r0 = of6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && uh3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof cm) && (((cm) this.h.getRightDrawable()).a instanceof dm)) {
                ((dm) ((cm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (uh3.f(emojiStatus) != 0) {
                this.g0.j(uh3.f(emojiStatus), z6);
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
            this.q0 = of6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        ot1 ot1Var = this.h;
        uub.q(ot1Var);
        ot1 ot1Var2 = this.r;
        uub.q(ot1Var2);
        ot1Var.setTextColor(i);
        ot1Var2.setTextColor(i2);
        ot1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        ot1 ot1Var = this.h;
        ot1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = of6.M0(2131747615, null);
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
        oc0 oc0Var = this.J;
        oc0Var.q(user);
        boolean B = lhc.B(user);
        p92 p92Var = this.e;
        if (B) {
            oc0Var.f(12);
            oc0Var.p = 0.8f;
            if (p92Var != null) {
                p92Var.n(null, null, oc0Var, user);
            }
        } else if (lhc.u(user)) {
            oc0Var.f(21);
            oc0Var.p = 0.8f;
            if (p92Var != null) {
                p92Var.n(null, null, oc0Var, user);
            }
        } else if (lhc.D(user) && !z) {
            oc0Var.f(1);
            oc0Var.p = 0.8f;
            if (p92Var != null) {
                p92Var.n(null, null, oc0Var, user);
            }
        } else {
            oc0Var.p = 1.0f;
            if (p92Var != null) {
                p92Var.g(user, oc0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = of6.M0(2131742850, null);
        } else if (i == 1) {
            str = of6.M0(2131751766, null);
        } else if (i == 5) {
            str = of6.M0(2131743451, null);
        } else if (i == 4) {
            str = of6.M0(2131751764, null);
        } else {
            str = null;
        }
        rtb rtbVar = this.e0;
        un unVar = this.s;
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
                            uub.W(ot1Var, i2, rtbVar);
                            ot1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (unVar != null) {
                    unVar.c(charSequence, !of6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        unVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            uub.U(unVar, i3, rtbVar);
                            unVar.setTag(Integer.valueOf(this.b0));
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
                int i4 = wtb.B8;
                uub.W(ot1Var, i4, rtbVar);
                ot1Var.setTag(Integer.valueOf(i4));
            }
        } else if (unVar != null) {
            if (this.a0 == null) {
                this.a0 = unVar.getText();
            }
            unVar.c(str, !of6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                unVar.setTextColor(num4.intValue());
            } else {
                int i5 = wtb.B8;
                uub.U(unVar, i5, rtbVar);
                unVar.setTag(Integer.valueOf(i5));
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
                    TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == xgc.h(i).e()) && X1.status.expires > 10000)) {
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
        rtb rtbVar = this.e0;
        boolean[] zArr2 = this.S;
        un unVar = this.s;
        ot1 ot1Var = this.r;
        ot1 ot1Var2 = this.h;
        int i10 = this.K;
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            if (bw1Var.g4 == 6) {
                String str = bw1Var.e4.link;
                p51[] p51VarArr = p51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i11 = bw1Var.i();
            TLRPC.Chat chat = bw1Var.e;
            if (lhc.D(i11) && bw1Var.g4 == 0 && bw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || yg7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((lhc.D(i11) && !z2) || lhc.B(i11) || ((i11 != null && i11.id == 489000) || ((i = bw1Var.g4) != 0 && i != 8))) && bw1Var.g4 != 3) {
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
                    yg7.e1().edit().putInt("savedmsgschatshint", yg7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = yg7.s1(i10).C1(bw1Var.a(), bw1Var.s4, false);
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
                Integer D1 = yg7.s1(i10).D1(bw1Var.a(), bw1Var.s4);
                if (D1 != null && D1.intValue() == 5) {
                    charSequence = sx3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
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
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(ot1Var2, property2, ol.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new s92(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    ot1Var2.setTranslationY(ol.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i12 = bw1Var.g4;
                if (i12 == 8) {
                    if (bw1Var.i4) {
                        charSequence = of6.M0(2131752176, null);
                        z4 = false;
                    } else {
                        if (bw1Var.c() == 0) {
                            p4c p4cVar = bw1Var.getMessagesController().h4;
                            long j = -bw1Var.a();
                            if (p4cVar.e(j) && (l = p4cVar.l(j)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = of6.H(',', "Chats", i7);
                            } else {
                                G = of6.M0(2131752176, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = yg7.s1(i10).h4.f(chat.id, bw1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = of6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = of6.a0(null, null, 2131743653, jr4.j(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i12 == 3) {
                        wy9 F1 = bw1Var.getMessagesController().F1();
                        long e7 = bw1Var.e7();
                        ArrayList arrayList = F1.j;
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList.size()) {
                                vy9 vy9Var = (vy9) arrayList.get(i13);
                                if (vy9Var.a == e7) {
                                    i5 = vy9Var.e;
                                    break;
                                }
                                i13++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = of6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (bw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = yg7.s1(i10).h4.f(chat.id, bw1Var.c());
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
                                G = of6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = of6.a0(null, null, 2131743653, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = bw1Var.s8;
                            int i14 = this.V;
                            if (ne2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i14 > 1) {
                                            G = ig4.y(of6.G(i2, "Members", new Object[0]), ", ", of6.G(Math.min(i14, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = of6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean B1 = ol.B1();
                                        int i15 = chatFull.participants_count;
                                        if (B1) {
                                            iArr[0] = i15;
                                            S = String.valueOf(i15);
                                        } else {
                                            S = of6.S(iArr, i15);
                                        }
                                        if (chat.megagroup) {
                                            G = of6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = of6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = of6.M0(2131748522, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = of6.M0(2131748385, null).toLowerCase();
                                    } else if (ne2.t0(chat)) {
                                        G = of6.M0(2131748381, null).toLowerCase();
                                    } else {
                                        G = of6.M0(2131748384, null).toLowerCase();
                                    }
                                } else if (ne2.t0(chat)) {
                                    G = of6.M0(2131752280, null).toLowerCase();
                                } else {
                                    G = of6.M0(2131752291, null).toLowerCase();
                                }
                            } else if (ne2.k0(chat)) {
                                G = of6.M0(2131742373, null);
                            } else if (ne2.l0(chat)) {
                                G = of6.M0(2131742379, null);
                            } else {
                                int i16 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i16 = chatParticipants.participants.size();
                                }
                                if (i14 > 1 && i16 != 0) {
                                    G = ig4.y(of6.G(i16, "Members", new Object[0]), ", ", of6.G(i14, "OnlineCount", new Object[0]));
                                } else {
                                    G = of6.G(i16, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (i11 != null) {
                                TLRPC.User X1 = yg7.s1(i10).X1(Long.valueOf(i11.id));
                                if (X1 != null) {
                                    i11 = X1;
                                }
                                if (!lhc.B(i11)) {
                                    long j2 = i11.id;
                                    if (j2 != 489000) {
                                        if (j2 == xgc.h(i10).e()) {
                                            charSequence = z5 ? ol.E2(of6.M0(2131745607, null), false) : of6.M0(2131752146, null);
                                        } else {
                                            long j3 = i11.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (yg7.J2(i11)) {
                                                    charSequence = of6.M0(2131743964, null);
                                                } else if (i11.bot) {
                                                    int i17 = i11.bot_active_users;
                                                    charSequence = i17 != 0 ? of6.H(',', "BotUsers", i17) : lhc.e(i11);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = of6.d0(i10, i11, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = of6.M0(2131745276, null);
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
                if (ot1Var != null) {
                    ot1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        uub.W(ot1Var, this.b0, rtbVar);
                        ot1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        ot1Var.setTextColor(num.intValue());
                    }
                } else {
                    unVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        uub.U(unVar, this.b0, rtbVar);
                        unVar.setTag(Integer.valueOf(this.b0));
                    } else {
                        unVar.setTextColor(num2.intValue());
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
            ds7.f(i).b(this, ds7.T1);
            ds7.e().b(this, ds7.l4);
            if (bw1Var.g4 == 3) {
                ds7.f(i).b(this, ds7.h3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        bm bmVar = this.g0;
        if (bmVar != null) {
            bmVar.a();
        }
        bm bmVar2 = this.h0;
        if (bmVar2 != null) {
            bmVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw1 bw1Var = this.H;
        if (bw1Var != null) {
            int i = this.K;
            ds7.f(i).n(this, ds7.T1);
            ds7.e().n(this, ds7.l4);
            if (bw1Var.g4 == 3) {
                ds7.f(i).n(this, ds7.h3);
            }
        }
        bm bmVar = this.g0;
        if (bmVar != null) {
            bmVar.b();
        }
        bm bmVar2 = this.h0;
        if (bmVar2 != null) {
            bmVar2.b();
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
            un unVar = this.s;
            if (unVar != null) {
                sb.append(unVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, of6.M0(2131747500, null)));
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
            i5 = ol.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.m0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = ol.M(f) + i6;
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
        int M2 = i9 + ol.M(f2) + this.N;
        tra traVar = (tra) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        ot1 ot1Var = this.h;
        if (visibility2 != 8) {
            ot1Var.layout(M2, (ol.M(1.66f) + i6) - ot1Var.getPaddingTop(), ot1Var.getMeasuredWidth() + M2, ot1Var.getPaddingBottom() + ((ol.M(1.66f) + (ot1Var.getTextHeight() + i6)) - ot1Var.getPaddingTop()));
            if (traVar != null) {
                traVar.layout(M2, ol.M(1.66f) + i6, traVar.getMeasuredWidth() + M2, ol.M(1.66f) + traVar.getTextHeight() + i6);
            }
        } else {
            ot1Var.layout(M2, (ol.M(11.0f) + i6) - ot1Var.getPaddingTop(), ot1Var.getMeasuredWidth() + M2, ot1Var.getPaddingBottom() + ((ol.M(11.0f) + (ot1Var.getTextHeight() + i6)) - ot1Var.getPaddingTop()));
            if (traVar != null) {
                traVar.layout(M2, ol.M(10.0f) + i6, traVar.getMeasuredWidth() + M2, ol.M(10.0f) + traVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(ol.M(29.0f) + this.M, ol.M(27.33f) + i6, imageView.getMeasuredWidth() + ol.M(29.0f) + this.M, imageView.getMeasuredHeight() + ol.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(ol.M(19.333f) + this.M, i6 - ol.M(8.0f), imageView2.getMeasuredWidth() + ol.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (i6 - ol.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(ol.M(28.0f) + this.M, ol.M(24.0f) + i6, imageView3.getMeasuredWidth() + ol.M(28.0f) + this.M, imageView3.getMeasuredHeight() + ol.M(24.0f) + i6);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(ol.M(28.0f) + this.M, ol.M(24.0f) + i6, imageView4.getMeasuredWidth() + ol.M(28.0f) + this.M, imageView4.getMeasuredHeight() + ol.M(24.0f) + i6);
        }
        ot1 ot1Var2 = this.r;
        if (ot1Var2 != null) {
            ot1Var2.layout(M2, M, ot1Var2.getMeasuredWidth() + M2, ot1Var2.getTextHeight() + M);
        } else {
            un unVar = this.s;
            if (unVar != null) {
                unVar.layout(M2, M, unVar.getMeasuredWidth() + M2, unVar.getTextHeight() + M);
            }
        }
        tra traVar2 = (tra) this.w.get();
        if (traVar2 != null) {
            traVar2.layout(M2, M, traVar2.getMeasuredWidth() + M2, traVar2.getTextHeight() + M);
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
        int M = size - ol.M(i3 + 16);
        float f3 = this.d;
        p92Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), Integer.MIN_VALUE);
        ot1 ot1Var = this.h;
        ot1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        un unVar = this.s;
        ot1 ot1Var2 = this.r;
        if (ot1Var2 != null) {
            ot1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), Integer.MIN_VALUE));
        } else if (unVar != null) {
            unVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(ol.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(ol.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.P;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.Q = i5;
            View view = (tra) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            tra traVar = new tra(getContext());
            atomicReference.set(traVar);
            int i6 = wtb.A8;
            rtb rtbVar = this.e0;
            uub.W(traVar, i6, rtbVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            traVar.setTextSizePx(ol.M(f));
            traVar.setGravity(3);
            traVar.setTypeface(ol.o());
            traVar.setLeftDrawableTopPadding(-ol.M(1.3f));
            traVar.i(ot1Var.getRightDrawable());
            traVar.j(ot1Var.getRightDrawable2());
            traVar.setRightDrawableOutside(ot1Var.getRightDrawableOutside());
            traVar.setLeftDrawable(ot1Var.getLeftDrawable());
            traVar.l(ot1Var.getText(), false);
            ViewPropertyAnimator duration = traVar.animate().alpha(0.0f).setDuration(350L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).withEndAction(new l92(this, (byte) 0)).start();
            addView(traVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (tra) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            tra traVar2 = new tra(getContext());
            atomicReference2.set(traVar2);
            int i7 = wtb.B8;
            uub.W(traVar2, i7, rtbVar);
            traVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            traVar2.setTextSizePx(ol.M(f2));
            traVar2.setGravity(3);
            if (ot1Var2 != null) {
                traVar2.l(ot1Var2.getText(), false);
            } else if (unVar != null) {
                traVar2.l(unVar.getText(), false);
            }
            traVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).withEndAction(new l92(this, (byte) 1)).start();
            addView(traVar2);
            setClipChildren(false);
        }
        tra traVar3 = (tra) atomicReference.get();
        if (traVar3 != null) {
            int i8 = this.Q;
            if (p92Var.getVisibility() == 0) {
                i4 = 54;
            }
            traVar3.measure(np8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), Integer.MIN_VALUE));
        }
        this.P = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        t51 t51Var = this.i0;
        l92 l92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            t51Var.c(true);
            ol.r(l92Var);
            ol.e3(l92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            t51Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            ol.r(l92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        oc0 oc0Var = this.J;
        oc0Var.p(chat);
        p92 p92Var = this.e;
        if (p92Var != null) {
            p92Var.g(chat, oc0Var);
            if (ne2.c0(chat)) {
                if (chat != null && yg7.s1(xgc.t0).O1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            p92Var.setRoundRadius(ol.M(f));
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
                un unVar = this.s;
                if (unVar != null) {
                    unVar.setText(charSequence);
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
        v7b v7bVar = this.O;
        rtb rtbVar = this.e0;
        if (v7bVar != null) {
            v7bVar.b(wtb.v0(wtb.pa, rtbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int v0 = wtb.v0(wtb.qi, rtbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || v0 != this.y0) {
                this.y0 = v0;
                porterDuffColorFilter = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        bm bmVar = this.h0;
        if (bmVar != null) {
            bmVar.k(Integer.valueOf(wtb.v0(wtb.qi, rtbVar)));
        }
        bm bmVar2 = this.g0;
        if (bmVar2 != null) {
            bmVar2.k(Integer.valueOf(wtb.v0(wtb.qi, rtbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int v02 = wtb.v0(wtb.qi, rtbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || v02 != this.y0) {
                this.y0 = v02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int v03 = wtb.v0(wtb.ri, rtbVar);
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
                if (ot1Var.getRightDrawable2() instanceof hz9) {
                    hz9 hz9Var = (hz9) ot1Var.getRightDrawable2();
                    if (hz9Var.f == 2) {
                        i = wtb.p7;
                    } else {
                        i = wtb.B8;
                    }
                    hz9Var.b(wtb.v0(i, rtbVar));
                }
            } catch (Exception e) {
                ue4.g(e, true);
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
