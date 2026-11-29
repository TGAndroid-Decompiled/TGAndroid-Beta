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
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class cc extends e35 implements kp7 {
    public final long S;
    public FrameLayout T;
    public ku4 U;
    public LinearLayout V;
    public ub W;
    public n86 X;
    public boolean Z;
    public TL_payments.starRefProgram a0;
    public TL_payments.starRefProgram b0;
    public boolean e0;
    public wb f0;
    public final pb Y = new pb(this, (byte) 1);
    public String[] c0 = null;
    public final List d0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public cc(long j) {
        this.S = j;
        this.N = true;
        this.M = hm.L(60.0f);
    }

    public static String J0(int i) {
        float f = i / 10.0f;
        if (((int) f) == f) {
            Locale locale = Locale.US;
            return bq1.n(i / 10, "%");
        }
        return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
    }

    public final void C0(boolean z) {
        e eVar;
        if (getParentLayout() != null && getParentLayout().getFragmentStack() != null) {
            qm5 parentLayout = getParentLayout();
            List fragmentStack = parentLayout.getFragmentStack();
            int size = fragmentStack.size() - 1;
            while (true) {
                if (size > 0) {
                    eVar = (e) fragmentStack.get(size);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).a() == this.S) {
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
                d41.b0(eVar).I(2131624080, nd6.M0(2131754332, null), hm.S2(nd6.M0(2131754333, null))).j();
            } else {
                d41.b0(eVar).I(2131623990, nd6.M0(2131754318, null), nd6.M0(2131754319, null)).j();
            }
        }
    }

    public final void D0(ArrayList arrayList, ncc nccVar) {
        int i;
        if (getParentActivity() == null) {
            return;
        }
        ebc ebcVar = new ebc(-2);
        ebcVar.c = (tb) super.o0(getParentActivity());
        arrayList.add(ebcVar);
        arrayList.add(ac.i(2131231815, nd6.M0(2131753112, null), nd6.M0(2131753113, null)));
        arrayList.add(ac.i(2131232094, nd6.M0(2131753110, null), nd6.M0(2131753111, null)));
        arrayList.add(ac.i(2131231811, nd6.M0(2131753108, null), nd6.M0(2131753109, null)));
        arrayList.add(ebc.B(1, null));
        arrayList.add(ebc.u(nd6.M0(2131754337, null)));
        int f = getMessagesController().m4.L2.f();
        int i2 = this.b0.commission_permille;
        int f2 = getMessagesController().m4.M2.f();
        sb sbVar = new sb((byte) 0);
        ob obVar = new ob(this, (byte) 1);
        ebc ebcVar2 = new ebc(15);
        ebcVar2.A = i2;
        ebcVar2.D = obVar;
        wpa wpaVar = new wpa();
        wpaVar.a = f;
        wpaVar.b = f2;
        wpaVar.e = new eha(sbVar, (byte) 5);
        ebcVar2.H = wpaVar;
        ebcVar2.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram == null) {
            i = -1;
        } else {
            i = starrefprogram.commission_permille;
        }
        ebcVar2.C = i;
        arrayList.add(ebcVar2);
        arrayList.add(ebc.C(nd6.M0(2131754336, null)));
        bq1.o(2131754335, null, arrayList);
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                if (intValue == 0) {
                    this.c0[i3] = nd6.M0(2131748920, null);
                } else if (intValue >= 12 && intValue % 12 == 0) {
                    this.c0[i3] = nd6.G(intValue / 12, "YearsShort", new Object[0]);
                } else {
                    this.c0[i3] = nd6.G(intValue, "MonthsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        ob obVar2 = new ob(this, (byte) 2);
        ebc ebcVar3 = new ebc(14);
        ebcVar3.q = strArr2;
        ebcVar3.A = indexOf;
        ebcVar3.D = obVar2;
        ebcVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram2 = this.a0;
        if (starrefprogram2 != null) {
            if (starrefprogram2.duration_months <= 0) {
                ebcVar3.C = list.size() - 1;
            } else {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        ebcVar3.C = size;
                        break;
                    }
                    size--;
                }
            }
        }
        arrayList.add(ebcVar3);
        arrayList.add(ebc.C(nd6.M0(2131754334, null)));
        arrayList.add(yb.i(2, getThemedColor(brb.lk), nd6.M0(2131754330, null), nd6.M0(2131754331, null)));
        arrayList.add(ebc.B(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            ebc e = ebc.e(4, nd6.M0(2131754317, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(ebc.B(5, null));
        }
        arrayList.add(ebc.B(6, null));
        arrayList.add(ebc.B(7, null));
    }

    public final TL_payments.starRefProgram E0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().m4.M2.f(), getMessagesController().m4.L2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final void F0(ie ieVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        ieVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            ye7 messagesController = getMessagesController();
            long j = this.S;
            TLRPC.UserFull Z1 = messagesController.Z1(j);
            if (Z1 != null) {
                Z1.starref_program = starrefprogram;
                getMessagesStorage().l2(Z1, false);
                op7.f(this.currentAccount).k(op7.E0, Long.valueOf(j), Z1);
            }
            C0(false);
        } else if (tL_error != null) {
            d41.e0(tL_error);
        }
    }

    public final void G0(Context context) {
        String G;
        int i;
        int i2;
        if (!this.W.e0) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        hmb hmbVar = new hmb(context, this.resourceProvider);
        pb pbVar = new pb(this, (byte) 2);
        hmbVar.g(nd6.M0(2131754337, null), J0(this.b0.commission_permille), null, null);
        String M0 = nd6.M0(2131754335, null);
        int i3 = this.b0.duration_months;
        if (i3 <= 0) {
            G = nd6.M0(2131748920, null);
        } else if (i3 >= 12 && i3 % 12 == 0) {
            G = nd6.G(i3 / 12, "Years", new Object[0]);
        } else {
            G = nd6.G(i3, "Months", new Object[0]);
        }
        hmbVar.g(M0, G, null, null);
        frameLayout.addView(hmbVar, dve.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 0.0f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M02 = nd6.M0(2131754340, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M02;
        if (this.Z) {
            i = 2131754323;
        } else {
            i = 2131754309;
        }
        ieVar.U = nd6.M0(i, null);
        alertDialog$Builder.n(frameLayout);
        if (this.Z) {
            i2 = 2131754324;
        } else {
            i2 = 2131754310;
        }
        alertDialog$Builder.j(nd6.M0(i2, null), new m0(pbVar, (byte) 7));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.o();
    }

    public final void H0(int i) {
        wb wbVar = this.f0;
        if (wbVar != null) {
            int i2 = wbVar.G(i).d;
            if (i2 == 4) {
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(hm.L(24.0f), 0, hm.L(24.0f), 0);
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                int i3 = brb.G6;
                asb.X(textView, i3, this.resourceProvider);
                textView.setText(hm.S2(nd6.M0(2131754315, null)));
                linearLayout.addView(textView, dve.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                xb xbVar = new xb(getParentActivity(), (byte) 0);
                xbVar.setPadding(hm.L(15.0f), 0, 0, 0);
                xbVar.setTextSize(1, 16.0f);
                asb.X(xbVar, i3, this.resourceProvider);
                xbVar.setText(hm.S2(nd6.M0(2131754314, null)));
                linearLayout.addView(xbVar, dve.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                xb xbVar2 = new xb(getParentActivity(), (byte) 0);
                xbVar2.setPadding(hm.L(15.0f), 0, 0, 0);
                xbVar2.setTextSize(1, 16.0f);
                asb.X(xbVar2, i3, this.resourceProvider);
                xbVar2.setText(hm.S2(nd6.M0(2131754313, null)));
                linearLayout.addView(xbVar2, dve.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                xb xbVar3 = new xb(getParentActivity(), (byte) 0);
                xbVar3.setPadding(hm.L(15.0f), 0, 0, 0);
                xbVar3.setTextSize(1, 16.0f);
                asb.X(xbVar3, i3, this.resourceProvider);
                xbVar3.setText(hm.S2(nd6.M0(2131754312, null)));
                linearLayout.addView(xbVar3, dve.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                alertDialog$Builder.a.S = nd6.M0(2131754340, null);
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(nd6.M0(2131754316, null), new m0(this, (byte) 6));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i2 == 2) {
                presentFragment(new bib(this.S));
            }
        }
    }

    public final void I0(ie ieVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        ieVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            ye7 messagesController = getMessagesController();
            long j = this.S;
            TLRPC.UserFull Z1 = messagesController.Z1(j);
            if (Z1 != null) {
                TL_payments.starRefProgram starrefprogram2 = this.b0;
                starrefprogram2.flags |= 2;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (getConnectionsManager().isTestBackend()) {
                    i = 300;
                } else {
                    i = 86400;
                }
                starrefprogram2.end_date = currentTime + i;
                Z1.starref_program = starrefprogram;
                getMessagesStorage().l2(Z1, false);
                op7.f(this.currentAccount).k(op7.E0, Long.valueOf(j), Z1);
            }
            C0(true);
        } else if (tL_error != null) {
            d41.e0(tL_error);
        }
    }

    public final void K0(boolean z) {
        int i;
        int i2;
        ub ubVar = this.W;
        if (!this.Z && this.b0.end_date == 0) {
            i = 2131754311;
        } else {
            i = 2131754325;
        }
        ubVar.i(nd6.M0(i, null), z, true);
        pb pbVar = this.Y;
        hm.r(pbVar);
        pbVar.run();
        n86 n86Var = this.X;
        if (!this.Z && this.b0.end_date == 0) {
            i2 = 2131754308;
        } else {
            i2 = 2131754321;
        }
        n86Var.setText(hm.N2(nd6.M0(i2, null), -1, 0, new pb(this, (byte) 0), null));
        L0();
        wb wbVar = this.f0;
        if (wbVar != null) {
            wbVar.O(z);
        }
    }

    public final void L0() {
        boolean z;
        TL_payments.starRefProgram starrefprogram;
        ub ubVar = this.W;
        TL_payments.starRefProgram starrefprogram2 = this.b0;
        if (starrefprogram2.end_date == 0 && ((starrefprogram = this.a0) == null || starrefprogram.commission_permille != starrefprogram2.commission_permille || starrefprogram.duration_months != starrefprogram2.duration_months)) {
            z = true;
        } else {
            z = false;
        }
        ubVar.setEnabled(z);
    }

    @Override
    public final View createView(Context context) {
        this.H = false;
        this.F = hm.L(238.0f);
        asb.h(brb.i5, null, new tb((byte) 0, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        ku4 ku4Var = new ku4(context, 1, 3);
        this.U = ku4Var;
        au4 au4Var = ku4Var.b;
        au4Var.z = brb.Wk;
        au4Var.A = brb.Xk;
        au4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, dve.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        j0(nd6.M0(2131753104, null), nd6.M0(2131753105, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        asb.h(brb.d6, getResourceProvider(), this.V);
        View view = new View(context);
        asb.h(brb.d7, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(dve.z(-1.0f), dve.z(1.0f / hm.p)));
        ub ubVar = new ub(context, true, this.resourceProvider, (byte) 0);
        ubVar.setRoundRadius(24);
        this.W = ubVar;
        ubVar.i(nd6.M0(2131754325, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, dve.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        n86 n86Var = new n86(context, this.resourceProvider);
        this.X = n86Var;
        asb.X(n86Var, brb.z6, getResourceProvider());
        asb.G(this.X, brb.Xc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, dve.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        K0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, dve.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, hm.L(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.c.setItemAnimator(hd3Var);
        return this.fragmentView;
    }

    @Override
    public final int getNavigationBarColor() {
        return getThemedColor(brb.d6);
    }

    @Override
    public final aa9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = wbVar;
        return wbVar;
    }

    @Override
    public final zxa m0() {
        vb vbVar = new vb(getParentActivity(), (byte) 0);
        vbVar.c();
        return vbVar;
    }

    @Override
    public final View o0(Context context) {
        throw null;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.e0 = true;
        this.Z = true;
        this.b0 = E0();
        this.a0 = null;
        ye7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Z1 = messagesController.Z1(j);
        if (Z1 != null) {
            this.Z = false;
            TL_payments.starRefProgram starrefprogram = Z1.starref_program;
            this.b0 = starrefprogram;
            if (starrefprogram == null) {
                this.Z = true;
                this.b0 = E0();
                this.a0 = null;
            } else {
                TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                this.a0 = starrefprogram2;
                TL_payments.starRefProgram starrefprogram3 = this.b0;
                starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                starrefprogram2.duration_months = starrefprogram3.duration_months;
            }
        } else {
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j));
            if (Y1 != null) {
                getMessagesController().g3(Y1, getClassGuid(), true, new ob(this, (byte) 0));
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.e0 = false;
        hm.r(this.Y);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, hm.L(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ku4 ku4Var = this.U;
        if (ku4Var != null) {
            ku4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ku4 ku4Var = this.U;
        if (ku4Var != null) {
            ku4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
