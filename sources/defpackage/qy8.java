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
public final class qy8 extends jf0 implements hq7, qrb {
    public final w41 A0;
    public final RectF B0;
    public final yg2 C0;
    public boolean D0;
    public TLRPC.User E;
    public ngc E0;
    public TLRPC.Chat F;
    public ggc F0;
    public TLRPC.EncryptedChat G;
    public boolean G0;
    public tv2 H;
    public TextPaint H0;
    public long I;
    public TextPaint I0;
    public String J;
    public boolean J0;
    public int K;
    public final w41 K0;
    public TLRPC.FileLocation L;
    public final Paint L0;
    public boolean M;
    public final RectF M0;
    public boolean N;
    public mob N0;
    public final int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public lo8 Q0;
    public StaticLayout R;
    public Drawable R0;
    public boolean S;
    public int S0;
    public int T;
    public int U;
    public int V;
    public bb1 W;
    public StaticLayout a0;
    public int b0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f;
    public int f0;
    public final int g0;
    public jb8 h;
    public int h0;
    public int i0;
    public StaticLayout j0;
    public boolean[] k0;
    public boolean l0;
    public boolean m0;
    public CharSequence n;
    public boolean n0;
    public final mm o0;
    public boolean p0;
    public long q0;
    public final ImageReceiver r;
    public boolean r0;
    public final rb0 s;
    public int s0;
    public StaticLayout t0;
    public final ul u0;
    public final ul v0;
    public CharSequence w;
    public final mab w0;
    public final trb x;
    public final RectF x0;
    public TLRPC.TL_sponsoredPeer y;
    public mob y0;
    public Paint z0;

    public qy8(Context context, trb trbVar) {
        super(context);
        this.O = wec.t0;
        this.g0 = hl.M(19.0f);
        this.o0 = new mm(this, 0L, 350L, v43.h);
        this.w0 = new mab(null, false);
        this.x0 = new RectF();
        this.A0 = new w41(this);
        this.B0 = new RectF();
        this.J0 = true;
        this.K0 = new w41(this);
        this.L0 = new Paint(1);
        this.M0 = new RectF();
        this.S0 = vsb.b;
        this.x = trbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.q0(hl.M(23.0f));
        this.s = new rb0((trb) null);
        yg2 yg2Var = new yg2(21, trbVar, context);
        this.C0 = yg2Var;
        yg2Var.b(-1, xrb.d6, xrb.k7);
        yg2Var.setDrawUnchecked(false);
        yg2Var.setDrawBackgroundAsArc(3);
        addView(yg2Var);
        ul ulVar = new ul(hl.M(20.0f), this);
        this.u0 = ulVar;
        ulVar.setCallback(this);
        ul ulVar2 = new ul(hl.M(20.0f), this);
        this.v0 = ulVar2;
        ulVar2.setCallback(this);
    }

    public final void C(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy8.C(int):void");
    }

    public final void D(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        long j;
        boolean z3 = xd6.a0;
        ul ulVar = this.v0;
        ulVar.a = z3;
        int i = this.O;
        trb trbVar = this.x;
        if (user != null && this.G == null && !this.M && ef7.s1(i).r2(user.id)) {
            ulVar.g(null, z2);
            ulVar.k(Integer.valueOf(xrb.v0(xrb.z9, trbVar)));
        } else {
            if (this.J0) {
                if (z) {
                    ulVar.g(new jn2(xrb.e1, xrb.i1, 0, 0), z2);
                    ulVar.k(null);
                } else if (user != null && !this.M && ig3.f(user.emoji_status) != 0) {
                    ulVar.j(ig3.f(user.emoji_status), z2);
                    ulVar.k(Integer.valueOf(xrb.v0(xrb.z9, trbVar)));
                }
            }
            if (this.J0 && chat != null && !this.M && ig3.f(chat.emoji_status) != 0) {
                ulVar.j(ig3.f(chat.emoji_status), z2);
                ulVar.k(Integer.valueOf(xrb.v0(xrb.z9, trbVar)));
            } else {
                if (this.J0 && user != null && !this.M) {
                    ef7.s1(i);
                    if (ef7.F2(user)) {
                        ulVar.g(mo8.d().e, z2);
                        ulVar.k(Integer.valueOf(xrb.v0(xrb.z9, trbVar)));
                    }
                }
                ulVar.g(null, z2);
                ulVar.k(Integer.valueOf(xrb.v0(xrb.z9, trbVar)));
            }
        }
        if (user != null) {
            j = ig3.c(user);
        } else if (chat != null) {
            j = ig3.c(chat);
        } else {
            j = 0;
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ul ulVar2 = this.u0;
        if (i2 != 0 && !this.M) {
            ulVar2.j(j, z2);
        } else {
            ulVar2.g(null, z2);
        }
        ulVar2.k(Integer.valueOf(xrb.v0(xrb.z9, trbVar)));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.z9));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.p6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            invalidate();
        } else if (i == lq7.j3) {
            TLRPC.User user = this.E;
            TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            int i3 = this.O;
            if (user != null) {
                if (this.n0) {
                    requirementtocontactpaidmessages = ef7.s1(i3).P2(this.E.id);
                }
            } else {
                TLRPC.Chat chat = this.F;
                if (chat != null) {
                    if (chat.send_paid_messages_stars != 0) {
                        TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages2 = new TL_account.requirementToContactPaidMessages();
                        requirementtocontactpaidmessages2.stars_amount = chat.send_paid_messages_stars;
                        requirementtocontactpaidmessages = requirementtocontactpaidmessages2;
                    }
                } else {
                    tv2 tv2Var = this.H;
                    if (tv2Var != null) {
                        if (this.n0 && tv2Var.m != null) {
                            requirementtocontactpaidmessages = ef7.s1(i3).P2(this.H.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = requirementtocontactpaidmessages instanceof TL_account.requirementToContactPremium;
            if (this.p0 != z || this.q0 != ig3.j(requirementtocontactpaidmessages)) {
                this.p0 = z;
                this.q0 = ig3.j(requirementtocontactpaidmessages);
                invalidate();
            }
        }
    }

    public TLRPC.Chat getChat() {
        return this.F;
    }

    public long getDialogId() {
        return this.I;
    }

    public TLRPC.User getUser() {
        return this.E;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.I();
        lq7.e().b(this, lq7.l4);
        if (this.n0) {
            lq7.e().b(this, lq7.j3);
        }
        this.v0.a();
        this.u0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        lq7.e().n(this, lq7.l4);
        if (this.n0) {
            lq7.e().n(this, lq7.j3);
        }
        this.v0.b();
        this.u0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy8.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.R;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.l0) {
            sb.append(", ");
            sb.append(xd6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.t0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.t0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        yg2 yg2Var = this.C0;
        if (yg2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(yg2Var.a.q);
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
        if (this.E != null || this.F != null || this.G != null || this.H != null) {
            yg2 yg2Var = this.C0;
            if (yg2Var != null) {
                if (xd6.a0) {
                    M = (i3 - i) - hl.M(42.0f);
                } else {
                    M = hl.M(42.0f);
                }
                int M2 = hl.M(36.0f);
                yg2Var.layout(M, M2, yg2Var.getMeasuredWidth() + M, yg2Var.getMeasuredHeight() + M2);
            }
            if (z) {
                x();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        yg2 yg2Var = this.C0;
        if (yg2Var != null) {
            yg2Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), 1073741824));
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.O0) {
            M = hl.M(56.0f);
        } else {
            M = hl.M(60.0f) + (this.N ? 1 : 0);
        }
        setMeasuredDimension(size, M);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.y = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.J0 = z;
    }

    public void setOnSponsoredOptionsClick(ggc ggcVar) {
        this.F0 = ggcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.r0 == z) {
            return;
        }
        mob mobVar = this.N0;
        if (mobVar == null) {
            mobVar = new mob(xd6.M0(2131752996, null), 14.0f, hl.o());
            this.N0 = mobVar;
        }
        if (z) {
            i = hl.M(30.0f) + ((int) mobVar.c);
        } else {
            i = 0;
        }
        if (xd6.a0) {
            i2 = i;
            i = 0;
        } else {
            i2 = 0;
        }
        setPadding(i2, 0, i, 0);
        this.r0 = z;
        this.K0.c(false);
    }

    public void setRectangularAvatar(boolean z) {
        this.P0 = z;
    }

    public void setSubLabel(CharSequence charSequence) {
        this.w = charSequence;
        C(0);
    }

    @Override
    public final void updateColors() {
        int i = this.S0;
        int i2 = vsb.b;
        if (i != i2) {
            this.S0 = i2;
            try {
                C(0);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        } else if (this.R != null && getMeasuredWidth() > 0) {
            x();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.v0 != drawable && this.u0 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void x() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy8.x():void");
    }

    public final void y(boolean z, boolean z2) {
        yg2 yg2Var = this.C0;
        if (yg2Var == null) {
            return;
        }
        yg2Var.a(z, z2);
    }

    public final void z(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        boolean z3;
        this.n = charSequence;
        boolean z4 = obj instanceof TLRPC.User;
        int i = this.O;
        TL_account.RequirementToContact requirementToContact = null;
        TL_account.RequirementToContact requirementToContact2 = null;
        TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
        requirementToContact = null;
        if (z4) {
            this.E = (TLRPC.User) obj;
            this.F = null;
            this.H = null;
            if (this.n0) {
                requirementToContact2 = ef7.s1(i).P2(this.E.id);
            }
            this.p0 = requirementToContact2 instanceof TL_account.requirementToContactPremium;
            this.q0 = ig3.j(requirementToContact2);
            if (this.D0 && this.E.bot_has_main_app) {
                z3 = true;
            } else {
                z3 = false;
            }
            setOpenBotButton(z3);
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            this.F = chat;
            this.E = null;
            this.H = null;
            if (chat.send_paid_messages_stars != 0) {
                requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
            }
            this.p0 = false;
            this.q0 = ig3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof tv2) {
            tv2 tv2Var = (tv2) obj;
            this.H = tv2Var;
            this.F = null;
            this.E = null;
            if (this.n0 && tv2Var.m != null) {
                requirementToContact = ef7.s1(i).P2(this.H.m.id);
            }
            this.p0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.q0 = ig3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.G = encryptedChat;
        this.w = charSequence2;
        this.e0 = z;
        this.M = z2;
        C(0);
    }
}
