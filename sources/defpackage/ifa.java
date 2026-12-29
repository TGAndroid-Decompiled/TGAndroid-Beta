package defpackage;

import java.util.ArrayList;
public final class ifa implements Runnable {
    public final byte a;
    public final oha b;
    public final wyc c;
    public final long d;

    public ifa(oha ohaVar, wyc wycVar, long j, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = wycVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        wyc wycVar = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(wycVar.message.id));
                ohaVar.getMessagesStorage().k2(-j, arrayList, true, -1, 0, false, null);
                return;
            default:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(wycVar.message.id));
                ohaVar.getMessagesStorage().k2(-j, arrayList2, true, -1, 0, false, null);
                return;
        }
    }
}
