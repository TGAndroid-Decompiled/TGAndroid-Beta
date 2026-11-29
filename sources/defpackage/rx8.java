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
public final class rx8 extends jg0 implements kp7, tqb {
    public final v51 A0;
    public final RectF B0;
    public final vh2 C0;
    public boolean D0;
    public TLRPC.User E;
    public rfc E0;
    public TLRPC.Chat F;
    public kfc F0;
    public TLRPC.EncryptedChat G;
    public boolean G0;
    public ow2 H;
    public TextPaint H0;
    public long I;
    public TextPaint I0;
    public String J;
    public boolean J0;
    public int K;
    public final v51 K0;
    public TLRPC.FileLocation L;
    public final Paint L0;
    public boolean M;
    public final RectF M0;
    public boolean N;
    public qnb N0;
    public final int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public mn8 Q0;
    public StaticLayout R;
    public Drawable R0;
    public boolean S;
    public int S0;
    public int T;
    public int U;
    public int V;
    public bc1 W;
    public StaticLayout a0;
    public int b0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f;
    public int f0;
    public final int g0;
    public na8 h;
    public int h0;
    public int i0;
    public StaticLayout j0;
    public boolean[] k0;
    public boolean l0;
    public boolean m0;
    public CharSequence n;
    public boolean n0;
    public final mn o0;
    public boolean p0;
    public long q0;
    public final ImageReceiver r;
    public boolean r0;
    public final rc0 s;
    public int s0;
    public StaticLayout t0;
    public final um u0;
    public final um v0;
    public CharSequence w;
    public final n9b w0;
    public final wqb x;
    public final RectF x0;
    public TLRPC.TL_sponsoredPeer y;
    public qnb y0;
    public Paint z0;

    public rx8(Context context, wqb wqbVar) {
        super(context);
        this.O = aec.t0;
        this.g0 = hm.L(19.0f);
        this.o0 = new mn(this, 0L, 350L, r53.h);
        this.w0 = new n9b(null, false);
        this.x0 = new RectF();
        this.A0 = new v51(this);
        this.B0 = new RectF();
        this.J0 = true;
        this.K0 = new v51(this);
        this.L0 = new Paint(1);
        this.M0 = new RectF();
        this.S0 = asb.b;
        this.x = wqbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.q0(hm.L(23.0f));
        this.s = new rc0((wqb) null);
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.C0 = vh2Var;
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(3);
        addView(vh2Var);
        um umVar = new um(hm.L(20.0f), this);
        this.u0 = umVar;
        umVar.setCallback(this);
        um umVar2 = new um(hm.L(20.0f), this);
        this.v0 = umVar2;
        umVar2.setCallback(this);
    }

    public final void C(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx8.C(int):void");
    }

    public final void D(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        long j;
        boolean z3 = nd6.a0;
        um umVar = this.v0;
        umVar.a = z3;
        int i = this.O;
        wqb wqbVar = this.x;
        if (user != null && this.G == null && !this.M && ye7.t1(i).s2(user.id)) {
            umVar.g(null, z2);
            umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
        } else {
            if (this.J0) {
                if (z) {
                    umVar.g(new go2(brb.e1, brb.i1, 0, 0), z2);
                    umVar.k(null);
                } else if (user != null && !this.M && fh3.f(user.emoji_status) != 0) {
                    umVar.j(fh3.f(user.emoji_status), z2);
                    umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
                }
            }
            if (this.J0 && chat != null && !this.M && fh3.f(chat.emoji_status) != 0) {
                umVar.j(fh3.f(chat.emoji_status), z2);
                umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
            } else {
                if (this.J0 && user != null && !this.M) {
                    ye7.t1(i);
                    if (ye7.G2(user)) {
                        umVar.g(nn8.d().e, z2);
                        umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
                    }
                }
                umVar.g(null, z2);
                umVar.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
            }
        }
        if (user != null) {
            j = fh3.c(user);
        } else if (chat != null) {
            j = fh3.c(chat);
        } else {
            j = 0;
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        um umVar2 = this.u0;
        if (i2 != 0 && !this.M) {
            umVar2.j(j, z2);
        } else {
            umVar2.g(null, z2);
        }
        umVar2.k(Integer.valueOf(brb.v0(brb.z9, wqbVar)));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.z9));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.p6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            invalidate();
        } else if (i == op7.j3) {
            TLRPC.User user = this.E;
            TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            int i3 = this.O;
            if (user != null) {
                if (this.n0) {
                    requirementtocontactpaidmessages = ye7.t1(i3).Q2(this.E.id);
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
                    ow2 ow2Var = this.H;
                    if (ow2Var != null) {
                        if (this.n0 && ow2Var.m != null) {
                            requirementtocontactpaidmessages = ye7.t1(i3).Q2(this.H.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = requirementtocontactpaidmessages instanceof TL_account.requirementToContactPremium;
            if (this.p0 != z || this.q0 != fh3.j(requirementtocontactpaidmessages)) {
                this.p0 = z;
                this.q0 = fh3.j(requirementtocontactpaidmessages);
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
        op7.e().b(this, op7.l4);
        if (this.n0) {
            op7.e().b(this, op7.j3);
        }
        this.v0.a();
        this.u0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        op7.e().n(this, op7.l4);
        if (this.n0) {
            op7.e().n(this, op7.j3);
        }
        this.v0.b();
        this.u0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx8.onDraw(android.graphics.Canvas):void");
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
            sb.append(nd6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.t0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.t0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        vh2 vh2Var = this.C0;
        if (vh2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(vh2Var.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int L;
        if (this.E != null || this.F != null || this.G != null || this.H != null) {
            vh2 vh2Var = this.C0;
            if (vh2Var != null) {
                if (nd6.a0) {
                    L = (i3 - i) - hm.L(42.0f);
                } else {
                    L = hm.L(42.0f);
                }
                int L2 = hm.L(36.0f);
                vh2Var.layout(L, L2, vh2Var.getMeasuredWidth() + L, vh2Var.getMeasuredHeight() + L2);
            }
            if (z) {
                x();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int L;
        vh2 vh2Var = this.C0;
        if (vh2Var != null) {
            vh2Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), 1073741824));
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.O0) {
            L = hm.L(56.0f);
        } else {
            L = hm.L(60.0f) + (this.N ? 1 : 0);
        }
        setMeasuredDimension(size, L);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.y = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.J0 = z;
    }

    public void setOnSponsoredOptionsClick(kfc kfcVar) {
        this.F0 = kfcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.r0 == z) {
            return;
        }
        qnb qnbVar = this.N0;
        if (qnbVar == null) {
            qnbVar = new qnb(nd6.M0(2131752972, null), 14.0f, hm.o());
            this.N0 = qnbVar;
        }
        if (z) {
            i = hm.L(30.0f) + ((int) qnbVar.c);
        } else {
            i = 0;
        }
        if (nd6.a0) {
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
        int i2 = asb.b;
        if (i != i2) {
            this.S0 = i2;
            try {
                C(0);
            } catch (Exception e) {
                fd4.g(e, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx8.x():void");
    }

    public final void y(boolean z, boolean z2) {
        vh2 vh2Var = this.C0;
        if (vh2Var == null) {
            return;
        }
        vh2Var.a(z, z2);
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
                requirementToContact2 = ye7.t1(i).Q2(this.E.id);
            }
            this.p0 = requirementToContact2 instanceof TL_account.requirementToContactPremium;
            this.q0 = fh3.j(requirementToContact2);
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
            this.q0 = fh3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof ow2) {
            ow2 ow2Var = (ow2) obj;
            this.H = ow2Var;
            this.F = null;
            this.E = null;
            if (this.n0 && ow2Var.m != null) {
                requirementToContact = ye7.t1(i).Q2(this.H.m.id);
            }
            this.p0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.q0 = fh3.j(requirementToContact);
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
