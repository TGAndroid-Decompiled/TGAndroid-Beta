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
public class k06 extends jpc implements tw7 {
    public final kp6 J1;
    public final j06 K1;
    public final jd L1;
    public final g06 M1;
    public int N1;
    public int O1;
    public int P1;
    public int Q1;
    public int R1;
    public int S1;
    public AnimatorSet T1;
    public final ArrayList U1;
    public final kp6 V1;
    public boolean W1;
    public float X1;
    public ValueAnimator Y1;
    public wj5 Z1;
    public int a2;
    public jj5 b2;
    public dx3 c2;
    public ArrayList d2;
    public int e2;
    public final float f2;
    public final e g2;
    public final h6 h2;
    public int i2;
    public final wt4 j2;
    public int k2;
    public final long l2;
    public boolean m2;
    public float n2;
    public boolean o2;
    public TLRPC.TL_chatInviteExported p2;

    public k06(Context context, int i, kp6 kp6Var, long j, e eVar, k0c k0cVar) {
        super(i, k0cVar, context);
        this.U1 = new ArrayList();
        this.V1 = new kp6();
        this.X1 = 0.0f;
        this.h2 = new h6(this, (byte) 7);
        this.J1 = kp6Var;
        this.w1 = false;
        this.g2 = eVar;
        this.l2 = j;
        F();
        this.r1.L.setHint(wi6.M0(2131745360, null));
        this.f2 = ViewConfiguration.get(context).getScaledTouchSlop();
        g06 g06Var = new g06(this);
        this.M1 = g06Var;
        this.k1 = g06Var;
        r6a r6aVar = this.j1;
        e06 e06Var = new e06(this);
        this.l1 = e06Var;
        r6aVar.setAdapter(e06Var);
        this.p1.e(false, false);
        this.p1.setVisibility(8);
        ArrayList arrayList = yx2.r(i).f0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (Z1 != null && !Z1.self && !Z1.deleted) {
                this.U1.add(Z1);
            }
        }
        j06 j06Var = new j06(this, context);
        this.K1 = j06Var;
        this.j1.setOnItemClickListener(new yh1(this, j, eVar, kp6Var, context));
        r6a r6aVar2 = this.j1;
        qe3 qe3Var = new qe3();
        qe3Var.o = a73.f;
        qe3Var.e = (short) 150;
        qe3Var.c = (short) 150;
        qe3Var.d = (short) 150;
        this.d0 = false;
        r6aVar2.setItemAnimator(qe3Var);
        K0();
        jd jdVar = new jd(this, context, (byte) 3);
        this.L1 = jdVar;
        jdVar.setVisibility(8);
        jdVar.setClipChildren(false);
        jdVar.addView(j06Var);
        this.b.addView(jdVar);
        wt4 wt4Var = new wt4(k0cVar, context, false);
        this.j2 = wt4Var;
        wt4Var.setImageResource(2131231203);
        wt4Var.setOnClickListener(new xg(this, context, j, (byte) 4));
        wt4Var.e(false, false);
        wt4Var.setContentDescription(wi6.M0(2131747847, null));
        this.b.addView(wt4Var, wt4.b());
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).topMargin = bm.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).leftMargin = bm.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).rightMargin = bm.M(4.0f);
    }

    @Override
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.n2 = this.t1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.n2) < this.f2 && !this.m2) {
            Activity X = bm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof zv1) {
                boolean da = ((zv1) eVar).da();
                this.m2 = true;
                ek5 ek5Var = new ek5(this, n7Var, (byte) 17);
                if (da) {
                    j = 200;
                } else {
                    j = 0;
                }
                bm.h3(ek5Var, j);
                return;
            }
            this.m2 = true;
            s0(true);
            n7Var.requestFocus();
            bm.g3(new b06(n7Var, (byte) 0));
        }
    }

    @Override
    public final void C0(String str) {
        g06 g06Var = this.M1;
        if (g06Var.h != null) {
            Utilities.g.a(g06Var.h);
            g06Var.h = null;
        }
        g06Var.c.clear();
        g06Var.d.clear();
        g06Var.e.f(null, null);
        g06Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        g06Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        r6a r6aVar = g06Var.n.j1;
        if (!isEmpty) {
            gi9 adapter = r6aVar.getAdapter();
            k06 k06Var = g06Var.n;
            ai9 ai9Var = k06Var.k1;
            if (adapter != ai9Var) {
                k06Var.j1.setAdapter(ai9Var);
            }
            g06Var.n.p1.e(true, false);
            wr3 wr3Var = Utilities.g;
            f06 f06Var = new f06(g06Var, str, (byte) 0);
            g06Var.h = f06Var;
            wr3Var.c(f06Var, 300L);
            return;
        }
        gi9 adapter2 = r6aVar.getAdapter();
        k06 k06Var2 = g06Var.n;
        ai9 ai9Var2 = k06Var2.l1;
        if (adapter2 != ai9Var2) {
            k06Var2.j1.setAdapter(ai9Var2);
        }
    }

    @Override
    public final void E() {
        super.E();
        if (this.m2) {
            Activity X = bm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
                if (eVar instanceof zv1) {
                    ((zv1) eVar).ha(true, true);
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
            jd jdVar = this.L1;
            if (z2) {
                jdVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.X1;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.Y1 = ofFloat;
                ofFloat.addUpdateListener(new kd4(this, (byte) 22));
                this.Y1.addListener(new xk4((byte) 8, this, z2));
                this.Y1.setDuration(150L);
                this.Y1.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.X1 = f;
                this.b.invalidate();
                if (!z2) {
                    jdVar.setVisibility(8);
                }
            }
            if (!this.W1 && this.c2 == null) {
                z3 = false;
            }
            this.j2.e(z3, z);
        }
    }

    public final void K0() {
        int i;
        this.O1 = -1;
        this.P1 = -1;
        this.N1 = -1;
        this.Q1 = -1;
        boolean z = true;
        this.S1 = 1;
        if (this.c2 == null) {
            pk7 u1 = pk7.u1(this.a);
            long j = this.l2;
            TLRPC.Chat M0 = u1.M0(Long.valueOf(j));
            TLRPC.ChatFull N0 = pk7.u1(this.a).N0(j);
            if ((M0 == null || TextUtils.isEmpty(bf2.K(M0, false))) && (N0 == null || N0.exported_invite == null)) {
                z = I0();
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
        if (i == xw7.r && this.c2 != null && this.d2.isEmpty()) {
            this.d2 = new ArrayList(pk7.u1(this.a).F);
            this.l1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        xw7.f(this.a).n(this, xw7.r);
    }

    @Override
    public final gpc z0(Context context) {
        return new c06(this, context);
    }
}
