package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class gj implements rjf {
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

    public gj(t11 t11Var, ni7 ni7Var, boolean z, boolean[] zArr, e eVar, iqb iqbVar, Activity activity, int i, wue wueVar) {
        this.d = t11Var;
        this.e = ni7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = iqbVar;
        this.i = activity;
        this.b = i;
        this.j = wueVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        s8d s8dVar;
        int i;
        int i2;
        int i3;
        String str;
        zbd zbdVar;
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
                ni7 ni7Var = (ni7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                iqb iqbVar = (iqb) obj5;
                Activity activity = (Activity) obj4;
                wue wueVar = (wue) obj3;
                s8d s8dVar2 = (s8d) obj;
                jxb jxbVar = (jxb) obj2;
                ((t11) obj9).c(false);
                if (s8dVar2 instanceof fad) {
                    s8dVar = null;
                } else {
                    s8dVar = s8dVar2;
                }
                if (s8dVar == null) {
                    ni7Var.s((z || zArr[0]) ? true : true);
                    return;
                }
                rg rgVar = new rg(activity, iqbVar, s8dVar, this.b, ni7Var, wueVar, (byte) 0);
                sg sgVar = new sg(ni7Var, (byte) 0);
                if (eVar != null && eVar.getParentActivity() != null && iqbVar != null) {
                    Context context = eVar.getContext();
                    s8d f = zhf.h(eVar.getCurrentAccount()).f();
                    boolean V = gd2.V(iqbVar);
                    FrameLayout frameLayout = new FrameLayout(context);
                    frameLayout.setClipToPadding(false);
                    frameLayout.setClipChildren(false);
                    wf0 wf0Var = new wf0(context);
                    nd0 nd0Var = new nd0((wue) null);
                    nd0Var.p(f);
                    wf0Var.setRoundRadius(pm.M(30.0f));
                    wf0Var.g(f, nd0Var);
                    frameLayout.addView(wf0Var, g2i.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131232071);
                    bwe.s(imageView, ave.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                    frameLayout.addView(imageView, g2i.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                    ij ijVar = new ij(context);
                    nd0 nd0Var2 = new nd0((wue) null);
                    nd0Var2.p(s8dVar);
                    ijVar.setRoundRadius(pm.M(30.0f));
                    ijVar.g(s8dVar, nd0Var2);
                    frameLayout.addView(ijVar, g2i.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                    wf0 wf0Var2 = new wf0(context);
                    nd0 nd0Var3 = new nd0((wue) null);
                    nd0Var3.o(iqbVar);
                    wf0Var2.setRoundRadius(pm.M(12.0f));
                    wf0Var2.g(iqbVar, nd0Var3);
                    frameLayout.addView(wf0Var2, g2i.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.P0 = -1.0f;
                    bfVar.Z = frameLayout;
                    if (V) {
                        i = 2131748636;
                    } else {
                        i = 2131748628;
                    }
                    bfVar.V = rf6.M0(i, null);
                    if (V) {
                        i2 = 2131748637;
                    } else {
                        i2 = 2131748629;
                    }
                    bfVar.X = pm.X2(rf6.a0(null, null, i2, iif.r(s8dVar), iqbVar.title));
                    alertDialog$Builder.g(rf6.M0(2131754163, null), new l0(rgVar, (byte) 12));
                    alertDialog$Builder.h(rf6.M0(2131752532, null), null);
                    if (V) {
                        i3 = 2131748640;
                    } else {
                        i3 = 2131748626;
                    }
                    alertDialog$Builder.j(rf6.M0(i3, null), new l0(sgVar, (byte) 13));
                    bfVar.show();
                    View d = bfVar.d(-1);
                    if (d instanceof TextView) {
                        bwe.X((TextView) d, ave.k7, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                h85 h85Var = (h85) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                f85 f85Var = (f85) obj7;
                c85 c85Var = (c85) obj6;
                e85 e85Var = (e85) obj5;
                r3g r3gVar = (r3g) obj4;
                i75 i75Var = (i75) obj3;
                dvd dvdVar = (dvd) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (this.b == h85Var.s) {
                    h85Var.t = -1;
                    if (jxbVar2 == null) {
                        if (dvdVar == null) {
                            str = "NULL_RESPONSE";
                        } else {
                            String mo5a = f85Var.mo5a(dvdVar);
                            if (mo5a != null) {
                                qe4.d("wallet staking: prepared value " + dvdVar.value + " refused");
                                i75Var.a(mo5a);
                                return;
                            }
                            c F = c.F(h85Var.a);
                            if (F.K()) {
                                i75Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                return;
                            } else if (dvdVar.value + 5000000 > F.C()) {
                                i75Var.a("WALLET_STAKING_BALANCE_LOW");
                                return;
                            } else {
                                t75 t75Var = new t75(dvdVar.destination, dvdVar.value, dvdVar.body, null, 3);
                                switch (c85Var.a) {
                                    case 1:
                                        zbdVar = zbd.walletStakingActionWithdrawPending;
                                        break;
                                    default:
                                        zbdVar = zbd.walletStakingActionDeposit;
                                        break;
                                }
                                long a = e85Var.a(dvdVar);
                                t75Var.k = zbdVar;
                                t75Var.l = a;
                                avd avdVar = h85Var.b;
                                F.w0(t75Var, i75Var, new se7(h85Var, avdVar, F, (byte) 23), new b85(h85Var, avdVar, (byte) 0));
                                return;
                            }
                        }
                    } else {
                        str = jxbVar2.text;
                    }
                    if (z && "WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        vb7 vb7Var = new vb7(h85Var, tLMethod, f85Var, c85Var, e85Var, r3gVar, (byte) 12);
                        h85Var.u = vb7Var;
                        pm.i3(vb7Var, 1500L);
                        return;
                    }
                    i75Var.a(str);
                    return;
                }
                return;
        }
    }

    public gj(h85 h85Var, int i, boolean z, TLMethod tLMethod, f85 f85Var, c85 c85Var, e85 e85Var, r3g r3gVar, i75 i75Var) {
        this.d = h85Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = f85Var;
        this.g = c85Var;
        this.h = e85Var;
        this.i = r3gVar;
        this.j = i75Var;
    }
}
