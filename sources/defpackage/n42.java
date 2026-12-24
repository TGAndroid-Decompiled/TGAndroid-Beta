package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_changeAuthorizationSettings;
import org.telegram.tlgen.TLMethod_account_confirmBotConnection;
import org.telegram.tlgen.TLMethod_account_resetAuthorization;
import org.telegram.tlgen.TLMethod_account_updateConnectedBot;
import org.telegram.ui.ActionBar.e;
public final class n42 implements cqc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public n42(mhb mhbVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = mhbVar;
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
                ((b52) obj3).f0.n((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                vg8 vg8Var = ((sf8) obj3).a;
                TLRPC.User user = vg8Var.E2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = vg8Var.E2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = vg8Var.k0.f;
                accountInstance = vg8Var.getAccountInstance();
                long j2 = j;
                pia.R(this.c, vg8Var.c1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, vg8Var.p1.a, eVar, this.b);
                vg8Var.C1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                vg8Var.U(z2);
                uz6.e0(vg8Var.d2).x0(j2, false);
                return;
            case 2:
                mhb mhbVar = (mhb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                ohb ohbVar = mhbVar.q;
                TLObject e2 = pk7.u1(mhbVar.c).e2(mhbVar.D);
                mhbVar.G = false;
                if (e2 != null) {
                    mhbVar.q(i, list, z);
                    return;
                }
                mhbVar.J = 0;
                mhbVar.H = "";
                bm.r(ohbVar);
                bm.g3(ohbVar);
                return;
            default:
                final qlc qlcVar = (qlc) obj2;
                final r71 r71Var = new r71((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (z) {
                    rlc rlcVar = qlcVar.i;
                    if (qlcVar.a) {
                        TLMethod_account_confirmBotConnection tLMethod_account_confirmBotConnection = new TLMethod_account_confirmBotConnection();
                        tLMethod_account_confirmBotConnection.bot_id = pk7.u1(rlcVar.a).q1(qlcVar.c);
                        ConnectionsManager.getInstance(rlcVar.a).sendRequestTyped(tLMethod_account_confirmBotConnection, new ji7(qlcVar, r71Var, (byte) 17));
                        return;
                    }
                    TLMethod_account_changeAuthorizationSettings tLMethod_account_changeAuthorizationSettings = new TLMethod_account_changeAuthorizationSettings();
                    tLMethod_account_changeAuthorizationSettings.hash = qlcVar.b;
                    tLMethod_account_changeAuthorizationSettings.confirmed = true;
                    ConnectionsManager.getInstance(rlcVar.a).sendRequest(tLMethod_account_changeAuthorizationSettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    qlc qlcVar2 = qlcVar;
                                    qlcVar2.getClass();
                                    bm.g3(new plc(qlcVar2, tLObject, r71Var, tL_error));
                                    return;
                                case 1:
                                    qlc qlcVar3 = qlcVar;
                                    qlcVar3.getClass();
                                    bm.g3(new plc(qlcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    qlc qlcVar4 = qlcVar;
                                    qlcVar4.getClass();
                                    bm.g3(new plc(qlcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                rlc rlcVar2 = qlcVar.i;
                if (qlcVar.a) {
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot.deleted = true;
                    tLMethod_account_updateConnectedBot.bot = pk7.u1(rlcVar2.a).q1(qlcVar.c);
                    tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(rlcVar2.a).sendRequest(tLMethod_account_updateConnectedBot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    qlc qlcVar2 = qlcVar;
                                    qlcVar2.getClass();
                                    bm.g3(new plc(qlcVar2, tLObject, r71Var, tL_error));
                                    return;
                                case 1:
                                    qlc qlcVar3 = qlcVar;
                                    qlcVar3.getClass();
                                    bm.g3(new plc(qlcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    qlc qlcVar4 = qlcVar;
                                    qlcVar4.getClass();
                                    bm.g3(new plc(qlcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
                tLMethod_account_resetAuthorization.hash = qlcVar.b;
                ConnectionsManager.getInstance(rlcVar2.a).sendRequest(tLMethod_account_resetAuthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                qlc qlcVar2 = qlcVar;
                                qlcVar2.getClass();
                                bm.g3(new plc(qlcVar2, tLObject, r71Var, tL_error));
                                return;
                            case 1:
                                qlc qlcVar3 = qlcVar;
                                qlcVar3.getClass();
                                bm.g3(new plc(qlcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                qlc qlcVar4 = qlcVar;
                                qlcVar4.getClass();
                                bm.g3(new plc(qlcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public n42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public n42(boolean[] zArr, int i, boolean z, qlc qlcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = qlcVar;
    }
}
