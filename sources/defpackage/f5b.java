package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class f5b implements g5b {
    public final int a;
    public final long b;
    public int d;
    public Boolean h;
    public boolean i;
    public boolean j;
    public String k;
    public int n;
    public boolean o;
    public ArrayList q;
    public boolean c = false;
    public boolean e = true;
    public boolean f = false;
    public int g = 783;
    public final ArrayList l = new ArrayList();
    public int m = -1;
    public long p = 0;

    public f5b(int i, long j, boolean z) {
        this.a = i;
        this.b = j;
        if (z) {
            a();
        }
    }

    @Override
    public final void a() {
        boolean z;
        TLMethod<?> tLMethod;
        int i;
        if (!this.i && !this.j) {
            if (this.k == null) {
                z = true;
            } else {
                z = false;
            }
            this.i = true;
            int i2 = (this.p > 0L ? 1 : (this.p == 0L ? 0 : -1));
            int i3 = 30;
            String str = "";
            int i4 = this.a;
            if (i2 != 0) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.gift_id = this.p;
                if (!z) {
                    str = this.k;
                }
                tLMethod2.offset = str;
                if (z) {
                    i3 = 15;
                }
                tLMethod2.limit = i3;
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.sort_by_value = !this.e;
                tLMethod3.exclude_unupgradable = !TLObject.hasFlag(this.g, 2);
                tLMethod3.exclude_upgradable = !TLObject.hasFlag(this.g, 4);
                tLMethod3.exclude_unlimited = !TLObject.hasFlag(this.g, 1);
                tLMethod3.exclude_unique = !TLObject.hasFlag(this.g, 8);
                tLMethod3.exclude_saved = !TLObject.hasFlag(this.g, 256);
                tLMethod3.exclude_unsaved = !TLObject.hasFlag(this.g, 512);
                tLMethod3.peer_color_available = this.f;
                long j = this.b;
                if (j == 0) {
                    tLMethod3.peer = new TLObject();
                } else {
                    tLMethod3.peer = gj7.w1(i4).n1(j);
                }
                if (!z) {
                    str = this.k;
                }
                tLMethod3.offset = str;
                if (z) {
                    i3 = Math.max(gj7.w1(i4).r4.Z1.f(), 15);
                }
                tLMethod3.limit = i3;
                tLMethod = tLMethod3;
                if (this.c) {
                    tLMethod3.flags |= 64;
                    tLMethod3.collection_id = this.d;
                    tLMethod = tLMethod3;
                }
            }
            int[] iArr = new int[1];
            gj7 w1 = gj7.w1(i4);
            if (w1.D4 > 0) {
                i = -1;
            } else {
                i = w1.E4;
            }
            int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new ln3(this, iArr, i, z));
            this.m = sendRequest;
            iArr[0] = sendRequest;
        }
    }

    @Override
    public final int b(int i) {
        if (!c3b.G1(this.a, this.b)) {
            return -1;
        }
        int i2 = i + 1;
        while (true) {
            ArrayList arrayList = this.l;
            if (i2 < arrayList.size()) {
                if (((dmc) arrayList.get(i2)).can_upgrade) {
                    return i2;
                }
                i2++;
            } else {
                for (int i3 = i - 1; i3 >= 0; i3--) {
                    if (((dmc) arrayList.get(i3)).can_upgrade) {
                        return i3;
                    }
                }
                return -1;
            }
        }
    }

    @Override
    public final int c() {
        return this.n;
    }

    @Override
    public final void d() {
        yv7.f(this.a).k(yv7.M3, Long.valueOf(this.b), this);
    }

    @Override
    public final int e() {
        return this.l.size();
    }

    public final void f() {
        if (this.m != -1) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.m, true);
            this.m = -1;
        }
        this.i = false;
    }

    public final void g(int i, boolean z) {
        int i2;
        if ((i & 15) != 0) {
            i2 = 15;
        } else if ((i & 768) != 0) {
            i2 = 768;
        } else {
            i2 = 0;
        }
        int i3 = this.g;
        int i4 = ((~i2) & i3) | i;
        if (i3 != i4) {
            this.g = i4;
            if (z) {
                k(true);
            }
        }
    }

    @Override
    public final Object get(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.l;
            if (i < arrayList.size()) {
                return arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final f7c h(dmc dmcVar) {
        if (dmcVar == null) {
            return null;
        }
        if ((dmcVar.flags & 8) != 0) {
            ?? tLObject = new TLObject();
            tLObject.msg_id = dmcVar.msg_id;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.peer = gj7.w1(this.a).n1(this.b);
        tLObject2.saved_id = dmcVar.saved_id;
        return tLObject2;
    }

    public final ArrayList i() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.l;
            if (i < arrayList2.size()) {
                dmc dmcVar = (dmc) arrayList2.get(i);
                if (dmcVar.pinned_to_top && !dmcVar.unsaved) {
                    arrayList.add(dmcVar);
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    @Override
    public final int indexOf(Object obj) {
        return this.l.indexOf(obj);
    }

    public final boolean j(String str) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i >= arrayList.size()) {
                return false;
            }
            dmc dmcVar = (dmc) arrayList.get(i);
            if (dmcVar != null) {
                TL_stars.StarGift starGift = dmcVar.gift;
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && TextUtils.equals(starGift.slug, str)) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void k(boolean z) {
        if (this.m != -1) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.m, true);
            this.m = -1;
        }
        this.i = false;
        this.l.clear();
        this.k = null;
        this.j = false;
        if (!z && !this.o) {
            return;
        }
        a();
    }

    public final boolean l(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        ArrayList arrayList2 = this.l;
        int min = Math.min(size, arrayList2.size());
        for (int i = 0; i < min; i++) {
            if (!o5b.h((dmc) arrayList.get(i), (dmc) arrayList2.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void m(ArrayList arrayList, TL_stars.StarGift starGift) {
        int i;
        int i2;
        int i3 = this.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            boolean z = false;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj;
                int i5 = 0;
                while (true) {
                    ArrayList arrayList2 = this.l;
                    if (i5 < arrayList2.size()) {
                        TL_stars.StarGift starGift3 = ((dmc) arrayList2.get(i5)).gift;
                        if (starGift3 != null) {
                            i2 = i3;
                            if (starGift3.id == starGift2.id) {
                                arrayList2.remove(i5);
                                this.n = Math.max(0, this.n - 1);
                                z = true;
                                break;
                            }
                        } else {
                            i2 = i3;
                        }
                        i5++;
                        i3 = i2;
                    } else {
                        i2 = i3;
                        break;
                    }
                }
                i3 = i2;
            }
            i = i3;
            if (z) {
                yv7.f(i).k(yv7.M3, Long.valueOf(this.b), this);
            }
        } else {
            i = i3;
        }
        if (starGift != null) {
            v5e v5eVar = new v5e();
            ?? tLObject = new TLObject();
            tLObject.slug = starGift.slug;
            v5eVar.stargift.add(tLObject);
            ConnectionsManager.getInstance(i).sendRequest(v5eVar, new kpa(this, (byte) 2));
        }
    }

    public final boolean n(dmc dmcVar) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i >= arrayList.size()) {
                return false;
            }
            if (o5b.h((dmc) arrayList.get(i), dmcVar)) {
                arrayList.remove(i);
                this.n = Math.max(0, this.n - 1);
                yv7.f(this.a).k(yv7.M3, Long.valueOf(this.b), this);
                return true;
            }
            i++;
        }
    }

    public final void o(int i, int i2) {
        ArrayList arrayList = this.l;
        int j = Utilities.j(i, arrayList.size() - 1, 0);
        if (j >= 0 && j < arrayList.size()) {
            dmc dmcVar = (dmc) arrayList.remove(j);
            int j2 = Utilities.j(i2, arrayList.size() - 1, 0);
            if (j2 >= 0 && j2 < arrayList.size()) {
                arrayList.add(j2, dmcVar);
            }
        }
    }

    public final void p(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dmc dmcVar = (dmc) obj;
            TL_stars.StarGift starGift = dmcVar.gift;
            if ((starGift instanceof TL_stars.TL_starGiftUnique) && starGift != tL_starGiftUnique && TextUtils.equals(((TL_stars.TL_starGiftUnique) starGift).slug, tL_starGiftUnique.slug)) {
                dmcVar.gift = tL_starGiftUnique;
                z = true;
            }
        }
        if (z) {
            d();
        }
    }

    public final void q() {
        boolean z = this.c;
        int i = 0;
        long j = this.b;
        int i2 = this.a;
        if (z) {
            d7e d7eVar = new d7e();
            d7eVar.peer = gj7.w1(i2).n1(j);
            d7eVar.collection_id = this.d;
            d7eVar.flags |= 8;
            ArrayList arrayList = this.l;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                d7eVar.order.add(h((dmc) obj));
            }
            ConnectionsManager.getInstance(i2).sendRequest(d7eVar, null, 64);
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.stargift = new ArrayList<>();
        tLMethod.peer = gj7.w1(i2).n1(j);
        ArrayList i3 = i();
        int size2 = i3.size();
        while (i < size2) {
            Object obj2 = i3.get(i);
            i++;
            tLMethod.stargift.add(h((dmc) obj2));
        }
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ag1((byte) 2), 64);
    }

    public final boolean r(dmc dmcVar, boolean z, boolean z2) {
        boolean z3;
        ArrayList arrayList;
        if (dmcVar != null) {
            ArrayList i = i();
            boolean contains = i.contains(dmcVar);
            int i2 = this.a;
            if (contains) {
                if (!z) {
                    i.remove(dmcVar);
                    z3 = false;
                    dmcVar.pinned_to_top = z;
                    arrayList = this.l;
                    arrayList.removeAll(i);
                    if (this.e && !this.c) {
                        Collections.sort(arrayList, new v5a((byte) 12));
                    }
                    arrayList.addAll(0, i);
                    yv7.f(i2).k(yv7.M3, Long.valueOf(this.b), this);
                    q();
                    return z3;
                }
            } else if (z) {
                if (i.size() + 1 > gj7.w1(i2).r4.Z1.f()) {
                    if (!z2) {
                        return true;
                    }
                    while (i.size() > 0 && i.size() + 1 > gj7.w1(i2).r4.Z1.f()) {
                        ((dmc) rh4.n(1, i)).pinned_to_top = false;
                    }
                    z3 = true;
                } else {
                    z3 = false;
                }
                i.add(dmcVar);
                dmcVar.pinned_to_top = z;
                arrayList = this.l;
                arrayList.removeAll(i);
                if (this.e) {
                    Collections.sort(arrayList, new v5a((byte) 12));
                }
                arrayList.addAll(0, i);
                yv7.f(i2).k(yv7.M3, Long.valueOf(this.b), this);
                q();
                return z3;
            }
        }
        return false;
    }

    public final void s(dmc dmcVar, int i, boolean z) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dmc dmcVar2 = (dmc) obj;
            if (o5b.h(dmcVar2, dmcVar)) {
                ArrayList<Integer> arrayList2 = dmcVar2.collection_id;
                if (z) {
                    if (!arrayList2.contains(Integer.valueOf(i))) {
                        dmcVar2.collection_id.add(Integer.valueOf(i));
                    }
                } else {
                    arrayList2.remove(Integer.valueOf(i));
                }
            }
        }
    }

    public final void t(dmc dmcVar, boolean z) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dmc dmcVar2 = (dmc) obj;
            if (o5b.h(dmcVar2, dmcVar) && dmcVar2.unsaved != z) {
                dmcVar2.unsaved = z;
                z2 = true;
            }
        }
        if (z2) {
            yv7.f(this.a).k(yv7.M3, Long.valueOf(this.b), this);
        }
    }
}
