package defpackage;

import java.util.ArrayList;
public final class d9a implements Runnable {
    public final byte a;
    public final hba b;
    public final e5d c;
    public final long d;

    public d9a(hba hbaVar, e5d e5dVar, long j, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = e5dVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        e5d e5dVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(e5dVar.message.id));
                hbaVar.getMessagesStorage().k2(-j, arrayList, true, -1, 0, false, null);
                return;
            default:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(e5dVar.message.id));
                hbaVar.getMessagesStorage().k2(-j, arrayList2, true, -1, 0, false, null);
                return;
        }
    }
}
