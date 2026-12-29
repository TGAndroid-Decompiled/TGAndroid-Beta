package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class dj implements nbf {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;

    public dj(e21 e21Var, tm7 tm7Var, boolean z, boolean[] zArr, e eVar, bxb bxbVar, Activity activity, int i, ule uleVar) {
        this.d = e21Var;
        this.e = tm7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = bxbVar;
        this.i = activity;
        this.b = i;
        this.j = uleVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        k2d k2dVar;
        int i;
        int i2;
        int i3;
        String str;
        t4d t4dVar;
        byte b = this.a;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        boolean z = this.c;
        Object obj9 = this.d;
        boolean z2 = false;
        switch (b) {
            case 0:
                tm7 tm7Var = (tm7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                bxb bxbVar = (bxb) obj5;
                Activity activity = (Activity) obj4;
                ule uleVar = (ule) obj3;
                k2d k2dVar2 = (k2d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((e21) obj9).c(false);
                if (k2dVar2 instanceof t3d) {
                    k2dVar = null;
                } else {
                    k2dVar = k2dVar2;
                }
                if (k2dVar == null) {
                    tm7Var.n((z || zArr[0]) ? true : true);
                    return;
                }
                pg pgVar = new pg(activity, bxbVar, k2dVar, this.b, tm7Var, uleVar, (byte) 0);
                rg rgVar = new rg(tm7Var, (byte) 0);
                if (eVar != null && eVar.getParentActivity() != null && bxbVar != null) {
                    Context context = eVar.getContext();
                    k2d f = t9f.h(eVar.getCurrentAccount()).f();
                    boolean V = qe2.V(bxbVar);
                    FrameLayout frameLayout = new FrameLayout(context);
                    frameLayout.setClipToPadding(false);
                    frameLayout.setClipChildren(false);
                    cg0 cg0Var = new cg0(context);
                    sd0 sd0Var = new sd0((ule) null);
                    sd0Var.p(f);
                    cg0Var.setRoundRadius(nm.M(30.0f));
                    cg0Var.g(f, sd0Var);
                    frameLayout.addView(cg0Var, euh.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131232071);
                    ane.s(imageView, yle.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                    frameLayout.addView(imageView, euh.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                    gj gjVar = new gj(context);
                    sd0 sd0Var2 = new sd0((ule) null);
                    sd0Var2.p(k2dVar);
                    gjVar.setRoundRadius(nm.M(30.0f));
                    gjVar.g(k2dVar, sd0Var2);
                    frameLayout.addView(gjVar, euh.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                    cg0 cg0Var2 = new cg0(context);
                    sd0 sd0Var3 = new sd0((ule) null);
                    sd0Var3.o(bxbVar);
                    cg0Var2.setRoundRadius(nm.M(12.0f));
                    cg0Var2.g(bxbVar, sd0Var3);
                    frameLayout.addView(cg0Var2, euh.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.P0 = -1.0f;
                    zeVar.Z = frameLayout;
                    if (V) {
                        i = 2131748636;
                    } else {
                        i = 2131748628;
                    }
                    zeVar.V = fj6.M0(i, null);
                    if (V) {
                        i2 = 2131748637;
                    } else {
                        i2 = 2131748629;
                    }
                    zeVar.X = nm.X2(fj6.a0(null, null, i2, faf.r(k2dVar), bxbVar.title));
                    alertDialog$Builder.g(fj6.M0(2131754163, null), new l0(pgVar, (byte) 12));
                    alertDialog$Builder.h(fj6.M0(2131752532, null), null);
                    if (V) {
                        i3 = 2131748640;
                    } else {
                        i3 = 2131748626;
                    }
                    alertDialog$Builder.j(fj6.M0(i3, null), new l0(rgVar, (byte) 13));
                    zeVar.show();
                    View d = zeVar.d(-1);
                    if (d instanceof TextView) {
                        ane.X((TextView) d, yle.k7, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                bb5 bb5Var = (bb5) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                za5 za5Var = (za5) obj7;
                wa5 wa5Var = (wa5) obj6;
                ya5 ya5Var = (ya5) obj5;
                uvf uvfVar = (uvf) obj4;
                ca5 ca5Var = (ca5) obj3;
                bmd bmdVar = (bmd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (this.b == bb5Var.s) {
                    bb5Var.t = -1;
                    if (tL_error2 == null) {
                        if (bmdVar == null) {
                            str = "NULL_RESPONSE";
                        } else {
                            String mo25a = za5Var.mo25a(bmdVar);
                            if (mo25a != null) {
                                ug4.d("wallet staking: prepared value " + bmdVar.value + " refused");
                                ca5Var.a(mo25a);
                                return;
                            }
                            c F = c.F(bb5Var.a);
                            if (F.K()) {
                                ca5Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                return;
                            } else if (bmdVar.value + 5000000 > F.C()) {
                                ca5Var.a("WALLET_STAKING_BALANCE_LOW");
                                return;
                            } else {
                                na5 na5Var = new na5(bmdVar.destination, bmdVar.value, bmdVar.body, null, 3);
                                switch (wa5Var.a) {
                                    case 1:
                                        t4dVar = t4d.walletStakingActionWithdrawPending;
                                        break;
                                    default:
                                        t4dVar = t4d.walletStakingActionDeposit;
                                        break;
                                }
                                long a = ya5Var.a(bmdVar);
                                na5Var.k = t4dVar;
                                na5Var.l = a;
                                TL_wallet.walletStakingInfo walletstakinginfo = bb5Var.b;
                                F.w0(na5Var, ca5Var, new xi7(bb5Var, walletstakinginfo, F, (byte) 23), new va5(bb5Var, walletstakinginfo, (byte) 0));
                                return;
                            }
                        }
                    } else {
                        str = tL_error2.text;
                    }
                    if (z && "WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        qg7 qg7Var = new qg7(bb5Var, tLMethod, za5Var, wa5Var, ya5Var, uvfVar, (byte) 12);
                        bb5Var.u = qg7Var;
                        nm.i3(qg7Var, 1500L);
                        return;
                    }
                    ca5Var.a(str);
                    return;
                }
                return;
        }
    }

    public dj(bb5 bb5Var, int i, boolean z, TLMethod tLMethod, za5 za5Var, wa5 wa5Var, ya5 ya5Var, uvf uvfVar, ca5 ca5Var) {
        this.d = bb5Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = za5Var;
        this.g = wa5Var;
        this.h = ya5Var;
        this.i = uvfVar;
        this.j = ca5Var;
    }
}
