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
public final class cc extends e35 implements hq7 {
    public final long S;
    public FrameLayout T;
    public ku4 U;
    public LinearLayout V;
    public ub W;
    public v86 X;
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
        this.M = hl.M(60.0f);
    }

    public static String I0(int i) {
        float f = i / 10.0f;
        if (((int) f) == f) {
            Locale locale = Locale.US;
            return dp1.n(i / 10, "%");
        }
        return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
    }

    public final void B0(boolean z) {
        e eVar;
        if (getParentLayout() != null && getParentLayout().getFragmentStack() != null) {
            zm5 parentLayout = getParentLayout();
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
                e31.b0(eVar).I(2131624080, xd6.M0(2131754324, null), hl.T2(xd6.M0(2131754325, null))).j();
            } else {
                e31.b0(eVar).I(2131623990, xd6.M0(2131754310, null), xd6.M0(2131754311, null)).j();
            }
        }
    }

    public final void C0(ArrayList arrayList, jdc jdcVar) {
        int i;
        if (getParentActivity() == null) {
            return;
        }
        acc accVar = new acc(-2);
        accVar.c = (tb) super.n0(getParentActivity());
        arrayList.add(accVar);
        arrayList.add(ac.i(2131231817, xd6.M0(2131753136, null), xd6.M0(2131753137, null)));
        arrayList.add(ac.i(2131232096, xd6.M0(2131753134, null), xd6.M0(2131753135, null)));
        arrayList.add(ac.i(2131231813, xd6.M0(2131753132, null), xd6.M0(2131753133, null)));
        arrayList.add(acc.B(1, null));
        arrayList.add(acc.u(xd6.M0(2131754329, null)));
        int f = getMessagesController().l4.M2.f();
        int i2 = this.b0.commission_permille;
        int f2 = getMessagesController().l4.N2.f();
        sb sbVar = new sb((byte) 0);
        ob obVar = new ob(this, (byte) 1);
        acc accVar2 = new acc(15);
        accVar2.A = i2;
        accVar2.D = obVar;
        vqa vqaVar = new vqa();
        vqaVar.a = f;
        vqaVar.b = f2;
        vqaVar.e = new bna(sbVar, (byte) 2);
        accVar2.H = vqaVar;
        accVar2.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram == null) {
            i = -1;
        } else {
            i = starrefprogram.commission_permille;
        }
        accVar2.C = i;
        arrayList.add(accVar2);
        arrayList.add(acc.C(xd6.M0(2131754328, null)));
        dp1.o(2131754327, null, arrayList);
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                if (intValue == 0) {
                    this.c0[i3] = xd6.M0(2131748944, null);
                } else if (intValue >= 12 && intValue % 12 == 0) {
                    this.c0[i3] = xd6.G(intValue / 12, "YearsShort", new Object[0]);
                } else {
                    this.c0[i3] = xd6.G(intValue, "MonthsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        ob obVar2 = new ob(this, (byte) 2);
        acc accVar3 = new acc(14);
        accVar3.q = strArr2;
        accVar3.A = indexOf;
        accVar3.D = obVar2;
        accVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram2 = this.a0;
        if (starrefprogram2 != null) {
            if (starrefprogram2.duration_months <= 0) {
                accVar3.C = list.size() - 1;
            } else {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        accVar3.C = size;
                        break;
                    }
                    size--;
                }
            }
        }
        arrayList.add(accVar3);
        arrayList.add(acc.C(xd6.M0(2131754326, null)));
        arrayList.add(yb.i(2, getThemedColor(xrb.lk), xd6.M0(2131754322, null), xd6.M0(2131754323, null)));
        arrayList.add(acc.B(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            acc e = acc.e(4, xd6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(acc.B(5, null));
        }
        arrayList.add(acc.B(6, null));
        arrayList.add(acc.B(7, null));
    }

    public final TL_payments.starRefProgram D0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().l4.N2.f(), getMessagesController().l4.M2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final void E0(id idVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        idVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            ef7 messagesController = getMessagesController();
            long j = this.S;
            TLRPC.UserFull Y1 = messagesController.Y1(j);
            if (Y1 != null) {
                Y1.starref_program = starrefprogram;
                getMessagesStorage().l2(Y1, false);
                lq7.f(this.currentAccount).k(lq7.E0, Long.valueOf(j), Y1);
            }
            B0(false);
        } else if (tL_error != null) {
            e31.e0(tL_error);
        }
    }

    public final void F0(Context context) {
        String G;
        int i;
        int i2;
        if (!this.W.e0) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        fnb fnbVar = new fnb(context, this.resourceProvider);
        pb pbVar = new pb(this, (byte) 2);
        fnbVar.g(xd6.M0(2131754329, null), I0(this.b0.commission_permille), null, null);
        String M0 = xd6.M0(2131754327, null);
        int i3 = this.b0.duration_months;
        if (i3 <= 0) {
            G = xd6.M0(2131748944, null);
        } else if (i3 >= 12 && i3 % 12 == 0) {
            G = xd6.G(i3 / 12, "Years", new Object[0]);
        } else {
            G = xd6.G(i3, "Months", new Object[0]);
        }
        fnbVar.g(M0, G, null, null);
        frameLayout.addView(fnbVar, rwe.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 0.0f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M02 = xd6.M0(2131754332, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M02;
        if (this.Z) {
            i = 2131754315;
        } else {
            i = 2131754301;
        }
        idVar.U = xd6.M0(i, null);
        alertDialog$Builder.n(frameLayout);
        if (this.Z) {
            i2 = 2131754316;
        } else {
            i2 = 2131754302;
        }
        alertDialog$Builder.j(xd6.M0(i2, null), new m0(pbVar, (byte) 7));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public final void G0(int i) {
        wb wbVar = this.f0;
        if (wbVar != null) {
            int i2 = wbVar.G(i).d;
            if (i2 == 4) {
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(hl.M(24.0f), 0, hl.M(24.0f), 0);
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                int i3 = xrb.G6;
                vsb.X(textView, i3, this.resourceProvider);
                textView.setText(hl.T2(xd6.M0(2131754307, null)));
                linearLayout.addView(textView, rwe.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                xb xbVar = new xb(getParentActivity(), (byte) 0);
                xbVar.setPadding(hl.M(15.0f), 0, 0, 0);
                xbVar.setTextSize(1, 16.0f);
                vsb.X(xbVar, i3, this.resourceProvider);
                xbVar.setText(hl.T2(xd6.M0(2131754306, null)));
                linearLayout.addView(xbVar, rwe.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                xb xbVar2 = new xb(getParentActivity(), (byte) 0);
                xbVar2.setPadding(hl.M(15.0f), 0, 0, 0);
                xbVar2.setTextSize(1, 16.0f);
                vsb.X(xbVar2, i3, this.resourceProvider);
                xbVar2.setText(hl.T2(xd6.M0(2131754305, null)));
                linearLayout.addView(xbVar2, rwe.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                xb xbVar3 = new xb(getParentActivity(), (byte) 0);
                xbVar3.setPadding(hl.M(15.0f), 0, 0, 0);
                xbVar3.setTextSize(1, 16.0f);
                vsb.X(xbVar3, i3, this.resourceProvider);
                xbVar3.setText(hl.T2(xd6.M0(2131754304, null)));
                linearLayout.addView(xbVar3, rwe.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                alertDialog$Builder.a.S = xd6.M0(2131754332, null);
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(xd6.M0(2131754308, null), new m0(this, (byte) 6));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i2 == 2) {
                presentFragment(new yib(this.S));
            }
        }
    }

    public final void H0(id idVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        idVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            ef7 messagesController = getMessagesController();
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
                lq7.f(this.currentAccount).k(lq7.E0, Long.valueOf(j), Y1);
            }
            B0(true);
        } else if (tL_error != null) {
            e31.e0(tL_error);
        }
    }

    public final void J0(boolean z) {
        int i;
        int i2;
        ub ubVar = this.W;
        if (!this.Z && this.b0.end_date == 0) {
            i = 2131754303;
        } else {
            i = 2131754317;
        }
        ubVar.i(xd6.M0(i, null), z, true);
        pb pbVar = this.Y;
        hl.r(pbVar);
        pbVar.run();
        v86 v86Var = this.X;
        if (!this.Z && this.b0.end_date == 0) {
            i2 = 2131754300;
        } else {
            i2 = 2131754313;
        }
        v86Var.setText(hl.O2(xd6.M0(i2, null), -1, 0, new pb(this, (byte) 0), null));
        K0();
        wb wbVar = this.f0;
        if (wbVar != null) {
            wbVar.O(z);
        }
    }

    public final void K0() {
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
        this.F = hl.M(238.0f);
        vsb.h(xrb.i5, null, new tb((byte) 0, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        ku4 ku4Var = new ku4(context, 1, 3);
        this.U = ku4Var;
        au4 au4Var = ku4Var.b;
        au4Var.z = xrb.Wk;
        au4Var.A = xrb.Xk;
        au4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, rwe.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        i0(xd6.M0(2131753128, null), xd6.M0(2131753129, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        vsb.h(xrb.d6, getResourceProvider(), this.V);
        View view = new View(context);
        vsb.h(xrb.d7, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(rwe.z(-1.0f), rwe.z(1.0f / hl.p)));
        ub ubVar = new ub(context, true, this.resourceProvider, (byte) 0);
        ubVar.setRoundRadius(24);
        this.W = ubVar;
        ubVar.i(xd6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, rwe.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        v86 v86Var = new v86(context, this.resourceProvider);
        this.X = v86Var;
        vsb.X(v86Var, xrb.z6, getResourceProvider());
        vsb.G(this.X, xrb.Xc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, rwe.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        J0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, rwe.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, hl.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.c.setItemAnimator(lc3Var);
        return this.fragmentView;
    }

    @Override
    public final int getNavigationBarColor() {
        return getThemedColor(xrb.d6);
    }

    @Override
    public final xa9 j0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = wbVar;
        return wbVar;
    }

    @Override
    public final zya l0() {
        vb vbVar = new vb(getParentActivity(), (byte) 0);
        vbVar.c();
        return vbVar;
    }

    @Override
    public final View n0(Context context) {
        throw null;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.e0 = true;
        this.Z = true;
        this.b0 = D0();
        this.a0 = null;
        ef7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            this.Z = false;
            TL_payments.starRefProgram starrefprogram = Y1.starref_program;
            this.b0 = starrefprogram;
            if (starrefprogram == null) {
                this.Z = true;
                this.b0 = D0();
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
                getMessagesController().f3(X1, getClassGuid(), true, new ob(this, (byte) 0));
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.e0 = false;
        hl.r(this.Y);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, hl.M(84.0f) + i4);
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
