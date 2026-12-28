package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r1a {
    public long a;
    public boolean b;
    public int c;
    public xa7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static r1a a(int i, TLRPC.Message message) {
        ?? obj = new Object();
        obj.a = xa7.Y1(b6f.h(i).e(), message);
        obj.b = false;
        obj.c = message.id;
        obj.d = new xa7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return obj;
    }

    public static r1a b(int i, zlc zlcVar, ArrayList arrayList) {
        TLRPC.Message message;
        ?? obj = new Object();
        obj.a = fj3.n(zlcVar.peer);
        obj.b = zlcVar.pinned;
        obj.c = zlcVar.top_message;
        obj.f = zlcVar.unread_count;
        obj.g = zlcVar.read_inbox_max_id;
        obj.h = zlcVar.read_outbox_max_id;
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
            obj.d = new xa7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return obj;
    }

    public final int c() {
        TLRPC.Message message;
        xa7 xa7Var = this.d;
        if (xa7Var != null && (message = xa7Var.k) != null) {
            if ((message.flags & 32768) != 0) {
                return message.edit_date;
            }
            return message.date;
        }
        return this.j;
    }

    public final boolean d() {
        TLRPC.Message message;
        xa7 xa7Var = this.d;
        if (xa7Var != null && (message = xa7Var.k) != null && (message.action instanceof ycc)) {
            return true;
        }
        return false;
    }
}
