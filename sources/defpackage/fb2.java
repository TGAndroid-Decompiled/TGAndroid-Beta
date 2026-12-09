package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fb2 implements RequestDelegate {
    public final byte a;
    public final tb2 b;

    public fb2(tb2 tb2Var, byte b) {
        this.a = b;
        this.b = tb2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final tb2 tb2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.f3(new gb2(tb2Var, (byte) 3));
                    return;
                }
                return;
            case 1:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        tb2 tb2Var2 = tb2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = tb2Var2.g0;
                                tb2Var2.e0 = false;
                                if (tLObject2 != null && tb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        tb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(tb2Var2.getParentActivity(), new jb2(tb2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        tb2Var2.y.addView(nbVar, k1f.o(-1, 72));
                                    }
                                    tb2Var2.h0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < tb2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = tb2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                tb2Var2.t0 = false;
                                bm.f3(new gb2(tb2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            case 2:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        tb2 tb2Var2 = tb2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = tb2Var2.g0;
                                tb2Var2.e0 = false;
                                if (tLObject2 != null && tb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        tb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(tb2Var2.getParentActivity(), new jb2(tb2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        tb2Var2.y.addView(nbVar, k1f.o(-1, 72));
                                    }
                                    tb2Var2.h0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < tb2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = tb2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                tb2Var2.t0 = false;
                                bm.f3(new gb2(tb2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            default:
                bm.f3(new kz1(tb2Var, tL_error, (byte) 26));
                return;
        }
    }
}
