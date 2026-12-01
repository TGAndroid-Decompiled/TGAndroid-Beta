package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class b51 implements RequestDelegate {
    public final byte a;
    public final d51 b;

    public b51(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d51 d51Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        d51 d51Var2 = d51Var;
                        switch (b2) {
                            case 0:
                                int i = d51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    d51Var2.b.add(tL_businessChatLink);
                                    kr7.f(i).k(126, new Object[0]);
                                    kr7.f(i).k(127, tL_businessChatLink);
                                    d51Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = d51Var2.b;
                                int i2 = d51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    fg7.s1(i2).j4(businesschatlinks.users, false);
                                    fg7.s1(i2).c4(businesschatlinks.chats, false);
                                    ui7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    kr7.f(i2).k(126, new Object[0]);
                                    d51Var2.f();
                                } else {
                                    zd4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                d51Var2.c = false;
                                d51Var2.d = true;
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
                        d51 d51Var2 = d51Var;
                        switch (b2) {
                            case 0:
                                int i = d51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    d51Var2.b.add(tL_businessChatLink);
                                    kr7.f(i).k(126, new Object[0]);
                                    kr7.f(i).k(127, tL_businessChatLink);
                                    d51Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = d51Var2.b;
                                int i2 = d51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    fg7.s1(i2).j4(businesschatlinks.users, false);
                                    fg7.s1(i2).c4(businesschatlinks.chats, false);
                                    ui7.a0(i2).n1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    kr7.f(i2).k(126, new Object[0]);
                                    d51Var2.f();
                                } else {
                                    zd4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                d51Var2.c = false;
                                d51Var2.d = true;
                                return;
                        }
                    }
                });
                return;
        }
    }
}
