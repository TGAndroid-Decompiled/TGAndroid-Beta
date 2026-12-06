package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class t51 implements RequestDelegate {
    public final byte a;
    public final v51 b;

    public t51(v51 v51Var, byte b) {
        this.a = b;
        this.b = v51Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final v51 v51Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        v51 v51Var2 = v51Var;
                        switch (b2) {
                            case 0:
                                int i = v51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    v51Var2.b.add(tL_businessChatLink);
                                    yt7.f(i).k(128, new Object[0]);
                                    yt7.f(i).k(129, tL_businessChatLink);
                                    v51Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = v51Var2.b;
                                int i2 = v51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    qh7.s1(i2).k4(businesschatlinks.users, false);
                                    qh7.s1(i2).d4(businesschatlinks.chats, false);
                                    gk7.a0(i2).o1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    yt7.f(i2).k(128, new Object[0]);
                                    v51Var2.f();
                                } else {
                                    if4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                v51Var2.c = false;
                                v51Var2.d = true;
                                return;
                        }
                    }
                });
                return;
            default:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        v51 v51Var2 = v51Var;
                        switch (b2) {
                            case 0:
                                int i = v51Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    v51Var2.b.add(tL_businessChatLink);
                                    yt7.f(i).k(128, new Object[0]);
                                    yt7.f(i).k(129, tL_businessChatLink);
                                    v51Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = v51Var2.b;
                                int i2 = v51Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    qh7.s1(i2).k4(businesschatlinks.users, false);
                                    qh7.s1(i2).d4(businesschatlinks.chats, false);
                                    gk7.a0(i2).o1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    yt7.f(i2).k(128, new Object[0]);
                                    v51Var2.f();
                                } else {
                                    if4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                v51Var2.c = false;
                                v51Var2.d = true;
                                return;
                        }
                    }
                });
                return;
        }
    }
}
