package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class j71 implements RequestDelegate {
    public final byte a;
    public final l71 b;

    public j71(l71 l71Var, byte b) {
        this.a = b;
        this.b = l71Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final l71 l71Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        l71 l71Var2 = l71Var;
                        switch (b2) {
                            case 0:
                                int i = l71Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    l71Var2.b.add(tL_businessChatLink);
                                    e38.f(i).k(128, new Object[0]);
                                    e38.f(i).k(129, tL_businessChatLink);
                                    l71Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = l71Var2.b;
                                int i2 = l71Var2.a;
                                if (tLObject2 instanceof vgc) {
                                    vgc vgcVar = (vgc) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(vgcVar.links);
                                    kq7.w1(i2).q4(vgcVar.users, false);
                                    kq7.w1(i2).j4(vgcVar.chats, false);
                                    at7.b0(i2).r1(vgcVar.users, vgcVar.chats, true, true);
                                    e38.f(i2).k(128, new Object[0]);
                                    l71Var2.f();
                                } else {
                                    mk4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                l71Var2.c = false;
                                l71Var2.d = true;
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        l71 l71Var2 = l71Var;
                        switch (b2) {
                            case 0:
                                int i = l71Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    l71Var2.b.add(tL_businessChatLink);
                                    e38.f(i).k(128, new Object[0]);
                                    e38.f(i).k(129, tL_businessChatLink);
                                    l71Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = l71Var2.b;
                                int i2 = l71Var2.a;
                                if (tLObject2 instanceof vgc) {
                                    vgc vgcVar = (vgc) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(vgcVar.links);
                                    kq7.w1(i2).q4(vgcVar.users, false);
                                    kq7.w1(i2).j4(vgcVar.chats, false);
                                    at7.b0(i2).r1(vgcVar.users, vgcVar.chats, true, true);
                                    e38.f(i2).k(128, new Object[0]);
                                    l71Var2.f();
                                } else {
                                    mk4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                l71Var2.c = false;
                                l71Var2.d = true;
                                return;
                        }
                    }
                });
                return;
        }
    }
}
