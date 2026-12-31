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
public final class f09 extends bh0 implements ss7, tue {
    public ore A0;
    public Paint B0;
    public final a61 C0;
    public final RectF D0;
    public final xg2 E0;
    public boolean F0;
    public yjf G0;
    public iqb H;
    public rjf H0;
    public TLRPC.EncryptedChat I;
    public boolean I0;
    public rv2 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final a61 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public ore P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public jq8 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public bc1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public jd8 f;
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
    public final un q0;
    public final nd0 r;
    public boolean r0;
    public CharSequence s;
    public long s0;
    public boolean t0;
    public int u0;
    public StaticLayout v0;
    public final wue w;
    public final cn w0;
    public ewc x;
    public final cn x0;
    public s8d y;
    public final f9b y0;
    public final RectF z0;

    public f09(Context context, wue wueVar) {
        super(context);
        this.Q = zhf.w0;
        this.i0 = pm.M(19.0f);
        this.q0 = new un(this, 0L, 350L, t43.h);
        this.y0 = new f9b(null, false);
        this.z0 = new RectF();
        this.C0 = new a61(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new a61(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = bwe.b;
        this.w = wueVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.o0(pm.M(23.0f));
        this.r = new nd0((wue) null);
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.E0 = xg2Var;
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        addView(xg2Var);
        cn cnVar = new cn(pm.M(20.0f), this);
        this.w0 = cnVar;
        cnVar.setCallback(this);
        cn cnVar2 = new cn(pm.M(20.0f), this);
        this.x0 = cnVar2;
        cnVar2.setCallback(this);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.t9));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.j6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            invalidate();
        } else if (i == ws7.o3) {
            s8d s8dVar = this.y;
            nrc nrcVar = null;
            nrcVar = null;
            nrcVar = null;
            nrcVar = null;
            int i3 = this.Q;
            if (s8dVar != null) {
                if (this.p0) {
                    nrcVar = gg7.w1(i3).R2(this.y.id);
                }
            } else {
                iqb iqbVar = this.H;
                if (iqbVar != null) {
                    if (iqbVar.send_paid_messages_stars != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.stars_amount = iqbVar.send_paid_messages_stars;
                        nrcVar = tLObject;
                    }
                } else {
                    rv2 rv2Var = this.J;
                    if (rv2Var != null) {
                        if (this.p0 && rv2Var.m != null) {
                            nrcVar = gg7.w1(i3).R2(this.J.m.id);
                        }
                    } else {
                        return;
                    }
                }
            }
            boolean z = nrcVar instanceof qrc;
            if (this.r0 != z || this.s0 != nth.j(nrcVar)) {
                this.r0 = z;
                this.s0 = nth.j(nrcVar);
                invalidate();
            }
        }
    }

    public iqb getChat() {
        return this.H;
    }

    public long getDialogId() {
        return this.K;
    }

    public s8d getUser() {
        return this.y;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.H();
        ws7.e().b(this, ws7.r4);
        if (this.p0) {
            ws7.e().b(this, ws7.o3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        ws7.e().n(this, ws7.r4);
        if (this.p0) {
            ws7.e().n(this, ws7.o3);
        }
        this.x0.b();
        this.w0.b();
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f09.onDraw(android.graphics.Canvas):void");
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
            sb.append(rf6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        xg2 xg2Var = this.E0;
        if (xg2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(xg2Var.a.q);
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
            xg2 xg2Var = this.E0;
            if (xg2Var != null) {
                if (rf6.a0) {
                    M = (i3 - i) - pm.M(42.0f);
                } else {
                    M = pm.M(42.0f);
                }
                int M2 = pm.M(36.0f);
                xg2Var.layout(M, M2, xg2Var.getMeasuredWidth() + M, xg2Var.getMeasuredHeight() + M2);
            }
            if (z) {
                t();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        xg2 xg2Var = this.E0;
        if (xg2Var != null) {
            xg2Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), 1073741824));
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.Q0) {
            M = pm.M(56.0f);
        } else {
            M = pm.M(60.0f) + (this.P ? 1 : 0);
        }
        setMeasuredDimension(size, M);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f09.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAd(ewc ewcVar) {
        this.x = ewcVar;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(rjf rjfVar) {
        this.H0 = rjfVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        ore oreVar = this.P0;
        if (oreVar == null) {
            oreVar = new ore(rf6.M0(2131752966, null), 14.0f, pm.o());
            this.P0 = oreVar;
        }
        if (z) {
            i = pm.M(30.0f) + ((int) oreVar.c);
        } else {
            i = 0;
        }
        if (rf6.a0) {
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
        w(0);
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f09.t():void");
    }

    public final void u(boolean z, boolean z2) {
        xg2 xg2Var = this.E0;
        if (xg2Var == null) {
            return;
        }
        xg2Var.a(z, z2);
    }

    @Override
    public final void updateColors() {
        int i = this.U0;
        int i2 = bwe.b;
        if (i != i2) {
            this.U0 = i2;
            try {
                w(0);
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } else if (this.T != null && getMeasuredWidth() > 0) {
            t();
        }
    }

    public final void v(Object obj, TLRPC.EncryptedChat encryptedChat, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        boolean z3;
        this.h = charSequence;
        boolean z4 = obj instanceof s8d;
        int i = this.Q;
        nrc nrcVar = null;
        nrc nrcVar2 = null;
        nrc nrcVar3 = null;
        nrcVar = null;
        if (z4) {
            this.y = (s8d) obj;
            this.H = null;
            this.J = null;
            if (this.p0) {
                nrcVar2 = gg7.w1(i).R2(this.y.id);
            }
            this.r0 = nrcVar2 instanceof qrc;
            this.s0 = nth.j(nrcVar2);
            if (this.F0 && this.y.bot_has_main_app) {
                z3 = true;
            } else {
                z3 = false;
            }
            setOpenBotButton(z3);
        } else if (obj instanceof iqb) {
            iqb iqbVar = (iqb) obj;
            this.H = iqbVar;
            this.y = null;
            this.J = null;
            if (iqbVar.send_paid_messages_stars != 0) {
                ?? tLObject = new TLObject();
                tLObject.stars_amount = iqbVar.send_paid_messages_stars;
                nrcVar3 = tLObject;
            }
            this.r0 = false;
            this.s0 = nth.j(nrcVar3);
            setOpenBotButton(false);
        } else if (obj instanceof rv2) {
            rv2 rv2Var = (rv2) obj;
            this.J = rv2Var;
            this.H = null;
            this.y = null;
            if (this.p0 && rv2Var.m != null) {
                nrcVar = gg7.w1(i).R2(this.J.m.id);
            }
            this.r0 = nrcVar instanceof qrc;
            this.s0 = nth.j(nrcVar);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.I = encryptedChat;
        this.s = charSequence2;
        this.g0 = z;
        this.O = z2;
        w(0);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.x0 != drawable && this.w0 != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f09.w(int):void");
    }

    public final void x(boolean z, s8d s8dVar, iqb iqbVar, boolean z2) {
        long j;
        boolean z3 = rf6.a0;
        cn cnVar = this.x0;
        cnVar.a = z3;
        int i = this.Q;
        wue wueVar = this.w;
        if (s8dVar != null && this.I == null && !this.O && gg7.w1(i).v2(s8dVar.id)) {
            cnVar.g(null, z2);
            cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
        } else {
            if (this.L0) {
                if (z) {
                    cnVar.g(new in2(ave.c1, ave.g1, 0, 0), z2);
                    cnVar.k(null);
                } else if (s8dVar != null && !this.O && nth.f(s8dVar.emoji_status) != 0) {
                    cnVar.j(nth.f(s8dVar.emoji_status), z2);
                    cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
                }
            }
            if (this.L0 && iqbVar != null && !this.O && nth.f(iqbVar.emoji_status) != 0) {
                cnVar.j(nth.f(iqbVar.emoji_status), z2);
                cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
            } else {
                if (this.L0 && s8dVar != null && !this.O) {
                    gg7.w1(i);
                    if (gg7.J2(s8dVar)) {
                        cnVar.g(kq8.d().e, z2);
                        cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
                    }
                }
                cnVar.g(null, z2);
                cnVar.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
            }
        }
        if (s8dVar != null) {
            j = nth.c(s8dVar);
        } else if (iqbVar != null) {
            j = nth.c(iqbVar);
        } else {
            j = 0;
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cn cnVar2 = this.w0;
        if (i2 != 0 && !this.O) {
            cnVar2.j(j, z2);
        } else {
            cnVar2.g(null, z2);
        }
        cnVar2.k(Integer.valueOf(ave.u0(ave.t9, wueVar)));
    }
}
