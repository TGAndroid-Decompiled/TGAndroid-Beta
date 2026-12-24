package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kd2 implements RequestDelegate {
    public final byte a;
    public final yd2 b;

    public kd2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cn.g3(new ld2(yd2Var, (byte) 3));
                    return;
                }
                return;
            case 1:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        yd2 yd2Var2 = yd2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = yd2Var2.j0;
                                yd2Var2.h0 = false;
                                if (tLObject2 != null && yd2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        yd2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(yd2Var2.getParentActivity(), new od2(yd2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        yd2Var2.y.addView(nbVar, mgf.o(-1, 72));
                                    }
                                    yd2Var2.p0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < yd2Var2.b0.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = yd2Var2.b0.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                yd2Var2.x0 = false;
                                cn.g3(new ld2(yd2Var2, (byte) 4));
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
                        yd2 yd2Var2 = yd2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = yd2Var2.j0;
                                yd2Var2.h0 = false;
                                if (tLObject2 != null && yd2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        yd2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(yd2Var2.getParentActivity(), new od2(yd2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        yd2Var2.y.addView(nbVar, mgf.o(-1, 72));
                                    }
                                    yd2Var2.p0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < yd2Var2.b0.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = yd2Var2.b0.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                yd2Var2.x0 = false;
                                cn.g3(new ld2(yd2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new c12(yd2Var, tL_error, (byte) 26));
                return;
        }
    }
}
