package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class qx5 extends njc implements nt7 {
    public final lm6 J1;
    public final px5 K1;
    public final gd L1;
    public final mx5 M1;
    public int N1;
    public int O1;
    public int P1;
    public int Q1;
    public int R1;
    public int S1;
    public AnimatorSet T1;
    public final ArrayList U1;
    public final lm6 V1;
    public boolean W1;
    public float X1;
    public ValueAnimator Y1;
    public ch5 Z1;
    public int a2;
    public og5 b2;
    public kw3 c2;
    public ArrayList d2;
    public int e2;
    public final float f2;
    public final e g2;
    public final g6 h2;
    public int i2;
    public final at4 j2;
    public int k2;
    public final long l2;
    public boolean m2;
    public float n2;
    public boolean o2;
    public TLRPC.TL_chatInviteExported p2;

    public qx5(Context context, int i, lm6 lm6Var, long j, e eVar, hvb hvbVar) {
        super(i, hvbVar, context);
        this.U1 = new ArrayList();
        this.V1 = new lm6();
        this.X1 = 0.0f;
        this.h2 = new g6(this, (byte) 7);
        this.J1 = lm6Var;
        this.w1 = false;
        this.g2 = eVar;
        this.l2 = j;
        F();
        this.r1.L.setHint(ag6.M0(2131745442, null));
        this.f2 = ViewConfiguration.get(context).getScaledTouchSlop();
        mx5 mx5Var = new mx5(this);
        this.M1 = mx5Var;
        this.k1 = mx5Var;
        y2a y2aVar = this.j1;
        kx5 kx5Var = new kx5(this);
        this.l1 = kx5Var;
        y2aVar.setAdapter(kx5Var);
        this.p1.e(false, false);
        this.p1.setVisibility(8);
        ArrayList arrayList = ix2.r(i).f0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User X1 = kh7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (X1 != null && !X1.self && !X1.deleted) {
                this.U1.add(X1);
            }
        }
        px5 px5Var = new px5(this, context);
        this.K1 = px5Var;
        this.j1.setOnItemClickListener(new qh1(this, j, eVar, lm6Var, context));
        y2a y2aVar2 = this.j1;
        yd3 yd3Var = new yd3();
        yd3Var.o = j63.f;
        yd3Var.e = (short) 150;
        yd3Var.c = (short) 150;
        yd3Var.d = (short) 150;
        this.d0 = false;
        y2aVar2.setItemAnimator(yd3Var);
        J0();
        gd gdVar = new gd(this, context, (byte) 3);
        this.L1 = gdVar;
        gdVar.setVisibility(8);
        gdVar.setClipChildren(false);
        gdVar.addView(px5Var);
        this.b.addView(gdVar);
        at4 at4Var = new at4(hvbVar, context, false);
        this.j2 = at4Var;
        at4Var.setImageResource(2131231201);
        at4Var.setOnClickListener(new lg(this, context, j, (byte) 4));
        at4Var.e(false, false);
        at4Var.setContentDescription(ag6.M0(2131747928, null));
        this.b.addView(at4Var, at4.b());
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).topMargin = pl.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).leftMargin = pl.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).rightMargin = pl.M(4.0f);
    }

    @Override
    public final void B0(String str) {
        mx5 mx5Var = this.M1;
        if (mx5Var.h != null) {
            Utilities.g.a(mx5Var.h);
            mx5Var.h = null;
        }
        mx5Var.c.clear();
        mx5Var.d.clear();
        mx5Var.e.f(null, null);
        mx5Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        mx5Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        y2a y2aVar = mx5Var.n.j1;
        if (!isEmpty) {
            yd9 adapter = y2aVar.getAdapter();
            qx5 qx5Var = mx5Var.n;
            sd9 sd9Var = qx5Var.k1;
            if (adapter != sd9Var) {
                qx5Var.j1.setAdapter(sd9Var);
            }
            mx5Var.n.p1.e(true, false);
            vq3 vq3Var = Utilities.g;
            lx5 lx5Var = new lx5(mx5Var, str, (byte) 0);
            mx5Var.h = lx5Var;
            vq3Var.c(lx5Var, 300L);
            return;
        }
        yd9 adapter2 = y2aVar.getAdapter();
        qx5 qx5Var2 = mx5Var.n;
        sd9 sd9Var2 = qx5Var2.l1;
        if (adapter2 != sd9Var2) {
            qx5Var2.j1.setAdapter(sd9Var2);
        }
    }

    @Override
    public final void E() {
        super.E();
        if (this.m2) {
            Activity X = pl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
                if (eVar instanceof bw1) {
                    ((bw1) eVar).ia(true, true);
                }
            }
        }
    }

    public boolean H0() {
        return true;
    }

    public final void I0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (this.V1.m() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.W1 != z2) {
            ValueAnimator valueAnimator = this.Y1;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.Y1.cancel();
            }
            this.W1 = z2;
            gd gdVar = this.L1;
            if (z2) {
                gdVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.X1;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.Y1 = ofFloat;
                ofFloat.addUpdateListener(new zb4(this, (byte) 20));
                this.Y1.addListener(new ki4((byte) 9, this, z2));
                this.Y1.setDuration(150L);
                this.Y1.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.X1 = f;
                this.b.invalidate();
                if (!z2) {
                    gdVar.setVisibility(8);
                }
            }
            if (!this.W1 && this.c2 == null) {
                z3 = false;
            }
            this.j2.e(z3, z);
        }
    }

    public final void J0() {
        int i;
        this.O1 = -1;
        this.P1 = -1;
        this.N1 = -1;
        this.Q1 = -1;
        boolean z = true;
        this.S1 = 1;
        if (this.c2 == null) {
            kh7 s1 = kh7.s1(this.a);
            long j = this.l2;
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
            TLRPC.ChatFull N0 = kh7.s1(this.a).N0(j);
            if ((M0 == null || TextUtils.isEmpty(ne2.K(M0, false))) && (N0 == null || N0.exported_invite == null)) {
                z = H0();
            }
            if (z) {
                int i2 = this.S1;
                this.S1 = i2 + 1;
                this.N1 = i2;
            }
            ArrayList arrayList = this.U1;
            int size = arrayList.size();
            int i3 = this.S1;
            if (size != 0) {
                this.O1 = i3;
                i = arrayList.size() + i3;
                this.S1 = i;
                this.P1 = i;
            } else {
                i = i3 + 1;
                this.S1 = i;
                this.Q1 = i3;
            }
        } else {
            int size2 = this.d2.size();
            int i4 = this.S1;
            if (size2 != 0) {
                this.O1 = i4;
                i = this.d2.size() + i4;
                this.S1 = i;
                this.P1 = i;
            } else {
                i = i4 + 1;
                this.S1 = i;
                this.Q1 = i4;
            }
        }
        this.S1 = i + 1;
        this.R1 = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.r && this.c2 != null && this.d2.isEmpty()) {
            this.d2 = new ArrayList(kh7.s1(this.a).F);
            this.l1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        rt7.f(this.a).n(this, rt7.r);
    }

    @Override
    public final ljc y0(Context context) {
        return new ix5(this, context);
    }

    @Override
    public final void z0(MotionEvent motionEvent, m7 m7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.n2 = this.t1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.n2) < this.f2 && !this.m2) {
            Activity X = pl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof bw1) {
                boolean ea = ((bw1) eVar).ea();
                this.m2 = true;
                oh5 oh5Var = new oh5(this, m7Var, (byte) 14);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                pl.f3(oh5Var, j);
                return;
            }
            this.m2 = true;
            r0(true);
            m7Var.requestFocus();
            pl.e3(new hx5(m7Var, (byte) 0));
        }
    }
}
