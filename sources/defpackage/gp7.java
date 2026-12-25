package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getCommonChats;
public final class gp7 {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public final ArrayList e;
    public int f;
    public int g;

    public gp7(int i, long j) {
        long j2;
        int i2;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = -1;
        this.a = i;
        this.b = j;
        if (!this.c && !this.d) {
            boolean isEmpty = arrayList.isEmpty();
            this.c = true;
            TLMethod_messages_getCommonChats tLMethod_messages_getCommonChats = new TLMethod_messages_getCommonChats();
            tLMethod_messages_getCommonChats.user_id = cq7.w1(i).s1(j);
            if (arrayList.isEmpty()) {
                j2 = 0;
            } else {
                j2 = ((TLRPC.Chat) y50.g(1, arrayList)).id;
            }
            tLMethod_messages_getCommonChats.max_id = j2;
            if (isEmpty) {
                i2 = 15;
            } else {
                i2 = 30;
            }
            tLMethod_messages_getCommonChats.limit = i2;
            int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getCommonChats, new am1(this, r7, isEmpty, (byte) 10));
            this.f = sendRequest;
            int[] iArr = {sendRequest};
        }
    }
}
