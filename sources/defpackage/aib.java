package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class aib {
    public final int a;
    public final ArrayList b;
    public final ArrayList c;
    public final HashMap d;
    public final ArrayList e;
    public final ArrayList f;

    public aib(int i, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        int i2 = 0;
        if (a(arrayList, lkc.class) != null) {
            this.a = 4;
            arrayList2.add(new TLObject());
            wkc wkcVar = (wkc) a(arrayList, wkc.class);
            if (wkcVar != null) {
                p6c p6cVar = new p6c();
                gj7 w1 = gj7.w1(i);
                while (i2 < wkcVar.users.size()) {
                    Long l = wkcVar.users.get(i2);
                    l.getClass();
                    b9c u1 = w1.u1(w1.b2(l));
                    if (!(u1 instanceof d9c)) {
                        p6cVar.users.add(u1);
                        this.c.add(l);
                        this.e.add(u1);
                    }
                    i2++;
                }
                this.b.add(p6cVar);
            }
        } else if (a(arrayList, okc.class) != null) {
            this.a = 1;
            arrayList2.add(new TLObject());
        } else {
            rkc rkcVar = (rkc) a(arrayList, rkc.class);
            if (rkcVar != null) {
                this.a = 3;
                n6c n6cVar = new n6c();
                gj7 w12 = gj7.w1(i);
                while (i2 < rkcVar.users.size()) {
                    Long l2 = rkcVar.users.get(i2);
                    l2.getClass();
                    b9c u12 = w12.u1(w12.b2(l2));
                    if (!(u12 instanceof d9c)) {
                        n6cVar.users.add(u12);
                        this.c.add(l2);
                        this.e.add(u12);
                    }
                    i2++;
                }
                this.b.add(n6cVar);
            } else if (a(arrayList, pkc.class) != null) {
                this.a = 2;
                arrayList2.add(new TLObject());
                wkc wkcVar2 = (wkc) a(arrayList, wkc.class);
                if (wkcVar2 != null) {
                    p6c p6cVar2 = new p6c();
                    gj7 w13 = gj7.w1(i);
                    while (i2 < wkcVar2.users.size()) {
                        Long l3 = wkcVar2.users.get(i2);
                        l3.getClass();
                        b9c u13 = w13.u1(w13.b2(l3));
                        if (!(u13 instanceof d9c)) {
                            p6cVar2.users.add(u13);
                            this.c.add(l3);
                            this.e.add(u13);
                        }
                        i2++;
                    }
                    this.b.add(p6cVar2);
                }
            } else {
                this.a = 4;
            }
        }
    }

    public static kkc a(ArrayList arrayList, Class cls) {
        for (int i = 0; i < arrayList.size(); i++) {
            kkc kkcVar = (kkc) arrayList.get(i);
            if (cls.isInstance(kkcVar)) {
                return kkcVar;
            }
        }
        return null;
    }

    public final boolean b(qzc qzcVar) {
        if (qzcVar == null) {
            return false;
        }
        ArrayList arrayList = this.c;
        int i = this.a;
        if (i == 4) {
            return !arrayList.contains(Long.valueOf(qzcVar.id));
        }
        if (i == 2) {
            if (arrayList.contains(Long.valueOf(qzcVar.id)) || !qzcVar.contact) {
                return false;
            }
            return true;
        } else if (i == 1) {
            return qzcVar.close_friend;
        } else {
            if (i == 3) {
                if (arrayList.contains(Long.valueOf(qzcVar.id))) {
                    return true;
                }
                for (ArrayList arrayList2 : this.d.values()) {
                    if (arrayList2.contains(Long.valueOf(qzcVar.id))) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public final String toString() {
        h6c h6cVar;
        h6c h6cVar2;
        int size;
        ArrayList arrayList = this.f;
        if (!arrayList.isEmpty()) {
            return ki6.G(arrayList.size(), "StoryPrivacyRecipients", new Object[0]);
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2.isEmpty()) {
            return ki6.M0(2131743983, null);
        }
        h6c h6cVar3 = (h6c) arrayList2.get(0);
        int i = this.a;
        if (i == 4) {
            if (arrayList2.size() >= 2) {
                h6cVar2 = (h6c) arrayList2.get(1);
            } else {
                h6cVar2 = null;
            }
            if ((h6cVar2 instanceof p6c) && (size = ((p6c) h6cVar2).users.size()) > 0) {
                return ki6.G(size, "StoryPrivacyEveryoneExclude", new Object[0]);
            }
            return ki6.M0(2131743995, null);
        } else if (i == 1) {
            return ki6.M0(2131744002, null);
        } else {
            if (i == 3 && (h6cVar3 instanceof n6c)) {
                return ki6.G(((n6c) h6cVar3).users.size(), "StoryPrivacyContacts", new Object[0]);
            }
            if (i == 2) {
                if (arrayList2.size() >= 2) {
                    h6cVar = (h6c) arrayList2.get(1);
                } else {
                    h6cVar = null;
                }
                if (h6cVar instanceof p6c) {
                    int size2 = ((p6c) h6cVar).users.size();
                    if (size2 > 0) {
                        return ki6.G(size2, "StoryPrivacyContactsExclude", new Object[0]);
                    }
                    return ki6.M0(2131744010, null);
                }
                return ki6.M0(2131744010, null);
            } else if (i == 0) {
                if (h6cVar3 instanceof n6c) {
                    int size3 = ((n6c) h6cVar3).users.size();
                    if (size3 <= 0) {
                        return ki6.M0(2131743983, null);
                    }
                    return ki6.G(size3, "StoryPrivacyContacts", new Object[0]);
                }
                return ki6.M0(2131743983, null);
            } else {
                return ki6.M0(2131743983, null);
            }
        }
    }

    public aib() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.a = 4;
        arrayList.add(new TLObject());
    }

    public aib(int i, int i2, ArrayList arrayList) {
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
            p6c p6cVar = new p6c();
            while (i3 < arrayList.size()) {
                Long l = (Long) arrayList.get(i3);
                l.longValue();
                this.c.add(l);
                gj7 w1 = gj7.w1(i2);
                b9c u1 = w1.u1(w1.b2(l));
                if (!(u1 instanceof d9c)) {
                    p6cVar.users.add(u1);
                    this.e.add(u1);
                }
                i3++;
            }
            this.b.add(p6cVar);
        } else if (i == 1) {
            arrayList2.add(new TLObject());
        } else if (i == 2) {
            arrayList2.add(new TLObject());
            if (i2 < 0 || arrayList == null || arrayList.isEmpty()) {
                return;
            }
            p6c p6cVar2 = new p6c();
            while (i3 < arrayList.size()) {
                Long l2 = (Long) arrayList.get(i3);
                l2.longValue();
                this.c.add(l2);
                gj7 w12 = gj7.w1(i2);
                b9c u12 = w12.u1(w12.b2(l2));
                if (!(u12 instanceof d9c)) {
                    p6cVar2.users.add(u12);
                    this.e.add(u12);
                }
                i3++;
            }
            this.b.add(p6cVar2);
        } else if (i != 3) {
            if (i != 5 || arrayList == null) {
                return;
            }
            arrayList3.addAll(arrayList);
        } else {
            n6c n6cVar = new n6c();
            if (i2 >= 0 && arrayList != null && !arrayList.isEmpty()) {
                while (i3 < arrayList.size()) {
                    Long l3 = (Long) arrayList.get(i3);
                    l3.longValue();
                    this.c.add(l3);
                    gj7 w13 = gj7.w1(i2);
                    b9c u13 = w13.u1(w13.b2(l3));
                    if (!(u13 instanceof d9c)) {
                        n6cVar.users.add(u13);
                        this.e.add(u13);
                    }
                    i3++;
                }
            }
            this.b.add(n6cVar);
        }
    }

    public aib(int i, ArrayList arrayList, int i2) {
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
            p6c p6cVar = new p6c();
            while (i3 < arrayList.size()) {
                b9c b9cVar = (b9c) arrayList.get(i3);
                if (b9cVar != null) {
                    p6cVar.users.add(b9cVar);
                    this.c.add(Long.valueOf(b9cVar.user_id));
                    this.e.add(b9cVar);
                }
                i3++;
            }
            this.b.add(p6cVar);
        } else if (i == 1) {
            arrayList2.add(new TLObject());
        } else if (i == 2) {
            arrayList2.add(new TLObject());
            if (arrayList.isEmpty()) {
                return;
            }
            p6c p6cVar2 = new p6c();
            while (i3 < arrayList.size()) {
                b9c b9cVar2 = (b9c) arrayList.get(i3);
                if (b9cVar2 != null) {
                    p6cVar2.users.add(b9cVar2);
                    this.c.add(Long.valueOf(b9cVar2.user_id));
                    this.e.add(b9cVar2);
                }
                i3++;
            }
            this.b.add(p6cVar2);
        } else if (i != 3) {
            if (i == 5) {
                while (i3 < arrayList.size()) {
                    b9c b9cVar3 = (b9c) arrayList.get(i3);
                    if (b9cVar3 != null) {
                        this.f.add(Long.valueOf(b9cVar3.user_id));
                    }
                    i3++;
                }
            }
        } else {
            n6c n6cVar = new n6c();
            if (!arrayList.isEmpty()) {
                while (i3 < arrayList.size()) {
                    b9c b9cVar4 = (b9c) arrayList.get(i3);
                    if (b9cVar4 != null) {
                        n6cVar.users.add(b9cVar4);
                        this.c.add(Long.valueOf(b9cVar4.user_id));
                        this.e.add(b9cVar4);
                    }
                    i3++;
                }
            }
            this.b.add(n6cVar);
        }
    }
}
