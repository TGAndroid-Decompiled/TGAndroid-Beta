package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class q41 implements RequestDelegate {
    public final byte a;
    public final s41 b;

    public q41(s41 s41Var, byte b) {
        this.a = b;
        this.b = s41Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final s41 s41Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        s41 s41Var2 = s41Var;
                        switch (b2) {
                            case 0:
                                int i = s41Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    s41Var2.b.add(tL_businessChatLink);
                                    ep7.f(i).k(126, new Object[0]);
                                    ep7.f(i).k(127, tL_businessChatLink);
                                    s41Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = s41Var2.b;
                                int i2 = s41Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    ce7.s1(i2).j4(businesschatlinks.users, false);
                                    ce7.s1(i2).c4(businesschatlinks.chats, false);
                                    rg7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    ep7.f(i2).k(126, new Object[0]);
                                    s41Var2.f();
                                } else {
                                    yc4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                s41Var2.c = false;
                                s41Var2.d = true;
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        s41 s41Var2 = s41Var;
                        switch (b2) {
                            case 0:
                                int i = s41Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    s41Var2.b.add(tL_businessChatLink);
                                    ep7.f(i).k(126, new Object[0]);
                                    ep7.f(i).k(127, tL_businessChatLink);
                                    s41Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = s41Var2.b;
                                int i2 = s41Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    ce7.s1(i2).j4(businesschatlinks.users, false);
                                    ce7.s1(i2).c4(businesschatlinks.chats, false);
                                    rg7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    ep7.f(i2).k(126, new Object[0]);
                                    s41Var2.f();
                                } else {
                                    yc4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                s41Var2.c = false;
                                s41Var2.d = true;
                                return;
                        }
                    }
                });
                return;
        }
    }
}
