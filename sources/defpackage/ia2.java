package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ia2 implements RequestDelegate {
    public final byte a;
    public final wa2 b;

    public ia2(wa2 wa2Var, byte b) {
        this.a = b;
        this.b = wa2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wa2 wa2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gl.d3(new ja2(wa2Var, (byte) 3));
                    return;
                }
                return;
            case 1:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        wa2 wa2Var2 = wa2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = wa2Var2.g0;
                                wa2Var2.e0 = false;
                                if (tLObject2 != null && wa2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        wa2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        jb jbVar = new jb(wa2Var2.getParentActivity(), new ma2(wa2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        jbVar.a(chat, z);
                                        arrayList.add(jbVar);
                                        wa2Var2.y.addView(jbVar, vxe.o(-1, 72));
                                    }
                                    wa2Var2.h0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < wa2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = wa2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                wa2Var2.t0 = false;
                                gl.d3(new ja2(wa2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            case 2:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        wa2 wa2Var2 = wa2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = wa2Var2.g0;
                                wa2Var2.e0 = false;
                                if (tLObject2 != null && wa2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        wa2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        jb jbVar = new jb(wa2Var2.getParentActivity(), new ma2(wa2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        jbVar.a(chat, z);
                                        arrayList.add(jbVar);
                                        wa2Var2.y.addView(jbVar, vxe.o(-1, 72));
                                    }
                                    wa2Var2.h0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < wa2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = wa2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                wa2Var2.t0 = false;
                                gl.d3(new ja2(wa2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new sy1(wa2Var, tL_error, (byte) 25));
                return;
        }
    }
}
