package defpackage;

import java.util.ArrayList;
public final class pda implements Runnable {
    public final byte a;
    public final vfa b;
    public final dwc c;
    public final long d;

    public pda(vfa vfaVar, dwc dwcVar, long j, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = dwcVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        dwc dwcVar = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(dwcVar.message.id));
                vfaVar.getMessagesStorage().j2(-j, arrayList, true, -1, 0, false, null);
                return;
            default:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(dwcVar.message.id));
                vfaVar.getMessagesStorage().j2(-j, arrayList2, true, -1, 0, false, null);
                return;
        }
    }
}
