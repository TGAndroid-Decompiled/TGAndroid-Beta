package defpackage;

import java.util.ArrayList;
public final class qna implements Runnable {
    public final byte a;
    public final wpa b;
    public final bdc c;
    public final long d;

    public qna(wpa wpaVar, bdc bdcVar, long j, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = bdcVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        bdc bdcVar = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(bdcVar.message.id));
                wpaVar.getMessagesStorage().j2(-j, arrayList, true, -1, 0, false, null);
                return;
            default:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(bdcVar.message.id));
                wpaVar.getMessagesStorage().j2(-j, arrayList2, true, -1, 0, false, null);
                return;
        }
    }
}
