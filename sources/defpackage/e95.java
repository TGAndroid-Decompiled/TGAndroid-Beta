package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class e95 implements RequestDelegate {
    public final byte a = 3;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public e95(ze zeVar, j5 j5Var, y26 y26Var, long j, Context context, e eVar, int i, ukc ukcVar) {
        this.e = zeVar;
        this.f = j5Var;
        this.g = y26Var;
        this.b = j;
        this.h = context;
        this.c = eVar;
        this.d = i;
        this.i = ukcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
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
                final iu0 iu0Var = (iu0) obj3;
                final v00 v00Var = (v00) obj2;
                final p5c p5cVar = (p5c) obj;
                final long j = this.b;
                final int i = this.d;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        TLRPC.TL_error tL_error2 = TLRPC.TL_error.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        iu0 iu0Var2 = iu0Var;
                        v00 v00Var2 = v00Var;
                        int i2 = i;
                        if (tL_error2 != null) {
                            if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                connectionsManager2.sendRequest(new TLMethod(), new g95(twoStepVerificationActivity2, eVar2, j2, iu0Var2, v00Var2, i2), 8);
                                return;
                            }
                            l95.a[i2] = false;
                            twoStepVerificationActivity2.B0();
                            if (l95.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = fj6.M0(2131751220, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = fj6.M0(2131749162, null);
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                alertDialog$Builder.j(fj6.M0(2131751214, null), new h95(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(zeVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            v41.e0(tL_error2);
                            return;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.ton = true;
                        tLMethod.peer = mk7.w1(i2).n1(t9f.h(i2).e());
                        tLMethod.tmp_password = ((j7d) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tLMethod, new rt0(i2, iu0Var2, p5cVar, twoStepVerificationActivity2, v00Var2, eVar2, j2));
                    }
                });
                return;
            case 1:
                nm.h3(new wt0((ze) obj6, tLObject, (j5) obj5, (y26) obj3, this.b, (Context) obj2, (e) obj4, this.d, (ukc) obj));
                return;
            case 2:
                nm.h3(new wt0((ubf) obj6, tLObject, this.d, (Context) obj5, (ule) obj4, (v41) obj3, (Boolean) obj2, this.b, (n38) obj));
                return;
            default:
                Context context = (Context) obj6;
                ule uleVar = (ule) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                v41 v41Var = (v41) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject != null) {
                    if (tLObject instanceof l9d) {
                        nm.h3(new nk3((l9d) tLObject, context, uleVar, this.b, bArr, runnable, v41Var, runnable2, (byte) 1));
                        return;
                    } else if (tLObject instanceof m9d) {
                        nm.i3(new gl9(runnable, v41Var, context, uleVar, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof k9d) {
                        nm.i3(new n19(runnable, v41Var, this.d, (byte) 5), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    nm.i3(new gl9(runnable, v41Var, context, uleVar, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public e95(ubf ubfVar, int i, Context context, ule uleVar, v41 v41Var, Boolean bool, long j, n38 n38Var) {
        this.e = ubfVar;
        this.d = i;
        this.f = context;
        this.c = uleVar;
        this.g = v41Var;
        this.h = bool;
        this.b = j;
        this.i = n38Var;
    }

    public e95(Context context, ule uleVar, long j, byte[] bArr, Runnable runnable, v41 v41Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = uleVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = v41Var;
        this.i = runnable2;
        this.d = i;
    }

    public e95(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iu0 iu0Var, v00 v00Var, int i, p5c p5cVar) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = iu0Var;
        this.h = v00Var;
        this.d = i;
        this.i = p5cVar;
    }
}
