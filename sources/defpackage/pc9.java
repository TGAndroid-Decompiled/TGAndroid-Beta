package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class pc9 extends ai0 implements a38, hrd {
    public eod A0;
    public Paint B0;
    public final p71 C0;
    public final RectF D0;
    public final wk2 E0;
    public boolean F0;
    public qhe G0;
    public TLRPC.Chat H;
    public jhe H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public yz2 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final p71 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public eod P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public z19 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public xd1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public vo8 f;
    public int f0;
    public boolean g0;
    public CharSequence h;
    public int h0;
    public final int i0;
    public int j0;
    public int k0;
    public StaticLayout l0;
    public boolean[] m0;
    public final ImageReceiver n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public final go q0;
    public final je0 r;
    public boolean r0;
    public CharSequence s;
    public long s0;
    public boolean t0;
    public int u0;
    public StaticLayout v0;
    public final krd w;
    public final nn w0;
    public TLRPC.TL_sponsoredPeer x;
    public final nn x0;
    public TLRPC.User y;
    public final aqb y0;
    public final RectF z0;

    public pc9(Context context, krd krdVar) {
        super(context);
        this.Q = mfe.w0;
        this.i0 = an.M(19.0f);
        this.q0 = new go(this, 0L, 350L, d93.h);
        this.y0 = new aqb(null, false);
        this.z0 = new RectF();
        this.C0 = new p71(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new p71(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = qsd.b;
        this.w = krdVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.p0(an.M(23.0f));
        this.r = new je0((krd) null);
        wk2 wk2Var = new wk2(21, krdVar, context);
        this.E0 = wk2Var;
        wk2Var.b(-1, ord.X5, ord.e7);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(3);
        addView(wk2Var);
        nn nnVar = new nn(an.M(20.0f), this);
        this.w0 = nnVar;
        nnVar.setCallback(this);
        nn nnVar2 = new nn(an.M(20.0f), this);
        this.x0 = nnVar2;
        nnVar2.setCallback(this);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.t9));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.T8));
        hashSet.add(Integer.valueOf(ord.R8));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.j6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            invalidate();
        } else if (i == e38.o3) {
            TLRPC.User user = this.y;
            TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            int i3 = this.Q;
            if (user != null) {
                if (this.p0) {
                    requirementtocontactpaidmessages = kq7.w1(i3).T2(this.y.id);
                }
            } else {
                TLRPC.Chat chat = this.H;
                if (chat != null) {
                    if (chat.send_paid_messages_stars != 0) {
                        TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages2 = new TL_account.requirementToContactPaidMessages();
                        requirementtocontactpaidmessages2.stars_amount = chat.send_paid_messages_stars;
                        requirementtocontactpaidmessages = requirementtocontactpaidmessages2;
                    }
                } else {
                    yz2 yz2Var = this.J;
                    if (yz2Var != null) {
                        if (this.p0 && yz2Var.m != null) {
                            requirementtocontactpaidmessages = kq7.w1(i3).T2(this.J.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = requirementtocontactpaidmessages instanceof TL_account.requirementToContactPremium;
            if (this.r0 != z || this.s0 != dm3.j(requirementtocontactpaidmessages)) {
                this.r0 = z;
                this.s0 = dm3.j(requirementtocontactpaidmessages);
                invalidate();
            }
        }
    }

    public TLRPC.Chat getChat() {
        return this.H;
    }

    public long getDialogId() {
        return this.K;
    }

    public TLRPC.User getUser() {
        return this.y;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.H();
        e38.e().b(this, e38.r4);
        if (this.p0) {
            e38.e().b(this, e38.o3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        e38.e().n(this, e38.r4);
        if (this.p0) {
            e38.e().n(this, e38.o3);
        }
        this.x0.b();
        this.w0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc9.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.n0) {
            sb.append(", ");
            sb.append(qo6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        wk2 wk2Var = this.E0;
        if (wk2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(wk2Var.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        if (this.y != null || this.H != null || this.I != null || this.J != null) {
            wk2 wk2Var = this.E0;
            if (wk2Var != null) {
                if (qo6.a0) {
                    M = (i3 - i) - an.M(42.0f);
                } else {
                    M = an.M(42.0f);
                }
                int M2 = an.M(36.0f);
                wk2Var.layout(M, M2, wk2Var.getMeasuredWidth() + M, wk2Var.getMeasuredHeight() + M2);
            }
            if (z) {
                r();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        wk2 wk2Var = this.E0;
        if (wk2Var != null) {
            wk2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), 1073741824));
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.Q0) {
            M = an.M(56.0f);
        } else {
            M = an.M(60.0f) + (this.P ? 1 : 0);
        }
        setMeasuredDimension(size, M);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void r() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc9.r():void");
    }

    public final void s(boolean z, boolean z2) {
        wk2 wk2Var = this.E0;
        if (wk2Var == null) {
            return;
        }
        wk2Var.a(z, z2);
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.x = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(jhe jheVar) {
        this.H0 = jheVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        eod eodVar = this.P0;
        if (eodVar == null) {
            eodVar = new eod(qo6.M0(2131752966, null), 14.0f, an.o());
            this.P0 = eodVar;
        }
        if (z) {
            i = an.M(30.0f) + ((int) eodVar.c);
        } else {
            i = 0;
        }
        if (qo6.a0) {
            i2 = i;
            i = 0;
        } else {
            i2 = 0;
        }
        setPadding(i2, 0, i, 0);
        this.t0 = z;
        this.M0.c(false);
    }

    public void setRectangularAvatar(boolean z) {
        this.R0 = z;
    }

    public void setSubLabel(CharSequence charSequence) {
        this.s = charSequence;
        u(0);
    }

    public final void t(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        boolean z3;
        this.h = charSequence;
        boolean z4 = obj instanceof TLRPC.User;
        int i = this.Q;
        TL_account.RequirementToContact requirementToContact = null;
        TL_account.RequirementToContact requirementToContact2 = null;
        TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
        requirementToContact = null;
        if (z4) {
            this.y = (TLRPC.User) obj;
            this.H = null;
            this.J = null;
            if (this.p0) {
                requirementToContact2 = kq7.w1(i).T2(this.y.id);
            }
            this.r0 = requirementToContact2 instanceof TL_account.requirementToContactPremium;
            this.s0 = dm3.j(requirementToContact2);
            if (this.F0 && this.y.bot_has_main_app) {
                z3 = true;
            } else {
                z3 = false;
            }
            setOpenBotButton(z3);
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            this.H = chat;
            this.y = null;
            this.J = null;
            if (chat.send_paid_messages_stars != 0) {
                requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
            }
            this.r0 = false;
            this.s0 = dm3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof yz2) {
            yz2 yz2Var = (yz2) obj;
            this.J = yz2Var;
            this.H = null;
            this.y = null;
            if (this.p0 && yz2Var.m != null) {
                requirementToContact = kq7.w1(i).T2(this.J.m.id);
            }
            this.r0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.s0 = dm3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.I = encryptedChat;
        this.s = charSequence2;
        this.g0 = z;
        this.O = z2;
        u(0);
    }

    public final void u(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc9.u(int):void");
    }

    @Override
    public final void updateColors() {
        int i = this.U0;
        int i2 = qsd.b;
        if (i != i2) {
            this.U0 = i2;
            try {
                u(0);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } else if (this.T != null && getMeasuredWidth() > 0) {
            r();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.x0 != drawable && this.w0 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        long j;
        boolean z3 = qo6.a0;
        nn nnVar = this.x0;
        nnVar.a = z3;
        int i = this.Q;
        krd krdVar = this.w;
        if (user != null && this.I == null && !this.O && kq7.w1(i).v2(user.id)) {
            nnVar.g(null, z2);
            nnVar.k(Integer.valueOf(ord.u0(ord.t9, krdVar)));
        } else {
            if (this.L0) {
                if (z) {
                    nnVar.g(new kr2(ord.c1, ord.g1, 0, 0), z2);
                    nnVar.k(null);
                } else if (user != null && !this.O && dm3.f(user.emoji_status) != 0) {
                    nnVar.j(dm3.f(user.emoji_status), z2);
                    nnVar.k(Integer.valueOf(ord.u0(ord.t9, krdVar)));
                }
            }
            if (this.L0 && chat != null && !this.O && dm3.f(chat.emoji_status) != 0) {
                nnVar.j(dm3.f(chat.emoji_status), z2);
                nnVar.k(Integer.valueOf(ord.u0(ord.t9, krdVar)));
            } else {
                if (this.L0 && user != null && !this.O) {
                    kq7.w1(i);
                    if (kq7.J2(user)) {
                        nnVar.g(a29.d().e, z2);
                        nnVar.k(Integer.valueOf(ord.u0(ord.t9, krdVar)));
                    }
                }
                nnVar.g(null, z2);
                nnVar.k(Integer.valueOf(ord.u0(ord.t9, krdVar)));
            }
        }
        if (user != null) {
            j = dm3.c(user);
        } else if (chat != null) {
            j = dm3.c(chat);
        } else {
            j = 0;
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        nn nnVar2 = this.w0;
        if (i2 != 0 && !this.O) {
            nnVar2.j(j, z2);
        } else {
            nnVar2.g(null, z2);
        }
        nnVar2.k(Integer.valueOf(ord.u0(ord.t9, krdVar)));
    }
}
