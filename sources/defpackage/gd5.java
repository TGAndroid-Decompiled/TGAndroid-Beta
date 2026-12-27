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
public final class gd5 implements RequestDelegate {
    public final byte a = 3;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public gd5(df dfVar, k5 k5Var, t86 t86Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.e = dfVar;
        this.f = k5Var;
        this.g = t86Var;
        this.b = j;
        this.h = context;
        this.c = eVar;
        this.d = i;
        this.i = peer;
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
                final iv0 iv0Var = (iv0) obj3;
                final k10 k10Var = (k10) obj2;
                final d4c d4cVar = (d4c) obj;
                final long j = this.b;
                final int i = this.d;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        TLRPC.TL_error tL_error2 = TLRPC.TL_error.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        iv0 iv0Var2 = iv0Var;
                        k10 k10Var2 = k10Var;
                        int i2 = i;
                        if (tL_error2 != null) {
                            if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                connectionsManager2.sendRequest(new TLMethod(), new id5(twoStepVerificationActivity2, eVar2, j2, iv0Var2, k10Var2, i2), 8);
                                return;
                            }
                            nd5.a[i2] = false;
                            twoStepVerificationActivity2.B0();
                            if (nd5.h(tL_error2, twoStepVerificationActivity2)) {
                                return;
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                                String M0 = qo6.M0(2131751220, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = qo6.M0(2131749162, null);
                                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(qo6.M0(2131751214, null), new jd5(twoStepVerificationActivity2, (byte) 0));
                                twoStepVerificationActivity2.showDialog(dfVar);
                                return;
                            }
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            x51.e0(tL_error2);
                            return;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.ton = true;
                        tLMethod.peer = kq7.w1(i2).n1(mfe.h(i2).e());
                        tLMethod.tmp_password = ((whc) tLObject).tmp_password;
                        connectionsManager2.sendRequest(tLMethod, new pu0(i2, iv0Var2, d4cVar, twoStepVerificationActivity2, k10Var2, eVar2, j2));
                    }
                });
                return;
            case 1:
                an.h3(new uu0((df) obj6, tLObject, (k5) obj5, (t86) obj3, this.b, (Context) obj2, (e) obj4, this.d, (TLRPC.Peer) obj));
                return;
            case 2:
                an.h3(new uu0((qhe) obj6, tLObject, this.d, (Context) obj5, (krd) obj4, (x51) obj3, (Boolean) obj2, this.b, (l98) obj));
                return;
            default:
                Context context = (Context) obj6;
                krd krdVar = (krd) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                x51 x51Var = (x51) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject != null) {
                    if (tLObject instanceof tic) {
                        an.h3(new in3((tic) tLObject, context, krdVar, this.b, bArr, runnable, x51Var, runnable2, (byte) 1));
                        return;
                    } else if (tLObject instanceof uic) {
                        an.i3(new ss9(runnable, x51Var, context, krdVar, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof sic) {
                        an.i3(new p89(runnable, x51Var, this.d, (byte) 5), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    an.i3(new ss9(runnable, x51Var, context, krdVar, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
        }
    }

    public gd5(qhe qheVar, int i, Context context, krd krdVar, x51 x51Var, Boolean bool, long j, l98 l98Var) {
        this.e = qheVar;
        this.d = i;
        this.f = context;
        this.c = krdVar;
        this.g = x51Var;
        this.h = bool;
        this.b = j;
        this.i = l98Var;
    }

    public gd5(Context context, krd krdVar, long j, byte[] bArr, Runnable runnable, x51 x51Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = krdVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = x51Var;
        this.i = runnable2;
        this.d = i;
    }

    public gd5(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iv0 iv0Var, k10 k10Var, int i, d4c d4cVar) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = iv0Var;
        this.h = k10Var;
        this.d = i;
        this.i = d4cVar;
    }
}
