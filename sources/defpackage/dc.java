package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class dc extends y85 implements uv7 {
    public final long V;
    public FrameLayout W;
    public ky4 X;
    public LinearLayout Y;
    public vb Z;
    public kd6 a0;
    public boolean c0;
    public kqc d0;
    public kqc e0;
    public boolean h0;
    public xb i0;
    public final qb b0 = new qb(this, (byte) 1);
    public String[] f0 = null;
    public final List g0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public dc(long j) {
        this.V = j;
        this.Q = true;
        this.P = nm.M(60.0f);
    }

    public static String R0(int i) {
        float f = i / 10.0f;
        if (((int) f) == f) {
            Locale locale = Locale.US;
            return mq1.o(i / 10, "%");
        }
        return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
    }

    public final void K0(boolean z) {
        e eVar;
        if (getParentLayout() != null && getParentLayout().getFragmentStack() != null) {
            jr5 parentLayout = getParentLayout();
            List fragmentStack = parentLayout.getFragmentStack();
            int size = fragmentStack.size() - 1;
            while (true) {
                if (size > 0) {
                    eVar = (e) fragmentStack.get(size);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).a() == this.V) {
                        break;
                    }
                    size--;
                } else {
                    size = -1;
                    eVar = null;
                    break;
                }
            }
            if (eVar != null) {
                for (int size2 = fragmentStack.size() - 1; size2 > size; size2--) {
                    ((ActionBarLayout) parentLayout).c0((e) fragmentStack.get(size2), false);
                }
                finishFragment();
            } else {
                finishFragment();
                eVar = parentLayout.getBackgroundFragment();
            }
        } else {
            finishFragment();
            eVar = null;
        }
        if (eVar != null) {
            if (z) {
                u41.b0(eVar).I(2131624098, ki6.M0(2131754324, null), nm.X2(ki6.M0(2131754325, null))).j();
            } else {
                u41.b0(eVar).I(2131623990, ki6.M0(2131754310, null), ki6.M0(2131754311, null)).j();
            }
        }
    }

    public final void L0(ArrayList arrayList, o4f o4fVar) {
        int i;
        if (getParentActivity() == null) {
            return;
        }
        d3f d3fVar = new d3f(-2);
        d3fVar.c = (ub) super.w0(getParentActivity());
        arrayList.add(d3fVar);
        arrayList.add(bc.i(2131231823, ki6.M0(2131753106, null), ki6.M0(2131753107, null)));
        arrayList.add(bc.i(2131232103, ki6.M0(2131753104, null), ki6.M0(2131753105, null)));
        arrayList.add(bc.i(2131231819, ki6.M0(2131753102, null), ki6.M0(2131753103, null)));
        arrayList.add(d3f.D(1, null));
        arrayList.add(d3f.v(ki6.M0(2131754329, null)));
        int f = getMessagesController().r4.T2.f();
        int i2 = this.e0.commission_permille;
        int f2 = getMessagesController().r4.U2.f();
        tb tbVar = new tb((byte) 0);
        pb pbVar = new pb(this, (byte) 1);
        d3f d3fVar2 = new d3f(15);
        d3fVar2.A = i2;
        d3fVar2.D = pbVar;
        dva dvaVar = new dva();
        dvaVar.a = f;
        dvaVar.b = f2;
        dvaVar.e = new saa(tbVar, (byte) 8);
        d3fVar2.H = dvaVar;
        d3fVar2.C = -1L;
        kqc kqcVar = this.d0;
        if (kqcVar == null) {
            i = -1;
        } else {
            i = kqcVar.commission_permille;
        }
        d3fVar2.C = i;
        arrayList.add(d3fVar2);
        arrayList.add(d3f.E(ki6.M0(2131754328, null)));
        arrayList.add(d3f.v(ki6.M0(2131754327, null)));
        String[] strArr = this.f0;
        List list = this.g0;
        if (strArr == null) {
            this.f0 = new String[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                if (intValue == 0) {
                    this.f0[i3] = ki6.M0(2131748840, null);
                } else if (intValue >= 12 && intValue % 12 == 0) {
                    this.f0[i3] = ki6.G(intValue / 12, "YearsShort", new Object[0]);
                } else {
                    this.f0[i3] = ki6.G(intValue, "MonthsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.f0;
        int indexOf = list.indexOf(Integer.valueOf(this.e0.duration_months));
        pb pbVar2 = new pb(this, (byte) 2);
        d3f d3fVar3 = new d3f(14);
        d3fVar3.q = strArr2;
        d3fVar3.A = indexOf;
        d3fVar3.D = pbVar2;
        d3fVar3.C = -1L;
        kqc kqcVar2 = this.d0;
        if (kqcVar2 != null) {
            if (kqcVar2.duration_months <= 0) {
                d3fVar3.C = list.size() - 1;
            } else {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.d0.duration_months) {
                        d3fVar3.C = size;
                        break;
                    }
                    size--;
                }
            }
        }
        arrayList.add(d3fVar3);
        arrayList.add(d3f.E(ki6.M0(2131754326, null)));
        arrayList.add(zb.i(2, getThemedColor(aje.dk), ki6.M0(2131754322, null), ki6.M0(2131754323, null)));
        arrayList.add(d3f.D(3, null));
        if (!this.c0 && this.e0.end_date == 0) {
            d3f e = d3f.e(4, ki6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(d3f.D(5, null));
        }
        arrayList.add(d3f.D(6, null));
        arrayList.add(d3f.D(7, null));
    }

    public final kqc M0() {
        kqc kqcVar = new kqc();
        kqcVar.commission_permille = Utilities.j(50, getMessagesController().r4.U2.f(), getMessagesController().r4.T2.f());
        kqcVar.duration_months = 1;
        return kqcVar;
    }

    public final void N0(ze zeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        zeVar.dismiss();
        if (tLObject instanceof kqc) {
            kqc kqcVar = (kqc) tLObject;
            gj7 messagesController = getMessagesController();
            long j = this.V;
            rzc c2 = messagesController.c2(j);
            if (c2 != null) {
                c2.starref_program = kqcVar;
                getMessagesStorage().q2(c2, false);
                yv7.f(this.currentAccount).k(yv7.G0, Long.valueOf(j), c2);
            }
            K0(false);
        } else if (tL_error != null) {
            u41.e0(tL_error);
        }
    }

    public final void O0(Context context) {
        String G;
        int i;
        int i2;
        if (!this.Z.h0) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        nee neeVar = new nee(context, this.resourceProvider);
        qb qbVar = new qb(this, (byte) 2);
        neeVar.g(ki6.M0(2131754329, null), R0(this.e0.commission_permille), null, null);
        String M0 = ki6.M0(2131754327, null);
        int i3 = this.e0.duration_months;
        if (i3 <= 0) {
            G = ki6.M0(2131748840, null);
        } else if (i3 >= 12 && i3 % 12 == 0) {
            G = ki6.G(i3 / 12, "Years", new Object[0]);
        } else {
            G = ki6.G(i3, "Months", new Object[0]);
        }
        neeVar.g(M0, G, null, null);
        frameLayout.addView(neeVar, nqh.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 0.0f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M02 = ki6.M0(2131754332, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M02;
        if (this.c0) {
            i = 2131754315;
        } else {
            i = 2131754301;
        }
        zeVar.X = ki6.M0(i, null);
        alertDialog$Builder.n(frameLayout);
        if (this.c0) {
            i2 = 2131754316;
        } else {
            i2 = 2131754302;
        }
        alertDialog$Builder.j(ki6.M0(i2, null), new l0(qbVar, (byte) 6));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public final void P0(int i) {
        xb xbVar = this.i0;
        if (xbVar != null) {
            int i2 = xbVar.G(i).d;
            if (i2 == 4) {
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                int i3 = aje.A6;
                cke.X(textView, i3, this.resourceProvider);
                textView.setText(nm.X2(ki6.M0(2131754307, null)));
                linearLayout.addView(textView, nqh.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                yb ybVar = new yb(getParentActivity(), (byte) 0);
                ybVar.setPadding(nm.M(15.0f), 0, 0, 0);
                ybVar.setTextSize(1, 16.0f);
                cke.X(ybVar, i3, this.resourceProvider);
                ybVar.setText(nm.X2(ki6.M0(2131754306, null)));
                linearLayout.addView(ybVar, nqh.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                yb ybVar2 = new yb(getParentActivity(), (byte) 0);
                ybVar2.setPadding(nm.M(15.0f), 0, 0, 0);
                ybVar2.setTextSize(1, 16.0f);
                cke.X(ybVar2, i3, this.resourceProvider);
                ybVar2.setText(nm.X2(ki6.M0(2131754305, null)));
                linearLayout.addView(ybVar2, nqh.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                yb ybVar3 = new yb(getParentActivity(), (byte) 0);
                ybVar3.setPadding(nm.M(15.0f), 0, 0, 0);
                ybVar3.setTextSize(1, 16.0f);
                cke.X(ybVar3, i3, this.resourceProvider);
                ybVar3.setText(nm.X2(ki6.M0(2131754304, null)));
                linearLayout.addView(ybVar3, nqh.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131754332, null);
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(ki6.M0(2131754308, null), new l0(this, (byte) 7));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i2 == 2) {
                presentFragment(new fnb(this.V));
            }
        }
    }

    public final void Q0(ze zeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        zeVar.dismiss();
        if (tLObject instanceof kqc) {
            kqc kqcVar = (kqc) tLObject;
            gj7 messagesController = getMessagesController();
            long j = this.V;
            rzc c2 = messagesController.c2(j);
            if (c2 != null) {
                kqc kqcVar2 = this.e0;
                kqcVar2.flags |= 2;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (getConnectionsManager().isTestBackend()) {
                    i = 300;
                } else {
                    i = 86400;
                }
                kqcVar2.end_date = currentTime + i;
                c2.starref_program = kqcVar;
                getMessagesStorage().q2(c2, false);
                yv7.f(this.currentAccount).k(yv7.G0, Long.valueOf(j), c2);
            }
            K0(true);
        } else if (tL_error != null) {
            u41.e0(tL_error);
        }
    }

    public final void S0(boolean z) {
        int i;
        int i2;
        vb vbVar = this.Z;
        if (!this.c0 && this.e0.end_date == 0) {
            i = 2131754303;
        } else {
            i = 2131754317;
        }
        vbVar.i(ki6.M0(i, null), z, true);
        qb qbVar = this.b0;
        nm.r(qbVar);
        qbVar.run();
        kd6 kd6Var = this.a0;
        if (!this.c0 && this.e0.end_date == 0) {
            i2 = 2131754300;
        } else {
            i2 = 2131754313;
        }
        kd6Var.setText(nm.S2(ki6.M0(i2, null), -1, 0, new qb(this, (byte) 0), null));
        T0();
        xb xbVar = this.i0;
        if (xbVar != null) {
            xbVar.O(z);
        }
    }

    public final void T0() {
        boolean z;
        kqc kqcVar;
        vb vbVar = this.Z;
        kqc kqcVar2 = this.e0;
        if (kqcVar2.end_date == 0 && ((kqcVar = this.d0) == null || kqcVar.commission_permille != kqcVar2.commission_permille || kqcVar.duration_months != kqcVar2.duration_months)) {
            z = true;
        } else {
            z = false;
        }
        vbVar.setEnabled(z);
    }

    @Override
    public final View createView(Context context) {
        this.K = false;
        this.I = nm.M(238.0f);
        cke.h(aje.c5, null, new ub((byte) 0, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClickable(true);
        ky4 ky4Var = new ky4(context, 1, 3);
        this.X = ky4Var;
        ay4 ay4Var = ky4Var.b;
        ay4Var.z = aje.Ok;
        ay4Var.A = aje.Pk;
        ay4Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, nqh.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        r0(ki6.M0(2131753098, null), ki6.M0(2131753099, null), this.W, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(1);
        cke.h(aje.X5, getResourceProvider(), this.Y);
        View view = new View(context);
        cke.h(aje.X6, getResourceProvider(), view);
        this.Y.addView(view, new LinearLayout.LayoutParams(nqh.z(-1.0f), nqh.z(1.0f / nm.p)));
        vb vbVar = new vb(context, true, this.resourceProvider, (byte) 0);
        vbVar.setRoundRadius(24);
        this.Z = vbVar;
        vbVar.i(ki6.M0(2131754317, null), false, true);
        this.Z.setOnClickListener(new s(this, context, (byte) 7));
        this.Y.addView(this.Z, nqh.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        kd6 kd6Var = new kd6(context, this.resourceProvider);
        this.a0 = kd6Var;
        cke.X(kd6Var, aje.t6, getResourceProvider());
        cke.G(this.a0, aje.Rc, getResourceProvider());
        this.a0.setTextSize(1, 12.0f);
        this.a0.setGravity(17);
        this.Y.addView(this.a0, nqh.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        S0(false);
        ((FrameLayout) this.fragmentView).addView(this.Y, nqh.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, nm.M(84.0f));
        this.c.setOnItemClickListener(new t(this, (byte) 2));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        return this.fragmentView;
    }

    @Override
    public final int getNavigationBarColor() {
        return getThemedColor(aje.X5);
    }

    @Override
    public final boolean onFragmentCreate() {
        this.h0 = true;
        this.c0 = true;
        this.e0 = M0();
        this.d0 = null;
        gj7 messagesController = getMessagesController();
        long j = this.V;
        rzc c2 = messagesController.c2(j);
        if (c2 != null) {
            this.c0 = false;
            kqc kqcVar = c2.starref_program;
            this.e0 = kqcVar;
            if (kqcVar == null) {
                this.c0 = true;
                this.e0 = M0();
                this.d0 = null;
            } else {
                kqc kqcVar2 = new kqc();
                this.d0 = kqcVar2;
                kqc kqcVar3 = this.e0;
                kqcVar2.commission_permille = kqcVar3.commission_permille;
                kqcVar2.duration_months = kqcVar3.duration_months;
            }
        } else {
            qzc b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                getMessagesController().k3(b2, getClassGuid(), true, new pb(this, (byte) 0));
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.h0 = false;
        nm.r(this.b0);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, nm.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.Y.setPadding(0, 0, 0, i4);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ky4 ky4Var = this.X;
        if (ky4Var != null) {
            ky4Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ky4 ky4Var = this.X;
        if (ky4Var != null) {
            ky4Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override
    public final of9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.i0 = xbVar;
        return xbVar;
    }

    @Override
    public final j3b u0() {
        wb wbVar = new wb(getParentActivity(), (byte) 0);
        wbVar.c();
        return wbVar;
    }

    @Override
    public final View w0(Context context) {
        throw null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
