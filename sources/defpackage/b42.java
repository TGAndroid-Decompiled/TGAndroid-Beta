package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class b42 implements vhc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public b42(sab sabVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = sabVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override
    public final void a(Object obj) {
        long j;
        String str;
        k5 accountInstance;
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        boolean z2 = true;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((p42) obj3).f0.m((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                ya8 ya8Var = ((t98) obj3).a;
                TLRPC.User user = ya8Var.T2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = ya8Var.T2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = ya8Var.z0.f;
                accountInstance = ya8Var.getAccountInstance();
                long j2 = j;
                oca.R(this.c, ya8Var.r1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, ya8Var.E1.a, eVar, this.b);
                ya8Var.R1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                ya8Var.a0(z2);
                nv6.d0(ya8Var.s2).w0(j2, false);
                return;
            case 2:
                sab sabVar = (sab) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                uab uabVar = sabVar.q;
                TLObject c2 = fg7.s1(sabVar.c).c2(sabVar.D);
                sabVar.G = false;
                if (c2 != null) {
                    sabVar.q(i, list, z);
                    return;
                }
                sabVar.J = 0;
                sabVar.H = "";
                gl.r(uabVar);
                gl.d3(uabVar);
                return;
            default:
                final zdc zdcVar = (zdc) obj2;
                final u61 u61Var = new u61((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (z) {
                    aec aecVar = zdcVar.i;
                    if (zdcVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = fg7.s1(aecVar.a).o1(zdcVar.c);
                        ConnectionsManager.getInstance(aecVar.a).sendRequestTyped(confirmbotconnection, new td7(zdcVar, u61Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = zdcVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(aecVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    zdc zdcVar2 = zdcVar;
                                    zdcVar2.getClass();
                                    gl.d3(new ydc(zdcVar2, tLObject, u61Var, tL_error));
                                    return;
                                case 1:
                                    zdc zdcVar3 = zdcVar;
                                    zdcVar3.getClass();
                                    gl.d3(new ydc(zdcVar3, u61Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    zdc zdcVar4 = zdcVar;
                                    zdcVar4.getClass();
                                    gl.d3(new ydc(zdcVar4, u61Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                aec aecVar2 = zdcVar.i;
                if (zdcVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = fg7.s1(aecVar2.a).o1(zdcVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(aecVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    zdc zdcVar2 = zdcVar;
                                    zdcVar2.getClass();
                                    gl.d3(new ydc(zdcVar2, tLObject, u61Var, tL_error));
                                    return;
                                case 1:
                                    zdc zdcVar3 = zdcVar;
                                    zdcVar3.getClass();
                                    gl.d3(new ydc(zdcVar3, u61Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    zdc zdcVar4 = zdcVar;
                                    zdcVar4.getClass();
                                    gl.d3(new ydc(zdcVar4, u61Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = zdcVar.b;
                ConnectionsManager.getInstance(aecVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                zdc zdcVar2 = zdcVar;
                                zdcVar2.getClass();
                                gl.d3(new ydc(zdcVar2, tLObject, u61Var, tL_error));
                                return;
                            case 1:
                                zdc zdcVar3 = zdcVar;
                                zdcVar3.getClass();
                                gl.d3(new ydc(zdcVar3, u61Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                zdc zdcVar4 = zdcVar;
                                zdcVar4.getClass();
                                gl.d3(new ydc(zdcVar4, u61Var, tLObject, tL_error, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public b42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public b42(boolean[] zArr, int i, boolean z, zdc zdcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = zdcVar;
    }
}
