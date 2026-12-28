package defpackage;

import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g19 {
    public final int a;
    public boolean b;
    public boolean c;
    public int e;
    public long f;
    public int g;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public g19(int i) {
        this.a = i;
    }

    public final void a() {
        int i = 0;
        this.b = false;
        this.c = true;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        arrayList.clear();
    }

    public final void b(rzc rzcVar) {
        ArrayList arrayList = this.d;
        if (rzcVar != null && (rzcVar.flags2 & 64) != 0) {
            long j = rzcVar.personal_channel_id;
            int i = rzcVar.personal_channel_message;
            if (this.c || this.b) {
                if (this.f == j && this.g == i) {
                    return;
                }
                this.c = false;
                arrayList.clear();
            }
            int i2 = this.e + 1;
            this.e = i2;
            this.b = true;
            this.f = j;
            this.g = i;
            int i3 = this.a;
            long e = b6f.h(i3).e();
            xl7 b0 = xl7.b0(i3);
            b0.a.b(new ag7(this, i, b0, j, e, i2));
            return;
        }
        this.e++;
        this.c = true;
        arrayList.clear();
        a();
    }

    public final void c(TLObject tLObject, xl7 xl7Var, long j, int i, ArrayList arrayList) {
        if (tLObject instanceof pcd) {
            pcd pcdVar = (pcd) tLObject;
            int i2 = this.a;
            gj7.w1(i2).q4(pcdVar.users, false);
            gj7.w1(i2).j4(pcdVar.chats, false);
            xl7Var.r1(pcdVar.users, pcdVar.chats, true, true);
            xl7Var.m1(3, 0, 0, -j, 0L, pcdVar, false);
            if (i == this.e && !pcdVar.messages.isEmpty()) {
                ArrayList arrayList2 = this.d;
                arrayList2.clear();
                Collections.sort(arrayList, Comparator$CC.comparingInt(new tn((byte) 10)));
                TLRPC.Message message = (TLRPC.Message) h50.g(1, pcdVar.messages);
                long j2 = message.grouped_id;
                if (j2 != 0) {
                    ArrayList<TLRPC.Message> arrayList3 = pcdVar.messages;
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TLRPC.Message message2 = arrayList3.get(i3);
                        i3++;
                        TLRPC.Message message3 = message2;
                        if (message3.grouped_id == j2) {
                            arrayList2.add(new xa7(i2, message3, false, true));
                        }
                    }
                } else {
                    arrayList2.add(new xa7(i2, message, false, true));
                }
                if (!arrayList2.isEmpty()) {
                    a();
                }
            }
        } else if (i != this.e) {
        } else {
            a();
        }
    }

    public final void d(int i, int i2, long j, xl7 xl7Var, ArrayList arrayList) {
        if (i != this.e) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        int i3 = this.a;
        if (!isEmpty) {
            ArrayList arrayList2 = this.d;
            arrayList2.clear();
            Collections.sort(arrayList, Comparator$CC.comparingInt(new tn((byte) 9)));
            TLRPC.Message message = (TLRPC.Message) arrayList.get(arrayList.size() - 1);
            long j2 = message.grouped_id;
            if (j2 != 0) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    TLRPC.Message message2 = (TLRPC.Message) obj;
                    if (message2.grouped_id == j2) {
                        arrayList2.add(new xa7(i3, message2, false, true));
                    }
                }
            } else {
                arrayList2.add(new xa7(i3, message, false, true));
            }
            if (!arrayList2.isEmpty()) {
                a();
                return;
            }
        }
        xqd xqdVar = new xqd();
        xqdVar.channel = gj7.w1(i3).j1(j);
        for (int i5 = 10; i5 >= 0; i5--) {
            int i6 = i2 - i5;
            if (i6 >= 0) {
                xqdVar.id.add(gj7.l1(i6));
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(xqdVar, new sf7(this, xl7Var, j, i, arrayList));
    }
}
