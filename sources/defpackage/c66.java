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
public class c66 extends xge implements a38 {
    public final fv6 M1;
    public final b66 N1;
    public final le O1;
    public final y56 P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public int U1;
    public int V1;
    public AnimatorSet W1;
    public final ArrayList X1;
    public final fv6 Y1;
    public boolean Z1;
    public float a2;
    public ValueAnimator b2;
    public cp5 c2;
    public int d2;
    public po5 e2;
    public ux3 f2;
    public ArrayList g2;
    public int h2;
    public final float i2;
    public final e j2;
    public final h6 k2;
    public int l2;
    public final qy4 m2;
    public int n2;
    public final long o2;
    public boolean p2;
    public float q2;
    public boolean r2;
    public TLRPC.TL_chatInviteExported s2;

    public c66(Context context, int i, fv6 fv6Var, long j, e eVar, krd krdVar) {
        super(i, krdVar, context);
        this.X1 = new ArrayList();
        this.Y1 = new fv6();
        this.a2 = 0.0f;
        this.k2 = new h6(this, (byte) 7);
        this.M1 = fv6Var;
        this.z1 = false;
        this.j2 = eVar;
        this.o2 = j;
        D();
        this.u1.O.setHint(qo6.M0(2131745332, null));
        this.i2 = ViewConfiguration.get(context).getScaledTouchSlop();
        y56 y56Var = new y56(this);
        this.P1 = y56Var;
        this.n1 = y56Var;
        tda tdaVar = this.m1;
        w56 w56Var = new w56(this);
        this.o1 = w56Var;
        tdaVar.setAdapter(w56Var);
        this.s1.e(false, false);
        this.s1.setVisibility(8);
        ArrayList arrayList = b03.r(i).i0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User b2 = kq7.w1(this.a).b2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (b2 != null && !b2.self && !b2.deleted) {
                this.X1.add(b2);
            }
        }
        b66 b66Var = new b66(this, context);
        this.N1 = b66Var;
        this.m1.setOnItemClickListener(new nj1(this, j, eVar, fv6Var, context));
        tda tdaVar2 = this.m1;
        lh3 lh3Var = new lh3();
        lh3Var.o = d93.f;
        lh3Var.e = (short) 150;
        lh3Var.c = (short) 150;
        lh3Var.d = (short) 150;
        this.g0 = false;
        tdaVar2.setItemAnimator(lh3Var);
        K0();
        le leVar = new le(this, context, (byte) 3);
        this.O1 = leVar;
        leVar.setVisibility(8);
        leVar.setClipChildren(false);
        leVar.addView(b66Var);
        this.b.addView(leVar);
        qy4 qy4Var = new qy4(krdVar, context, false);
        this.m2 = qy4Var;
        qy4Var.setImageResource(2131231204);
        qy4Var.setOnClickListener(new xh(this, context, j, (byte) 4));
        qy4Var.e(false, false);
        qy4Var.setContentDescription(qo6.M0(2131747819, null));
        this.b.addView(qy4Var, qy4.b());
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).topMargin = an.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).leftMargin = an.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).rightMargin = an.M(4.0f);
    }

    @Override
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.q2 = this.w1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.q2) < this.i2 && !this.p2) {
            Activity X = an.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof rx1) {
                boolean pa = ((rx1) eVar).pa();
                this.p2 = true;
                xe5 xe5Var = new xe5(this, n7Var, (byte) 25);
                if (pa) {
                    j = 200;
                } else {
                    j = 0;
                }
                an.i3(xe5Var, j);
                return;
            }
            this.p2 = true;
            s0(true);
            n7Var.requestFocus();
            an.h3(new t56(n7Var, (byte) 0));
        }
    }

    @Override
    public final void C() {
        super.C();
        if (this.p2) {
            Activity X = an.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
                if (eVar instanceof rx1) {
                    ((rx1) eVar).ta(true, true);
                }
            }
        }
    }

    @Override
    public final void C0(String str) {
        y56 y56Var = this.P1;
        if (y56Var.h != null) {
            Utilities.g.a(y56Var.h);
            y56Var.h = null;
        }
        y56Var.c.clear();
        y56Var.d.clear();
        y56Var.e.f(null, null);
        y56Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        y56Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        tda tdaVar = y56Var.n.m1;
        if (!isEmpty) {
            to9 adapter = tdaVar.getAdapter();
            c66 c66Var = y56Var.n;
            no9 no9Var = c66Var.n1;
            if (adapter != no9Var) {
                c66Var.m1.setAdapter(no9Var);
            }
            y56Var.n.s1.e(true, false);
            jv3 jv3Var = Utilities.g;
            x56 x56Var = new x56(y56Var, str, (byte) 0);
            y56Var.h = x56Var;
            jv3Var.c(x56Var, 300L);
            return;
        }
        to9 adapter2 = tdaVar.getAdapter();
        c66 c66Var2 = y56Var.n;
        no9 no9Var2 = c66Var2.o1;
        if (adapter2 != no9Var2) {
            c66Var2.m1.setAdapter(no9Var2);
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
                ofFloat.addUpdateListener(new gh4(this, (byte) 25));
                this.b2.addListener(new pp4((byte) 8, this, z2));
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
            kq7 w1 = kq7.w1(this.a);
            long j = this.o2;
            TLRPC.Chat O0 = w1.O0(Long.valueOf(j));
            TLRPC.ChatFull P0 = kq7.w1(this.a).P0(j);
            if ((O0 == null || TextUtils.isEmpty(yg2.K(O0, false))) && (P0 == null || P0.exported_invite == null)) {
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
        if (i == e38.r && this.f2 != null && this.g2.isEmpty()) {
            this.g2 = new ArrayList(kq7.w1(this.a).I);
            this.o1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        e38.f(this.a).n(this, e38.r);
    }

    @Override
    public final vge z0(Context context) {
        return new u56(this, context);
    }
}
