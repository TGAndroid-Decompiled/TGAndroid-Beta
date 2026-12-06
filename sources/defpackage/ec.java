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
public final class ec extends l55 implements ut7 {
    public final long S;
    public FrameLayout T;
    public ow4 U;
    public LinearLayout V;
    public wb W;
    public db6 X;
    public boolean Z;
    public TL_payments.starRefProgram a0;
    public TL_payments.starRefProgram b0;
    public boolean e0;
    public yb f0;
    public final rb Y = new rb(this, (byte) 1);
    public String[] c0 = null;
    public final List d0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public ec(long j) {
        this.S = j;
        this.N = true;
        this.M = ul.M(60.0f);
    }

    public static String J0(int i) {
        float f = i / 10.0f;
        if (((int) f) == f) {
            Locale locale = Locale.US;
            return iq1.p(i / 10, "%");
        }
        return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
    }

    public final void C0(boolean z) {
        e eVar;
        if (getParentLayout() != null && getParentLayout().getFragmentStack() != null) {
            fp5 parentLayout = getParentLayout();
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
                h41.b0(eVar).I(2131624081, fg6.M0(2131754324, null), ul.U2(fg6.M0(2131754325, null))).j();
            } else {
                h41.b0(eVar).I(2131623990, fg6.M0(2131754310, null), fg6.M0(2131754311, null)).j();
            }
        }
    }

    public final void D0(ArrayList arrayList, hhc hhcVar) {
        int i;
        if (getParentActivity() == null) {
            return;
        }
        yfc yfcVar = new yfc(-2);
        yfcVar.c = (vb) super.o0(getParentActivity());
        arrayList.add(yfcVar);
        arrayList.add(cc.i(2131231817, fg6.M0(2131753137, null), fg6.M0(2131753138, null)));
        arrayList.add(cc.i(2131232096, fg6.M0(2131753135, null), fg6.M0(2131753136, null)));
        arrayList.add(cc.i(2131231813, fg6.M0(2131753133, null), fg6.M0(2131753134, null)));
        arrayList.add(yfc.C(1, null));
        arrayList.add(yfc.v(fg6.M0(2131754329, null)));
        int f = getMessagesController().n4.O2.f();
        int i2 = this.b0.commission_permille;
        int f2 = getMessagesController().n4.P2.f();
        ub ubVar = new ub((byte) 0);
        qb qbVar = new qb(this, (byte) 1);
        yfc yfcVar2 = new yfc(15);
        yfcVar2.A = i2;
        yfcVar2.D = qbVar;
        oua ouaVar = new oua();
        ouaVar.a = f;
        ouaVar.b = f2;
        ouaVar.e = new rqa(ubVar, (byte) 2);
        yfcVar2.H = ouaVar;
        yfcVar2.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram == null) {
            i = -1;
        } else {
            i = starrefprogram.commission_permille;
        }
        yfcVar2.C = i;
        arrayList.add(yfcVar2);
        arrayList.add(yfc.D(fg6.M0(2131754328, null)));
        arrayList.add(yfc.v(fg6.M0(2131754327, null)));
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                if (intValue == 0) {
                    this.c0[i3] = fg6.M0(2131748945, null);
                } else if (intValue >= 12 && intValue % 12 == 0) {
                    this.c0[i3] = fg6.G(intValue / 12, "YearsShort", new Object[0]);
                } else {
                    this.c0[i3] = fg6.G(intValue, "MonthsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        qb qbVar2 = new qb(this, (byte) 2);
        yfc yfcVar3 = new yfc(14);
        yfcVar3.q = strArr2;
        yfcVar3.A = indexOf;
        yfcVar3.D = qbVar2;
        yfcVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram2 = this.a0;
        if (starrefprogram2 != null) {
            if (starrefprogram2.duration_months <= 0) {
                yfcVar3.C = list.size() - 1;
            } else {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        yfcVar3.C = size;
                        break;
                    }
                    size--;
                }
            }
        }
        arrayList.add(yfcVar3);
        arrayList.add(yfc.D(fg6.M0(2131754326, null)));
        arrayList.add(ac.i(2, getThemedColor(svb.jk), fg6.M0(2131754322, null), fg6.M0(2131754323, null)));
        arrayList.add(yfc.C(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            yfc e = yfc.e(4, fg6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(yfc.C(5, null));
        }
        arrayList.add(yfc.C(6, null));
        arrayList.add(yfc.C(7, null));
    }

    public final TL_payments.starRefProgram E0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().n4.P2.f(), getMessagesController().n4.O2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final void F0(wd wdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        wdVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            qh7 messagesController = getMessagesController();
            long j = this.S;
            TLRPC.UserFull Y1 = messagesController.Y1(j);
            if (Y1 != null) {
                Y1.starref_program = starrefprogram;
                getMessagesStorage().m2(Y1, false);
                yt7.f(this.currentAccount).k(yt7.G0, Long.valueOf(j), Y1);
            }
            C0(false);
        } else if (tL_error != null) {
            h41.e0(tL_error);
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
        zqb zqbVar = new zqb(context, this.resourceProvider);
        rb rbVar = new rb(this, (byte) 2);
        zqbVar.g(fg6.M0(2131754329, null), J0(this.b0.commission_permille), null, null);
        String M0 = fg6.M0(2131754327, null);
        int i3 = this.b0.duration_months;
        if (i3 <= 0) {
            G = fg6.M0(2131748945, null);
        } else if (i3 >= 12 && i3 % 12 == 0) {
            G = fg6.G(i3 / 12, "Years", new Object[0]);
        } else {
            G = fg6.G(i3, "Months", new Object[0]);
        }
        zqbVar.g(M0, G, null, null);
        frameLayout.addView(zqbVar, n0f.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 0.0f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M02 = fg6.M0(2131754332, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M02;
        if (this.Z) {
            i = 2131754315;
        } else {
            i = 2131754301;
        }
        wdVar.U = fg6.M0(i, null);
        alertDialog$Builder.n(frameLayout);
        if (this.Z) {
            i2 = 2131754316;
        } else {
            i2 = 2131754302;
        }
        alertDialog$Builder.j(fg6.M0(i2, null), new m0(rbVar, (byte) 7));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.o();
    }

    public final void H0(int i) {
        yb ybVar = this.f0;
        if (ybVar != null) {
            int i2 = ybVar.G(i).d;
            if (i2 == 4) {
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(ul.M(24.0f), 0, ul.M(24.0f), 0);
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                int i3 = svb.G6;
                qwb.X(textView, i3, this.resourceProvider);
                textView.setText(ul.U2(fg6.M0(2131754307, null)));
                linearLayout.addView(textView, n0f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                zb zbVar = new zb(getParentActivity(), (byte) 0);
                zbVar.setPadding(ul.M(15.0f), 0, 0, 0);
                zbVar.setTextSize(1, 16.0f);
                qwb.X(zbVar, i3, this.resourceProvider);
                zbVar.setText(ul.U2(fg6.M0(2131754306, null)));
                linearLayout.addView(zbVar, n0f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                zb zbVar2 = new zb(getParentActivity(), (byte) 0);
                zbVar2.setPadding(ul.M(15.0f), 0, 0, 0);
                zbVar2.setTextSize(1, 16.0f);
                qwb.X(zbVar2, i3, this.resourceProvider);
                zbVar2.setText(ul.U2(fg6.M0(2131754305, null)));
                linearLayout.addView(zbVar2, n0f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                zb zbVar3 = new zb(getParentActivity(), (byte) 0);
                zbVar3.setPadding(ul.M(15.0f), 0, 0, 0);
                zbVar3.setTextSize(1, 16.0f);
                qwb.X(zbVar3, i3, this.resourceProvider);
                zbVar3.setText(ul.U2(fg6.M0(2131754304, null)));
                linearLayout.addView(zbVar3, n0f.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                alertDialog$Builder.a.S = fg6.M0(2131754332, null);
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(fg6.M0(2131754308, null), new m0(this, (byte) 6));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i2 == 2) {
                presentFragment(new smb(this.S));
            }
        }
    }

    public final void I0(wd wdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        wdVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            qh7 messagesController = getMessagesController();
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
                getMessagesStorage().m2(Y1, false);
                yt7.f(this.currentAccount).k(yt7.G0, Long.valueOf(j), Y1);
            }
            C0(true);
        } else if (tL_error != null) {
            h41.e0(tL_error);
        }
    }

    public final void K0(boolean z) {
        int i;
        int i2;
        wb wbVar = this.W;
        if (!this.Z && this.b0.end_date == 0) {
            i = 2131754303;
        } else {
            i = 2131754317;
        }
        wbVar.i(fg6.M0(i, null), z, true);
        rb rbVar = this.Y;
        ul.r(rbVar);
        rbVar.run();
        db6 db6Var = this.X;
        if (!this.Z && this.b0.end_date == 0) {
            i2 = 2131754300;
        } else {
            i2 = 2131754313;
        }
        db6Var.setText(ul.P2(fg6.M0(i2, null), -1, 0, new rb(this, (byte) 0), null));
        L0();
        yb ybVar = this.f0;
        if (ybVar != null) {
            ybVar.O(z);
        }
    }

    public final void L0() {
        boolean z;
        TL_payments.starRefProgram starrefprogram;
        wb wbVar = this.W;
        TL_payments.starRefProgram starrefprogram2 = this.b0;
        if (starrefprogram2.end_date == 0 && ((starrefprogram = this.a0) == null || starrefprogram.commission_permille != starrefprogram2.commission_permille || starrefprogram.duration_months != starrefprogram2.duration_months)) {
            z = true;
        } else {
            z = false;
        }
        wbVar.setEnabled(z);
    }

    @Override
    public final View createView(Context context) {
        this.H = false;
        this.F = ul.M(238.0f);
        qwb.h(svb.i5, null, new vb((byte) 0, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        ow4 ow4Var = new ow4(context, 1, 3);
        this.U = ow4Var;
        ew4 ew4Var = ow4Var.b;
        ew4Var.z = svb.Uk;
        ew4Var.A = svb.Vk;
        ew4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, n0f.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        j0(fg6.M0(2131753129, null), fg6.M0(2131753130, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        qwb.h(svb.d6, getResourceProvider(), this.V);
        View view = new View(context);
        qwb.h(svb.d7, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(n0f.z(-1.0f), n0f.z(1.0f / ul.p)));
        wb wbVar = new wb(context, true, this.resourceProvider, (byte) 0);
        wbVar.setRoundRadius(24);
        this.W = wbVar;
        wbVar.i(fg6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, n0f.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        db6 db6Var = new db6(context, this.resourceProvider);
        this.X = db6Var;
        qwb.X(db6Var, svb.z6, getResourceProvider());
        qwb.G(this.X, svb.Xc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, n0f.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        K0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, n0f.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, ul.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.c.setItemAnimator(ee3Var);
        return this.fragmentView;
    }

    @Override
    public final int getNavigationBarColor() {
        return getThemedColor(svb.d6);
    }

    @Override
    public final ie9 k0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = ybVar;
        return ybVar;
    }

    @Override
    public final t2b m0() {
        xb xbVar = new xb(getParentActivity(), (byte) 0);
        xbVar.c();
        return xbVar;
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
        qh7 messagesController = getMessagesController();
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
                getMessagesController().f3(X1, getClassGuid(), true, new qb(this, (byte) 0));
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.e0 = false;
        ul.r(this.Y);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, ul.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override
    public final void onPause() {
        super.onPause();
        ow4 ow4Var = this.U;
        if (ow4Var != null) {
            ow4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ow4 ow4Var = this.U;
        if (ow4Var != null) {
            ow4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
