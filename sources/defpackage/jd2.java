package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jd2 implements RequestDelegate {
    public final byte a;
    public final xd2 b;

    public jd2(xd2 xd2Var, byte b) {
        this.a = b;
        this.b = xd2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xd2 xd2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cn.g3(new kd2(xd2Var, (byte) 3));
                    return;
                }
                return;
            case 1:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        xd2 xd2Var2 = xd2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = xd2Var2.j0;
                                xd2Var2.h0 = false;
                                if (tLObject2 != null && xd2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        xd2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(xd2Var2.getParentActivity(), new nd2(xd2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        xd2Var2.y.addView(nbVar, eff.o(-1, 72));
                                    }
                                    xd2Var2.p0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < xd2Var2.b0.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = xd2Var2.b0.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                xd2Var2.x0 = false;
                                cn.g3(new kd2(xd2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            case 2:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        xd2 xd2Var2 = xd2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = xd2Var2.j0;
                                xd2Var2.h0 = false;
                                if (tLObject2 != null && xd2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        xd2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(xd2Var2.getParentActivity(), new nd2(xd2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        xd2Var2.y.addView(nbVar, eff.o(-1, 72));
                                    }
                                    xd2Var2.p0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < xd2Var2.b0.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = xd2Var2.b0.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                xd2Var2.x0 = false;
                                cn.g3(new kd2(xd2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new a12(xd2Var, tL_error, (byte) 26));
                return;
        }
    }
}
