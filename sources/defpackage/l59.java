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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l59 extends hh0 implements ax7, rle {
    public mie A0;
    public Paint B0;
    public final m61 C0;
    public final RectF D0;
    public final ki2 E0;
    public boolean F0;
    public ubf G0;
    public bxb H;
    public nbf H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public gx2 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final m61 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public mie P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public gv8 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public qc1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public fi8 f;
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
    public final sn q0;
    public final sd0 r;
    public boolean r0;
    public CharSequence s;
    public long s0;
    public boolean t0;
    public int u0;
    public StaticLayout v0;
    public final ule w;
    public final an w0;
    public vrc x;
    public final an x0;
    public k2d y;
    public final jgb y0;
    public final RectF z0;

    public l59(Context context, ule uleVar) {
        super(context);
        this.Q = t9f.w0;
        this.i0 = nm.M(19.0f);
        this.q0 = new sn(this, 0L, 350L, i63.h);
        this.y0 = new jgb(null, false);
        this.z0 = new RectF();
        this.C0 = new m61(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new m61(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = ane.b;
        this.w = uleVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.o0(nm.M(23.0f));
        this.r = new sd0((ule) null);
        ki2 ki2Var = new ki2(21, uleVar, context);
        this.E0 = ki2Var;
        ki2Var.b(-1, yle.X5, yle.e7);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(3);
        addView(ki2Var);
        an anVar = new an(nm.M(20.0f), this);
        this.w0 = anVar;
        anVar.setCallback(this);
        an anVar2 = new an(nm.M(20.0f), this);
        this.x0 = anVar2;
        anVar2.setCallback(this);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.j6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            invalidate();
        } else if (i == ex7.o3) {
            k2d k2dVar = this.y;
            koc kocVar = null;
            kocVar = null;
            kocVar = null;
            kocVar = null;
            int i3 = this.Q;
            if (k2dVar != null) {
                if (this.p0) {
                    kocVar = mk7.w1(i3).R2(this.y.id);
                }
            } else {
                bxb bxbVar = this.H;
                if (bxbVar != null) {
                    if (bxbVar.send_paid_messages_stars != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.stars_amount = bxbVar.send_paid_messages_stars;
                        kocVar = tLObject;
                    }
                } else {
                    gx2 gx2Var = this.J;
                    if (gx2Var != null) {
                        if (this.p0 && gx2Var.m != null) {
                            kocVar = mk7.w1(i3).R2(this.J.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = kocVar instanceof noc;
            if (this.r0 != z || this.s0 != gj3.j(kocVar)) {
                this.r0 = z;
                this.s0 = gj3.j(kocVar);
                invalidate();
            }
        }
    }

    public bxb getChat() {
        return this.H;
    }

    public long getDialogId() {
        return this.K;
    }

    public k2d getUser() {
        return this.y;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.H();
        ex7.e().b(this, ex7.r4);
        if (this.p0) {
            ex7.e().b(this, ex7.o3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        ex7.e().n(this, ex7.r4);
        if (this.p0) {
            ex7.e().n(this, ex7.o3);
        }
        this.x0.b();
        this.w0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l59.onDraw(android.graphics.Canvas):void");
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
            sb.append(fj6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        ki2 ki2Var = this.E0;
        if (ki2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ki2Var.a.q);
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
            ki2 ki2Var = this.E0;
            if (ki2Var != null) {
                if (fj6.a0) {
                    M = (i3 - i) - nm.M(42.0f);
                } else {
                    M = nm.M(42.0f);
                }
                int M2 = nm.M(36.0f);
                ki2Var.layout(M, M2, ki2Var.getMeasuredWidth() + M, ki2Var.getMeasuredHeight() + M2);
            }
            if (z) {
                u();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        ki2 ki2Var = this.E0;
        if (ki2Var != null) {
            ki2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824));
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.Q0) {
            M = nm.M(56.0f);
        } else {
            M = nm.M(60.0f) + (this.P ? 1 : 0);
        }
        setMeasuredDimension(size, M);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l59.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(vrc vrcVar) {
        this.x = vrcVar;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(nbf nbfVar) {
        this.H0 = nbfVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        mie mieVar = this.P0;
        if (mieVar == null) {
            mieVar = new mie(fj6.M0(2131752966, null), 14.0f, nm.o());
            this.P0 = mieVar;
        }
        if (z) {
            i = nm.M(30.0f) + ((int) mieVar.c);
        } else {
            i = 0;
        }
        if (fj6.a0) {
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

    public final void u() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l59.u():void");
    }

    @Override
    public final void updateColors() {
        int i = this.U0;
        int i2 = ane.b;
        if (i != i2) {
            this.U0 = i2;
            try {
                x(0);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } else if (this.T != null && getMeasuredWidth() > 0) {
            u();
        }
    }

    public final void v(boolean z, boolean z2) {
        ki2 ki2Var = this.E0;
        if (ki2Var == null) {
            return;
        }
        ki2Var.a(z, z2);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.x0 != drawable && this.w0 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        boolean z3;
        this.h = charSequence;
        boolean z4 = obj instanceof k2d;
        int i = this.Q;
        koc kocVar = null;
        koc kocVar2 = null;
        koc kocVar3 = null;
        kocVar = null;
        if (z4) {
            this.y = (k2d) obj;
            this.H = null;
            this.J = null;
            if (this.p0) {
                kocVar2 = mk7.w1(i).R2(this.y.id);
            }
            this.r0 = kocVar2 instanceof noc;
            this.s0 = gj3.j(kocVar2);
            if (this.F0 && this.y.bot_has_main_app) {
                z3 = true;
            } else {
                z3 = false;
            }
            setOpenBotButton(z3);
        } else if (obj instanceof bxb) {
            bxb bxbVar = (bxb) obj;
            this.H = bxbVar;
            this.y = null;
            this.J = null;
            if (bxbVar.send_paid_messages_stars != 0) {
                ?? tLObject = new TLObject();
                tLObject.stars_amount = bxbVar.send_paid_messages_stars;
                kocVar3 = tLObject;
            }
            this.r0 = false;
            this.s0 = gj3.j(kocVar3);
            setOpenBotButton(false);
        } else if (obj instanceof gx2) {
            gx2 gx2Var = (gx2) obj;
            this.J = gx2Var;
            this.H = null;
            this.y = null;
            if (this.p0 && gx2Var.m != null) {
                kocVar = mk7.w1(i).R2(this.J.m.id);
            }
            this.r0 = kocVar instanceof noc;
            this.s0 = gj3.j(kocVar);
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

    public final void x(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l59.x(int):void");
    }

    public final void y(boolean z, k2d k2dVar, bxb bxbVar, boolean z2) {
        long j;
        boolean z3 = fj6.a0;
        an anVar = this.x0;
        anVar.a = z3;
        int i = this.Q;
        ule uleVar = this.w;
        if (k2dVar != null && this.I == null && !this.O && mk7.w1(i).v2(k2dVar.id)) {
            anVar.g(null, z2);
            anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
        } else {
            if (this.L0) {
                if (z) {
                    anVar.g(new wo2(yle.c1, yle.g1, 0, 0), z2);
                    anVar.k(null);
                } else if (k2dVar != null && !this.O && gj3.f(k2dVar.emoji_status) != 0) {
                    anVar.j(gj3.f(k2dVar.emoji_status), z2);
                    anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
                }
            }
            if (this.L0 && bxbVar != null && !this.O && gj3.f(bxbVar.emoji_status) != 0) {
                anVar.j(gj3.f(bxbVar.emoji_status), z2);
                anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
            } else {
                if (this.L0 && k2dVar != null && !this.O) {
                    mk7.w1(i);
                    if (mk7.J2(k2dVar)) {
                        anVar.g(hv8.d().e, z2);
                        anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
                    }
                }
                anVar.g(null, z2);
                anVar.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
            }
        }
        if (k2dVar != null) {
            j = gj3.c(k2dVar);
        } else if (bxbVar != null) {
            j = gj3.c(bxbVar);
        } else {
            j = 0;
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        an anVar2 = this.w0;
        if (i2 != 0 && !this.O) {
            anVar2.j(j, z2);
        } else {
            anVar2.g(null, z2);
        }
        anVar2.k(Integer.valueOf(yle.u0(yle.t9, uleVar)));
    }
}
