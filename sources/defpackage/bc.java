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
public final class bc extends b45 implements kr7 {
    public final long S;
    public FrameLayout T;
    public gv4 U;
    public LinearLayout V;
    public tb W;
    public t96 X;
    public boolean Z;
    public TL_payments.starRefProgram a0;
    public TL_payments.starRefProgram b0;
    public boolean e0;
    public vb f0;
    public final ob Y = new ob(this, (byte) 1);
    public String[] c0 = null;
    public final List d0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public bc(long j) {
        this.S = j;
        this.N = true;
        this.M = gl.M(60.0f);
    }

    public static String J0(int i) {
        float f = i / 10.0f;
        if (((int) f) == f) {
            Locale locale = Locale.US;
            return pp1.n(i / 10, "%");
        }
        return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
    }

    public final void C0(boolean z) {
        e eVar;
        if (getParentLayout() != null && getParentLayout().getFragmentStack() != null) {
            wn5 parentLayout = getParentLayout();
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
                p31.b0(eVar).I(2131624080, ue6.M0(2131754324, null), gl.T2(ue6.M0(2131754325, null))).j();
            } else {
                p31.b0(eVar).I(2131623990, ue6.M0(2131754310, null), ue6.M0(2131754311, null)).j();
            }
        }
    }

    public final void D0(ArrayList arrayList, qec qecVar) {
        int i;
        if (getParentActivity() == null) {
            return;
        }
        hdc hdcVar = new hdc(-2);
        hdcVar.c = (sb) super.o0(getParentActivity());
        arrayList.add(hdcVar);
        arrayList.add(zb.i(2131231817, ue6.M0(2131753136, null), ue6.M0(2131753137, null)));
        arrayList.add(zb.i(2131232096, ue6.M0(2131753134, null), ue6.M0(2131753135, null)));
        arrayList.add(zb.i(2131231813, ue6.M0(2131753132, null), ue6.M0(2131753133, null)));
        arrayList.add(hdc.C(1, null));
        arrayList.add(hdc.v(ue6.M0(2131754329, null)));
        int f = getMessagesController().l4.M2.f();
        int i2 = this.b0.commission_permille;
        int f2 = getMessagesController().l4.N2.f();
        rb rbVar = new rb((byte) 0);
        nb nbVar = new nb(this, (byte) 1);
        hdc hdcVar2 = new hdc(15);
        hdcVar2.A = i2;
        hdcVar2.D = nbVar;
        asa asaVar = new asa();
        asaVar.a = f;
        asaVar.b = f2;
        asaVar.e = new ioa(rbVar, (byte) 2);
        hdcVar2.H = asaVar;
        hdcVar2.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram == null) {
            i = -1;
        } else {
            i = starrefprogram.commission_permille;
        }
        hdcVar2.C = i;
        arrayList.add(hdcVar2);
        arrayList.add(hdc.D(ue6.M0(2131754328, null)));
        pp1.o(2131754327, null, arrayList);
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                if (intValue == 0) {
                    this.c0[i3] = ue6.M0(2131748944, null);
                } else if (intValue >= 12 && intValue % 12 == 0) {
                    this.c0[i3] = ue6.G(intValue / 12, "YearsShort", new Object[0]);
                } else {
                    this.c0[i3] = ue6.G(intValue, "MonthsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        nb nbVar2 = new nb(this, (byte) 2);
        hdc hdcVar3 = new hdc(14);
        hdcVar3.q = strArr2;
        hdcVar3.A = indexOf;
        hdcVar3.D = nbVar2;
        hdcVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram2 = this.a0;
        if (starrefprogram2 != null) {
            if (starrefprogram2.duration_months <= 0) {
                hdcVar3.C = list.size() - 1;
            } else {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        hdcVar3.C = size;
                        break;
                    }
                    size--;
                }
            }
        }
        arrayList.add(hdcVar3);
        arrayList.add(hdc.D(ue6.M0(2131754326, null)));
        arrayList.add(xb.i(2, getThemedColor(etb.lk), ue6.M0(2131754322, null), ue6.M0(2131754323, null)));
        arrayList.add(hdc.C(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            hdc e = hdc.e(4, ue6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(hdc.C(5, null));
        }
        arrayList.add(hdc.C(6, null));
        arrayList.add(hdc.C(7, null));
    }

    public final TL_payments.starRefProgram E0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().l4.N2.f(), getMessagesController().l4.M2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final void F0(hd hdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        hdVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            fg7 messagesController = getMessagesController();
            long j = this.S;
            TLRPC.UserFull Y1 = messagesController.Y1(j);
            if (Y1 != null) {
                Y1.starref_program = starrefprogram;
                getMessagesStorage().l2(Y1, false);
                or7.f(this.currentAccount).k(or7.E0, Long.valueOf(j), Y1);
            }
            C0(false);
        } else if (tL_error != null) {
            p31.e0(tL_error);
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
        lob lobVar = new lob(context, this.resourceProvider);
        ob obVar = new ob(this, (byte) 2);
        lobVar.g(ue6.M0(2131754329, null), J0(this.b0.commission_permille), null, null);
        String M0 = ue6.M0(2131754327, null);
        int i3 = this.b0.duration_months;
        if (i3 <= 0) {
            G = ue6.M0(2131748944, null);
        } else if (i3 >= 12 && i3 % 12 == 0) {
            G = ue6.G(i3 / 12, "Years", new Object[0]);
        } else {
            G = ue6.G(i3, "Months", new Object[0]);
        }
        lobVar.g(M0, G, null, null);
        frameLayout.addView(lobVar, vxe.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 0.0f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M02 = ue6.M0(2131754332, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M02;
        if (this.Z) {
            i = 2131754315;
        } else {
            i = 2131754301;
        }
        hdVar.U = ue6.M0(i, null);
        alertDialog$Builder.n(frameLayout);
        if (this.Z) {
            i2 = 2131754316;
        } else {
            i2 = 2131754302;
        }
        alertDialog$Builder.j(ue6.M0(i2, null), new m0(obVar, (byte) 7));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public final void H0(int i) {
        vb vbVar = this.f0;
        if (vbVar != null) {
            int i2 = vbVar.G(i).d;
            if (i2 == 4) {
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                int i3 = etb.G6;
                cub.X(textView, i3, this.resourceProvider);
                textView.setText(gl.T2(ue6.M0(2131754307, null)));
                linearLayout.addView(textView, vxe.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                wb wbVar = new wb(getParentActivity(), (byte) 0);
                wbVar.setPadding(gl.M(15.0f), 0, 0, 0);
                wbVar.setTextSize(1, 16.0f);
                cub.X(wbVar, i3, this.resourceProvider);
                wbVar.setText(gl.T2(ue6.M0(2131754306, null)));
                linearLayout.addView(wbVar, vxe.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                wb wbVar2 = new wb(getParentActivity(), (byte) 0);
                wbVar2.setPadding(gl.M(15.0f), 0, 0, 0);
                wbVar2.setTextSize(1, 16.0f);
                cub.X(wbVar2, i3, this.resourceProvider);
                wbVar2.setText(gl.T2(ue6.M0(2131754305, null)));
                linearLayout.addView(wbVar2, vxe.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                wb wbVar3 = new wb(getParentActivity(), (byte) 0);
                wbVar3.setPadding(gl.M(15.0f), 0, 0, 0);
                wbVar3.setTextSize(1, 16.0f);
                cub.X(wbVar3, i3, this.resourceProvider);
                wbVar3.setText(gl.T2(ue6.M0(2131754304, null)));
                linearLayout.addView(wbVar3, vxe.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131754332, null);
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(ue6.M0(2131754308, null), new m0(this, (byte) 6));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i2 == 2) {
                presentFragment(new ekb(this.S));
            }
        }
    }

    public final void I0(hd hdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        hdVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            fg7 messagesController = getMessagesController();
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
                or7.f(this.currentAccount).k(or7.E0, Long.valueOf(j), Y1);
            }
            C0(true);
        } else if (tL_error != null) {
            p31.e0(tL_error);
        }
    }

    public final void K0(boolean z) {
        int i;
        int i2;
        tb tbVar = this.W;
        if (!this.Z && this.b0.end_date == 0) {
            i = 2131754303;
        } else {
            i = 2131754317;
        }
        tbVar.i(ue6.M0(i, null), z, true);
        ob obVar = this.Y;
        gl.r(obVar);
        obVar.run();
        t96 t96Var = this.X;
        if (!this.Z && this.b0.end_date == 0) {
            i2 = 2131754300;
        } else {
            i2 = 2131754313;
        }
        t96Var.setText(gl.O2(ue6.M0(i2, null), -1, 0, new ob(this, (byte) 0), null));
        L0();
        vb vbVar = this.f0;
        if (vbVar != null) {
            vbVar.O(z);
        }
    }

    public final void L0() {
        boolean z;
        TL_payments.starRefProgram starrefprogram;
        tb tbVar = this.W;
        TL_payments.starRefProgram starrefprogram2 = this.b0;
        if (starrefprogram2.end_date == 0 && ((starrefprogram = this.a0) == null || starrefprogram.commission_permille != starrefprogram2.commission_permille || starrefprogram.duration_months != starrefprogram2.duration_months)) {
            z = true;
        } else {
            z = false;
        }
        tbVar.setEnabled(z);
    }

    @Override
    public final View createView(Context context) {
        this.H = false;
        this.F = gl.M(238.0f);
        cub.h(etb.i5, null, new sb((byte) 0, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        gv4 gv4Var = new gv4(context, 1, 3);
        this.U = gv4Var;
        wu4 wu4Var = gv4Var.b;
        wu4Var.z = etb.Wk;
        wu4Var.A = etb.Xk;
        wu4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, vxe.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        j0(ue6.M0(2131753128, null), ue6.M0(2131753129, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        cub.h(etb.d6, getResourceProvider(), this.V);
        View view = new View(context);
        cub.h(etb.d7, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(vxe.z(-1.0f), vxe.z(1.0f / gl.p)));
        tb tbVar = new tb(context, true, this.resourceProvider, (byte) 0);
        tbVar.setRoundRadius(24);
        this.W = tbVar;
        tbVar.i(ue6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, vxe.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        t96 t96Var = new t96(context, this.resourceProvider);
        this.X = t96Var;
        cub.X(t96Var, etb.z6, getResourceProvider());
        cub.G(this.X, etb.Xc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, vxe.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        K0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, vxe.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, gl.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.c.setItemAnimator(fd3Var);
        return this.fragmentView;
    }

    @Override
    public final int getNavigationBarColor() {
        return getThemedColor(etb.d6);
    }

    @Override
    public final cc9 k0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = vbVar;
        return vbVar;
    }

    @Override
    public final e0b m0() {
        ub ubVar = new ub(getParentActivity(), (byte) 0);
        ubVar.c();
        return ubVar;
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
        fg7 messagesController = getMessagesController();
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
                getMessagesController().f3(X1, getClassGuid(), true, new nb(this, (byte) 0));
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.e0 = false;
        gl.r(this.Y);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, gl.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override
    public final void onPause() {
        super.onPause();
        gv4 gv4Var = this.U;
        if (gv4Var != null) {
            gv4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        gv4 gv4Var = this.U;
        if (gv4Var != null) {
            gv4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
