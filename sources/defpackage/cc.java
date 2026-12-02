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
public final class cc extends w45 implements as7 {
    public final long S;
    public FrameLayout T;
    public aw4 U;
    public LinearLayout V;
    public ub W;
    public na6 X;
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
        this.M = ol.M(60.0f);
    }

    public static String J0(int i) {
        float f = i / 10.0f;
        if (((int) f) == f) {
            Locale locale = Locale.US;
            return cq1.n(i / 10, "%");
        }
        return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
    }

    public final void C0(boolean z) {
        e eVar;
        if (getParentLayout() != null && getParentLayout().getFragmentStack() != null) {
            ro5 parentLayout = getParentLayout();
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
                b41.b0(eVar).I(2131624080, pf6.M0(2131754324, null), ol.T2(pf6.M0(2131754325, null))).j();
            } else {
                b41.b0(eVar).I(2131623990, pf6.M0(2131754310, null), pf6.M0(2131754311, null)).j();
            }
        }
    }

    public final void D0(ArrayList arrayList, lfc lfcVar) {
        int i;
        if (getParentActivity() == null) {
            return;
        }
        cec cecVar = new cec(-2);
        cecVar.c = (tb) super.o0(getParentActivity());
        arrayList.add(cecVar);
        arrayList.add(ac.i(2131231817, pf6.M0(2131753136, null), pf6.M0(2131753137, null)));
        arrayList.add(ac.i(2131232096, pf6.M0(2131753134, null), pf6.M0(2131753135, null)));
        arrayList.add(ac.i(2131231813, pf6.M0(2131753132, null), pf6.M0(2131753133, null)));
        arrayList.add(cec.C(1, null));
        arrayList.add(cec.v(pf6.M0(2131754329, null)));
        int f = getMessagesController().l4.M2.f();
        int i2 = this.b0.commission_permille;
        int f2 = getMessagesController().l4.N2.f();
        sb sbVar = new sb((byte) 0);
        ob obVar = new ob(this, (byte) 1);
        cec cecVar2 = new cec(15);
        cecVar2.A = i2;
        cecVar2.D = obVar;
        tsa tsaVar = new tsa();
        tsaVar.a = f;
        tsaVar.b = f2;
        tsaVar.e = new xoa(sbVar, (byte) 2);
        cecVar2.H = tsaVar;
        cecVar2.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram == null) {
            i = -1;
        } else {
            i = starrefprogram.commission_permille;
        }
        cecVar2.C = i;
        arrayList.add(cecVar2);
        arrayList.add(cec.D(pf6.M0(2131754328, null)));
        cq1.o(2131754327, null, arrayList);
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                if (intValue == 0) {
                    this.c0[i3] = pf6.M0(2131748944, null);
                } else if (intValue >= 12 && intValue % 12 == 0) {
                    this.c0[i3] = pf6.G(intValue / 12, "YearsShort", new Object[0]);
                } else {
                    this.c0[i3] = pf6.G(intValue, "MonthsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        ob obVar2 = new ob(this, (byte) 2);
        cec cecVar3 = new cec(14);
        cecVar3.q = strArr2;
        cecVar3.A = indexOf;
        cecVar3.D = obVar2;
        cecVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram2 = this.a0;
        if (starrefprogram2 != null) {
            if (starrefprogram2.duration_months <= 0) {
                cecVar3.C = list.size() - 1;
            } else {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        cecVar3.C = size;
                        break;
                    }
                    size--;
                }
            }
        }
        arrayList.add(cecVar3);
        arrayList.add(cec.D(pf6.M0(2131754326, null)));
        arrayList.add(yb.i(2, getThemedColor(xtb.lk), pf6.M0(2131754322, null), pf6.M0(2131754323, null)));
        arrayList.add(cec.C(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            cec e = cec.e(4, pf6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(cec.C(5, null));
        }
        arrayList.add(cec.C(6, null));
        arrayList.add(cec.C(7, null));
    }

    public final TL_payments.starRefProgram E0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().l4.N2.f(), getMessagesController().l4.M2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final void F0(pd pdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        pdVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            zg7 messagesController = getMessagesController();
            long j = this.S;
            TLRPC.UserFull Y1 = messagesController.Y1(j);
            if (Y1 != null) {
                Y1.starref_program = starrefprogram;
                getMessagesStorage().l2(Y1, false);
                es7.f(this.currentAccount).k(es7.E0, Long.valueOf(j), Y1);
            }
            C0(false);
        } else if (tL_error != null) {
            b41.e0(tL_error);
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
        epb epbVar = new epb(context, this.resourceProvider);
        pb pbVar = new pb(this, (byte) 2);
        epbVar.g(pf6.M0(2131754329, null), J0(this.b0.commission_permille), null, null);
        String M0 = pf6.M0(2131754327, null);
        int i3 = this.b0.duration_months;
        if (i3 <= 0) {
            G = pf6.M0(2131748944, null);
        } else if (i3 >= 12 && i3 % 12 == 0) {
            G = pf6.G(i3 / 12, "Years", new Object[0]);
        } else {
            G = pf6.G(i3, "Months", new Object[0]);
        }
        epbVar.g(M0, G, null, null);
        frameLayout.addView(epbVar, tye.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 0.0f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M02 = pf6.M0(2131754332, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M02;
        if (this.Z) {
            i = 2131754315;
        } else {
            i = 2131754301;
        }
        pdVar.U = pf6.M0(i, null);
        alertDialog$Builder.n(frameLayout);
        if (this.Z) {
            i2 = 2131754316;
        } else {
            i2 = 2131754302;
        }
        alertDialog$Builder.j(pf6.M0(i2, null), new m0(pbVar, (byte) 7));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public final void H0(int i) {
        wb wbVar = this.f0;
        if (wbVar != null) {
            int i2 = wbVar.G(i).d;
            if (i2 == 4) {
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                int i3 = xtb.G6;
                vub.X(textView, i3, this.resourceProvider);
                textView.setText(ol.T2(pf6.M0(2131754307, null)));
                linearLayout.addView(textView, tye.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                xb xbVar = new xb(getParentActivity(), (byte) 0);
                xbVar.setPadding(ol.M(15.0f), 0, 0, 0);
                xbVar.setTextSize(1, 16.0f);
                vub.X(xbVar, i3, this.resourceProvider);
                xbVar.setText(ol.T2(pf6.M0(2131754306, null)));
                linearLayout.addView(xbVar, tye.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                xb xbVar2 = new xb(getParentActivity(), (byte) 0);
                xbVar2.setPadding(ol.M(15.0f), 0, 0, 0);
                xbVar2.setTextSize(1, 16.0f);
                vub.X(xbVar2, i3, this.resourceProvider);
                xbVar2.setText(ol.T2(pf6.M0(2131754305, null)));
                linearLayout.addView(xbVar2, tye.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                xb xbVar3 = new xb(getParentActivity(), (byte) 0);
                xbVar3.setPadding(ol.M(15.0f), 0, 0, 0);
                xbVar3.setTextSize(1, 16.0f);
                vub.X(xbVar3, i3, this.resourceProvider);
                xbVar3.setText(ol.T2(pf6.M0(2131754304, null)));
                linearLayout.addView(xbVar3, tye.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                alertDialog$Builder.a.S = pf6.M0(2131754332, null);
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(pf6.M0(2131754308, null), new m0(this, (byte) 6));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i2 == 2) {
                presentFragment(new xkb(this.S));
            }
        }
    }

    public final void I0(pd pdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        pdVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            zg7 messagesController = getMessagesController();
            long j = this.S;
            TLRPC.UserFull Y1 = messagesController.Y1(j);
            if (Y1 != null) {
                TL_payments.starRefProgram starrefprogram2 = this.b0;
                starrefprogram2.flags |= 2;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (getConnectionsManager().isTestBackend()) {
                    i = 300;
                } else {
                    i = 86400;
                }
                starrefprogram2.end_date = currentTime + i;
                Y1.starref_program = starrefprogram;
                getMessagesStorage().l2(Y1, false);
                es7.f(this.currentAccount).k(es7.E0, Long.valueOf(j), Y1);
            }
            C0(true);
        } else if (tL_error != null) {
            b41.e0(tL_error);
        }
    }

    public final void K0(boolean z) {
        int i;
        int i2;
        ub ubVar = this.W;
        if (!this.Z && this.b0.end_date == 0) {
            i = 2131754303;
        } else {
            i = 2131754317;
        }
        ubVar.i(pf6.M0(i, null), z, true);
        pb pbVar = this.Y;
        ol.r(pbVar);
        pbVar.run();
        na6 na6Var = this.X;
        if (!this.Z && this.b0.end_date == 0) {
            i2 = 2131754300;
        } else {
            i2 = 2131754313;
        }
        na6Var.setText(ol.O2(pf6.M0(i2, null), -1, 0, new pb(this, (byte) 0), null));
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
        this.F = ol.M(238.0f);
        vub.h(xtb.i5, null, new tb((byte) 0, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        aw4 aw4Var = new aw4(context, 1, 3);
        this.U = aw4Var;
        qv4 qv4Var = aw4Var.b;
        qv4Var.z = xtb.Wk;
        qv4Var.A = xtb.Xk;
        qv4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, tye.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        j0(pf6.M0(2131753128, null), pf6.M0(2131753129, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        vub.h(xtb.d6, getResourceProvider(), this.V);
        View view = new View(context);
        vub.h(xtb.d7, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(tye.z(-1.0f), tye.z(1.0f / ol.p)));
        ub ubVar = new ub(context, true, this.resourceProvider, (byte) 0);
        ubVar.setRoundRadius(24);
        this.W = ubVar;
        ubVar.i(pf6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, tye.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        na6 na6Var = new na6(context, this.resourceProvider);
        this.X = na6Var;
        vub.X(na6Var, xtb.z6, getResourceProvider());
        vub.G(this.X, xtb.Xc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, tye.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        K0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, tye.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, ol.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
        return this.fragmentView;
    }

    @Override
    public final int getNavigationBarColor() {
        return getThemedColor(xtb.d6);
    }

    @Override
    public final sc9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = wbVar;
        return wbVar;
    }

    @Override
    public final x0b m0() {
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
        zg7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            this.Z = false;
            TL_payments.starRefProgram starrefprogram = Y1.starref_program;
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
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                getMessagesController().e3(X1, getClassGuid(), true, new ob(this, (byte) 0));
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.e0 = false;
        ol.r(this.Y);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, ol.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override
    public final void onPause() {
        super.onPause();
        aw4 aw4Var = this.U;
        if (aw4Var != null) {
            aw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        aw4 aw4Var = this.U;
        if (aw4Var != null) {
            aw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
