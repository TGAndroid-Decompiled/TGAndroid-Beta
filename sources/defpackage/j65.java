package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class j65 implements RequestDelegate {
    public final byte a = 3;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public j65(bf bfVar, l5 l5Var, nz5 nz5Var, long j, Context context, e eVar, int i, bnc bncVar) {
        this.e = bfVar;
        this.f = l5Var;
        this.g = nz5Var;
        this.b = j;
        this.h = context;
        this.c = eVar;
        this.d = i;
        this.i = bncVar;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.c;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj6;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj5;
                final e eVar = (e) obj4;
                final xt0 xt0Var = (xt0) obj3;
                final t00 t00Var = (t00) obj2;
                final t0c t0cVar = (t0c) obj;
                final long j = this.b;
                final int i = this.d;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        jxb jxbVar2 = jxb.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        xt0 xt0Var2 = xt0Var;
                        t00 t00Var2 = t00Var;
                        int i2 = i;
                        if (jxbVar2 != null) {
                            if ("SRP_ID_INVALID".equals(jxbVar2.text)) {
                                connectionsManager2.sendRequest(new TLMethod(), new l65(twoStepVerificationActivity2, eVar2, j2, xt0Var2, t00Var2, i2), 8);
                                return;
                            }
                            q65.a[i2] = false;
                            twoStepVerificationActivity2.A0();
                            if (q65.h(jxbVar2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(jxbVar2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = rf6.M0(2131751220, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = rf6.M0(2131749162, null);
                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                alertDialog$Builder.j(rf6.M0(2131751214, null), new m65(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(bfVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(jxbVar2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            j41.c0(jxbVar2);
                            return;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.ton = true;
                        tLMethod.peer = gg7.w1(i2).n1(zhf.h(i2).e());
                        tLMethod.tmp_password = ((lfd) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tLMethod, new gt0(i2, xt0Var2, t0cVar, twoStepVerificationActivity2, t00Var2, eVar2, j2));
                    }
                });
                return;
            case 1:
                pm.h3(new lt0((bf) obj6, tLObject, (l5) obj5, (nz5) obj3, this.b, (Context) obj2, (e) obj4, this.d, (bnc) obj));
                return;
            case 2:
                pm.h3(new lt0((yjf) obj6, tLObject, this.d, (Context) obj5, (wue) obj4, (j41) obj3, (Boolean) obj2, this.b, (cz7) obj));
                return;
            default:
                Context context = (Context) obj6;
                wue wueVar = (wue) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                j41 j41Var = (j41) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject != null) {
                    if (tLObject instanceof nhd) {
                        pm.h3(new vi3((nhd) tLObject, context, wueVar, this.b, bArr, runnable, j41Var, runnable2, (byte) 1));
                        return;
                    } else if (tLObject instanceof ohd) {
                        pm.i3(new vf9(runnable, j41Var, context, wueVar, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof mhd) {
                        pm.i3(new lw8(runnable, j41Var, this.d, (byte) 5), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (jxbVar != null && "AD_EXPIRED".equalsIgnoreCase(jxbVar.text)) {
                    pm.i3(new vf9(runnable, j41Var, context, wueVar, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public j65(yjf yjfVar, int i, Context context, wue wueVar, j41 j41Var, Boolean bool, long j, cz7 cz7Var) {
        this.e = yjfVar;
        this.d = i;
        this.f = context;
        this.c = wueVar;
        this.g = j41Var;
        this.h = bool;
        this.b = j;
        this.i = cz7Var;
    }

    public j65(Context context, wue wueVar, long j, byte[] bArr, Runnable runnable, j41 j41Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = wueVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = j41Var;
        this.i = runnable2;
        this.d = i;
    }

    public j65(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, xt0 xt0Var, t00 t00Var, int i, t0c t0cVar) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = xt0Var;
        this.h = t00Var;
        this.d = i;
        this.i = t0cVar;
    }
}
