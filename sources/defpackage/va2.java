package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class va2 implements RequestDelegate {
    public final byte a;
    public final jb2 b;

    public va2(jb2 jb2Var, byte b) {
        this.a = b;
        this.b = jb2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final jb2 jb2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ol.d3(new wa2(jb2Var, (byte) 3));
                    return;
                }
                return;
            case 1:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        jb2 jb2Var2 = jb2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = jb2Var2.g0;
                                jb2Var2.e0 = false;
                                if (tLObject2 != null && jb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        jb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        kb kbVar = new kb(jb2Var2.getParentActivity(), new za2(jb2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        kbVar.a(chat, z);
                                        arrayList.add(kbVar);
                                        jb2Var2.y.addView(kbVar, tye.o(-1, 72));
                                    }
                                    jb2Var2.h0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < jb2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = jb2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                jb2Var2.t0 = false;
                                ol.d3(new wa2(jb2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            case 2:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        jb2 jb2Var2 = jb2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = jb2Var2.g0;
                                jb2Var2.e0 = false;
                                if (tLObject2 != null && jb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        jb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        kb kbVar = new kb(jb2Var2.getParentActivity(), new za2(jb2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        kbVar.a(chat, z);
                                        arrayList.add(kbVar);
                                        jb2Var2.y.addView(kbVar, tye.o(-1, 72));
                                    }
                                    jb2Var2.h0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < jb2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = jb2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                jb2Var2.t0 = false;
                                ol.d3(new wa2(jb2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            default:
                ol.d3(new fz1(jb2Var, tL_error, (byte) 25));
                return;
        }
    }
}
