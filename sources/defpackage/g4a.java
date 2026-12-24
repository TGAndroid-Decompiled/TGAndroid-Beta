package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class g4a {
    public long a;
    public boolean b;
    public int c;
    public fc7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static g4a a(int i, TLRPC.Message message) {
        ?? obj = new Object();
        obj.a = fc7.U1(znc.h(i).e(), message);
        obj.b = false;
        obj.c = message.id;
        obj.d = new fc7(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return obj;
    }

    public static g4a b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        ?? obj = new Object();
        obj.a = qi3.n(saveddialog.peer);
        obj.b = saveddialog.pinned;
        obj.c = saveddialog.top_message;
        obj.f = saveddialog.unread_count;
        obj.g = saveddialog.read_inbox_max_id;
        obj.h = saveddialog.read_outbox_max_id;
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
            obj.d = new fc7(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return obj;
    }

    public final int c() {
        TLRPC.Message message;
        fc7 fc7Var = this.d;
        if (fc7Var != null && (message = fc7Var.k) != null) {
            if ((message.flags & 32768) != 0) {
                return message.edit_date;
            }
            return message.date;
        }
        return this.j;
    }

    public final boolean d() {
        TLRPC.Message message;
        fc7 fc7Var = this.d;
        if (fc7Var != null && (message = fc7Var.k) != null && (message.action instanceof TLRPC.TL_messageActionHistoryClear)) {
            return true;
        }
        return false;
    }
}
