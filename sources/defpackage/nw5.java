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
public class nw5 extends ahc implements jr7 {
    public final gl6 J1;
    public final mw5 K1;
    public final xc L1;
    public final jw5 M1;
    public int N1;
    public int O1;
    public int P1;
    public int Q1;
    public int R1;
    public int S1;
    public AnimatorSet T1;
    public final ArrayList U1;
    public final gl6 V1;
    public boolean W1;
    public float X1;
    public ValueAnimator Y1;
    public ag5 Z1;
    public int a2;
    public mf5 b2;
    public pv3 c2;
    public ArrayList d2;
    public int e2;
    public final float f2;
    public final e g2;
    public final g6 h2;
    public int i2;
    public final yr4 j2;
    public int k2;
    public final long l2;
    public boolean m2;
    public float n2;
    public boolean o2;
    public TLRPC.TL_chatInviteExported p2;

    public nw5(Context context, int i, gl6 gl6Var, long j, e eVar, ysb ysbVar) {
        super(i, ysbVar, context);
        this.U1 = new ArrayList();
        this.V1 = new gl6();
        this.X1 = 0.0f;
        this.h2 = new g6(this, (byte) 7);
        this.J1 = gl6Var;
        this.w1 = false;
        this.g2 = eVar;
        this.l2 = j;
        G();
        this.r1.L.setHint(ve6.M0(2131745490, null));
        this.f2 = ViewConfiguration.get(context).getScaledTouchSlop();
        jw5 jw5Var = new jw5(this);
        this.M1 = jw5Var;
        this.k1 = jw5Var;
        b1a b1aVar = this.j1;
        hw5 hw5Var = new hw5(this);
        this.l1 = hw5Var;
        b1aVar.setAdapter(hw5Var);
        this.p1.e(false, false);
        this.p1.setVisibility(8);
        ArrayList arrayList = pw2.r(i).f0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (X1 != null && !X1.self && !X1.deleted) {
                this.U1.add(X1);
            }
        }
        mw5 mw5Var = new mw5(this, context);
        this.K1 = mw5Var;
        this.j1.setOnItemClickListener(new dh1(this, j, eVar, gl6Var, context));
        b1a b1aVar2 = this.j1;
        fd3 fd3Var = new fd3();
        fd3Var.o = q53.f;
        fd3Var.e = (short) 150;
        fd3Var.c = (short) 150;
        fd3Var.d = (short) 150;
        this.d0 = false;
        b1aVar2.setItemAnimator(fd3Var);
        J0();
        xc xcVar = new xc(this, context, (byte) 3);
        this.L1 = xcVar;
        xcVar.setVisibility(8);
        xcVar.setClipChildren(false);
        xcVar.addView(mw5Var);
        this.b.addView(xcVar);
        yr4 yr4Var = new yr4(ysbVar, context, false);
        this.j2 = yr4Var;
        yr4Var.setImageResource(2131231201);
        yr4Var.setOnClickListener(new cg(this, context, j, (byte) 4));
        yr4Var.e(false, false);
        yr4Var.setContentDescription(ve6.M0(2131747973, null));
        this.b.addView(yr4Var, yr4.b());
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).topMargin = gl.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).leftMargin = gl.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).rightMargin = gl.M(4.0f);
    }

    @Override
    public final void B0(String str) {
        jw5 jw5Var = this.M1;
        if (jw5Var.h != null) {
            Utilities.g.a(jw5Var.h);
            jw5Var.h = null;
        }
        jw5Var.c.clear();
        jw5Var.d.clear();
        jw5Var.e.f(null, null);
        jw5Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        jw5Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        b1a b1aVar = jw5Var.n.j1;
        if (!isEmpty) {
            bc9 adapter = b1aVar.getAdapter();
            nw5 nw5Var = jw5Var.n;
            sb9 sb9Var = nw5Var.k1;
            if (adapter != sb9Var) {
                nw5Var.j1.setAdapter(sb9Var);
            }
            jw5Var.n.p1.e(true, false);
            aq3 aq3Var = Utilities.g;
            iw5 iw5Var = new iw5(jw5Var, str, (byte) 0);
            jw5Var.h = iw5Var;
            aq3Var.d(iw5Var, 300L);
            return;
        }
        bc9 adapter2 = b1aVar.getAdapter();
        nw5 nw5Var2 = jw5Var.n;
        sb9 sb9Var2 = nw5Var2.l1;
        if (adapter2 != sb9Var2) {
            nw5Var2.j1.setAdapter(sb9Var2);
        }
    }

    @Override
    public final void F() {
        super.F();
        if (this.m2) {
            Activity X = gl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
                if (eVar instanceof ov1) {
                    ((ov1) eVar).ha(true, true);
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
            xc xcVar = this.L1;
            if (z2) {
                xcVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.X1;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.Y1 = ofFloat;
                ofFloat.addUpdateListener(new dh4(this, (byte) 16));
                this.Y1.addListener(new fh4((byte) 9, this, z2));
                this.Y1.setDuration(150L);
                this.Y1.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.X1 = f;
                this.b.invalidate();
                if (!z2) {
                    xcVar.setVisibility(8);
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
            fg7 s1 = fg7.s1(this.a);
            long j = this.l2;
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
            TLRPC.ChatFull N0 = fg7.s1(this.a).N0(j);
            if ((M0 == null || TextUtils.isEmpty(ae2.K(M0, false))) && (N0 == null || N0.exported_invite == null)) {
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
        if (i == nr7.r && this.c2 != null && this.d2.isEmpty()) {
            this.d2 = new ArrayList(fg7.s1(this.a).F);
            this.l1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        nr7.f(this.a).n(this, nr7.r);
    }

    @Override
    public final ygc y0(Context context) {
        return new fw5(this, context);
    }

    @Override
    public final void z0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.n2 = this.t1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.n2) < this.f2 && !this.m2) {
            Activity X = gl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof ov1) {
                boolean da = ((ov1) eVar).da();
                this.m2 = true;
                uj5 uj5Var = new uj5(this, l7Var, (byte) 12);
                if (da) {
                    j = 200;
                } else {
                    j = 0;
                }
                gl.e3(uj5Var, j);
                return;
            }
            this.m2 = true;
            r0(true);
            l7Var.requestFocus();
            gl.d3(new ew5(l7Var, (byte) 0));
        }
    }
}
