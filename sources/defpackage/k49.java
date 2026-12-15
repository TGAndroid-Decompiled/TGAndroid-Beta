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
public final class k49 extends rg0 implements qv7, zxb {
    public final RectF A0;
    public final yi2 B0;
    public boolean C0;
    public cnc D0;
    public TLRPC.Chat E;
    public vmc E0;
    public TLRPC.EncryptedChat F;
    public boolean F0;
    public yx2 G;
    public TextPaint G0;
    public long H;
    public TextPaint H0;
    public String I;
    public boolean I0;
    public int J;
    public final e61 J0;
    public TLRPC.FileLocation K;
    public final Paint K0;
    public boolean L;
    public final RectF L0;
    public boolean M;
    public xub M0;
    public final int N;
    public boolean N0;
    public int O;
    public boolean O0;
    public int P;
    public xt8 P0;
    public StaticLayout Q;
    public Drawable Q0;
    public boolean R;
    public int R0;
    public int S;
    public int T;
    public int U;
    public nc1 V;
    public StaticLayout W;
    public int a0;
    public int b0;
    public int c0;
    public boolean d0;
    public boolean e;
    public int e0;
    public xg8 f;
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
    public final rgb v0;
    public final cyb w;
    public final RectF w0;
    public TLRPC.TL_sponsoredPeer x;
    public xub x0;
    public TLRPC.User y;
    public Paint y0;
    public final e61 z0;

    public k49(Context context, cyb cybVar) {
        super(context);
        this.N = ilc.t0;
        this.f0 = bm.M(19.0f);
        this.n0 = new gn(this, 0L, 350L, f73.h);
        this.v0 = new rgb(null, false);
        this.w0 = new RectF();
        this.z0 = new e61(this);
        this.A0 = new RectF();
        this.I0 = true;
        this.J0 = new e61(this);
        this.K0 = new Paint(1);
        this.L0 = new RectF();
        this.R0 = izb.b;
        this.w = cybVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.q0(bm.M(23.0f));
        this.r = new ad0((cyb) null);
        yi2 yi2Var = new yi2(21, cybVar, context);
        this.B0 = yi2Var;
        yi2Var.b(-1, gyb.X5, gyb.e7);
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

    public final void A(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k49.A(int):void");
    }

    public final void B(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        long j;
        boolean z3 = ki6.a0;
        om omVar = this.u0;
        omVar.a = z3;
        int i = this.N;
        cyb cybVar = this.w;
        if (user != null && this.F == null && !this.L && oj7.s1(i).r2(user.id)) {
            omVar.g(null, z2);
            omVar.k(Integer.valueOf(gyb.u0(gyb.t9, cybVar)));
        } else {
            if (this.I0) {
                if (z) {
                    omVar.g(new lp2(gyb.c1, gyb.g1, 0, 0), z2);
                    omVar.k(null);
                } else if (user != null && !this.L && si3.f(user.emoji_status) != 0) {
                    omVar.j(si3.f(user.emoji_status), z2);
                    omVar.k(Integer.valueOf(gyb.u0(gyb.t9, cybVar)));
                }
            }
            if (this.I0 && chat != null && !this.L && si3.f(chat.emoji_status) != 0) {
                omVar.j(si3.f(chat.emoji_status), z2);
                omVar.k(Integer.valueOf(gyb.u0(gyb.t9, cybVar)));
            } else {
                if (this.I0 && user != null && !this.L) {
                    oj7.s1(i);
                    if (oj7.F2(user)) {
                        omVar.g(yt8.d().e, z2);
                        omVar.k(Integer.valueOf(gyb.u0(gyb.t9, cybVar)));
                    }
                }
                omVar.g(null, z2);
                omVar.k(Integer.valueOf(gyb.u0(gyb.t9, cybVar)));
            }
        }
        if (user != null) {
            j = si3.c(user);
        } else if (chat != null) {
            j = si3.c(chat);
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
        omVar2.k(Integer.valueOf(gyb.u0(gyb.t9, cybVar)));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.t9));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.T8));
        hashSet.add(Integer.valueOf(gyb.R8));
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.j6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.n4) {
            invalidate();
        } else if (i == uv7.l3) {
            TLRPC.User user = this.y;
            TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            int i3 = this.N;
            if (user != null) {
                if (this.m0) {
                    requirementtocontactpaidmessages = oj7.s1(i3).P2(this.y.id);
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
                    yx2 yx2Var = this.G;
                    if (yx2Var != null) {
                        if (this.m0 && yx2Var.m != null) {
                            requirementtocontactpaidmessages = oj7.s1(i3).P2(this.G.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = requirementtocontactpaidmessages instanceof TL_account.requirementToContactPremium;
            if (this.o0 != z || this.p0 != si3.j(requirementtocontactpaidmessages)) {
                this.o0 = z;
                this.p0 = si3.j(requirementtocontactpaidmessages);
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
        uv7.e().b(this, uv7.n4);
        if (this.m0) {
            uv7.e().b(this, uv7.l3);
        }
        this.u0.a();
        this.t0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.K();
        uv7.e().n(this, uv7.n4);
        if (this.m0) {
            uv7.e().n(this, uv7.l3);
        }
        this.u0.b();
        this.t0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k49.onDraw(android.graphics.Canvas):void");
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
            sb.append(ki6.M0(2131754734, null));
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
                if (ki6.a0) {
                    M = (i3 - i) - bm.M(42.0f);
                } else {
                    M = bm.M(42.0f);
                }
                int M2 = bm.M(36.0f);
                yi2Var.layout(M, M2, yi2Var.getMeasuredWidth() + M, yi2Var.getMeasuredHeight() + M2);
            }
            if (z) {
                w();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k49.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.x = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.I0 = z;
    }

    public void setOnSponsoredOptionsClick(vmc vmcVar) {
        this.E0 = vmcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.q0 == z) {
            return;
        }
        xub xubVar = this.M0;
        if (xubVar == null) {
            xubVar = new xub(ki6.M0(2131752998, null), 14.0f, bm.o());
            this.M0 = xubVar;
        }
        if (z) {
            i = bm.M(30.0f) + ((int) xubVar.c);
        } else {
            i = 0;
        }
        if (ki6.a0) {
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
        int i2 = izb.b;
        if (i != i2) {
            this.R0 = i2;
            try {
                A(0);
            } catch (Exception e) {
                cg4.g(e, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k49.w():void");
    }

    public final void y(boolean z, boolean z2) {
        yi2 yi2Var = this.B0;
        if (yi2Var == null) {
            return;
        }
        yi2Var.a(z, z2);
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
                requirementToContact2 = oj7.s1(i).P2(this.y.id);
            }
            this.o0 = requirementToContact2 instanceof TL_account.requirementToContactPremium;
            this.p0 = si3.j(requirementToContact2);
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
            this.p0 = si3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof yx2) {
            yx2 yx2Var = (yx2) obj;
            this.G = yx2Var;
            this.E = null;
            this.y = null;
            if (this.m0 && yx2Var.m != null) {
                requirementToContact = oj7.s1(i).P2(this.G.m.id);
            }
            this.o0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.p0 = si3.j(requirementToContact);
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
