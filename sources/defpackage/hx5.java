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
public class hx5 extends yhc implements as7 {
    public final am6 J1;
    public final gx5 K1;
    public final fd L1;
    public final dx5 M1;
    public int N1;
    public int O1;
    public int P1;
    public int Q1;
    public int R1;
    public int S1;
    public AnimatorSet T1;
    public final ArrayList U1;
    public final am6 V1;
    public boolean W1;
    public float X1;
    public ValueAnimator Y1;
    public ug5 Z1;
    public int a2;
    public gg5 b2;
    public iw3 c2;
    public ArrayList d2;
    public int e2;
    public final float f2;
    public final e g2;
    public final g6 h2;
    public int i2;
    public final rs4 j2;
    public int k2;
    public final long l2;
    public boolean m2;
    public float n2;
    public boolean o2;
    public TLRPC.TL_chatInviteExported p2;

    public hx5(Context context, int i, am6 am6Var, long j, e eVar, stb stbVar) {
        super(i, stbVar, context);
        this.U1 = new ArrayList();
        this.V1 = new am6();
        this.X1 = 0.0f;
        this.h2 = new g6(this, (byte) 7);
        this.J1 = am6Var;
        this.w1 = false;
        this.g2 = eVar;
        this.l2 = j;
        F();
        this.r1.L.setHint(pf6.M0(2131745485, null));
        this.f2 = ViewConfiguration.get(context).getScaledTouchSlop();
        dx5 dx5Var = new dx5(this);
        this.M1 = dx5Var;
        this.k1 = dx5Var;
        s1a s1aVar = this.j1;
        bx5 bx5Var = new bx5(this);
        this.l1 = bx5Var;
        s1aVar.setAdapter(bx5Var);
        this.p1.e(false, false);
        this.p1.setVisibility(8);
        ArrayList arrayList = ix2.r(i).f0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User X1 = zg7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (X1 != null && !X1.self && !X1.deleted) {
                this.U1.add(X1);
            }
        }
        gx5 gx5Var = new gx5(this, context);
        this.K1 = gx5Var;
        this.j1.setOnItemClickListener(new qh1(this, j, eVar, am6Var, context));
        s1a s1aVar2 = this.j1;
        yd3 yd3Var = new yd3();
        yd3Var.o = j63.f;
        yd3Var.e = (short) 150;
        yd3Var.c = (short) 150;
        yd3Var.d = (short) 150;
        this.d0 = false;
        s1aVar2.setItemAnimator(yd3Var);
        J0();
        fd fdVar = new fd(this, context, (byte) 3);
        this.L1 = fdVar;
        fdVar.setVisibility(8);
        fdVar.setClipChildren(false);
        fdVar.addView(gx5Var);
        this.b.addView(fdVar);
        rs4 rs4Var = new rs4(stbVar, context, false);
        this.j2 = rs4Var;
        rs4Var.setImageResource(2131231201);
        rs4Var.setOnClickListener(new kg(this, context, j, (byte) 4));
        rs4Var.e(false, false);
        rs4Var.setContentDescription(pf6.M0(2131747968, null));
        this.b.addView(rs4Var, rs4.b());
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).topMargin = ol.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).leftMargin = ol.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.p1.getLayoutParams()).rightMargin = ol.M(4.0f);
    }

    @Override
    public final void B0(String str) {
        dx5 dx5Var = this.M1;
        if (dx5Var.h != null) {
            Utilities.g.a(dx5Var.h);
            dx5Var.h = null;
        }
        dx5Var.c.clear();
        dx5Var.d.clear();
        dx5Var.e.f(null, null);
        dx5Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        dx5Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        s1a s1aVar = dx5Var.n.j1;
        if (!isEmpty) {
            sc9 adapter = s1aVar.getAdapter();
            hx5 hx5Var = dx5Var.n;
            lc9 lc9Var = hx5Var.k1;
            if (adapter != lc9Var) {
                hx5Var.j1.setAdapter(lc9Var);
            }
            dx5Var.n.p1.e(true, false);
            uq3 uq3Var = Utilities.g;
            cx5 cx5Var = new cx5(dx5Var, str, (byte) 0);
            dx5Var.h = cx5Var;
            uq3Var.d(cx5Var, 300L);
            return;
        }
        sc9 adapter2 = s1aVar.getAdapter();
        hx5 hx5Var2 = dx5Var.n;
        lc9 lc9Var2 = hx5Var2.l1;
        if (adapter2 != lc9Var2) {
            hx5Var2.j1.setAdapter(lc9Var2);
        }
    }

    @Override
    public final void E() {
        super.E();
        if (this.m2) {
            Activity X = ol.X(getContext());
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
            fd fdVar = this.L1;
            if (z2) {
                fdVar.setVisibility(0);
            }
            float f = 0.0f;
            if (z) {
                float f2 = this.X1;
                if (z2) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.Y1 = ofFloat;
                ofFloat.addUpdateListener(new yh4(this, (byte) 16));
                this.Y1.addListener(new ai4((byte) 9, this, z2));
                this.Y1.setDuration(150L);
                this.Y1.start();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                this.X1 = f;
                this.b.invalidate();
                if (!z2) {
                    fdVar.setVisibility(8);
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
            zg7 s1 = zg7.s1(this.a);
            long j = this.l2;
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
            TLRPC.ChatFull N0 = zg7.s1(this.a).N0(j);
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
        if (i == es7.r && this.c2 != null && this.d2.isEmpty()) {
            this.d2 = new ArrayList(zg7.s1(this.a).F);
            this.l1.f();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        es7.f(this.a).n(this, es7.r);
    }

    @Override
    public final whc y0(Context context) {
        return new zw5(this, context);
    }

    @Override
    public final void z0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        if (motionEvent.getAction() == 0) {
            this.n2 = this.t1;
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.n2) < this.f2 && !this.m2) {
            Activity X = ol.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof bw1) {
                boolean ea = ((bw1) eVar).ea();
                this.m2 = true;
                ok5 ok5Var = new ok5(this, l7Var, (byte) 12);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                ol.e3(ok5Var, j);
                return;
            }
            this.m2 = true;
            r0(true);
            l7Var.requestFocus();
            ol.d3(new yw5(l7Var, (byte) 0));
        }
    }
}
