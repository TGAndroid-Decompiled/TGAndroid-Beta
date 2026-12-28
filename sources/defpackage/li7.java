package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class li7 {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public final ArrayList e;
    public int f;
    public int g;

    public li7(int i, long j) {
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
            ?? tLMethod = new TLMethod();
            tLMethod.user_id = gj7.w1(i).s1(j);
            if (arrayList.isEmpty()) {
                j2 = 0;
            } else {
                j2 = ((tub) h50.g(1, arrayList)).id;
            }
            tLMethod.max_id = j2;
            if (isEmpty) {
                i2 = 15;
            } else {
                i2 = 30;
            }
            tLMethod.limit = i2;
            int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new lk1(this, r7, isEmpty, (byte) 10));
            this.f = sendRequest;
            int[] iArr = {sendRequest};
        }
    }
}
