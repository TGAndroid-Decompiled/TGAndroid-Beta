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
public final class l32 implements gfc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public l32(g8b g8bVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = g8bVar;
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
                ((z32) obj3).R.m((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                m88 m88Var = ((i78) obj3).a;
                TLRPC.User user = m88Var.N2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = m88Var.N2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = m88Var.t0.f;
                accountInstance = m88Var.getAccountInstance();
                long j2 = j;
                eaa.R(this.c, m88Var.l1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, m88Var.y1.a, eVar, this.b);
                m88Var.L1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                m88Var.a0(z2);
                ot6.d0(m88Var.m2).w0(j2, false);
                return;
            case 2:
                g8b g8bVar = (g8b) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                i8b i8bVar = g8bVar.q;
                TLObject c2 = ce7.s1(g8bVar.c).c2(g8bVar.D);
                g8bVar.G = false;
                if (c2 != null) {
                    g8bVar.q(i, list, z);
                    return;
                }
                g8bVar.J = 0;
                g8bVar.H = "";
                gl.r(i8bVar);
                gl.d3(i8bVar);
                return;
            default:
                final lbc lbcVar = (lbc) obj2;
                final j61 j61Var = new j61((boolean[]) obj3, i, (Runnable) obj, (byte) 7);
                if (z) {
                    mbc mbcVar = lbcVar.i;
                    if (lbcVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = ce7.s1(mbcVar.a).o1(lbcVar.c);
                        ConnectionsManager.getInstance(mbcVar.a).sendRequestTyped(confirmbotconnection, new qb7(lbcVar, j61Var, (byte) 16));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = lbcVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(mbcVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    lbc lbcVar2 = lbcVar;
                                    lbcVar2.getClass();
                                    gl.d3(new kbc(lbcVar2, tLObject, j61Var, tL_error));
                                    return;
                                case 1:
                                    lbc lbcVar3 = lbcVar;
                                    lbcVar3.getClass();
                                    gl.d3(new kbc(lbcVar3, j61Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    lbc lbcVar4 = lbcVar;
                                    lbcVar4.getClass();
                                    gl.d3(new kbc(lbcVar4, j61Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                mbc mbcVar2 = lbcVar.i;
                if (lbcVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = ce7.s1(mbcVar2.a).o1(lbcVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(mbcVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    lbc lbcVar2 = lbcVar;
                                    lbcVar2.getClass();
                                    gl.d3(new kbc(lbcVar2, tLObject, j61Var, tL_error));
                                    return;
                                case 1:
                                    lbc lbcVar3 = lbcVar;
                                    lbcVar3.getClass();
                                    gl.d3(new kbc(lbcVar3, j61Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    lbc lbcVar4 = lbcVar;
                                    lbcVar4.getClass();
                                    gl.d3(new kbc(lbcVar4, j61Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = lbcVar.b;
                ConnectionsManager.getInstance(mbcVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                lbc lbcVar2 = lbcVar;
                                lbcVar2.getClass();
                                gl.d3(new kbc(lbcVar2, tLObject, j61Var, tL_error));
                                return;
                            case 1:
                                lbc lbcVar3 = lbcVar;
                                lbcVar3.getClass();
                                gl.d3(new kbc(lbcVar3, j61Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                lbc lbcVar4 = lbcVar;
                                lbcVar4.getClass();
                                gl.d3(new kbc(lbcVar4, j61Var, tLObject, tL_error, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public l32(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public l32(boolean[] zArr, int i, boolean z, lbc lbcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = lbcVar;
    }
}
