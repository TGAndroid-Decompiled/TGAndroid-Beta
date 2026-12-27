package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
public final class pc implements jhe {
    public final byte a;
    public final qc b;

    public pc(qc qcVar, byte b) {
        this.a = b;
        this.b = qcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qc qcVar = this.b;
        switch (b) {
            case 0:
                TL_agent.settings settingsVar = (TL_agent.settings) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qcVar.h = -1;
                if (settingsVar != null) {
                    qcVar.e = true;
                    qcVar.a(settingsVar);
                    return;
                }
                return;
            case 1:
                eic eicVar = (eic) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = qcVar.b;
                qcVar.f = -1;
                if (eicVar instanceof fic) {
                    qcVar.g = System.currentTimeMillis();
                    fic ficVar = (fic) eicVar;
                    qcVar.c = ficVar.hash;
                    arrayList.clear();
                    arrayList.addAll(ficVar.providers);
                    qcVar.i();
                    return;
                } else if (eicVar instanceof gic) {
                    qcVar.g = System.currentTimeMillis();
                    return;
                } else {
                    return;
                }
            case 2:
                TL_agent.settings settingsVar2 = (TL_agent.settings) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (settingsVar2 != null) {
                    qcVar.a(settingsVar2);
                    return;
                } else {
                    qcVar.h();
                    return;
                }
            case 3:
                TL_agent.settings settingsVar3 = (TL_agent.settings) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (settingsVar3 != null) {
                    qcVar.a(settingsVar3);
                    return;
                } else {
                    qcVar.h();
                    return;
                }
            case 4:
                TL_agent.settings settingsVar4 = (TL_agent.settings) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (settingsVar4 != null) {
                    qcVar.a(settingsVar4);
                    return;
                }
                return;
            default:
                TL_agent.settings settingsVar5 = (TL_agent.settings) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (settingsVar5 != null) {
                    qcVar.a(settingsVar5);
                    return;
                } else {
                    qcVar.h();
                    return;
                }
        }
    }
}
