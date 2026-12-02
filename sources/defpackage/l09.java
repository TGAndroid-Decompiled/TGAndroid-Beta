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
public final class l09 extends gg0 implements as7, ptb {
    public final t51 A0;
    public final RectF B0;
    public final di2 C0;
    public boolean D0;
    public TLRPC.User E;
    public qic E0;
    public TLRPC.Chat F;
    public jic F0;
    public TLRPC.EncryptedChat G;
    public boolean G0;
    public fx2 H;
    public TextPaint H0;
    public long I;
    public TextPaint I0;
    public String J;
    public boolean J0;
    public int K;
    public final t51 K0;
    public TLRPC.FileLocation L;
    public final Paint L0;
    public boolean M;
    public final RectF M0;
    public boolean N;
    public nqb N0;
    public final int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public gq8 Q0;
    public StaticLayout R;
    public Drawable R0;
    public boolean S;
    public int S0;
    public int T;
    public int U;
    public int V;
    public zb1 W;
    public StaticLayout a0;
    public int b0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f;
    public int f0;
    public final int g0;
    public ed8 h;
    public int h0;
    public int i0;
    public StaticLayout j0;
    public boolean[] k0;
    public boolean l0;
    public boolean m0;
    public CharSequence n;
    public boolean n0;
    public final tm o0;
    public boolean p0;
    public long q0;
    public final ImageReceiver r;
    public boolean r0;
    public final oc0 s;
    public int s0;
    public StaticLayout t0;
    public final bm u0;
    public final bm v0;
    public CharSequence w;
    public final kcb w0;
    public final stb x;
    public final RectF x0;
    public TLRPC.TL_sponsoredPeer y;
    public nqb y0;
    public Paint z0;

    public l09(Context context, stb stbVar) {
        super(context);
        this.O = ygc.t0;
        this.g0 = ol.M(19.0f);
        this.o0 = new tm(this, 0L, 350L, j63.h);
        this.w0 = new kcb(null, false);
        this.x0 = new RectF();
        this.A0 = new t51(this);
        this.B0 = new RectF();
        this.J0 = true;
        this.K0 = new t51(this);
        this.L0 = new Paint(1);
        this.M0 = new RectF();
        this.S0 = vub.b;
        this.x = stbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.q0(ol.M(23.0f));
        this.s = new oc0((stb) null);
        di2 di2Var = new di2(21, stbVar, context);
        this.C0 = di2Var;
        di2Var.b(-1, xtb.d6, xtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var);
        bm bmVar = new bm(ol.M(20.0f), this);
        this.u0 = bmVar;
        bmVar.setCallback(this);
        bm bmVar2 = new bm(ol.M(20.0f), this);
        this.v0 = bmVar2;
        bmVar2.setCallback(this);
    }

    public final void A(boolean z, TLRPC.User user, TLRPC.Chat chat, boolean z2) {
        long j;
        boolean z3 = pf6.a0;
        bm bmVar = this.v0;
        bmVar.a = z3;
        int i = this.O;
        stb stbVar = this.x;
        if (user != null && this.G == null && !this.M && zg7.s1(i).r2(user.id)) {
            bmVar.g(null, z2);
            bmVar.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
        } else {
            if (this.J0) {
                if (z) {
                    bmVar.g(new po2(xtb.e1, xtb.i1, 0, 0), z2);
                    bmVar.k(null);
                } else if (user != null && !this.M && uh3.f(user.emoji_status) != 0) {
                    bmVar.j(uh3.f(user.emoji_status), z2);
                    bmVar.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
                }
            }
            if (this.J0 && chat != null && !this.M && uh3.f(chat.emoji_status) != 0) {
                bmVar.j(uh3.f(chat.emoji_status), z2);
                bmVar.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
            } else {
                if (this.J0 && user != null && !this.M) {
                    zg7.s1(i);
                    if (zg7.E2(user)) {
                        bmVar.g(hq8.d().e, z2);
                        bmVar.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
                    }
                }
                bmVar.g(null, z2);
                bmVar.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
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
        bm bmVar2 = this.u0;
        if (i2 != 0 && !this.M) {
            bmVar2.j(j, z2);
        } else {
            bmVar2.g(null, z2);
        }
        bmVar2.k(Integer.valueOf(xtb.v0(xtb.z9, stbVar)));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.z9));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.Z8));
        hashSet.add(Integer.valueOf(xtb.X8));
        hashSet.add(Integer.valueOf(xtb.A6));
        hashSet.add(Integer.valueOf(xtb.p6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            invalidate();
        } else if (i == es7.j3) {
            TLRPC.User user = this.E;
            TL_account.requirementToContactPaidMessages requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            requirementtocontactpaidmessages = null;
            int i3 = this.O;
            if (user != null) {
                if (this.n0) {
                    requirementtocontactpaidmessages = zg7.s1(i3).O2(this.E.id);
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
                            requirementtocontactpaidmessages = zg7.s1(i3).O2(this.H.m.id);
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
        es7.e().b(this, es7.l4);
        if (this.n0) {
            es7.e().b(this, es7.j3);
        }
        this.v0.a();
        this.u0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        es7.e().n(this, es7.l4);
        if (this.n0) {
            es7.e().n(this, es7.j3);
        }
        this.v0.b();
        this.u0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l09.onDraw(android.graphics.Canvas):void");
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
            sb.append(pf6.M0(2131754734, null));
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
                if (pf6.a0) {
                    M = (i3 - i) - ol.M(42.0f);
                } else {
                    M = ol.M(42.0f);
                }
                int M2 = ol.M(36.0f);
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
            di2Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), 1073741824));
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.O0) {
            M = ol.M(56.0f);
        } else {
            M = ol.M(60.0f) + (this.N ? 1 : 0);
        }
        setMeasuredDimension(size, M);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l09.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(TLRPC.TL_sponsoredPeer tL_sponsoredPeer) {
        this.y = tL_sponsoredPeer;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.J0 = z;
    }

    public void setOnSponsoredOptionsClick(jic jicVar) {
        this.F0 = jicVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.r0 == z) {
            return;
        }
        nqb nqbVar = this.N0;
        if (nqbVar == null) {
            nqbVar = new nqb(pf6.M0(2131752996, null), 14.0f, ol.o());
            this.N0 = nqbVar;
        }
        if (z) {
            i = ol.M(30.0f) + ((int) nqbVar.c);
        } else {
            i = 0;
        }
        if (pf6.a0) {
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
        z(0);
    }

    @Override
    public final void updateColors() {
        int i = this.S0;
        int i2 = vub.b;
        if (i != i2) {
            this.S0 = i2;
            try {
                z(0);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } else if (this.R != null && getMeasuredWidth() > 0) {
            v();
        }
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l09.v():void");
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.v0 != drawable && this.u0 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void x(boolean z, boolean z2) {
        di2 di2Var = this.C0;
        if (di2Var == null) {
            return;
        }
        di2Var.a(z, z2);
    }

    public final void y(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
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
                requirementToContact2 = zg7.s1(i).O2(this.E.id);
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
                requirementToContact = zg7.s1(i).O2(this.H.m.id);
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
        z(0);
    }

    public final void z(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l09.z(int):void");
    }
}
