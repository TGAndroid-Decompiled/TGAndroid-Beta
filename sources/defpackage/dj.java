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
public final class dj implements w7f {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;

    public dj(d21 d21Var, ol7 ol7Var, boolean z, boolean[] zArr, e eVar, tub tubVar, Activity activity, int i, wie wieVar) {
        this.d = d21Var;
        this.e = ol7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = tubVar;
        this.i = activity;
        this.b = i;
        this.j = wieVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        qzc qzcVar;
        int i;
        int i2;
        int i3;
        String str;
        z1d z1dVar;
        long j;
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
                ol7 ol7Var = (ol7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                tub tubVar = (tub) obj5;
                Activity activity = (Activity) obj4;
                wie wieVar = (wie) obj3;
                qzc qzcVar2 = (qzc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((d21) obj9).c(false);
                if (qzcVar2 instanceof z0d) {
                    qzcVar = null;
                } else {
                    qzcVar = qzcVar2;
                }
                if (qzcVar == null) {
                    ol7Var.n((z || zArr[0]) ? true : true);
                    return;
                }
                pg pgVar = new pg(activity, tubVar, qzcVar, this.b, ol7Var, wieVar, (byte) 0);
                rg rgVar = new rg(ol7Var, (byte) 0);
                if (eVar != null && eVar.getParentActivity() != null && tubVar != null) {
                    Context context = eVar.getContext();
                    qzc f = b6f.h(eVar.getCurrentAccount()).f();
                    boolean V = pe2.V(tubVar);
                    FrameLayout frameLayout = new FrameLayout(context);
                    frameLayout.setClipToPadding(false);
                    frameLayout.setClipChildren(false);
                    cg0 cg0Var = new cg0(context);
                    sd0 sd0Var = new sd0((wie) null);
                    sd0Var.p(f);
                    cg0Var.setRoundRadius(nm.M(30.0f));
                    cg0Var.g(f, sd0Var);
                    frameLayout.addView(cg0Var, nqh.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131232071);
                    cke.s(imageView, aje.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                    frameLayout.addView(imageView, nqh.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                    gj gjVar = new gj(context);
                    sd0 sd0Var2 = new sd0((wie) null);
                    sd0Var2.p(qzcVar);
                    gjVar.setRoundRadius(nm.M(30.0f));
                    gjVar.g(qzcVar, sd0Var2);
                    frameLayout.addView(gjVar, nqh.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                    cg0 cg0Var2 = new cg0(context);
                    sd0 sd0Var3 = new sd0((wie) null);
                    sd0Var3.o(tubVar);
                    cg0Var2.setRoundRadius(nm.M(12.0f));
                    cg0Var2.g(tubVar, sd0Var3);
                    frameLayout.addView(cg0Var2, nqh.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.P0 = -1.0f;
                    zeVar.Z = frameLayout;
                    if (V) {
                        i = 2131748639;
                    } else {
                        i = 2131748631;
                    }
                    zeVar.V = ki6.M0(i, null);
                    if (V) {
                        i2 = 2131748640;
                    } else {
                        i2 = 2131748632;
                    }
                    zeVar.X = nm.X2(ki6.a0(null, null, i2, n6f.r(qzcVar), tubVar.title));
                    alertDialog$Builder.g(ki6.M0(2131754163, null), new l0(pgVar, (byte) 12));
                    alertDialog$Builder.h(ki6.M0(2131752532, null), null);
                    if (V) {
                        i3 = 2131748643;
                    } else {
                        i3 = 2131748629;
                    }
                    alertDialog$Builder.j(ki6.M0(i3, null), new l0(rgVar, (byte) 13));
                    zeVar.show();
                    View d = zeVar.d(-1);
                    if (d instanceof TextView) {
                        cke.X((TextView) d, aje.k7, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                za5 za5Var = (za5) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                xa5 xa5Var = (xa5) obj7;
                ua5 ua5Var = (ua5) obj6;
                ua5 ua5Var2 = (ua5) obj5;
                bsf bsfVar = (bsf) obj4;
                aa5 aa5Var = (aa5) obj3;
                hjd hjdVar = (hjd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (this.b == za5Var.s) {
                    za5Var.t = -1;
                    if (tL_error2 == null) {
                        if (hjdVar == null) {
                            str = "NULL_RESPONSE";
                        } else {
                            String a = xa5Var.a(hjdVar);
                            if (a != null) {
                                tg4.d("wallet staking: prepared value " + hjdVar.value + " refused");
                                aa5Var.a(a);
                                return;
                            }
                            c F = c.F(za5Var.a);
                            if (F.K()) {
                                aa5Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                return;
                            } else if (hjdVar.value + 5000000 > F.C()) {
                                aa5Var.a("WALLET_STAKING_BALANCE_LOW");
                                return;
                            } else {
                                ma5 ma5Var = new ma5(hjdVar.destination, hjdVar.value, hjdVar.body, null, 3);
                                switch (ua5Var.a) {
                                    case 2:
                                        z1dVar = z1d.walletStakingActionWithdrawPending;
                                        break;
                                    default:
                                        z1dVar = z1d.walletStakingActionDeposit;
                                        break;
                                }
                                switch (ua5Var2.a) {
                                    case 0:
                                        j = -(hjdVar.value - 1000000000);
                                        break;
                                    default:
                                        j = 0;
                                        break;
                                }
                                ma5Var.k = z1dVar;
                                ma5Var.l = j;
                                TL_wallet.walletStakingInfo walletstakinginfo = za5Var.b;
                                F.w0(ma5Var, aa5Var, new sh7(za5Var, walletstakinginfo, F, (byte) 22), new va5(za5Var, walletstakinginfo, (byte) 0));
                                return;
                            }
                        }
                    } else {
                        str = tL_error2.text;
                    }
                    if (z && "WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        jf7 jf7Var = new jf7(za5Var, tLMethod, xa5Var, ua5Var, ua5Var2, bsfVar, (byte) 12);
                        za5Var.u = jf7Var;
                        nm.i3(jf7Var, 1500L);
                        return;
                    }
                    aa5Var.a(str);
                    return;
                }
                return;
        }
    }

    public dj(za5 za5Var, int i, boolean z, TLMethod tLMethod, xa5 xa5Var, ua5 ua5Var, ua5 ua5Var2, bsf bsfVar, aa5 aa5Var) {
        this.d = za5Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = xa5Var;
        this.g = ua5Var;
        this.h = ua5Var2;
        this.i = bsfVar;
        this.j = aa5Var;
    }
}
