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
public final class qaa {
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
    public final oaa n = new oaa(this, (byte) 4);
    public final jv6 p = new jv6();

    public qaa(int i) {
        this.a = i;
        this.b = cq7.w1(i).d4.getBoolean("savedMessagesUnsupported", true);
    }

    public static ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            paa paaVar = (paa) arrayList.get(i);
            if (paaVar.b) {
                arrayList2.add(Long.valueOf(paaVar.a));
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
            paa paaVar = (paa) arrayList.get(i);
            if (paaVar.b) {
                paaVar.b = false;
                arrayList3.add(paaVar);
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        arrayList.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            paa paaVar2 = (paa) arrayList.get(i2);
            int indexOf = arrayList2.indexOf(Long.valueOf(paaVar2.a));
            if (indexOf >= 0) {
                paaVar2.k = indexOf;
                paaVar2.b = true;
                arrayList4.add(paaVar2);
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        Collections.sort(arrayList, new iv7((byte) 25));
        Collections.sort(arrayList4, new iv7((byte) 26));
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
            qs7 a0 = qs7.a0(i);
            a0.a.b(new qy9(this, a0, (byte) 18));
        }
        this.b = true;
        cq7.w1(i).d4.edit().remove("savedMessagesUnsupported").apply();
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
        long e = yuc.h(this.a).e();
        ArrayList arrayList = this.j;
        if (arrayList.size() == 1 && ((paa) arrayList.get(0)).a == e) {
            return false;
        }
        return true;
    }

    public final void f(long j, cxc cxcVar) {
        paa paaVar;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j;
            if (i < arrayList.size()) {
                paaVar = (paa) arrayList.get(i);
                if (paaVar.a == j) {
                    break;
                }
                i++;
            } else {
                paaVar = null;
                break;
            }
        }
        if (paaVar != null && paaVar.e > 0 && paaVar.i) {
            if (cxcVar != null) {
                cxcVar.a(Boolean.TRUE);
                return;
            }
            return;
        }
        jv6 jv6Var = this.p;
        ArrayList arrayList2 = (ArrayList) jv6Var.f(j);
        if (arrayList2 != null) {
            if (cxcVar != null) {
                arrayList2.add(cxcVar);
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        if (cxcVar != null) {
            arrayList3.add(cxcVar);
        }
        jv6Var.k(j, arrayList3);
        TLMethod_messages_getSavedHistory tLMethod_messages_getSavedHistory = new TLMethod_messages_getSavedHistory();
        int i2 = this.a;
        tLMethod_messages_getSavedHistory.peer = cq7.w1(i2).n1(j);
        tLMethod_messages_getSavedHistory.limit = 1;
        tLMethod_messages_getSavedHistory.hash = 0L;
        tLMethod_messages_getSavedHistory.offset_id = Integer.MAX_VALUE;
        tLMethod_messages_getSavedHistory.offset_date = Integer.MAX_VALUE;
        tLMethod_messages_getSavedHistory.add_offset = -1;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_getSavedHistory, new vz2(this, j, (byte) 3));
    }

    public final void g(boolean z) {
        boolean z2;
        paa paaVar;
        long j;
        this.m = z;
        if (!this.d && !this.f && !(z2 = this.k)) {
            boolean z3 = this.l;
            int i = this.a;
            if (!z3) {
                oaa oaaVar = new oaa(this, (byte) 3);
                if (!z2) {
                    this.k = true;
                    long e = yuc.h(i).e();
                    qs7 a0 = qs7.a0(i);
                    a0.a.b(new th9(this, a0, e, oaaVar, (byte) 2));
                }
            } else if (!z) {
                this.d = true;
                TLMethod_messages_getSavedDialogs tLMethod_messages_getSavedDialogs = new TLMethod_messages_getSavedDialogs();
                ArrayList arrayList = this.i;
                if (arrayList.isEmpty()) {
                    paaVar = null;
                } else {
                    paaVar = (paa) y50.g(1, arrayList);
                }
                if (paaVar != null) {
                    tLMethod_messages_getSavedDialogs.offset_id = paaVar.c;
                    tLMethod_messages_getSavedDialogs.offset_date = paaVar.c();
                    tLMethod_messages_getSavedDialogs.offset_peer = cq7.w1(i).n1(paaVar.a);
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
                    paa paaVar2 = (paa) arrayList2.get(i2);
                    long j2 = tLMethod_messages_getSavedDialogs.hash;
                    if (paaVar2.b) {
                        j = 1;
                    } else {
                        j = 0;
                    }
                    long s = i57.s(j2, j);
                    tLMethod_messages_getSavedDialogs.hash = s;
                    long s2 = i57.s(s, Math.abs(paaVar2.a));
                    tLMethod_messages_getSavedDialogs.hash = s2;
                    long s3 = i57.s(s2, paaVar2.c);
                    tLMethod_messages_getSavedDialogs.hash = s3;
                    tLMethod_messages_getSavedDialogs.hash = i57.s(s3, paaVar2.c());
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getSavedDialogs, new ao7(this, arrayList2, (byte) 21));
            }
        }
    }

    public final void h(TLRPC.Update update) {
        boolean z = false;
        if (update instanceof TL_update.TL_updateSavedDialogPinned) {
            TL_update.TL_updateSavedDialogPinned tL_updateSavedDialogPinned = (TL_update.TL_updateSavedDialogPinned) update;
            TLRPC.DialogPeer dialogPeer = tL_updateSavedDialogPinned.peer;
            if (dialogPeer instanceof TLRPC.TL_dialogPeer) {
                long n = im3.n(((TLRPC.TL_dialogPeer) dialogPeer).peer);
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
                    arrayList2.add(Long.valueOf(im3.n(((TLRPC.TL_dialogPeer) dialogPeer2).peer)));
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
            if (((paa) arrayList.get(i2)).a == j) {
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
            if (((paa) arrayList2.get(i4)).a == j) {
                arrayList2.remove(i4);
                i5++;
                i4--;
            }
            i4++;
        }
        while (true) {
            ArrayList arrayList3 = this.c;
            if (i < arrayList3.size()) {
                if (((paa) arrayList3.get(i)).a == j) {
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
        oaa oaaVar = this.n;
        cn.r(oaaVar);
        cn.h3(oaaVar, 450L);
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
            paa paaVar = (paa) arrayList.get(i);
            if (paaVar.b && !hashSet.contains(Long.valueOf(paaVar.a)) && !paaVar.d()) {
                arrayList3.add(paaVar);
                hashSet.add(Long.valueOf(paaVar.a));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.i;
            if (i2 >= arrayList2.size()) {
                break;
            }
            paa paaVar2 = (paa) arrayList2.get(i2);
            if (paaVar2.b && !hashSet.contains(Long.valueOf(paaVar2.a)) && !paaVar2.d()) {
                arrayList3.add(paaVar2);
                hashSet.add(Long.valueOf(paaVar2.a));
            }
            i2++;
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            paa paaVar3 = (paa) arrayList2.get(i3);
            if (!hashSet.contains(Long.valueOf(paaVar3.a)) && !paaVar3.d()) {
                arrayList4.add(paaVar3);
                hashSet.add(Long.valueOf(paaVar3.a));
            }
        }
        if (!this.f) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                paa paaVar4 = (paa) arrayList.get(i4);
                if (!hashSet.contains(Long.valueOf(paaVar4.a)) && !paaVar4.d()) {
                    arrayList4.add(paaVar4);
                    hashSet.add(Long.valueOf(paaVar4.a));
                }
            }
        }
        Collections.sort(arrayList4, new iv7((byte) 27));
        arrayList3.addAll(arrayList4);
        int i5 = this.a;
        v28.f(i5).k(v28.m3, new Object[0]);
        if (!e() && cq7.w1(i5).V3) {
            cq7.w1(i5).h5(false);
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
        if (yuc.h(i).p()) {
            f = cq7.w1(i).r4.x2.f();
        } else {
            f = cq7.w1(i).r4.w2.f();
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
                tL_inputDialogPeer.peer = cq7.w1(i2).n1(longValue);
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
        jv6 jv6Var;
        boolean z;
        ArrayList arrayList3;
        int i;
        boolean z2;
        int intValue;
        int i2 = 0;
        if (arrayList == null) {
            return false;
        }
        jv6 jv6Var2 = new jv6();
        jv6 jv6Var3 = new jv6();
        int i3 = this.a;
        long e = yuc.h(i3).e();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i4);
            long X1 = qh7.X1(e, message);
            if (X1 == e || (message.id >= 0 && (message.send_state == 0 || message.fwd_from == null))) {
                TLRPC.Message message2 = (TLRPC.Message) jv6Var2.f(X1);
                if (message2 == null || message2.id < message.id) {
                    jv6Var2.k(X1, message);
                }
                Integer num = (Integer) jv6Var3.f(X1);
                if (num == null) {
                    intValue = 0;
                } else {
                    intValue = num.intValue();
                }
                jv6Var3.k(X1, Integer.valueOf(intValue + 1));
            }
        }
        int i5 = 0;
        boolean z3 = false;
        while (i5 < jv6Var2.m()) {
            long j = jv6Var2.j(i5);
            TLRPC.Message message3 = (TLRPC.Message) jv6Var2.n(i5);
            Integer num2 = (Integer) jv6Var3.f(j);
            int i6 = i2;
            while (true) {
                arrayList2 = this.c;
                if (i6 < arrayList2.size()) {
                    paa paaVar = (paa) arrayList2.get(i6);
                    jv6Var = jv6Var2;
                    if (paaVar.a == j) {
                        int i7 = paaVar.c;
                        int i8 = message3.id;
                        if (i7 < i8 || (i8 < 0 && message3.date > paaVar.c())) {
                            if (paaVar.c < message3.id) {
                                int i9 = 0;
                                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                    if (((TLRPC.Message) arrayList.get(i10)).id > paaVar.c) {
                                        i9++;
                                    }
                                }
                                paaVar.e += i9;
                            }
                            qh7 qh7Var = new qh7(i3, message3, false, false);
                            paaVar.d = qh7Var;
                            paaVar.c = qh7Var.i1();
                            z3 = true;
                        }
                        int i11 = paaVar.e;
                        if (num2 != null) {
                            i11 = Math.max(num2.intValue(), i11);
                        }
                        num2 = Integer.valueOf(i11);
                        z = true;
                    } else {
                        i6++;
                        jv6Var2 = jv6Var;
                    }
                } else {
                    jv6Var = jv6Var2;
                    z = false;
                    break;
                }
            }
            if (!z) {
                paa a = paa.a(i3, message3);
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
                    paa paaVar2 = (paa) arrayList3.get(i12);
                    if (paaVar2.a == j) {
                        int i13 = paaVar2.c;
                        int i14 = message3.id;
                        if (i13 >= i14 && (i14 >= 0 || message3.date <= paaVar2.c())) {
                            i = 0;
                        } else {
                            if (paaVar2.c < message3.id) {
                                int i15 = 0;
                                for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                    if (((TLRPC.Message) arrayList.get(i16)).id > paaVar2.c) {
                                        i15++;
                                    }
                                }
                                paaVar2.e += i15;
                            }
                            i = 0;
                            qh7 qh7Var2 = new qh7(i3, message3, false, false);
                            paaVar2.d = qh7Var2;
                            paaVar2.c = qh7Var2.i1();
                            z3 = true;
                        }
                        int i17 = paaVar2.e;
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
                paa a2 = paa.a(i3, message3);
                if (num2 != null) {
                    a2.e = num2.intValue();
                }
                arrayList3.add(a2);
                z3 = true;
            }
            i5++;
            i2 = i;
            jv6Var2 = jv6Var;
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
            paa paaVar = (paa) arrayList.get(i2);
            if (paaVar.a == j) {
                if (paaVar.e != i || (!paaVar.i && z)) {
                    paaVar.e = i;
                    paaVar.i = true;
                    return true;
                }
            } else {
                i2++;
            }
        }
        return false;
    }
}
