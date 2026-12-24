package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_getSavedDialogs;
import org.telegram.tlgen.TLMethod_messages_getSavedHistory;
import org.telegram.tlgen.TLMethod_messages_reorderPinnedSavedDialogs;
public final class qba {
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
    public final oba n = new oba(this, (byte) 4);
    public final mv6 p = new mv6();

    public qba(int i) {
        this.a = i;
        this.b = pq7.v1(i).d4.getBoolean("savedMessagesUnsupported", true);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            pba pbaVar = (pba) arrayList.get(i);
            if (pbaVar.b) {
                arrayList2.add(Long.valueOf(pbaVar.a));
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
            pba pbaVar = (pba) arrayList.get(i);
            if (pbaVar.b) {
                pbaVar.b = false;
                arrayList3.add(pbaVar);
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        arrayList.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            pba pbaVar2 = (pba) arrayList.get(i2);
            int indexOf = arrayList2.indexOf(Long.valueOf(pbaVar2.a));
            if (indexOf >= 0) {
                pbaVar2.k = indexOf;
                pbaVar2.b = true;
                arrayList4.add(pbaVar2);
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        Collections.sort(arrayList, new wv7((byte) 25));
        Collections.sort(arrayList4, new wv7((byte) 26));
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
            et7 a0 = et7.a0(i);
            a0.a.b(new hw9(this, a0, (byte) 22));
        }
        this.b = true;
        pq7.v1(i).d4.edit().remove("savedMessagesUnsupported").apply();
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
        long e = hwc.h(this.a).e();
        ArrayList arrayList = this.j;
        if (arrayList.size() == 1 && ((pba) arrayList.get(0)).a == e) {
            return false;
        }
        return true;
    }

    public final void f(long j, kyc kycVar) {
        pba pbaVar;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i < arrayList.size()) {
                pbaVar = (pba) arrayList.get(i);
                if (pbaVar.a == j) {
                    break;
                }
                i++;
            } else {
                pbaVar = null;
                break;
            }
        }
        if (pbaVar != null && pbaVar.e > 0 && pbaVar.i) {
            if (kycVar != null) {
                kycVar.a(Boolean.TRUE);
                return;
            }
            return;
        }
        mv6 mv6Var = this.p;
        ArrayList arrayList2 = (ArrayList) mv6Var.f(j);
        if (arrayList2 != null) {
            if (kycVar != null) {
                arrayList2.add(kycVar);
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        if (kycVar != null) {
            arrayList3.add(kycVar);
        }
        mv6Var.k(j, arrayList3);
        TLMethod_messages_getSavedHistory tLMethod_messages_getSavedHistory = new TLMethod_messages_getSavedHistory();
        int i2 = this.a;
        tLMethod_messages_getSavedHistory.peer = pq7.v1(i2).m1(j);
        tLMethod_messages_getSavedHistory.limit = 1;
        tLMethod_messages_getSavedHistory.hash = 0L;
        tLMethod_messages_getSavedHistory.offset_id = Integer.MAX_VALUE;
        tLMethod_messages_getSavedHistory.offset_date = Integer.MAX_VALUE;
        tLMethod_messages_getSavedHistory.add_offset = -1;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_getSavedHistory, new xz2(this, j, (byte) 3));
    }

    public final void g(boolean z) {
        boolean z2;
        pba pbaVar;
        long j;
        this.m = z;
        if (!this.d && !this.f && !(z2 = this.k)) {
            boolean z3 = this.l;
            int i = this.a;
            if (!z3) {
                oba obaVar = new oba(this, (byte) 3);
                if (!z2) {
                    this.k = true;
                    long e = hwc.h(i).e();
                    et7 a0 = et7.a0(i);
                    a0.a.b(new ti9(this, a0, e, obaVar, (byte) 2));
                }
            } else if (!z) {
                this.d = true;
                TLMethod_messages_getSavedDialogs tLMethod_messages_getSavedDialogs = new TLMethod_messages_getSavedDialogs();
                ArrayList arrayList = this.i;
                if (arrayList.isEmpty()) {
                    pbaVar = null;
                } else {
                    pbaVar = (pba) y50.g(1, arrayList);
                }
                if (pbaVar != null) {
                    tLMethod_messages_getSavedDialogs.offset_id = pbaVar.c;
                    tLMethod_messages_getSavedDialogs.offset_date = pbaVar.c();
                    tLMethod_messages_getSavedDialogs.offset_peer = pq7.v1(i).m1(pbaVar.a);
                } else {
                    tLMethod_messages_getSavedDialogs.offset_id = Integer.MAX_VALUE;
                    tLMethod_messages_getSavedDialogs.offset_date = 0;
                    tLMethod_messages_getSavedDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
                }
                tLMethod_messages_getSavedDialogs.limit = 20;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                ArrayList arrayList3 = this.j;
                arrayList2.addAll(arrayList3.subList(Math.min(size, arrayList3.size()), Math.min(arrayList.size() + tLMethod_messages_getSavedDialogs.limit, arrayList3.size())));
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    pba pbaVar2 = (pba) arrayList2.get(i2);
                    long j2 = tLMethod_messages_getSavedDialogs.hash;
                    if (pbaVar2.b) {
                        j = 1;
                    } else {
                        j = 0;
                    }
                    long s = x57.s(j2, j);
                    tLMethod_messages_getSavedDialogs.hash = s;
                    long s2 = x57.s(s, Math.abs(pbaVar2.a));
                    tLMethod_messages_getSavedDialogs.hash = s2;
                    long s3 = x57.s(s2, pbaVar2.c);
                    tLMethod_messages_getSavedDialogs.hash = s3;
                    tLMethod_messages_getSavedDialogs.hash = x57.s(s3, pbaVar2.c());
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getSavedDialogs, new al7(this, arrayList2, (byte) 22));
            }
        }
    }

    public final void h(TLRPC.Update update) {
        boolean z = false;
        if (update instanceof TL_update.TL_updateSavedDialogPinned) {
            TL_update.TL_updateSavedDialogPinned tL_updateSavedDialogPinned = (TL_update.TL_updateSavedDialogPinned) update;
            TLRPC.DialogPeer dialogPeer = tL_updateSavedDialogPinned.peer;
            if (dialogPeer instanceof TLRPC.TL_dialogPeer) {
                long n = km3.n(((TLRPC.TL_dialogPeer) dialogPeer).peer);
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
                    arrayList2.add(Long.valueOf(km3.n(((TLRPC.TL_dialogPeer) dialogPeer2).peer)));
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
            if (((pba) arrayList.get(i2)).a == j) {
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
            if (((pba) arrayList2.get(i4)).a == j) {
                arrayList2.remove(i4);
                i5++;
                i4--;
            }
            i4++;
        }
        while (true) {
            ArrayList arrayList3 = this.c;
            if (i < arrayList3.size()) {
                if (((pba) arrayList3.get(i)).a == j) {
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
        oba obaVar = this.n;
        cn.r(obaVar);
        cn.h3(obaVar, 450L);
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
            pba pbaVar = (pba) arrayList.get(i);
            if (pbaVar.b && !hashSet.contains(Long.valueOf(pbaVar.a)) && !pbaVar.d()) {
                arrayList3.add(pbaVar);
                hashSet.add(Long.valueOf(pbaVar.a));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                break;
            }
            pba pbaVar2 = (pba) arrayList2.get(i2);
            if (pbaVar2.b && !hashSet.contains(Long.valueOf(pbaVar2.a)) && !pbaVar2.d()) {
                arrayList3.add(pbaVar2);
                hashSet.add(Long.valueOf(pbaVar2.a));
            }
            i2++;
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            pba pbaVar3 = (pba) arrayList2.get(i3);
            if (!hashSet.contains(Long.valueOf(pbaVar3.a)) && !pbaVar3.d()) {
                arrayList4.add(pbaVar3);
                hashSet.add(Long.valueOf(pbaVar3.a));
            }
        }
        if (!this.f) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                pba pbaVar4 = (pba) arrayList.get(i4);
                if (!hashSet.contains(Long.valueOf(pbaVar4.a)) && !pbaVar4.d()) {
                    arrayList4.add(pbaVar4);
                    hashSet.add(Long.valueOf(pbaVar4.a));
                }
            }
        }
        Collections.sort(arrayList4, new wv7((byte) 27));
        arrayList3.addAll(arrayList4);
        int i5 = this.a;
        j38.f(i5).k(j38.m3, new Object[0]);
        if (!e() && pq7.v1(i5).V3) {
            pq7.v1(i5).g5(false);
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
        if (hwc.h(i).p()) {
            f = pq7.v1(i).r4.x2.f();
        } else {
            f = pq7.v1(i).r4.w2.f();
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
        TLMethod_messages_reorderPinnedSavedDialogs tLMethod_messages_reorderPinnedSavedDialogs = new TLMethod_messages_reorderPinnedSavedDialogs();
        tLMethod_messages_reorderPinnedSavedDialogs.force = true;
        int i = 0;
        while (true) {
            int size = arrayList.size();
            int i2 = this.a;
            if (i < size) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                tL_inputDialogPeer.peer = pq7.v1(i2).m1(longValue);
                tLMethod_messages_reorderPinnedSavedDialogs.order.add(tL_inputDialogPeer);
                i++;
            } else {
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_reorderPinnedSavedDialogs, null);
                k();
                return;
            }
        }
    }

    public final boolean p(ArrayList arrayList) {
        ArrayList arrayList2;
        mv6 mv6Var;
        boolean z;
        ArrayList arrayList3;
        int i;
        boolean z2;
        int intValue;
        int i2 = 0;
        if (arrayList == null) {
            return false;
        }
        mv6 mv6Var2 = new mv6();
        mv6 mv6Var3 = new mv6();
        int i3 = this.a;
        long e = hwc.h(i3).e();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i4);
            long X1 = fi7.X1(e, message);
            if (X1 == e || (message.id >= 0 && (message.send_state == 0 || message.fwd_from == null))) {
                TLRPC.Message message2 = (TLRPC.Message) mv6Var2.f(X1);
                if (message2 == null || message2.id < message.id) {
                    mv6Var2.k(X1, message);
                }
                Integer num = (Integer) mv6Var3.f(X1);
                if (num == null) {
                    intValue = 0;
                } else {
                    intValue = num.intValue();
                }
                mv6Var3.k(X1, Integer.valueOf(intValue + 1));
            }
        }
        int i5 = 0;
        boolean z3 = false;
        while (i5 < mv6Var2.m()) {
            long j = mv6Var2.j(i5);
            TLRPC.Message message3 = (TLRPC.Message) mv6Var2.n(i5);
            Integer num2 = (Integer) mv6Var3.f(j);
            int i6 = i2;
            while (true) {
                arrayList2 = this.c;
                if (i6 < arrayList2.size()) {
                    pba pbaVar = (pba) arrayList2.get(i6);
                    mv6Var = mv6Var2;
                    if (pbaVar.a == j) {
                        int i7 = pbaVar.c;
                        int i8 = message3.id;
                        if (i7 < i8 || (i8 < 0 && message3.date > pbaVar.c())) {
                            if (pbaVar.c < message3.id) {
                                int i9 = 0;
                                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                    if (((TLRPC.Message) arrayList.get(i10)).id > pbaVar.c) {
                                        i9++;
                                    }
                                }
                                pbaVar.e += i9;
                            }
                            fi7 fi7Var = new fi7(i3, message3, false, false);
                            pbaVar.d = fi7Var;
                            pbaVar.c = fi7Var.i1();
                            z3 = true;
                        }
                        int i11 = pbaVar.e;
                        if (num2 != null) {
                            i11 = Math.max(num2.intValue(), i11);
                        }
                        num2 = Integer.valueOf(i11);
                        z = true;
                    } else {
                        i6++;
                        mv6Var2 = mv6Var;
                    }
                } else {
                    mv6Var = mv6Var2;
                    z = false;
                    break;
                }
            }
            if (!z) {
                pba a = pba.a(i3, message3);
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
                    pba pbaVar2 = (pba) arrayList3.get(i12);
                    if (pbaVar2.a == j) {
                        int i13 = pbaVar2.c;
                        int i14 = message3.id;
                        if (i13 >= i14 && (i14 >= 0 || message3.date <= pbaVar2.c())) {
                            i = 0;
                        } else {
                            if (pbaVar2.c < message3.id) {
                                int i15 = 0;
                                for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                    if (((TLRPC.Message) arrayList.get(i16)).id > pbaVar2.c) {
                                        i15++;
                                    }
                                }
                                pbaVar2.e += i15;
                            }
                            i = 0;
                            fi7 fi7Var2 = new fi7(i3, message3, false, false);
                            pbaVar2.d = fi7Var2;
                            pbaVar2.c = fi7Var2.i1();
                            z3 = true;
                        }
                        int i17 = pbaVar2.e;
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
                pba a2 = pba.a(i3, message3);
                if (num2 != null) {
                    a2.e = num2.intValue();
                }
                arrayList3.add(a2);
                z3 = true;
            }
            i5++;
            i2 = i;
            mv6Var2 = mv6Var;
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
            pba pbaVar = (pba) arrayList.get(i2);
            if (pbaVar.a == j) {
                if (pbaVar.e != i || (!pbaVar.i && z)) {
                    pbaVar.e = i;
                    pbaVar.i = true;
                    return true;
                }
            } else {
                i2++;
            }
        }
        return false;
    }
}
