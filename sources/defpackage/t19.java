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
public final class t19 extends hg0 implements nt7, evb {
    public final u51 A0;
    public final RectF B0;
    public final di2 C0;
    public boolean D0;
    public TLRPC.User E;
    public fkc E0;
    public TLRPC.Chat F;
    public yjc F0;
    public TLRPC.EncryptedChat G;
    public boolean G0;
    public fx2 H;
    public TextPaint H0;
    public long I;
    public TextPaint I0;
    public String J;
    public boolean J0;
    public int K;
    public final u51 K0;
    public TLRPC.FileLocation L;
    public final Paint L0;
    public boolean M;
    public final RectF M0;
    public boolean N;
    public asb N0;
    public final int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public pr8 Q0;
    public StaticLayout R;
    public Drawable R0;
    public boolean S;
    public int S0;
    public int T;
    public int U;
    public int V;
    public ac1 W;
    public StaticLayout a0;
    public int b0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f;
    public int f0;
    public final int g0;
    public me8 h;
    public int h0;
    public int i0;
    public StaticLayout j0;
    public boolean[] k0;
    public boolean l0;
    public boolean m0;
    public CharSequence n;
    public boolean n0;
    public final um o0;
    public boolean p0;
    public long q0;
    public final ImageReceiver r;
    public boolean r0;
    public final pc0 s;
    public int s0;
    public StaticLayout t0;
    public final cm u0;
    public final cm v0;
    public CharSequence w;
    public final aeb w0;
    public final hvb x;
    public final RectF x0;
    public TLRPC.TL_sponsoredPeer y;
    public asb y0;
    public Paint z0;

    public t19(Context context, hvb hvbVar) {
        super(context);
        this.O = nic.t0;
        this.g0 = pl.M(19.0f);
        this.o0 = new um(this, 0L, 350L, j63.h);
        this.w0 = new aeb(null, false);
        this.x0 = new RectF();
        this.A0 = new u51(this);
        this.B0 = new RectF();
        this.J0 = true;
        this.K0 = new u51(this);
        this.L0 = new Paint(1);
        this.M0 = new RectF();
        this.S0 = jwb.b;
        this.x = hvbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.q0(pl.M(23.0f));
        this.s = new pc0((hvb) null);
        di2 di2Var = new di2(21, hvbVar, context);
        this.C0 = di2Var;
        di2Var.b(-1, lvb.d6, lvb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var);
        cm cmVar = new cm(pl.M(20.0f), this);
        this.u0 = cmVar;
        cmVar.setCallback(this);
        cm cmVar2 = new cm(pl.M(20.0f), this);
        this.v0 = cmVar2;
        cmVar2.setCallback(this);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.z9));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.Z8));
        hashSet.add(Integer.valueOf(lvb.X8));
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.p6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.n4) {
            invalidate();
        } else if (i == rt7.l3) {
            TLRPC.User user = this.E;
            TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            int i3 = this.O;
            if (user != null) {
                if (this.n0) {
                    requirementtocontactpaidmessages = kh7.s1(i3).P2(this.E.id);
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
                    fx2 fx2Var = this.H;
                    if (fx2Var != null) {
                        if (this.n0 && fx2Var.m != null) {
                            requirementtocontactpaidmessages = kh7.s1(i3).P2(this.H.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = requirementtocontactpaidmessages instanceof TL_account.requirementToContactPremium;
            if (this.p0 != z || this.q0 != uh3.j(requirementtocontactpaidmessages)) {
                this.p0 = z;
                this.q0 = uh3.j(requirementtocontactpaidmessages);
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
        rt7.e().b(this, rt7.n4);
        if (this.n0) {
            rt7.e().b(this, rt7.l3);
        }
        this.v0.a();
        this.u0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        rt7.e().n(this, rt7.n4);
        if (this.n0) {
            rt7.e().n(this, rt7.l3);
        }
        this.v0.b();
        this.u0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t19.onDraw(android.graphics.Canvas):void");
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
            sb.append(ag6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.t0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.t0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        di2 di2Var = this.C0;
        if (di2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(di2Var.a.q);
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
            di2 di2Var = this.C0;
            if (di2Var != null) {
                if (ag6.a0) {
                    M = (i3 - i) - pl.M(42.0f);
                } else {
                    M = pl.M(42.0f);
                }
                int M2 = pl.M(36.0f);
                di2Var.layout(M, M2, di2Var.getMeasuredWidth() + M, di2Var.getMeasuredHeight() + M2);
            }
            if (z) {
                v();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        di2 di2Var = this.C0;
        if (di2Var != null) {
            di2Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), 1073741824));
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.O0) {
            M = pl.M(56.0f);
        } else {
            M = pl.M(60.0f) + (this.N ? 1 : 0);
        }
        setMeasuredDimension(size, M);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t19.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.y = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.J0 = z;
    }

    public void setOnSponsoredOptionsClick(yjc yjcVar) {
        this.F0 = yjcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.r0 == z) {
            return;
        }
        asb asbVar = this.N0;
        if (asbVar == null) {
            asbVar = new asb(ag6.M0(2131752996, null), 14.0f, pl.o());
            this.N0 = asbVar;
        }
        if (z) {
            i = pl.M(30.0f) + ((int) asbVar.c);
        } else {
            i = 0;
        }
        if (ag6.a0) {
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
        y(0);
    }

    @Override
    public final void updateColors() {
        int i = this.S0;
        int i2 = jwb.b;
        if (i != i2) {
            this.S0 = i2;
            try {
                y(0);
            } catch (Exception e) {
                ef4.g(e, true);
            }
        } else if (this.R != null && getMeasuredWidth() > 0) {
            v();
        }
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t19.v():void");
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.v0 != drawable && this.u0 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(boolean z, boolean z2) {
        di2 di2Var = this.C0;
        if (di2Var == null) {
            return;
        }
        di2Var.a(z, z2);
    }

    public final void x(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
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
                requirementToContact2 = kh7.s1(i).P2(this.E.id);
            }
            this.p0 = requirementToContact2 instanceof TL_account.requirementToContactPremium;
            this.q0 = uh3.j(requirementToContact2);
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
            this.q0 = uh3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof fx2) {
            fx2 fx2Var = (fx2) obj;
            this.H = fx2Var;
            this.F = null;
            this.E = null;
            if (this.n0 && fx2Var.m != null) {
                requirementToContact = kh7.s1(i).P2(this.H.m.id);
            }
            this.p0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.q0 = uh3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.G = encryptedChat;
        this.w = charSequence2;
        this.e0 = z;
        this.M = z2;
        y(0);
    }

    public final void y(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t19.y(int):void");
    }

    public final void z(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        long j;
        boolean z3 = ag6.a0;
        cm cmVar = this.v0;
        cmVar.a = z3;
        int i = this.O;
        hvb hvbVar = this.x;
        if (user != null && this.G == null && !this.M && kh7.s1(i).r2(user.id)) {
            cmVar.g(null, z2);
            cmVar.k(Integer.valueOf(lvb.v0(lvb.z9, hvbVar)));
        } else {
            if (this.J0) {
                if (z) {
                    cmVar.g(new qo2(lvb.e1, lvb.i1, 0, 0), z2);
                    cmVar.k(null);
                } else if (user != null && !this.M && uh3.f(user.emoji_status) != 0) {
                    cmVar.j(uh3.f(user.emoji_status), z2);
                    cmVar.k(Integer.valueOf(lvb.v0(lvb.z9, hvbVar)));
                }
            }
            if (this.J0 && chat != null && !this.M && uh3.f(chat.emoji_status) != 0) {
                cmVar.j(uh3.f(chat.emoji_status), z2);
                cmVar.k(Integer.valueOf(lvb.v0(lvb.z9, hvbVar)));
            } else {
                if (this.J0 && user != null && !this.M) {
                    kh7.s1(i);
                    if (kh7.F2(user)) {
                        cmVar.g(qr8.d().e, z2);
                        cmVar.k(Integer.valueOf(lvb.v0(lvb.z9, hvbVar)));
                    }
                }
                cmVar.g(null, z2);
                cmVar.k(Integer.valueOf(lvb.v0(lvb.z9, hvbVar)));
            }
        }
        if (user != null) {
            j = uh3.c(user);
        } else if (chat != null) {
            j = uh3.c(chat);
        } else {
            j = 0;
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cm cmVar2 = this.u0;
        if (i2 != 0 && !this.M) {
            cmVar2.j(j, z2);
        } else {
            cmVar2.g(null, z2);
        }
        cmVar2.k(Integer.valueOf(lvb.v0(lvb.z9, hvbVar)));
    }
}
