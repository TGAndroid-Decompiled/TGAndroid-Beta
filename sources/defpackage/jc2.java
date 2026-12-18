package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jc2 implements RequestDelegate {
    public final byte a;
    public final xc2 b;

    public jc2(xc2 xc2Var, byte b) {
        this.a = b;
        this.b = xc2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xc2 xc2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cm.f3(new kc2(xc2Var, (byte) 3));
                    return;
                }
                return;
            case 1:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        xc2 xc2Var2 = xc2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = xc2Var2.j0;
                                xc2Var2.h0 = false;
                                if (tLObject2 != null && xc2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        xc2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(xc2Var2.getParentActivity(), new nc2(xc2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        xc2Var2.y.addView(nbVar, zdf.o(-1, 72));
                                    }
                                    xc2Var2.o0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < xc2Var2.b0.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = xc2Var2.b0.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                xc2Var2.w0 = false;
                                cm.f3(new kc2(xc2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            case 2:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        xc2 xc2Var2 = xc2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = xc2Var2.j0;
                                xc2Var2.h0 = false;
                                if (tLObject2 != null && xc2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        xc2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(xc2Var2.getParentActivity(), new nc2(xc2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        xc2Var2.y.addView(nbVar, zdf.o(-1, 72));
                                    }
                                    xc2Var2.o0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < xc2Var2.b0.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = xc2Var2.b0.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                xc2Var2.w0 = false;
                                cm.f3(new kc2(xc2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            default:
                cm.f3(new e02(xc2Var, tL_error, (byte) 25));
                return;
        }
    }
}
