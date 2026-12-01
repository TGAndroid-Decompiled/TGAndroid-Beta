package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class dy9 {
    public final int a;
    public boolean b;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean o;
    public final ArrayList c = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final by9 n = new by9(this, (byte) 4);
    public final fl6 p = new fl6();

    public dy9(int i) {
        this.a = i;
        this.b = fg7.s1(i).Y3.getBoolean("savedMessagesUnsupported", true);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            cy9 cy9Var = (cy9) arrayList.get(i);
            if (cy9Var.b) {
                arrayList2.add(Long.valueOf(cy9Var.a));
            }
        }
        return arrayList2;
    }

    public static boolean j(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() == arrayList2.size()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (Objects.equals(arrayList.get(i), arrayList2.get(i))) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean n(ArrayList arrayList, ArrayList arrayList2) {
        if (j(arrayList2, d(arrayList))) {
            return false;
        }
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        while (i < arrayList.size()) {
            cy9 cy9Var = (cy9) arrayList.get(i);
            if (cy9Var.b) {
                cy9Var.b = false;
                arrayList3.add(cy9Var);
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        arrayList.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            cy9 cy9Var2 = (cy9) arrayList.get(i2);
            int indexOf = arrayList2.indexOf(Long.valueOf(cy9Var2.a));
            if (indexOf >= 0) {
                cy9Var2.k = indexOf;
                cy9Var2.b = true;
                arrayList4.add(cy9Var2);
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        Collections.sort(arrayList, new wp7((byte) 17));
        Collections.sort(arrayList4, new wp7((byte) 18));
        arrayList.addAll(0, arrayList4);
        return true;
    }

    public final void a() {
        this.c.clear();
        this.i.clear();
        this.e = false;
        this.g = 0;
        this.h = 0;
        this.f = false;
        this.l = true;
        boolean z = this.o;
        int i = this.a;
        if (!z) {
            this.o = true;
            ui7 a0 = ui7.a0(i);
            a0.a.c(new fq9(this, a0, (byte) 15));
        }
        this.b = true;
        fg7.s1(i).Y3.edit().remove("savedMessagesUnsupported").apply();
    }

    public final void b() {
        this.g = 0;
        this.j.clear();
        this.i.clear();
        this.c.clear();
        k();
    }

    public final int c() {
        if (this.f) {
            return this.j.size();
        }
        if (this.e) {
            return this.g - this.h;
        }
        return this.c.size();
    }

    public final boolean e() {
        if (c() <= 0) {
            return false;
        }
        long e = yfc.h(this.a).e();
        ArrayList arrayList = this.j;
        if (arrayList.size() == 1 && ((cy9) arrayList.get(0)).a == e) {
            return false;
        }
        return true;
    }

    public final void f(long j, phc phcVar) {
        cy9 cy9Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i < arrayList.size()) {
                cy9Var = (cy9) arrayList.get(i);
                if (cy9Var.a == j) {
                    break;
                }
                i++;
            } else {
                cy9Var = null;
                break;
            }
        }
        if (cy9Var != null && cy9Var.e > 0 && cy9Var.i) {
            if (phcVar != null) {
                phcVar.a(Boolean.TRUE);
                return;
            }
            return;
        }
        fl6 fl6Var = this.p;
        ArrayList arrayList2 = (ArrayList) fl6Var.f(j);
        if (arrayList2 != null) {
            if (phcVar != null) {
                arrayList2.add(phcVar);
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        if (phcVar != null) {
            arrayList3.add(phcVar);
        }
        fl6Var.k(j, arrayList3);
        TLRPC.TL_messages_getSavedHistory tL_messages_getSavedHistory = new TLRPC.TL_messages_getSavedHistory();
        int i2 = this.a;
        tL_messages_getSavedHistory.peer = fg7.s1(i2).j1(j);
        tL_messages_getSavedHistory.limit = 1;
        tL_messages_getSavedHistory.hash = 0L;
        tL_messages_getSavedHistory.offset_id = Integer.MAX_VALUE;
        tL_messages_getSavedHistory.offset_date = Integer.MAX_VALUE;
        tL_messages_getSavedHistory.add_offset = -1;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getSavedHistory, new cw2(this, j, (byte) 3));
    }

    public final void g(boolean z) {
        boolean z2;
        cy9 cy9Var;
        long j;
        this.m = z;
        if (!this.d && !this.f && !(z2 = this.k)) {
            boolean z3 = this.l;
            int i = this.a;
            if (!z3) {
                by9 by9Var = new by9(this, (byte) 3);
                if (!z2) {
                    this.k = true;
                    long e = yfc.h(i).e();
                    ui7 a0 = ui7.a0(i);
                    a0.a.c(new m59(this, a0, e, by9Var, (byte) 2));
                }
            } else if (!z) {
                this.d = true;
                TLRPC.TL_messages_getSavedDialogs tL_messages_getSavedDialogs = new TLRPC.TL_messages_getSavedDialogs();
                ArrayList arrayList = this.i;
                if (arrayList.isEmpty()) {
                    cy9Var = null;
                } else {
                    cy9Var = (cy9) m00.g(1, arrayList);
                }
                if (cy9Var != null) {
                    tL_messages_getSavedDialogs.offset_id = cy9Var.c;
                    tL_messages_getSavedDialogs.offset_date = cy9Var.c();
                    tL_messages_getSavedDialogs.offset_peer = fg7.s1(i).j1(cy9Var.a);
                } else {
                    tL_messages_getSavedDialogs.offset_id = Integer.MAX_VALUE;
                    tL_messages_getSavedDialogs.offset_date = 0;
                    tL_messages_getSavedDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                tL_messages_getSavedDialogs.limit = 20;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                ArrayList arrayList3 = this.j;
                arrayList2.addAll(arrayList3.subList(Math.min(size, arrayList3.size()), Math.min(arrayList.size() + tL_messages_getSavedDialogs.limit, arrayList3.size())));
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    cy9 cy9Var2 = (cy9) arrayList2.get(i2);
                    long j2 = tL_messages_getSavedDialogs.hash;
                    if (cy9Var2.b) {
                        j = 1;
                    } else {
                        j = 0;
                    }
                    long r = nv6.r(j2, j);
                    tL_messages_getSavedDialogs.hash = r;
                    long r2 = nv6.r(r, Math.abs(cy9Var2.a));
                    tL_messages_getSavedDialogs.hash = r2;
                    long r3 = nv6.r(r2, cy9Var2.c);
                    tL_messages_getSavedDialogs.hash = r3;
                    tL_messages_getSavedDialogs.hash = nv6.r(r3, cy9Var2.c());
                }
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_getSavedDialogs, new ap7(this, arrayList2, (byte) 20));
            }
        }
    }

    public final void h(TLRPC.Update update) {
        boolean z = false;
        if (update instanceof TL_update.TL_updateSavedDialogPinned) {
            TL_update.TL_updateSavedDialogPinned tL_updateSavedDialogPinned = (TL_update.TL_updateSavedDialogPinned) update;
            TLRPC.DialogPeer dialogPeer = tL_updateSavedDialogPinned.peer;
            if (dialogPeer instanceof TLRPC.TL_dialogPeer) {
                long n = bh3.n(((TLRPC.TL_dialogPeer) dialogPeer).peer);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(n));
                z = m(arrayList, tL_updateSavedDialogPinned.pinned, false);
            }
        } else if (update instanceof TL_update.TL_updatePinnedSavedDialogs) {
            TL_update.TL_updatePinnedSavedDialogs tL_updatePinnedSavedDialogs = (TL_update.TL_updatePinnedSavedDialogs) update;
            ArrayList arrayList2 = new ArrayList(tL_updatePinnedSavedDialogs.order.size());
            for (int i = 0; i < tL_updatePinnedSavedDialogs.order.size(); i++) {
                TLRPC.DialogPeer dialogPeer2 = tL_updatePinnedSavedDialogs.order.get(i);
                if (dialogPeer2 instanceof TLRPC.TL_dialogPeer) {
                    arrayList2.add(Long.valueOf(bh3.n(((TLRPC.TL_dialogPeer) dialogPeer2).peer)));
                }
            }
            boolean n2 = n(this.i, arrayList2);
            boolean n3 = n(this.c, arrayList2);
            if (n2 || n3) {
                z = true;
            }
        }
        if (z) {
            k();
        }
    }

    public final int i(long j) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (((cy9) arrayList.get(i2)).a == j) {
                arrayList.remove(i2);
                i3++;
                i2--;
            }
            i2++;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i4 >= arrayList2.size()) {
                break;
            }
            if (((cy9) arrayList2.get(i4)).a == j) {
                arrayList2.remove(i4);
                i5++;
                i4--;
            }
            i4++;
        }
        while (true) {
            ArrayList arrayList3 = this.c;
            if (i < arrayList3.size()) {
                if (((cy9) arrayList3.get(i)).a == j) {
                    arrayList3.remove(i);
                    i--;
                }
                i++;
            } else {
                return Math.max(i3, i5);
            }
        }
    }

    public final void k() {
        l();
        by9 by9Var = this.n;
        gl.r(by9Var);
        gl.e3(by9Var, 450L);
    }

    public final void l() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.j;
        arrayList3.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            cy9 cy9Var = (cy9) arrayList.get(i);
            if (cy9Var.b && !hashSet.contains(Long.valueOf(cy9Var.a)) && !cy9Var.d()) {
                arrayList3.add(cy9Var);
                hashSet.add(Long.valueOf(cy9Var.a));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                break;
            }
            cy9 cy9Var2 = (cy9) arrayList2.get(i2);
            if (cy9Var2.b && !hashSet.contains(Long.valueOf(cy9Var2.a)) && !cy9Var2.d()) {
                arrayList3.add(cy9Var2);
                hashSet.add(Long.valueOf(cy9Var2.a));
            }
            i2++;
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            cy9 cy9Var3 = (cy9) arrayList2.get(i3);
            if (!hashSet.contains(Long.valueOf(cy9Var3.a)) && !cy9Var3.d()) {
                arrayList4.add(cy9Var3);
                hashSet.add(Long.valueOf(cy9Var3.a));
            }
        }
        if (!this.f) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                cy9 cy9Var4 = (cy9) arrayList.get(i4);
                if (!hashSet.contains(Long.valueOf(cy9Var4.a)) && !cy9Var4.d()) {
                    arrayList4.add(cy9Var4);
                    hashSet.add(Long.valueOf(cy9Var4.a));
                }
            }
        }
        Collections.sort(arrayList4, new wp7((byte) 19));
        arrayList3.addAll(arrayList4);
        int i5 = this.a;
        kr7.f(i5).k(kr7.h3, new Object[0]);
        if (!e() && fg7.s1(i5).Q3) {
            fg7.s1(i5).b5(false);
        }
    }

    public final boolean m(ArrayList arrayList, boolean z, boolean z2) {
        int f;
        ArrayList d = d(this.j);
        ArrayList arrayList2 = new ArrayList(d);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Long l = (Long) arrayList.get(size);
            l.getClass();
            if (z) {
                if (!arrayList2.contains(l)) {
                    arrayList2.add(0, l);
                }
            } else {
                arrayList2.remove(l);
            }
        }
        int i = this.a;
        if (yfc.h(i).p()) {
            f = fg7.s1(i).l4.r2.f();
        } else {
            f = fg7.s1(i).l4.q2.f();
        }
        if (arrayList2.size() <= f && !j(d, arrayList2)) {
            if (z2) {
                o(arrayList2);
                return true;
            }
            boolean n = n(this.i, arrayList2);
            boolean n2 = n(this.c, arrayList2);
            if (n || n2) {
                return true;
            }
        }
        return false;
    }

    public final void o(ArrayList arrayList) {
        boolean n = n(this.i, arrayList);
        boolean n2 = n(this.c, arrayList);
        if (!n && !n2) {
            return;
        }
        TLRPC.TL_messages_reorderPinnedSavedDialogs tL_messages_reorderPinnedSavedDialogs = new TLRPC.TL_messages_reorderPinnedSavedDialogs();
        tL_messages_reorderPinnedSavedDialogs.force = true;
        int i = 0;
        while (true) {
            int size = arrayList.size();
            int i2 = this.a;
            if (i < size) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = fg7.s1(i2).j1(longValue);
                tL_messages_reorderPinnedSavedDialogs.order.add(tL_inputDialogPeer);
                i++;
            } else {
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_reorderPinnedSavedDialogs, null);
                k();
                return;
            }
        }
    }

    public final boolean p(ArrayList arrayList) {
        ArrayList arrayList2;
        fl6 fl6Var;
        boolean z;
        ArrayList arrayList3;
        int i;
        boolean z2;
        int intValue;
        int i2 = 0;
        if (arrayList == null) {
            return false;
        }
        fl6 fl6Var2 = new fl6();
        fl6 fl6Var3 = new fl6();
        int i3 = this.a;
        long e = yfc.h(i3).e();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i4);
            long Q1 = z77.Q1(e, message);
            if (Q1 == e || (message.id >= 0 && (message.send_state == 0 || message.fwd_from == null))) {
                TLRPC.Message message2 = (TLRPC.Message) fl6Var2.f(Q1);
                if (message2 == null || message2.id < message.id) {
                    fl6Var2.k(Q1, message);
                }
                Integer num = (Integer) fl6Var3.f(Q1);
                if (num == null) {
                    intValue = 0;
                } else {
                    intValue = num.intValue();
                }
                fl6Var3.k(Q1, Integer.valueOf(intValue + 1));
            }
        }
        int i5 = 0;
        boolean z3 = false;
        while (i5 < fl6Var2.m()) {
            long j = fl6Var2.j(i5);
            TLRPC.Message message3 = (TLRPC.Message) fl6Var2.n(i5);
            Integer num2 = (Integer) fl6Var3.f(j);
            int i6 = i2;
            while (true) {
                arrayList2 = this.c;
                if (i6 < arrayList2.size()) {
                    cy9 cy9Var = (cy9) arrayList2.get(i6);
                    fl6Var = fl6Var2;
                    if (cy9Var.a == j) {
                        int i7 = cy9Var.c;
                        int i8 = message3.id;
                        if (i7 < i8 || (i8 < 0 && message3.date > cy9Var.c())) {
                            if (cy9Var.c < message3.id) {
                                int i9 = 0;
                                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                    if (((TLRPC.Message) arrayList.get(i10)).id > cy9Var.c) {
                                        i9++;
                                    }
                                }
                                cy9Var.e += i9;
                            }
                            z77 z77Var = new z77(i3, message3, false, false);
                            cy9Var.d = z77Var;
                            cy9Var.c = z77Var.e1();
                            z3 = true;
                        }
                        int i11 = cy9Var.e;
                        if (num2 != null) {
                            i11 = Math.max(num2.intValue(), i11);
                        }
                        num2 = Integer.valueOf(i11);
                        z = true;
                    } else {
                        i6++;
                        fl6Var2 = fl6Var;
                    }
                } else {
                    fl6Var = fl6Var2;
                    z = false;
                    break;
                }
            }
            if (!z) {
                cy9 a = cy9.a(i3, message3);
                if (num2 != null) {
                    a.e = num2.intValue();
                }
                arrayList2.add(a);
                z3 = true;
            }
            int i12 = 0;
            while (true) {
                arrayList3 = this.i;
                if (i12 < arrayList3.size()) {
                    cy9 cy9Var2 = (cy9) arrayList3.get(i12);
                    if (cy9Var2.a == j) {
                        int i13 = cy9Var2.c;
                        int i14 = message3.id;
                        if (i13 >= i14 && (i14 >= 0 || message3.date <= cy9Var2.c())) {
                            i = 0;
                        } else {
                            if (cy9Var2.c < message3.id) {
                                int i15 = 0;
                                for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                    if (((TLRPC.Message) arrayList.get(i16)).id > cy9Var2.c) {
                                        i15++;
                                    }
                                }
                                cy9Var2.e += i15;
                            }
                            i = 0;
                            z77 z77Var2 = new z77(i3, message3, false, false);
                            cy9Var2.d = z77Var2;
                            cy9Var2.c = z77Var2.e1();
                            z3 = true;
                        }
                        int i17 = cy9Var2.e;
                        if (num2 != null) {
                            i17 = Math.max(num2.intValue(), i17);
                        }
                        num2 = Integer.valueOf(i17);
                        z2 = true;
                    } else {
                        i12++;
                    }
                } else {
                    i = 0;
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                cy9 a2 = cy9.a(i3, message3);
                if (num2 != null) {
                    a2.e = num2.intValue();
                }
                arrayList3.add(a2);
                z3 = true;
            }
            i5++;
            i2 = i;
            fl6Var2 = fl6Var;
        }
        return z3;
    }

    public final boolean q(int i, long j, boolean z) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i2 >= arrayList.size()) {
                break;
            }
            cy9 cy9Var = (cy9) arrayList.get(i2);
            if (cy9Var.a == j) {
                if (cy9Var.e != i || (!cy9Var.i && z)) {
                    cy9Var.e = i;
                    cy9Var.i = true;
                    return true;
                }
            } else {
                i2++;
            }
        }
        return false;
    }
}
