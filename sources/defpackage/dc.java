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
public final class dc extends z85 implements ax7 {
    public final long V;
    public FrameLayout W;
    public ly4 X;
    public LinearLayout Y;
    public vb Z;
    public od6 a0;
    public boolean c0;
    public ctc d0;
    public ctc e0;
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
            return oq1.o(i / 10, "%");
        }
        return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
    }

    public final void K0(boolean z) {
        e eVar;
        if (getParentLayout() != null && getParentLayout().getFragmentStack() != null) {
            lr5 parentLayout = getParentLayout();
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
                v41.b0(eVar).I(2131624098, fj6.M0(2131754324, null), nm.X2(fj6.M0(2131754325, null))).j();
            } else {
                v41.b0(eVar).I(2131623990, fj6.M0(2131754310, null), fj6.M0(2131754311, null)).j();
            }
        }
    }

    public final void L0(ArrayList arrayList, f8f f8fVar) {
        int i;
        if (getParentActivity() == null) {
            return;
        }
        v6f v6fVar = new v6f(-2);
        v6fVar.c = (ub) super.w0(getParentActivity());
        arrayList.add(v6fVar);
        arrayList.add(bc.i(2131231823, fj6.M0(2131753106, null), fj6.M0(2131753107, null)));
        arrayList.add(bc.i(2131232103, fj6.M0(2131753104, null), fj6.M0(2131753105, null)));
        arrayList.add(bc.i(2131231819, fj6.M0(2131753102, null), fj6.M0(2131753103, null)));
        arrayList.add(v6f.D(1, null));
        arrayList.add(v6f.v(fj6.M0(2131754329, null)));
        int f = getMessagesController().r4.V2.f();
        int i2 = this.e0.commission_permille;
        int f2 = getMessagesController().r4.W2.f();
        tb tbVar = new tb((byte) 0);
        pb pbVar = new pb(this, (byte) 1);
        v6f v6fVar2 = new v6f(15);
        v6fVar2.A = i2;
        v6fVar2.D = pbVar;
        ywa ywaVar = new ywa();
        ywaVar.a = f;
        ywaVar.b = f2;
        ywaVar.e = new w6a(tbVar, (byte) 12);
        v6fVar2.H = ywaVar;
        v6fVar2.C = -1L;
        ctc ctcVar = this.d0;
        if (ctcVar == null) {
            i = -1;
        } else {
            i = ctcVar.commission_permille;
        }
        v6fVar2.C = i;
        arrayList.add(v6fVar2);
        arrayList.add(v6f.E(fj6.M0(2131754328, null)));
        arrayList.add(v6f.v(fj6.M0(2131754327, null)));
        String[] strArr = this.f0;
        List list = this.g0;
        if (strArr == null) {
            this.f0 = new String[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                if (intValue == 0) {
                    this.f0[i3] = fj6.M0(2131748840, null);
                } else if (intValue >= 12 && intValue % 12 == 0) {
                    this.f0[i3] = fj6.G(intValue / 12, "YearsShort", new Object[0]);
                } else {
                    this.f0[i3] = fj6.G(intValue, "MonthsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.f0;
        int indexOf = list.indexOf(Integer.valueOf(this.e0.duration_months));
        pb pbVar2 = new pb(this, (byte) 2);
        v6f v6fVar3 = new v6f(14);
        v6fVar3.q = strArr2;
        v6fVar3.A = indexOf;
        v6fVar3.D = pbVar2;
        v6fVar3.C = -1L;
        ctc ctcVar2 = this.d0;
        if (ctcVar2 != null) {
            if (ctcVar2.duration_months <= 0) {
                v6fVar3.C = list.size() - 1;
            } else {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.d0.duration_months) {
                        v6fVar3.C = size;
                        break;
                    }
                    size--;
                }
            }
        }
        arrayList.add(v6fVar3);
        arrayList.add(v6f.E(fj6.M0(2131754326, null)));
        arrayList.add(zb.i(2, getThemedColor(yle.dk), fj6.M0(2131754322, null), fj6.M0(2131754323, null)));
        arrayList.add(v6f.D(3, null));
        if (!this.c0 && this.e0.end_date == 0) {
            v6f e = v6f.e(4, fj6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(v6f.D(5, null));
        }
        arrayList.add(v6f.D(6, null));
        arrayList.add(v6f.D(7, null));
    }

    public final ctc M0() {
        ctc ctcVar = new ctc();
        ctcVar.commission_permille = Utilities.j(50, getMessagesController().r4.W2.f(), getMessagesController().r4.V2.f());
        ctcVar.duration_months = 1;
        return ctcVar;
    }

    public final void N0(ze zeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        zeVar.dismiss();
        if (tLObject instanceof ctc) {
            ctc ctcVar = (ctc) tLObject;
            mk7 messagesController = getMessagesController();
            long j = this.V;
            l2d c2 = messagesController.c2(j);
            if (c2 != null) {
                c2.starref_program = ctcVar;
                getMessagesStorage().r2(c2, false);
                ex7.f(this.currentAccount).k(ex7.G0, Long.valueOf(j), c2);
            }
            K0(false);
        } else if (tL_error != null) {
            v41.e0(tL_error);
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
        jhe jheVar = new jhe(context, this.resourceProvider);
        qb qbVar = new qb(this, (byte) 2);
        jheVar.g(fj6.M0(2131754329, null), R0(this.e0.commission_permille), null, null);
        String M0 = fj6.M0(2131754327, null);
        int i3 = this.e0.duration_months;
        if (i3 <= 0) {
            G = fj6.M0(2131748840, null);
        } else if (i3 >= 12 && i3 % 12 == 0) {
            G = fj6.G(i3 / 12, "Years", new Object[0]);
        } else {
            G = fj6.G(i3, "Months", new Object[0]);
        }
        jheVar.g(M0, G, null, null);
        frameLayout.addView(jheVar, euh.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 0.0f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M02 = fj6.M0(2131754332, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M02;
        if (this.c0) {
            i = 2131754315;
        } else {
            i = 2131754301;
        }
        zeVar.X = fj6.M0(i, null);
        alertDialog$Builder.n(frameLayout);
        if (this.c0) {
            i2 = 2131754316;
        } else {
            i2 = 2131754302;
        }
        alertDialog$Builder.j(fj6.M0(i2, null), new l0(qbVar, (byte) 6));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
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
                int i3 = yle.A6;
                ane.X(textView, i3, this.resourceProvider);
                textView.setText(nm.X2(fj6.M0(2131754307, null)));
                linearLayout.addView(textView, euh.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                yb ybVar = new yb(getParentActivity(), (byte) 0);
                ybVar.setPadding(nm.M(15.0f), 0, 0, 0);
                ybVar.setTextSize(1, 16.0f);
                ane.X(ybVar, i3, this.resourceProvider);
                ybVar.setText(nm.X2(fj6.M0(2131754306, null)));
                linearLayout.addView(ybVar, euh.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                yb ybVar2 = new yb(getParentActivity(), (byte) 0);
                ybVar2.setPadding(nm.M(15.0f), 0, 0, 0);
                ybVar2.setTextSize(1, 16.0f);
                ane.X(ybVar2, i3, this.resourceProvider);
                ybVar2.setText(nm.X2(fj6.M0(2131754305, null)));
                linearLayout.addView(ybVar2, euh.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                yb ybVar3 = new yb(getParentActivity(), (byte) 0);
                ybVar3.setPadding(nm.M(15.0f), 0, 0, 0);
                ybVar3.setTextSize(1, 16.0f);
                ane.X(ybVar3, i3, this.resourceProvider);
                ybVar3.setText(nm.X2(fj6.M0(2131754304, null)));
                linearLayout.addView(ybVar3, euh.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                alertDialog$Builder.a.V = fj6.M0(2131754332, null);
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(fj6.M0(2131754308, null), new l0(this, (byte) 7));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i2 == 2) {
                presentFragment(new npb(this.V));
            }
        }
    }

    public final void Q0(ze zeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        zeVar.dismiss();
        if (tLObject instanceof ctc) {
            ctc ctcVar = (ctc) tLObject;
            mk7 messagesController = getMessagesController();
            long j = this.V;
            l2d c2 = messagesController.c2(j);
            if (c2 != null) {
                ctc ctcVar2 = this.e0;
                ctcVar2.flags |= 2;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (getConnectionsManager().isTestBackend()) {
                    i = 300;
                } else {
                    i = 86400;
                }
                ctcVar2.end_date = currentTime + i;
                c2.starref_program = ctcVar;
                getMessagesStorage().r2(c2, false);
                ex7.f(this.currentAccount).k(ex7.G0, Long.valueOf(j), c2);
            }
            K0(true);
        } else if (tL_error != null) {
            v41.e0(tL_error);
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
        vbVar.i(fj6.M0(i, null), z, true);
        qb qbVar = this.b0;
        nm.r(qbVar);
        qbVar.run();
        od6 od6Var = this.a0;
        if (!this.c0 && this.e0.end_date == 0) {
            i2 = 2131754300;
        } else {
            i2 = 2131754313;
        }
        od6Var.setText(nm.S2(fj6.M0(i2, null), -1, 0, new qb(this, (byte) 0), null));
        T0();
        xb xbVar = this.i0;
        if (xbVar != null) {
            xbVar.O(z);
        }
    }

    public final void T0() {
        boolean z;
        ctc ctcVar;
        vb vbVar = this.Z;
        ctc ctcVar2 = this.e0;
        if (ctcVar2.end_date == 0 && ((ctcVar = this.d0) == null || ctcVar.commission_permille != ctcVar2.commission_permille || ctcVar.duration_months != ctcVar2.duration_months)) {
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
        ane.h(yle.c5, null, new ub((byte) 0, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClickable(true);
        ly4 ly4Var = new ly4(context, 1, 3);
        this.X = ly4Var;
        by4 by4Var = ly4Var.b;
        by4Var.z = yle.Ok;
        by4Var.A = yle.Pk;
        by4Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, euh.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        r0(fj6.M0(2131753098, null), fj6.M0(2131753099, null), this.W, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(1);
        ane.h(yle.X5, getResourceProvider(), this.Y);
        View view = new View(context);
        ane.h(yle.X6, getResourceProvider(), view);
        this.Y.addView(view, new LinearLayout.LayoutParams(euh.z(-1.0f), euh.z(1.0f / nm.p)));
        vb vbVar = new vb(context, true, this.resourceProvider, (byte) 0);
        vbVar.setRoundRadius(24);
        this.Z = vbVar;
        vbVar.i(fj6.M0(2131754317, null), false, true);
        this.Z.setOnClickListener(new s(this, context, (byte) 7));
        this.Y.addView(this.Z, euh.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        od6 od6Var = new od6(context, this.resourceProvider);
        this.a0 = od6Var;
        ane.X(od6Var, yle.t6, getResourceProvider());
        ane.G(this.a0, yle.Rc, getResourceProvider());
        this.a0.setTextSize(1, 12.0f);
        this.a0.setGravity(17);
        this.Y.addView(this.a0, euh.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        S0(false);
        ((FrameLayout) this.fragmentView).addView(this.Y, euh.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, nm.M(84.0f));
        this.c.setOnItemClickListener(new t(this, (byte) 2));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.c.setItemAnimator(re3Var);
        return this.fragmentView;
    }

    @Override
    public final int getNavigationBarColor() {
        return getThemedColor(yle.X5);
    }

    @Override
    public final boolean onFragmentCreate() {
        this.h0 = true;
        this.c0 = true;
        this.e0 = M0();
        this.d0 = null;
        mk7 messagesController = getMessagesController();
        long j = this.V;
        l2d c2 = messagesController.c2(j);
        if (c2 != null) {
            this.c0 = false;
            ctc ctcVar = c2.starref_program;
            this.e0 = ctcVar;
            if (ctcVar == null) {
                this.c0 = true;
                this.e0 = M0();
                this.d0 = null;
            } else {
                ctc ctcVar2 = new ctc();
                this.d0 = ctcVar2;
                ctc ctcVar3 = this.e0;
                ctcVar2.commission_permille = ctcVar3.commission_permille;
                ctcVar2.duration_months = ctcVar3.duration_months;
            }
        } else {
            k2d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                getMessagesController().i3(b2, getClassGuid(), true, new pb(this, (byte) 0));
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
        ly4 ly4Var = this.X;
        if (ly4Var != null) {
            ly4Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ly4 ly4Var = this.X;
        if (ly4Var != null) {
            ly4Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override
    public final gh9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.i0 = xbVar;
        return xbVar;
    }

    @Override
    public final c5b u0() {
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
