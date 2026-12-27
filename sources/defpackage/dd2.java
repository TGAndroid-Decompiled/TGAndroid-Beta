package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dd2 implements RequestDelegate {
    public final byte a;
    public final qd2 b;

    public dd2(qd2 qd2Var, byte b) {
        this.a = b;
        this.b = qd2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qd2 qd2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    an.h3(new ed2(qd2Var, (byte) 3));
                    return;
                }
                return;
            case 1:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        qd2 qd2Var2 = qd2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = qd2Var2.j0;
                                qd2Var2.h0 = false;
                                if (tLObject2 != null && qd2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        qd2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    hlc hlcVar = (hlc) tLObject2;
                                    for (int i2 = 0; i2 < hlcVar.chats.size(); i2++) {
                                        nb nbVar = new nb(qd2Var2.getParentActivity(), new hd2(qd2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = hlcVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != hlcVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        qd2Var2.y.addView(nbVar, tzg.o(-1, 72));
                                    }
                                    qd2Var2.q0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < qd2Var2.b0.usernames.size(); i3++) {
                                        cgc cgcVar = qd2Var2.b0.usernames.get(i3);
                                        if (cgcVar != null && cgcVar.active && !cgcVar.editable) {
                                            cgcVar.active = false;
                                        }
                                    }
                                }
                                qd2Var2.x0 = false;
                                an.h3(new ed2(qd2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            case 2:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        qd2 qd2Var2 = qd2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = qd2Var2.j0;
                                qd2Var2.h0 = false;
                                if (tLObject2 != null && qd2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        qd2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    hlc hlcVar = (hlc) tLObject2;
                                    for (int i2 = 0; i2 < hlcVar.chats.size(); i2++) {
                                        nb nbVar = new nb(qd2Var2.getParentActivity(), new hd2(qd2Var2, (byte) 0), false, 0);
                                        TLRPC.Chat chat = hlcVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != hlcVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        qd2Var2.y.addView(nbVar, tzg.o(-1, 72));
                                    }
                                    qd2Var2.q0();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < qd2Var2.b0.usernames.size(); i3++) {
                                        cgc cgcVar = qd2Var2.b0.usernames.get(i3);
                                        if (cgcVar != null && cgcVar.active && !cgcVar.editable) {
                                            cgcVar.active = false;
                                        }
                                    }
                                }
                                qd2Var2.x0 = false;
                                an.h3(new ed2(qd2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new v02(qd2Var, tL_error, (byte) 26));
                return;
        }
    }
}
