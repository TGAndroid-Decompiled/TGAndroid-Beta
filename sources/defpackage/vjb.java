package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class vjb {
    public final int a;
    public final ArrayList b;
    public final ArrayList c;
    public final HashMap d;
    public final ArrayList e;
    public final ArrayList f;

    public vjb(int i, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        int i2 = 0;
        if (a(arrayList, dnc.class) != null) {
            this.a = 4;
            arrayList2.add(new TLObject());
            onc oncVar = (onc) a(arrayList, onc.class);
            if (oncVar != null) {
                g9c g9cVar = new g9c();
                mk7 w1 = mk7.w1(i);
                while (i2 < oncVar.users.size()) {
                    Long l = oncVar.users.get(i2);
                    l.getClass();
                    sbc u1 = w1.u1(w1.b2(l));
                    if (!(u1 instanceof ubc)) {
                        g9cVar.users.add(u1);
                        this.c.add(l);
                        this.e.add(u1);
                    }
                    i2++;
                }
                this.b.add(g9cVar);
            }
        } else if (a(arrayList, gnc.class) != null) {
            this.a = 1;
            arrayList2.add(new TLObject());
        } else {
            jnc jncVar = (jnc) a(arrayList, jnc.class);
            if (jncVar != null) {
                this.a = 3;
                e9c e9cVar = new e9c();
                mk7 w12 = mk7.w1(i);
                while (i2 < jncVar.users.size()) {
                    Long l2 = jncVar.users.get(i2);
                    l2.getClass();
                    sbc u12 = w12.u1(w12.b2(l2));
                    if (!(u12 instanceof ubc)) {
                        e9cVar.users.add(u12);
                        this.c.add(l2);
                        this.e.add(u12);
                    }
                    i2++;
                }
                this.b.add(e9cVar);
            } else if (a(arrayList, hnc.class) != null) {
                this.a = 2;
                arrayList2.add(new TLObject());
                onc oncVar2 = (onc) a(arrayList, onc.class);
                if (oncVar2 != null) {
                    g9c g9cVar2 = new g9c();
                    mk7 w13 = mk7.w1(i);
                    while (i2 < oncVar2.users.size()) {
                        Long l3 = oncVar2.users.get(i2);
                        l3.getClass();
                        sbc u13 = w13.u1(w13.b2(l3));
                        if (!(u13 instanceof ubc)) {
                            g9cVar2.users.add(u13);
                            this.c.add(l3);
                            this.e.add(u13);
                        }
                        i2++;
                    }
                    this.b.add(g9cVar2);
                }
            } else {
                this.a = 4;
            }
        }
    }

    public static cnc a(ArrayList arrayList, Class cls) {
        for (int i = 0; i < arrayList.size(); i++) {
            cnc cncVar = (cnc) arrayList.get(i);
            if (cls.isInstance(cncVar)) {
                return cncVar;
            }
        }
        return null;
    }

    public final boolean b(k2d k2dVar) {
        if (k2dVar == null) {
            return false;
        }
        ArrayList arrayList = this.c;
        int i = this.a;
        if (i == 4) {
            return !arrayList.contains(Long.valueOf(k2dVar.id));
        }
        if (i == 2) {
            if (arrayList.contains(Long.valueOf(k2dVar.id)) || !k2dVar.contact) {
                return false;
            }
            return true;
        } else if (i == 1) {
            return k2dVar.close_friend;
        } else {
            if (i == 3) {
                if (arrayList.contains(Long.valueOf(k2dVar.id))) {
                    return true;
                }
                for (ArrayList arrayList2 : this.d.values()) {
                    if (arrayList2.contains(Long.valueOf(k2dVar.id))) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public final String toString() {
        y8c y8cVar;
        y8c y8cVar2;
        int size;
        ArrayList arrayList = this.f;
        if (!arrayList.isEmpty()) {
            return fj6.G(arrayList.size(), "StoryPrivacyRecipients", new Object[0]);
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2.isEmpty()) {
            return fj6.M0(2131743949, null);
        }
        y8c y8cVar3 = (y8c) arrayList2.get(0);
        int i = this.a;
        if (i == 4) {
            if (arrayList2.size() >= 2) {
                y8cVar2 = (y8c) arrayList2.get(1);
            } else {
                y8cVar2 = null;
            }
            if ((y8cVar2 instanceof g9c) && (size = ((g9c) y8cVar2).users.size()) > 0) {
                return fj6.G(size, "StoryPrivacyEveryoneExclude", new Object[0]);
            }
            return fj6.M0(2131743961, null);
        } else if (i == 1) {
            return fj6.M0(2131743968, null);
        } else {
            if (i == 3 && (y8cVar3 instanceof e9c)) {
                return fj6.G(((e9c) y8cVar3).users.size(), "StoryPrivacyContacts", new Object[0]);
            }
            if (i == 2) {
                if (arrayList2.size() >= 2) {
                    y8cVar = (y8c) arrayList2.get(1);
                } else {
                    y8cVar = null;
                }
                if (y8cVar instanceof g9c) {
                    int size2 = ((g9c) y8cVar).users.size();
                    if (size2 > 0) {
                        return fj6.G(size2, "StoryPrivacyContactsExclude", new Object[0]);
                    }
                    return fj6.M0(2131743976, null);
                }
                return fj6.M0(2131743976, null);
            } else if (i == 0) {
                if (y8cVar3 instanceof e9c) {
                    int size3 = ((e9c) y8cVar3).users.size();
                    if (size3 <= 0) {
                        return fj6.M0(2131743949, null);
                    }
                    return fj6.G(size3, "StoryPrivacyContacts", new Object[0]);
                }
                return fj6.M0(2131743949, null);
            } else {
                return fj6.M0(2131743949, null);
            }
        }
    }

    public vjb() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.a = 4;
        arrayList.add(new TLObject());
    }

    public vjb(int i, int i2, ArrayList arrayList) {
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
            g9c g9cVar = new g9c();
            while (i3 < arrayList.size()) {
                Long l = (Long) arrayList.get(i3);
                l.longValue();
                this.c.add(l);
                mk7 w1 = mk7.w1(i2);
                sbc u1 = w1.u1(w1.b2(l));
                if (!(u1 instanceof ubc)) {
                    g9cVar.users.add(u1);
                    this.e.add(u1);
                }
                i3++;
            }
            this.b.add(g9cVar);
        } else if (i == 1) {
            arrayList2.add(new TLObject());
        } else if (i == 2) {
            arrayList2.add(new TLObject());
            if (i2 < 0 || arrayList == null || arrayList.isEmpty()) {
                return;
            }
            g9c g9cVar2 = new g9c();
            while (i3 < arrayList.size()) {
                Long l2 = (Long) arrayList.get(i3);
                l2.longValue();
                this.c.add(l2);
                mk7 w12 = mk7.w1(i2);
                sbc u12 = w12.u1(w12.b2(l2));
                if (!(u12 instanceof ubc)) {
                    g9cVar2.users.add(u12);
                    this.e.add(u12);
                }
                i3++;
            }
            this.b.add(g9cVar2);
        } else if (i != 3) {
            if (i != 5 || arrayList == null) {
                return;
            }
            arrayList3.addAll(arrayList);
        } else {
            e9c e9cVar = new e9c();
            if (i2 >= 0 && arrayList != null && !arrayList.isEmpty()) {
                while (i3 < arrayList.size()) {
                    Long l3 = (Long) arrayList.get(i3);
                    l3.longValue();
                    this.c.add(l3);
                    mk7 w13 = mk7.w1(i2);
                    sbc u13 = w13.u1(w13.b2(l3));
                    if (!(u13 instanceof ubc)) {
                        e9cVar.users.add(u13);
                        this.e.add(u13);
                    }
                    i3++;
                }
            }
            this.b.add(e9cVar);
        }
    }

    public vjb(int i, ArrayList arrayList, int i2) {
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
            g9c g9cVar = new g9c();
            while (i3 < arrayList.size()) {
                sbc sbcVar = (sbc) arrayList.get(i3);
                if (sbcVar != null) {
                    g9cVar.users.add(sbcVar);
                    this.c.add(Long.valueOf(sbcVar.user_id));
                    this.e.add(sbcVar);
                }
                i3++;
            }
            this.b.add(g9cVar);
        } else if (i == 1) {
            arrayList2.add(new TLObject());
        } else if (i == 2) {
            arrayList2.add(new TLObject());
            if (arrayList.isEmpty()) {
                return;
            }
            g9c g9cVar2 = new g9c();
            while (i3 < arrayList.size()) {
                sbc sbcVar2 = (sbc) arrayList.get(i3);
                if (sbcVar2 != null) {
                    g9cVar2.users.add(sbcVar2);
                    this.c.add(Long.valueOf(sbcVar2.user_id));
                    this.e.add(sbcVar2);
                }
                i3++;
            }
            this.b.add(g9cVar2);
        } else if (i != 3) {
            if (i == 5) {
                while (i3 < arrayList.size()) {
                    sbc sbcVar3 = (sbc) arrayList.get(i3);
                    if (sbcVar3 != null) {
                        this.f.add(Long.valueOf(sbcVar3.user_id));
                    }
                    i3++;
                }
            }
        } else {
            e9c e9cVar = new e9c();
            if (!arrayList.isEmpty()) {
                while (i3 < arrayList.size()) {
                    sbc sbcVar4 = (sbc) arrayList.get(i3);
                    if (sbcVar4 != null) {
                        e9cVar.users.add(sbcVar4);
                        this.c.add(Long.valueOf(sbcVar4.user_id));
                        this.e.add(sbcVar4);
                    }
                    i3++;
                }
            }
            this.b.add(e9cVar);
        }
    }
}
