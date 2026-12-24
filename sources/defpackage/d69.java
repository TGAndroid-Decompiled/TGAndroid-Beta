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
public final class d69 extends rg0 implements tw7, h0c {
    public final RectF A0;
    public final yi2 B0;
    public boolean C0;
    public cqc D0;
    public TLRPC.Chat E;
    public vpc E0;
    public TLRPC.EncryptedChat F;
    public boolean F0;
    public vx2 G;
    public TextPaint G0;
    public long H;
    public TextPaint H0;
    public String I;
    public boolean I0;
    public int J;
    public final b61 J0;
    public TLRPC.FileLocation K;
    public final Paint K0;
    public boolean L;
    public final RectF L0;
    public boolean M;
    public dxb M0;
    public final int N;
    public boolean N0;
    public int O;
    public boolean O0;
    public int P;
    public ov8 P0;
    public StaticLayout Q;
    public Drawable Q0;
    public boolean R;
    public int R0;
    public int S;
    public int T;
    public int U;
    public kc1 V;
    public StaticLayout W;
    public int a0;
    public int b0;
    public int c0;
    public boolean d0;
    public boolean e;
    public int e0;
    public mi8 f;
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
    public final gn n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public final ad0 r;
    public int r0;
    public CharSequence s;
    public StaticLayout s0;
    public final om t0;
    public final om u0;
    public final lib v0;
    public final k0c w;
    public final RectF w0;
    public TLRPC.TL_sponsoredPeer x;
    public dxb x0;
    public TLRPC.User y;
    public Paint y0;
    public final b61 z0;

    public d69(Context context, k0c k0cVar) {
        super(context);
        this.N = znc.t0;
        this.f0 = bm.M(19.0f);
        this.n0 = new gn(this, 0L, 350L, a73.h);
        this.v0 = new lib(null, false);
        this.w0 = new RectF();
        this.z0 = new b61(this);
        this.A0 = new RectF();
        this.I0 = true;
        this.J0 = new b61(this);
        this.K0 = new Paint(1);
        this.L0 = new RectF();
        this.R0 = r1c.b;
        this.w = k0cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.o0(bm.M(23.0f));
        this.r = new ad0((k0c) null);
        yi2 yi2Var = new yi2(21, k0cVar, context);
        this.B0 = yi2Var;
        yi2Var.b(-1, p0c.X5, p0c.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var);
        om omVar = new om(bm.M(20.0f), this);
        this.t0 = omVar;
        omVar.setCallback(this);
        om omVar2 = new om(bm.M(20.0f), this);
        this.u0 = omVar2;
        omVar2.setCallback(this);
    }

    public final void A(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        long j;
        boolean z3 = wi6.a0;
        om omVar = this.u0;
        omVar.a = z3;
        int i = this.N;
        k0c k0cVar = this.w;
        if (user != null && this.F == null && !this.L && pk7.u1(i).t2(user.id)) {
            omVar.g(null, z2);
            omVar.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar)));
        } else {
            if (this.I0) {
                if (z) {
                    omVar.g(new jp2(p0c.c1, p0c.g1, 0, 0), z2);
                    omVar.k(null);
                } else if (user != null && !this.L && qi3.f(user.emoji_status) != 0) {
                    omVar.j(qi3.f(user.emoji_status), z2);
                    omVar.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar)));
                }
            }
            if (this.I0 && chat != null && !this.L && qi3.f(chat.emoji_status) != 0) {
                omVar.j(qi3.f(chat.emoji_status), z2);
                omVar.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar)));
            } else {
                if (this.I0 && user != null && !this.L) {
                    pk7.u1(i);
                    if (pk7.G2(user)) {
                        omVar.g(pv8.d().e, z2);
                        omVar.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar)));
                    }
                }
                omVar.g(null, z2);
                omVar.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar)));
            }
        }
        if (user != null) {
            j = qi3.c(user);
        } else if (chat != null) {
            j = qi3.c(chat);
        } else {
            j = 0;
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        om omVar2 = this.t0;
        if (i2 != 0 && !this.L) {
            omVar2.j(j, z2);
        } else {
            omVar2.g(null, z2);
        }
        omVar2.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar)));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.t9));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.T8));
        hashSet.add(Integer.valueOf(p0c.R8));
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.j6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            invalidate();
        } else if (i == xw7.o3) {
            TLRPC.User user = this.y;
            TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            int i3 = this.N;
            if (user != null) {
                if (this.m0) {
                    requirementtocontactpaidmessages = pk7.u1(i3).Q2(this.y.id);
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
                    vx2 vx2Var = this.G;
                    if (vx2Var != null) {
                        if (this.m0 && vx2Var.m != null) {
                            requirementtocontactpaidmessages = pk7.u1(i3).Q2(this.G.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = requirementtocontactpaidmessages instanceof TL_account.requirementToContactPremium;
            if (this.o0 != z || this.p0 != qi3.j(requirementtocontactpaidmessages)) {
                this.o0 = z;
                this.p0 = qi3.j(requirementtocontactpaidmessages);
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
        this.n.H();
        xw7.e().b(this, xw7.q4);
        if (this.m0) {
            xw7.e().b(this, xw7.o3);
        }
        this.u0.a();
        this.t0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        xw7.e().n(this, xw7.q4);
        if (this.m0) {
            xw7.e().n(this, xw7.o3);
        }
        this.u0.b();
        this.t0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d69.onDraw(android.graphics.Canvas):void");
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
            sb.append(wi6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.s0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.s0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        yi2 yi2Var = this.B0;
        if (yi2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(yi2Var.a.q);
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
            yi2 yi2Var = this.B0;
            if (yi2Var != null) {
                if (wi6.a0) {
                    M = (i3 - i) - bm.M(42.0f);
                } else {
                    M = bm.M(42.0f);
                }
                int M2 = bm.M(36.0f);
                yi2Var.layout(M, M2, yi2Var.getMeasuredWidth() + M, yi2Var.getMeasuredHeight() + M2);
            }
            if (z) {
                u();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        yi2 yi2Var = this.B0;
        if (yi2Var != null) {
            yi2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), 1073741824));
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.N0) {
            M = bm.M(56.0f);
        } else {
            M = bm.M(60.0f) + (this.M ? 1 : 0);
        }
        setMeasuredDimension(size, M);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d69.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.x = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.I0 = z;
    }

    public void setOnSponsoredOptionsClick(vpc vpcVar) {
        this.E0 = vpcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.q0 == z) {
            return;
        }
        dxb dxbVar = this.M0;
        if (dxbVar == null) {
            dxbVar = new dxb(wi6.M0(2131752998, null), 14.0f, bm.o());
            this.M0 = dxbVar;
        }
        if (z) {
            i = bm.M(30.0f) + ((int) dxbVar.c);
        } else {
            i = 0;
        }
        if (wi6.a0) {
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
        z(0);
    }

    public final void u() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d69.u():void");
    }

    @Override
    public final void updateColors() {
        int i = this.R0;
        int i2 = r1c.b;
        if (i != i2) {
            this.R0 = i2;
            try {
                z(0);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } else if (this.Q != null && getMeasuredWidth() > 0) {
            u();
        }
    }

    public final void v(boolean z, boolean z2) {
        yi2 yi2Var = this.B0;
        if (yi2Var == null) {
            return;
        }
        yi2Var.a(z, z2);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.u0 != drawable && this.t0 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void x(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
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
                requirementToContact2 = pk7.u1(i).Q2(this.y.id);
            }
            this.o0 = requirementToContact2 instanceof TL_account.requirementToContactPremium;
            this.p0 = qi3.j(requirementToContact2);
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
            this.p0 = qi3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof vx2) {
            vx2 vx2Var = (vx2) obj;
            this.G = vx2Var;
            this.E = null;
            this.y = null;
            if (this.m0 && vx2Var.m != null) {
                requirementToContact = pk7.u1(i).Q2(this.G.m.id);
            }
            this.o0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.p0 = qi3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.F = encryptedChat;
        this.s = charSequence2;
        this.d0 = z;
        this.L = z2;
        z(0);
    }

    public final void z(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d69.z(int):void");
    }
}
