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
public final class ub9 extends di0 implements r28, w6c {
    public t3c A0;
    public Paint B0;
    public final t71 C0;
    public final RectF D0;
    public final dl2 E0;
    public boolean F0;
    public cxc G0;
    public TLRPC.Chat H;
    public vwc H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public e03 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final t71 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public t3c P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public d19 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public be1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public zn8 f;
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
    public final io q0;
    public final le0 r;
    public boolean r0;
    public CharSequence s;
    public long s0;
    public boolean t0;
    public int u0;
    public StaticLayout v0;
    public final z6c w;
    public final pn w0;
    public TLRPC.TL_sponsoredPeer x;
    public final pn x0;
    public TLRPC.User y;
    public final ipb y0;
    public final RectF z0;

    public ub9(Context context, z6c z6cVar) {
        super(context);
        this.Q = yuc.w0;
        this.i0 = cn.M(19.0f);
        this.q0 = new io(this, 0L, 350L, k93.h);
        this.y0 = new ipb(null, false);
        this.z0 = new RectF();
        this.C0 = new t71(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new t71(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = f8c.b;
        this.w = z6cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.p0(cn.M(23.0f));
        this.r = new le0((z6c) null);
        dl2 dl2Var = new dl2(21, z6cVar, context);
        this.E0 = dl2Var;
        dl2Var.b(-1, d7c.X5, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(3);
        addView(dl2Var);
        pn pnVar = new pn(cn.M(20.0f), this);
        this.w0 = pnVar;
        pnVar.setCallback(this);
        pn pnVar2 = new pn(cn.M(20.0f), this);
        this.x0 = pnVar2;
        pnVar2.setCallback(this);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.t9));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.T8));
        hashSet.add(Integer.valueOf(d7c.R8));
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.j6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            invalidate();
        } else if (i == v28.o3) {
            TLRPC.User user = this.y;
            TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            int i3 = this.Q;
            if (user != null) {
                if (this.p0) {
                    requirementtocontactpaidmessages = cq7.w1(i3).T2(this.y.id);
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
                    e03 e03Var = this.J;
                    if (e03Var != null) {
                        if (this.p0 && e03Var.m != null) {
                            requirementtocontactpaidmessages = cq7.w1(i3).T2(this.J.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = requirementtocontactpaidmessages instanceof TL_account.requirementToContactPremium;
            if (this.r0 != z || this.s0 != im3.j(requirementtocontactpaidmessages)) {
                this.r0 = z;
                this.s0 = im3.j(requirementtocontactpaidmessages);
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
        v28.e().b(this, v28.r4);
        if (this.p0) {
            v28.e().b(this, v28.o3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        v28.e().n(this, v28.r4);
        if (this.p0) {
            v28.e().n(this, v28.o3);
        }
        this.x0.b();
        this.w0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub9.onDraw(android.graphics.Canvas):void");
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
            sb.append(uo6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        dl2 dl2Var = this.E0;
        if (dl2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(dl2Var.a.q);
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
            dl2 dl2Var = this.E0;
            if (dl2Var != null) {
                if (uo6.a0) {
                    M = (i3 - i) - cn.M(42.0f);
                } else {
                    M = cn.M(42.0f);
                }
                int M2 = cn.M(36.0f);
                dl2Var.layout(M, M2, dl2Var.getMeasuredWidth() + M, dl2Var.getMeasuredHeight() + M2);
            }
            if (z) {
                t();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        dl2 dl2Var = this.E0;
        if (dl2Var != null) {
            dl2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), 1073741824));
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.Q0) {
            M = cn.M(56.0f);
        } else {
            M = cn.M(60.0f) + (this.P ? 1 : 0);
        }
        setMeasuredDimension(size, M);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.x = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(vwc vwcVar) {
        this.H0 = vwcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        t3c t3cVar = this.P0;
        if (t3cVar == null) {
            t3cVar = new t3c(uo6.M0(2131752966, null), 14.0f, cn.o());
            this.P0 = t3cVar;
        }
        if (z) {
            i = cn.M(30.0f) + ((int) t3cVar.c);
        } else {
            i = 0;
        }
        if (uo6.a0) {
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
        x(0);
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub9.t():void");
    }

    public final void u(boolean z, boolean z2) {
        dl2 dl2Var = this.E0;
        if (dl2Var == null) {
            return;
        }
        dl2Var.a(z, z2);
    }

    @Override
    public final void updateColors() {
        int i = this.U0;
        int i2 = f8c.b;
        if (i != i2) {
            this.U0 = i2;
            try {
                x(0);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        } else if (this.T != null && getMeasuredWidth() > 0) {
            t();
        }
    }

    public final void v(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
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
                requirementToContact2 = cq7.w1(i).T2(this.y.id);
            }
            this.r0 = requirementToContact2 instanceof TL_account.requirementToContactPremium;
            this.s0 = im3.j(requirementToContact2);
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
            this.s0 = im3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof e03) {
            e03 e03Var = (e03) obj;
            this.J = e03Var;
            this.H = null;
            this.y = null;
            if (this.p0 && e03Var.m != null) {
                requirementToContact = cq7.w1(i).T2(this.J.m.id);
            }
            this.r0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.s0 = im3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.I = encryptedChat;
        this.s = charSequence2;
        this.g0 = z;
        this.O = z2;
        x(0);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.x0 != drawable && this.w0 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void x(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub9.x(int):void");
    }

    public final void y(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        long j;
        boolean z3 = uo6.a0;
        pn pnVar = this.x0;
        pnVar.a = z3;
        int i = this.Q;
        z6c z6cVar = this.w;
        if (user != null && this.I == null && !this.O && cq7.w1(i).v2(user.id)) {
            pnVar.g(null, z2);
            pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
        } else {
            if (this.L0) {
                if (z) {
                    pnVar.g(new qr2(d7c.c1, d7c.g1, 0, 0), z2);
                    pnVar.k(null);
                } else if (user != null && !this.O && im3.f(user.emoji_status) != 0) {
                    pnVar.j(im3.f(user.emoji_status), z2);
                    pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
                }
            }
            if (this.L0 && chat != null && !this.O && im3.f(chat.emoji_status) != 0) {
                pnVar.j(im3.f(chat.emoji_status), z2);
                pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
            } else {
                if (this.L0 && user != null && !this.O) {
                    cq7.w1(i);
                    if (cq7.J2(user)) {
                        pnVar.g(e19.d().e, z2);
                        pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
                    }
                }
                pnVar.g(null, z2);
                pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
            }
        }
        if (user != null) {
            j = im3.c(user);
        } else if (chat != null) {
            j = im3.c(chat);
        } else {
            j = 0;
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pn pnVar2 = this.w0;
        if (i2 != 0 && !this.O) {
            pnVar2.j(j, z2);
        } else {
            pnVar2.g(null, z2);
        }
        pnVar2.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
    }
}
