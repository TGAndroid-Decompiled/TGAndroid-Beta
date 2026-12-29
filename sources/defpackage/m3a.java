package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class m3a {
    public long a;
    public boolean b;
    public int c;
    public dc7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static m3a a(int i, TLRPC.Message message) {
        ?? obj = new Object();
        obj.a = dc7.Y1(t9f.h(i).e(), message);
        obj.b = false;
        obj.c = message.id;
        obj.d = new dc7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return obj;
    }

    public static m3a b(int i, roc rocVar, ArrayList arrayList) {
        TLRPC.Message message;
        ?? obj = new Object();
        obj.a = gj3.n(rocVar.peer);
        obj.b = rocVar.pinned;
        obj.c = rocVar.top_message;
        obj.f = rocVar.unread_count;
        obj.g = rocVar.read_inbox_max_id;
        obj.h = rocVar.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                message = (TLRPC.Message) arrayList.get(i2);
                if (obj.c == message.id) {
                    break;
                }
                i2++;
            } else {
                message = null;
                break;
            }
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            obj.d = new dc7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return obj;
    }

    public final int c() {
        TLRPC.Message message;
        dc7 dc7Var = this.d;
        if (dc7Var != null && (message = dc7Var.k) != null) {
            if ((message.flags & 32768) != 0) {
                return message.edit_date;
            }
            return message.date;
        }
        return this.j;
    }

    public final boolean d() {
        TLRPC.Message message;
        dc7 dc7Var = this.d;
        if (dc7Var != null && (message = dc7Var.k) != null && (message.action instanceof qfc)) {
            return true;
        }
        return false;
    }
}
