package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class rcb {
    public final int a;
    public final ArrayList b;
    public final ArrayList c;
    public final HashMap d;
    public final ArrayList e;
    public final ArrayList f;

    public rcb(int i, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        int i2 = 0;
        if (a(arrayList, zpc.class) != null) {
            this.a = 4;
            arrayList2.add(new TLObject());
            kqc kqcVar = (kqc) a(arrayList, kqc.class);
            if (kqcVar != null) {
                h5c h5cVar = new h5c();
                gg7 w1 = gg7.w1(i);
                while (i2 < kqcVar.users.size()) {
                    Long l = kqcVar.users.get(i2);
                    l.getClass();
                    w7c u1 = w1.u1(w1.b2(l));
                    if (!(u1 instanceof y7c)) {
                        h5cVar.users.add(u1);
                        this.c.add(l);
                        this.e.add(u1);
                    }
                    i2++;
                }
                this.b.add(h5cVar);
            }
        } else if (a(arrayList, cqc.class) != null) {
            this.a = 1;
            arrayList2.add(new TLObject());
        } else {
            fqc fqcVar = (fqc) a(arrayList, fqc.class);
            if (fqcVar != null) {
                this.a = 3;
                f5c f5cVar = new f5c();
                gg7 w12 = gg7.w1(i);
                while (i2 < fqcVar.users.size()) {
                    Long l2 = fqcVar.users.get(i2);
                    l2.getClass();
                    w7c u12 = w12.u1(w12.b2(l2));
                    if (!(u12 instanceof y7c)) {
                        f5cVar.users.add(u12);
                        this.c.add(l2);
                        this.e.add(u12);
                    }
                    i2++;
                }
                this.b.add(f5cVar);
            } else if (a(arrayList, dqc.class) != null) {
                this.a = 2;
                arrayList2.add(new TLObject());
                kqc kqcVar2 = (kqc) a(arrayList, kqc.class);
                if (kqcVar2 != null) {
                    h5c h5cVar2 = new h5c();
                    gg7 w13 = gg7.w1(i);
                    while (i2 < kqcVar2.users.size()) {
                        Long l3 = kqcVar2.users.get(i2);
                        l3.getClass();
                        w7c u13 = w13.u1(w13.b2(l3));
                        if (!(u13 instanceof y7c)) {
                            h5cVar2.users.add(u13);
                            this.c.add(l3);
                            this.e.add(u13);
                        }
                        i2++;
                    }
                    this.b.add(h5cVar2);
                }
            } else {
                this.a = 4;
            }
        }
    }

    public static ypc a(ArrayList arrayList, Class cls) {
        for (int i = 0; i < arrayList.size(); i++) {
            ypc ypcVar = (ypc) arrayList.get(i);
            if (cls.isInstance(ypcVar)) {
                return ypcVar;
            }
        }
        return null;
    }

    public final boolean b(s8d s8dVar) {
        if (s8dVar == null) {
            return false;
        }
        ArrayList arrayList = this.c;
        int i = this.a;
        if (i == 4) {
            return !arrayList.contains(Long.valueOf(s8dVar.id));
        }
        if (i == 2) {
            if (arrayList.contains(Long.valueOf(s8dVar.id)) || !s8dVar.contact) {
                return false;
            }
            return true;
        } else if (i == 1) {
            return s8dVar.close_friend;
        } else {
            if (i == 3) {
                if (arrayList.contains(Long.valueOf(s8dVar.id))) {
                    return true;
                }
                for (ArrayList arrayList2 : this.d.values()) {
                    if (arrayList2.contains(Long.valueOf(s8dVar.id))) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public final String toString() {
        z4c z4cVar;
        z4c z4cVar2;
        int size;
        ArrayList arrayList = this.f;
        if (!arrayList.isEmpty()) {
            return rf6.G(arrayList.size(), "StoryPrivacyRecipients", new Object[0]);
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2.isEmpty()) {
            return rf6.M0(2131743947, null);
        }
        z4c z4cVar3 = (z4c) arrayList2.get(0);
        int i = this.a;
        if (i == 4) {
            if (arrayList2.size() >= 2) {
                z4cVar2 = (z4c) arrayList2.get(1);
            } else {
                z4cVar2 = null;
            }
            if ((z4cVar2 instanceof h5c) && (size = ((h5c) z4cVar2).users.size()) > 0) {
                return rf6.G(size, "StoryPrivacyEveryoneExclude", new Object[0]);
            }
            return rf6.M0(2131743959, null);
        } else if (i == 1) {
            return rf6.M0(2131743966, null);
        } else {
            if (i == 3 && (z4cVar3 instanceof f5c)) {
                return rf6.G(((f5c) z4cVar3).users.size(), "StoryPrivacyContacts", new Object[0]);
            }
            if (i == 2) {
                if (arrayList2.size() >= 2) {
                    z4cVar = (z4c) arrayList2.get(1);
                } else {
                    z4cVar = null;
                }
                if (z4cVar instanceof h5c) {
                    int size2 = ((h5c) z4cVar).users.size();
                    if (size2 > 0) {
                        return rf6.G(size2, "StoryPrivacyContactsExclude", new Object[0]);
                    }
                    return rf6.M0(2131743974, null);
                }
                return rf6.M0(2131743974, null);
            } else if (i == 0) {
                if (z4cVar3 instanceof f5c) {
                    int size3 = ((f5c) z4cVar3).users.size();
                    if (size3 <= 0) {
                        return rf6.M0(2131743947, null);
                    }
                    return rf6.G(size3, "StoryPrivacyContacts", new Object[0]);
                }
                return rf6.M0(2131743947, null);
            } else {
                return rf6.M0(2131743947, null);
            }
        }
    }

    public rcb() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.a = 4;
        arrayList.add(new TLObject());
    }

    public rcb(int i, int i2, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.f = arrayList3;
        this.a = i;
        int i3 = 0;
        if (i == 4) {
            arrayList2.add(new TLObject());
            if (i2 < 0 || arrayList == null || arrayList.isEmpty()) {
                return;
            }
            h5c h5cVar = new h5c();
            while (i3 < arrayList.size()) {
                Long l = (Long) arrayList.get(i3);
                l.longValue();
                this.c.add(l);
                gg7 w1 = gg7.w1(i2);
                w7c u1 = w1.u1(w1.b2(l));
                if (!(u1 instanceof y7c)) {
                    h5cVar.users.add(u1);
                    this.e.add(u1);
                }
                i3++;
            }
            this.b.add(h5cVar);
        } else if (i == 1) {
            arrayList2.add(new TLObject());
        } else if (i == 2) {
            arrayList2.add(new TLObject());
            if (i2 < 0 || arrayList == null || arrayList.isEmpty()) {
                return;
            }
            h5c h5cVar2 = new h5c();
            while (i3 < arrayList.size()) {
                Long l2 = (Long) arrayList.get(i3);
                l2.longValue();
                this.c.add(l2);
                gg7 w12 = gg7.w1(i2);
                w7c u12 = w12.u1(w12.b2(l2));
                if (!(u12 instanceof y7c)) {
                    h5cVar2.users.add(u12);
                    this.e.add(u12);
                }
                i3++;
            }
            this.b.add(h5cVar2);
        } else if (i != 3) {
            if (i != 5 || arrayList == null) {
                return;
            }
            arrayList3.addAll(arrayList);
        } else {
            f5c f5cVar = new f5c();
            if (i2 >= 0 && arrayList != null && !arrayList.isEmpty()) {
                while (i3 < arrayList.size()) {
                    Long l3 = (Long) arrayList.get(i3);
                    l3.longValue();
                    this.c.add(l3);
                    gg7 w13 = gg7.w1(i2);
                    w7c u13 = w13.u1(w13.b2(l3));
                    if (!(u13 instanceof y7c)) {
                        f5cVar.users.add(u13);
                        this.e.add(u13);
                    }
                    i3++;
                }
            }
            this.b.add(f5cVar);
        }
    }

    public rcb(int i, ArrayList arrayList, int i2) {
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.a = i;
        int i3 = 0;
        if (i == 4) {
            arrayList2.add(new TLObject());
            if (arrayList.isEmpty()) {
                return;
            }
            h5c h5cVar = new h5c();
            while (i3 < arrayList.size()) {
                w7c w7cVar = (w7c) arrayList.get(i3);
                if (w7cVar != null) {
                    h5cVar.users.add(w7cVar);
                    this.c.add(Long.valueOf(w7cVar.user_id));
                    this.e.add(w7cVar);
                }
                i3++;
            }
            this.b.add(h5cVar);
        } else if (i == 1) {
            arrayList2.add(new TLObject());
        } else if (i == 2) {
            arrayList2.add(new TLObject());
            if (arrayList.isEmpty()) {
                return;
            }
            h5c h5cVar2 = new h5c();
            while (i3 < arrayList.size()) {
                w7c w7cVar2 = (w7c) arrayList.get(i3);
                if (w7cVar2 != null) {
                    h5cVar2.users.add(w7cVar2);
                    this.c.add(Long.valueOf(w7cVar2.user_id));
                    this.e.add(w7cVar2);
                }
                i3++;
            }
            this.b.add(h5cVar2);
        } else if (i != 3) {
            if (i == 5) {
                while (i3 < arrayList.size()) {
                    w7c w7cVar3 = (w7c) arrayList.get(i3);
                    if (w7cVar3 != null) {
                        this.f.add(Long.valueOf(w7cVar3.user_id));
                    }
                    i3++;
                }
            }
        } else {
            f5c f5cVar = new f5c();
            if (!arrayList.isEmpty()) {
                while (i3 < arrayList.size()) {
                    w7c w7cVar4 = (w7c) arrayList.get(i3);
                    if (w7cVar4 != null) {
                        f5cVar.users.add(w7cVar4);
                        this.c.add(Long.valueOf(w7cVar4.user_id));
                        this.e.add(w7cVar4);
                    }
                    i3++;
                }
            }
            this.b.add(f5cVar);
        }
    }
}
