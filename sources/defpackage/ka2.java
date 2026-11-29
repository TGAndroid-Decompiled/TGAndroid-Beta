package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ka2 implements RequestDelegate {
    public final byte a;
    public final ya2 b;

    public ka2(ya2 ya2Var, byte b) {
        this.a = b;
        this.b = ya2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ya2 ya2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    hm.c3(new la2(ya2Var, (byte) 3));
                    return;
                }
                return;
            case 1:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ya2 ya2Var2 = ya2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = ya2Var2.g0;
                                ya2Var2.e0 = false;
                                if (tLObject2 != null && ya2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ya2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        kb kbVar = new kb(ya2Var2.getParentActivity(), new oa2(ya2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        kbVar.a(chat, z);
                                        arrayList.add(kbVar);
                                        ya2Var2.y.addView(kbVar, dve.o(-1, 72));
                                    }
                                    ya2Var2.h0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < ya2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = ya2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                ya2Var2.t0 = false;
                                hm.c3(new la2(ya2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            case 2:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ya2 ya2Var2 = ya2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = ya2Var2.g0;
                                ya2Var2.e0 = false;
                                if (tLObject2 != null && ya2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ya2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        kb kbVar = new kb(ya2Var2.getParentActivity(), new oa2(ya2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        kbVar.a(chat, z);
                                        arrayList.add(kbVar);
                                        ya2Var2.y.addView(kbVar, dve.o(-1, 72));
                                    }
                                    ya2Var2.h0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < ya2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = ya2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                ya2Var2.t0 = false;
                                hm.c3(new la2(ya2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            default:
                hm.c3(new zy1(ya2Var, tL_error, (byte) 27));
                return;
        }
    }
}
