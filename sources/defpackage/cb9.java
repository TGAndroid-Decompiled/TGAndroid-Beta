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
public final class cb9 extends ch0 implements r18, c6c {
    public y2c A0;
    public Paint B0;
    public final v61 C0;
    public final RectF D0;
    public final ck2 E0;
    public boolean F0;
    public yvc G0;
    public TLRPC.Chat H;
    public rvc H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public dz2 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final v61 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public y2c P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public p09 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public ed1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public nn8 f;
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
    public final hn q0;
    public final ld0 r;
    public boolean r0;
    public CharSequence s;
    public long s0;
    public boolean t0;
    public int u0;
    public StaticLayout v0;
    public final f6c w;
    public final pm w0;
    public TLRPC.TL_sponsoredPeer x;
    public final pm x0;
    public TLRPC.User y;
    public final job y0;
    public final RectF z0;

    public cb9(Context context, f6c f6cVar) {
        super(context);
        this.Q = ztc.w0;
        this.i0 = cm.M(19.0f);
        this.q0 = new hn(this, 0L, 350L, i83.h);
        this.y0 = new job(null, false);
        this.z0 = new RectF();
        this.C0 = new v61(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new v61(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = m7c.b;
        this.w = f6cVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.p0(cm.M(23.0f));
        this.r = new ld0((f6c) null);
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.E0 = ck2Var;
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(3);
        addView(ck2Var);
        pm pmVar = new pm(cm.M(20.0f), this);
        this.w0 = pmVar;
        pmVar.setCallback(this);
        pm pmVar2 = new pm(cm.M(20.0f), this);
        this.x0 = pmVar2;
        pmVar2.setCallback(this);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t9));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.j6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            invalidate();
        } else if (i == v18.l3) {
            TLRPC.User user = this.y;
            TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            int i3 = this.Q;
            if (user != null) {
                if (this.p0) {
                    requirementtocontactpaidmessages = ep7.s1(i3).P2(this.y.id);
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
                    dz2 dz2Var = this.J;
                    if (dz2Var != null) {
                        if (this.p0 && dz2Var.m != null) {
                            requirementtocontactpaidmessages = ep7.s1(i3).P2(this.J.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = requirementtocontactpaidmessages instanceof TL_account.requirementToContactPremium;
            if (this.r0 != z || this.s0 != gl3.j(requirementtocontactpaidmessages)) {
                this.r0 = z;
                this.s0 = gl3.j(requirementtocontactpaidmessages);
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
        v18.e().b(this, v18.n4);
        if (this.p0) {
            v18.e().b(this, v18.l3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        v18.e().n(this, v18.n4);
        if (this.p0) {
            v18.e().n(this, v18.l3);
        }
        this.x0.b();
        this.w0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb9.onDraw(android.graphics.Canvas):void");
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
            sb.append(on6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        ck2 ck2Var = this.E0;
        if (ck2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ck2Var.a.q);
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
            ck2 ck2Var = this.E0;
            if (ck2Var != null) {
                if (on6.a0) {
                    M = (i3 - i) - cm.M(42.0f);
                } else {
                    M = cm.M(42.0f);
                }
                int M2 = cm.M(36.0f);
                ck2Var.layout(M, M2, ck2Var.getMeasuredWidth() + M, ck2Var.getMeasuredHeight() + M2);
            }
            if (z) {
                v();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        ck2 ck2Var = this.E0;
        if (ck2Var != null) {
            ck2Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), 1073741824));
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.Q0) {
            M = cm.M(56.0f);
        } else {
            M = cm.M(60.0f) + (this.P ? 1 : 0);
        }
        setMeasuredDimension(size, M);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.x = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(rvc rvcVar) {
        this.H0 = rvcVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        y2c y2cVar = this.P0;
        if (y2cVar == null) {
            y2cVar = new y2c(on6.M0(2131752998, null), 14.0f, cm.o());
            this.P0 = y2cVar;
        }
        if (z) {
            i = cm.M(30.0f) + ((int) y2cVar.c);
        } else {
            i = 0;
        }
        if (on6.a0) {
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
        y(0);
    }

    @Override
    public final void updateColors() {
        int i = this.U0;
        int i2 = m7c.b;
        if (i != i2) {
            this.U0 = i2;
            try {
                y(0);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        } else if (this.T != null && getMeasuredWidth() > 0) {
            v();
        }
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb9.v():void");
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.x0 != drawable && this.w0 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(boolean z, boolean z2) {
        ck2 ck2Var = this.E0;
        if (ck2Var == null) {
            return;
        }
        ck2Var.a(z, z2);
    }

    public final void x(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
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
                requirementToContact2 = ep7.s1(i).P2(this.y.id);
            }
            this.r0 = requirementToContact2 instanceof TL_account.requirementToContactPremium;
            this.s0 = gl3.j(requirementToContact2);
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
            this.s0 = gl3.j(requirementtocontactpaidmessages);
            setOpenBotButton(false);
        } else if (obj instanceof dz2) {
            dz2 dz2Var = (dz2) obj;
            this.J = dz2Var;
            this.H = null;
            this.y = null;
            if (this.p0 && dz2Var.m != null) {
                requirementToContact = ep7.s1(i).P2(this.J.m.id);
            }
            this.r0 = requirementToContact instanceof TL_account.requirementToContactPremium;
            this.s0 = gl3.j(requirementToContact);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.I = encryptedChat;
        this.s = charSequence2;
        this.g0 = z;
        this.O = z2;
        y(0);
    }

    public final void y(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb9.y(int):void");
    }

    public final void z(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        long j;
        boolean z3 = on6.a0;
        pm pmVar = this.x0;
        pmVar.a = z3;
        int i = this.Q;
        f6c f6cVar = this.w;
        if (user != null && this.I == null && !this.O && ep7.s1(i).r2(user.id)) {
            pmVar.g(null, z2);
            pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
        } else {
            if (this.L0) {
                if (z) {
                    pmVar.g(new pq2(j6c.c1, j6c.g1, 0, 0), z2);
                    pmVar.k(null);
                } else if (user != null && !this.O && gl3.f(user.emoji_status) != 0) {
                    pmVar.j(gl3.f(user.emoji_status), z2);
                    pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
                }
            }
            if (this.L0 && chat != null && !this.O && gl3.f(chat.emoji_status) != 0) {
                pmVar.j(gl3.f(chat.emoji_status), z2);
                pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
            } else {
                if (this.L0 && user != null && !this.O) {
                    ep7.s1(i);
                    if (ep7.F2(user)) {
                        pmVar.g(q09.d().e, z2);
                        pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
                    }
                }
                pmVar.g(null, z2);
                pmVar.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
            }
        }
        if (user != null) {
            j = gl3.c(user);
        } else if (chat != null) {
            j = gl3.c(chat);
        } else {
            j = 0;
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pm pmVar2 = this.w0;
        if (i2 != 0 && !this.O) {
            pmVar2.j(j, z2);
        } else {
            pmVar2.g(null, z2);
        }
        pmVar2.k(Integer.valueOf(j6c.u0(j6c.t9, f6cVar)));
    }
}
