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
public final class d95 implements RequestDelegate {
    public final byte a = 3;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public d95(ze zeVar, j5 j5Var, x26 x26Var, long j, Context context, e eVar, int i, cic cicVar) {
        this.e = zeVar;
        this.f = j5Var;
        this.g = x26Var;
        this.b = j;
        this.h = context;
        this.c = eVar;
        this.d = i;
        this.i = cicVar;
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
                final y2c y2cVar = (y2c) obj;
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
                                connectionsManager2.sendRequest(new TLMethod(), new f95(twoStepVerificationActivity2, eVar2, j2, iu0Var2, v00Var2, i2), 8);
                                return;
                            }
                            k95.a[i2] = false;
                            twoStepVerificationActivity2.B0();
                            if (k95.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = ki6.M0(2131751220, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = ki6.M0(2131749162, null);
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                alertDialog$Builder.j(ki6.M0(2131751214, null), new g95(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(zeVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            u41.e0(tL_error2);
                            return;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.ton = true;
                        tLMethod.peer = gj7.w1(i2).n1(b6f.h(i2).e());
                        tLMethod.tmp_password = ((p4d) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tLMethod, new rt0(i2, iu0Var2, y2cVar, twoStepVerificationActivity2, v00Var2, eVar2, j2));
                    }
                });
                return;
            case 1:
                nm.h3(new wt0((ze) obj6, tLObject, (j5) obj5, (x26) obj3, this.b, (Context) obj2, (e) obj4, this.d, (cic) obj));
                return;
            case 2:
                nm.h3(new wt0((d8f) obj6, tLObject, this.d, (Context) obj5, (wie) obj4, (u41) obj3, (Boolean) obj2, this.b, (v18) obj));
                return;
            default:
                Context context = (Context) obj6;
                wie wieVar = (wie) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                u41 u41Var = (u41) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject != null) {
                    if (tLObject instanceof r6d) {
                        nm.h3(new mk3((r6d) tLObject, context, wieVar, this.b, bArr, runnable, u41Var, runnable2, (byte) 1));
                        return;
                    } else if (tLObject instanceof s6d) {
                        nm.i3(new oj9(runnable, u41Var, context, wieVar, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof q6d) {
                        nm.i3(new wz8(runnable, u41Var, this.d, (byte) 5), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    nm.i3(new oj9(runnable, u41Var, context, wieVar, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public d95(d8f d8fVar, int i, Context context, wie wieVar, u41 u41Var, Boolean bool, long j, v18 v18Var) {
        this.e = d8fVar;
        this.d = i;
        this.f = context;
        this.c = wieVar;
        this.g = u41Var;
        this.h = bool;
        this.b = j;
        this.i = v18Var;
    }

    public d95(Context context, wie wieVar, long j, byte[] bArr, Runnable runnable, u41 u41Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = wieVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = u41Var;
        this.i = runnable2;
        this.d = i;
    }

    public d95(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iu0 iu0Var, v00 v00Var, int i, y2c y2cVar) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = iu0Var;
        this.h = v00Var;
        this.d = i;
        this.i = y2cVar;
    }
}
