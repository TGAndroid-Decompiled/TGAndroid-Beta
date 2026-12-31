package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class k76 implements RequestDelegate {
    public final byte a;
    public final z76 b;

    public k76(z76 z76Var, byte b) {
        this.a = b;
        this.b = z76Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        String G;
        byte b = this.a;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new b36(z76Var, tLObject, (byte) 11));
                return;
            case 1:
                if (loa.d(flb.boolTrue, tLObject)) {
                    pm.h3(z76Var.B2);
                    return;
                }
                return;
            default:
                if (jxbVar == null) {
                    knd kndVar = (knd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(kndVar.chats.size(), kndVar.dates.size());
                    int i = 0;
                    while (true) {
                        z76 z76Var2 = this.b;
                        if (i < min) {
                            iqb iqbVar = kndVar.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(z76Var2.a).getCurrentTime() - kndVar.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = rf6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = rf6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = rf6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (gd2.n0(iqbVar)) {
                                arrayList.add(rf6.a0("InactiveChatSignature", null, 2131748853, rf6.G(iqbVar.participants_count, "Members", new Object[0]), G));
                            } else if (gd2.T(iqbVar)) {
                                arrayList.add(rf6.a0("InactiveChannelSignature", null, 2131748854, G));
                            } else {
                                arrayList.add(rf6.a0("InactiveChatSignature", null, 2131748853, rf6.G(iqbVar.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            pm.h3(new l76(z76Var2, arrayList, min, kndVar, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
