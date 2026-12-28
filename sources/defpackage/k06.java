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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class k06 extends k7f implements uv7 {
    public final xo6 M1;
    public final j06 N1;
    public final he O1;
    public final e42 P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public int U1;
    public int V1;
    public AnimatorSet W1;
    public final ArrayList X1;
    public final xo6 Y1;
    public boolean Z1;
    public float a2;
    public ValueAnimator b2;
    public pj5 c2;
    public int d2;
    public dj5 e2;
    public tu3 f2;
    public ArrayList g2;
    public int h2;
    public final float i2;
    public final e j2;
    public final g6 k2;
    public int l2;
    public final qu4 m2;
    public int n2;
    public final long o2;
    public boolean p2;
    public float q2;
    public boolean r2;
    public xzb s2;

    public k06(Context context, int i, xo6 xo6Var, long j, e eVar, wie wieVar) {
        super(i, wieVar, context);
        this.X1 = new ArrayList();
        this.Y1 = new xo6();
        this.a2 = 0.0f;
        this.k2 = new g6(this, (byte) 7);
        this.M1 = xo6Var;
        this.z1 = false;
        this.j2 = eVar;
        this.o2 = j;
        D();
        this.u1.O.setHint(ki6.M0(2131745332, null));
        this.i2 = ViewConfiguration.get(context).getScaledTouchSlop();
        e42 e42Var = new e42(this);
        this.P1 = e42Var;
        this.n1 = e42Var;
        sc8 sc8Var = this.m1;
        f06 f06Var = new f06(this);
        this.o1 = f06Var;
        sc8Var.setAdapter(f06Var);
        this.s1.e(false, false);
        this.s1.setVisibility(8);
        ArrayList arrayList = hx2.r(i).i0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            qzc b2 = gj7.w1(this.a).b2(Long.valueOf(((rxb) arrayList.get(i2)).user_id));
            if (b2 != null && !b2.self && !b2.deleted) {
                this.X1.add(b2);
            }
        }
        j06 j06Var = new j06(this, context);
        this.N1 = j06Var;
        this.m1.setOnItemClickListener(new ci1(this, j, eVar, xo6Var, context));
        sc8 sc8Var2 = this.m1;
        qe3 qe3Var = new qe3();
        qe3Var.o = h63.f;
        qe3Var.e = (short) 150;
        qe3Var.c = (short) 150;
        qe3Var.d = (short) 150;
        this.g0 = false;
        sc8Var2.setItemAnimator(qe3Var);
        K0();
        he heVar = new he(this, context, (byte) 3);
        this.O1 = heVar;
        heVar.setVisibility(8);
        heVar.setClipChildren(false);
        heVar.addView(j06Var);
        this.b.addView(heVar);
        qu4 qu4Var = new qu4(wieVar, context, false);
        this.m2 = qu4Var;
        qu4Var.setImageResource(2131231204);
        qu4Var.setOnClickListener(new uh(this, context, j, (byte) 4));
        qu4Var.e(false, false);
        qu4Var.setContentDescription(ki6.M0(2131747819, null));
        this.b.addView(qu4Var, qu4.b());
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).topMargin = nm.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).leftMargin = nm.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).rightMargin = nm.M(4.0f);
    }

    @Override
    public final void A0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.q2 = this.w1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.q2) < this.i2 && !this.p2) {
            Activity X = nm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof yv1) {
                boolean pa = ((yv1) eVar).pa();
                this.p2 = true;
                va5 va5Var = new va5(this, l7Var, (byte) 25);
                if (pa) {
                    j = 200;
                } else {
                    j = 0;
                }
                nm.i3(va5Var, j);
                return;
            }
            this.p2 = true;
            s0(true);
            l7Var.requestFocus();
            nm.h3(new c06(l7Var, (byte) 0));
        }
    }

    @Override
    public final void C() {
        super.C();
        if (this.p2) {
            Activity X = nm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
                if (eVar instanceof yv1) {
                    ((yv1) eVar).ta(true, true);
                }
            }
        }
    }

    @Override
    public final void C0(String str) {
        e42 e42Var = this.P1;
        if (e42Var.n != null) {
            Utilities.g.a(e42Var.n);
            e42Var.n = null;
        }
        e42Var.d.clear();
        e42Var.e.clear();
        ((v3a) e42Var.h).f(null, null);
        ((v3a) e42Var.h).g(null, true, false, false, false, 0L, false, 0, 0);
        e42Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        sc8 sc8Var = ((k06) e42Var.r).m1;
        if (!isEmpty) {
            of9 adapter = sc8Var.getAdapter();
            k06 k06Var = (k06) e42Var.r;
            jf9 jf9Var = k06Var.n1;
            if (adapter != jf9Var) {
                k06Var.m1.setAdapter(jf9Var);
            }
            ((k06) e42Var.r).s1.e(true, false);
            is3 is3Var = Utilities.g;
            g06 g06Var = new g06(e42Var, str, (byte) 0);
            e42Var.n = g06Var;
            is3Var.c(g06Var, 300L);
            return;
        }
        of9 adapter2 = sc8Var.getAdapter();
        k06 k06Var2 = (k06) e42Var.r;
        jf9 jf9Var2 = k06Var2.o1;
        if (adapter2 != jf9Var2) {
            k06Var2.m1.setAdapter(jf9Var2);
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
            he heVar = this.O1;
            if (z2) {
                heVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.a2;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.b2 = ofFloat;
                ofFloat.addUpdateListener(new nd4(this, (byte) 25));
                this.b2.addListener(new vl4(this, z2, (byte) 8));
                this.b2.setDuration(150L);
                this.b2.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.a2 = f;
                this.b.invalidate();
                if (!z2) {
                    heVar.setVisibility(8);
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
            gj7 w1 = gj7.w1(this.a);
            long j = this.o2;
            tub O0 = w1.O0(Long.valueOf(j));
            vub P0 = gj7.w1(this.a).P0(j);
            if ((O0 == null || TextUtils.isEmpty(pe2.K(O0, false))) && (P0 == null || P0.exported_invite == null)) {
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
        if (i == yv7.r && this.f2 != null && this.g2.isEmpty()) {
            this.g2 = new ArrayList(gj7.w1(this.a).I);
            this.o1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yv7.f(this.a).n(this, yv7.r);
    }

    @Override
    public final i7f z0(Context context) {
        return new d06(this, context);
    }
}
