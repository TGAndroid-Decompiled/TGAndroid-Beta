package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bb2 implements RequestDelegate {
    public final byte a;
    public final nb2 b;

    public bb2(nb2 nb2Var, byte b) {
        this.a = b;
        this.b = nb2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nb2 nb2Var = this.b;
        switch (b) {
            case 0:
                if (emb.d(hqb.boolTrue, tLObject)) {
                    nm.h3(new cb2(nb2Var, (byte) 3));
                    return;
                }
                return;
            case 1:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        nb2 nb2Var2 = nb2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = nb2Var2.j0;
                                nb2Var2.h0 = false;
                                if (tLObject2 != null && nb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        nb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    vad vadVar = (vad) tLObject2;
                                    for (int i2 = 0; i2 < vadVar.chats.size(); i2++) {
                                        lb lbVar = new lb(nb2Var2.getParentActivity(), new fb2(nb2Var2, (byte) 0), false, 0);
                                        tub tubVar = vadVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != vadVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        lbVar.a(tubVar, z);
                                        arrayList.add(lbVar);
                                        nb2Var2.y.addView(lbVar, nqh.o(-1, 72));
                                    }
                                    nb2Var2.q0();
                                    return;
                                }
                                return;
                            default:
                                if (emb.d(hqb.boolTrue, tLObject2)) {
                                    for (int i3 = 0; i3 < nb2Var2.b0.usernames.size(); i3++) {
                                        g1d g1dVar = nb2Var2.b0.usernames.get(i3);
                                        if (g1dVar != null && g1dVar.active && !g1dVar.editable) {
                                            g1dVar.active = false;
                                        }
                                    }
                                }
                                nb2Var2.x0 = false;
                                nm.h3(new cb2(nb2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            case 2:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        nb2 nb2Var2 = nb2Var;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = nb2Var2.j0;
                                nb2Var2.h0 = false;
                                if (tLObject2 != null && nb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        nb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    vad vadVar = (vad) tLObject2;
                                    for (int i2 = 0; i2 < vadVar.chats.size(); i2++) {
                                        lb lbVar = new lb(nb2Var2.getParentActivity(), new fb2(nb2Var2, (byte) 0), false, 0);
                                        tub tubVar = vadVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != vadVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        lbVar.a(tubVar, z);
                                        arrayList.add(lbVar);
                                        nb2Var2.y.addView(lbVar, nqh.o(-1, 72));
                                    }
                                    nb2Var2.q0();
                                    return;
                                }
                                return;
                            default:
                                if (emb.d(hqb.boolTrue, tLObject2)) {
                                    for (int i3 = 0; i3 < nb2Var2.b0.usernames.size(); i3++) {
                                        g1d g1dVar = nb2Var2.b0.usernames.get(i3);
                                        if (g1dVar != null && g1dVar.active && !g1dVar.editable) {
                                            g1dVar.active = false;
                                        }
                                    }
                                }
                                nb2Var2.x0 = false;
                                nm.h3(new cb2(nb2Var2, (byte) 4));
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new az1(nb2Var, tL_error, (byte) 26));
                return;
        }
    }
}
