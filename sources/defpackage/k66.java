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
public class k66 extends rxc implements f38 {
    public final mv6 M1;
    public final j66 N1;
    public final le O1;
    public final g66 P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public int U1;
    public int V1;
    public AnimatorSet W1;
    public final ArrayList X1;
    public final mv6 Y1;
    public boolean Z1;
    public float a2;
    public ValueAnimator b2;
    public lp5 c2;
    public int d2;
    public yo5 e2;
    public ay3 f2;
    public ArrayList g2;
    public int h2;
    public final float i2;
    public final e j2;
    public final h6 k2;
    public int l2;
    public final wy4 m2;
    public int n2;
    public final long o2;
    public boolean p2;
    public float q2;
    public boolean r2;
    public TLRPC.TL_chatInviteExported s2;

    public k66(Context context, int i, mv6 mv6Var, long j, e eVar, h8c h8cVar) {
        super(i, h8cVar, context);
        this.X1 = new ArrayList();
        this.Y1 = new mv6();
        this.a2 = 0.0f;
        this.k2 = new h6(this, (byte) 7);
        this.M1 = mv6Var;
        this.z1 = false;
        this.j2 = eVar;
        this.o2 = j;
        E();
        this.u1.O.setHint(xo6.M0(2131745329, null));
        this.i2 = ViewConfiguration.get(context).getScaledTouchSlop();
        g66 g66Var = new g66(this);
        this.P1 = g66Var;
        this.n1 = g66Var;
        bea beaVar = this.m1;
        e66 e66Var = new e66(this);
        this.o1 = e66Var;
        beaVar.setAdapter(e66Var);
        this.s1.e(false, false);
        this.s1.setVisibility(8);
        ArrayList arrayList = j03.r(i).i0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (a2 != null && !a2.self && !a2.deleted) {
                this.X1.add(a2);
            }
        }
        j66 j66Var = new j66(this, context);
        this.N1 = j66Var;
        this.m1.setOnItemClickListener(new tj1(this, j, eVar, mv6Var, context));
        bea beaVar2 = this.m1;
        th3 th3Var = new th3();
        th3Var.o = m93.f;
        th3Var.e = (short) 150;
        th3Var.c = (short) 150;
        th3Var.d = (short) 150;
        this.g0 = false;
        beaVar2.setItemAnimator(th3Var);
        K0();
        le leVar = new le(this, context, (byte) 3);
        this.O1 = leVar;
        leVar.setVisibility(8);
        leVar.setClipChildren(false);
        leVar.addView(j66Var);
        this.b.addView(leVar);
        wy4 wy4Var = new wy4(h8cVar, context, false);
        this.m2 = wy4Var;
        wy4Var.setImageResource(2131231204);
        wy4Var.setOnClickListener(new yh(this, context, j, (byte) 4));
        wy4Var.e(false, false);
        wy4Var.setContentDescription(xo6.M0(2131747816, null));
        this.b.addView(wy4Var, wy4.b());
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).topMargin = cn.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).leftMargin = cn.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).rightMargin = cn.M(4.0f);
    }

    @Override
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.q2 = this.w1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.q2) < this.i2 && !this.p2) {
            Activity X = cn.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof yx1) {
                boolean la = ((yx1) eVar).la();
                this.p2 = true;
                ef5 ef5Var = new ef5(this, n7Var, (byte) 25);
                if (la) {
                    j = 200;
                } else {
                    j = 0;
                }
                cn.h3(ef5Var, j);
                return;
            }
            this.p2 = true;
            r0(true);
            n7Var.requestFocus();
            cn.g3(new b66(n7Var, (byte) 0));
        }
    }

    @Override
    public final void C0(String str) {
        g66 g66Var = this.P1;
        if (g66Var.h != null) {
            Utilities.g.a(g66Var.h);
            g66Var.h = null;
        }
        g66Var.c.clear();
        g66Var.d.clear();
        g66Var.e.f(null, null);
        g66Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        g66Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        bea beaVar = g66Var.n.m1;
        if (!isEmpty) {
            zo9 adapter = beaVar.getAdapter();
            k66 k66Var = g66Var.n;
            to9 to9Var = k66Var.n1;
            if (adapter != to9Var) {
                k66Var.m1.setAdapter(to9Var);
            }
            g66Var.n.s1.e(true, false);
            pv3 pv3Var = Utilities.g;
            f66 f66Var = new f66(g66Var, str, (byte) 0);
            g66Var.h = f66Var;
            pv3Var.c(f66Var, 300L);
            return;
        }
        zo9 adapter2 = beaVar.getAdapter();
        k66 k66Var2 = g66Var.n;
        to9 to9Var2 = k66Var2.o1;
        if (adapter2 != to9Var2) {
            k66Var2.m1.setAdapter(to9Var2);
        }
    }

    @Override
    public final void D() {
        super.D();
        if (this.p2) {
            Activity X = cn.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
                if (eVar instanceof yx1) {
                    ((yx1) eVar).pa(true, true);
                }
            }
        }
    }

    public boolean I0() {
        return true;
    }

    public final void J0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (this.Y1.m() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.Z1 != z2) {
            ValueAnimator valueAnimator = this.b2;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.b2.cancel();
            }
            this.Z1 = z2;
            le leVar = this.O1;
            if (z2) {
                leVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.a2;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.b2 = ofFloat;
                ofFloat.addUpdateListener(new nh4(this, (byte) 24));
                this.b2.addListener(new yp4((byte) 8, this, z2));
                this.b2.setDuration(150L);
                this.b2.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.a2 = f;
                this.b.invalidate();
                if (!z2) {
                    leVar.setVisibility(8);
                }
            }
            if (!this.Z1 && this.f2 == null) {
                z3 = false;
            }
            this.m2.e(z3, z);
        }
    }

    public final void K0() {
        int i;
        this.R1 = -1;
        this.S1 = -1;
        this.Q1 = -1;
        this.T1 = -1;
        boolean z = true;
        this.V1 = 1;
        if (this.f2 == null) {
            pq7 v1 = pq7.v1(this.a);
            long j = this.o2;
            TLRPC.Chat N0 = v1.N0(Long.valueOf(j));
            TLRPC.ChatFull O0 = pq7.v1(this.a).O0(j);
            if ((N0 == null || TextUtils.isEmpty(hh2.K(N0, false))) && (O0 == null || O0.exported_invite == null)) {
                z = I0();
            }
            if (z) {
                int i2 = this.V1;
                this.V1 = i2 + 1;
                this.Q1 = i2;
            }
            ArrayList arrayList = this.X1;
            int size = arrayList.size();
            int i3 = this.V1;
            if (size != 0) {
                this.R1 = i3;
                i = arrayList.size() + i3;
                this.V1 = i;
                this.S1 = i;
            } else {
                i = i3 + 1;
                this.V1 = i;
                this.T1 = i3;
            }
        } else {
            int size2 = this.g2.size();
            int i4 = this.V1;
            if (size2 != 0) {
                this.R1 = i4;
                i = this.g2.size() + i4;
                this.V1 = i;
                this.S1 = i;
            } else {
                i = i4 + 1;
                this.V1 = i;
                this.T1 = i4;
            }
        }
        this.V1 = i + 1;
        this.U1 = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r && this.f2 != null && this.g2.isEmpty()) {
            this.g2 = new ArrayList(pq7.v1(this.a).I);
            this.o1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        j38.f(this.a).n(this, j38.r);
    }

    @Override
    public final pxc z0(Context context) {
        return new c66(this, context);
    }
}
