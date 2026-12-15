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
public final class fc extends f75 implements kv7 {
    public final long S;
    public FrameLayout T;
    public ex4 U;
    public LinearLayout V;
    public xb W;
    public dd6 X;
    public boolean Z;
    public TL_payments.starRefProgram a0;
    public TL_payments.starRefProgram b0;
    public boolean e0;
    public zb f0;
    public final sb Y = new sb(this, (byte) 1);
    public String[] c0 = null;
    public final List d0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public fc(long j) {
        this.S = j;
        this.N = true;
        this.M = bm.M(60.0f);
    }

    public static String K0(int i) {
        float f = i / 10.0f;
        if (((int) f) == f) {
            Locale locale = Locale.US;
            return ds1.q(i / 10, "%");
        }
        return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
    }

    public final void D0(boolean z) {
        e eVar;
        if (getParentLayout() != null && getParentLayout().getFragmentStack() != null) {
            dr5 parentLayout = getParentLayout();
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
                    ((ActionBarLayout) parentLayout).b0((e) fragmentStack.get(size2), false);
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
                m41.b0(eVar).I(2131624081, fi6.M0(2131754324, null), bm.V2(fi6.M0(2131754325, null))).j();
            } else {
                m41.b0(eVar).I(2131623990, fi6.M0(2131754310, null), fi6.M0(2131754311, null)).j();
            }
        }
    }

    public final void E0(ArrayList arrayList, kjc kjcVar) {
        int i;
        if (getParentActivity() == null) {
            return;
        }
        zhc zhcVar = new zhc(-2);
        zhcVar.c = (wb) super.p0(getParentActivity());
        arrayList.add(zhcVar);
        arrayList.add(dc.i(2131231818, fi6.M0(2131753138, null), fi6.M0(2131753139, null)));
        arrayList.add(dc.i(2131232098, fi6.M0(2131753136, null), fi6.M0(2131753137, null)));
        arrayList.add(dc.i(2131231814, fi6.M0(2131753134, null), fi6.M0(2131753135, null)));
        arrayList.add(zhc.D(1, null));
        arrayList.add(zhc.v(fi6.M0(2131754329, null)));
        int f = getMessagesController().n4.M2.f();
        int i2 = this.b0.commission_permille;
        int f2 = getMessagesController().n4.N2.f();
        vb vbVar = new vb((byte) 0);
        rb rbVar = new rb(this, (byte) 1);
        zhc zhcVar2 = new zhc(15);
        zhcVar2.A = i2;
        zhcVar2.D = rbVar;
        nwa nwaVar = new nwa();
        nwaVar.a = f;
        nwaVar.b = f2;
        nwaVar.e = new jpa(vbVar, (byte) 3);
        zhcVar2.H = nwaVar;
        zhcVar2.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram == null) {
            i = -1;
        } else {
            i = starrefprogram.commission_permille;
        }
        zhcVar2.C = i;
        arrayList.add(zhcVar2);
        arrayList.add(zhc.E(fi6.M0(2131754328, null)));
        arrayList.add(zhc.v(fi6.M0(2131754327, null)));
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                if (intValue == 0) {
                    this.c0[i3] = fi6.M0(2131748919, null);
                } else if (intValue >= 12 && intValue % 12 == 0) {
                    this.c0[i3] = fi6.G(intValue / 12, "YearsShort", new Object[0]);
                } else {
                    this.c0[i3] = fi6.G(intValue, "MonthsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        rb rbVar2 = new rb(this, (byte) 2);
        zhc zhcVar3 = new zhc(14);
        zhcVar3.q = strArr2;
        zhcVar3.A = indexOf;
        zhcVar3.D = rbVar2;
        zhcVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram2 = this.a0;
        if (starrefprogram2 != null) {
            if (starrefprogram2.duration_months <= 0) {
                zhcVar3.C = list.size() - 1;
            } else {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        zhcVar3.C = size;
                        break;
                    }
                    size--;
                }
            }
        }
        arrayList.add(zhcVar3);
        arrayList.add(zhc.E(fi6.M0(2131754326, null)));
        arrayList.add(bc.i(2, getThemedColor(vxb.dk), fi6.M0(2131754322, null), fi6.M0(2131754323, null)));
        arrayList.add(zhc.D(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            zhc e = zhc.e(4, fi6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(zhc.D(5, null));
        }
        arrayList.add(zhc.D(6, null));
        arrayList.add(zhc.D(7, null));
    }

    public final TL_payments.starRefProgram F0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().n4.N2.f(), getMessagesController().n4.M2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final void G0(de deVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            ij7 messagesController = getMessagesController();
            long j = this.S;
            TLRPC.UserFull Y1 = messagesController.Y1(j);
            if (Y1 != null) {
                Y1.starref_program = starrefprogram;
                getMessagesStorage().o2(Y1, false);
                ov7.f(this.currentAccount).k(ov7.G0, Long.valueOf(j), Y1);
            }
            D0(false);
        } else if (tL_error != null) {
            m41.e0(tL_error);
        }
    }

    public final void H0(Context context) {
        String G;
        int i;
        int i2;
        if (!this.W.e0) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        ctb ctbVar = new ctb(context, this.resourceProvider);
        sb sbVar = new sb(this, (byte) 2);
        ctbVar.g(fi6.M0(2131754329, null), K0(this.b0.commission_permille), null, null);
        String M0 = fi6.M0(2131754327, null);
        int i3 = this.b0.duration_months;
        if (i3 <= 0) {
            G = fi6.M0(2131748919, null);
        } else if (i3 >= 12 && i3 % 12 == 0) {
            G = fi6.G(i3 / 12, "Years", new Object[0]);
        } else {
            G = fi6.G(i3, "Months", new Object[0]);
        }
        ctbVar.g(M0, G, null, null);
        frameLayout.addView(ctbVar, x2f.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 0.0f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M02 = fi6.M0(2131754332, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        if (this.Z) {
            i = 2131754315;
        } else {
            i = 2131754301;
        }
        deVar.U = fi6.M0(i, null);
        alertDialog$Builder.n(frameLayout);
        if (this.Z) {
            i2 = 2131754316;
        } else {
            i2 = 2131754302;
        }
        alertDialog$Builder.j(fi6.M0(i2, null), new m0(sbVar, (byte) 7));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    public final void I0(int i) {
        zb zbVar = this.f0;
        if (zbVar != null) {
            int i2 = zbVar.G(i).d;
            if (i2 == 4) {
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                int i3 = vxb.A6;
                xyb.X(textView, i3, this.resourceProvider);
                textView.setText(bm.V2(fi6.M0(2131754307, null)));
                linearLayout.addView(textView, x2f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                ac acVar = new ac(getParentActivity(), (byte) 0);
                acVar.setPadding(bm.M(15.0f), 0, 0, 0);
                acVar.setTextSize(1, 16.0f);
                xyb.X(acVar, i3, this.resourceProvider);
                acVar.setText(bm.V2(fi6.M0(2131754306, null)));
                linearLayout.addView(acVar, x2f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                ac acVar2 = new ac(getParentActivity(), (byte) 0);
                acVar2.setPadding(bm.M(15.0f), 0, 0, 0);
                acVar2.setTextSize(1, 16.0f);
                xyb.X(acVar2, i3, this.resourceProvider);
                acVar2.setText(bm.V2(fi6.M0(2131754305, null)));
                linearLayout.addView(acVar2, x2f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                ac acVar3 = new ac(getParentActivity(), (byte) 0);
                acVar3.setPadding(bm.M(15.0f), 0, 0, 0);
                acVar3.setTextSize(1, 16.0f);
                xyb.X(acVar3, i3, this.resourceProvider);
                acVar3.setText(bm.V2(fi6.M0(2131754304, null)));
                linearLayout.addView(acVar3, x2f.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                alertDialog$Builder.a.S = fi6.M0(2131754332, null);
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(fi6.M0(2131754308, null), new m0(this, (byte) 6));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i2 == 2) {
                presentFragment(new vob(this.S));
            }
        }
    }

    public final void J0(de deVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        deVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            ij7 messagesController = getMessagesController();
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
                getMessagesStorage().o2(Y1, false);
                ov7.f(this.currentAccount).k(ov7.G0, Long.valueOf(j), Y1);
            }
            D0(true);
        } else if (tL_error != null) {
            m41.e0(tL_error);
        }
    }

    public final void L0(boolean z) {
        int i;
        int i2;
        xb xbVar = this.W;
        if (!this.Z && this.b0.end_date == 0) {
            i = 2131754303;
        } else {
            i = 2131754317;
        }
        xbVar.i(fi6.M0(i, null), z, true);
        sb sbVar = this.Y;
        bm.r(sbVar);
        sbVar.run();
        dd6 dd6Var = this.X;
        if (!this.Z && this.b0.end_date == 0) {
            i2 = 2131754300;
        } else {
            i2 = 2131754313;
        }
        dd6Var.setText(bm.Q2(fi6.M0(i2, null), -1, 0, new sb(this, (byte) 0), null));
        M0();
        zb zbVar = this.f0;
        if (zbVar != null) {
            zbVar.O(z);
        }
    }

    public final void M0() {
        boolean z;
        TL_payments.starRefProgram starrefprogram;
        xb xbVar = this.W;
        TL_payments.starRefProgram starrefprogram2 = this.b0;
        if (starrefprogram2.end_date == 0 && ((starrefprogram = this.a0) == null || starrefprogram.commission_permille != starrefprogram2.commission_permille || starrefprogram.duration_months != starrefprogram2.duration_months)) {
            z = true;
        } else {
            z = false;
        }
        xbVar.setEnabled(z);
    }

    @Override
    public final View createView(Context context) {
        this.H = false;
        this.F = bm.M(238.0f);
        xyb.h(vxb.c5, null, new wb((byte) 0, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        ex4 ex4Var = new ex4(context, 1, 3);
        this.U = ex4Var;
        uw4 uw4Var = ex4Var.b;
        uw4Var.z = vxb.Ok;
        uw4Var.A = vxb.Pk;
        uw4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, x2f.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        k0(fi6.M0(2131753130, null), fi6.M0(2131753131, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        xyb.h(vxb.X5, getResourceProvider(), this.V);
        View view = new View(context);
        xyb.h(vxb.X6, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(x2f.z(-1.0f), x2f.z(1.0f / bm.p)));
        xb xbVar = new xb(context, true, this.resourceProvider, (byte) 0);
        xbVar.setRoundRadius(24);
        this.W = xbVar;
        xbVar.i(fi6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, x2f.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        dd6 dd6Var = new dd6(context, this.resourceProvider);
        this.X = dd6Var;
        xyb.X(dd6Var, vxb.t6, getResourceProvider());
        xyb.G(this.X, vxb.Rc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, x2f.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        L0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, x2f.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, bm.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.c.setItemAnimator(ve3Var);
        return this.fragmentView;
    }

    @Override
    public final int getNavigationBarColor() {
        return getThemedColor(vxb.X5);
    }

    @Override
    public final fg9 l0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = zbVar;
        return zbVar;
    }

    @Override
    public final w4b n0() {
        yb ybVar = new yb(getParentActivity(), (byte) 0);
        ybVar.c();
        return ybVar;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.e0 = true;
        this.Z = true;
        this.b0 = F0();
        this.a0 = null;
        ij7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            this.Z = false;
            TL_payments.starRefProgram starrefprogram = Y1.starref_program;
            this.b0 = starrefprogram;
            if (starrefprogram == null) {
                this.Z = true;
                this.b0 = F0();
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
                getMessagesController().f3(X1, getClassGuid(), true, new rb(this, (byte) 0));
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.e0 = false;
        bm.r(this.Y);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, bm.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ex4 ex4Var = this.U;
        if (ex4Var != null) {
            ex4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ex4 ex4Var = this.U;
        if (ex4Var != null) {
            ex4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override
    public final View p0(Context context) {
        throw null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
