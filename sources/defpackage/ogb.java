package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_createStarGiftCollection;
import org.telegram.tlgen.TLMethod_payments_getStarGiftCollections;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftCollection;
public final class ogb {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public pgb g;
    public boolean j;
    public boolean k;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap h = new HashMap();
    public int i = -1;

    public ogb(int i, long j) {
        this.a = i;
        this.b = j;
        i();
    }

    public final void a(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        pgb e = e(i);
        int i2 = 0;
        long j = this.b;
        int i3 = this.a;
        if (e != null) {
            e.l.addAll(0, arrayList);
            e.n = arrayList.size() + e.n;
            j38.f(i3).k(j38.M3, Long.valueOf(j), e);
            o(i);
        }
        TLMethod_payments_updateStarGiftCollection tLMethod_payments_updateStarGiftCollection = new TLMethod_payments_updateStarGiftCollection();
        tLMethod_payments_updateStarGiftCollection.peer = pq7.v1(i3).m1(j);
        tLMethod_payments_updateStarGiftCollection.collection_id = i;
        tLMethod_payments_updateStarGiftCollection.flags |= 4;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
            m(savedStarGift, i, true);
            if (savedStarGift.msg_id > 0) {
                TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                tL_inputSavedStarGiftUser.msg_id = savedStarGift.msg_id;
                tLMethod_payments_updateStarGiftCollection.add_stargift.add(tL_inputSavedStarGiftUser);
            } else if (savedStarGift.saved_id != 0) {
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
                tL_inputSavedStarGiftChat.peer = pq7.v1(i3).m1(j);
                tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
                tLMethod_payments_updateStarGiftCollection.add_stargift.add(tL_inputSavedStarGiftChat);
            } else {
                tk4.l("can't convert gift to inputgift to add into the collection");
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_payments_updateStarGiftCollection, new mgb(this, (byte) 1));
    }

    public final void b(kyc kycVar, String str) {
        if (this.k) {
            return;
        }
        this.k = true;
        TL_stars.TL_starGiftCollection tL_starGiftCollection = new TL_stars.TL_starGiftCollection();
        tL_starGiftCollection.collection_id = -1;
        tL_starGiftCollection.title = str;
        this.e.add(tL_starGiftCollection);
        j();
        int i = this.a;
        long j = this.b;
        pgb pgbVar = new pgb(i, j, false);
        pgbVar.c = true;
        pgbVar.d = -1;
        pgbVar.n = 0;
        pgbVar.j = true;
        this.h.put(-1, pgbVar);
        TLMethod_payments_createStarGiftCollection tLMethod_payments_createStarGiftCollection = new TLMethod_payments_createStarGiftCollection();
        tLMethod_payments_createStarGiftCollection.peer = pq7.v1(i).m1(j);
        tLMethod_payments_createStarGiftCollection.title = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_createStarGiftCollection, new ww0(this, tL_starGiftCollection, pgbVar, kycVar, (byte) 25));
    }

    public final TL_stars.TL_starGiftCollection c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 < arrayList.size()) {
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) arrayList.get(i2);
                if (i == tL_starGiftCollection.collection_id) {
                    return tL_starGiftCollection;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final ArrayList d() {
        if (h()) {
            return this.e;
        }
        return this.f;
    }

    public final pgb e(int i) {
        return (pgb) this.h.get(Integer.valueOf(i));
    }

    public final int f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 < arrayList.size()) {
                if (i == ((TL_stars.TL_starGiftCollection) arrayList.get(i2)).collection_id) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void g() {
        if (this.i != -1) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.i, true);
            this.i = -1;
        }
        this.c = false;
        this.d = false;
        if (this.j) {
            i();
        }
    }

    public final boolean h() {
        long j = this.b;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            if (i != 0 && j != hwc.h(i2).e()) {
                return false;
            }
            return true;
        }
        return hh2.w(5, pq7.v1(i2).N0(Long.valueOf(-j)));
    }

    public final void i() {
        if (!this.c && !this.d) {
            this.c = true;
            TLMethod_payments_getStarGiftCollections tLMethod_payments_getStarGiftCollections = new TLMethod_payments_getStarGiftCollections();
            int i = this.a;
            tLMethod_payments_getStarGiftCollections.peer = pq7.v1(i).m1(this.b);
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            long j = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                j = x57.s(j, ((TL_stars.TL_starGiftCollection) obj).hash);
            }
            tLMethod_payments_getStarGiftCollections.hash = j;
            this.i = ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarGiftCollections, new mgb(this, (byte) 0));
        }
    }

    public final void j() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i < arrayList2.size()) {
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) arrayList2.get(i);
                if (tL_starGiftCollection.gifts_count > 0) {
                    arrayList.add(tL_starGiftCollection);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void k(int i, TL_stars.SavedStarGift savedStarGift) {
        char c;
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.add(savedStarGift);
        if (arrayList.isEmpty()) {
            return;
        }
        pgb e = e(i);
        char c2 = 1;
        boolean z2 = false;
        if (e != null) {
            ArrayList arrayList2 = e.l;
            if (!arrayList2.isEmpty()) {
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            break;
                        } else if (ygb.h(savedStarGift2, (TL_stars.SavedStarGift) arrayList.get(i3))) {
                            arrayList2.remove(i2);
                            e.n = Math.max(0, e.n - 1);
                            i2--;
                            break;
                        } else {
                            i3++;
                        }
                    }
                    i2++;
                }
            }
        }
        o(i);
        TLMethod_payments_updateStarGiftCollection tLMethod_payments_updateStarGiftCollection = new TLMethod_payments_updateStarGiftCollection();
        int i4 = this.a;
        pq7 v1 = pq7.v1(i4);
        long j = this.b;
        tLMethod_payments_updateStarGiftCollection.peer = v1.m1(j);
        tLMethod_payments_updateStarGiftCollection.collection_id = i;
        tLMethod_payments_updateStarGiftCollection.flags |= 2;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
            m(savedStarGift3, i, z2);
            if (savedStarGift3.msg_id > 0) {
                TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                tL_inputSavedStarGiftUser.msg_id = savedStarGift3.msg_id;
                tLMethod_payments_updateStarGiftCollection.delete_stargift.add(tL_inputSavedStarGiftUser);
                c = c2;
                z = z2;
            } else if (savedStarGift3.saved_id != 0) {
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
                tL_inputSavedStarGiftChat.peer = pq7.v1(i4).m1(j);
                c = c2;
                z = z2;
                tL_inputSavedStarGiftChat.saved_id = savedStarGift3.saved_id;
                tLMethod_payments_updateStarGiftCollection.delete_stargift.add(tL_inputSavedStarGiftChat);
            } else {
                c = c2;
                z = z2;
                tk4.l("can't convert gift to inputgift to add into the collection");
            }
            c2 = c;
            z2 = z;
        }
        tLMethod_payments_updateStarGiftCollection.delete_stargift.size();
        ConnectionsManager.getInstance(i4).sendRequest(tLMethod_payments_updateStarGiftCollection, new mgb(this, (byte) 2));
        j38 f = j38.f(i4);
        Object[] objArr = new Object[2];
        objArr[z2 ? 1 : 0] = Long.valueOf(j);
        objArr[c2] = e;
        f.k(j38.M3, objArr);
    }

    public final void l(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
            hashMap.put(Integer.valueOf(tL_starGiftCollection.collection_id), tL_starGiftCollection);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.getClass();
            TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) hashMap.get(num);
            if (tL_starGiftCollection2 != null) {
                arrayList3.add(tL_starGiftCollection2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        j();
    }

    public final void m(TL_stars.SavedStarGift savedStarGift, int i, boolean z) {
        for (pgb pgbVar : this.h.values()) {
            pgbVar.s(savedStarGift, i, z);
        }
        pgb pgbVar2 = this.g;
        if (pgbVar2 != null) {
            pgbVar2.s(savedStarGift, i, z);
        }
    }

    public final void n(TL_stars.SavedStarGift savedStarGift, boolean z) {
        for (pgb pgbVar : this.h.values()) {
            pgbVar.t(savedStarGift, z);
        }
        pgb pgbVar2 = this.g;
        if (pgbVar2 != null) {
            pgbVar2.t(savedStarGift, z);
        }
    }

    public final void o(int i) {
        TL_stars.SavedStarGift savedStarGift;
        pgb e = e(i);
        TL_stars.TL_starGiftCollection c = c(i);
        if (e != null) {
            ArrayList arrayList = e.l;
            if (c != null) {
                if (arrayList.isEmpty()) {
                    savedStarGift = null;
                } else {
                    savedStarGift = (TL_stars.SavedStarGift) arrayList.get(0);
                }
                int i2 = c.flags;
                if (savedStarGift == null) {
                    c.flags = i2 & (-2);
                    c.icon = null;
                } else {
                    c.flags = i2 | 1;
                    c.icon = savedStarGift.gift.getDocument();
                }
                j38.f(this.a).k(j38.N3, Long.valueOf(this.b), this);
            }
        }
    }
}
