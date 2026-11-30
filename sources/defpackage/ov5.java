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
public class ov5 extends vfc implements hq7 {
    public final ik6 N1;
    public final nv5 O1;
    public final yc P1;
    public final kv5 Q1;
    public int R1;
    public int S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public AnimatorSet X1;
    public final ArrayList Y1;
    public final ik6 Z1;
    public boolean a2;
    public float b2;
    public ValueAnimator c2;
    public bf5 d2;
    public int e2;
    public ne5 f2;
    public yu3 g2;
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

    public ov5(Context context, int i, ik6 ik6Var, long j, e eVar, trb trbVar) {
        super(i, trbVar, context);
        this.Y1 = new ArrayList();
        this.Z1 = new ik6();
        this.b2 = 0.0f;
        this.l2 = new g6(this, (byte) 7);
        this.N1 = ik6Var;
        this.A1 = false;
        this.k2 = eVar;
        this.p2 = j;
        J();
        this.v1.L.setHint(xd6.M0(2131745490, null));
        this.j2 = ViewConfiguration.get(context).getScaledTouchSlop();
        kv5 kv5Var = new kv5(this);
        this.Q1 = kv5Var;
        this.o1 = kv5Var;
        yz9 yz9Var = this.n1;
        iv5 iv5Var = new iv5(this);
        this.p1 = iv5Var;
        yz9Var.setAdapter(iv5Var);
        this.t1.e(false, false);
        this.t1.setVisibility(8);
        ArrayList arrayList = wv2.r(i).f0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User X1 = ef7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (X1 != null && !X1.self && !X1.deleted) {
                this.Y1.add(X1);
            }
        }
        nv5 nv5Var = new nv5(this, context);
        this.O1 = nv5Var;
        this.n1.setOnItemClickListener(new rg1(this, j, eVar, ik6Var, context));
        yz9 yz9Var2 = this.n1;
        lc3 lc3Var = new lc3();
        lc3Var.o = v43.f;
        lc3Var.e = (short) 150;
        lc3Var.c = (short) 150;
        lc3Var.d = (short) 150;
        this.f0 = false;
        yz9Var2.setItemAnimator(lc3Var);
        P0();
        yc ycVar = new yc(this, context, (byte) 3);
        this.P1 = ycVar;
        ycVar.setVisibility(8);
        ycVar.setClipChildren(false);
        ycVar.addView(nv5Var);
        this.b.addView(ycVar);
        br4 br4Var = new br4(trbVar, context, false);
        this.n2 = br4Var;
        br4Var.setImageResource(2131231201);
        br4Var.setOnClickListener(new dg(this, context, j, (byte) 4));
        br4Var.e(false, false);
        br4Var.setContentDescription(xd6.M0(2131747973, null));
        this.b.addView(br4Var, br4.b());
        ((ViewGroup.MarginLayoutParams) this.t1.getLayoutParams()).topMargin = hl.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.t1.getLayoutParams()).leftMargin = hl.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.t1.getLayoutParams()).rightMargin = hl.M(4.0f);
    }

    @Override
    public final tfc E0(Context context) {
        return new gv5(this, context);
    }

    @Override
    public final void F0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.r2 = this.x1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.x1 - this.r2) < this.j2 && !this.q2) {
            Activity X = hl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof cv1) {
                boolean da = ((cv1) eVar).da();
                this.q2 = true;
                qi5 qi5Var = new qi5(this, l7Var, (byte) 13);
                if (da) {
                    j = 200;
                } else {
                    j = 0;
                }
                hl.e3(qi5Var, j);
                return;
            }
            this.q2 = true;
            w0(true);
            l7Var.requestFocus();
            hl.d3(new fv5(l7Var, (byte) 0));
        }
    }

    @Override
    public final void H() {
        super.H();
        if (this.q2) {
            Activity X = hl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
                if (eVar instanceof cv1) {
                    ((cv1) eVar).ha(true, true);
                }
            }
        }
    }

    @Override
    public final void H0(String str) {
        kv5 kv5Var = this.Q1;
        if (kv5Var.h != null) {
            Utilities.g.a(kv5Var.h);
            kv5Var.h = null;
        }
        kv5Var.c.clear();
        kv5Var.d.clear();
        kv5Var.e.f(null, null);
        kv5Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        kv5Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        yz9 yz9Var = kv5Var.n.n1;
        if (!isEmpty) {
            xa9 adapter = yz9Var.getAdapter();
            ov5 ov5Var = kv5Var.n;
            qa9 qa9Var = ov5Var.o1;
            if (adapter != qa9Var) {
                ov5Var.n1.setAdapter(qa9Var);
            }
            kv5Var.n.t1.e(true, false);
            gp3 gp3Var = Utilities.g;
            jv5 jv5Var = new jv5(kv5Var, str, (byte) 0);
            kv5Var.h = jv5Var;
            gp3Var.d(jv5Var, 300L);
            return;
        }
        xa9 adapter2 = yz9Var.getAdapter();
        ov5 ov5Var2 = kv5Var.n;
        qa9 qa9Var2 = ov5Var2.p1;
        if (adapter2 != qa9Var2) {
            ov5Var2.n1.setAdapter(qa9Var2);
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
            yc ycVar = this.P1;
            if (z2) {
                ycVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.b2;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.c2 = ofFloat;
                ofFloat.addUpdateListener(new gi4(this, (byte) 13));
                this.c2.addListener(new jg4((byte) 9, this, z2));
                this.c2.setDuration(150L);
                this.c2.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.b2 = f;
                this.b.invalidate();
                if (!z2) {
                    ycVar.setVisibility(8);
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
            ef7 s1 = ef7.s1(this.a);
            long j = this.p2;
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
            TLRPC.ChatFull N0 = ef7.s1(this.a).N0(j);
            if ((M0 == null || TextUtils.isEmpty(gd2.K(M0, false))) && (N0 == null || N0.exported_invite == null)) {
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
        if (i == lq7.r && this.g2 != null && this.h2.isEmpty()) {
            this.h2 = new ArrayList(ef7.s1(this.a).F);
            this.p1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        lq7.f(this.a).n(this, lq7.r);
    }
}
