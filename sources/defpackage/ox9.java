package defpackage;

import java.util.ArrayList;
public final class ox9 {
    public long a;
    public boolean b;
    public int c;
    public z77 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static ox9 a(int i, fac facVar) {
        ?? obj = new Object();
        obj.a = z77.Y1(zhf.h(i).e(), facVar);
        obj.b = false;
        obj.c = facVar.id;
        obj.d = new z77(i, facVar, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return obj;
    }

    public static ox9 b(int i, atc atcVar, ArrayList arrayList) {
        fac facVar;
        ?? obj = new Object();
        obj.a = nth.n(atcVar.peer);
        obj.b = atcVar.pinned;
        obj.c = atcVar.top_message;
        obj.f = atcVar.unread_count;
        obj.g = atcVar.read_inbox_max_id;
        obj.h = atcVar.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                facVar = (fac) arrayList.get(i2);
                if (obj.c == facVar.id) {
                    break;
                }
                i2++;
            } else {
                facVar = null;
                break;
            }
        }
        fac facVar2 = facVar;
        if (facVar2 != null) {
            obj.d = new z77(i, facVar2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return obj;
    }

    public final int c() {
        fac facVar;
        z77 z77Var = this.d;
        if (z77Var != null && (facVar = z77Var.k) != null) {
            if ((facVar.flags & 32768) != 0) {
                return facVar.edit_date;
            }
            return facVar.date;
        }
        return this.j;
    }

    public final boolean d() {
        fac facVar;
        z77 z77Var = this.d;
        if (z77Var != null && (facVar = z77Var.k) != null && (facVar.action instanceof bcc)) {
            return true;
        }
        return false;
    }
}
