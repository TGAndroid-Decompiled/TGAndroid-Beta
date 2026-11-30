package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n92 implements RequestDelegate {
    public final byte a;
    public final ba2 b;

    public n92(ba2 ba2Var, byte b) {
        this.a = b;
        this.b = ba2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ba2 ba2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gl.d3(new o92(ba2Var, (byte) 3));
                    return;
                }
                return;
            case 1:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ba2 ba2Var2 = ba2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = ba2Var2.g0;
                                ba2Var2.e0 = false;
                                if (tLObject2 != null && ba2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ba2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        jb jbVar = new jb(ba2Var2.getParentActivity(), new r92(ba2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        jbVar.a(chat, z);
                                        arrayList.add(jbVar);
                                        ba2Var2.y.addView(jbVar, que.o(-1, 72));
                                    }
                                    ba2Var2.f0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < ba2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = ba2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                ba2Var2.t0 = false;
                                gl.d3(new o92(ba2Var2, (byte) 4));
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
                        ba2 ba2Var2 = ba2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = ba2Var2.g0;
                                ba2Var2.e0 = false;
                                if (tLObject2 != null && ba2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ba2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        jb jbVar = new jb(ba2Var2.getParentActivity(), new r92(ba2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        jbVar.a(chat, z);
                                        arrayList.add(jbVar);
                                        ba2Var2.y.addView(jbVar, que.o(-1, 72));
                                    }
                                    ba2Var2.f0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < ba2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = ba2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                ba2Var2.t0 = false;
                                gl.d3(new o92(ba2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new gy1(ba2Var, tL_error, (byte) 26));
                return;
        }
    }
}
