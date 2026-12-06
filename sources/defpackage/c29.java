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
public final class c29 extends mg0 implements ut7, kvb {
    public final RectF A0;
    public final ii2 B0;
    public boolean C0;
    public mkc D0;
    public TLRPC.Chat E;
    public fkc E0;
    public TLRPC.EncryptedChat F;
    public boolean F0;
    public kx2 G;
    public TextPaint G0;
    public long H;
    public TextPaint H0;
    public String I;
    public boolean I0;
    public int J;
    public final z51 J0;
    public TLRPC.FileLocation K;
    public final Paint K0;
    public boolean L;
    public final RectF L0;
    public boolean M;
    public hsb M0;
    public final int N;
    public boolean N0;
    public int O;
    public boolean O0;
    public int P;
    public wr8 P0;
    public StaticLayout Q;
    public Drawable Q0;
    public boolean R;
    public int R0;
    public int S;
    public int T;
    public int U;
    public fc1 V;
    public StaticLayout W;
    public int a0;
    public int b0;
    public int c0;
    public boolean d0;
    public boolean e;
    public int e0;
    public te8 f;
    public final int f0;
    public int g0;
    public CharSequence h;
    public int h0;
    public StaticLayout i0;
    public boolean[] j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final ImageReceiver n;
    public final zm n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public final uc0 r;
    public int r0;
    public CharSequence s;
    public StaticLayout s0;
    public final hm t0;
    public final hm u0;
    public final jeb v0;
    public final nvb w;
    public final RectF w0;
    public TLRPC.TL_sponsoredPeer x;
    public hsb x0;
    public TLRPC.User y;
    public Paint y0;
    public final z51 z0;

    public c29(Context context, nvb nvbVar) {
        super(context);
        this.N = uic.t0;
        this.f0 = ul.M(19.0f);
        this.n0 = new zm(this, 0L, 350L, n63.h);
        this.v0 = new jeb(null, false);
        this.w0 = new RectF();
        this.z0 = new z51(this);
        this.A0 = new RectF();
        this.I0 = true;
        this.J0 = new z51(this);
        this.K0 = new Paint(1);
        this.L0 = new RectF();
        this.R0 = qwb.b;
        this.w = nvbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.q0(ul.M(23.0f));
        this.r = new uc0((nvb) null);
        ii2 ii2Var = new ii2(21, nvbVar, context);
        this.B0 = ii2Var;
        ii2Var.b(-1, svb.d6, svb.k7);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(3);
        addView(ii2Var);
        hm hmVar = new hm(ul.M(20.0f), this);
        this.t0 = hmVar;
        hmVar.setCallback(this);
        hm hmVar2 = new hm(ul.M(20.0f), this);
        this.u0 = hmVar2;
        hmVar2.setCallback(this);
    }

    public final void A(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c29.A(int):void");
    }

    public final void B(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        long j;
        boolean z3 = fg6.a0;
        hm hmVar = this.u0;
        hmVar.a = z3;
        int i = this.N;
        nvb nvbVar = this.w;
        if (user != null && this.F == null && !this.L && qh7.s1(i).r2(user.id)) {
            hmVar.g(null, z2);
            hmVar.k(Integer.valueOf(svb.w0(svb.z9, nvbVar)));
        } else {
            if (this.I0) {
                if (z) {
                    hmVar.g(new uo2(svb.e1, svb.i1, 0, 0), z2);
                    hmVar.k(null);
                } else if (user != null && !this.L && ai3.f(user.emoji_status) != 0) {
                    hmVar.j(ai3.f(user.emoji_status), z2);
                    hmVar.k(Integer.valueOf(svb.w0(svb.z9, nvbVar)));
                }
            }
            if (this.I0 && chat != null && !this.L && ai3.f(chat.emoji_status) != 0) {
                hmVar.j(ai3.f(chat.emoji_status), z2);
                hmVar.k(Integer.valueOf(svb.w0(svb.z9, nvbVar)));
            } else {
                if (this.I0 && user != null && !this.L) {
                    qh7.s1(i);
                    if (qh7.F2(user)) {
                        hmVar.g(xr8.d().e, z2);
                        hmVar.k(Integer.valueOf(svb.w0(svb.z9, nvbVar)));
                    }
                }
                hmVar.g(null, z2);
                hmVar.k(Integer.valueOf(svb.w0(svb.z9, nvbVar)));
            }
        }
        if (user != null) {
            j = ai3.c(user);
        } else if (chat != null) {
            j = ai3.c(chat);
        } else {
            j = 0;
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        hm hmVar2 = this.t0;
        if (i2 != 0 && !this.L) {
            hmVar2.j(j, z2);
        } else {
            hmVar2.g(null, z2);
        }
        hmVar2.k(Integer.valueOf(svb.w0(svb.z9, nvbVar)));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z9));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.p6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            invalidate();
        } else if (i == yt7.l3) {
            TLRPC.User user = this.y;
            TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            int i3 = this.N;
            if (user != null) {
                if (this.m0) {
                    requirementtocontactpaidmessages = qh7.s1(i3).P2(this.y.id);
                }
            } else {
                TLRPC.Chat chat = this.E;
                if (chat != null) {
                    if (chat.send_paid_messages_stars != 0) {
                        TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages2 = new TL_account.requirementToContactPaidMessages();
                        requirementtocontactpaidmessages2.stars_amount = chat.send_paid_messages_stars;
                        requirementtocontactpaidmessages = requirementtocontactpaidmessages2;
                    }
                } else {
                    kx2 kx2Var = this.G;
                    if (kx2Var != null) {
                        if (this.m0 && kx2Var.m != null) {
                            requirementtocontactpaidmessages = qh7.s1(i3).P2(this.G.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = requirementtocontactpaidmessages instanceof TL_account.requirementToContactPremium;
            if (this.o0 != z || this.p0 != ai3.j(requirementtocontactpaidmessages)) {
                this.o0 = z;
                this.p0 = ai3.j(requirementtocontactpaidmessages);
                invalidate();
            }
        }
    }

    public TLRPC.Chat getChat() {
        return this.E;
    }

    public long getDialogId() {
        return this.H;
    }

    public TLRPC.User getUser() {
        return this.y;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.I();
        yt7.e().b(this, yt7.n4);
        if (this.m0) {
            yt7.e().b(this, yt7.l3);
        }
        this.u0.a();
        this.t0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.K();
        yt7.e().n(this, yt7.n4);
        if (this.m0) {
            yt7.e().n(this, yt7.l3);
        }
        this.u0.b();
        this.t0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c29.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.Q;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.k0) {
            sb.append(", ");
            sb.append(fg6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.s0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.s0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        ii2 ii2Var = this.B0;
        if (ii2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ii2Var.a.q);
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
        if (this.y != null || this.E != null || this.F != null || this.G != null) {
            ii2 ii2Var = this.B0;
            if (ii2Var != null) {
                if (fg6.a0) {
                    M = (i3 - i) - ul.M(42.0f);
                } else {
                    M = ul.M(42.0f);
                }
                int M2 = ul.M(36.0f);
                ii2Var.layout(M, M2, ii2Var.getMeasuredWidth() + M, ii2Var.getMeasuredHeight() + M2);
            }
            if (z) {
                w();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        ii2 ii2Var = this.B0;
        if (ii2Var != null) {
            ii2Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), 1073741824));
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.N0) {
            M = ul.M(56.0f);
        } else {
            M = ul.M(60.0f) + (this.M ? 1 : 0);
        }
        setMeasuredDimension(size, M);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c29.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.x = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.I0 = z;
    }

    public void setOnSponsoredOptionsClick(fkc fkcVar) {
        this.E0 = fkcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.q0 == z) {
            return;
        }
        hsb hsbVar = this.M0;
        if (hsbVar == null) {
            hsbVar = new hsb(fg6.M0(2131752997, null), 14.0f, ul.o());
            this.M0 = hsbVar;
        }
        if (z) {
            i = ul.M(30.0f) + ((int) hsbVar.c);
        } else {
            i = 0;
        }
        if (fg6.a0) {
            i2 = i;
            i = 0;
        } else {
            i2 = 0;
        }
        setPadding(i2, 0, i, 0);
        this.q0 = z;
        this.J0.c(false);
    }

    public void setRectangularAvatar(boolean z) {
        this.O0 = z;
    }

    public void setSubLabel(CharSequence charSequence) {
        this.s = charSequence;
        A(0);
    }

    @Override
    public final void updateColors() {
        int i = this.R0;
        int i2 = qwb.b;
        if (i != i2) {
            this.R0 = i2;
            try {
                A(0);
            } catch (Exception e) {
                if4.g(e, true);
            }
        } else if (this.Q != null && getMeasuredWidth() > 0) {
            w();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.u0 != drawable && this.t0 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c29.w():void");
    }

    public final void x(boolean z, boolean z2) {
        ii2 ii2Var = this.B0;
        if (ii2Var == null) {
            return;
        }
        ii2Var.a(z, z2);
    }

    public final void z(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        boolean z3;
        this.h = charSequence;
        boolean z4 = obj instanceof TLRPC.User;
        int i = this.N;
        TL_account.RequirementToContact requirementToContact = null;
        TL_account.RequirementToContact requirementToContact2 = null;
        TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
        requirementToContact = null;
        if (z4) {
            this.y = (TLRPC.User) obj;
            this.E = null;
            this.G = null;
            if (this.m0) {
                requirementToContact2 = qh7.s1(i).P2(this.y.id);
            }
            this.o0 = requirementToContact2 instanceof TL_account.requirementToContactPremium;
            this.p0 = ai3.j(requirementToContact2);
            if (this.C0 && this.y.bot_has_main_app) {
                z3 = true;
            } else {
                z3 = false;
            }
            setOpenBotButton(z3);
        } else if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            this.E = chat;
            this.y = null;
            this.G = null;
            if (chat.send_paid_messages_stars != 0) {
                requirementtocontactpaidmessages = new TL_account.requirementToContactPaidMessages();
                requirementtocontactpaidmessages.stars_amount = chat.send_paid_messages_stars;
            }
            this.o0 = false;
            this.p0 = ai3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof kx2) {
            kx2 kx2Var = (kx2) obj;
            this.G = kx2Var;
            this.E = null;
            this.y = null;
            if (this.m0 && kx2Var.m != null) {
                requirementToContact = qh7.s1(i).P2(this.G.m.id);
            }
            this.o0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.p0 = ai3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.F = encryptedChat;
        this.s = charSequence2;
        this.d0 = z;
        this.L = z2;
        A(0);
    }
}
