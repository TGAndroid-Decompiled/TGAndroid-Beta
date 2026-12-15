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
public class uz5 extends xlc implements kv7 {
    public final ro6 J1;
    public final tz5 K1;
    public final jd L1;
    public final qz5 M1;
    public int N1;
    public int O1;
    public int P1;
    public int Q1;
    public int R1;
    public int S1;
    public AnimatorSet T1;
    public final ArrayList U1;
    public final ro6 V1;
    public boolean W1;
    public float X1;
    public ValueAnimator Y1;
    public gj5 Z1;
    public int a2;
    public ti5 b2;
    public ex3 c2;
    public ArrayList d2;
    public int e2;
    public final float f2;
    public final e g2;
    public final h6 h2;
    public int i2;
    public final tt4 j2;
    public int k2;
    public final long l2;
    public boolean m2;
    public float n2;
    public boolean o2;
    public TLRPC.TL_chatInviteExported p2;

    public uz5(Context context, int i, ro6 ro6Var, long j, e eVar, rxb rxbVar) {
        super(i, rxbVar, context);
        this.U1 = new ArrayList();
        this.V1 = new ro6();
        this.X1 = 0.0f;
        this.h2 = new h6(this, (byte) 7);
        this.J1 = ro6Var;
        this.w1 = false;
        this.g2 = eVar;
        this.l2 = j;
        G();
        this.r1.L.setHint(fi6.M0(2131745410, null));
        this.f2 = ViewConfiguration.get(context).getScaledTouchSlop();
        qz5 qz5Var = new qz5(this);
        this.M1 = qz5Var;
        this.k1 = qz5Var;
        tc9 tc9Var = this.j1;
        nz5 nz5Var = new nz5(this);
        this.l1 = nz5Var;
        tc9Var.setAdapter(nz5Var);
        this.p1.e(false, false);
        this.p1.setVisibility(8);
        ArrayList arrayList = by2.r(i).f0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User X1 = ij7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (X1 != null && !X1.self && !X1.deleted) {
                this.U1.add(X1);
            }
        }
        tz5 tz5Var = new tz5(this, context);
        this.K1 = tz5Var;
        this.j1.setOnItemClickListener(new bi1(this, j, eVar, ro6Var, context));
        tc9 tc9Var2 = this.j1;
        ve3 ve3Var = new ve3();
        ve3Var.o = f73.f;
        ve3Var.e = (short) 150;
        ve3Var.c = (short) 150;
        ve3Var.d = (short) 150;
        this.d0 = false;
        tc9Var2.setItemAnimator(ve3Var);
        J0();
        jd jdVar = new jd(this, context, (byte) 3);
        this.L1 = jdVar;
        jdVar.setVisibility(8);
        jdVar.setClipChildren(false);
        jdVar.addView(tz5Var);
        this.b.addView(jdVar);
        tt4 tt4Var = new tt4(rxbVar, context, false);
        this.j2 = tt4Var;
        tt4Var.setImageResource(2131231201);
        tt4Var.setOnClickListener(new xg(this, context, j, (byte) 4));
        tt4Var.e(false, false);
        tt4Var.setContentDescription(fi6.M0(2131747896, null));
        this.b.addView(tt4Var, tt4.b());
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).topMargin = bm.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).leftMargin = bm.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).rightMargin = bm.M(4.0f);
    }

    @Override
    public final void B0(String str) {
        qz5 qz5Var = this.M1;
        if (qz5Var.h != null) {
            Utilities.g.a(qz5Var.h);
            qz5Var.h = null;
        }
        qz5Var.c.clear();
        qz5Var.d.clear();
        qz5Var.e.f(null, null);
        qz5Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        qz5Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        tc9 tc9Var = qz5Var.n.j1;
        if (!isEmpty) {
            fg9 adapter = tc9Var.getAdapter();
            uz5 uz5Var = qz5Var.n;
            zf9 zf9Var = uz5Var.k1;
            if (adapter != zf9Var) {
                uz5Var.j1.setAdapter(zf9Var);
            }
            qz5Var.n.p1.e(true, false);
            qr3 qr3Var = Utilities.g;
            oz5 oz5Var = new oz5(qz5Var, str, (byte) 0);
            qz5Var.h = oz5Var;
            qr3Var.c(oz5Var, 300L);
            return;
        }
        fg9 adapter2 = tc9Var.getAdapter();
        uz5 uz5Var2 = qz5Var.n;
        zf9 zf9Var2 = uz5Var2.l1;
        if (adapter2 != zf9Var2) {
            uz5Var2.j1.setAdapter(zf9Var2);
        }
    }

    @Override
    public final void E() {
        super.E();
        if (this.m2) {
            Activity X = bm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
                if (eVar instanceof gw1) {
                    ((gw1) eVar).fa(true, true);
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
                this.Y1.addListener(new dj4((byte) 9, this, z2));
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

    public final void J0() {
        int i;
        this.O1 = -1;
        this.P1 = -1;
        this.N1 = -1;
        this.Q1 = -1;
        boolean z = true;
        this.S1 = 1;
        if (this.c2 == null) {
            ij7 s1 = ij7.s1(this.a);
            long j = this.l2;
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
            TLRPC.ChatFull N0 = ij7.s1(this.a).N0(j);
            if ((M0 == null || TextUtils.isEmpty(bf2.K(M0, false))) && (N0 == null || N0.exported_invite == null)) {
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
        if (i == ov7.r && this.c2 != null && this.d2.isEmpty()) {
            this.d2 = new ArrayList(ij7.s1(this.a).F);
            this.l1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ov7.f(this.a).n(this, ov7.r);
    }

    @Override
    public final ulc y0(Context context) {
        return new lz5(this, context);
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.n2 = this.t1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.n2) < this.f2 && !this.m2) {
            Activity X = bm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof gw1) {
                boolean ba = ((gw1) eVar).ba();
                this.m2 = true;
                pj5 pj5Var = new pj5(this, n7Var, (byte) 16);
                if (ba) {
                    j = 200;
                } else {
                    j = 0;
                }
                bm.g3(pj5Var, j);
                return;
            }
            this.m2 = true;
            r0(true);
            n7Var.requestFocus();
            bm.f3(new kz5(n7Var, (byte) 0));
        }
    }
}
