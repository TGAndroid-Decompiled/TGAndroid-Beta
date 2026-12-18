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
public class c56 extends fvc implements r18 {
    public final cu6 M1;
    public final b56 N1;
    public final kd O1;
    public final y46 P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public int U1;
    public int V1;
    public AnimatorSet W1;
    public final ArrayList X1;
    public final cu6 Y1;
    public boolean Z1;
    public float a2;
    public ValueAnimator b2;
    public eo5 c2;
    public int d2;
    public rn5 e2;
    public b04 f2;
    public ArrayList g2;
    public int h2;
    public final float i2;
    public final e j2;
    public final h6 k2;
    public int l2;
    public final sx4 m2;
    public int n2;
    public final long o2;
    public boolean p2;
    public float q2;
    public boolean r2;
    public TLRPC.TL_chatInviteExported s2;

    public c56(Context context, int i, cu6 cu6Var, long j, e eVar, f6c f6cVar) {
        super(i, f6cVar, context);
        this.X1 = new ArrayList();
        this.Y1 = new cu6();
        this.a2 = 0.0f;
        this.k2 = new h6(this, (byte) 7);
        this.M1 = cu6Var;
        this.z1 = false;
        this.j2 = eVar;
        this.o2 = j;
        D();
        this.u1.O.setHint(on6.M0(2131745374, null));
        this.i2 = ViewConfiguration.get(context).getScaledTouchSlop();
        y46 y46Var = new y46(this);
        this.P1 = y46Var;
        this.n1 = y46Var;
        mca mcaVar = this.m1;
        w46 w46Var = new w46(this);
        this.o1 = w46Var;
        mcaVar.setAdapter(w46Var);
        this.s1.e(false, false);
        this.s1.setVisibility(8);
        ArrayList arrayList = gz2.r(i).i0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (X1 != null && !X1.self && !X1.deleted) {
                this.X1.add(X1);
            }
        }
        b56 b56Var = new b56(this, context);
        this.N1 = b56Var;
        this.m1.setOnItemClickListener(new vi1(this, j, eVar, cu6Var, context));
        mca mcaVar2 = this.m1;
        pg3 pg3Var = new pg3();
        pg3Var.o = i83.f;
        pg3Var.e = (short) 150;
        pg3Var.c = (short) 150;
        pg3Var.d = (short) 150;
        this.g0 = false;
        mcaVar2.setItemAnimator(pg3Var);
        J0();
        kd kdVar = new kd(this, context, (byte) 3);
        this.O1 = kdVar;
        kdVar.setVisibility(8);
        kdVar.setClipChildren(false);
        kdVar.addView(b56Var);
        this.b.addView(kdVar);
        sx4 sx4Var = new sx4(f6cVar, context, false);
        this.m2 = sx4Var;
        sx4Var.setImageResource(2131231203);
        sx4Var.setOnClickListener(new yg(this, context, j, (byte) 4));
        sx4Var.e(false, false);
        sx4Var.setContentDescription(on6.M0(2131747860, null));
        this.b.addView(sx4Var, sx4.b());
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).topMargin = cm.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).leftMargin = cm.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).rightMargin = cm.M(4.0f);
    }

    @Override
    public final void B0(String str) {
        y46 y46Var = this.P1;
        if (y46Var.h != null) {
            Utilities.g.a(y46Var.h);
            y46Var.h = null;
        }
        y46Var.c.clear();
        y46Var.d.clear();
        y46Var.e.f(null, null);
        y46Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        y46Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        mca mcaVar = y46Var.n.m1;
        if (!isEmpty) {
            gn9 adapter = mcaVar.getAdapter();
            c56 c56Var = y46Var.n;
            an9 an9Var = c56Var.n1;
            if (adapter != an9Var) {
                c56Var.m1.setAdapter(an9Var);
            }
            y46Var.n.s1.e(true, false);
            iu3 iu3Var = Utilities.g;
            x46 x46Var = new x46(y46Var, str, (byte) 0);
            y46Var.h = x46Var;
            iu3Var.c(x46Var, 300L);
            return;
        }
        gn9 adapter2 = mcaVar.getAdapter();
        c56 c56Var2 = y46Var.n;
        an9 an9Var2 = c56Var2.o1;
        if (adapter2 != an9Var2) {
            c56Var2.m1.setAdapter(an9Var2);
        }
    }

    @Override
    public final void C() {
        super.C();
        if (this.p2) {
            Activity X = cm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
                if (eVar instanceof zw1) {
                    ((zw1) eVar).ma(true, true);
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
            kd kdVar = this.O1;
            if (z2) {
                kdVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.a2;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.b2 = ofFloat;
                ofFloat.addUpdateListener(new kg4(this, (byte) 23));
                this.b2.addListener(new ro4((byte) 8, this, z2));
                this.b2.setDuration(150L);
                this.b2.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.a2 = f;
                this.b.invalidate();
                if (!z2) {
                    kdVar.setVisibility(8);
                }
            }
            if (!this.Z1 && this.f2 == null) {
                z3 = false;
            }
            this.m2.e(z3, z);
        }
    }

    public final void J0() {
        int i;
        this.R1 = -1;
        this.S1 = -1;
        this.Q1 = -1;
        this.T1 = -1;
        boolean z = true;
        this.V1 = 1;
        if (this.f2 == null) {
            ep7 s1 = ep7.s1(this.a);
            long j = this.o2;
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
            TLRPC.ChatFull N0 = ep7.s1(this.a).N0(j);
            if ((M0 == null || TextUtils.isEmpty(dg2.K(M0, false))) && (N0 == null || N0.exported_invite == null)) {
                z = H0();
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
        if (i == v18.r && this.f2 != null && this.g2.isEmpty()) {
            this.g2 = new ArrayList(ep7.s1(this.a).I);
            this.o1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v18.f(this.a).n(this, v18.r);
    }

    @Override
    public final cvc x0(Context context) {
        return new u46(this, context);
    }

    @Override
    public final void y0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.q2 = this.w1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.q2) < this.i2 && !this.p2) {
            Activity X = cm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof zw1) {
                boolean ia = ((zw1) eVar).ia();
                this.p2 = true;
                dg5 dg5Var = new dg5(this, n7Var, (byte) 23);
                if (ia) {
                    j = 200;
                } else {
                    j = 0;
                }
                cm.g3(dg5Var, j);
                return;
            }
            this.p2 = true;
            q0(true);
            n7Var.requestFocus();
            cm.f3(new s46(n7Var, (byte) 0));
        }
    }
}
