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
public final class fc extends hd5 implements f38 {
    public final long V;
    public FrameLayout W;
    public q25 X;
    public LinearLayout Y;
    public xb Z;
    public vj6 a0;
    public boolean c0;
    public TL_payments.starRefProgram d0;
    public TL_payments.starRefProgram e0;
    public boolean h0;
    public zb i0;
    public final sb b0 = new sb(this, (byte) 1);
    public String[] f0 = null;
    public final List g0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public fc(long j) {
        this.V = j;
        this.Q = true;
        this.P = cn.M(60.0f);
    }

    public static h8c J0(fc fcVar) {
        return fcVar.resourceProvider;
    }

    public static String R0(int i) {
        float f = i / 10.0f;
        if (((int) f) == f) {
            Locale locale = Locale.US;
            return ds1.o(i / 10, "%");
        }
        return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
    }

    public final void K0(boolean z) {
        e eVar;
        if (getParentLayout() != null && getParentLayout().getFragmentStack() != null) {
            hx5 parentLayout = getParentLayout();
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
                d61.b0(eVar).I(2131624098, xo6.M0(2131754324, null), cn.W2(xo6.M0(2131754325, null))).j();
            } else {
                d61.b0(eVar).I(2131623990, xo6.M0(2131754310, null), xo6.M0(2131754311, null)).j();
            }
        }
    }

    public final void L0(ArrayList arrayList, suc sucVar) {
        int i;
        if (getParentActivity() == null) {
            return;
        }
        htc htcVar = new htc(-2);
        htcVar.c = (wb) super.w0(getParentActivity());
        arrayList.add(htcVar);
        arrayList.add(dc.i(2131231823, xo6.M0(2131753106, null), xo6.M0(2131753107, null)));
        arrayList.add(dc.i(2131232103, xo6.M0(2131753104, null), xo6.M0(2131753105, null)));
        arrayList.add(dc.i(2131231819, xo6.M0(2131753102, null), xo6.M0(2131753103, null)));
        arrayList.add(htc.D(1, null));
        arrayList.add(htc.v(xo6.M0(2131754329, null)));
        int f = getMessagesController().r4.S2.f();
        int i2 = this.e0.commission_permille;
        int f2 = getMessagesController().r4.T2.f();
        vb vbVar = new vb((byte) 0);
        rb rbVar = new rb(this, (byte) 1);
        htc htcVar2 = new htc(15);
        htcVar2.A = i2;
        htcVar2.D = rbVar;
        m6b m6bVar = new m6b();
        m6bVar.a = f;
        m6bVar.b = f2;
        m6bVar.e = new wka(vbVar, (byte) 9);
        htcVar2.H = m6bVar;
        htcVar2.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.d0;
        if (starrefprogram == null) {
            i = -1;
        } else {
            i = starrefprogram.commission_permille;
        }
        htcVar2.C = i;
        arrayList.add(htcVar2);
        arrayList.add(htc.E(xo6.M0(2131754328, null)));
        arrayList.add(htc.v(xo6.M0(2131754327, null)));
        String[] strArr = this.f0;
        List list = this.g0;
        if (strArr == null) {
            this.f0 = new String[list.size()];
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                if (intValue == 0) {
                    this.f0[i3] = xo6.M0(2131748837, null);
                } else if (intValue >= 12 && intValue % 12 == 0) {
                    this.f0[i3] = xo6.G(intValue / 12, "YearsShort", new Object[0]);
                } else {
                    this.f0[i3] = xo6.G(intValue, "MonthsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.f0;
        int indexOf = list.indexOf(Integer.valueOf(this.e0.duration_months));
        rb rbVar2 = new rb(this, (byte) 2);
        htc htcVar3 = new htc(14);
        htcVar3.q = strArr2;
        htcVar3.A = indexOf;
        htcVar3.D = rbVar2;
        htcVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram2 = this.d0;
        if (starrefprogram2 != null) {
            if (starrefprogram2.duration_months <= 0) {
                htcVar3.C = list.size() - 1;
            } else {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.d0.duration_months) {
                        htcVar3.C = size;
                        break;
                    }
                    size--;
                }
            }
        }
        arrayList.add(htcVar3);
        arrayList.add(htc.E(xo6.M0(2131754326, null)));
        arrayList.add(bc.i(2, getThemedColor(l8c.dk), xo6.M0(2131754322, null), xo6.M0(2131754323, null)));
        arrayList.add(htc.D(3, null));
        if (!this.c0 && this.e0.end_date == 0) {
            htc e = htc.e(4, xo6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(htc.D(5, null));
        }
        arrayList.add(htc.D(6, null));
        arrayList.add(htc.D(7, null));
    }

    public final TL_payments.starRefProgram M0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().r4.T2.f(), getMessagesController().r4.S2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final void N0(ef efVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        efVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            pq7 messagesController = getMessagesController();
            long j = this.V;
            TLRPC.UserFull b2 = messagesController.b2(j);
            if (b2 != null) {
                b2.starref_program = starrefprogram;
                getMessagesStorage().p2(b2, false);
                j38.f(this.currentAccount).k(j38.G0, Long.valueOf(j), b2);
            }
            K0(false);
        } else if (tL_error != null) {
            d61.e0(tL_error);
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
        r3c r3cVar = new r3c(context, this.resourceProvider);
        sb sbVar = new sb(this, (byte) 2);
        r3cVar.g(xo6.M0(2131754329, null), R0(this.e0.commission_permille), null, null);
        String M0 = xo6.M0(2131754327, null);
        int i3 = this.e0.duration_months;
        if (i3 <= 0) {
            G = xo6.M0(2131748837, null);
        } else if (i3 >= 12 && i3 % 12 == 0) {
            G = xo6.G(i3 / 12, "Years", new Object[0]);
        } else {
            G = xo6.G(i3, "Months", new Object[0]);
        }
        r3cVar.g(M0, G, null, null);
        frameLayout.addView(r3cVar, mgf.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 0.0f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M02 = xo6.M0(2131754332, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M02;
        if (this.c0) {
            i = 2131754315;
        } else {
            i = 2131754301;
        }
        efVar.X = xo6.M0(i, null);
        alertDialog$Builder.n(frameLayout);
        if (this.c0) {
            i2 = 2131754316;
        } else {
            i2 = 2131754302;
        }
        alertDialog$Builder.j(xo6.M0(i2, null), new l0(sbVar, (byte) 7));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public final void P0(int i) {
        zb zbVar = this.i0;
        if (zbVar != null) {
            int i2 = zbVar.G(i).d;
            if (i2 == 4) {
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                int i3 = l8c.A6;
                n9c.X(textView, i3, this.resourceProvider);
                textView.setText(cn.W2(xo6.M0(2131754307, null)));
                linearLayout.addView(textView, mgf.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                ac acVar = new ac(getParentActivity(), (byte) 0);
                acVar.setPadding(cn.M(15.0f), 0, 0, 0);
                acVar.setTextSize(1, 16.0f);
                n9c.X(acVar, i3, this.resourceProvider);
                acVar.setText(cn.W2(xo6.M0(2131754306, null)));
                linearLayout.addView(acVar, mgf.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                ac acVar2 = new ac(getParentActivity(), (byte) 0);
                acVar2.setPadding(cn.M(15.0f), 0, 0, 0);
                acVar2.setTextSize(1, 16.0f);
                n9c.X(acVar2, i3, this.resourceProvider);
                acVar2.setText(cn.W2(xo6.M0(2131754305, null)));
                linearLayout.addView(acVar2, mgf.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
                ac acVar3 = new ac(getParentActivity(), (byte) 0);
                acVar3.setPadding(cn.M(15.0f), 0, 0, 0);
                acVar3.setTextSize(1, 16.0f);
                n9c.X(acVar3, i3, this.resourceProvider);
                acVar3.setText(cn.W2(xo6.M0(2131754304, null)));
                linearLayout.addView(acVar3, mgf.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                alertDialog$Builder.a.V = xo6.M0(2131754332, null);
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(xo6.M0(2131754308, null), new l0(this, (byte) 6));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i2 == 2) {
                presentFragment(new kzb(this.V));
            }
        }
    }

    public final void Q0(ef efVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        efVar.dismiss();
        if (tLObject instanceof TL_payments.starRefProgram) {
            TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
            pq7 messagesController = getMessagesController();
            long j = this.V;
            TLRPC.UserFull b2 = messagesController.b2(j);
            if (b2 != null) {
                TL_payments.starRefProgram starrefprogram2 = this.e0;
                starrefprogram2.flags |= 2;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (getConnectionsManager().isTestBackend()) {
                    i = 300;
                } else {
                    i = 86400;
                }
                starrefprogram2.end_date = currentTime + i;
                b2.starref_program = starrefprogram;
                getMessagesStorage().p2(b2, false);
                j38.f(this.currentAccount).k(j38.G0, Long.valueOf(j), b2);
            }
            K0(true);
        } else if (tL_error != null) {
            d61.e0(tL_error);
        }
    }

    public final void S0(boolean z) {
        int i;
        int i2;
        xb xbVar = this.Z;
        if (!this.c0 && this.e0.end_date == 0) {
            i = 2131754303;
        } else {
            i = 2131754317;
        }
        xbVar.i(xo6.M0(i, null), z, true);
        sb sbVar = this.b0;
        cn.r(sbVar);
        sbVar.run();
        vj6 vj6Var = this.a0;
        if (!this.c0 && this.e0.end_date == 0) {
            i2 = 2131754300;
        } else {
            i2 = 2131754313;
        }
        vj6Var.setText(cn.R2(xo6.M0(i2, null), -1, 0, new sb(this, (byte) 0), null));
        T0();
        zb zbVar = this.i0;
        if (zbVar != null) {
            zbVar.O(z);
        }
    }

    public final void T0() {
        boolean z;
        TL_payments.starRefProgram starrefprogram;
        xb xbVar = this.Z;
        TL_payments.starRefProgram starrefprogram2 = this.e0;
        if (starrefprogram2.end_date == 0 && ((starrefprogram = this.d0) == null || starrefprogram.commission_permille != starrefprogram2.commission_permille || starrefprogram.duration_months != starrefprogram2.duration_months)) {
            z = true;
        } else {
            z = false;
        }
        xbVar.setEnabled(z);
    }

    @Override
    public final View createView(Context context) {
        this.K = false;
        this.I = cn.M(238.0f);
        n9c.h(l8c.c5, null, new wb((byte) 0, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClickable(true);
        q25 q25Var = new q25(context, 1, 3);
        this.X = q25Var;
        g25 g25Var = q25Var.b;
        g25Var.z = l8c.Ok;
        g25Var.A = l8c.Pk;
        g25Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, mgf.d(190, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        q0(xo6.M0(2131753098, null), xo6.M0(2131753099, null), this.W, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(1);
        n9c.h(l8c.X5, getResourceProvider(), this.Y);
        View view = new View(context);
        n9c.h(l8c.X6, getResourceProvider(), view);
        this.Y.addView(view, new LinearLayout.LayoutParams(mgf.z(-1.0f), mgf.z(1.0f / cn.p)));
        xb xbVar = new xb(context, true, this.resourceProvider, (byte) 0);
        xbVar.setRoundRadius(24);
        this.Z = xbVar;
        xbVar.i(xo6.M0(2131754317, null), false, true);
        this.Z.setOnClickListener(new s(this, context, (byte) 7));
        this.Y.addView(this.Z, mgf.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        vj6 vj6Var = new vj6(context, this.resourceProvider);
        this.a0 = vj6Var;
        n9c.X(vj6Var, l8c.t6, getResourceProvider());
        n9c.G(this.a0, l8c.Rc, getResourceProvider());
        this.a0.setTextSize(1, 12.0f);
        this.a0.setGravity(17);
        this.Y.addView(this.a0, mgf.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        S0(false);
        ((FrameLayout) this.fragmentView).addView(this.Y, mgf.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, cn.M(84.0f));
        this.c.setOnItemClickListener(new t(this, (byte) 2));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.c.setItemAnimator(th3Var);
        return this.fragmentView;
    }

    @Override
    public final int getNavigationBarColor() {
        return getThemedColor(l8c.X5);
    }

    @Override
    public final boolean onFragmentCreate() {
        this.h0 = true;
        this.c0 = true;
        this.e0 = M0();
        this.d0 = null;
        pq7 messagesController = getMessagesController();
        long j = this.V;
        TLRPC.UserFull b2 = messagesController.b2(j);
        if (b2 != null) {
            this.c0 = false;
            TL_payments.starRefProgram starrefprogram = b2.starref_program;
            this.e0 = starrefprogram;
            if (starrefprogram == null) {
                this.c0 = true;
                this.e0 = M0();
                this.d0 = null;
            } else {
                TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                this.d0 = starrefprogram2;
                TL_payments.starRefProgram starrefprogram3 = this.e0;
                starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                starrefprogram2.duration_months = starrefprogram3.duration_months;
            }
        } else {
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j));
            if (a2 != null) {
                getMessagesController().j3(a2, getClassGuid(), true, new rb(this, (byte) 0));
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.h0 = false;
        cn.r(this.b0);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, cn.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.Y.setPadding(0, 0, 0, i4);
    }

    @Override
    public final void onPause() {
        super.onPause();
        q25 q25Var = this.X;
        if (q25Var != null) {
            q25Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        q25 q25Var = this.X;
        if (q25Var != null) {
            q25Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override
    public final zo9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.i0 = zbVar;
        return zbVar;
    }

    @Override
    public final teb t0() {
        yb ybVar = new yb(getParentActivity(), (byte) 0);
        ybVar.c();
        return ybVar;
    }

    @Override
    public final View w0(Context context) {
        throw null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
