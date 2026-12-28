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
public final class t39 extends hh0 implements uv7, tie {
    public qfe A0;
    public Paint B0;
    public final l61 C0;
    public final RectF D0;
    public final ji2 E0;
    public boolean F0;
    public d8f G0;
    public tub H;
    public w7f H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public ex2 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final l61 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public qfe P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public ot8 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public pc1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public mg8 f;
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
    public final wie w;
    public final an w0;
    public dpc x;
    public final an x0;
    public qzc y;
    public final qeb y0;
    public final RectF z0;

    public t39(Context context, wie wieVar) {
        super(context);
        this.Q = b6f.w0;
        this.i0 = nm.M(19.0f);
        this.q0 = new sn(this, 0L, 350L, h63.h);
        this.y0 = new qeb(null, false);
        this.z0 = new RectF();
        this.C0 = new l61(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new l61(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = cke.b;
        this.w = wieVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.o0(nm.M(23.0f));
        this.r = new sd0((wie) null);
        ji2 ji2Var = new ji2(21, wieVar, context);
        this.E0 = ji2Var;
        ji2Var.b(-1, aje.X5, aje.e7);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(3);
        addView(ji2Var);
        an anVar = new an(nm.M(20.0f), this);
        this.w0 = anVar;
        anVar.setCallback(this);
        an anVar2 = new an(nm.M(20.0f), this);
        this.x0 = anVar2;
        anVar2.setCallback(this);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.t9));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.j6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            invalidate();
        } else if (i == yv7.o3) {
            qzc qzcVar = this.y;
            slc slcVar = null;
            slcVar = null;
            slcVar = null;
            slcVar = null;
            int i3 = this.Q;
            if (qzcVar != null) {
                if (this.p0) {
                    slcVar = gj7.w1(i3).T2(this.y.id);
                }
            } else {
                tub tubVar = this.H;
                if (tubVar != null) {
                    if (tubVar.send_paid_messages_stars != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.stars_amount = tubVar.send_paid_messages_stars;
                        slcVar = tLObject;
                    }
                } else {
                    ex2 ex2Var = this.J;
                    if (ex2Var != null) {
                        if (this.p0 && ex2Var.m != null) {
                            slcVar = gj7.w1(i3).T2(this.J.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = slcVar instanceof vlc;
            if (this.r0 != z || this.s0 != fj3.j(slcVar)) {
                this.r0 = z;
                this.s0 = fj3.j(slcVar);
                invalidate();
            }
        }
    }

    public tub getChat() {
        return this.H;
    }

    public long getDialogId() {
        return this.K;
    }

    public qzc getUser() {
        return this.y;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.H();
        yv7.e().b(this, yv7.r4);
        if (this.p0) {
            yv7.e().b(this, yv7.o3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        yv7.e().n(this, yv7.r4);
        if (this.p0) {
            yv7.e().n(this, yv7.o3);
        }
        this.x0.b();
        this.w0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t39.onDraw(android.graphics.Canvas):void");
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
            sb.append(ki6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        ji2 ji2Var = this.E0;
        if (ji2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ji2Var.a.q);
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
            ji2 ji2Var = this.E0;
            if (ji2Var != null) {
                if (ki6.a0) {
                    M = (i3 - i) - nm.M(42.0f);
                } else {
                    M = nm.M(42.0f);
                }
                int M2 = nm.M(36.0f);
                ji2Var.layout(M, M2, ji2Var.getMeasuredWidth() + M, ji2Var.getMeasuredHeight() + M2);
            }
            if (z) {
                u();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        ji2 ji2Var = this.E0;
        if (ji2Var != null) {
            ji2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t39.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(dpc dpcVar) {
        this.x = dpcVar;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(w7f w7fVar) {
        this.H0 = w7fVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        qfe qfeVar = this.P0;
        if (qfeVar == null) {
            qfeVar = new qfe(ki6.M0(2131752966, null), 14.0f, nm.o());
            this.P0 = qfeVar;
        }
        if (z) {
            i = nm.M(30.0f) + ((int) qfeVar.c);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t39.u():void");
    }

    @Override
    public final void updateColors() {
        int i = this.U0;
        int i2 = cke.b;
        if (i != i2) {
            this.U0 = i2;
            try {
                x(0);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } else if (this.T != null && getMeasuredWidth() > 0) {
            u();
        }
    }

    public final void v(boolean z, boolean z2) {
        ji2 ji2Var = this.E0;
        if (ji2Var == null) {
            return;
        }
        ji2Var.a(z, z2);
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
        boolean z4 = obj instanceof qzc;
        int i = this.Q;
        slc slcVar = null;
        slc slcVar2 = null;
        slc slcVar3 = null;
        slcVar = null;
        if (z4) {
            this.y = (qzc) obj;
            this.H = null;
            this.J = null;
            if (this.p0) {
                slcVar2 = gj7.w1(i).T2(this.y.id);
            }
            this.r0 = slcVar2 instanceof vlc;
            this.s0 = fj3.j(slcVar2);
            if (this.F0 && this.y.bot_has_main_app) {
                z3 = true;
            } else {
                z3 = false;
            }
            setOpenBotButton(z3);
        } else if (obj instanceof tub) {
            tub tubVar = (tub) obj;
            this.H = tubVar;
            this.y = null;
            this.J = null;
            if (tubVar.send_paid_messages_stars != 0) {
                ?? tLObject = new TLObject();
                tLObject.stars_amount = tubVar.send_paid_messages_stars;
                slcVar3 = tLObject;
            }
            this.r0 = false;
            this.s0 = fj3.j(slcVar3);
            setOpenBotButton(false);
        } else if (obj instanceof ex2) {
            ex2 ex2Var = (ex2) obj;
            this.J = ex2Var;
            this.H = null;
            this.y = null;
            if (this.p0 && ex2Var.m != null) {
                slcVar = gj7.w1(i).T2(this.J.m.id);
            }
            this.r0 = slcVar instanceof vlc;
            this.s0 = fj3.j(slcVar);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t39.x(int):void");
    }

    public final void y(boolean z, qzc qzcVar, tub tubVar, boolean z2) {
        long j;
        boolean z3 = ki6.a0;
        an anVar = this.x0;
        anVar.a = z3;
        int i = this.Q;
        wie wieVar = this.w;
        if (qzcVar != null && this.I == null && !this.O && gj7.w1(i).v2(qzcVar.id)) {
            anVar.g(null, z2);
            anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
        } else {
            if (this.L0) {
                if (z) {
                    anVar.g(new vo2(aje.c1, aje.g1, 0, 0), z2);
                    anVar.k(null);
                } else if (qzcVar != null && !this.O && fj3.f(qzcVar.emoji_status) != 0) {
                    anVar.j(fj3.f(qzcVar.emoji_status), z2);
                    anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
                }
            }
            if (this.L0 && tubVar != null && !this.O && fj3.f(tubVar.emoji_status) != 0) {
                anVar.j(fj3.f(tubVar.emoji_status), z2);
                anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
            } else {
                if (this.L0 && qzcVar != null && !this.O) {
                    gj7.w1(i);
                    if (gj7.J2(qzcVar)) {
                        anVar.g(pt8.d().e, z2);
                        anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
                    }
                }
                anVar.g(null, z2);
                anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
            }
        }
        if (qzcVar != null) {
            j = fj3.c(qzcVar);
        } else if (tubVar != null) {
            j = fj3.c(tubVar);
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
        anVar2.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
    }
}
