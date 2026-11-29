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
public class gv5 extends zec implements kp7 {
    public final zj6 N1;
    public final fv5 O1;
    public final yd P1;
    public final cv5 Q1;
    public int R1;
    public int S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public AnimatorSet X1;
    public final ArrayList Y1;
    public final zj6 Z1;
    public boolean a2;
    public float b2;
    public ValueAnimator c2;
    public te5 d2;
    public int e2;
    public fe5 f2;
    public ks3 g2;
    public ArrayList h2;
    public int i2;
    public final float j2;
    public final e k2;
    public final g6 l2;
    public int m2;
    public final br4 n2;
    public int o2;
    public final long p2;
    public boolean q2;
    public float r2;
    public boolean s2;
    public TLRPC.TL_chatInviteExported t2;

    public gv5(Context context, int i, zj6 zj6Var, long j, e eVar, wqb wqbVar) {
        super(i, wqbVar, context);
        this.Y1 = new ArrayList();
        this.Z1 = new zj6();
        this.b2 = 0.0f;
        this.l2 = new g6(this, (byte) 7);
        this.N1 = zj6Var;
        this.A1 = false;
        this.k2 = eVar;
        this.p2 = j;
        J();
        this.v1.L.setHint(nd6.M0(2131745466, null));
        this.j2 = ViewConfiguration.get(context).getScaledTouchSlop();
        cv5 cv5Var = new cv5(this);
        this.Q1 = cv5Var;
        this.o1 = cv5Var;
        az9 az9Var = this.n1;
        av5 av5Var = new av5(this);
        this.p1 = av5Var;
        az9Var.setAdapter(av5Var);
        this.t1.e(false, false);
        this.t1.setVisibility(8);
        ArrayList arrayList = rw2.r(i).f0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (Y1 != null && !Y1.self && !Y1.deleted) {
                this.Y1.add(Y1);
            }
        }
        fv5 fv5Var = new fv5(this, context);
        this.O1 = fv5Var;
        this.n1.setOnItemClickListener(new ph1(this, j, eVar, zj6Var, context));
        az9 az9Var2 = this.n1;
        hd3 hd3Var = new hd3();
        hd3Var.o = r53.f;
        hd3Var.e = (short) 150;
        hd3Var.c = (short) 150;
        hd3Var.d = (short) 150;
        this.f0 = false;
        az9Var2.setItemAnimator(hd3Var);
        P0();
        yd ydVar = new yd(this, context, (byte) 3);
        this.P1 = ydVar;
        ydVar.setVisibility(8);
        ydVar.setClipChildren(false);
        ydVar.addView(fv5Var);
        this.b.addView(ydVar);
        br4 br4Var = new br4(wqbVar, context, false);
        this.n2 = br4Var;
        br4Var.setImageResource(2131231199);
        br4Var.setOnClickListener(new dh(this, context, j, (byte) 4));
        br4Var.e(false, false);
        br4Var.setContentDescription(nd6.M0(2131747949, null));
        this.b.addView(br4Var, br4.b());
        ((ViewGroup.MarginLayoutParams) this.t1.getLayoutParams()).topMargin = hm.L(20.0f);
        ((ViewGroup.MarginLayoutParams) this.t1.getLayoutParams()).leftMargin = hm.L(4.0f);
        ((ViewGroup.MarginLayoutParams) this.t1.getLayoutParams()).rightMargin = hm.L(4.0f);
    }

    @Override
    public final xec E0(Context context) {
        return new yu5(this, context);
    }

    @Override
    public final void F0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.r2 = this.x1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.x1 - this.r2) < this.j2 && !this.q2) {
            Activity W = hm.W(getContext());
            if (W instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) W;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof zv1) {
                boolean fa = ((zv1) eVar).fa();
                this.q2 = true;
                hi5 hi5Var = new hi5(this, l7Var, (byte) 13);
                if (fa) {
                    j = 200;
                } else {
                    j = 0;
                }
                hm.d3(hi5Var, j);
                return;
            }
            this.q2 = true;
            w0(true);
            l7Var.requestFocus();
            hm.c3(new xu5(l7Var, (byte) 0));
        }
    }

    @Override
    public final void H() {
        super.H();
        if (this.q2) {
            Activity W = hm.W(getContext());
            if (W instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) W;
                e eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
                if (eVar instanceof zv1) {
                    ((zv1) eVar).ja(true, true);
                }
            }
        }
    }

    @Override
    public final void H0(String str) {
        cv5 cv5Var = this.Q1;
        if (cv5Var.h != null) {
            Utilities.g.a(cv5Var.h);
            cv5Var.h = null;
        }
        cv5Var.c.clear();
        cv5Var.d.clear();
        cv5Var.e.f(null, null);
        cv5Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        cv5Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        az9 az9Var = cv5Var.n.n1;
        if (!isEmpty) {
            aa9 adapter = az9Var.getAdapter();
            gv5 gv5Var = cv5Var.n;
            t99 t99Var = gv5Var.o1;
            if (adapter != t99Var) {
                gv5Var.n1.setAdapter(t99Var);
            }
            cv5Var.n.t1.e(true, false);
            aq3 aq3Var = Utilities.g;
            bv5 bv5Var = new bv5(cv5Var, str, (byte) 0);
            cv5Var.h = bv5Var;
            aq3Var.d(bv5Var, 300L);
            return;
        }
        aa9 adapter2 = az9Var.getAdapter();
        gv5 gv5Var2 = cv5Var.n;
        t99 t99Var2 = gv5Var2.p1;
        if (adapter2 != t99Var2) {
            gv5Var2.n1.setAdapter(t99Var2);
        }
    }

    public boolean N0() {
        return true;
    }

    public final void O0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (this.Z1.m() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.a2 != z2) {
            ValueAnimator valueAnimator = this.c2;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.c2.cancel();
            }
            this.a2 = z2;
            yd ydVar = this.P1;
            if (z2) {
                ydVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.b2;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.c2 = ofFloat;
                ofFloat.addUpdateListener(new ah4(this, (byte) 14));
                this.c2.addListener(new kg4((byte) 9, this, z2));
                this.c2.setDuration(150L);
                this.c2.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.b2 = f;
                this.b.invalidate();
                if (!z2) {
                    ydVar.setVisibility(8);
                }
            }
            if (!this.a2 && this.g2 == null) {
                z3 = false;
            }
            this.n2.e(z3, z);
        }
    }

    public final void P0() {
        int i;
        this.S1 = -1;
        this.T1 = -1;
        this.R1 = -1;
        this.U1 = -1;
        boolean z = true;
        this.W1 = 1;
        if (this.g2 == null) {
            ye7 t1 = ye7.t1(this.a);
            long j = this.p2;
            TLRPC.Chat N0 = t1.N0(Long.valueOf(j));
            TLRPC.ChatFull O0 = ye7.t1(this.a).O0(j);
            if ((N0 == null || TextUtils.isEmpty(de2.K(N0, false))) && (O0 == null || O0.exported_invite == null)) {
                z = N0();
            }
            if (z) {
                int i2 = this.W1;
                this.W1 = i2 + 1;
                this.R1 = i2;
            }
            ArrayList arrayList = this.Y1;
            int size = arrayList.size();
            int i3 = this.W1;
            if (size != 0) {
                this.S1 = i3;
                i = arrayList.size() + i3;
                this.W1 = i;
                this.T1 = i;
            } else {
                i = i3 + 1;
                this.W1 = i;
                this.U1 = i3;
            }
        } else {
            int size2 = this.h2.size();
            int i4 = this.W1;
            if (size2 != 0) {
                this.S1 = i4;
                i = this.h2.size() + i4;
                this.W1 = i;
                this.T1 = i;
            } else {
                i = i4 + 1;
                this.W1 = i;
                this.U1 = i4;
            }
        }
        this.W1 = i + 1;
        this.V1 = i;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.r && this.g2 != null && this.h2.isEmpty()) {
            this.h2 = new ArrayList(ye7.t1(this.a).F);
            this.p1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        op7.f(this.a).n(this, op7.r);
    }
}
